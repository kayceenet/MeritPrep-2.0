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
    var meanTemperature by remember { mutableFloatStateOf(27f) }
    var submitted by remember { mutableStateOf(false) }

    val rainfallSignal = when {
        rainfall >= 1800f -> "Higher annual rainfall"
        rainfall >= 1000f -> "Intermediate annual rainfall"
        else -> "Lower annual rainfall"
    }
    val seasonalitySignal = when {
        wetMonths >= 9f -> "Long wet season"
        wetMonths >= 6f -> "Intermediate wet season"
        else -> "Shorter wet season"
    }
    val elevationSignal = when {
        altitude >= 1500f && meanTemperature <= 22f -> "High-elevation, relatively cool setting"
        altitude >= 1500f -> "High-elevation setting with a comparatively warm recorded mean"
        altitude >= 800f -> "Elevated inland setting"
        else -> "Lowland setting"
    }
    val combinedInterpretation = when {
        altitude >= 1500f && meanTemperature <= 22f ->
            "The high elevation and relatively low mean temperature make a montane influence worth investigating. Combine this with the rainfall pattern, slope aspect, exposure, soil and observed vegetation before describing the site as montane."
        altitude >= 1500f ->
            "The elevation is high, but the recorded mean temperature is not especially cool. Check the temperature record, measurement period, slope exposure and local conditions. Elevation alone does not establish a montane ecosystem."
        else ->
            "Use the rainfall amount and wet-season length to discuss moisture availability. The recorded temperature adds thermal context, but local vegetation also depends on soils, drainage, fire, grazing and land use."
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual field investigation: interpret a Nigerian field station", style = MaterialTheme.typography.titleLarge)
            Text("Enter observations for a hypothetical station. The activity compares rainfall, seasonality, altitude and mean temperature; it is not a validated biome classifier. The bands below are teaching prompts, not official ecological boundaries.")
            Text("Annual rainfall: " + rainfall.toInt() + " mm")
            Slider(value = rainfall, onValueChange = { rainfall = it; submitted = false }, valueRange = 300f..2500f, steps = 21)
            Text("Months identified as wet: " + wetMonths.toInt() + " of 12")
            Slider(value = wetMonths, onValueChange = { wetMonths = it; submitted = false }, valueRange = 2f..12f, steps = 9)
            Text("Station altitude: " + altitude.toInt() + " m")
            Slider(value = altitude, onValueChange = { altitude = it; submitted = false }, valueRange = 0f..2400f, steps = 23)
            Text("Annual mean air temperature: " + meanTemperature.toInt() + " °C")
            Slider(value = meanTemperature, onValueChange = { meanTemperature = it; submitted = false }, valueRange = 15f..34f, steps = 18)
            Button(onClick = { submitted = true }, modifier = Modifier.fillMaxWidth()) { Text("Interpret field station") }
            if (submitted) {
                Text("Rainfall signal: " + rainfallSignal + " (" + rainfall.toInt() + " mm per year)", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Text("Seasonality: " + seasonalitySignal + "; approximately " + (12 - wetMonths.toInt()) + " months are outside the stated wet-season count.")
                Text("Topographic and thermal context: " + elevationSignal + "; mean temperature " + meanTemperature.toInt() + " °C.")
                Text(combinedInterpretation)
                Text("Investigation questions: How would a longer dry season affect seedling survival? How could a windward slope differ from a leeward slope? What field evidence would you collect before assigning a vegetation type?")
            }
        }
    }
}


