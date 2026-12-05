package com.kaycee.meritprep

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.util.Locale
import com.kaycee.meritprep.data.MeritDatabase

internal data class WaecBiologySpecimenTask(
    val id: String,
    val title: String,
    val instruction: String,
    val requiredLabels: List<String>,
    val interpretationPrompt: String,
    val markingPoints: List<String> = emptyList()
)

internal data class BiologyDrawingAssessmentCriterion(
    val id: String,
    val title: String,
    val points: Int,
    val rationale: String
)

internal data class WaecSpecimenEvidenceSubmission(
    val photoUri: String,
    val observation: String,
    val inference: String,
    val feedback: String,
    val submitted: Boolean,
    val checkedCriteria: List<String>,
    val savedAt: Long
) {
    fun toStorageString(): String = listOf(
        "S1", encode(photoUri), encode(observation), encode(inference),
        encode(feedback), submitted.toString(), savedAt.toString(),
        checkedCriteria.joinToString(",") { encode(it) }
    ).joinToString("|")

    companion object {
        private fun encode(value: String): String {
            val hex = "0123456789abcdef"
            return buildString(value.toByteArray(Charsets.UTF_8).size * 2) {
                value.toByteArray(Charsets.UTF_8).forEach { byte ->
                    val unsigned = byte.toInt() and 0xff
                    append(hex[unsigned ushr 4])
                    append(hex[unsigned and 0x0f])
                }
            }
        }

        private fun decode(value: String): String {
            require(value.length % 2 == 0) { "Corrupt specimen evidence field." }
            val bytes = ByteArray(value.length / 2) { index ->
                val high = Character.digit(value[index * 2], 16)
                val low = Character.digit(value[index * 2 + 1], 16)
                require(high >= 0 && low >= 0) { "Corrupt specimen evidence encoding." }
                ((high shl 4) or low).toByte()
            }
            return String(bytes, Charsets.UTF_8)
        }

        fun fromStorageString(value: String): WaecSpecimenEvidenceSubmission {
            val parts = value.split("|", limit = 8)
            require(parts.size == 8 && parts[0] == "S1") { "Unsupported specimen evidence record." }
            val criteria = parts[7].takeIf { it.isNotEmpty() }
                ?.split(",")
                ?.map(::decode)
                .orEmpty()
            return WaecSpecimenEvidenceSubmission(
                photoUri = decode(parts[1]),
                observation = decode(parts[2]),
                inference = decode(parts[3]),
                feedback = decode(parts[4]),
                submitted = parts[5].toBooleanStrictOrNull() ?: false,
                checkedCriteria = criteria,
                savedAt = parts[6].toLongOrNull() ?: 0L
            )
        }
    }
}

internal object WaecBiologySpecimenAssessment {
    const val practiceDurationSeconds = 20 * 60
    const val maximumScore = 10

