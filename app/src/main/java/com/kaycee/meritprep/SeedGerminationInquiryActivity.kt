package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp


internal enum class GerminationPattern { EPIGEAL, HYPOGEAL, INCONSISTENT }
internal enum class GerminationAxis { HYPOCOTYL, EPICOTYL }
internal data class GerminationTypeEvidence(
    val cotyledonsAboveSoil: Boolean,
    val elongatingAxis: GerminationAxis
)
internal data class GerminationTypeAssessment(
    val pattern: GerminationPattern,
    val explanation: String
)
internal object GerminationTypeModel {
    fun assess(evidence: GerminationTypeEvidence): GerminationTypeAssessment =
        when {
            evidence.cotyledonsAboveSoil && evidence.elongatingAxis == GerminationAxis.HYPOCOTYL ->
                GerminationTypeAssessment(
                    GerminationPattern.EPIGEAL,
                    "The hypocotyl elongates and carries the cotyledons above the soil. The cotyledons may become green and photosynthetic for a time. Bean and castor are common examples."
                )
            !evidence.cotyledonsAboveSoil && evidence.elongatingAxis == GerminationAxis.EPICOTYL ->
                GerminationTypeAssessment(
                    GerminationPattern.HYPOGEAL,
                    "The epicotyl elongates while the cotyledons remain below the soil, where they continue to serve mainly as food reserves. Pea and maize are common examples."
                )
            else -> GerminationTypeAssessment(
                GerminationPattern.INCONSISTENT,
                "The two observations do not match the usual defining pattern. Recheck the specimen orientation, cotyledon position and which embryonic axis is elongating."
            )
        }

    fun predictionMatches(prediction: GerminationPattern, evidence: GerminationTypeEvidence): Boolean =
        prediction == assess(evidence).pattern
}

internal data class SeedGerminationConditions(
    val waterAvailability: Float,
    val oxygenAvailability: Float,
    val temperatureCelsius: Float,
    val dormancyBroken: Boolean,
    val viable: Boolean = true
)

internal enum class GerminationReadiness {
    NON_VIABLE, WATER_LIMITED, OXYGEN_LIMITED, TEMPERATURE_UNSUITABLE, DORMANT, FAVOURABLE
}

internal data class GerminationAssessment(
    val readiness: GerminationReadiness,
    val limitingFactors: List<String>,
    val explanation: String,
    val sequence: List<String>
)

internal object SeedGerminationModel {
    // Deliberately illustrative thresholds for a generic teaching model, not species-specific optima.
    fun predictionMatches(prediction: GerminationReadiness, assessment: GerminationAssessment): Boolean =
        prediction == assessment.readiness

    fun assess(conditions: SeedGerminationConditions): GerminationAssessment {
        val limits = buildList {
            if (!conditions.viable) {
                add("Embryo is no longer viable")
            } else {
                if (conditions.waterAvailability < 35f) add("Insufficient water for effective imbibition")
                if (conditions.oxygenAvailability < 30f) add("Insufficient oxygen for normal aerobic respiration")
                if (conditions.temperatureCelsius !in 15f..35f) add("Temperature outside this model's assumed suitable range")
                if (!conditions.dormancyBroken) add("Dormancy has not been broken")
            }
        }
        val readiness = when {
            !conditions.viable -> GerminationReadiness.NON_VIABLE
            conditions.waterAvailability < 35f -> GerminationReadiness.WATER_LIMITED
            conditions.oxygenAvailability < 30f -> GerminationReadiness.OXYGEN_LIMITED
            conditions.temperatureCelsius !in 15f..35f -> GerminationReadiness.TEMPERATURE_UNSUITABLE
            !conditions.dormancyBroken -> GerminationReadiness.DORMANT
            else -> GerminationReadiness.FAVOURABLE
        }
        val explanation = when (readiness) {
            GerminationReadiness.NON_VIABLE -> "A non-viable seed has a dead or irreversibly damaged embryo and cannot germinate, even when water, oxygen and temperature are suitable. This differs from dormancy: a dormant seed is alive and viable but temporarily prevented from germinating until a specific requirement is met."
            GerminationReadiness.WATER_LIMITED -> "Water uptake (imbibition) is needed to rehydrate tissues, activate metabolism and mobilise stored food. A dry seed may remain viable but cannot begin normal germination."
            GerminationReadiness.OXYGEN_LIMITED -> "Oxygen supports aerobic respiration. Waterlogged conditions can reduce air spaces and slow oxygen diffusion to the seed; lack of oxygen restricts energy supply."
            GerminationReadiness.TEMPERATURE_UNSUITABLE -> "Temperature affects enzyme-controlled reactions. Very low temperatures slow metabolism, while excessive heat can damage enzymes and living tissues. Suitable ranges vary by species."
            GerminationReadiness.DORMANT -> "A dormant seed is viable but does not germinate until its particular dormancy requirement is satisfied. Different species may require light, chilling, scarification or other cues."
            GerminationReadiness.FAVOURABLE -> "The selected conditions meet this model's assumptions. Imbibition can begin, respiration and enzyme activity support mobilisation of reserves, the radicle emerges first, and the plumule develops into the shoot."
        }
        val sequence = when (readiness) {
            GerminationReadiness.NON_VIABLE -> listOf("1. The embryo is dead or irreversibly damaged.", "2. Improving water, oxygen or temperature cannot restore viability.", "3. Distinguish this from a viable dormant seed, which may germinate after its dormancy requirement is satisfied.")
            GerminationReadiness.FAVOURABLE -> listOf(
                "1. Imbibition: the dry seed absorbs water and swells",
                "2. Metabolic reactivation: enzymes mobilise stored food and respiration releases energy",
                "3. Radicle emergence: the embryonic root breaks through the seed coat",
                "4. Plumule development: the embryonic shoot grows; the seedling later becomes photosynthetic"
            )
            else -> listOf(
                "1. The seed remains ungerminated under the selected limiting condition",
                "2. Correct the limiting condition; do not assume that soil or fertiliser can replace water, oxygen or suitable temperature",
                "3. Once conditions and dormancy requirements are satisfied, normal germination may proceed"
            )
        }
        return GerminationAssessment(readiness, limits, explanation, sequence)
    }
}

