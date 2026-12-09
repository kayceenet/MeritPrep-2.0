package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class HabitatQuadratDataset(
    val habitat: String,
    val targetPlant: String,
    val counts: List<Int>,
    val quadratAreaM2: Double
)

internal val habitatQuadratDatasets = listOf(
    HabitatQuadratDataset("Grassland", "grass tussocks", listOf(12, 9, 15, 8, 11), 0.25),
    HabitatQuadratDataset("Forest floor", "fern shoots", listOf(3, 5, 2, 4, 6), 0.25),
    HabitatQuadratDataset("Pond margin", "emergent sedge shoots", listOf(7, 10, 8, 12, 9), 0.25)
)

internal fun calculateMeanHabitatPlantDensity(counts: List<Int>, quadratAreaM2: Double): Double {
    require(counts.isNotEmpty()) { "At least one quadrat count is required." }
    require(counts.all { it >= 0 }) { "Counts cannot be negative." }
    require(quadratAreaM2 > 0.0) { "Quadrat area must be positive." }
    return counts.average() / quadratAreaM2
}

@Composable
internal fun NaturalHabitatQuadratLab() {
    var selectedHabitat by remember { mutableIntStateOf(0) }
    var collectedQuadrats by remember { mutableIntStateOf(0) }
    val dataset = habitatQuadratDatasets[selectedHabitat]
    val counts = dataset.counts.take(collectedQuadrats)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("VIRTUAL FIELD-SAMPLING LAB", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text("Estimate plant density with quadrats", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Select a habitat, then collect the five simulated quadrat samples. Each quadrat covers 0.25 m². Record every count; do not choose only the densest-looking locations.")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                habitatQuadratDatasets.forEachIndexed { index, item ->
                    FilterChip(
                        selected = selectedHabitat == index,
                        onClick = { selectedHabitat = index; collectedQuadrats = 0 },
                        label = { Text(item.habitat) }
                    )
                }
            }
            Text("Target organism: ${dataset.targetPlant}", fontWeight = FontWeight.SemiBold)
            Text("Sampling record", fontWeight = FontWeight.Bold)
            if (counts.isEmpty()) {
                Text("No quadrats collected yet. Start sampling to reveal the observations.")
            } else {
                counts.forEachIndexed { index, count ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Quadrat ${index + 1}")
                        Text("$count plants", fontWeight = FontWeight.SemiBold)
                    }
                }
                val mean = counts.average()
                val density = calculateMeanHabitatPlantDensity(counts, dataset.quadratAreaM2)
                Text("Mean count = ${String.format("%.2f", mean)} plants per quadrat")
                Text("Estimated density = mean count ÷ quadrat area = ${String.format("%.1f", density)} plants m⁻²", fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { if (collectedQuadrats < dataset.counts.size) collectedQuadrats++ },
                enabled = collectedQuadrats < dataset.counts.size,
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (collectedQuadrats < dataset.counts.size) "Collect quadrat ${collectedQuadrats + 1}" else "All five quadrats collected") }
            if (collectedQuadrats == dataset.counts.size) {
                Text("Interpretation: this is an estimate for the sampled area, not a complete count of the habitat. More randomly located quadrats and repeated surveys improve representativeness.", color = MaterialTheme.colorScheme.primary)
            }
            Text("Method limitation: these are simulated teaching data. Real fieldwork must define the sampling boundary, use random or systematic placement, keep quadrat area constant and record date, time and habitat conditions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun NaturalHabitatFieldStudyProject() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("ASSESSED FIELD INVESTIGATION PROJECT", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text("Compare plant distribution across a habitat gradient", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Research question: Does the abundance or percentage cover of a selected plant differ between two or more zones of a familiar habitat?")
            Text("1. Define the study area and identify one target plant reliably. Describe the habitat, boundary, date, time and weather. Do not uproot plants or disturb wildlife.")
            Text("2. State a testable hypothesis and identify the independent variable (habitat zone or measured environmental gradient) and dependent variable (plant count, density or percentage cover). Keep quadrat size and counting rules consistent.")
            Text("3. Use random quadrat positions within each zone, or a transect with equally spaced quadrats where a gradient is being studied. Collect at least five replicates per zone. Record every raw count; do not record only averages.")
            Text("4. Calculate mean abundance. For density, use mean count ÷ quadrat area. For percentage cover, estimate the area occupied by the target plant ÷ total quadrat area × 100%. Include units and show one worked calculation.")
            Text("5. Present a labelled results table and an appropriate graph. Compare zones, describe variation and avoid claiming that one factor caused a difference if other variables were not controlled.")
            Text("6. Evaluate sampling bias, sample size, species identification, seasonal effects and possible confounding factors. Suggest one improvement and one follow-up measurement such as soil moisture, light intensity or pH.")
            Text("Submit: research question, hypothesis, site description, sampling map or transect sketch, raw replicate data, calculations, graph, interpretation, limitations, improvements and safety statement.")
            Text("Assessment guide • 20 marks: question and hypothesis 2; method and sampling design 4; raw data and table 3; calculations and graph 4; interpretation using evidence 3; evaluation and improvements 3; safety and presentation 1.")
        }
    }
}