    val tasks = listOf(
        WaecBiologySpecimenTask("butterfly", "Butterfly life-cycle drawing", "Draw a clear, labelled sequence showing complete metamorphosis. Use arrows to show the direction of development. Add one structural or behavioural feature that distinguishes each stage.", listOf("Egg", "Larva (caterpillar)", "Pupa (chrysalis)", "Adult"), "Explain complete metamorphosis, the role of each stage, and why the larva is the main feeding and growth stage.", listOf(
            "Correct sequence: egg → larva (caterpillar) → pupa (chrysalis) → adult butterfly.",
            "The egg contains the developing embryo and is laid on or near a suitable food plant; the precise site varies by species.",
            "The larva is an actively feeding, growing stage. It moults as it increases in size because its external cuticle does not expand continuously.",
            "The pupa is a non-feeding or minimally feeding transformation stage in which larval tissues are reorganised and adult structures develop; it is not a nymph.",
            "The adult has wings and reproductive organs; its main functions include dispersal, mating and egg laying. Adult feeding varies by species.",
            "It is complete metamorphosis because the life cycle has distinct egg, larva, pupa and adult stages, and the larva differs markedly from the adult.",
            "Do not confuse a butterfly pupa (chrysalis) with the silken cocoon spun by some moth larvae; a cocoon is a covering, not the pupa itself."
        )),
        WaecBiologySpecimenTask("cockroach", "Cockroach life-cycle drawing", "Draw a labelled sequence from the egg case to the adult. Show the nymph as an immature form that resembles the adult, and indicate successive moults.", listOf("Ootheca (egg case)", "Nymph", "Adult"), "Explain incomplete metamorphosis, identify the absent stage and compare the nymph with the adult.", listOf(
            "Correct sequence: ootheca (egg case) → successive nymphal instars → adult.",
            "The ootheca is a protective egg case containing a number of eggs; its shape and the number of eggs vary among cockroach species.",
            "The nymph resembles a small, wingless adult in general body plan but is sexually immature; wing pads may become more developed through successive instars.",
            "The nymph grows by moulting because the rigid exoskeleton must be shed for growth. The shed cuticle is an exuvia.",
            "The adult has fully developed wings in many common species (although some species are wingless or have reduced wings) and functional reproductive organs.",
            "Cockroaches undergo incomplete or gradual metamorphosis: egg → nymph → adult. There is no pupal stage.",
            "Do not describe the nymph as a larva; larva and pupa are stages of complete metamorphosis."
        )),
        WaecBiologySpecimenTask("catfish-eggs", "Catfish eggs: external observation and comparison", "Study the mature fresh catfish eggs supplied by the teacher. Draw a representative group and record only observable features. Compare them with a domestic fowl egg; do not invent internal structures that are not visible.", listOf("Egg cluster", "Individual egg", "Outer egg envelope (if visible)"), "WAEC-style response: (1) state at least three observable differences between the catfish eggs and the supplied domestic fowl egg; (2) classify the fertilisation type and reproductive process for the catfish, fowl and uterus/foetus specimen; (3) state the phylum of the catfish and Pride of Barbados plant and the classes of the catfish, fowl, mammal and plant; (4) give a specific habitat for each relevant organism. Use visible evidence for comparisons and the revealed guide only after attempting the questions. These prompts follow WAEC 2023 Paper 3 Question 1; they are practice prompts, not a claim that the same paper will recur.", listOf(
            "Observable comparison: catfish eggs are usually more numerous and clustered; a domestic fowl egg is laid singly.",
            "Observable comparison: catfish eggs lack the hard calcareous shell of a bird egg; the fowl egg has a hard shell.",
            "Other acceptable visible contrasts include relatively small versus large, round versus oval/oblong, soft versus hard, and yellow/orange/greenish versus cream/white/peach/brown. Record the actual specimen colour and texture rather than assuming every specimen is identical.",
            "Reproductive classification in the WAEC 2023 Paper 3 question: catfish — external fertilisation and oviparous; domestic fowl — internal fertilisation and oviparous.",
            "Classification used in the same question: catfish — Phylum Chordata, Class Osteichthyes (or Pisces as accepted in the paper); domestic fowl — Class Aves.",
            "Catfish habitat examples accepted in the paper include pond, river, lake, mud or estuary where appropriate to the species and locality. Name a specific habitat rather than writing only 'water'."
        )),
        WaecBiologySpecimenTask("bird-egg", "Bird egg: longitudinal section", "Draw the supplied egg specimen or approved practical image as a longitudinal section. Label only structures visible in the specimen.", listOf("Shell", "Shell membranes", "Air space", "Albumen", "Yolk", "Vitelline membrane", "Germinal disc", "Chalaza"), "Explain the functions of shell, membranes, albumen, yolk and chalaza. Distinguish the germinal disc from the yolk mass.", listOf(
            "Shell: protects the egg, reduces water loss and its pores permit gaseous exchange.",
            "Shell membranes: provide additional protection, reduce water loss and allow gaseous exchange; separation of the membranes forms the air space.",
            "Albumen (egg white): supplies water and protein to the developing embryo and cushions it.",
            "Yolk: the principal stored food reserve for the developing embryo.",
            "Anatomical distinction: the shell membranes lie just inside the shell, whereas the vitelline membrane surrounds the yolk. Do not label them as the same structure. WAEC 2023 Paper 3 grouped the accepted response as 'shell membrane/vitelline membrane' for protective functions, prevention of drying and gaseous exchange in that specific marking context; reproduce the expected examiner wording when answering that question, but retain the anatomical distinction in biological explanation.",
            "Germinal disc: the region in which embryonic development begins after fertilisation; it is not the whole yolk.",
            "Chalaza: twisted cords of dense albumen that suspend and help keep the yolk, with its germinal disc, in position. WAEC’s 2023 guide describes the function as holding the embryo near the centre; in an unfertilised egg, the chalaza supports the yolk before an embryo has developed.",
            "The WAEC 2023 Paper 3 marking guide accepts observable egg features linked to functions; students must identify a feature they can actually see before explaining its function."
        )),
        WaecBiologySpecimenTask("uterus-fetus", "Uterus containing a foetus: model or chart", "Study the teacher-provided model, picture or chart of a uterus containing a foetus. Draw the view supplied and label only structures that can be identified.", listOf("Uterus", "Uterine wall", "Foetus", "Placenta", "Umbilical cord", "Amniotic sac or fluid (if shown)"), "Identify the organism as a mammal, classify the reproductive process as viviparity and state that fertilisation is internal. Explain the roles of the placenta and umbilical cord.", listOf(
            "WAEC 2023 Paper 3 classification: the organism represented is in Phylum Chordata, Class Mammalia.",
            "The foetus develops inside the uterus; the uterine wall supports pregnancy.",
            "The specimen represents internal fertilisation and viviparity, as required by the 2023 Paper 3 reproduction table.",
            "The placenta is the exchange organ for oxygen, nutrients and fetal waste products.",
            "The umbilical cord connects the foetus to the placenta; the umbilical vein carries oxygenated, nutrient-rich blood towards the foetus and the two umbilical arteries carry blood towards the placenta.",
            "Amniotic fluid cushions the foetus and permits movement when the amniotic sac is shown.",
            "Do not generalise placental pregnancy to every mammal: monotremes lay eggs."
        )),
        WaecBiologySpecimenTask("placenta", "Placental connection", "Draw a simple, accurate labelled diagram of the placenta and fetal connection using the supplied practical image. Show the maternal side and fetal side if they are identifiable.", listOf("Placenta", "Umbilical cord", "Umbilical arteries", "Umbilical vein", "Amnion", "Amniotic fluid"), "Explain exchange across the placental barrier and distinguish maternal from fetal circulation.", listOf(
            "The placenta forms at the interface of maternal uterine tissue and fetal chorionic tissue; it provides a large exchange surface.",
            "Oxygen and nutrients move from maternal blood across the placental barrier into fetal blood; carbon dioxide and metabolic wastes move from fetal blood towards maternal blood for removal.",
            "Maternal and fetal blood normally do not mix directly in the placenta; exchange occurs across the placental barrier. Small transfers of some cells or substances can occur, so do not claim the barrier blocks everything.",
            "The two umbilical arteries carry relatively deoxygenated blood and fetal wastes from the foetus to the placenta.",
            "The single umbilical vein carries relatively oxygenated, nutrient-rich blood from the placenta towards the foetus.",
            "The placenta also has endocrine functions, including secretion of hormones that help maintain pregnancy.",
            "The amnion encloses the amniotic cavity; amniotic fluid cushions the foetus and allows movement.",
            "Do not reverse the umbilical vessels: arteries travel from foetus to placenta, while the vein travels from placenta to foetus."
        )),
        WaecBiologySpecimenTask("flower", "Flower reproductive structures", "Study the fresh flower or supplied dissection image. Draw the specimen or its instructed section, then identify the reproductive parts in their observed positions. If the specimen is a papilionaceous flower, distinguish the standard, wing and keel petals; do not assume every flower has this arrangement.", listOf("Stigma", "Style", "Ovary", "Ovule", "Anther", "Filament", "Petal", "Sepal"), "Trace pollen transfer, pollen-tube growth and double fertilisation. Explain how the ovule and ovary change after fertilisation.", listOf(
            "The stigma receives compatible pollen grains; the style provides the route through which the pollen tube grows towards the ovary.",
            "The anther produces pollen grains; the filament supports and positions the anther.",
            "The ovary contains ovules. Each ovule contains an embryo sac; the ovule is attached to the placenta by a funicle where visible.",
            "Pollination is transfer of pollen from anther to stigma. It is not fertilisation, which is the fusion of gamete nuclei.",
            "After a compatible pollen grain lands on the stigma, it germinates and forms a pollen tube. The tube grows through the style towards an ovule, usually entering through the micropyle and delivering two male gametes.",
            "In double fertilisation, one male gamete fuses with the egg cell to form a diploid zygote; the other fuses with the two polar nuclei (or secondary nucleus) to form the usually triploid primary endosperm nucleus.",
            "The zygote develops into the embryo; the primary endosperm nucleus develops into endosperm. The ovule develops into a seed and its integuments form the seed coat; the ovary develops into the fruit and the ovary wall forms the pericarp.",
            "For a papilionaceous flower such as Crotalaria, the standard petal can attract or guide pollinators, the wing and keel petals enclose or position the reproductive organs, and nectar may attract insects. State only features actually supported by the specimen.",
            "WAEC Biology Paper 3, Aug–Sept 2021 used a Crotalaria flower and its fruit to assess labelled structures, functions, insect-pollination adaptations, the origin of fruit structures, placentation and dispersal.",
            "The WAEC 2021 examiner report identified weak candidate knowledge of detailed fertilisation and fruit development. Practise the complete sequence rather than writing only that the ovary becomes a fruit.",
            "In the Crotalaria task, the accepted sequence included pollen germination, pollen-tube growth through the style, double fertilisation, zygote-to-embryo development, ovule-to-seed development and ovary-to-fruit development.",
            "The 2021 Crotalaria example showed marginal placentation and explosive fruit dispersal; identify these from the supplied specimen or diagram rather than assuming they apply to every flower or fruit.",
            "For the WAEC Crotalaria diagram, the standard petal attracts or guides insects; the stigma receives pollen; the anther produces pollen grains; and the ovule develops into a seed.",
            "In the illustrated Crotalaria fruit, the ovary develops into the pod; its wall becomes the pericarp or fruit wall, which protects the seeds. The style or stigma may remain as a dried/shrivelled remnant, while the sepal/calyx may persist.",
            "WAEC's accepted insect-pollination features for the Crotalaria flower include conspicuous brightly coloured petals, a hairy stigma, a long filament and nectar. Give features that are actually visible or stated for the specimen.",
            "WAEC's accepted examples of plants with marginal placentation include Pride of Barbados, Delonix (flamboyant), Cassia, cowpea/bean and Moringa. Use correctly named examples and do not confuse placentation with fruit classification.",
            "The Crotalaria pod disperses by an explosive mechanism. This is a specimen-specific dispersal mode, not a general property of all legumes or all dry fruits."
        )),
        WaecBiologySpecimenTask("flower-ovary", "Pride of Barbados: longitudinal section of ovary", "Study the supplied longitudinal section of the flower ovary. Draw the section and label only the visible wall, cavity and ovule-bearing region; use a hand lens if the teacher provides a fresh specimen.", listOf("Ovary wall", "Locule", "Placenta", "Ovules", "Funicle (if visible)"), "Identify it as a flowering-plant reproductive structure. Explain how ovules develop into seeds and the ovary develops into a fruit after fertilisation; identify marginal placentation only when the arrangement shown supports that conclusion.", listOf(
            "WAEC 2023 Paper 3 classification: Pride of Barbados is a flowering plant in Division Angiospermophyta/Angiospermatophyta (Magnoliophyta), Class Dicotyledoneae/Dicotyledonae (Magnoliopsida).",
            "The ovary wall encloses the locule or locules.",
            "Ovules are attached to the placenta by funicles where these can be seen.",
            "After fertilisation, each ovule normally develops into a seed; the ovary develops into the fruit and its wall forms the pericarp.",
            "Placentation describes how ovules are arranged inside the ovary. Name marginal placentation only if the ovules are visibly attached along the margin of the carpel.",
            "A suitable habitat response for the Pride of Barbados plant in the 2023 examiner guide includes garden, forest, farmland or farm; give a specific accepted habitat rather than an unsupported generic answer."
        )),
        WaecBiologySpecimenTask("female-reproductive-system", "Human female reproductive system: front view", "Draw a clear front view from the teacher-provided chart or model. Show both ovaries close to the funnel-shaped ends of the paired oviducts. Do not include kidneys or other urinary organs. Give the diagram a title, use clear single outlines and neat ruled label lines, and follow any size specification stated in the examination question (WAEC has specified 8–10 cm in a past question).", listOf("Two ovaries", "Two oviducts / fallopian tubes", "Fallopian funnels / fimbriae", "Uterus", "Endometrium / uterine lining", "Cervix", "Vagina", "Vulva"), "Explain the functions of the principal structures and show the correct anatomical relationships. State the usual site of fertilisation and the site of implantation.", listOf("Ovaries contain developing oocytes within follicles and secrete oestrogen and progesterone. At ovulation, a secondary oocyte is normally released; it is arrested in metaphase II and completes meiosis II only after sperm entry.", "Fimbriae and the funnel-shaped end of the oviduct help receive the ovulated oocyte.", "The oviduct transports the oocyte; fertilisation commonly occurs in its ampulla.", "The uterus supports embryo implantation and fetal development; the endometrium is the lining in which implantation occurs.", "The cervix is the lower narrow part of the uterus; the vagina receives the penis during intercourse and forms part of the birth canal.", "The vulva comprises the external female genital structures. Keep labels to the reproductive system and do not substitute urinary organs.",
            "WAEC May–June 2018 Paper 2 Question 1(b) required a front view measuring 8–10 cm. Its accepted label set includes the funnel of the oviduct/fallopian funnel and fimbria, two ovaries, oviduct, uterus, uterine lining, cervix, vagina and vulva.",
            "Drawing-quality checks from the examiner guidance: use the correct front view, give a title, draw both ovaries close to the funnel-shaped ends of the oviducts, and use clear ruled label lines. Do not draw the kidneys or present a urinary/urinogenital-system diagram.")),
        WaecBiologySpecimenTask("orange", "Orange: transverse section", "Study a fresh orange and draw a neat transverse section. Identify the rind, fleshy segments and seeds where present; record only structures visible in the supplied specimen.", listOf("Exocarp / flavedo", "Albedo / spongy mesocarp", "Endocarp / juice vesicles", "Segment wall", "Seed (if present)", "Central axis"), "Classify the orange fruit and explain the specialised features of its pericarp.", listOf(
            "Orange is a hesperidium, a specialised berry with a leathery rind and a segmented, juicy interior.",
            "The outer coloured rind (flavedo) is the exocarp and contains oil glands; it is not the edible juice vesicles.",
            "The white spongy layer (albedo) is part of the mesocarp.",
            "The juicy sacs or juice vesicles arise from the endocarp and contain juice; the segments are separated by membranous septa.",
            "Seeds, when present, develop from fertilised ovules; seed number varies among cultivars and fruits.",
            "The fruit develops from a superior ovary; the fleshy pericarp is differentiated into rind and juice-bearing internal regions.",
            "Orange is not a drupe: a drupe has a stony inner layer enclosing a seed, as in coconut."
        )),
        WaecBiologySpecimenTask("coconut", "Coconut: longitudinal section", "Study a mature coconut and draw a longitudinal section. Distinguish the fibrous husk, hard shell, white kernel and central cavity; use the supplied specimen to identify liquid endosperm where present.", listOf("Exocarp", "Fibrous mesocarp / husk", "Hard endocarp / shell", "Solid endosperm / kernel", "Liquid endosperm", "Embryo / germination pore"), "Classify the coconut fruit and relate the visible layers to the pericarp and seed.", listOf(
            "Coconut is a fibrous drupe, not a nut in the strict botanical sense.",
            "The thin outer exocarp covers the fibrous mesocarp (husk); the hard endocarp forms the shell.",
            "The white edible kernel is solid endosperm; the coconut water in an immature or mature fruit is liquid endosperm, not free water inside the fruit.",
            "The embryo is small and lies within the seed near one of the three germination pores ('eyes'); the actual visible position depends on the section.",
            "The pericarp consists of exocarp, mesocarp and endocarp. The hard endocarp protects the seed.",
            "The coconut is a one-seeded fruit in the common cultivated form; the edible kernel and coconut water are seed tissues, not the fruit wall.",
            "Do not label the hard shell as the seed coat: the shell is endocarp, while the seed coat lies inside it."
        )),
        WaecBiologySpecimenTask("chilli", "Chilli pepper: longitudinal section", "Study a fresh chilli pepper and draw a longitudinal section. Show the pericarp, central placenta and attached seeds where visible; do not invent partitions absent from the specimen.", listOf("Exocarp", "Mesocarp", "Endocarp", "Placenta", "Attached seeds", "Calyx / pedicel (if present)"), "Classify the chilli fruit and explain the relationship between its pericarp, placenta and seeds.", listOf(
            "Chilli pepper is a simple fleshy fruit botanically classified as a berry; it develops from the ovary of one flower.",
            "The pericarp is the fruit wall derived from the ovary wall and can be described as exocarp, mesocarp and endocarp where these regions are distinguishable.",
            "The placenta is the tissue inside the ovary to which ovules are attached; after fertilisation, the ovules develop into seeds attached to the placenta.",
            "The seeds contain the embryo and stored food; their number and arrangement vary with the cultivar and fruit.",
            "The calyx may remain attached at the base of the fruit; identify it only if visible.",
            "The fruit is not a root or stem. The fleshy wall is derived from the ovary wall, while the seeds develop from ovules.",
            "Do not assume every chilli section shows identical locule number or seed distribution; describe the specimen supplied."
        ))
    )