@Composable
fun SeedGerminationInquiryActivity() {
    var water by remember { mutableFloatStateOf(65f) }
    var oxygen by remember { mutableFloatStateOf(70f) }
    var temperature by remember { mutableFloatStateOf(25f) }
    var dormancyBroken by remember { mutableStateOf(true) }
    var viable by remember { mutableStateOf(true) }
    val assessment = remember(water, oxygen, temperature, dormancyBroken, viable) {
        SeedGerminationModel.assess(SeedGerminationConditions(water, oxygen, temperature, dormancyBroken, viable))
    }
    var prediction by remember(water, oxygen, temperature, dormancyBroken, viable) {
        mutableStateOf<GerminationReadiness?>(null)
    }
    var revealed by remember(water, oxygen, temperature, dormancyBroken, viable) {
        mutableStateOf(false)
    }
    val predictionOptions = listOf(
        GerminationReadiness.FAVOURABLE to "Favourable",
        GerminationReadiness.WATER_LIMITED to "Water limited",
        GerminationReadiness.OXYGEN_LIMITED to "Oxygen limited",
        GerminationReadiness.TEMPERATURE_UNSUITABLE to "Temperature unsuitable",
        GerminationReadiness.DORMANT to "Dormant",
        GerminationReadiness.NON_VIABLE to "Non-viable"
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Virtual lab: investigate seed germination", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Change one condition at a time. Before revealing the model, predict the main outcome. Then compare your prediction with the explanation and sequence.")
            Text("Water availability: ${water.toInt()} / 100", fontWeight = FontWeight.SemiBold)
            Slider(value = water, onValueChange = { water = it }, valueRange = 0f..100f)
            Text("Oxygen availability: ${oxygen.toInt()} / 100", fontWeight = FontWeight.SemiBold)
            Slider(value = oxygen, onValueChange = { oxygen = it }, valueRange = 0f..100f)
            Text("Temperature: ${temperature.toInt()} °C", fontWeight = FontWeight.SemiBold)
            Slider(value = temperature, onValueChange = { temperature = it }, valueRange = 5f..45f)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) {
                    Text("Dormancy requirement satisfied", fontWeight = FontWeight.SemiBold)
                    Text("Toggle off to model a viable dormant seed", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = dormancyBroken, onCheckedChange = { dormancyBroken = it })
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) {
                    Text("Seed is viable", fontWeight = FontWeight.SemiBold)
                    Text("Toggle off to model a dead or irreversibly damaged embryo", style = MaterialTheme.typography.bodySmall)
                }
                Switch(checked = viable, onCheckedChange = { viable = it })
            }
            Text("Your prediction", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                predictionOptions.forEach { (readiness, label) ->
                    FilterChip(
                        selected = prediction == readiness,
                        onClick = { prediction = readiness; revealed = false },
                        label = { Text(label) }
                    )
                }
            }
            Button(
                onClick = { revealed = true },
                enabled = prediction != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reveal model outcome")
            }
            if (revealed && prediction != null) {
                val matched = SeedGerminationModel.predictionMatches(prediction!!, assessment)
                Text(
                    if (matched) "Prediction matched the model." else "Prediction not matched. Compare your reasoning with the limiting factor below.",
                    color = if (matched) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    if (assessment.readiness == GerminationReadiness.FAVOURABLE) "Model outcome: conditions favourable" else "Model outcome: germination limited",
                    style = MaterialTheme.typography.titleMedium,
                    color = if (assessment.readiness == GerminationReadiness.FAVOURABLE) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                if (assessment.limitingFactors.isNotEmpty()) {
                    Text("Limiting factor(s)", fontWeight = FontWeight.SemiBold)
                    assessment.limitingFactors.forEach { Text("• $it") }
                }
                Text(assessment.explanation, style = MaterialTheme.typography.bodyMedium)
                Text("Sequence and interpretation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                assessment.sequence.forEach { Text(it, style = MaterialTheme.typography.bodyMedium) }
            } else {
                Text("Select a prediction to unlock the model explanation. Changing any condition resets the prediction.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text("Scientific model limits", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            Text("The 0–100 water and oxygen controls and the 15–35 °C suitable range are teaching assumptions, not measured values or universal biological thresholds. Real germination requirements depend on seed species, viability, dormancy and experimental conditions. This simulation illustrates limiting factors; it does not predict a real germination percentage or time.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
