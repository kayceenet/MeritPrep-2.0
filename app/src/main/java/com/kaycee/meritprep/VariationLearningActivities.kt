package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class VariationSummary(val count:Int,val mean:Double,val median:Double,val minimum:Double,val maximum:Double) {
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
    return VariationSummary(sorted.size,mean,median,sorted.first(),sorted.last())
}

@Composable
internal fun VariationFrequencyVirtualLab() {
    var raw by remember { mutableStateOf("42, 45, 47, 48, 49, 50, 51, 53, 55, 58") }
    var summary by remember { mutableStateOf<VariationSummary?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Variation measurement laboratory",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Enter a comma-separated sample of leaf lengths in millimetres. Use one species and comparable mature leaves; this is a statistics exercise, not a claim that the sample represents every plant.")
            OutlinedTextField(value=raw,onValueChange={raw=it;summary=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Leaf lengths (mm)")},minLines=2)
            Button(onClick={
                val parsed=raw.split(",").mapNotNull { token -> token.trim().toDoubleOrNull() }
                if(parsed.size!=raw.split(",").size || parsed.isEmpty()) { summary=null;error="Enter valid non-negative numbers separated by commas." }
                else { summary=summariseVariationMeasurements(parsed);error=if(summary==null) "Values must be finite and non-negative." else null }
            },modifier=Modifier.fillMaxWidth()) { Text("Analyse sample") }
            error?.let { Text(it,color=MaterialTheme.colorScheme.error) }
            summary?.let {
                Text("Sample size: ${it.count}",fontWeight=FontWeight.SemiBold)
                Text("Mean: ${"%.2f".format(it.mean)} mm")
                Text("Median: ${"%.2f".format(it.median)} mm")
                Text("Range: ${"%.2f".format(it.range)} mm")
                Text("Minimum: ${it.minimum} mm • Maximum: ${it.maximum} mm")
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
        }
    }
}