    val criteria = listOf(
        BiologyDrawingAssessmentCriterion("observed", "Represents the actual specimen; no invented structures", 2, "Record observable evidence, not an idealised specimen from memory."),
        BiologyDrawingAssessmentCriterion("proportion", "Relative sizes, shapes and positions are credible", 2, "Preserve diagnostic features and spatial relationships."),
        BiologyDrawingAssessmentCriterion("labels", "Required structures are correctly identified", 2, "Labels must point to the correct visible structures."),
        BiologyDrawingAssessmentCriterion("lines", "Uses clear, continuous single lines", 1, "Avoid sketching, repeated outlines and broken decorative strokes."),
        BiologyDrawingAssessmentCriterion("no-shading", "Avoids shading and unnecessary colouring", 1, "Use outlines and relevant internal boundaries rather than artistic effects."),
        BiologyDrawingAssessmentCriterion("label-lines", "Label lines are ruled, neat and do not cross", 1, "Each line should terminate clearly at the structure being named."),
        BiologyDrawingAssessmentCriterion("title", "Provides a specific title and magnification or scale when supplied", 1, "Identify the specimen and view; calculate and disclose magnification or scale when image and actual dimensions are provided.")
    )

    fun calculateMagnification(imageSizeMm: Double, actualSizeMm: Double): Double? =
        if (imageSizeMm.isFinite() && actualSizeMm.isFinite() && imageSizeMm > 0.0 && actualSizeMm > 0.0) {
            imageSizeMm / actualSizeMm
        } else null

