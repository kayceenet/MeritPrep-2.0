package com.kaycee.meritprep

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
internal fun NaturalSelectionLabUi() {
    var lightCount by remember { mutableFloatStateOf(50f) }
    var darkCount by remember { mutableFloatStateOf(50f) }
    var lightSurvival by remember { mutableFloatStateOf(40f) }
    var darkSurvival by remember { mutableFloatStateOf(80f) }
    var generations by remember { mutableFloatStateOf(8f) }

    val result = remember(lightCount, darkCount, lightSurvival, darkSurvival, generations) {
        NaturalSelectionSimulation.evaluate(
            NaturalSelectionConditions(
                initialLightTraitCount = lightCount.roundToInt(),
                initialDarkTraitCount = darkCount.roundToInt(),
                lightTraitSurvivalPercent = lightSurvival.toDouble(),
                darkTraitSurvivalPercent = darkSurvival.toDouble(),
                generations = generations.roundToInt()
            )
        )
    }

    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Virtual lab: selection and camouflage", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Model a population of insects with inherited light and dark colour variants. Adjust starting numbers and the proportion of each variant that survives to reproduce.")
            SelectionControl("Starting light-colour insects", lightCount, 1f..100f, "individuals") { lightCount = it }
            SelectionControl("Starting dark-colour insects", darkCount, 1f..100f, "individuals") { darkCount = it }
            SelectionControl("Light-variant survival", lightSurvival, 1f..100f, "%") { lightSurvival = it }
            SelectionControl("Dark-variant survival", darkSurvival, 1f..100f, "%") { darkSurvival = it }
            SelectionControl("Generations", generations, 1f..20f, "") { generations = it }

            Text("Trait frequency across generations", fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Column(
                    Modifier.height(180.dp).padding(vertical = 2.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("100%", style = MaterialTheme.typography.labelSmall)
                    Text("50%", style = MaterialTheme.typography.labelSmall)
                    Text("0%", style = MaterialTheme.typography.labelSmall)
                }
                Canvas(Modifier.weight(1f).height(180.dp)) {
                    val left = 8f
                    val right = size.width - 8f
                    val top = 8f
                    val bottom = size.height - 12f
                    val graphWidth = right - left
                    val graphHeight = bottom - top
                    drawLine(Color.Gray, Offset(left, bottom), Offset(right, bottom), 2f)
                    drawLine(Color.Gray, Offset(left, top), Offset(left, bottom), 2f)
                    for (tick in 0..4) {
                        val y = bottom - graphHeight * tick / 4f
                        drawLine(Color.LightGray, Offset(left, y), Offset(right, y), 1f)
                    }
                    val lastGeneration = generations.roundToInt().coerceAtLeast(1)
                    val lightPoints = result.generations.map { row ->
                        Offset(left + graphWidth * row.generation / lastGeneration, bottom - graphHeight * (row.lightTraitFrequencyPercent / 100.0).toFloat())
                    }
                    val darkPoints = result.generations.map { row ->
                        Offset(left + graphWidth * row.generation / lastGeneration, bottom - graphHeight * (row.darkTraitFrequencyPercent / 100.0).toFloat())
                    }
                    for (index in 0 until lightPoints.lastIndex) {
                        drawLine(Color(0xFF64748B), lightPoints[index], lightPoints[index + 1], 4f)
                        drawLine(Color(0xFF0F766E), darkPoints[index], darkPoints[index + 1], 4f)
                    }
                    lightPoints.forEach { drawCircle(Color(0xFF64748B), 4f, it) }
                    darkPoints.forEach { drawCircle(Color(0xFF0F766E), 4f, it) }
                }
            }
            Row(Modifier.fillMaxWidth().padding(start = 44.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Generation 0", style = MaterialTheme.typography.labelSmall)
                Text("Generation ${generations.roundToInt()}", style = MaterialTheme.typography.labelSmall)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("● Light", color = Color(0xFF64748B), fontWeight = FontWeight.SemiBold)
                Text("● Dark", color = Color(0xFF0F766E), fontWeight = FontWeight.SemiBold)
            }
            val last = result.generations.last()
            Text("After ${last.generation} generations", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Light-colour frequency: ${"%.1f".format(java.util.Locale.US, last.lightTraitFrequencyPercent)}%")
            Text("Dark-colour frequency: ${"%.1f".format(java.util.Locale.US, last.darkTraitFrequencyPercent)}%")
            Text("Modelled advantage: ${result.moreFavouredTrait}", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(result.explanation)
            Text(
                "Reasoning task: explain why the favoured colour becomes more common. Your answer must mention inherited variation, the background, differential survival and reproduction across generations.",
                style = MaterialTheme.typography.bodyMedium
            )
            HorizontalDivider()
            Text(
                "Model limits: survival is used as a simplified proxy for reproductive contribution. The model assumes inherited colour, constant conditions and a large population. It excludes mutation, migration, genetic drift, mate choice and other causes of frequency change. The results are simulated, not field observations.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SelectionControl(
    label: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    unit: String,
    onChange: (Float) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text("${value.roundToInt()} $unit", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        }
        Slider(value = value, onValueChange = onChange, valueRange = range)
    }
}
