package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal enum class TropismScenario(val label: String) {
    SHOOT_PHOTOTROPISM("Shoot · light"),
    ROOT_GRAVITROPISM("Root · gravity"),
    SHOOT_GRAVITROPISM("Shoot · gravity"),
    ROOT_HYDROTROPISM("Root · water"),
    TENDRIL_THIGMOTROPISM("Tendril · touch")
}

internal enum class StimulusSide(val label: String) {
    LEFT("Left"), RIGHT("Right")
}

internal data class TropismAssessment(
    val organ: String,
    val stimulus: String,
    val response: String,
    val growthDirection: String,
    val auxinDistribution: String,
    val mechanism: String,
    val investigation: String
)

internal object PlantTropismModel {
    fun predictionMatches(prediction: String, assessment: TropismAssessment): Boolean =
        prediction == assessment.growthDirection

    fun assess(scenario: TropismScenario, side: StimulusSide): TropismAssessment = when (scenario) {
        TropismScenario.SHOOT_PHOTOTROPISM -> TropismAssessment(
            organ = "Young shoot",
            stimulus = "Light from the ${side.label.lowercase()}",
            response = "Positive phototropism",
            growthDirection = "Towards the ${side.label.lowercase()} light source",
            auxinDistribution = "More auxin accumulates on the shaded side, opposite the light source.",
            mechanism = "In shoots, auxin promotes cell elongation. Cells on the shaded side elongate more, so the shoot curves towards the light.",
            investigation = "Turn the light source to the opposite side while keeping water, temperature, seedling age and light intensity as constant as possible. Predict the new bending direction."
        )
        TropismScenario.ROOT_GRAVITROPISM -> TropismAssessment(
            organ = "Young root",
            stimulus = "Gravity acting downwards",
            response = "Positive gravitropism",
            growthDirection = "Downwards, in the direction of gravity",
            auxinDistribution = "Auxin accumulates on the lower side of the horizontal root.",
            mechanism = "Root cells are sensitive to relatively high auxin concentrations. Elongation is inhibited on the lower side, so the upper side elongates more and the root bends downwards.",
            investigation = "Place a germinating seedling horizontally and observe the root over time. Keep moisture and temperature suitable; record the direction of curvature rather than inventing a growth rate."
        )
        TropismScenario.SHOOT_GRAVITROPISM -> TropismAssessment(
            organ = "Young shoot",
            stimulus = "Gravity acting downwards",
            response = "Negative gravitropism",
            growthDirection = "Upwards, away from the direction of gravity",
            auxinDistribution = "Auxin accumulates on the lower side of the horizontal shoot.",
            mechanism = "In shoots, auxin promotes cell elongation. The lower side elongates more, causing the shoot to curve upwards, opposite to gravity.",
            investigation = "Place a young shoot horizontally and compare its curvature with a root from the same seedling. Explain why the two organs bend in opposite directions."
        )
        TropismScenario.ROOT_HYDROTROPISM -> TropismAssessment(
            organ = "Root",
            stimulus = "A moisture gradient towards the ${side.label.lowercase()}",
            response = "Positive hydrotropism",
            growthDirection = "Towards the moister region on the ${side.label.lowercase()}",
            auxinDistribution = "This simplified model does not assign a single auxin-distribution rule to the moisture response.",
            mechanism = "Roots can grow towards regions with greater water availability. Hydrotropism helps roots reach water; it is distinct from growth towards gravity or light.",
            investigation = "Provide a controlled moisture gradient and a uniformly moist control. Keep other conditions similar and record root-growth direction; do not confuse a moisture response with growth caused by gravity."
        )
        TropismScenario.TENDRIL_THIGMOTROPISM -> TropismAssessment(
            organ = "Tendril",
            stimulus = "Contact with a support on the ${side.label.lowercase()}",
            response = "Positive thigmotropism",
            growthDirection = "Curving and coiling around the support on the ${side.label.lowercase()}",
            auxinDistribution = "The model does not claim that one auxin gradient alone explains tendril coiling.",
            mechanism = "Contact triggers differential growth in the tendril. The side away from contact grows more, causing the tendril to curve around the support.",
            investigation = "Compare a tendril touching a thin support with one that has no contact. Record the direction and pattern of coiling over time."
        )
    }
}