    fun score(selectedCriterionIds: Set<String>): Int =
        criteria.filter { it.id in selectedCriterionIds }.sumOf { it.points }

    fun performanceBand(score: Int): String = when {
        score >= 9 -> "Strong practical presentation"
        score >= 7 -> "Good foundation; refine the missed criteria"
        score >= 5 -> "Developing; revise drawing and labelling technique"
        else -> "Needs further practice before examination conditions"
    }
}

internal data class MetamorphosisObservation(
    val day: Int,
    val eggs: Int,
    val larvaeOrNymphs: Int,
    val pupae: Int,
    val adults: Int
) {
    val observedTotal: Int get() = eggs + larvaeOrNymphs + pupae + adults
}

internal data class MetamorphosisDataQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctOption: String,
    val explanation: String,
    val distractorExplanations: Map<String, String>
)

internal data class InsectStageDurationRange(
    val stage: String,
    val minimumDays: Int,
    val maximumDays: Int
)

internal data class InsectDevelopmentReference(
    val species: String,
    val scientificName: String,
    val stages: List<InsectStageDurationRange>,
    val reportedDuration: String,
    val conditions: String,
    val sourceName: String,
    val sourceUrl: String
)

internal object WaecMetamorphosisDataPractice {
    // Deliberately simulated teaching data. These are not published species-development times.
    val butterflyObservations = listOf(
        MetamorphosisObservation(0, 20, 0, 0, 0),
        MetamorphosisObservation(3, 0, 20, 0, 0),
        MetamorphosisObservation(6, 0, 16, 4, 0),
        MetamorphosisObservation(9, 0, 8, 10, 2),
        MetamorphosisObservation(12, 0, 2, 10, 8),
        MetamorphosisObservation(15, 0, 0, 4, 16),
        MetamorphosisObservation(18, 0, 0, 0, 18)
    )
    val cockroachObservations = listOf(
        MetamorphosisObservation(0, 20, 0, 0, 0),
        MetamorphosisObservation(5, 0, 18, 0, 0),
        MetamorphosisObservation(10, 0, 16, 0, 2),
        MetamorphosisObservation(15, 0, 12, 0, 6),
        MetamorphosisObservation(20, 0, 8, 0, 10),
        MetamorphosisObservation(25, 0, 3, 0, 15),
        MetamorphosisObservation(30, 0, 0, 0, 18)
    )

