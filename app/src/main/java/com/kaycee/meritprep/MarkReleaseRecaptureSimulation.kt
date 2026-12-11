package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

internal val markReleaseRecaptureConceptChecks = listOf(
    Triple(
        "If M and C remain fixed but fewer marked animals are recaptured, what happens to the Lincoln–Petersen estimate?",
        listOf(
            "The estimate decreases because the denominator becomes smaller.",
            "The estimate increases because R is the denominator.",
            "The estimate remains unchanged.",
            "The estimate becomes zero."
        ),
        1
    ),
    Triple(
        "Which field condition violates the closed-population assumption between capture occasions?",
        listOf(
            "Marks remain visible and recognisable.",
            "Marked animals mix back into the population.",
            "Animals immigrate into or emigrate from the study area.",
            "Every animal has a similar chance of capture."
        ),
        2
    )
)

internal fun markReleaseRecaptureConceptFeedback(questionIndex: Int, selectedIndex: Int): String {
    if (questionIndex !in markReleaseRecaptureConceptChecks.indices) return "Unknown question."
    val question = markReleaseRecaptureConceptChecks[questionIndex]
    if (selectedIndex !in question.second.indices) return "Choose one of the available answers."
    return when (questionIndex) {
        0 -> when (selectedIndex) {
            1 -> "Correct: with M and C fixed, a smaller R makes M × C ÷ R larger."
            0 -> "A smaller denominator makes the quotient larger, not smaller."
            2 -> "The estimate changes because R is the denominator; it does not remain constant."
            else -> "For positive M, C and R, the estimate remains positive; it does not become zero."
        }
        else -> when (selectedIndex) {
            2 -> "Correct: immigration or emigration changes the population between samples, violating the closed-population assumption."
            0 -> "Visible marks are required so marked animals can still be recognised at recapture."
            1 -> "Marked animals must mix back into the population before the second sample."
            else -> "A similar chance of capture for each animal is an assumption of the method, not a violation."
        }
    }
}

/** Lincoln–Petersen estimate for two samples from a closed, well-mixed population. */
internal fun estimatePopulationByMarkReleaseRecapture(
    markedInFirstSample: Int,
    totalInSecondSample: Int,
    markedRecaptured: Int
): Double? {
    if (markedInFirstSample <= 0 || totalInSecondSample <= 0 || markedRecaptured <= 0) return null
    if (markedRecaptured > markedInFirstSample || markedRecaptured > totalInSecondSample) return null
    return markedInFirstSample.toDouble() * totalInSecondSample.toDouble() / markedRecaptured.toDouble()
}

@Composable
internal fun MarkReleaseRecaptureSimulationCard() {
    var markedText by remember { mutableStateOf("40") }
    var secondSampleText by remember { mutableStateOf("50") }
    var recapturedText by remember { mutableStateOf("10") }
    var selectedConceptAnswers by remember { mutableStateOf(emptyMap<Int, Int>()) }

    val marked = markedText.toIntOrNull()
    val secondSample = secondSampleText.toIntOrNull()
    val recaptured = recapturedText.toIntOrNull()
    val estimate = if (marked != null && secondSample != null && recaptured != null) {
        estimatePopulationByMarkReleaseRecapture(marked, secondSample, recaptured)
    } else null

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual investigation: mark–release–recapture", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("This extension method estimates a mobile animal population when a complete count is impractical. It supplements the core population-density lesson; confirm its relevance against the applicable examination syllabus. Enter the first marked sample, the size of the second sample and the number of marked animals found again.")
            Text("The starting values are illustrative model inputs, not observations from a real field study.", style = MaterialTheme.typography.bodySmall)
            OutlinedTextField(
                value = markedText,
                onValueChange = { markedText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Marked and released in first sample (M)") },
                singleLine = true
            )
            OutlinedTextField(
                value = secondSampleText,
                onValueChange = { secondSampleText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Total animals in second sample (C)") },
                singleLine = true
            )
            OutlinedTextField(
                value = recapturedText,
                onValueChange = { recapturedText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Marked animals recaptured (R)") },
                singleLine = true
            )
            if (estimate != null && marked != null && secondSample != null && recaptured != null) {
                Text("Estimated population: ${"%.1f".format(Locale.UK, estimate)} animals", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("N = (M × C) ÷ R = ($marked × $secondSample) ÷ $recaptured = ${"%.1f".format(Locale.UK, estimate)}")
                Text("Interpretation: the marked animals form an estimated fraction R/C of the second sample. If the marked group mixed randomly with the population, that fraction approximates M/N.")
            } else {
                Text("Use positive whole numbers. The recaptured marked count must not exceed either sample size, and R must be greater than zero.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            Text("Assumptions to examine", fontWeight = FontWeight.SemiBold)
            Text("• The population is approximately closed between samples: births, deaths, immigration and emigration are negligible.")
            Text("• Marks remain visible and are not lost between capture occasions.")
            Text("• Marking does not harm animals or change their survival, behaviour or chance of recapture.")
            Text("• Marked animals mix back into the population before the second sample.")
            Text("• Every animal has a reasonably similar chance of capture.")
            Text("A very small R makes the estimate highly sensitive to one animal. The result is an estimate, not an exact census. Real fieldwork must use ethical, species-appropriate handling and marking.")
            Text("Check your understanding", fontWeight = FontWeight.SemiBold)
            markReleaseRecaptureConceptChecks.forEachIndexed { questionIndex, question ->
                Text(question.first, fontWeight = FontWeight.SemiBold)
                question.second.forEachIndexed { optionIndex, option ->
                    OutlinedButton(
                        onClick = { selectedConceptAnswers = selectedConceptAnswers + (questionIndex to optionIndex) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(option) }
                }
                selectedConceptAnswers[questionIndex]?.let { selected ->
                    Text(
                        markReleaseRecaptureConceptFeedback(questionIndex, selected),
                        color = if (selected == question.third) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                    )
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Try changing R while keeping M and C constant.", style = MaterialTheme.typography.bodySmall)
                Text("R = 0: undefined", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
