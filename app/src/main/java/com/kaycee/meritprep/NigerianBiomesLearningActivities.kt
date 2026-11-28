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


/**
 * Original climate-data interpretation practice. Values are illustrative teaching data,
 * not observations attributed to named Nigerian weather stations.
 */
@Composable
internal fun NigerianBiomesDataInterpretationAssessment() {
    val questions = listOf(
        Triple(
            "Using the monthly values, what is Station A's annual rainfall total?",
            listOf("1,480 mm", "1,680 mm", "1,890 mm", "2,080 mm"),
            1
        ),
        Triple(
            "If a wet month is defined here as at least 50 mm of rainfall, how many wet months does Station B have?",
            listOf("4 months", "5 months", "6 months", "8 months"),
            2
        ),
        Triple(
            "Which conclusion is best supported by the two rainfall records?",
            listOf(
                "Station B has a longer dry season than Station A",
                "Both stations must have identical vegetation",
                "Rainfall proves the exact plant species at each station",
                "Station A must be a mangrove swamp"
            ),
            0
        )
    )
    val explanations = listOf(
        "Add the twelve monthly values for Station A: the total is 1,680 mm.",
        "Station B reaches at least 50 mm from April through September: six months.",
        "Station B has fewer wet months, so its dry season is longer. Climate data support a cautious comparison; they do not identify exact species or prove a specific ecosystem."
    )
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var checked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Climate-data interpretation", style = MaterialTheme.typography.titleLarge)
            Text("Illustrative monthly rainfall (mm). These are constructed practice data, not measured records from named stations.")
            Text("Month: Jan Feb Mar Apr May Jun Jul Aug Sep Oct Nov Dec", style = MaterialTheme.typography.bodySmall)
            Text("Station A: 180 160 190 210 220 180 140 120 100 80 60 40", style = MaterialTheme.typography.bodySmall)
            Text("Station B: 0 0 20 80 160 180 150 110 70 20 0 0", style = MaterialTheme.typography.bodySmall)
            Divider()
            if (!finished) {
                val question = questions[index]
                Text("Question ${index + 1} of ${questions.size}", style = MaterialTheme.typography.labelLarge)
                Text(question.first, style = MaterialTheme.typography.titleMedium)
                question.second.forEachIndexed { optionIndex, option ->
                    OutlinedButton(
                        onClick = { if (!checked) selected = optionIndex },
                        enabled = !checked,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (selected == optionIndex) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface
                        )
                    ) { Text(('A' + optionIndex) + ". " + option, modifier = Modifier.fillMaxWidth()) }
                }
                if (checked) {
                    val correct = selected == question.third
                    Text(if (correct) "Correct" else "Not quite", color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                    Text(explanations[index], style = MaterialTheme.typography.bodyMedium)
                    Button(onClick = {
                        if (index == questions.lastIndex) finished = true
                        else {
                            index++
                            selected = -1
                            checked = false
                        }
                    }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (index == questions.lastIndex) "See result" else "Next question")
                    }
                } else {
                    Button(onClick = { if (selected == question.third) score++; checked = true }, enabled = selected >= 0, modifier = Modifier.fillMaxWidth()) {
                        Text("Check answer")
                    }
                }
            } else {
                Text("Result: $score / ${questions.size}", style = MaterialTheme.typography.headlineSmall)
                Text(if (score == questions.size) "Excellent data interpretation. You used the table accurately and limited your ecological conclusion to the evidence." else "Review the worked explanations, especially annual totals, wet-month criteria and the limits of climate-only classification.")
                OutlinedButton(onClick = {
                    index = 0
                    selected = -1
                    checked = false
                    score = 0
                    finished = false
                }, modifier = Modifier.fillMaxWidth()) { Text("Try again") }
            }
        }
    }
}


/** Summary calculations used in a quadrat-based vegetation survey. */
internal data class QuadratSurveySummary(
    val totalCount: Int,
    val densityPerSquareMetre: Double,
    val frequencyPercent: Double
)

internal fun summariseQuadratCounts(
    counts: List<Int>,
    quadratAreaSquareMetres: Double
): QuadratSurveySummary {
    require(counts.isNotEmpty()) { "At least one quadrat is required." }
    require(counts.all { it >= 0 }) { "Organism counts cannot be negative." }
    require(quadratAreaSquareMetres > 0.0) { "Quadrat area must be greater than zero." }
    val totalArea = counts.size * quadratAreaSquareMetres
    return QuadratSurveySummary(
        totalCount = counts.sum(),
        densityPerSquareMetre = counts.sum() / totalArea,
        frequencyPercent = counts.count { it > 0 } * 100.0 / counts.size
    )
}

