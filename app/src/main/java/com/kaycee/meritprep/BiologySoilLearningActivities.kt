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
internal val soilConservationProjectRubric = listOf(
    "Aim, site description and a focused investigation question" to 2,
    "Fair method, sampling plan, controlled conditions and repeat observations" to 4,
    "Complete raw observations, units, labelled site sketch and clear table" to 4,
    "Correct vegetation-cover calculations and presentation of results" to 3,
    "Evidence-based diagnosis of the soil degradation process" to 4,
    "Conservation measure matched to the site and scientifically justified" to 4,
    "Conclusion, limitations and a realistic follow-up evaluation" to 3,
    "Permission, field safety and responsible handling of soil" to 2
)

@Composable
internal fun SoilConservationFieldProject() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Field project: diagnose and protect a vulnerable soil", style = MaterialTheme.typography.titleLarge)
            Text("Investigation question: which of three comparable points along a safe school-garden or farm-edge transect shows the greatest exposure to soil degradation, and which conservation measure best addresses the evidence?")
            Text("Aim: collect repeatable field observations, identify the likely degradation process and design a conservation response. Do not excavate unstable slopes, enter flowing drainage channels or collect contaminated soil.")

            Text("Apparatus and preparation", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            Text("A 1 m × 1 m quadrat divided into 25 equal cells, measuring tape, pegs or markers, notebook, pencil, gloves and a phone or camera if permitted. A simple slope-measuring tool is optional. Obtain teacher or landowner permission before entering or marking the site.")

            Text("Method", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            listOf(
                "Select three safe sampling points along a short transect. Record the date, recent weather, land use and whether the ground is sloping or nearly level.",
                "Place the same quadrat at each point. Use one consistent rule: count a cell as vegetated only when live plant cover occupies more than half of that cell.",
                "Record the number of vegetated cells out of 25. Also record litter cover, exposed soil, visible runoff paths and any sheet, rill or gully erosion. Describe soil texture by feel only as an estimate; do not claim laboratory precision.",
                "Repeat the observation at each point using the same quadrat size and counting rule. Do not move the quadrat selectively to obtain a preferred result.",
                "Calculate vegetation cover for each point: (vegetated cells ÷ 25) × 100. Under the stated two-category rule, estimated bare-ground percentage is 100 − vegetation-cover percentage.",
                "Use the pattern of observations to identify the most likely degradation risk. Distinguish particle removal by erosion from downward movement of dissolved nutrients by leaching; do not diagnose salinity or compaction without supporting evidence.",
                "Recommend a measure that matches the identified process: mulch or cover crops for exposed surfaces, contour strips or terraces for slope runoff, windbreaks for wind erosion, controlled grazing for vegetation loss, or suitable drainage and irrigation management where salinity or waterlogging is established."
            ).forEachIndexed { index, step -> Text("${index + 1}. $step") }

            Text("Observation record", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            Text("For each point, record: sample point; slope description or measured angle; vegetated cells / 25; vegetation cover (%); estimated bare ground (%); litter cover; visible erosion type; soil-texture estimate; and relevant site notes. Include units for every measurement.")

            Text("Worked calculation", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            Text("If 18 of the 25 quadrat cells meet the stated vegetation-cover rule: vegetation cover = (18 ÷ 25) × 100 = 72%; estimated bare ground = 100 − 72 = 28%. This is an estimate based on the chosen cell rule, not a direct measurement of every leaf or bare patch.")

            Text("Analysis and evaluation", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            Text("Compare the three points and identify the evidence supporting your diagnosis. Explain how slope, vegetation cover, soil texture, compaction or rainfall could influence runoff and erosion. State at least two limitations, such as small sample size, subjective cover estimates, recent rainfall differences or uncertain soil identification. If an intervention is approved, repeat the same measurements at the same points after an appropriate interval and compare the results. A single before-and-after observation does not prove that the intervention caused the change.")

            Text("Submission", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            Text("Submit the aim, site description, apparatus, numbered method, raw observation table, one worked percentage calculation, labelled site sketch or photographs, diagnosis, justified conservation proposal, conclusion and limitations.")

            Text("Assessment rubric", fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
            soilConservationProjectRubric.forEach { (criterion, marks) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(criterion, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    Text("$marks marks", style = MaterialTheme.typography.labelMedium, fontWeight = androidx.compose.ui.text.font.FontWeight.SemiBold)
                }
            }
            Text("Total: 26 marks", fontWeight = androidx.compose.ui.text.font.FontWeight.Bold, color = MaterialTheme.colorScheme.primary)

            Text("Safety and validity: avoid polluted sites, animal waste, sharp debris and waterlogged ground. Wear gloves, avoid inhaling dry soil, wash hands after fieldwork and never taste soil. Do not remove vegetation or construct conservation structures without permission.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
