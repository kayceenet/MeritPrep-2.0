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
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

/** One quadrat count is the number of individuals of the selected species inside that quadrat. */
data class QuadratSamplingSummary(
    val quadratsSampled: Int,
    val occupiedQuadrats: Int,
    val totalIndividuals: Int,
    val meanIndividualsPerQuadrat: Double,
    val estimatedDensityPerSquareMetre: Double,
    val frequencyPercent: Double
)

/**
 * Summarises a simple quadrat survey.
 *
 * Density is estimated as total individuals divided by total sampled area.
 * Frequency is the percentage of sampled quadrats in which the species occurs.
 * This estimate assumes the quadrats represent the study area; sampling design and
 * organism detectability still affect how representative the estimate is.
 */
object QuadratSamplingAnalysis {
    fun summarise(counts: List<Int>, quadratAreaSquareMetres: Double): QuadratSamplingSummary {
        require(counts.isNotEmpty()) { "At least one quadrat must be sampled." }
        require(counts.all { it >= 0 }) { "A quadrat count cannot be negative." }
        require(quadratAreaSquareMetres.isFinite() && quadratAreaSquareMetres > 0.0) {
            "Quadrat area must be a finite value greater than zero."
        }

        val occupied = counts.count { it > 0 }
        val total = counts.sum()
        val sampledArea = counts.size * quadratAreaSquareMetres
        return QuadratSamplingSummary(
            quadratsSampled = counts.size,
            occupiedQuadrats = occupied,
            totalIndividuals = total,
            meanIndividualsPerQuadrat = total.toDouble() / counts.size,
            estimatedDensityPerSquareMetre = total / sampledArea,
            frequencyPercent = occupied.toDouble() / counts.size * 100.0
        )
    }
}

@Composable
internal fun EcologyQuadratSamplingLab() {
    val counts = remember { mutableStateListOf(5, 4, 0, 6, 3) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    val quadratArea = 0.25
    val summary = remember(counts.toList()) { QuadratSamplingAnalysis.summarise(counts.toList(), quadratArea) }

    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Virtual field lab: quadrat sampling", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "A field team places five 0.5 m × 0.5 m quadrats in a grassland and counts individuals of one plant species. " +
                    "The starting counts below are simulated observations. Change them to investigate how density and frequency respond."
            )
            Text("Each quadrat covers 0.25 m². Adjust the observed count in each quadrat.")
            counts.forEachIndexed { index, count ->
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("Quadrat ${index + 1}", fontWeight = FontWeight.SemiBold)
                        Text("$count individuals", style = MaterialTheme.typography.bodyMedium)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(onClick = { if (counts[index] > 0) counts[index]-- }) { Text("−") }
                        Button(onClick = { if (counts[index] < 50) counts[index]++ }) { Text("+") }
                    }
                }
            }
            OutlinedButton(onClick = {
                counts.clear()
                counts.addAll(listOf(5, 4, 0, 6, 3))
                selectedAnswer = -1
            }) { Text("Reset simulated observations") }

            Text("Calculated results", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Total individuals: ${summary.totalIndividuals}")
            Text("Total sampled area: ${formatEcologyNumber(counts.size * quadratArea)} m²")
            Text("Mean per quadrat: ${formatEcologyNumber(summary.meanIndividualsPerQuadrat)}")
            Text(
                "Estimated density: ${formatEcologyNumber(summary.estimatedDensityPerSquareMetre)} individuals/m²",
                fontWeight = FontWeight.Bold
            )
            Text(
                "Frequency: ${formatEcologyNumber(summary.frequencyPercent)}% " +
                    "(${summary.occupiedQuadrats} of ${summary.quadratsSampled} quadrats occupied)",
                fontWeight = FontWeight.Bold
            )
            Text(
                "Density = total individuals ÷ total sampled area. " +
                    "Frequency = (occupied quadrats ÷ total quadrats) × 100."
            )
            Text(
                "Interpretation: a quadrat with zero individuals contributes to the sampled area and denominator, " +
                    "but not to the occupied-quadrat count. Frequency describes how widely the species occurs across samples; " +
                    "density describes the number of individuals per unit area."
            )

            androidx.compose.material3.HorizontalDivider()
            Text("Concept check", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("If a species occurs in 4 out of 5 quadrats, what is its frequency?")
            listOf(40, 60, 80, 100).forEach { option ->
                OutlinedButton(
                    onClick = { selectedAnswer = option },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("$option%") }
            }
            if (selectedAnswer != -1) {
                Text(
                    if (selectedAnswer == 80) {
                        "Correct. Frequency = (4 ÷ 5) × 100 = 80%. The number of individuals inside each occupied quadrat does not change this frequency."
                    } else {
                        "Not quite. Count the quadrats containing at least one individual: (4 ÷ 5) × 100 = 80%. Frequency is not the total number of organisms."
                    },
                    color = if (selectedAnswer == 80) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }

            androidx.compose.material3.HorizontalDivider()
            Text("Field project: map a local plant population", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                "1. Choose a safe, accessible grassland or school compound and define the study boundary. " +
                    "2. Select a plant species that can be identified consistently. " +
                    "3. Place at least ten equal-sized quadrats using random coordinates or a systematic transect. " +
                    "4. Record the number of individuals in every quadrat, including zero counts. " +
                    "5. Calculate density and frequency, then compare two zones or sampling dates. " +
                    "6. Present a labelled site sketch, raw results table, calculations and a conclusion."
            )
            Text(
                "Quality controls: keep quadrat size constant, avoid choosing only dense patches, record the sampling method, " +
                    "repeat the survey where possible, and do not claim that one environmental factor caused a distribution pattern from correlation alone.",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                "Model boundary: this offline activity teaches sampling calculations using simulated counts. " +
                    "It does not measure a real site or replace field observations.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun formatEcologyNumber(value: Double): String =
    String.format(Locale.US, "%.2f", value).trimEnd('0').trimEnd('.')