    fun percentage(part: Int, total: Int): Double? =
        if (part < 0 || total <= 0 || part > total) null else part.toDouble() * 100.0 / total

    val sourcedDevelopmentReferences = listOf(
        InsectDevelopmentReference(
            species = "Monarch butterfly",
            scientificName = "Danaus plexippus",
            stages = listOf(
                InsectStageDurationRange("Egg", 2, 5),
                InsectStageDurationRange("Larva", 9, 18),
                InsectStageDurationRange("Chrysalis (pupa)", 6, 14)
            ),
            reportedDuration = "17–37 days from egg to adult, calculated by adding the reported egg, larval and chrysalis stage ranges.",
            conditions = "The U.S. Fish and Wildlife Service figure states that these stage-duration estimates were calculated at approximately 22–32°C. They are not universal values for all butterfly species.",
            sourceName = "U.S. Fish and Wildlife Service, monarch species status assessment",
            sourceUrl = "https://www.fws.gov/sites/default/files/documents/2025-01/ssa_monarch-butterfly_2024.pdf"
        ),
        InsectDevelopmentReference(
            species = "German cockroach",
            scientificName = "Blattella germanica",
            stages = listOf(
                InsectStageDurationRange("Oothecal incubation", 20, 30),
                InsectStageDurationRange("Nymphal development", 40, 60)
            ),
            reportedDuration = "Approximately 70–100 days to adulthood, as reported by NC State Extension.",
            conditions = "NC State Extension separately reports 20–30 days of oothecal incubation, 40–60 days of nymphal development and a further 6–10 days for mating and egg production. These are approximate species-specific figures; do not re-sum the phases as an exact universal duration. Temperature, humidity and social conditions affect development.",
            sourceName = "NC State Extension, Biology and Behavior of the German Cockroach",
            sourceUrl = "https://content.ces.ncsu.edu/biology-behavior-of-the-german-cockroach"
        )
    )

