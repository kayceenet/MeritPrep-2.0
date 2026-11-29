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
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Illustrative five-minute teaching model; coefficients are not field measurements. */
internal fun soilWaterModel(volumeMl: Float, soilType: String): Pair<Float, Float> {
    val fraction = when (soilType.lowercase()) {
        "sand" -> 0.82f
        "clay" -> 0.28f
        else -> 0.58f
    }
    val drained = volumeMl.coerceAtLeast(0f) * fraction
    return drained to (volumeMl.coerceAtLeast(0f) - drained)
}

@Composable
internal fun SoilInfiltrationVirtualLab() {
    var selected by remember { mutableStateOf("Loam") }
    var volume by remember { mutableFloatStateOf(250f) }
    var run by remember { mutableStateOf(false) }
    val result = soilWaterModel(volume, selected)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual investigation: soil water movement", style = MaterialTheme.typography.titleLarge)
            Text("Question: how does soil texture affect the amount of water that drains through a sample in a fixed five-minute model?")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Sand", "Loam", "Clay").forEach { type ->
                    FilterChip(selected == type, onClick = { selected = type; run = false }, label = { Text(type) })
                }
            }
            Text("Water added: ${volume.toInt()} mL")
            Slider(value = volume, onValueChange = { volume = it; run = false }, valueRange = 100f..500f)
            Text("Keep the sample volume, container, packing and observation time constant. Change only the soil type.")
            Button(onClick = { run = true }, modifier = Modifier.fillMaxWidth()) { Text("Run five-minute model") }
            if (run) {
                Text("Simulated drainage: ${result.first.toInt()} mL", style = MaterialTheme.typography.titleMedium)
                Text("Simulated water remaining in sample: ${result.second.toInt()} mL")
                Text("Interpretation: the model assigns faster drainage to sand and slower drainage to clay. Actual results depend on particle-size distribution, aggregation, compaction, initial moisture and pore connectivity.")
            }
            Text("Scientific limitation: the fractions are illustrative teaching parameters, not universal measured infiltration rates. In a real practical, collect equal-mass or equal-volume samples, use the same apparatus and timing, repeat trials, measure drainage and report the method and uncertainty.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun SoilConservationFieldProject() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Field project: diagnose and protect a vulnerable soil", style = MaterialTheme.typography.titleLarge)
            Text("Choose a safe school garden, farm edge or accessible bare-ground site. Do not excavate unstable slopes or collect contaminated soil.")
            Text("1. Site description: record land use, slope, vegetation cover, visible runoff paths and recent rainfall.")
            Text("2. Soil observations: compare surface colour, texture by feel, litter cover, compaction and visible erosion. Do not identify fertility from colour alone.")
            Text("3. Evidence: photograph or sketch sheet, rill or gully erosion; measure a short transect and record the method and units.")
            Text("4. Intervention: select a suitable measure such as mulch, cover crop, contour strip, controlled access or a windbreak. Explain why it fits the identified hazard.")
            Text("5. Evaluation: state one measurable indicator to revisit after rainfall, such as exposed soil area, sediment collected in a safe runoff tray or survival of planted ground cover.")
            Text("Submission: labelled site sketch, observation table, identified degradation process, justified conservation plan, limitations and a short conclusion.")
            Text("Safety and validity: obtain permission, avoid polluted or waterlogged sites, use gloves when handling soil, wash hands, and do not claim that one observation proves long-term improvement.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
