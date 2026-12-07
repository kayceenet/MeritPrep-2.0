package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.MeritDatabase

internal data class EvaporativeCoolingMetrics(
    val temperatureDropC: Double,
    val meanCoolingRateCPerMinute: Double
)

internal fun calculateEvaporativeCoolingMetrics(
    initialTemperatureC: Double,
    finalTemperatureC: Double,
    durationMinutes: Double
): EvaporativeCoolingMetrics? {
    if (!initialTemperatureC.isFinite() || !finalTemperatureC.isFinite() ||
        !durationMinutes.isFinite() || durationMinutes <= 0.0
    ) return null
    val drop = initialTemperatureC - finalTemperatureC
    return EvaporativeCoolingMetrics(drop, drop / durationMinutes)
}

internal data class CoordinationHomeostasisProjectDraft(
    val initialTemperature: String = "30.0",
    val stillAirFinalTemperature: String = "",
    val airflowFinalTemperature: String = "",
    val durationMinutes: String = "5",
    val report: String = "",
    val hasSavedData: Boolean = false
)

internal fun parseCoordinationHomeostasisProjectDraft(body: String): CoordinationHomeostasisProjectDraft {
    if (body.isBlank()) return CoordinationHomeostasisProjectDraft()
    fun value(label: String, fallback: String): String =
        body.lineSequence().firstOrNull { it.startsWith("$label:") }
            ?.substringAfter(":")
            ?.trim()
            ?.substringBefore(" °C")
            ?.substringBefore(" minutes")
            ?: fallback
    val report = body.substringAfter("Report:\\n", "").trimEnd()
    return CoordinationHomeostasisProjectDraft(
        initialTemperature = value("Initial temperature", "30.0"),
        stillAirFinalTemperature = value("Still-air final temperature", ""),
        airflowFinalTemperature = value("Airflow final temperature", ""),
        durationMinutes = value("Duration", "5"),
        report = report,
        hasSavedData = true
    )
}

internal object CoordinationHomeostasisProjectSpec {
    val rubric = listOf(
        "Aim and testable hypothesis" to 2,
        "Independent, dependent and controlled variables" to 3,
        "Repeatable method and safety" to 4,
        "Raw observations and suitable table" to 3,
        "Correct temperature-drop and cooling-rate calculations" to 3,
        "Interpretation linked to sweating and ADH-controlled water balance" to 3,
        "Limitations and evaluation" to 2
    )
    val totalMarks: Int get() = rubric.sumOf { it.second }
}