@Composable
internal fun NigerianBiomesProjectBrief() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Applied project: explain differences between two Nigerian ecological zones", style = MaterialTheme.typography.titleLarge)
            Text("Research question", style = MaterialTheme.typography.titleMedium)
            Text("How do differences in climate and local physical conditions help explain vegetation structure in the tropical rainforest and Sudan savanna?")
            Text("Your investigation", style = MaterialTheme.typography.titleMedium)
            Text("1. Select one rainforest locality and one Sudan savanna locality. Locate each on a map and record the source and period of any climate data you use.")
            Text("2. Prepare a twelve-month rainfall and temperature table for each locality. Calculate annual rainfall, the number of wet months using a stated threshold, and annual temperature range.")
            Text("3. Draw a climograph for each locality. Label both axes, include units, use a suitable scale and identify the months represented. Do not present constructed figures as real observations.")
            Text("4. Compare vegetation structure, then explain at least two plant adaptations in each zone by linking each feature to water availability, temperature, light or seasonal stress.")
            Text("5. Discuss one human pressure in each locality and recommend a realistic conservation response.")
            Text("6. Explain why climate alone cannot identify every organism at a site. Consider soil, drainage, fire, grazing, land use and microhabitats.")
            Text("Expected submission", style = MaterialTheme.typography.titleMedium)
            Text("A labelled location map, two climate tables, two climographs, a 500–700 word comparison, a short evidence-based conclusion and a list of sources. If reliable monthly data are unavailable, state that limitation and use clearly labelled practice data instead.")
            Text("Assessment guide • 20 marks", style = MaterialTheme.typography.titleMedium)
            Text("Climate data and calculations: 4 marks. Accurate, labelled climographs: 4 marks. Ecological comparison and explanations: 4 marks. Adaptations linked to environmental pressures: 3 marks. Evaluation of limitations and human effects: 3 marks. Clear communication and traceable sources: 2 marks.")
            Text("Use the project notes workspace above to write and save your response on this device. This brief is an instruction and marking guide; it does not itself record project completion.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Fieldwork safety: obtain permission, work with a responsible adult or teacher, avoid dangerous terrain and wildlife, do not damage protected vegetation, and wash hands after sampling.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


/**
 * Summary statistics for twelve monthly climate observations.
 * The teaching data below are illustrative and are not attributed to real stations.
 */
internal data class ClimateStationSummary(
    val annualRainfallMm: Int,
    val wetMonths: Int,
    val annualTemperatureRangeC: Int
)

internal fun summariseClimateStation(
    monthlyRainfallMm: List<Int>,
    monthlyMeanTemperatureC: List<Int>,
    wetMonthThresholdMm: Int = 50
): ClimateStationSummary {
    require(monthlyRainfallMm.size == 12) { "Exactly twelve monthly rainfall values are required." }
    require(monthlyMeanTemperatureC.size == 12) { "Exactly twelve monthly temperature values are required." }
    require(monthlyRainfallMm.all { it >= 0 }) { "Rainfall values cannot be negative." }
    require(wetMonthThresholdMm >= 0) { "The wet-month threshold cannot be negative." }
    return ClimateStationSummary(
        annualRainfallMm = monthlyRainfallMm.sum(),
        wetMonths = monthlyRainfallMm.count { it >= wetMonthThresholdMm },
        annualTemperatureRangeC = monthlyMeanTemperatureC.max() - monthlyMeanTemperatureC.min()
    )
}

internal fun climateQuestionDistractorExplanations(): List<Map<Int, String>> = listOf(
    mapOf(
        0 to "Adding the twelve listed values gives 1,680 mm; 1,480 mm omits or reduces rainfall, while 1,890 mm and 2,080 mm overstate the sum.",
        2 to "1,890 mm is not the sum of the twelve monthly figures; it is an over-addition.",
        3 to "2,080 mm is also greater than the correct sum of 1,680 mm."
    ),
    mapOf(
        0 to "Only April through September meet the stated 50 mm threshold, so four months is too few.",
        1 to "April through September gives six qualifying months; five omits one qualifying month.",
        3 to "There are only six months at or above 50 mm; October's 20 mm does not qualify."
    ),
    mapOf(
        0 to "The lowest monthly mean is 25 °C and the highest is 28 °C, so the range is 3 °C, not 2 °C.",
        2 to "A 4 °C range is not supported; the actual difference between maximum and minimum is three.",
        3 to "A 5 °C range is not supported by the recorded maximum of 28 °C and minimum of 25 °C."
    ),
    mapOf(
        0 to "Adding all twelve monthly values gives 790 mm, not 690 mm.",
        2 to "890 mm is 100 mm above the actual total; calculate from the monthly values.",
        3 to "990 mm is 200 mm above the actual total of 790 mm."
    ),
    mapOf(
        1 to "Station A has eleven wet months and a 3 °C temperature range; it does not have the longer dry season or greater range.",
        2 to "The records cannot prove a mangrove swamp; salinity, tidal flooding, soils and vegetation need field evidence.",
        3 to "Climate records cannot establish exact species identity or composition without biological field observations."
    ),
    mapOf(
        0 to "Monthly rainfall values can be added to estimate annual rainfall when they cover the same twelve-month period and use consistent units.",
        1 to "Temperature range is a valid climate measure: the difference between the highest and lowest monthly mean temperatures.",
        3 to "A stated wet-month threshold makes the rule explicit and reproducible; it does not invalidate all comparisons."
    )
)

/**
 * Original climate-data interpretation practice. Monthly values are constructed teaching data,
 * not observations attributed to named Nigerian weather stations.
 */
@Composable
internal fun NigerianBiomesDataInterpretationAssessment() {
    val months = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    val stationARain = listOf(180, 160, 190, 210, 220, 180, 140, 120, 100, 80, 60, 40)
    val stationATemperature = listOf(27, 27, 28, 28, 27, 26, 25, 25, 26, 27, 27, 27)
    val stationBRain = listOf(0, 0, 20, 80, 160, 180, 150, 110, 70, 20, 0, 0)
    val stationBTemperature = listOf(25, 27, 29, 29, 28, 27, 26, 25, 26, 28, 27, 25)
    val stationA = summariseClimateStation(stationARain, stationATemperature)
    val stationB = summariseClimateStation(stationBRain, stationBTemperature)

    val questions = listOf(
        Triple(
            "Calculate Station A's annual rainfall total.",
            listOf("1,480 mm", "1,680 mm", "1,890 mm", "2,080 mm"),
            1
        ),
        Triple(
            "Using the stated threshold of at least 50 mm, how many wet months does Station B have?",
            listOf("4 months", "5 months", "6 months", "8 months"),
            2
        ),
        Triple(
            "What is Station A's annual mean-temperature range?",
            listOf("2 °C", "3 °C", "4 °C", "5 °C"),
            1
        ),
        Triple(
            "Calculate Station B's annual rainfall total.",
            listOf("690 mm", "790 mm", "890 mm", "990 mm"),
            1
        ),
        Triple(
            "Which comparison is supported by the combined climate records?",
            listOf(
                "Station B has fewer wet months and a slightly greater annual temperature range",
                "Station A has a longer dry season and a greater temperature range",
                "The records prove that Station A is a mangrove swamp",
                "The records establish the exact plant species at both stations"
            ),
            0
        ),
        Triple(
            "What is the strongest scientific limitation when using these records to identify a biome?",
            listOf(
                "Monthly means cannot be added to estimate annual rainfall",
                "Temperature range is unrelated to climate",
                "Climate records alone do not establish soil, drainage, salinity, fire or actual species composition",
                "A wet-month threshold makes all climate comparisons invalid"
            ),
            2
        )
    )
    val explanations = listOf(
        "Add all twelve Station A rainfall values: 1,680 mm. The other options are arithmetic errors; use every month exactly once.",
        "April to September each has at least 50 mm, giving six wet months. October has only 20 mm, so it does not meet the stated threshold.",
        "The highest monthly mean is 28 °C and the lowest is 25 °C; range = 28 − 25 = 3 °C. Range is not the annual average temperature.",
        "Adding Station B's twelve monthly values gives 790 mm. Do not omit the low-rainfall months or count temperature values as rainfall.",
        "Station B has six wet months compared with eleven for Station A, and its temperature range is 4 °C compared with 3 °C. The data support this comparison, not a definitive biome label.",
        "Climate helps explain broad vegetation patterns, but local soil, drainage, salinity, fire, grazing, land use, microclimate and species interactions also affect organisms. The other options incorrectly reject valid calculations or overstate what the records prove."
    )
    var index by remember { mutableIntStateOf(0) }
    var selected by remember { mutableIntStateOf(-1) }
    var checked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Climate-data interpretation", style = MaterialTheme.typography.titleLarge)
            Text("Constructed monthly climate data for two hypothetical stations. These are not measured records from named Nigerian weather stations.")
            Text("Wet month = a month with at least 50 mm of rainfall. Temperature values are monthly means in °C.")
            Text("Month: " + months.joinToString("  "))
            Text("Station A rainfall (mm): " + stationARain.joinToString("  "))
            Text("Station A temperature (°C): " + stationATemperature.joinToString("  "))
            Text("Station B rainfall (mm): " + stationBRain.joinToString("  "))
            Text("Station B temperature (°C): " + stationBTemperature.joinToString("  "))
            Text("Calculated summaries: A = " + stationA.annualRainfallMm + " mm, " + stationA.wetMonths + " wet months, temperature range " + stationA.annualTemperatureRangeC + " °C; B = " + stationB.annualRainfallMm + " mm, " + stationB.wetMonths + " wet months, temperature range " + stationB.annualTemperatureRangeC + " °C.")
            Divider()
            if (!finished) {
                val question = questions[index]
                Text("Question " + (index + 1) + " of " + questions.size, style = MaterialTheme.typography.labelLarge)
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
                    Text("Why the other options are incorrect", style = MaterialTheme.typography.labelLarge, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold)
                    climateQuestionDistractorExplanations()[index].toSortedMap().forEach { (optionIndex, reason) ->
                        Text("${'A' + optionIndex}. ${question.second[optionIndex]}: $reason", style = MaterialTheme.typography.bodyMedium)
                    }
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
                Text("Result: " + score + " / " + questions.size, style = MaterialTheme.typography.headlineSmall)
                Text(if (score == questions.size) "Excellent interpretation. You calculated totals and ranges, applied the wet-month rule and limited your conclusion to the evidence." else "Review the explanations. Check arithmetic, units, the stated wet-month threshold and the difference between climate evidence and field identification.")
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
