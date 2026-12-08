package com.kaycee.meritprep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class VariationSummary(val count:Int,val mean:Double,val median:Double,val minimum:Double,val maximum:Double,val modes:List<Double>) {
    val range:Double get() = maximum - minimum
}

internal fun summariseVariationMeasurements(values:List<Double>):VariationSummary? {
    if(values.isEmpty() || values.any { !it.isFinite() || it < 0.0 }) return null
    val sorted=values.sorted()
    // Divide before summing so a valid finite sample cannot overflow merely
    // because its intermediate total exceeds Double.MAX_VALUE.
    val mean=sorted.sumOf { it / sorted.size }
    val median=if(sorted.size%2==1) sorted[sorted.size/2] else
        sorted[sorted.size/2-1] / 2.0 + sorted[sorted.size/2] / 2.0
    val frequencies=sorted.groupingBy { it }.eachCount()
    val maximumFrequency=frequencies.values.maxOrNull() ?: 1
    val modes=if(maximumFrequency < 2) emptyList() else frequencies.filterValues { it == maximumFrequency }.keys.sorted()
    return VariationSummary(sorted.size,mean,median,sorted.first(),sorted.last(),modes)
}

internal data class VariationFrequencyClass(
    val lowerBound: Double,
    val upperBound: Double,
    val frequency: Int,
    val upperBoundInclusive: Boolean
)

internal fun buildVariationFrequencyDistribution(
    values: List<Double>,
    classWidth: Double
): List<VariationFrequencyClass>? {
    if (values.isEmpty() || !classWidth.isFinite() || classWidth <= 0.0 ||
        values.any { !it.isFinite() || it < 0.0 }
    ) return null

    val minimum = values.minOrNull() ?: return null
    val maximum = values.maxOrNull() ?: return null
    val firstClassIndex = kotlin.math.floor(minimum / classWidth)
    if (!firstClassIndex.isFinite()) return null
    val firstLowerBound = firstClassIndex * classWidth
    if (!firstLowerBound.isFinite()) return null

    val spanInClasses = (maximum - firstLowerBound) / classWidth
    if (!spanInClasses.isFinite() || spanInClasses < 0.0 || spanInClasses > 49.0) return null
    val classCount = kotlin.math.floor(spanInClasses).toInt() + 1
    val frequencies = MutableList(classCount) { 0 }

    values.forEach { value ->
        val classPosition = (value - firstLowerBound) / classWidth
        if (!classPosition.isFinite() || classPosition < 0.0) return null
        val classIndex = kotlin.math.floor(classPosition).toInt().coerceAtMost(classCount - 1)
        frequencies[classIndex]++
    }

    return frequencies.mapIndexed { index, frequency ->
        val lower = firstLowerBound + index * classWidth
        val upper = lower + classWidth
        if (!lower.isFinite() || !upper.isFinite()) return null
        VariationFrequencyClass(lower, upper, frequency, index == classCount - 1)
    }
}

private fun formatVariationBound(value: Double): String =
    if (value % 1.0 == 0.0) value.toLong().toString() else "%.2f".format(value)

internal val variationPopulationProjectRubric = listOf(
    "Aim, defined characteristic, population and focused question" to 2,
    "Sampling frame and representative sampling method" to 4,
    "Consistent measurement method, instrument, units and repeats" to 4,
    "Raw observations and correctly constructed frequency table" to 4,
    "Correct summary statistics and suitable graph" to 4,
    "Interpretation of genetic, environmental and interacting causes" to 4,
    "Conclusion, limitations and sources of variation" to 2,
    "Permission, non-destructive sampling and ethical practice" to 2
)