@Composable
fun CoordinationHomeostasisProject() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    val noteId = "lesson-project-bio-coordination-homeostasis"
    val restored = remember { parseCoordinationHomeostasisProjectDraft(database.getNoteBody(noteId).orEmpty()) }
    var initialTemperature by remember { mutableStateOf(restored.initialTemperature) }
    var stillAirFinal by remember { mutableStateOf(restored.stillAirFinalTemperature) }
    var airflowFinal by remember { mutableStateOf(restored.airflowFinalTemperature) }
    var duration by remember { mutableStateOf(restored.durationMinutes) }
    var report by remember { mutableStateOf(restored.report) }
    var saved by remember { mutableStateOf(restored.hasSavedData) }

    val initial = initialTemperature.toDoubleOrNull()
    val still = stillAirFinal.toDoubleOrNull()
    val moving = airflowFinal.toDoubleOrNull()
    val minutes = duration.toDoubleOrNull()
    val stillMetrics = if (initial != null && still != null && minutes != null) {
        calculateEvaporativeCoolingMetrics(initial, still, minutes)
    } else null
    val airflowMetrics = if (initial != null && moving != null && minutes != null) {
        calculateEvaporativeCoolingMetrics(initial, moving, minutes)
    } else null
    val measurementsReady = stillMetrics != null && airflowMetrics != null

    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("PROJECT: EVAPORATIVE COOLING AND HOMEOSTASIS", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Investigate how airflow changes evaporation from a wet surface. Use the results as a model for sweating and explain how the body also regulates water loss through ADH.", style = MaterialTheme.typography.bodyMedium)
        Text("Aim and hypothesis", fontWeight = FontWeight.Bold)
        Text("Compare the cooling of two identical wet cotton strips: one in still air and one exposed to gentle airflow. Predict which will cool faster and explain why.")
        Text("Materials", fontWeight = FontWeight.Bold)
        Text("Two identical thermometers, equal cotton strips or paper towels, water, a stopwatch, two stands or supports and a hand fan or safely positioned fan.")
        Text("Variables", fontWeight = FontWeight.Bold)
        Text("Independent: airflow condition. Dependent: temperature change over time. Controls: initial temperature, cloth size and wetness, water volume, thermometer type, exposure time and room conditions.")
        Text("Method", fontWeight = FontWeight.Bold)
        listOf(
            "Allow both thermometers to reach the same starting temperature.",
            "Wrap each bulb with an equal amount of cotton dampened with the same volume of water.",
            "Leave one thermometer in still air and expose the other to gentle airflow.",
            "Record both temperatures at the start and at one-minute intervals for five minutes.",
            "Repeat the comparison at least three times and calculate mean final temperatures before comparing conditions."
        ).forEachIndexed { index, step -> Text("${index + 1}. $step", style = MaterialTheme.typography.bodySmall) }
        Text("Safety", fontWeight = FontWeight.Bold)
        Text("Keep water away from electrical equipment. Use hand-fanning if a safe fan arrangement is unavailable. Do not use hot water, and handle glass thermometers carefully.")
        Text("Enter the initial temperature and the mean final temperatures from your repeated trials.")
        OutlinedTextField(initialTemperature, { initialTemperature = it; saved = false }, modifier = Modifier.fillMaxWidth(), label = { Text("Initial temperature (°C)") }, singleLine = true)
        OutlinedTextField(stillAirFinal, { stillAirFinal = it; saved = false }, modifier = Modifier.fillMaxWidth(), label = { Text("Mean final temperature — still air (°C)") }, singleLine = true)
        OutlinedTextField(airflowFinal, { airflowFinal = it; saved = false }, modifier = Modifier.fillMaxWidth(), label = { Text("Mean final temperature — airflow (°C)") }, singleLine = true)
        OutlinedTextField(duration, { duration = it; saved = false }, modifier = Modifier.fillMaxWidth(), label = { Text("Exposure duration (minutes)") }, singleLine = true)
        if (measurementsReady) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Calculated results", fontWeight = FontWeight.Bold)
                    Text("Still air: temperature decrease = ${"%.2f".format(stillMetrics!!.temperatureDropC)} °C; mean cooling rate = ${"%.2f".format(stillMetrics.meanCoolingRateCPerMinute)} °C/min.")
                    Text("Airflow: temperature decrease = ${"%.2f".format(airflowMetrics!!.temperatureDropC)} °C; mean cooling rate = ${"%.2f".format(airflowMetrics.meanCoolingRateCPerMinute)} °C/min.")
                    Text("Temperature decrease = initial temperature − final temperature. Mean cooling rate = temperature decrease ÷ elapsed time.", style = MaterialTheme.typography.bodySmall)
                }
            }
        } else {
            Text("Enter valid temperatures and a positive duration to calculate the temperature decrease and mean cooling rate.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text("Observations, graph and interpretation", fontWeight = FontWeight.Bold)
        Text("Record the raw temperature at each minute for both conditions in a table. Plot temperature against time for still air and airflow. Explain how moving air removes the humid boundary layer and increases evaporation. Evaporation takes latent heat from the wet cloth, lowering its temperature. Relate this to sweat evaporation from human skin; explain that this model does not reproduce blood-vessel responses or the full physiology of thermoregulation.")
        Text("Homeostasis extension", fontWeight = FontWeight.Bold)
        Text("Explain how water loss through sweating can increase blood osmolarity, how hypothalamic osmoreceptors stimulate ADH release, and how ADH increases water reabsorption in kidney collecting ducts.")
        Text("Evaluation and limitations", fontWeight = FontWeight.Bold)
        Text("Discuss room humidity, unequal cloth wetness, airflow strength, thermometer response time and repeatability. State why the wet-cloth model is an analogy rather than a complete model of human thermoregulation.")
        OutlinedTextField(
            value = report,
            onValueChange = { report = it; saved = false },
            modifier = Modifier.fillMaxWidth(),
            minLines = 5,
            label = { Text("Project report, observations, graph description and evaluation") }
        )
        Button(
            onClick = {
                val savedText = buildString {
                    appendLine("Initial temperature: $initialTemperature °C")
                    appendLine("Still-air final temperature: $stillAirFinal °C")
                    appendLine("Airflow final temperature: $airflowFinal °C")
                    appendLine("Duration: $duration minutes")
                    appendLine("Still-air result: $stillMetrics")
                    appendLine("Airflow result: $airflowMetrics")
                    appendLine("Report:")
                    appendLine(report)
                }
                database.saveNote(noteId, "bio-coordination", "Evaporative cooling and homeostasis project", savedText)
                saved = true
            },
            enabled = measurementsReady && report.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save project report on this device") }
        if (saved) Text("Project report saved locally.", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        Text("Marking rubric — ${CoordinationHomeostasisProjectSpec.totalMarks} marks", fontWeight = FontWeight.Bold)
        CoordinationHomeostasisProjectSpec.rubric.forEach { (criterion, marks) ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(criterion, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                Text("$marks", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            }
        }
        Text("Award marks for evidence and scientific reasoning. Do not treat the model as a clinical measurement or use it to diagnose a health condition.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
