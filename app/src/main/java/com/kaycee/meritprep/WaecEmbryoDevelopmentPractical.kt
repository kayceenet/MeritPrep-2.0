package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class WaecEmbryoStage(
    val id: String,
    val name: String,
    val diagnosticFeature: String,
    val biologicalExplanation: String,
    val drawingInstruction: String
)

internal data class WaecEmbryoSequenceQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val answer: String,
    val explanation: String,
    val distractorExplanations: Map<String, String>
)

internal data class WaecEmbryoDrawingCriterion(
    val id: String,
    val description: String,
    val marks: Int,
    val guidance: String
)

internal object WaecEmbryoDevelopmentPractical {
    val dicotStages = listOf(
        WaecEmbryoStage("zygote", "Zygote", "One diploid cell formed after fusion of the male gamete and egg.",
            "The zygote is diploid (2n). Its first division is commonly asymmetric, establishing an apical cell lineage that contributes to the embryo proper and a basal lineage that contributes to the suspensor.",
            "Draw one cell and label it as the diploid zygote. Do not draw a multicellular embryo at this point."),
        WaecEmbryoStage("proembryo", "Proembryo", "Early multicellular embryo; apical and basal lineages are distinguishable.",
            "Repeated mitotic divisions produce the proembryo. In many dicots, basal-cell derivatives form a suspensor that helps position the embryo and supports transfer of nutrients; apical-cell derivatives form most of the embryo proper.",
            "Show the small developing embryo and suspensor as separate structures where the reference chart identifies them."),
        WaecEmbryoStage("globular", "Globular stage", "The embryo proper is approximately spherical.",
            "Continued cell division and tissue patterning produce a rounded embryo. The outer protoderm and internal tissue regions begin to become distinguishable. The suspensor may remain attached during this stage.",
            "Use a rounded outline. Add a suspensor only if it is visible in the supplied reference."),
        WaecEmbryoStage("heart", "Heart-shaped stage (typical dicot)", "Two cotyledon primordia give the embryo a two-lobed outline.",
            "The cotyledon primordia develop on opposite sides of the shoot end. Their appearance gives many dicot embryos a heart-shaped outline. This named heart stage is not a universal stage in monocot embryogenesis.",
            "Draw two distinct cotyledon primordia and the central embryonic axis. Keep the two lobes symmetrical only when the specimen supports it."),
        WaecEmbryoStage("torpedo", "Torpedo stage (typical dicot)", "The embryo elongates and the cotyledons and embryonic axis become more distinct.",
            "The cotyledons and embryonic axis elongate. The developing shoot and root poles become more clearly organised. The exact outline varies among species.",
            "Draw an elongated embryo. Identify cotyledons and the embryonic axis where visible; do not invent vascular details."),
        WaecEmbryoStage("mature", "Mature dicot embryo", "Two cotyledons and a differentiated embryonic axis are present.",
            "A mature dicot embryo commonly has two cotyledons, a plumule, hypocotyl and radicle. Food may be stored in the cotyledons, in the endosperm, or in both, depending on the species.",
            "Label cotyledons, plumule, hypocotyl and radicle only when each structure is represented in the supplied chart or specimen.")
    )

    val monocotStages = listOf("Zygote", "Proembryo", "Globular stage", "Scutellar stage", "Coleoptilar stage", "Mature monocot embryo")
    val monocotStageDetails = listOf(
        WaecEmbryoStage("mono-zygote", "Zygote", "A diploid cell formed after fertilisation.",
            "The zygote is the first cell of the new sporophyte generation. It divides mitotically to establish the early embryo.",
            "Show one diploid cell; do not label a scutellum or protective sheath at this stage."),
        WaecEmbryoStage("mono-proembryo", "Proembryo", "An early multicellular embryo produced by mitotic divisions.",
            "The apical region contributes to the embryo proper. Basal-cell derivatives may form a suspensor, although its organisation is less conspicuous than in many dicot examples.",
            "Draw the early multicellular form shown in the chart and label only structures that are visible."),
        WaecEmbryoStage("mono-globular", "Globular stage", "The young embryo has a rounded outline.",
            "Cell division and tissue differentiation continue. The embryo axis begins to become organised; this stage precedes the specialised monocot cotyledon and protective sheath features.",
            "Use a rounded outline and retain the orientation shown by the reference chart."),
        WaecEmbryoStage("scutellar", "Scutellar stage", "The single cotyledon differentiates as the scutellum.",
            "The scutellum is the monocot cotyledon. In maize it functions in absorption and transfer of stored endosperm nutrients to the developing embryo during germination.",
            "Show the scutellum as one cotyledon, not as a pair of dicot cotyledons."),
        WaecEmbryoStage("coleoptilar", "Coleoptilar stage", "The shoot and root regions and their protective sheaths become distinct.",
            "The coleoptile encloses and protects the plumule; the coleorhiza surrounds and protects the radicle. These structures assist emergence during germination.",
            "Label coleoptile around the plumule and coleorhiza around the radicle where the chart shows them."),
        WaecEmbryoStage("mono-mature", "Mature monocot embryo", "One scutellum is associated with a differentiated embryo axis.",
            "A mature maize embryo includes the scutellum, plumule, radicle, coleoptile and coleorhiza. The endosperm commonly remains as a major food reserve in the maize grain.",
            "Label scutellum, plumule, radicle, coleoptile and coleorhiza only where each is visible.")
    )

