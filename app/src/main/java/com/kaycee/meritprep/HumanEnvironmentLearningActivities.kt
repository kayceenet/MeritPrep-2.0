package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal val communityEnvironmentalHealthProjectRubric = listOf(
    "Aim, site description and focused environmental-health question" to 2,
    "Permission, safe observation method and dated site record" to 3,
    "Hazard identification and justified likely exposure route" to 4,
    "Raw observations, counts or measurements recorded with units" to 4,
    "Scientific interpretation of health and ecological effects" to 4,
    "Intervention matched to the hazard and responsible persons" to 4,
    "Measurable baseline/follow-up indicator and review date" to 3,
    "Conclusion, limitations, ethics and safety" to 2
)

@Composable
internal fun HumanHealthTransmissionVirtualLab() {
    var route by remember { mutableStateOf("Faecal–oral") }
    var intervention by remember { mutableStateOf("Safe water and handwashing") }
    val explanation = when (route) {
        "Faecal–oral" -> when (intervention) {
            "Safe water and handwashing" -> "This interrupts transfer of faecal contamination to food, water or hands before pathogens reach another person's mouth."
            "Respiratory hygiene" -> "This does not directly interrupt the selected faecal–oral route. Choose safe water, sanitation or hand hygiene."
            else -> "Mosquito control does not directly interrupt the selected faecal–oral route."
        }
        "Respiratory" -> when (intervention) {
            "Respiratory hygiene" -> "Ventilation, appropriate respiratory hygiene and staying away from others when infectious can reduce exposure to infectious particles."
            "Safe water and handwashing" -> "Hand hygiene can reduce some contact transmission, but safe water alone does not control inhalation of infectious particles."
            else -> "Mosquito control does not directly interrupt the selected respiratory route."
        }
        else -> when (intervention) {
            "Mosquito control" -> "Insecticide-treated nets, suitable vector control and reducing breeding opportunities can reduce contact with mosquito vectors."
            "Safe water and handwashing" -> "These are valuable public-health measures but do not directly prevent an infected mosquito from biting."
            else -> "Respiratory hygiene does not directly interrupt mosquito-borne transmission."
        }
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Transmission-chain investigation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Choose a route and an intervention. Decide whether the intervention interrupts the selected route; this is a conceptual model, not a numerical prediction of infection risk.")
            Text("Transmission route", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("Faecal–oral", "Respiratory", "Vector-borne").forEach {
                    FilterChip(selected = route == it, onClick = { route = it }, label = { Text(it) })
                }
            }
            Text("Intervention", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("Safe water and handwashing", "Respiratory hygiene", "Mosquito control").forEach {
                    FilterChip(selected = intervention == it, onClick = { intervention = it }, label = { Text(it) })
                }
            }
            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("MODEL INTERPRETATION", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                    Text(explanation, style = MaterialTheme.typography.bodyLarge)
                }
            }
            Text("Scientific limitation: real transmission depends on pathogen, infectious dose, host susceptibility, exposure duration, local conditions and combined interventions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun CommunityEnvironmentalHealthProject() {
    var site by remember { mutableStateOf("") }
    var observation by remember { mutableStateOf("") }
    var evidence by remember { mutableStateOf("") }
    var intervention by remember { mutableStateOf("") }
    var indicator by remember { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Community environmental-health audit", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Investigation question: what environmental hazard can be observed safely at the selected site, how could people or other organisms be exposed, and which practical control would reduce that exposure?")
            Text("Choose one accessible school or neighbourhood site. Obtain permission and observe from a safe distance. Never handle sewage, medical waste, sharp objects, stagnant water, unknown chemicals or suspected contaminated materials.")

            Text("Examples of hazards and possible pathways", fontWeight = FontWeight.SemiBold)
            Text("Uncovered refuse may attract flies or rodents; standing water in containers may provide mosquito breeding sites; open burning produces smoke and fine particles that can be inhaled; sewage entering a water source may create a faecal–oral exposure risk. These observations identify possible hazards, not proof that a particular disease is present.")

            Text("Field record", fontWeight = FontWeight.SemiBold)
            OutlinedTextField(value = site, onValueChange = { site = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Site description and observation date") }, minLines = 1)
            OutlinedTextField(value = observation, onValueChange = { observation = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Observed hazard and likely source") }, minLines = 2)
            OutlinedTextField(value = evidence, onValueChange = { evidence = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Evidence: counts, safe measurements, sketch or permitted photographs") }, minLines = 2)
            OutlinedTextField(value = intervention, onValueChange = { intervention = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Proposed control, responsible person and why it matches the exposure route") }, minLines = 2)
            OutlinedTextField(value = indicator, onValueChange = { indicator = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Baseline indicator, repeat method and review date") }, minLines = 2)

            Text("Investigation method", fontWeight = FontWeight.SemiBold)
            Text("1. Record the date, general site location, weather and land use without collecting personal identifiers. 2. Describe only what you can observe safely and distinguish direct evidence from an inference. 3. Trace a plausible source → pathway → exposed organism or population. 4. Select a control that interrupts the source or exposure route. 5. Define one measurable baseline indicator and repeat the same observation method at the planned review date. Examples include the number of uncovered water containers in a fixed area or the number of refuse piles visible along a fixed route.")
            Text("Do not ask residents to disclose diagnoses, record names or photograph identifiable people. Do not enter unsafe locations or attempt to test unknown substances.")

            Text("Project report", fontWeight = FontWeight.SemiBold)
            Text("Submit the question, site description, method, evidence table or labelled sketch, hazard and exposure pathway, justified intervention, responsible persons, follow-up indicator, conclusion and at least two limitations. A before-and-after change does not by itself prove that the intervention caused the result.")

            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks", fontWeight = FontWeight.Bold)
                    communityEnvironmentalHealthProjectRubric.forEach { (criterion, marks) ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(criterion, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                            Text("$marks", fontWeight = FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${communityEnvironmentalHealthProjectRubric.sumOf { it.second }} marks", fontWeight = FontWeight.Bold)
                }
            }
            Text("Safety and ethics: observe only from safe public or approved areas, use no personal health records, do not handle hazardous materials and refer serious hazards to a responsible adult or appropriate authority.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
