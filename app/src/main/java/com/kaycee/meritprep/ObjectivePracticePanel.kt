package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.AssessmentEngine
import com.kaycee.meritprep.data.AssessmentQuestion

internal fun objectivePracticeChipLabel(objectiveId: String): String {
    val number = if (objectiveId.startsWith("jamb-bio-")) objectiveId.substringAfterLast("-o") else objectiveId.substringAfterLast("-")
    return when {
        objectiveId.startsWith("jamb-bio-") -> "JAMB • Objective $number"
        objectiveId.startsWith("waec-bio-a-") -> "WAEC • Strand $number"
        else -> "Objective $number"
    }
}

/**
 * Objective-focused revision using only questions with explicit learning-outcome mappings.
 * This practice is deliberately separate from the full-topic mastery quiz:
 * selecting one objective must never reduce the questions used for lesson unlocking.
 */
@Composable
internal fun ObjectivePracticePanel(
    topicId: String,
    questions: List<AssessmentQuestion>
) {
    if (questions.isEmpty() || questions.any { it.syllabusObjectiveIds.isEmpty() }) return

    val objectiveIds = remember(questions) { AssessmentEngine.objectiveIds(questions) }
    if (objectiveIds.isEmpty()) return
    val isWaecSectionA = remember(questions) {
        questions.any { question -> question.syllabusObjectiveIds.any { it.startsWith("waec-bio-a-") } }
    }

    var selectedObjectiveId by remember(topicId) { mutableStateOf(objectiveIds.first()) }
    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(if (isWaecSectionA) "Practise by WAEC Section A content strand" else "Practise by syllabus objective", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                if (isWaecSectionA) "These short labels organise a focused WAEC Section A reproduction drill; they are internal content-strand keys, not official WAEC syllabus codes. This drill does not unlock the next lesson." else "Only questions with explicit syllabus-objective mappings appear here; unmapped questions remain in the full-topic mastery quiz. This focused practice does not unlock the next lesson.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                objectiveIds.forEach { objectiveId ->
                    val label = objectivePracticeChipLabel(objectiveId)
                    FilterChip(
                        selected = selectedObjectiveId == objectiveId,
                        onClick = { selectedObjectiveId = objectiveId },
                        label = { Text(label) }
                    )
                }
            }
            val selectedQuestions = remember(questions, selectedObjectiveId) {
                AssessmentEngine.forObjective(questions, selectedObjectiveId)
            }
            key(topicId, selectedObjectiveId) {
                ObjectivePracticeSession(selectedQuestions)
            }
        }
    }
}

@Composable
private fun ObjectivePracticeSession(questions: List<AssessmentQuestion>) {
    val presentedQuestions = remember(questions) {
        questions.shuffled().map { AssessmentEngine.present(it) }
    }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableIntStateOf(-1) }
    var answerChecked by remember { mutableStateOf(false) }
    var correctAnswers by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    if (presentedQuestions.isEmpty()) {
        Text("No questions are currently mapped to this objective.")
        return
    }

    if (finished) {
        Text("Objective practice complete", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Text("$correctAnswers / ${presentedQuestions.size} correct")
        OutlinedButton(onClick = {
            questionIndex = 0
            selectedOption = -1
            answerChecked = false
            correctAnswers = 0
            finished = false
        }) { Text("Practise this objective again") }
        return
    }

    val question = presentedQuestions[questionIndex]
    Text("Question ${questionIndex + 1} of ${presentedQuestions.size}", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
    ScientificContent(question.prompt, style = MaterialTheme.typography.bodyLarge)
    question.options.forEachIndexed { index, option ->
        OutlinedButton(
            onClick = { if (!answerChecked) selectedOption = index },
            enabled = !answerChecked,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = if (selectedOption == index) MaterialTheme.colorScheme.secondaryContainer
                else MaterialTheme.colorScheme.surface
            )
        ) {
            ScientificText(
                (('A' + index) + ".  " + option),
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
    if (answerChecked) {
        val correct = selectedOption == question.correctPresentedIndex
        Text(
            if (correct) "Correct" else "Review the explanation",
            color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
            fontWeight = FontWeight.Bold
        )
        ScientificContent(question.explanation, style = MaterialTheme.typography.bodyMedium)
        if (question.distractorExplanations.isNotEmpty()) {
            Text("Why the other options are incorrect", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            question.distractorExplanations.toSortedMap().forEach { (optionIndex, feedback) ->
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        (('A' + optionIndex) + ". " + question.options[optionIndex]),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    ScientificContent(feedback, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        Button(
            onClick = {
                if (questionIndex < presentedQuestions.lastIndex) {
                    questionIndex++
                    selectedOption = -1
                    answerChecked = false
                } else {
                    finished = true
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (questionIndex == presentedQuestions.lastIndex) "Finish objective practice" else "Next question") }
    } else {
        Button(
            onClick = {
                if (selectedOption == question.correctPresentedIndex) correctAnswers++
                answerChecked = true
            },
            enabled = selectedOption >= 0,
            modifier = Modifier.fillMaxWidth()
        ) { Text("Check answer") }
    }
}
