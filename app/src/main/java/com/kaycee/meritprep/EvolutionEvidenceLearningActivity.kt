package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class StratigraphyReview(val lowerLayerAge:Double,val upperLayerAge:Double,val consistent:Boolean,val interpretation:String)

internal fun reviewStratigraphy(lowerAgeText:String,upperAgeText:String,undisturbed:Boolean):StratigraphyReview? {
    val lower=lowerAgeText.trim().toDoubleOrNull() ?: return null
    val upper=upperAgeText.trim().toDoubleOrNull() ?: return null
    if(!lower.isFinite() || !upper.isFinite() || lower<=0.0 || upper<=0.0) return null
    if(undisturbed && lower<upper) return StratigraphyReview(lower,upper,false,"The numerical ages conflict with the expected superposition order. Recheck the measurements or investigate whether the sequence was disturbed.")
    return StratigraphyReview(lower,upper,true,if(undisturbed) "The ages agree with superposition: the lower layer is older. These values are illustrative inputs, not actual geological measurements." else "Because the sequence is marked disturbed, superposition alone cannot establish the order. Structural evidence is needed.")
}

internal fun isEvolutionEvidenceProjectReady(observations:List<String>,inferences:List<String>,limitations:List<String>):Boolean =
    observations.size==5 && inferences.size==5 && limitations.size==5 &&
        (observations+inferences+limitations).all { it.trim().length>=8 }

@Composable
internal fun EvolutionEvidenceVirtualLab() {
    var lower by remember { mutableStateOf("120") }
    var upper by remember { mutableStateOf("80") }
    var undisturbed by remember { mutableStateOf(true) }
    var result by remember { mutableStateOf<StratigraphyReview?>(null) }
    var submitted by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Virtual investigation: read a fossil-bearing rock sequence",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Model two sedimentary layers. Layer L is below layer U. Enter illustrative numerical ages in millions of years before present. In an undisturbed sequence, the lower layer should generally be older.")
            OutlinedTextField(value=lower,onValueChange={lower=it;result=null},modifier=Modifier.fillMaxWidth(),label={Text("Age of lower layer L (million years)")})
            OutlinedTextField(value=upper,onValueChange={upper=it;result=null},modifier=Modifier.fillMaxWidth(),label={Text("Age of upper layer U (million years)")})
            Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked=undisturbed,onCheckedChange={undisturbed=it;result=null})
                Text("Assume the strata are undisturbed")
            }
            Button(onClick={result=reviewStratigraphy(lower,upper,undisturbed);submitted=true},modifier=Modifier.fillMaxWidth()) { Text("Interpret rock sequence") }
            if(submitted && result==null) Text("Enter two finite positive numerical ages.",color=MaterialTheme.colorScheme.error)
            result?.let {
                Text(if(it.consistent) "Interpretation available" else "Age-order conflict",fontWeight=FontWeight.Bold,color=if(it.consistent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                Text(it.interpretation)
                Text("Remember: superposition gives relative order, not an exact age. Numerical ages require suitable dating evidence, and folding, faulting or overturning can disrupt the sequence.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
internal fun EvolutionEvidenceSynthesisProject() {
    val labels=listOf("Fossil and geological evidence","Comparative anatomy","Embryological evidence","Physiological evidence","DNA or protein evidence")
    var observations by remember { mutableStateOf(List(5){""}) }
    var inferences by remember { mutableStateOf(List(5){""}) }
    var limitations by remember { mutableStateOf(List(5){""}) }
    var ready by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Evidence synthesis project: build an evolutionary evidence matrix",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("For each evidence category, record a specific observation, the evolutionary inference it supports, and one limitation or alternative explanation. Use examples from the lesson. Do not claim that one observation identifies a direct ancestor.")
            labels.forEachIndexed { index,label ->
                Text(label,fontWeight=FontWeight.Bold)
                OutlinedTextField(value=observations[index],onValueChange={v->observations=observations.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("Observation")})
                OutlinedTextField(value=inferences[index],onValueChange={v->inferences=inferences.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("What it supports")})
                OutlinedTextField(value=limitations[index],onValueChange={v->limitations=limitations.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("Limitation or alternative")})
            }
            Button(onClick={ready=isEvolutionEvidenceProjectReady(observations,inferences,limitations);submitted=true},modifier=Modifier.fillMaxWidth()) { Text("Review evidence matrix") }
            if(submitted && !ready) Text("Complete all 15 entries with specific explanations before submitting.",color=MaterialTheme.colorScheme.error)
            if(ready) {
                Text("Evidence matrix is complete and ready for subject-expert review.",fontWeight=FontWeight.SemiBold,color=MaterialTheme.colorScheme.primary)
                Text("Check that each inference follows from the observation, that the evidence categories are independent where possible, and that limitations are scientifically reasonable.")
                Text("This checks completeness, not the scientific accuracy of every claim. Your teacher or subject expert should review the interpretations.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