    val questions = listOf(
        WaecEmbryoSequenceQuestion("sequence-1", "In the typical dicot sequence, which stage follows the zygote?",
            listOf("Globular stage", "Proembryo", "Heart-shaped stage", "Mature embryo"), "Proembryo",
            "The zygote divides mitotically. The early multicellular product is the proembryo.",
            mapOf("Globular stage" to "The globular form develops after further divisions of the proembryo.",
                "Heart-shaped stage" to "The heart-shaped form appears later when cotyledon primordia develop in many dicots.",
                "Mature embryo" to "The mature embryo forms after further growth and differentiation.")),
        WaecEmbryoSequenceQuestion("sequence-2", "Which feature identifies the globular stage?",
            listOf("Two cotyledon lobes", "A rounded embryo proper", "A fully differentiated plumule and radicle", "A single scutellum"), "A rounded embryo proper",
            "The embryo proper is approximately spherical at the globular stage.",
            mapOf("Two cotyledon lobes" to "Two visible cotyledon primordia characterise the typical dicot heart-shaped stage.",
                "A fully differentiated plumule and radicle" to "These structures are clearer in later development and the mature embryo.",
                "A single scutellum" to "The scutellum is the specialised single cotyledon of a monocot embryo.")),
        WaecEmbryoSequenceQuestion("sequence-3", "Why is a typical dicot embryo described as heart-shaped at one stage?",
            listOf("The endosperm surrounds it", "Two cotyledon primordia form two lobes", "The suspensor becomes circular", "The radicle divides into two"), "Two cotyledon primordia form two lobes",
            "The two cotyledon primordia produce the characteristic two-lobed outline.",
            mapOf("The endosperm surrounds it" to "Endosperm may surround or nourish the embryo, but it does not create the heart-shaped outline.",
                "The suspensor becomes circular" to "The suspensor is associated with early embryo development; its shape does not define the heart stage.",
                "The radicle divides into two" to "The radicle is the embryonic root pole; it does not divide to form the two lobes.")),
        WaecEmbryoSequenceQuestion("sequence-4", "Which sequence is characteristic of the named stages commonly taught for maize embryogenesis?",
            listOf("Proembryo → globular → scutellar → coleoptilar", "Proembryo → heart → torpedo → two cotyledons",
                "Globular → pupa → scutellar → adult", "Zygote → seedling → flower → fruit"),
            "Proembryo → globular → scutellar → coleoptilar",
            "Monocot embryogenesis in maize is commonly described using proembryo, globular, scutellar and coleoptilar stages.",
            mapOf("Proembryo → heart → torpedo → two cotyledons" to "This is a simplified dicot-oriented sequence and incorrectly assigns two cotyledons to maize.",
                "Globular → pupa → scutellar → adult" to "Pupa and adult are insect life-cycle terms, not plant embryo stages.",
                "Zygote → seedling → flower → fruit" to "A seedling, flower and fruit are later plant life-cycle structures, not successive embryo stages.")),
        WaecEmbryoSequenceQuestion("sequence-5", "What is the correct function of the suspensor in many dicot embryos?",
            listOf("It becomes the seed coat", "It helps position the embryo and supports nutrient transfer", "It forms the two cotyledons", "It produces pollen grains"),
            "It helps position the embryo and supports nutrient transfer",
            "The suspensor helps position the developing embryo and provides a route that supports nutrient transfer during early development.",
            mapOf("It becomes the seed coat" to "The seed coat develops from the ovule integuments, not the suspensor.",
                "It forms the two cotyledons" to "Cotyledons arise from the embryo proper, not from the suspensor.",
                "It produces pollen grains" to "Pollen develops in the anther; the suspensor is part of early embryo development.")),
        WaecEmbryoSequenceQuestion("sequence-6", "Which statement about the mature monocot embryo is correct?",
            listOf("It normally has two cotyledons", "Its single cotyledon is called the scutellum",
                "It develops a heart-shaped stage identical to a dicot", "It has no embryonic shoot or root"),
            "Its single cotyledon is called the scutellum",
            "The monocot embryo has one cotyledon, commonly called the scutellum; the embryo axis includes the shoot and root regions.",
            mapOf("It normally has two cotyledons" to "Two cotyledons are characteristic of dicot embryos, not monocots.",
                "It develops a heart-shaped stage identical to a dicot" to "The typical heart-shaped stage is associated with two cotyledon primordia in dicots; monocots follow a different named sequence.",
                "It has no embryonic shoot or root" to "The monocot embryo has a plumule and radicle, commonly protected by the coleoptile and coleorhiza."))
    )

