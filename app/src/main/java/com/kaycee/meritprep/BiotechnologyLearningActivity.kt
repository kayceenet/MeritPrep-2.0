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
import java.util.Locale

internal data class FermentationRateResult(
    val gasProducedMl: Double,
    val elapsedMinutes: Double,
    val rateMlPerMinute: Double
)

internal fun calculateFermentationRate(
    initialGasMl: Double,
    finalGasMl: Double,
    elapsedMinutes: Double
): FermentationRateResult? {
    if (!initialGasMl.isFinite() || !finalGasMl.isFinite() || !elapsedMinutes.isFinite()) return null
    if (initialGasMl < 0.0 || finalGasMl < initialGasMl || elapsedMinutes <= 0.0) return null
    val produced = finalGasMl - initialGasMl
    return FermentationRateResult(produced, elapsedMinutes, produced / elapsedMinutes)
}

internal val biotechnologyIndustryProjectRubric = listOf(
    "Industry sector, practical need and defined product target" to 2,
    "Biological agent and scientific rationale" to 3,
    "Raw material/substrate and preparation" to 3,
    "Process flow, conditions and biological mechanism" to 4,
    "Useful product, application and quality specification" to 3,
    "Contamination control, safety and environmental management" to 4,
    "Monitoring, data collection and product-quality testing" to 4,
    "Ethical, economic, sustainability limits and conclusion" to 3
)

internal fun isBiotechnologyProjectReady(
    industry: String,
    biologicalAgent: String,
    rawMaterial: String,
    process: String,
    product: String,
    qualityAndSafetyControl: String
): Boolean = listOf(industry, biologicalAgent, rawMaterial, process, product, qualityAndSafetyControl)
    .all { it.trim().length >= 8 }

@Composable
internal fun BiotechnologyIndustryProject() {
    var industry by remember { mutableStateOf("") }
    var agent by remember { mutableStateOf("") }
    var rawMaterial by remember { mutableStateOf("") }
    var process by remember { mutableStateOf("") }
    var product by remember { mutableStateOf("") }
    var controls by remember { mutableStateOf("") }
    var reviewed by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Applied project: design a biotechnology process",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Choose one sector studied in this lesson: agriculture, medicine, pharmaceuticals or food. Propose a realistic process and explain how the biological system produces a useful result.")
            OutlinedTextField(value=industry,onValueChange={industry=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Industry and practical need")})
            OutlinedTextField(value=agent,onValueChange={agent=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Organism, cell, enzyme or biological agent")})
            OutlinedTextField(value=rawMaterial,onValueChange={rawMaterial=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Raw material or starting material")})
            OutlinedTextField(value=process,onValueChange={process=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Biological process and key conditions")})
            OutlinedTextField(value=product,onValueChange={product=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Useful product and how it is applied")})
            OutlinedTextField(value=controls,onValueChange={controls=it;reviewed=false},modifier=Modifier.fillMaxWidth(),label={Text("Quality, safety and environmental controls")})
            Button(onClick={
                reviewed=isBiotechnologyProjectReady(industry,agent,rawMaterial,process,product,controls)
                submitted=true
            },modifier=Modifier.fillMaxWidth()) { Text("Review project plan") }
            if(submitted && !reviewed) Text("Complete all six fields with specific explanations before submitting the project for review.",color=MaterialTheme.colorScheme.error)
            if(reviewed) {
                Text("Project plan ready for teacher or subject-expert review.",fontWeight=FontWeight.SemiBold,color=MaterialTheme.colorScheme.primary)
                Text("Check your work: the agent must match the process; the raw material must supply the required substrate; the product must meet the stated need; and the controls must address contamination, quality and relevant environmental risks.")
                Text("This check confirms that the plan has the required components. It is not a laboratory safety approval or evidence that the process has been experimentally validated.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks",fontWeight=FontWeight.Bold)
                    biotechnologyIndustryProjectRubric.forEach { (criterion,marks) ->
                        androidx.compose.foundation.layout.Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${biotechnologyIndustryProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
internal fun BiotechnologyFermentationInvestigation() {
    var initial by remember { mutableStateOf("0") }
    var final by remember { mutableStateOf("24") }
    var minutes by remember { mutableStateOf("20") }
    var result by remember { mutableStateOf<FermentationRateResult?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text("Food biotechnology: yeast fermentation investigation",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Use measured gas-volume readings from a supervised yeast-and-sugar investigation. Enter the initial and final carbon-dioxide volumes and the elapsed time. The model calculates the average gas-production rate; it does not invent a result for your experiment.")
            OutlinedTextField(value=initial,onValueChange={initial=it;result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Initial gas volume (mL)")})
            OutlinedTextField(value=final,onValueChange={final=it;result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Final gas volume (mL)")})
            OutlinedTextField(value=minutes,onValueChange={minutes=it;result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Elapsed time (minutes)")})
            Button(onClick={
                val start=initial.toDoubleOrNull()
                val end=final.toDoubleOrNull()
                val duration=minutes.toDoubleOrNull()
                val calculated=if(start!=null && end!=null && duration!=null) calculateFermentationRate(start,end,duration) else null
                result=calculated
                error=if(calculated==null) "Enter valid non-negative gas readings, a final reading not below the initial reading, and a time greater than zero." else null
            },modifier=Modifier.fillMaxWidth()) { Text("Calculate fermentation rate") }
            error?.let { Text(it,color=MaterialTheme.colorScheme.error) }
            result?.let {
                Text("Carbon dioxide produced: "+String.format(Locale.US,"%.2f",it.gasProducedMl)+" mL",fontWeight=FontWeight.SemiBold)
                Text("Average production rate: "+String.format(Locale.US,"%.3f",it.rateMlPerMinute)+" mL/min")
                Text("Rate = (final gas volume − initial gas volume) ÷ elapsed time.")
            }
            Text("Plan a fair test: keep yeast amount, sugar concentration, liquid volume and apparatus constant when testing one factor. Change only the selected factor, such as temperature. Repeat trials, record units and compare averages. Include a control without live yeast where appropriate.",style=MaterialTheme.typography.bodySmall)
            Text("Safety: use clean apparatus, do not seal a rigid vessel in a way that allows pressure to build, do not taste experimental mixtures, and follow teacher supervision and local laboratory rules.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