@Composable
internal fun VariationFrequencyVirtualLab() {
    var raw by remember { mutableStateOf("42, 45, 47, 48, 49, 50, 51, 53, 55, 58") }
    var classWidth by remember { mutableStateOf("5") }
    var summary by remember { mutableStateOf<VariationSummary?>(null) }
    var distribution by remember { mutableStateOf<List<VariationFrequencyClass>>(emptyList()) }
    var error by remember { mutableStateOf<String?>(null) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Variation measurement laboratory",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Enter a comma-separated sample of leaf lengths in millimetres. Use one species and comparable mature leaves; this is a statistics exercise, not a claim that the sample represents every plant.")
            OutlinedTextField(value=raw,onValueChange={raw=it;summary=null;distribution=emptyList();error=null},modifier=Modifier.fillMaxWidth(),label={Text("Leaf lengths (mm)")},minLines=2)
            OutlinedTextField(value=classWidth,onValueChange={classWidth=it;summary=null;distribution=emptyList();error=null},modifier=Modifier.fillMaxWidth(),label={Text("Frequency class width (mm)")})
            Button(onClick={
                val tokens=raw.split(",")
                val parsed=tokens.mapNotNull { token -> token.trim().toDoubleOrNull() }
                val width=classWidth.trim().toDoubleOrNull()
                if(parsed.size!=tokens.size || parsed.isEmpty()) {
                    summary=null;distribution=emptyList();error="Enter valid non-negative measurements separated by commas."
                } else if(width==null || !width.isFinite() || width<=0.0) {
                    summary=null;distribution=emptyList();error="Enter a positive finite class width."
                } else {
                    val calculated=summariseVariationMeasurements(parsed)
                    val grouped=buildVariationFrequencyDistribution(parsed,width)
                    summary=calculated
                    distribution=grouped.orEmpty()
                    error=when {
                        calculated==null -> "Measurements must be finite and non-negative."
                        grouped==null -> "Choose a class width that produces no more than 50 intervals."
                        else -> null
                    }
                }
            },modifier=Modifier.fillMaxWidth()) { Text("Analyse sample") }
            error?.let { Text(it,color=MaterialTheme.colorScheme.error) }
            summary?.let {
                Text("Sample size: ${it.count}",fontWeight=FontWeight.SemiBold)
                Text("Mean: ${"%.2f".format(it.mean)} mm")
                Text("Median: ${"%.2f".format(it.median)} mm")
                Text(if (it.modes.isEmpty()) "Mode: No repeated value" else "Mode: ${it.modes.joinToString(", ") { mode -> "%.2f".format(mode) }} mm")
                Text("Range: ${"%.2f".format(it.range)} mm")
                Text("Minimum: ${it.minimum} mm • Maximum: ${it.maximum} mm")
                if (distribution.isNotEmpty()) {
                    Text("Histogram: continuous class intervals",fontWeight=FontWeight.SemiBold)
                    val maximumFrequency=distribution.maxOf { bin -> bin.frequency }.coerceAtLeast(1)
                    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).height(124.dp),horizontalArrangement=Arrangement.spacedBy(0.dp),verticalAlignment=Alignment.Bottom) {
                        distribution.forEach { bin ->
                            Column(Modifier.width(56.dp),verticalArrangement=Arrangement.Bottom,horizontalAlignment=Alignment.CenterHorizontally) {
                                Text(bin.frequency.toString(),style=MaterialTheme.typography.labelSmall)
                                Box(Modifier.fillMaxWidth().height((72.0 * bin.frequency / maximumFrequency).dp).background(MaterialTheme.colorScheme.primaryContainer))
                                Text("${formatVariationBound(bin.lowerBound)}–${formatVariationBound(bin.upperBound)}",style=MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                    Text("Frequency is shown on the vertical axis; measurement intervals (mm) run along the horizontal axis. Adjacent bars touch because the measurements are continuous. Intervals are lower-inclusive; the final interval includes its upper boundary.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text("Interpretation: the range describes the spread between the smallest and largest observed leaves. A larger sample and fair sampling improve the usefulness of comparisons.")
            }
            Text("Limitations: this activity calculates summaries; it does not establish whether differences are genetic or environmental. Record sampling location, species, leaf maturity and measurement method.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun VariationPopulationProject() {
    var species by remember { mutableStateOf("") }
    var site by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("") }
    var results by remember { mutableStateOf("") }
    var interpretation by remember { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Population variation field investigation",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Investigate a non-sensitive plant characteristic such as leaf length or seed mass. Obtain permission, avoid damaging plants and do not collect identifiable human biological data.")
            OutlinedTextField(value=species,onValueChange={species=it},modifier=Modifier.fillMaxWidth(),label={Text("Species or sample identity")})
            OutlinedTextField(value=site,onValueChange={site=it},modifier=Modifier.fillMaxWidth(),label={Text("Site and sampling date")})
            OutlinedTextField(value=method,onValueChange={method=it},modifier=Modifier.fillMaxWidth(),label={Text("Sampling method, sample size and measurement units")},minLines=2)
            OutlinedTextField(value=results,onValueChange={results=it},modifier=Modifier.fillMaxWidth(),label={Text("Frequency table or summary statistics")},minLines=2)
            OutlinedTextField(value=interpretation,onValueChange={interpretation=it},modifier=Modifier.fillMaxWidth(),label={Text("Interpretation, possible causes and limitations")},minLines=2)
            Text("Submit: aim, hypothesis, defined variable, sampling plan, raw data, frequency table or graph, calculation, conclusion and limitations. Do not claim a genetic cause without evidence that separates genotype from environmental effects.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks",fontWeight=FontWeight.Bold)
                    variationPopulationProjectRubric.forEach { (criterion,marks) ->
                        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${variationPopulationProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
        }
    }
}