    val drawingCriteria = listOf(
        WaecEmbryoDrawingCriterion("sequence", "Stages are arranged in the correct developmental order", 2, "Use arrows from an earlier stage to the next stage; do not reverse the sequence."),
        WaecEmbryoDrawingCriterion("shape", "Each stage has its diagnostic outline", 2, "Distinguish rounded globular, two-lobed dicot heart stage and elongated torpedo stage."),
        WaecEmbryoDrawingCriterion("labels", "Relevant structures are correctly labelled", 2, "Use the labels shown in the supplied chart, such as suspensor, cotyledon, plumule and radicle."),
        WaecEmbryoDrawingCriterion("proportion", "Relative sizes and positions are credible", 2, "Keep the embryonic axis, cotyledons and suspensor in their correct relative positions."),
        WaecEmbryoDrawingCriterion("presentation", "Clear single outlines, title and neat ruled label lines", 2, "Avoid shading, sketching and crossing label lines; state whether the chart is dicot or monocot.")
    )

    fun sequence(isMonocot: Boolean): List<String> = if (isMonocot) monocotStages else dicotStages.map { it.name }

    fun scoreDrawing(checkedCriterionIds: Set<String>): Int =
        drawingCriteria.filter { it.id in checkedCriterionIds }.sumOf { it.marks }
}

