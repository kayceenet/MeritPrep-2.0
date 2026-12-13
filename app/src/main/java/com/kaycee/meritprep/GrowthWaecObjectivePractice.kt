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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal object GrowthWaecAssessmentRoutes {
    val objectivePracticeTopicIds = setOf("bio-growth")

    fun hasObjectivePractice(topicId: String): Boolean = topicId in objectivePracticeTopicIds
}

internal data class GrowthWaecObjectiveQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val answerIndex: Int,
    val explanation: String,
    val distractorExplanations: Map<Int, String>
)

internal object GrowthWaecObjectiveBank {
    val questions = listOf(
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-01",
            "Which measurement gives the most reliable indication of an increase in plant material when water content varies?",
            listOf("Fresh mass only", "Dry mass", "Leaf colour", "Number of leaves only"),
            1,
            "Dry mass excludes most variable water content and is therefore a more reliable measure of accumulated organic and mineral material.",
            mapOf(0 to "Fresh mass changes when tissues gain or lose water, even if the amount of plant material has not changed.", 2 to "Leaf colour may indicate health or pigment changes but does not quantify total growth.", 3 to "Leaf number is one possible growth measure, but it does not measure the size or mass of the whole plant.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-02",
            "During which phase of the cell cycle is nuclear DNA replicated before mitosis?",
            listOf("G1 phase", "S phase", "G2 phase", "Cytokinesis"),
            1,
            "DNA synthesis occurs in the S phase of interphase. Each chromosome is replicated to form two sister chromatids joined at a centromere.",
            mapOf(0 to "G1 is a growth and normal-activity phase before DNA synthesis.", 2 to "G2 follows DNA replication and prepares the cell for division; it is not the main DNA synthesis phase.", 3 to "Cytokinesis divides the cytoplasm after nuclear division.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-03",
            "A normal mitotic division of a diploid body cell usually produces",
            listOf("four haploid cells", "two genetically similar diploid cells", "two genetically different haploid cells", "one diploid and one haploid cell"),
            1,
            "Mitosis normally produces two daughter cells with the same chromosome number as the parent cell and very similar genetic information, barring mutation.",
            mapOf(0 to "Four haploid products are typical of meiosis, not mitosis.", 2 to "Haploid products and genetic variation are associated with meiosis.", 3 to "Mitosis does not normally halve chromosome number or produce one haploid product.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-04",
            "The region of a young root where cells are actively produced by mitosis is the",
            listOf("root-hair region", "apical meristem", "mature xylem", "root cap alone"),
            1,
            "The apical meristem just behind the root cap contains actively dividing cells that produce new cells for primary growth.",
            mapOf(0 to "Root hairs occur mainly in the maturation region and increase absorption surface area.", 2 to "Mature xylem conducts water and minerals; its cells are not the main actively dividing population.", 3 to "The root cap protects the tip; the meristem lies immediately behind it.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-05",
            "An increase in the length of cells behind the root apical meristem occurs mainly in the region of",
            listOf("cell division", "elongation", "maturation only", "root-cap formation"),
            1,
            "Newly formed cells increase in length in the elongation region, contributing to the increase in root length.",
            mapOf(0 to "The division region produces new cells by mitosis; marked length increase occurs mainly behind it.", 2 to "Maturation is where cells specialise and root hairs may develop; it follows the elongation region.", 3 to "The root cap protects the growing tip and is not the main cell-elongation region.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-06",
            "In epigeal germination, the cotyledons are raised above the soil mainly by elongation of the",
            listOf("radicle", "hypocotyl", "epicotyl", "testa"),
            1,
            "In epigeal germination the hypocotyl elongates and lifts the cotyledons above the soil surface; bean is a common example.",
            mapOf(0 to "The radicle develops into the primary root; it does not lift the cotyledons.", 2 to "Epicotyl elongation is associated with hypogeal germination, where cotyledons remain below ground.", 3 to "The testa is the seed coat and does not elongate to raise cotyledons.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-07",
            "Which statement correctly describes hypogeal germination?",
            listOf("The hypocotyl raises the cotyledons above the soil", "The cotyledons remain below the soil while the epicotyl elongates", "The radicle does not emerge", "The seedling develops without respiration"),
            1,
            "In hypogeal germination the epicotyl elongates while cotyledons remain below the soil; pea and maize are common examples.",
            mapOf(0 to "This describes epigeal germination, not hypogeal germination.", 2 to "The radicle normally emerges and forms the root in both germination types.", 3 to "Respiration is required to release energy for embryo growth in both types.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-08",
            "The first major role of water absorbed by a dry viable seed is to",
            listOf("provide chlorophyll", "initiate imbibition and reactivate metabolism", "replace the stored food", "stop aerobic respiration"),
            1,
            "Water uptake by imbibition rehydrates tissues, activates metabolism and enables enzymes to mobilise stored food reserves.",
            mapOf(0 to "Chlorophyll develops in green tissues later; water does not supply chlorophyll.", 2 to "Water does not replace stored food; it helps mobilise reserves already present in the seed.", 3 to "Water supports germination metabolism; oxygen is required for normal aerobic respiration.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-09",
            "A seed in waterlogged soil may fail to germinate normally because",
            listOf("oxygen diffusion to the seed is reduced", "water prevents imbibition", "all seeds require bright light", "the radicle changes into the plumule"),
            0,
            "Waterlogging fills air spaces in soil and slows oxygen diffusion. Reduced oxygen limits aerobic respiration and energy supply.",
            mapOf(1 to "Water is required for imbibition; the problem in waterlogged soil is often poor aeration rather than lack of water.", 2 to "Many seeds germinate in darkness using stored food; light requirements vary among species.", 3 to "The radicle develops into the root and the plumule develops into the shoot; they do not change into one another.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-10",
            "A young shoot bends towards light because auxin",
            listOf("accumulates on the illuminated side and stops all growth", "accumulates on the shaded side and promotes greater cell elongation", "destroys cells on the shaded side", "is converted into chlorophyll"),
            1,
            "In a young shoot exposed to one-sided light, auxin becomes more concentrated on the shaded side and promotes greater elongation there. The shoot bends towards the light.",
            mapOf(0 to "The key response is greater auxin effect on the shaded side, not the illuminated side.", 2 to "The bending results from differential cell elongation, not deliberate destruction of cells.", 3 to "Auxin is a growth regulator; it is not converted into chlorophyll.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-11",
            "Which statement best explains why a root bends downwards during positive gravitropism?",
            listOf("Auxin on the lower side promotes faster root-cell elongation", "Auxin on the lower side inhibits elongation, so the upper side grows faster", "Gravity stops cell division on both sides", "The root grows towards light"),
            1,
            "In roots, relatively high auxin concentrations inhibit cell elongation. The upper side elongates more than the lower side, causing the root to bend downwards.",
            mapOf(0 to "This describes the usual elongation response in shoots, not roots; root tissues are more sensitive to auxin inhibition.", 2 to "Differential elongation, rather than complete cessation of cell division, explains the bending.", 3 to "Growth towards light is phototropism; positive gravitropism is growth in the direction of gravity.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-12",
            "The vascular cambium contributes to secondary growth by producing",
            listOf("secondary xylem inwards and secondary phloem outwards", "cork only", "root hairs and epidermis", "primary xylem outwards and primary phloem inwards"),
            0,
            "The vascular cambium produces secondary xylem towards the inside and secondary phloem towards the outside, increasing stem or root thickness.",
            mapOf(1 to "Cork is produced by cork cambium (phellogen), not vascular cambium.", 2 to "Root hairs and epidermis are associated with primary tissues and differentiation, not the vascular cambium.", 3 to "The stated directions and tissue types are incorrect; vascular cambium adds secondary tissues.")
        ),
        GrowthWaecObjectiveQuestion(
            "growth-waec-obj-13",
            "Which is a recognised agricultural use of a synthetic auxin?",
            listOf("Selective control of broad-leaved weeds in cereal crops", "Replacing oxygen in waterlogged soil", "Making every seed germinate without water", "Replacing ethylene as the natural fruit-ripening gas"),
            0,
            "Some synthetic auxins, such as 2,4-D, are used as selective herbicides to control broad-leaved weeds in cereal crops when correctly applied. Other auxin preparations can promote rooting in cuttings or reduce premature fruit drop in selected crops.",
            mapOf(1 to "Auxins do not supply oxygen or correct poor soil aeration; waterlogged soil can restrict oxygen diffusion.", 2 to "Water is required for imbibition and seed metabolism. Auxin cannot replace water.", 3 to "Ethylene is the gaseous plant hormone strongly associated with fruit ripening; synthetic auxins have different agricultural uses.")
        )
    )
}

@Composable
fun GrowthWaecObjectivePractice() {
    val selected = remember { mutableStateMapOf<String, Int>() }
    val checked = remember { mutableStateMapOf<String, Boolean>() }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("WAEC OBJECTIVE PRACTICE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("13 original MeritPrep questions. Select an answer and check it to see the correct explanation and why each alternative is unsuitable. These are not reproduced WAEC past questions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        GrowthWaecObjectiveBank.questions.forEachIndexed { index, question ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("Question ${index + 1}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    Text(question.prompt, style = MaterialTheme.typography.titleMedium)
                    question.options.forEachIndexed { optionIndex, option ->
                        OutlinedButton(
                            onClick = { selected[question.id] = optionIndex; checked.remove(question.id) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = checked[question.id] != true
                        ) {
                            Text((if (selected[question.id] == optionIndex) "●  " else "○  ") + option)
                        }
                    }
                    if (checked[question.id] != true) {
                        Button(
                            onClick = { if (selected[question.id] != null) checked[question.id] = true },
                            enabled = selected[question.id] != null,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Check answer") }
                    } else {
                        val answerCorrect = selected[question.id] == question.answerIndex
                        Text(if (answerCorrect) "Correct" else "Review this answer", fontWeight = FontWeight.Bold, color = if (answerCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                        Text("Correct answer: ${question.options[question.answerIndex]}", fontWeight = FontWeight.SemiBold)
                        Text(question.explanation)
                        question.options.forEachIndexed { optionIndex, option ->
                            if (optionIndex != question.answerIndex) {
                                Text("Why not ${option}: ${question.distractorExplanations.getValue(optionIndex)}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Button(onClick = { checked.remove(question.id) }, modifier = Modifier.fillMaxWidth()) {
                            Text("Try again")
                        }
                    }
                }
            }
        }
        Text("Score: ${checked.keys.count { id -> selected[id] == GrowthWaecObjectiveBank.questions.first { it.id == id }.answerIndex }} / ${checked.size} checked", fontWeight = FontWeight.SemiBold)
    }
}