/**
 * Original WAEC-style structured theory practice. This is not a reproduced past question.
 * The marking guide rewards linked comparisons and explanations, not unsupported lists.
 */
@Composable
internal fun NigerianBiomesWaecTheoryPractice() {
    var showGuide by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC theory practice: compare ecological zones", style = MaterialTheme.typography.titleLarge)
            Text("Original structured practice • 10 marks")
            Text("A student is comparing a tropical rainforest site in southern Nigeria with a Sudan savanna site in northern Nigeria.")
            Text("(a) State and explain four differences between the two sites, using rainfall, seasonality, vegetation structure and plant adaptations. (8 marks)")
            Text("(b) Give two reasons why rainfall data alone cannot identify every organism present at a site. (2 marks)")
            OutlinedButton(onClick = { showGuide = !showGuide }, modifier = Modifier.fillMaxWidth()) {
                Text(if (showGuide) "Hide marking guide" else "Reveal marking guide")
            }
            if (showGuide) {
                Text("Suggested marking points", style = MaterialTheme.typography.titleMedium)
                Text("1. Rainforest generally receives higher annual rainfall than Sudan savanna.")
                Text("2. Rainforest usually has a shorter dry season; Sudan savanna has a longer dry season.")
                Text("3. Rainforest vegetation is dense and vertically layered; Sudan savanna is more open, with grasses and scattered trees or shrubs.")
                Text("4. Rainforest plants may show shade tolerance, climbing growth and broad leaves; Sudan savanna plants may show deep roots, reduced leaves, thorns, thick bark or dry-season leaf shedding. Award only adaptations linked correctly to water or light conditions.")
                Text("5. Rainfall does not reveal soil, drainage, salinity, fire, grazing or land-use history.")
                Text("6. Local microhabitats and species interactions also affect which organisms occur. Accept any two distinct, scientifically valid limitations for part (b).")
                Text("Exam technique: make each comparison explicit (whereas / compared with) and explain the biological significance. Do not write two unrelated lists.")
            }
        }
    }
}

/**
 * Original WAEC-style field practical. The data are constructed for practice, not field observations.
 */
@Composable
internal fun NigerianBiomesWaecFieldPractical() {
    val counts = listOf(12, 15, 0, 9, 14)
    val result = summariseQuadratCounts(counts, 1.0)
    var reveal by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC practical: quadrat sampling", style = MaterialTheme.typography.titleLarge)
            Text("Original field-investigation practice • constructed data")
            Text("A student places five 1 m × 1 m quadrats at randomly selected points in a grassland. The number of grass plants counted is shown below.")
            Text("Quadrat:       1       2       3       4       5")
            Text("Plant count: 12     15       0       9      14")
            Text("(a) Calculate the mean density of grass plants per square metre. (3 marks)")
            Text("(b) Calculate the frequency of occurrence of grass in the sampled quadrats. (2 marks)")
            Text("(c) State two precautions that improve the reliability of this investigation. (2 marks)")
            Text("(d) Name the instrument used to measure rainfall and one instrument used to measure air temperature. (2 marks)")
            OutlinedButton(onClick = { reveal = !reveal }, modifier = Modifier.fillMaxWidth()) {
                Text(if (reveal) "Hide worked solution" else "Reveal worked solution")
            }
            if (reveal) {
                Text("Worked calculations", style = MaterialTheme.typography.titleMedium)
                Text("Total plants = 12 + 15 + 0 + 9 + 14 = " + result.totalCount + ".")
                Text("Total sampled area = 5 × 1 m² = 5 m².")
                Text("Mean density = total individuals ÷ total sampled area = 50 ÷ 5 = " + result.densityPerSquareMetre + " plants m⁻².")
                Text("Frequency = quadrats containing the species ÷ total quadrats × 100 = 4 ÷ 5 × 100 = " + result.frequencyPercent + "%.")
                Text("Precautions: place quadrats at preselected random points; use the same quadrat size; define clearly what counts as an individual; avoid double-counting; sample enough points to represent the site. Any two appropriate precautions earn credit.")
                Text("Rainfall: rain gauge. Air temperature: thermometer.")
                Text("Interpretation: density estimates abundance per unit area; frequency describes how widely a species is distributed among sampled quadrats. They are not interchangeable.")
            }
            Text("Field safety: obtain permission, avoid dangerous terrain and wildlife, do not damage protected vegetation, and wash hands after field sampling.", style = MaterialTheme.typography.bodySmall)
        }
    }
}