    val questions = listOf(
        MetamorphosisDataQuestion(
            "sequence",
            "Which sequence correctly describes complete metamorphosis in a butterfly?",
            listOf("Egg → larva → pupa → adult", "Egg → nymph → adult", "Egg → pupa → nymph → adult", "Egg → larva → adult"),
            "Egg → larva → pupa → adult",
            "A butterfly passes through an egg, a feeding larva (caterpillar), a pupa (chrysalis) and an adult. The pupa is a distinct stage of complete metamorphosis.",
            mapOf(
                "Egg → nymph → adult" to "This is the general sequence for incomplete metamorphosis, not a butterfly.",
                "Egg → pupa → nymph → adult" to "A butterfly has a larval stage before the pupa; it does not have a nymph stage.",
                "Egg → larva → adult" to "This omits the distinct pupal stage. A butterfly develops through egg, larva, pupa and adult."
            )
        ),
        MetamorphosisDataQuestion(
            "butterfly-percentage",
            "On day 12, 8 of the 20 butterflies in the simulated cohort were adults. What percentage were adults?",
            listOf("8%", "40%", "60%", "20%"),
            "40%",
            "Percentage = (number of adults ÷ total cohort) × 100 = (8 ÷ 20) × 100 = 40%.",
            mapOf(
                "8%" to "This reports the number 8 as a percentage without dividing by the cohort size.",
                "60%" to "This is not supported by 8 adults out of 20; 12/20, not 8/20, would give 60%.",
                "20%" to "The adult fraction is 8/20, which is 0.4 or 40%, not 20%."
            )
        ),
        MetamorphosisDataQuestion(
            "cockroach-percentage",
            "On day 15, 6 cockroaches were adults and 12 were nymphs. Using only the 18 individuals observed that day, what percentage were adults?",
            listOf("25%", "33.3%", "50%", "66.7%"),
            "33.3%",
            "The observed total is 6 + 12 = 18. Adult percentage = (6 ÷ 18) × 100 ≈ 33.3%. The denominator is the individuals observed on that day, not the original 20.",
            mapOf(
                "25%" to "This uses an unsupported denominator of 24. The table reports 18 individuals observed on that day, so the correct calculation is 6 ÷ 18.",
                "50%" to "This would require equal adult and nymph counts; the data show 6 adults and 12 nymphs.",
                "66.7%" to "This uses the 12 nymphs as the numerator. The question asks for adults: 6/18 × 100 ≈ 33.3%."
            )
        ),
        MetamorphosisDataQuestion(
            "cockroach-stage",
            "Which observation supports classifying cockroach development as incomplete metamorphosis?",
            listOf("A pupa occurs between nymph and adult", "The nymph resembles a smaller adult and there is no pupal stage", "The adult develops directly from the egg without moulting", "The egg develops into a larva that forms a chrysalis"),
            "The nymph resembles a smaller adult and there is no pupal stage",
            "Cockroach nymphs generally resemble smaller, wingless versions of the adult and become adult through successive moults. There is no pupal stage.",
            mapOf(
                "A pupa occurs between nymph and adult" to "A distinct pupal stage is characteristic of complete metamorphosis, not cockroaches.",
                "The adult develops directly from the egg without moulting" to "Cockroach nymphs undergo repeated moults before reaching adulthood.",
                "The egg develops into a larva that forms a chrysalis" to "Cockroaches have nymphs rather than larvae and do not form a chrysalis or pupal stage."
            )
        ),
        MetamorphosisDataQuestion(
            "missing-individuals",
            "The simulated cockroach record began with 20 eggs but only 18 adults were observed on day 30. Which conclusion is scientifically justified?",
            listOf("Exactly two died", "Two were not accounted for; the record alone cannot establish why", "All 20 completed development", "The two missing individuals definitely escaped"),
            "Two were not accounted for; the record alone cannot establish why",
            "The observation establishes that 18 adults were recorded. Without tracking the other two, one cannot decide whether they died, escaped, were missed or had another outcome.",
            mapOf(
                "Exactly two died" to "Death is only one possible explanation. The observations do not record the fate of the two missing individuals.",
                "All 20 completed development" to "Only 18 adults were observed; the data do not show that the other two reached adulthood.",
                "The two missing individuals definitely escaped" to "Escape is possible, but the record does not identify what happened to the two unobserved individuals."
            )
        ),
        MetamorphosisDataQuestion(
            "timing",
            "Why should the day numbers in this practice dataset not be treated as fixed development times for every butterfly or cockroach?",
            listOf("Development is affected by species and environmental conditions", "All insects develop at exactly the same rate", "Only the number of eggs affects development", "Food availability has no effect on development"),
            "Development is affected by species and environmental conditions",
            "Development rate varies with species and can be affected by temperature, food availability, humidity and other conditions. The day values here are simulated for practising data interpretation.",
            mapOf(
                "All insects develop at exactly the same rate" to "Insect development is not identical across species or environmental conditions.",
                "Only the number of eggs affects development" to "Egg number does not alone determine developmental rate; species and environmental conditions matter.",
                "Food availability has no effect on development" to "Food availability can affect growth and developmental rate; it is not correct to dismiss it."
            )
        )
    )
}