@Composable
fun PlantTropismInquiryActivity() {
    var scenario by remember { mutableStateOf(TropismScenario.SHOOT_PHOTOTROPISM) }
    var side by remember { mutableStateOf(StimulusSide.LEFT) }
    val result = remember(scenario, side) { PlantTropismModel.assess(scenario, side) }
    val predictionOptions = when (scenario) {
        TropismScenario.SHOOT_PHOTOTROPISM -> listOf("Towards the left light source", "Towards the right light source", "Away from the light source")
        TropismScenario.ROOT_GRAVITROPISM -> listOf("Downwards, in the direction of gravity", "Upwards, away from gravity", "Horizontally")
        TropismScenario.SHOOT_GRAVITROPISM -> listOf("Downwards, in the direction of gravity", "Upwards, away from the direction of gravity", "Horizontally")
        TropismScenario.ROOT_HYDROTROPISM -> listOf("Towards the moister region on the left", "Towards the moister region on the right", "Away from the moister region")
        TropismScenario.TENDRIL_THIGMOTROPISM -> listOf("Curving and coiling around the support on the left", "Curving and coiling around the support on the right", "Growing straight without responding to contact")
    }
    var prediction by remember(scenario, side) { mutableStateOf<String?>(null) }
    var revealed by remember(scenario, side) { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Virtual lab: investigate plant tropisms", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose an organ and stimulus. Change the side of the light, moisture gradient or support where relevant, then predict the direction of growth.")
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                TropismScenario.entries.forEach { item ->
                    FilterChip(selected = scenario == item, onClick = { scenario = item }, label = { Text(item.label) })
                }
            }
            if (scenario == TropismScenario.SHOOT_PHOTOTROPISM ||
                scenario == TropismScenario.ROOT_HYDROTROPISM ||
                scenario == TropismScenario.TENDRIL_THIGMOTROPISM
            ) {
                Text("Stimulus position", fontWeight = FontWeight.SemiBold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StimulusSide.entries.forEach { item ->
                        FilterChip(selected = side == item, onClick = { side = item }, label = { Text(item.label) })
                    }
                }
            }
            Text("Organ: ${result.organ}", fontWeight = FontWeight.SemiBold)
            Text("Stimulus: ${result.stimulus}")
            Text("Prediction checkpoint", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Before viewing the model, predict the direction in which this organ will grow.")
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                predictionOptions.forEach { option ->
                    FilterChip(
                        selected = prediction == option,
                        onClick = { prediction = option; revealed = false },
                        label = { Text(option) }
                    )
                }
            }
            Button(
                onClick = { revealed = true },
                enabled = prediction != null,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Reveal tropism explanation") }
            if (revealed && prediction != null) {
                val matched = PlantTropismModel.predictionMatches(prediction!!, result)
                Text(
                    if (matched) "Your prediction matches the model." else "Your prediction differs from the model. Review the mechanism and try another stimulus.",
                    color = if (matched) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                Text("Response: ${result.response}", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text("Growth direction: ${result.growthDirection}", fontWeight = FontWeight.SemiBold)
                Text("Auxin distribution", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(result.auxinDistribution)
                Text("Mechanism", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(result.mechanism)
                Text("Investigation task", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(result.investigation)
            } else {
                Text("Select a prediction to unlock the explanation. Changing the organ or stimulus resets the checkpoint.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text("Model limits: this activity explains direction and mechanism. It does not simulate measured hormone concentrations or predict a universal growth rate. Real responses depend on species, organ age and experimental conditions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
