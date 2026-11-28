package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun NigerianBiomesWorkedExample() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Worked example: compare rainfall seasonality", style = MaterialTheme.typography.titleMedium)
            Text("Station A records 1,800 mm of rain over 9 wet months. Station B records 900 mm over 5 wet months.")
            Text("Step 1: A receives 1,800 mm annually; B receives 900 mm.")
            Text("Step 2: A has 9 wet months; B has 5, so B has the longer dry season.")
            Text("Step 3: A is more consistent with humid southern forest conditions; B is more consistent with seasonal savanna conditions. Rainfall alone cannot identify an exact biome or prove which species occur there.")
            Text("Exam skill: state the data, compare them, then make a qualified ecological inference.", color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
internal fun NigerianBiomeInvestigationLab() {
    var rainfall by remember { mutableFloatStateOf(1200f) }
    var wetMonths by remember { mutableFloatStateOf(6f) }
    var altitude by remember { mutableFloatStateOf(300f) }
    var submitted by remember { mutableStateOf(false) }
    val zone = when {
        rainfall >= 1800f && wetMonths >= 9f -> "Humid southern forest conditions"
        rainfall >= 1000f && wetMonths >= 6f -> "Seasonal forest / derived-savanna transition"
        rainfall >= 650f && wetMonths >= 5f -> "Guinea or Sudan savanna conditions"
        else -> "Semi-arid Sahel-like conditions"
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual field investigation: identify an ecological zone", style = MaterialTheme.typography.titleLarge)
            Text("Change the measurements for a hypothetical Nigerian field station and predict broad vegetation conditions. This teaching model is not a validated biome classifier.")
            Text("Annual rainfall: " + rainfall.toInt() + " mm")
            Slider(value = rainfall, onValueChange = { rainfall = it; submitted = false }, valueRange = 300f..2500f, steps = 21)
            Text("Months with substantial rainfall: " + wetMonths.toInt())
            Slider(value = wetMonths, onValueChange = { wetMonths = it; submitted = false }, valueRange = 2f..12f, steps = 9)
            Text("Station altitude: " + altitude.toInt() + " m")
            Slider(value = altitude, onValueChange = { altitude = it; submitted = false }, valueRange = 0f..2400f, steps = 23)
            Button(onClick = { submitted = true }, modifier = Modifier.fillMaxWidth()) { Text("Interpret field station") }
            if (submitted) {
                Text("Model prediction: " + zone, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Text(if (altitude >= 1500f) "High altitude may produce cooler local conditions. Consider slope aspect, soil, exposure and land use before assigning a montane classification." else "Use rainfall seasonality, vegetation structure, soil and drainage to refine the classification.")
                Text("Investigation: which variable changed your prediction most? Why can this model not replace field identification?")
            }
        }
    }
}

@Composable
internal fun NigerianBiomesProjectBrief() {
    var selected by remember { mutableStateOf(setOf<Int>()) }
    val tasks = listOf(
        "Choose two contrasting Nigerian ecological zones and locate them on a map.",
        "Construct a monthly rainfall table and calculate annual totals.",
        "Compare wet-season length, vegetation structure and two adaptations.",
        "Explain one human pressure and propose a conservation response.",
        "State one limitation and one additional measurement you would collect."
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Applied project: compare two Nigerian ecological zones", style = MaterialTheme.typography.titleMedium)
            Text("Produce a two-page field comparison or labelled poster. Use evidence rather than unsupported lists.")
            tasks.forEachIndexed { index, task ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Checkbox(checked = index in selected, onCheckedChange = { checked ->
                        selected = if (checked) selected + index else selected - index
                    })
                    Text(task, modifier = Modifier.weight(1f))
                }
            }
            Text("Project preparation: " + selected.size + "/" + tasks.size + " tasks checked")
            Text(if (selected.size == tasks.size) "Planning requirements reviewed. Complete the written comparison in the project workspace and submit it for review." else "Tick each task as you complete the research and analysis.")
        }
    }
}
