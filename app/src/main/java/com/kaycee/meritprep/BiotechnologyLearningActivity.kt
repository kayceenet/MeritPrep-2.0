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
