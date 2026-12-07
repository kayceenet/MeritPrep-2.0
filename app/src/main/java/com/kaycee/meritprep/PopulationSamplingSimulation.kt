package com.kaycee.meritprep

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random

internal enum class PopulationHabitatPattern(val label: String) {
    UNIFORM("Fairly uniform"),
    CLUMPED("Clumped patches")
}

internal enum class PopulationSamplingMethod(val label: String) {
    RANDOM("Random"),
    SYSTEMATIC("Systematic")
}

internal data class PopulationSamplingSimulationResult(
    val sampledCellIndices: List<Int>,
    val sampledCounts: List<Int>,
    val sampledTotal: Int,
    val actualPopulation: Int,
    val sampledAreaM2: Int,
    val estimatedDensityPerM2: Double,
    val estimatedPopulation: Double,
    val percentageError: Double
)

internal const val POPULATION_SIMULATION_GRID_SIZE = 5
internal val populationSamplingVirtualLabTopicIds = setOf("bio-populations")
private const val POPULATION_SIMULATION_CELL_COUNT = POPULATION_SIMULATION_GRID_SIZE * POPULATION_SIMULATION_GRID_SIZE

/** Illustrative fixed counts for a 25 m² habitat; these are not field observations. */
internal fun populationHabitatGrid(pattern: PopulationHabitatPattern): List<Int> =
    when (pattern) {
        PopulationHabitatPattern.UNIFORM ->
            List(POPULATION_SIMULATION_CELL_COUNT) { index -> if (index % 2 == 0) 2 else 3 }
        PopulationHabitatPattern.CLUMPED ->
            buildList {
                for (row in 0 until POPULATION_SIMULATION_GRID_SIZE) {
                    for (column in 0 until POPULATION_SIMULATION_GRID_SIZE) {
                        add(
                            when {
                                row in 1..3 && column in 1..3 -> 6
                                ((row == 0 || row == 4) && column in listOf(0, 2, 4)) || (row == 2 && column in listOf(0, 4)) -> 1
                                else -> 0
                            }
                        )
                    }
                }
            }
    }

private fun systematicPopulationSampleIndices(sampleSize: Int): List<Int> {
    require(sampleSize in 1..POPULATION_SIMULATION_CELL_COUNT)
    return when (sampleSize) {
        1 -> listOf(POPULATION_SIMULATION_CELL_COUNT / 2)
        5 -> (0 until POPULATION_SIMULATION_GRID_SIZE).map { row -> row * (POPULATION_SIMULATION_GRID_SIZE + 1) }
        10 -> (0 until POPULATION_SIMULATION_GRID_SIZE).flatMap { row ->
            val columns = if (row % 2 == 0) listOf(0, 3) else listOf(1, 4)
            columns.map { column -> row * POPULATION_SIMULATION_GRID_SIZE + column }
        }
        15 -> (0 until POPULATION_SIMULATION_GRID_SIZE).flatMap { row ->
            listOf(0, 2, 4).map { column -> row * POPULATION_SIMULATION_GRID_SIZE + column }
        }
        POPULATION_SIMULATION_CELL_COUNT -> (0 until POPULATION_SIMULATION_CELL_COUNT).toList()
        else -> (0 until sampleSize).map { index ->
            index * (POPULATION_SIMULATION_CELL_COUNT - 1) / (sampleSize - 1)
        }
    }
}

/** Samples 1 m² cells without replacement and estimates the 25 m² habitat population. */
internal fun simulatePopulationQuadratSample(
    pattern: PopulationHabitatPattern,
    method: PopulationSamplingMethod,
    sampleSize: Int,
    seed: Int
): PopulationSamplingSimulationResult {
    require(sampleSize in 1..POPULATION_SIMULATION_CELL_COUNT) {
        "Sample size must be between 1 and 25 quadrats."
    }
    val grid = populationHabitatGrid(pattern)
    val indices = when (method) {
        PopulationSamplingMethod.RANDOM ->
            (grid.indices).shuffled(Random(seed)).take(sampleSize)
        PopulationSamplingMethod.SYSTEMATIC ->
            systematicPopulationSampleIndices(sampleSize)
    }
    val counts = indices.map { grid[it] }
    val sampledTotal = counts.sum()
    val actual = grid.sum()
    val density = sampledTotal.toDouble() / sampleSize
    val estimate = density * POPULATION_SIMULATION_CELL_COUNT
    val error = if (actual == 0) 0.0 else kotlin.math.abs(estimate - actual) / actual * 100.0
    return PopulationSamplingSimulationResult(
        sampledCellIndices = indices,
        sampledCounts = counts,
        sampledTotal = sampledTotal,
        actualPopulation = actual,
        sampledAreaM2 = sampleSize,
        estimatedDensityPerM2 = density,
        estimatedPopulation = estimate,
        percentageError = error
    )
}