@Composable
internal fun WaecEmbryoDevelopmentPracticalActivity() {
    var monocot by remember { mutableStateOf(false) }
    var selectedStage by remember { mutableIntStateOf(0) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var answered by remember { mutableIntStateOf(0) }
    var correct by remember { mutableIntStateOf(0) }
    var quizComplete by remember { mutableStateOf(false) }
    var checkedCriteria by remember { mutableStateOf(setOf<String>()) }
    var slideReference by remember { mutableStateOf("") }
    var slideStageObserved by remember { mutableStateOf("") }
    var slideFeaturesObserved by remember { mutableStateOf("") }
    var slideDrawingLabels by remember { mutableStateOf("") }
    var slideObservationRecorded by remember { mutableStateOf(false) }

    val stageModels = if (monocot) WaecEmbryoDevelopmentPractical.monocotStageDetails else WaecEmbryoDevelopmentPractical.dicotStages
    val stages = stageModels.map { it.name }
    val questions = WaecEmbryoDevelopmentPractical.questions
    val question = questions[questionIndex]
    val stageDetails = stageModels.getOrNull(selectedStage)

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Supplementary practical: interpret an embryo-development chart", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("This is an enrichment extension for developmental reasoning, not a claim that every named plant-embryo stage is an explicit WAEC objective. The stage explorer is a text reference, not a microscope image. Use a teacher-provided or textbook chart when practising specimen interpretation; in an examination, draw only what is shown in the supplied chart or specimen.")

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(!monocot, { monocot = false; selectedStage = 0 }, { Text("Typical dicot") })
                FilterChip(monocot, { monocot = true; selectedStage = 0 }, { Text("Maize / monocot") })
            }
            Text(if (monocot) "Monocot pathway: the scutellar and coleoptilar stages replace the named dicot heart/torpedo sequence in this teaching comparison."
                else "Typical dicot pathway: the heart-shaped stage reflects the formation of two cotyledon primordia.",
                style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)

            Text("Developmental sequence", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            stages.forEachIndexed { index, name -> Text("${index + 1}. $name", style = MaterialTheme.typography.bodyLarge) }

            if (stageDetails != null) {
                HorizontalDivider()
                Text("Stage explorer", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    stageModels.forEachIndexed { index, _ ->
                        FilterChip(selectedStage == index, { selectedStage = index }, { Text("${index + 1}") })
                    }
                }
                Text(stageDetails.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(stageDetails.diagnosticFeature)
                Text(stageDetails.biologicalExplanation)
                Text("Drawing instruction: ${stageDetails.drawingInstruction}", style = MaterialTheme.typography.bodySmall)
            }

            HorizontalDivider()
            Text("Prepared-slide observation record", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Use an actual teacher-provided prepared slide and microscope. The stage explorer is a study aid, not a substitute for observing the slide. Record only structures you can see; if a feature is unclear, say so rather than guessing.")
            OutlinedTextField(
                value = slideReference,
                onValueChange = { slideReference = it; slideObservationRecorded = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Slide or specimen reference") },
                singleLine = true
            )
            OutlinedTextField(
                value = slideStageObserved,
                onValueChange = { slideStageObserved = it; slideObservationRecorded = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Stage identified from the slide") },
                minLines = 1
            )
            OutlinedTextField(
                value = slideFeaturesObserved,
                onValueChange = { slideFeaturesObserved = it; slideObservationRecorded = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Visible features and evidence") },
                minLines = 3
            )
            OutlinedTextField(
                value = slideDrawingLabels,
                onValueChange = { slideDrawingLabels = it; slideObservationRecorded = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Structures labelled in your drawing") },
                minLines = 2
            )
            Button(
                onClick = { slideObservationRecorded = true },
                enabled = slideReference.isNotBlank() && slideStageObserved.isNotBlank() &&
                    slideFeaturesObserved.isNotBlank() && slideDrawingLabels.isNotBlank()
            ) { Text("Record slide observation") }
            if (slideObservationRecorded) {
                Text(
                    "Observation recorded in this activity session: $slideReference · $slideStageObserved",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            HorizontalDivider()
            if (!quizComplete) {
                Text("Chart interpretation checkpoint ${questionIndex + 1} of ${questions.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(question.prompt)
                question.options.forEach { option ->
                    FilterChip(selectedAnswer == option, { if (selectedAnswer == null) selectedAnswer = option }, { Text(option) }, enabled = selectedAnswer == null)
                }
                val answer = selectedAnswer
                if (answer != null) {
                    val isCorrect = answer == question.answer
                    Text(if (isCorrect) "Correct. ${question.explanation}"
                        else "Not quite. ${question.distractorExplanations[answer] ?: question.explanation}",
                        color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                    Button(onClick = {
                        answered += 1
                        if (isCorrect) correct += 1
                        if (questionIndex < questions.lastIndex) {
                            questionIndex += 1
                            selectedAnswer = null
                        } else {
                            quizComplete = true
                        }
                    }) { Text(if (questionIndex == questions.lastIndex) "Complete checkpoints" else "Next checkpoint") }
                }
            } else {
                Text("Checkpoint set complete", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("You answered $answered of ${questions.size} questions. Correct answers: $correct. Review the explanations, then retry to practise again.")
                Button(onClick = {
                    questionIndex = 0
                    selectedAnswer = null
                    answered = 0
                    correct = 0
                    quizComplete = false
                }) { Text("Retry all checkpoints") }
            }
            Text("Answered: $answered · Correct: $correct", style = MaterialTheme.typography.bodySmall)

            HorizontalDivider()
            Text("Practical drawing self-assessment (10 marks)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Using the stage explorer and a teacher-provided or textbook reference chart, draw the developmental sequence on paper. Use the pathway selected above. Then assess your work against these criteria. This checklist does not inspect or automatically mark a photograph.")
            WaecEmbryoDevelopmentPractical.drawingCriteria.forEach { criterion ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = criterion.id in checkedCriteria, onCheckedChange = { checked ->
                        checkedCriteria = if (checked) checkedCriteria + criterion.id else checkedCriteria - criterion.id
                    })
                    Column(Modifier.weight(1f)) {
                        Text("${criterion.description} (${criterion.marks} marks)", fontWeight = FontWeight.SemiBold)
                        Text(criterion.guidance, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            Text("Self-assessment score: ${WaecEmbryoDevelopmentPractical.scoreDrawing(checkedCriteria)} / 10", fontWeight = FontWeight.Bold)
            Text("Examiner's reminder: a neat drawing is not enough if the developmental order or biological structures are wrong. State whether the chart represents a dicot or monocot.", style = MaterialTheme.typography.bodySmall)
        }
    }
}
