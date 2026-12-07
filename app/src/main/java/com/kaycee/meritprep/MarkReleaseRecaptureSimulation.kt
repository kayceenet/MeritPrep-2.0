package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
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

    val marked = markedText.toIntOrNull()
    val secondSample = secondSampleText.toIntOrNull()
    val recaptured = recapturedText.toIntOrNull()
    val estimate = if (marked != null && secondSample != null && recaptured != null) {
        estimatePopulationByMarkReleaseRecapture(marked, secondSample, recaptured)
    } else null

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual investigation: mark–release–recapture", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("This method estimates a mobile animal population when a complete count is impractical. Enter the first marked sample, the size of the second sample and the number of marked animals found again.")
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
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Try changing R while keeping M and C constant.", style = MaterialTheme.typography.bodySmall)
                Text("R = 0: undefined", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
