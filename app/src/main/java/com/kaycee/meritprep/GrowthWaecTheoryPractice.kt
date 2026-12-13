package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.MeritDatabase

internal data class GrowthWaecTheoryTask(
    val id: String,
    val prompt: String,
    val marks: Int,
    val markingPoints: List<String>
) {
    val totalAwardedMarks: Int get() = markingPoints.sumOf { point ->
        Regex("""\[(\d+) marks?\]""").find(point)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    }
}

internal object GrowthWaecTheoryBank {
    val tasks = listOf(
        GrowthWaecTheoryTask(
            id = "growth-waec-01",
            prompt = " (a) Define growth in a living organism. (2 marks)\n(b) Distinguish between growth and development, giving one example of each. (4 marks)",
            marks = 6,
            markingPoints = listOf(
                "[2 marks] Growth is a permanent or irreversible increase in size, volume, dry mass or cell number, resulting from net production and accumulation of cellular material.",
                "[2 marks] Growth is a quantitative increase measurable by size or mass; development is the wider qualitative change in form and function during the life cycle.",
                "[1 mark] Valid growth example, such as an increase in seedling dry mass or root length.",
                "[1 mark] Valid development example, such as metamorphosis of a tadpole into a frog."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-02",
            prompt = "Describe the external conditions required for normal germination of a viable, non-dormant seed. Explain the role of each condition and state why waterlogged soil may inhibit germination. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Water is absorbed by imbibition and rehydrates the embryo and seed tissues.",
                "[1 mark] Water activates enzymes and permits stored food to be mobilised into soluble substances.",
                "[1 mark] Oxygen is required for aerobic respiration.",
                "[1 mark] Respiration releases energy for embryo growth and cell division.",
                "[1 mark] A suitable temperature permits enzyme activity and normal metabolic reactions.",
                "[1 mark] Temperature requirements vary among species; extremes may slow metabolism or damage enzymes and the embryo.",
                "[1 mark] Waterlogging fills soil air spaces and reduces oxygen diffusion to the seed.",
                "[1 mark] Oxygen shortage restricts aerobic respiration and may lead to poor germination or decay."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-03",
            prompt = "Compare epigeal and hypogeal germination under the headings: elongating embryonic axis, position of cotyledons and one example. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] Epigeal germination involves elongation of the hypocotyl.",
                "[1 mark] Its cotyledons are lifted above the soil surface.",
                "[1 mark] Correct example: bean or castor.",
                "[1 mark] Hypogeal germination involves elongation of the epicotyl.",
                "[1 mark] Its cotyledons remain below the soil surface.",
                "[1 mark] Correct example: pea or maize."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-04",
            prompt = " (a) State three roles of mitosis in living organisms. (3 marks)\n(b) Give three paired differences between mitosis and meiosis. (6 marks)",
            marks = 9,
            markingPoints = listOf(
                "[1 mark] Mitosis supports growth by increasing cell number.",
                "[1 mark] Mitosis replaces worn-out or damaged cells and supports tissue repair.",
                "[1 mark] Mitosis enables asexual reproduction in many eukaryotes.",
                "[2 marks] Mitosis has one nuclear division, whereas meiosis has two successive nuclear divisions.",
                "[2 marks] Mitosis usually produces two daughter cells with the parental chromosome number, whereas meiosis usually produces four haploid products with half the parental chromosome number.",
                "[2 marks] Homologous chromosomes do not pair in mitosis; they pair in prophase I of meiosis, when crossing over can occur between non-sister chromatids."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-05",
            prompt = "A group of seedlings grown under the same conditions had the following mean dry masses: week 1 = 0.40 g, week 2 = 0.85 g, week 3 = 1.80 g and week 4 = 2.05 g. (a) Calculate the percentage increase in dry mass from week 1 to week 3. (b) Calculate the mean increase in dry mass per week over that interval. (c) Compare the growth over weeks 3–4 with the earlier interval and suggest one biological explanation. (7 marks)",
            marks = 7,
            markingPoints = listOf(
                "[1 mark] Percentage increase = (final dry mass − initial dry mass) ÷ initial dry mass × 100.",
                "[1 mark] Increase from week 1 to week 3 = 1.80 g − 0.40 g = 1.40 g.",
                "[1 mark] Percentage increase = (1.40 ÷ 0.40) × 100 = 350%.",
                "[1 mark] The elapsed interval from week 1 to week 3 is two weeks.",
                "[1 mark] Mean increase = 1.40 g ÷ 2 weeks = 0.70 g week⁻¹.",
                "[1 mark] Mean increase from week 3 to week 4 is 0.25 g week⁻¹, below the earlier 0.70 g week⁻¹; the rate therefore fell by 0.45 g week⁻¹.",
                "[1 mark] A valid explanation, such as increasing competition, nutrient or light limitation, or developmental change."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-06",
            prompt = "Explain how unequal distribution of auxin causes a young shoot to bend towards one-sided light. Then explain how differential auxin effects contribute to a root bending downwards in response to gravity. (7 marks)",
            marks = 7,
            markingPoints = listOf(
                "[1 mark] Auxin is produced mainly in young shoot tissues, including the shoot apex.",
                "[1 mark] Unilateral light causes auxin to become more concentrated on the shaded side of a young shoot.",
                "[1 mark] In shoots, auxin promotes cell elongation at suitable concentrations.",
                "[1 mark] Cells on the shaded side elongate more, so the shoot bends towards the light: positive phototropism.",
                "[1 mark] Gravity causes auxin to accumulate on the lower side of a root.",
                "[1 mark] In roots, a relatively high auxin concentration inhibits cell elongation, so cells on the upper side elongate more.",
                "[1 mark] The root bends downwards, showing positive gravitropism; root and shoot tissues respond differently to auxin."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-07",
            prompt = "Describe how a student can examine a longitudinal section of a young root tip to identify the regions of cell division, elongation and differentiation. State one identifying feature and one function of each region. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Use a suitable prepared longitudinal section and begin observation under low power before increasing magnification.",
                "[1 mark] Identify the apical meristem immediately behind the root cap as the region of cell division.",
                "[1 mark] Meristematic cells are small, closely packed and have dense cytoplasm; they divide by mitosis.",
                "[1 mark] Identify the elongation region behind the meristem by its increasingly long cells.",
                "[1 mark] Cell enlargement in this region increases root length and pushes the tip through the soil.",
                "[1 mark] Identify the differentiation or maturation region further from the tip, where tissues become specialised.",
                "[1 mark] Root hairs may be visible in the maturation region and increase the surface area for absorption.",
                "[1 mark] Make a large, clear labelled biological drawing or plan as instructed, using clean unshaded lines and straight label lines; state magnification or scale and label only structures actually observed."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-08",
            prompt = "A young woody dicot stem increases in girth as it matures. (a) Name the two lateral meristems involved in secondary growth. (2 marks) (b) Explain the contribution of the vascular cambium to the increase in girth. (3 marks) (c) State the products of cork cambium and explain their protective role. (3 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Vascular cambium is one lateral meristem involved in secondary growth.",
                "[1 mark] Cork cambium (phellogen) is the other lateral meristem involved in secondary growth.",
                "[1 mark] Vascular cambium divides to produce secondary xylem towards the inside.",
                "[1 mark] It produces secondary phloem towards the outside.",
                "[1 mark] Accumulation of secondary vascular tissues increases stem or root thickness; secondary xylem forms wood.",
                "[1 mark] Cork cambium produces cork (phellem) towards the outside.",
                "[1 mark] In many plants it also produces phelloderm towards the inside; these tissues form part of the periderm.",
                "[1 mark] Cork cells are suberised and help reduce water loss and protect older stems and roots as the epidermis is replaced or disrupted."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-09",
            prompt = "Using a prepared longitudinal section of a young shoot apex, describe how to identify the shoot apical meristem, elongation region and differentiation region. State how each contributes to primary growth. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] Begin under low power and locate the shoot apex and young leaf primordia.",
                "[1 mark] The shoot apical meristem is a compact region of small, closely packed cells near or between the young leaf primordia; its cells divide by mitosis.",
                "[1 mark] Mitosis in the apical meristem produces new cells for the developing stem and leaves.",
                "[1 mark] Below the apex, cells enlarge and elongate, increasing the length of young internodes and the shoot axis.",
                "[1 mark] Further below, cells differentiate into specialised epidermal, ground and vascular tissues.",
                "[1 mark] These divisions, elongation and differentiation produce primary growth, increasing shoot length and forming primary tissues."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-10",
            prompt = "Describe three agricultural applications of auxins or synthetic auxin analogues. Include one application in weed control and one in vegetative propagation. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] A synthetic auxin herbicide such as 2,4-D can be used at a suitable labelled rate.",
                "[1 mark] It selectively controls susceptible broad-leaved weeds in cereal crops under the appropriate conditions.",
                "[1 mark] IBA or NAA preparations can be applied to suitable stem cuttings.",
                "[1 mark] These auxins promote adventitious-root initiation and improve vegetative propagation.",
                "[1 mark] In selected crops, carefully timed auxin treatment can reduce premature fruit drop or influence fruit set and harvest management.",
                "[1 mark] The response depends on crop species, developmental stage and concentration; excessive or poorly timed treatment can cause abnormal growth or injury."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-11",
            prompt = "Explain the fate of starch, oil and protein stored in the endosperm of a germinating castor seed. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] Amylases hydrolyse starch into soluble sugars such as maltose and glucose.",
                "[1 mark] The soluble sugars are transported to the embryo and used in respiration to release energy for growth.",
                "[1 mark] Lipases hydrolyse stored oils into fatty acids and glycerol.",
                "[1 mark] The products of lipid breakdown are metabolised, including in respiration, to supply energy for germination.",
                "[1 mark] Proteases hydrolyse stored proteins into amino acids.",
                "[1 mark] Amino acids are used to synthesise new proteins and form cells and tissues in the growing radicle and plumule."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-12",
            prompt = "Describe the sequence of epigeal germination in a bean from water absorption until the seedling begins independent photosynthesis. Include the role of the hypocotyl hook. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] The dry seed absorbs water by imbibition, swells and the testa softens and splits.",
                "[1 mark] The radicle emerges first through the seed coat or micropyle.",
                "[1 mark] The radicle grows downwards to form the primary root; lateral roots may develop.",
                "[1 mark] The hypocotyl elongates and forms a curved or hook-like region.",
                "[1 mark] The elongating hypocotyl hook carries the cotyledons above the soil surface.",
                "[1 mark] The hook helps protect the plumule as the seedling pushes through the soil.",
                "[1 mark] The hypocotyl straightens, the cotyledons separate and the plumule develops into the shoot.",
                "[1 mark] Foliage leaves expand and photosynthesis begins; stored reserves are used and the cotyledons may later shrivel."
            )
        )
    )
}

@Composable
fun GrowthSyllabusScopeCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Syllabus scope: JAMB and WAEC", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("JAMB UTME — Growth (Topic 8)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Core requirements: meaning of growth; seed germination and the conditions necessary for germination; applying germination conditions to plant growth; and distinguishing epigeal from hypogeal germination.")
            Text("WAEC WASSCE — Growth and Development", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("The working WAEC syllabus copy also specifies cell division (mitosis), enlargement and differentiation; increase in dry weight, size/length and cell number; fastest-growing regions in plants; growth hormones and auxins; tropisms; primary and secondary growth; and development. Nigeria-specific hormonal coordination also covers modern agricultural applications of auxins, including crop growth, harvest management and weed control. WAEC practical evidence also includes seed anatomy, food-reserve tests and the fate of stored food during germination. The syllabus calls for root/shoot-tip observation and microscopic study of growth regions.")
            Text("Cross-topic placement", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Meiosis belongs with reproduction/heredity rather than being counted as a JAMB Growth objective. JAMB also places tropic movements under Support and Movement and plant hormones under Coordination and Control. These links are taught here where they clarify growth, then mapped to their proper syllabus entries.")
            Text("Primary JAMB source: JAMB IBASS Biology syllabus, Topic 8 (Growth): https://ibass.jamb.gov.ng/static/media/Biology.0075e70afd357d7a39ae.pdf", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("WAEC mapping status: provisional. The detailed growth items above follow the working WASSCE Biology syllabus copy, but the current primary WAEC Biology syllabus document has not yet been obtained and checked. Do not treat this mapping as officially verified until that source audit is complete.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun GrowthWaecTheoryPractice() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("WAEC EXAM PRACTICE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("Objective and theory practice are separated because they test different examination skills. All items are original MeritPrep practice, not reproduced past questions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        GrowthWaecObjectivePractice()
        Text("WAEC THEORY PRACTICE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Write and save your response before revealing the marking guide. Saved answers remain on this device. The marking points are a MeritPrep learning guide, not an official WAEC marking scheme.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        GrowthWaecTheoryBank.tasks.forEachIndexed { index, task ->
            GrowthWaecTheoryTaskCard(task, index, database)
        }
    }
}

@Composable
private fun GrowthWaecTheoryTaskCard(
    task: GrowthWaecTheoryTask,
    index: Int,
    database: MeritDatabase
) {
    val noteId = "waec-theory-${task.id}"
    val restoredResponse = remember(task.id) { database.getNoteBody(noteId).orEmpty() }
    var response by remember(task.id) { mutableStateOf(restoredResponse) }
    var saved by remember(task.id) { mutableStateOf(restoredResponse.isNotBlank()) }
    var revealed by remember(task.id) { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Structured task ${index + 1}", fontWeight = FontWeight.Bold)
                Text("${task.marks} marks", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            }
            Text(task.prompt, style = MaterialTheme.typography.bodyLarge)
            OutlinedTextField(
                value = response,
                onValueChange = { response = it; saved = false; revealed = false },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
                label = { Text("Your answer") },
                placeholder = { Text("Write a structured response. Use correct biological terms and show each calculation where required.") }
            )
            Button(
                onClick = {
                    database.saveNote(noteId, "bio-growth", "WAEC theory · ${task.id}", response)
                    saved = true
                },
                enabled = response.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save answer")
            }
            if (saved) {
                Text("Answer saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            }
            OutlinedButton(
                onClick = { revealed = !revealed },
                enabled = response.isNotBlank() && saved,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (revealed) "Hide marking guide" else "Reveal marking guide")
            }
            if (revealed) {
                Text("Marking guide", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                task.markingPoints.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
                Text("Award up to ${task.marks} marks. Accept scientifically correct equivalent wording; do not award the same point twice.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
