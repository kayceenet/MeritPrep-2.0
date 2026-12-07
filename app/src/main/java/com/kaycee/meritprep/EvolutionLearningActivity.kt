package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class EvolutionProjectReview(val initialFrequency:Double,val laterFrequency:Double,val direction:String)

internal fun reviewEvolutionProject(population:String,variation:String,pressure:String,evidence:String,limitation:String,initialText:String,laterText:String):EvolutionProjectReview? {
    if(listOf(population,variation,pressure,evidence,limitation).any { it.trim().length<8 }) return null
    val initial=initialText.toDoubleOrNull() ?: return null
    val later=laterText.toDoubleOrNull() ?: return null
    if(!initial.isFinite() || !later.isFinite() || initial !in 0.0..100.0 || later !in 0.0..100.0) return null
    val direction=when { later>initial -> "The measured frequency increased."; later<initial -> "The measured frequency decreased."; else -> "The measured frequency did not change." }
    return EvolutionProjectReview(initial,later,direction)
}

internal val evolutionSelectionProjectRubric = listOf(
    "Population, inherited trait and focused research question" to 2,
    "Source of heritable variation and genotype/phenotype explanation" to 3,
    "Selection pressure and mechanism affecting reproductive success" to 4,
    "Initial/later frequency data, units and time interval" to 4,
    "Interpretation of frequency change across generations" to 4,
    "Consideration of drift, gene flow, mutation and environmental alternatives" to 4,
    "Limitations, evidence-based conclusion and improvements" to 3,
    "Accurate use of real or clearly labelled hypothetical data" to 2
)

@Composable
internal fun EvolutionSelectionProject() {
    var population by remember { mutableStateOf("") }
    var variation by remember { mutableStateOf("") }
    var pressure by remember { mutableStateOf("") }
    var evidence by remember { mutableStateOf("") }
    var limitation by remember { mutableStateOf("") }
    var initial by remember { mutableStateOf("20") }
    var later by remember { mutableStateOf("65") }
    var review by remember { mutableStateOf<EvolutionProjectReview?>(null) }
    var submitted by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Applied project: investigate a change in trait frequency",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Use a real or clearly labelled hypothetical population dataset. Explain inherited variation, a selection pressure and the possible change across generations. A hypothetical dataset must not be presented as field evidence.")
            OutlinedTextField(value=population,onValueChange={population=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Population and organism")})
            OutlinedTextField(value=variation,onValueChange={variation=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Inherited variation")})
            OutlinedTextField(value=pressure,onValueChange={pressure=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Selection pressure")})
            OutlinedTextField(value=initial,onValueChange={initial=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Initial trait frequency (%)")})
            OutlinedTextField(value=later,onValueChange={later=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Later trait frequency (%)")})
            OutlinedTextField(value=evidence,onValueChange={evidence=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Evidence and interpretation")})
            OutlinedTextField(value=limitation,onValueChange={limitation=it;review=null},modifier=Modifier.fillMaxWidth(),label={Text("Limitation or alternative explanation")})
            Button(onClick={review=reviewEvolutionProject(population,variation,pressure,evidence,limitation,initial,later);submitted=true},modifier=Modifier.fillMaxWidth()) { Text("Review investigation") }
            if(submitted && review==null) Text("Complete each explanation and enter frequencies from 0 to 100.",color=MaterialTheme.colorScheme.error)
            review?.let {
                Text(it.direction,fontWeight=FontWeight.SemiBold,color=MaterialTheme.colorScheme.primary)
                Text("Change in frequency: "+String.format(java.util.Locale.US,"%.1f",it.laterFrequency-it.initialFrequency)+" percentage points.")
                Text("Consider whether the trait is inherited, whether the pressure affects reproductive success, and whether drift or gene flow could also explain the data.")
                Text("This checks completeness and numerical validity; it does not prove natural selection or validate the dataset.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks",fontWeight=FontWeight.Bold)
                    evolutionSelectionProjectRubric.forEach { (criterion,marks) ->
                        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${evolutionSelectionProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
        }
    }
}