@Composable
internal fun PopulationSamplingSimulationCard() {
    var pattern by remember { mutableStateOf(PopulationHabitatPattern.UNIFORM) }
    var method by remember { mutableStateOf(PopulationSamplingMethod.RANDOM) }
    var sampleSize by remember { mutableIntStateOf(5) }
    var seed by remember { mutableIntStateOf(1) }
    var prediction by remember { mutableStateOf("Close to actual") }
    var predictionFeedback by remember { mutableStateOf<String?>(null) }

    var result by remember { mutableStateOf<PopulationSamplingSimulationResult?>(null) }
    val sampled = result?.sampledCellIndices?.toSet().orEmpty()
    val grid = remember(pattern) { populationHabitatGrid(pattern) }
    val outcome = result?.let {
        when {
            it.percentageError <= 10.0 -> "Close to actual"
            it.estimatedPopulation < it.actualPopulation -> "Below actual"
            else -> "Above actual"
        }
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual lab: investigate quadrat sampling", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("The habitat is represented by a 5 × 5 grid. Each square is 1 m² and contains a fixed number of plants. Select a distribution and sampling method, then compare the estimate with the known population in this model.")
            Text("Habitat distribution", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PopulationHabitatPattern.entries.forEach { option ->
                    FilterChip(
                        selected = pattern == option,
                        onClick = { pattern = option; result = null; predictionFeedback = null },
                        label = { Text(option.label) }
                    )
                }
            }
            Text("Sampling method", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PopulationSamplingMethod.entries.forEach { option ->
                    FilterChip(
                        selected = method == option,
                        onClick = { method = option; result = null; predictionFeedback = null },
                        label = { Text(option.label) }
                    )
                }
            }
            Text("Number of quadrats", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(5, 10, 15, 25).forEach { count ->
                    FilterChip(
                        selected = sampleSize == count,
                        onClick = { sampleSize = count; result = null; predictionFeedback = null },
                        label = { Text(count.toString()) }
                    )
                }
            }
            Text("Habitat grid • highlighted squares were sampled", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            Text("Colour shows the distribution pattern. Exact counts are revealed only for sampled squares.", style = MaterialTheme.typography.bodySmall)
            grid.chunked(POPULATION_SIMULATION_GRID_SIZE).forEachIndexed { rowIndex, row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    row.forEachIndexed { columnIndex, count ->
                        val index = rowIndex * POPULATION_SIMULATION_GRID_SIZE + columnIndex
                        val selected = index in sampled
                        Surface(
                            modifier = Modifier.weight(1f).heightIn(min = 46.dp),
                            color = when {
                                selected -> MaterialTheme.colorScheme.primaryContainer
                                count >= 5 -> MaterialTheme.colorScheme.tertiaryContainer
                                count > 0 -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            },
                            shape = MaterialTheme.shapes.small
                        ) {
                            Column(
                                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(if (selected) count.toString() else " ", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                                Text(if (selected) "sample" else " ", style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
            if (result == null) {
                Text("Make a prediction about the estimate, then run the sample to reveal the sampled quadrats and results.")
            } else {
                Text("Sample counts: " + result!!.sampledCounts.joinToString(", "))
                Text("Total counted in sample: ${result!!.sampledTotal} plants across ${result!!.sampledAreaM2} m²")
                Text("Estimated density: ${"%.2f".format(java.util.Locale.UK, result!!.estimatedDensityPerM2)} plants/m²")
                Text("Estimated habitat population: ${"%.1f".format(java.util.Locale.UK, result!!.estimatedPopulation)} plants", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Known model population: ${result!!.actualPopulation} plants")
                Text("Percentage error: ${"%.1f".format(java.util.Locale.UK, result!!.percentageError)}%")
            }
            Text("Predict before sampling", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Below actual", "Close to actual", "Above actual").forEach { option ->
                    FilterChip(
                        selected = prediction == option,
                        onClick = { prediction = option; predictionFeedback = null },
                        label = { Text(option) }
                    )
                }
            }
            Button(
                onClick = {
                    val sample = simulatePopulationQuadratSample(pattern, method, sampleSize, seed)
                    result = sample
                    if (method == PopulationSamplingMethod.RANDOM) seed += 1
                    predictionFeedback = null
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    when {
                        result == null && method == PopulationSamplingMethod.RANDOM -> "Run random sample"
                        result == null -> "Run systematic sample"
                        method == PopulationSamplingMethod.RANDOM -> "Draw another random sample"
                        else -> "Repeat systematic sample"
                    }
                )
            }
            Button(
                onClick = {
                    val sampleOutcome = outcome ?: return@Button
                    predictionFeedback = if (prediction == sampleOutcome) {
                        "Correct. The estimate is $sampleOutcome for this sample."
                    } else {
                        val sample = result ?: return@Button
                        "Not quite. The estimate is $sampleOutcome; compare ${"%.1f".format(java.util.Locale.UK, sample.estimatedPopulation)} with the model total of ${sample.actualPopulation}."
                    }
                },
                enabled = result != null,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Check prediction") }
            predictionFeedback?.let { Text(it, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold) }
            if (method == PopulationSamplingMethod.SYSTEMATIC) {
                Text("Systematic positions follow the same fixed interval rule each time. Switch to Random to draw a new set of locations.", style = MaterialTheme.typography.bodySmall)
            }
            Text("Interpretation", fontWeight = FontWeight.SemiBold)
            Text("Random placement reduces deliberate selection bias, but a small sample can still differ from the true population. Clumped organisms are especially easy to over- or under-estimate if sampled quadrats miss or over-represent patches. Increasing sample size and spreading samples across the habitat usually improves precision; it does not guarantee an unbiased estimate.")
            Text("Systematic sampling places quadrats at fixed intervals. This model uses a diagonal transect for five samples and a regular grid spread for larger samples. A regular pattern can still miss a repeating or patchy distribution, so the sampling design must match the investigation question.")
            Text("Model boundary: this is generated teaching data for stationary plants in a 25 m² grid. In real fieldwork the total population is usually unknown; the estimate cannot be checked against a known total. Do not copy these counts into the field-project record.")
        }
    }
}

/** Point-intercept estimate of the proportion of sampled points touched by a species. */
internal fun calculatePercentageCover(hits: Int, totalPoints: Int): Double {
    require(totalPoints > 0) { "The number of sample points must be greater than zero." }
    require(hits in 0..totalPoints) { "Hits must be between zero and the total number of points." }
    return hits.toDouble() / totalPoints * 100.0
}

@Composable
internal fun PercentageCoverPointInterceptLab() {
    var hitPoints by remember { mutableStateOf(setOf<Int>()) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    val totalPoints = 25
    val cover = calculatePercentageCover(hitPoints.size, totalPoints)

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual practical: estimate percentage cover", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Imagine lowering a thin vertical pin at each of the 25 marked positions in a quadrat. Tap a point when the pin would touch the canopy of the target plant species; leave it untapped when the pin would miss the species.")
            Text("Point-intercept grid • tap each point to record a hit or miss", fontWeight = FontWeight.SemiBold)
            repeat(5) { row ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    repeat(5) { column ->
                        val index = row * 5 + column
                        val hit = index in hitPoints
                        Surface(
                            modifier = Modifier.weight(1f).heightIn(min = 44.dp).clickable {
                                hitPoints = if (hit) hitPoints - index else hitPoints + index
                                selectedAnswer = -1
                            },
                            color = if (hit) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                            shape = MaterialTheme.shapes.small
                        ) {
                            Box(
                                Modifier.fillMaxWidth().heightIn(min = 44.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(if (hit) "Hit" else "Miss", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }
            Text("Recorded hits: ${hitPoints.size} of $totalPoints points")
            Text("Estimated percentage cover: ${"%.1f".format(java.util.Locale.UK, cover)}%", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            OutlinedButton(
                onClick = { hitPoints = emptySet(); selectedAnswer = -1 },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Clear point records") }
            Text("Method", fontWeight = FontWeight.SemiBold)
            Text("Place the point grid over the vegetation using a consistent orientation. At each point, lower a vertical pin and record whether it contacts the target species. Percentage cover = (number of points contacting the species ÷ total valid points) × 100. Repeat in several quadrats and report the method and sample size.")
            Text("Do not confuse the measures: percentage cover estimates the fraction of ground intercepted by the plant's vertical projection; frequency is the percentage of quadrats in which the species occurs; density is the number of individuals per unit area. Different species can overlap vertically, so their separate cover percentages may add to more than 100%.")
            Text("Interpretation: a cover estimate of 40% means the species was contacted at 40% of the sampled points. It does not mean 40% of the quadrats contained the species, and it does not give the number of individual plants.")
            Text("Concept check", fontWeight = FontWeight.SemiBold)
            Text("A survey records 10 hits from 25 valid point-intercepts. What is the estimated percentage cover?")
            listOf(25, 40, 60, 80).forEach { option ->
                OutlinedButton(
                    onClick = { selectedAnswer = option },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("$option%") }
            }
            if (selectedAnswer != -1) {
                Text(
                    if (selectedAnswer == 40) "Correct: (10 ÷ 25) × 100 = 40%."
                    else "Not quite. Divide the 10 hits by all 25 valid points, then multiply by 100: 40%.",
                    color = if (selectedAnswer == 40) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
            Text("This is an interactive method demonstration. The hit/miss records are entered by the learner and are not real field observations unless collected from an actual quadrat.")
        }
    }
}
