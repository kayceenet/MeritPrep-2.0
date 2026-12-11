package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

data class SoilDrainageResult(
    val appliedWaterMl: Int,
    val drainedWaterMl: Int,
    val retainedWaterMl: Int,
    val retentionPercent: Double
)

object SoilWaterMovementAnalysis {
    fun calculate(appliedWaterMl: Int, drainedWaterMl: Int): SoilDrainageResult {
        require(appliedWaterMl > 0) { "Applied water must be greater than zero." }
        require(drainedWaterMl in 0..appliedWaterMl) {
            "Drained water must be between zero and the applied water volume."
        }
        val retained = appliedWaterMl - drainedWaterMl
        return SoilDrainageResult(
            appliedWaterMl = appliedWaterMl,
            drainedWaterMl = drainedWaterMl,
            retainedWaterMl = retained,
            retentionPercent = retained.toDouble() / appliedWaterMl * 100.0
        )
    }
}

/** Controlled calculations used by the soil-composition practical model. */
object SoilCompositionAnalysis {
    fun gravimetricWaterContentPercent(fieldMoistMassG: Double, ovenDryMassG: Double): Double {
        require(ovenDryMassG > 0.0) { "Oven-dry mass must be greater than zero." }
        require(fieldMoistMassG >= ovenDryMassG) { "Field-moist mass cannot be below oven-dry mass." }
        return (fieldMoistMassG - ovenDryMassG) / ovenDryMassG * 100.0
    }

    fun airFilledPoreVolumeEstimateMl(sampleVolumeCm3: Double, waterToSaturateMl: Double): Double {
        require(sampleVolumeCm3 > 0.0) { "Soil sample volume must be greater than zero." }
        require(waterToSaturateMl in 0.0..sampleVolumeCm3) {
            "Saturation water must be between zero and the sample volume."
        }
        return waterToSaturateMl
    }

    /** Loss on ignition estimates organic matter, not chemically pure humus. */
    fun lossOnIgnitionOrganicMatterPercent(ovenDryMassG: Double, ashMassG: Double): Double {
        require(ovenDryMassG > 0.0) { "Oven-dry mass must be greater than zero." }
        require(ashMassG in 0.0..ovenDryMassG) { "Ash mass must be between zero and oven-dry mass." }
        return (ovenDryMassG - ashMassG) / ovenDryMassG * 100.0
    }
}

/**
 * A quantitative teaching model for comparing soil drainage and apparent water retention.
 * The starting readings are an explicitly illustrative practice dataset, not field observations.
 */
@Composable
internal fun SoilWaterMovementLab() {
    var sandDrainage by remember { mutableFloatStateOf(85f) }
    var loamDrainage by remember { mutableFloatStateOf(55f) }
    var clayDrainage by remember { mutableFloatStateOf(25f) }

    val readings = listOf(
        "Sand" to SoilWaterMovementAnalysis.calculate(100, sandDrainage.roundToInt()),
        "Loam" to SoilWaterMovementAnalysis.calculate(100, loamDrainage.roundToInt()),
        "Clay" to SoilWaterMovementAnalysis.calculate(100, clayDrainage.roundToInt())
    )
    val highestRetention = readings.maxBy { it.second.retainedWaterMl }.first
    val fastestDrainage = readings.maxBy { it.second.drainedWaterMl }.first

    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                "SOIL DRAINAGE AND WATER-RETENTION LAB",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                "Compare how much water passes through equal samples of sand, loam and clay. " +
                    "Change the collected-water readings and inspect the calculations."
            )
            Text(
                "Controlled conditions: 100 g dry soil, 100 mL water, the same container, " +
                    "the same packing method and the same drainage time for every sample.",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                "Practice dataset: the starting readings below are illustrative values for learning " +
                    "the calculation. They are not experimental findings. Replace them with your " +
                    "own measurements when carrying out the practical.",
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.bodySmall
            )

            SoilDrainageSlider("Sand: water collected", sandDrainage) { sandDrainage = it }
            SoilDrainageSlider("Loam: water collected", loamDrainage) { loamDrainage = it }
            SoilDrainageSlider("Clay: water collected", clayDrainage) { clayDrainage = it }

            Button(onClick = {
                sandDrainage = 85f
                loamDrainage = 55f
                clayDrainage = 25f
            }) {
                Text("Reset practice readings")
            }

            HorizontalDivider()
            Text("CALCULATED RESULTS", fontWeight = FontWeight.Bold)
            readings.forEach { (soil, result) ->
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(soil, fontWeight = FontWeight.SemiBold)
                    Text("Water applied: ${result.appliedWaterMl} mL")
                    Text("Water collected: ${result.drainedWaterMl} mL")
                    Text("Apparent water retained: ${result.retainedWaterMl} mL")
                    Text("Retention: ${result.retentionPercent.roundToInt()}%")
                }
                HorizontalDivider()
            }
            Text(
                "In this dataset, $fastestDrainage drains the greatest volume, while " +
                    "$highestRetention has the greatest apparent retention.",
                fontWeight = FontWeight.SemiBold
            )
            Text(
                "Calculation: water retained = water applied − water collected. " +
                    "Retention percentage = (water retained ÷ water applied) × 100."
            )
            Text(
                "Interpretation: sandy soil commonly drains rapidly and retains less water; " +
                    "clay has small particles and pores that can retain much water, although some " +
                    "is held too tightly for roots. Loam often provides a useful balance. Total " +
                    "water retained is not the same as plant-available water."
            )
            Text(
                "WAEC practical record: tabulate soil type, mass, water applied, drainage time, " +
                    "water collected, water retained and retention percentage. Repeat each test " +
                    "and compare means. Plot soil type against water retained."
            )
            Text(
                "Evaluation: identify two variables that must be controlled and explain why " +
                    "unequal compaction or drainage time would make the comparison unfair.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun SoilDrainageSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text("${value.roundToInt()} mL", color = MaterialTheme.colorScheme.primary)
        }
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0f..100f
        )
    }
}