@Composable
fun WaecBiologySpecimenAssessmentActivity() {
    var selectedTaskId by remember { mutableStateOf(WaecBiologySpecimenAssessment.tasks.first().id) }
    var showMarkingPoints by remember(selectedTaskId) { mutableStateOf(false) }
    val task = WaecBiologySpecimenAssessment.tasks.first { it.id == selectedTaskId }
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    val evidenceDatabase = remember(context) { MeritDatabase(context) }
    val evidenceNoteId = "waec-specimen-evidence-${task.id}"
    val savedEvidence = remember(selectedTaskId) {
        runCatching {
            evidenceDatabase.getNoteBody(evidenceNoteId)
                ?.let(WaecSpecimenEvidenceSubmission::fromStorageString)
        }.getOrNull() ?: WaecSpecimenEvidenceSubmission("", "", "", "", false, emptyList(), 0L)
    }
    var selectedPhotoUri by remember(selectedTaskId) {
        mutableStateOf(savedEvidence.photoUri.takeIf { it.isNotBlank() })
    }
    var observationNotes by remember(selectedTaskId) { mutableStateOf(savedEvidence.observation) }
    var inferenceNotes by remember(selectedTaskId) { mutableStateOf(savedEvidence.inference) }
    var examinerFeedback by remember(selectedTaskId) { mutableStateOf(savedEvidence.feedback) }
    var evidenceSubmitted by remember(selectedTaskId) { mutableStateOf(savedEvidence.submitted) }
    val checkedCriteria = remember(selectedTaskId) {
        androidx.compose.runtime.mutableStateListOf<String>().apply {
            addAll(savedEvidence.checkedCriteria)
        }
    }
    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            selectedPhotoUri = uri.toString()
            evidenceSubmitted = false
        }
    }
    var remainingSeconds by remember(selectedTaskId) { mutableIntStateOf(WaecBiologySpecimenAssessment.practiceDurationSeconds) }
    var isRunning by remember(selectedTaskId) { mutableStateOf(false) }
    var imageSizeMm by remember(selectedTaskId) { mutableStateOf("") }
    var actualSizeMm by remember(selectedTaskId) { mutableStateOf("") }
    var magnificationAnswer by remember(selectedTaskId) { mutableStateOf<String?>(null) }
    val magnification = WaecBiologySpecimenAssessment.calculateMagnification(
        imageSizeMm.toDoubleOrNull() ?: Double.NaN,
        actualSizeMm.toDoubleOrNull() ?: Double.NaN
    )

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1_000)
            remainingSeconds -= 1
        } else if (remainingSeconds == 0) {
            isRunning = false
        }
    }

    val score = WaecBiologySpecimenAssessment.score(checkedCriteria.toSet())
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("WAEC practical practice: timed specimen drawing", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose one station. Draw from the specimen or approved image supplied by your teacher, then use the rubric to self-assess your paper drawing.")
            Text("Specimen station", fontWeight = FontWeight.SemiBold)
            WaecBiologySpecimenAssessment.tasks.forEach { option ->
                FilterChip(selected = selectedTaskId == option.id, onClick = { selectedTaskId = option.id }, label = { Text(option.title) })
            }
            HorizontalDivider()
            Text(task.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(task.instruction)
            Text("Required labels to check", fontWeight = FontWeight.SemiBold)
            Text(task.requiredLabels.joinToString(" • "))
            Text("Biological drawing magnification", fontWeight = FontWeight.SemiBold)
            Text("When the image size and actual specimen size are supplied, convert both measurements to millimetres before calculating: magnification = image size ÷ actual size. Do not invent a scale when no measurement is provided.", style = MaterialTheme.typography.bodySmall)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = imageSizeMm,
                    onValueChange = { imageSizeMm = it.filter { ch -> ch.isDigit() || ch == '.' } },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Image size (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                OutlinedTextField(
                    value = actualSizeMm,
                    onValueChange = { actualSizeMm = it.filter { ch -> ch.isDigit() || ch == '.' } },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Actual size (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }
            Text(
                magnification?.let { "Calculated magnification: %.2f×".format(Locale.US, it) }
                    ?: "Enter two positive measurements to calculate magnification.",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Text("Quick concept check", fontWeight = FontWeight.SemiBold)
            Text("A drawing measures 30 mm while the actual specimen measures 10 mm. What is the magnification?")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("2×", "3×", "0.33×").forEach { choice ->
                    FilterChip(
                        selected = magnificationAnswer == choice,
                        onClick = { magnificationAnswer = choice },
                        label = { Text(choice) }
                    )
                }
            }
            magnificationAnswer?.let { answer ->
                Text(
                    if (answer == "3×") {
                        "Correct. 30 mm ÷ 10 mm = 3. Magnification is a ratio and has no unit."
                    } else {
                        "Not quite. Divide image size by actual size: 30 ÷ 10 = 3. The ratio has no unit; 0.33 reverses the division."
                    },
                    color = if (answer == "3×") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
            Text("Interpretation question", fontWeight = FontWeight.SemiBold)
            Text(task.interpretationPrompt)
            if (task.markingPoints.isNotEmpty()) {
                OutlinedButton(onClick = { showMarkingPoints = !showMarkingPoints }) {
                    Text(if (showMarkingPoints) "Hide marking guide" else "Reveal marking guide")
                }
                if (showMarkingPoints) {
                    Text("Study reference points", fontWeight = FontWeight.SemiBold)
                    task.markingPoints.forEach { point ->
                        Text("• $point", style = MaterialTheme.typography.bodyMedium)
                    }
                    Text("These are study guidance points, not a claim that every item carries a fixed mark in every WAEC paper.", style = MaterialTheme.typography.bodySmall)
                }
            }
            HorizontalDivider()
            Text("Specimen evidence submission", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Attach a clear photograph of your completed drawing. Record what you directly observed separately from the biological inference you made. Evidence is saved on this device; it is not sent to a teacher or examiner.")
            OutlinedButton(
                onClick = {
                    photoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (selectedPhotoUri == null) "Choose drawing photograph" else "Replace drawing photograph") }
            selectedPhotoUri?.let { uri ->
                AsyncImage(
                    model = uri,
                    contentDescription = "Selected specimen drawing evidence",
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    contentScale = ContentScale.Fit
                )
                Text("Drawing photograph attached", color = MaterialTheme.colorScheme.primary)
            }
            OutlinedTextField(
                value = observationNotes,
                onValueChange = { observationNotes = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Observation: what can you directly see?") },
                minLines = 3
            )
            OutlinedTextField(
                value = inferenceNotes,
                onValueChange = { inferenceNotes = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Inference: what does the observation suggest biologically?") },
                minLines = 3
            )
            OutlinedTextField(
                value = examinerFeedback,
                onValueChange = { examinerFeedback = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Feedback notes (after review, if applicable)") },
                minLines = 2
            )
            Button(
                onClick = {
                    val evidence = WaecSpecimenEvidenceSubmission(
                        photoUri = selectedPhotoUri.orEmpty(),
                        observation = observationNotes.trim(),
                        inference = inferenceNotes.trim(),
                        feedback = examinerFeedback.trim(),
                        submitted = true,
                        checkedCriteria = checkedCriteria.toList(),
                        savedAt = System.currentTimeMillis()
                    )
                    evidenceDatabase.saveNote(
                        evidenceNoteId,
                        "bio-reproduction",
                        "Specimen evidence: ${task.title}",
                        evidence.toStorageString()
                    )
                    evidenceSubmitted = true
                },
                enabled = selectedPhotoUri != null && observationNotes.isNotBlank() && inferenceNotes.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (evidenceSubmitted) "Update saved record" else "Save practical record") }
            Text(
                if (evidenceSubmitted) "Practical record saved on this device. If this is for assessment, a teacher/examiner must review the photograph and feedback. The app does not mark it or send it remotely."
                else "To save a practical record, attach a photograph and complete both the observation and inference fields.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider()
            Text("Practice timer: %02d:%02d".format(minutes, seconds), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("The 20-minute duration is a MeritPrep practice setting, not an official WAEC paper allocation.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { isRunning = !isRunning }, enabled = remainingSeconds > 0) {
                    Text(if (isRunning) "Pause" else "Start")
                }
                Button(onClick = {
                    isRunning = false
                    remainingSeconds = WaecBiologySpecimenAssessment.practiceDurationSeconds
                    checkedCriteria.clear()
                    evidenceSubmitted = false
                }) { Text("Reset timer and rubric") }
            }
            if (remainingSeconds == 0) {
                Text("Time is up. Complete the self-assessment, then repeat the station to improve your score.", color = MaterialTheme.colorScheme.error)
            }
            HorizontalDivider()
            Text("Self-marking rubric", fontWeight = FontWeight.Bold)
            Text("Tick a criterion only after checking your completed paper drawing. This is guided self-assessment; the app does not inspect or automatically mark an uploaded drawing.")
            WaecBiologySpecimenAssessment.criteria.forEach { criterion ->
                Column(Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = criterion.id in checkedCriteria,
                            onCheckedChange = { checked ->
                                if (checked) checkedCriteria.add(criterion.id) else checkedCriteria.remove(criterion.id)
                                evidenceSubmitted = false
                            }
                        )
                        Text("${criterion.title} (${criterion.points} ${if (criterion.points == 1) "mark" else "marks"})", fontWeight = FontWeight.Medium)
                    }
                    Text(criterion.rationale, style = MaterialTheme.typography.bodySmall)
                }
            }
            HorizontalDivider()
            Text("Self-assessment score: $score / ${WaecBiologySpecimenAssessment.maximumScore}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(WaecBiologySpecimenAssessment.performanceBand(score), color = MaterialTheme.colorScheme.primary)
            Text("This is a MeritPrep formative rubric, not an official WAEC marking scheme. It does not replace examiner assessment of the actual specimen, drawing or labels.")
        }
    }

    var metamorphosisAnswers by remember {
        mutableStateOf<Map<String, String>>(emptyMap())
    }
    var dataPracticeSeconds by remember { mutableIntStateOf(10 * 60) }
    var dataPracticeRunning by remember { mutableStateOf(false) }
    LaunchedEffect(dataPracticeRunning, dataPracticeSeconds) {
        if (dataPracticeRunning && dataPracticeSeconds > 0) {
            delay(1_000)
            dataPracticeSeconds -= 1
        } else if (dataPracticeSeconds == 0) {
            dataPracticeRunning = false
        }
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Metamorphosis: examination data interpretation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("The following cohort tables are simulated classroom data created for practice. They are not published measurements of the normal development time of either insect.")
            Text("Species-specific reference durations", fontWeight = FontWeight.SemiBold)
            WaecMetamorphosisDataPractice.sourcedDevelopmentReferences.forEach { reference ->
                Text(
                    "${reference.species} (${reference.scientificName}): ${reference.reportedDuration}",
                    fontWeight = FontWeight.SemiBold
                )
                reference.stages.forEach { stage ->
                    Text("• ${stage.stage}: ${stage.minimumDays}–${stage.maximumDays} days")
                }
                Text(reference.conditions, style = MaterialTheme.typography.bodySmall)
                Text("Source: ${reference.sourceName}", style = MaterialTheme.typography.bodySmall)
                TextButton(onClick = { uriHandler.openUri(reference.sourceUrl) }) {
                    Text("Open source reference")
                }
            }
            Text("These reference ranges apply to the named species and stated source conditions. Do not generalise them to every butterfly or cockroach.", style = MaterialTheme.typography.bodySmall)
            Text("Butterfly cohort observations (simulated)", fontWeight = FontWeight.SemiBold)
            Text("Each row records the number observed in each stage on that day.", style = MaterialTheme.typography.bodySmall)
            WaecMetamorphosisDataPractice.butterflyObservations.forEach { row ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Day ${row.day}", fontWeight = FontWeight.SemiBold)
                        Text("Eggs: ${row.eggs}   Larvae: ${row.larvaeOrNymphs}")
                        Text("Pupae: ${row.pupae}   Adults: ${row.adults}")
                    }
                }
            }
            HorizontalDivider()
            Text("Cockroach cohort observations (simulated)", fontWeight = FontWeight.SemiBold)
            Text("Cockroaches develop through eggs in an ootheca, nymphs and adults. They do not have larval or pupal stages.", style = MaterialTheme.typography.bodySmall)
            WaecMetamorphosisDataPractice.cockroachObservations.forEach { row ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text("Day ${row.day}", fontWeight = FontWeight.SemiBold)
                        Text("Eggs in ootheca: ${row.eggs}   Nymphs: ${row.larvaeOrNymphs}")
                        Text("Adults: ${row.adults}")
                    }
                }
            }
            Text("Interpretation guide", fontWeight = FontWeight.SemiBold)
            Text("For a percentage, state the numerator and denominator before multiplying by 100. Use the total individuals actually observed when the question specifies that denominator. Do not infer the fate of unobserved organisms without evidence.")
            Text("MeritPrep timed practice: %02d:%02d".format(dataPracticeSeconds / 60, dataPracticeSeconds % 60), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("The 10-minute limit is a practice setting, not an official WAEC time allocation.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { dataPracticeRunning = !dataPracticeRunning }, enabled = dataPracticeSeconds > 0) {
                    Text(if (dataPracticeRunning) "Pause" else "Start")
                }
                OutlinedButton(onClick = {
                    dataPracticeRunning = false
                    dataPracticeSeconds = 10 * 60
                    metamorphosisAnswers = emptyMap()
                }) { Text("Reset") }
            }
            if (dataPracticeSeconds == 0) {
                Text("Practice time is up. Review the explanations and repeat the questions.", color = MaterialTheme.colorScheme.error)
            }
            HorizontalDivider()
            WaecMetamorphosisDataPractice.questions.forEachIndexed { index, question ->
                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("${index + 1}. ${question.prompt}", fontWeight = FontWeight.SemiBold)
                    question.options.forEach { option ->
                        FilterChip(
                            selected = metamorphosisAnswers[question.id] == option,
                            onClick = { metamorphosisAnswers = metamorphosisAnswers + (question.id to option) },
                            label = { Text(option) }
                        )
                    }
                    metamorphosisAnswers[question.id]?.let { answer ->
                        val correct = answer == question.correctOption
                        Text(
                            if (correct) question.explanation
                            else question.distractorExplanations[answer] ?: "Review the observation table and identify the correct denominator or developmental stage.",
                            color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                if (index < WaecMetamorphosisDataPractice.questions.lastIndex) HorizontalDivider()
            }
            val answered = metamorphosisAnswers.filterKeys { key -> WaecMetamorphosisDataPractice.questions.any { it.id == key } }
            val correctCount = WaecMetamorphosisDataPractice.questions.count { metamorphosisAnswers[it.id] == it.correctOption }
            Text("Practice score: $correctCount / ${WaecMetamorphosisDataPractice.questions.size} (${answered.size} answered)", fontWeight = FontWeight.Bold)
            Text("These are original MeritPrep practice questions, not official WAEC past questions or a WAEC marking scheme.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
