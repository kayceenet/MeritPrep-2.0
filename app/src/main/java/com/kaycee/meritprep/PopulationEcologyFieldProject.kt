package com.kaycee.meritprep

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp
import org.json.JSONObject
import java.util.Locale

data class PopulationFieldProjectRecord(
    val site: String,
    val investigationQuestion: String,
    val apparatus: String,
    val independentVariable: String,
    val dependentVariable: String,
    val controlledVariables: String,
    val species: String,
    val quadratLocations: String,
    val samplingMethod: String,
    val methodRationale: String,
    val habitatAreaM2: String,
    val quadratAreaM2: String,
    val rawCounts: String,
    val rawCoverCellCounts: String,
    val totalGridCells: String,
    val prediction: String,
    val interpretation: String,
    val conclusion: String,
    val limitation: String
)

internal val populationEcologyProjectRubric = listOf(
    "Aim, site description and focused population question" to 3,
    "Apparatus, site permission and field safety" to 3,
    "Sampling design, variables and method rationale" to 4,
    "Raw counts, repeats, results table and labelled graph" to 4,
    "Correct density and habitat-population calculations" to 4,
    "Consistent percentage-cover grid scoring and calculation" to 4,
    "Interpretation of variation and sampling pattern" to 3,
    "Evidence-based conclusion linked to the question" to 3,
    "Limitations and realistic improvements" to 2
)

/** Returns a proportional bar length for a non-negative quadrat count. */
internal fun populationCountBarFraction(count: Int, maximumCount: Int): Float {
    if (count <= 0 || maximumCount <= 0) return 0f
    return (count.toFloat() / maximumCount.toFloat()).coerceIn(0f, 1f)
}

/** Parses a comma-separated field record; blank or invalid entries are rejected. */
internal fun parsePopulationFieldCounts(rawCounts: String): List<Int>? {
    val tokens = rawCounts.split(",").map { it.trim() }
    if (tokens.size < 10 || tokens.any { it.isEmpty() }) return null
    val counts = tokens.map { it.toIntOrNull() ?: return null }
    if (counts.any { it < 0 }) return null
    return counts
}

/** Parses one recorded location/distance for every quadrat, in the same order as the counts. */
internal fun parsePopulationQuadratLocations(rawLocations: String, expectedQuadrats: Int): List<String>? {
    if (expectedQuadrats < 10) return null
    val locations = rawLocations.split(";").map { it.trim() }
    if (locations.size != expectedQuadrats || locations.any { it.isBlank() }) return null
    return locations
}

/** Parses at least ten per-quadrat cover counts against one consistent grid size. */
internal fun parsePopulationCoverCounts(rawCounts: String, totalGridCells: Int): List<Int>? {
    if (totalGridCells <= 0) return null
    val tokens = rawCounts.split(",").map { it.trim() }
    if (tokens.size < 10 || tokens.any { it.isEmpty() }) return null
    val counts = tokens.map { it.toIntOrNull() ?: return null }
    if (counts.any { it < 0 || it > totalGridCells }) return null
    return counts
}

/** Mean percentage cover across equal-sized quadrats. */
internal fun meanPopulationPercentageCover(occupiedCellCounts: List<Int>, totalGridCells: Int): Double? {
    if (totalGridCells <= 0 || occupiedCellCounts.size < 10) return null
    if (occupiedCellCounts.any { it < 0 || it > totalGridCells }) return null
    val percentages = occupiedCellCounts.map { estimatePercentageCover(it, totalGridCells) ?: return null }
    return percentages.average()
}

/** Completeness check only: it does not certify that field observations are genuine or unbiased. */
internal fun isPopulationFieldProjectRecordComplete(record: PopulationFieldProjectRecord): Boolean {
    if (record.site.isBlank() || record.species.isBlank()) return false
    if (record.investigationQuestion.trim().length < 20) return false
    if (record.apparatus.trim().length < 10) return false
    if (record.independentVariable.trim().length < 8) return false
    if (record.dependentVariable.trim().length < 8) return false
    if (record.controlledVariables.trim().length < 15) return false
    if (record.samplingMethod !in setOf("Random", "Systematic")) return false
    if (record.methodRationale.trim().length < 20) return false
    if (record.prediction.trim().length < 20) return false
    if (record.interpretation.trim().length < 20) return false
    if (record.conclusion.trim().length < 20) return false
    if (record.limitation.trim().length < 20) return false

    val counts = parsePopulationFieldCounts(record.rawCounts) ?: return false
    if (parsePopulationQuadratLocations(record.quadratLocations, counts.size) == null) return false
    val gridCells = record.totalGridCells.toIntOrNull() ?: return false
    val coverCounts = parsePopulationCoverCounts(record.rawCoverCellCounts, gridCells) ?: return false
    if (coverCounts.size != counts.size) return false
    if (meanPopulationPercentageCover(coverCounts, gridCells) == null) return false
    val quadratArea = record.quadratAreaM2.toDoubleOrNull() ?: return false
    val habitatArea = record.habitatAreaM2.toDoubleOrNull() ?: return false
    return estimatePopulationFromQuadrats(counts, quadratArea, habitatArea) != null
}

internal fun populationRecordFromJson(raw: String): PopulationFieldProjectRecord {
    val json = runCatching { JSONObject(raw) }.getOrElse { JSONObject() }
    return PopulationFieldProjectRecord(
        site = json.optString("site"),
        investigationQuestion = json.optString("investigationQuestion"),
        apparatus = json.optString("apparatus"),
        independentVariable = json.optString("independentVariable"),
        dependentVariable = json.optString("dependentVariable"),
        controlledVariables = json.optString("controlledVariables"),
        species = json.optString("species"),
        quadratLocations = json.optString("quadratLocations"),
        samplingMethod = json.optString("samplingMethod", "Random"),
        methodRationale = json.optString("methodRationale"),
        habitatAreaM2 = json.optString("habitatAreaM2"),
        quadratAreaM2 = json.optString("quadratAreaM2"),
        rawCounts = json.optString("rawCounts"),
        rawCoverCellCounts = json.optString("rawCoverCellCounts"),
        totalGridCells = json.optString("totalGridCells", "100"),
        prediction = json.optString("prediction"),
        interpretation = json.optString("interpretation"),
        conclusion = json.optString("conclusion"),
        limitation = json.optString("limitation")
    )
}

internal fun PopulationFieldProjectRecord.toJson(): String = JSONObject()
    .put("site", site)
    .put("investigationQuestion", investigationQuestion)
    .put("apparatus", apparatus)
    .put("independentVariable", independentVariable)
    .put("dependentVariable", dependentVariable)
    .put("controlledVariables", controlledVariables)
    .put("species", species)
    .put("quadratLocations", quadratLocations)
    .put("samplingMethod", samplingMethod)
    .put("methodRationale", methodRationale)
    .put("habitatAreaM2", habitatAreaM2)
    .put("quadratAreaM2", quadratAreaM2)
    .put("rawCounts", rawCounts)
    .put("rawCoverCellCounts", rawCoverCellCounts)
    .put("totalGridCells", totalGridCells)
    .put("prediction", prediction)
    .put("interpretation", interpretation)
    .put("conclusion", conclusion)
    .put("limitation", limitation)
    .toString()

@Composable
internal fun PopulationEcologyFieldProject(
    initialRecord: String,
    onSave: (String) -> Boolean,
    onVerified: (Boolean) -> Unit
) {
    val restored = remember(initialRecord) { populationRecordFromJson(initialRecord) }
    var site by remember(initialRecord) { mutableStateOf(restored.site) }
    var investigationQuestion by remember(initialRecord) { mutableStateOf(restored.investigationQuestion) }
    var apparatus by remember(initialRecord) { mutableStateOf(restored.apparatus) }
    var independentVariable by remember(initialRecord) { mutableStateOf(restored.independentVariable) }
    var dependentVariable by remember(initialRecord) { mutableStateOf(restored.dependentVariable) }
    var controlledVariables by remember(initialRecord) { mutableStateOf(restored.controlledVariables) }
    var species by remember(initialRecord) { mutableStateOf(restored.species) }
    var quadratLocations by remember(initialRecord) { mutableStateOf(restored.quadratLocations) }
    var samplingMethod by remember(initialRecord) { mutableStateOf(restored.samplingMethod.ifBlank { "Random" }) }
    var methodRationale by remember(initialRecord) { mutableStateOf(restored.methodRationale) }
    var habitatArea by remember(initialRecord) { mutableStateOf(restored.habitatAreaM2) }
    var quadratArea by remember(initialRecord) { mutableStateOf(restored.quadratAreaM2) }
    var rawCounts by remember(initialRecord) { mutableStateOf(restored.rawCounts) }
    var rawCoverCellCounts by remember(initialRecord) { mutableStateOf(restored.rawCoverCellCounts) }
    var totalGridCells by remember(initialRecord) { mutableStateOf(restored.totalGridCells.ifBlank { "100" }) }
    var prediction by remember(initialRecord) { mutableStateOf(restored.prediction) }
    var interpretation by remember(initialRecord) { mutableStateOf(restored.interpretation) }
    var conclusion by remember(initialRecord) { mutableStateOf(restored.conclusion) }
    var limitation by remember(initialRecord) { mutableStateOf(restored.limitation) }
    var saved by remember(initialRecord) { mutableStateOf(false) }
    var verified by remember(initialRecord) { mutableStateOf(false) }

    val record = PopulationFieldProjectRecord(
        site, investigationQuestion, apparatus, independentVariable, dependentVariable, controlledVariables,
        species, quadratLocations, samplingMethod, methodRationale, habitatArea, quadratArea,
        rawCounts, rawCoverCellCounts, totalGridCells, prediction, interpretation, conclusion, limitation
    )
    val complete = isPopulationFieldProjectRecordComplete(record)
    val counts = parsePopulationFieldCounts(rawCounts)
    val gridCellTotal = totalGridCells.toIntOrNull()
    val coverCounts = if (gridCellTotal != null) parsePopulationCoverCounts(rawCoverCellCounts, gridCellTotal) else null
    val meanCover = if (coverCounts != null) meanPopulationPercentageCover(coverCounts, gridCellTotal!!) else null
    val estimate = if (complete && counts != null) {
        estimatePopulationFromQuadrats(counts, quadratArea.toDouble(), habitatArea.toDouble())
    } else null

    fun changed() {
        saved = false
        verified = false
        onVerified(false)
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Population ecology field investigation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Investigate the abundance of one plant or slow-moving organism in a defined habitat. This is a real field project: enter observations you collect yourself. Do not present example or invented counts as field measurements.")
            Text("Plan the investigation before collecting data. State a focused question, identify the variables, list the apparatus and keep measurement procedures consistent. For a descriptive survey, do not invent a manipulated independent variable; describe the sampling gradient or state that none is manipulated.", style = MaterialTheme.typography.bodyMedium)
            Text("Field method and safety", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Obtain permission, choose a safe site, identify one species consistently, and use equal-sized quadrats. For random sampling, divide the habitat into a grid, number the possible positions and select coordinates at random; do not choose convenient or visibly dense patches. For systematic sampling, lay a transect and place quadrats at a stated fixed interval, especially when investigating a habitat gradient. Count every quadrat, including zero counts, and repeat sampling where possible. Apply one boundary rule consistently, such as counting organisms touching the top and right edges but excluding those touching the bottom and left edges, so boundary individuals are not counted twice. Avoid damaging organisms or entering unsafe, protected or private areas.")
            OutlinedTextField(site, { site = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Site and habitat description") }, minLines = 2)
            OutlinedTextField(investigationQuestion, { investigationQuestion = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Focused investigation question") }, supportingText = { Text("Example: How do grass density and percentage cover vary with distance from the footpath?") }, minLines = 2)
            OutlinedTextField(apparatus, { apparatus = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Apparatus and materials used") }, supportingText = { Text("For example: equal-sized quadrat with grid, measuring tape, random-coordinate method, field guide, record sheet and pencil.") }, minLines = 2)
            OutlinedTextField(species, { species = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Target species / organism") })
            Text("Variables and measurement plan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            OutlinedTextField(independentVariable, { independentVariable = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Independent variable or sampling gradient") }, supportingText = { Text("State the factor being compared, or write that this is a descriptive survey with no manipulated variable.") }, minLines = 2)
            OutlinedTextField(dependentVariable, { dependentVariable = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Dependent variable(s) measured") }, supportingText = { Text("Name the response and units, e.g. individuals/m² and percentage cover.") }, minLines = 2)
            OutlinedTextField(controlledVariables, { controlledVariables = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Controlled factors and consistent procedures") }, supportingText = { Text("For example: quadrat area, grid size, cell-centre rule, target species, boundary rule and sampling period.") }, minLines = 2)
            Text("Sampling design", fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Random", "Systematic").forEach { method ->
                    FilterChip(selected = samplingMethod == method, onClick = { samplingMethod = method; changed() }, label = { Text(method) })
                }
            }
            OutlinedTextField(methodRationale, { methodRationale = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Why is this sampling method suitable?") }, minLines = 2)
            OutlinedTextField(quadratLocations, { quadratLocations = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Quadrat locations or transect distances") }, supportingText = { Text("Enter one position per quadrat, in the same order as the counts, separated by semicolons. Example: 0 m; 2 m; 4 m; ...") }, minLines = 2)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Column(Modifier.weight(1f)) {
                    OutlinedTextField(habitatArea, { habitatArea = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Habitat area (m²)") })
                }
                Column(Modifier.weight(1f)) {
                    OutlinedTextField(quadratArea, { quadratArea = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("One quadrat (m²)") })
                }
            }
            OutlinedTextField(rawCounts, { rawCounts = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Raw counts from at least 10 quadrats") }, supportingText = { Text("Enter one non-negative whole-number count per quadrat, separated by commas. Include zero counts.") }, minLines = 2)
            Text("Percentage-cover field measurements", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("For each quadrat, use the same grid size and scoring rule. Count a cell as occupied when the vertical projection of the target species covers the cell centre. Record one occupied-cell count for every quadrat, including zero.")
            OutlinedTextField(totalGridCells, { totalGridCells = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Equal grid cells in each quadrat (e.g. 100)") })
            OutlinedTextField(rawCoverCellCounts, { rawCoverCellCounts = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Occupied grid cells in each quadrat") }, supportingText = { Text("Enter at least 10 counts in the same order as the quadrat organism counts. Each value must be between 0 and the total grid cells.") }, minLines = 2)
            OutlinedTextField(prediction, { prediction = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Prediction before sampling, with a reason") }, minLines = 2)
            OutlinedTextField(interpretation, { interpretation = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Interpret the pattern in your recorded counts") }, minLines = 2)
            OutlinedTextField(conclusion, { conclusion = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("Conclusion answering the investigation question") }, minLines = 2)
            OutlinedTextField(limitation, { limitation = it; changed() }, modifier = Modifier.fillMaxWidth(), label = { Text("One limitation and a practical improvement") }, minLines = 2)

            if (estimate != null && counts != null) {
                Text("Calculated field results", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                counts.forEachIndexed { index, count ->
                    Text("Quadrat ${index + 1}: $count organisms", style = MaterialTheme.typography.bodySmall)
                }
                Text("Total counted: ${estimate.totalCount} organisms")
                Text("Sampled area: ${"%.2f".format(Locale.UK, estimate.sampledAreaM2)} m²")
                Text("Estimated density: ${"%.2f".format(Locale.UK, estimate.densityPerM2)} organisms/m²")
                Text("Estimated habitat population: ${"%.1f".format(Locale.UK, estimate.estimatedPopulation)} organisms", fontWeight = FontWeight.Bold)
                if (meanCover != null && coverCounts != null) {
                    Text("Mean percentage cover: ${"%.1f".format(Locale.UK, meanCover)}%", fontWeight = FontWeight.Bold)
                    Text("Per-quadrat cover: ${coverCounts.map { "${"%.1f".format(Locale.UK, it.toDouble() / gridCellTotal!!.toDouble() * 100.0)}%" }.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                    Text("Mean cover = sum of the per-quadrat cover percentages ÷ number of quadrats. Report the method and grid size so the estimate can be repeated.")
                }
                Text("Density = total counted ÷ total sampled area. Estimated population = density × habitat area.")
                Text("This estimate assumes the sampled quadrats represent the habitat. Clumped distribution, seasonal change, missed individuals and biased placement can make it uncertain.")

                Text("Raw results table", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Quadrat", fontWeight = FontWeight.SemiBold)
                    Text("Individuals / cover cells", fontWeight = FontWeight.SemiBold)
                }
                counts.forEachIndexed { index, count ->
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Q${index + 1}: ${parsePopulationQuadratLocations(quadratLocations, counts.size)?.getOrNull(index) ?: "location not recorded"}", modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                        Text("$count / ${coverCounts?.getOrNull(index)?.toString() ?: "—"}")
                    }
                }

                Text("Bar chart: organisms per quadrat", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Each bar represents the count in one equal-sized quadrat. Compare bar lengths to identify variation between sampled locations. For a transect investigation, use the recorded distances as the horizontal axis when drawing your own graph on graph paper; plot organism count or percentage cover, and label both axes with units. The in-app bars are a quick comparison, not a substitute for a correctly labelled graph.", style = MaterialTheme.typography.bodySmall)
                val maximumCount = counts.maxOrNull() ?: 0
                counts.forEachIndexed { index, count ->
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("Q${index + 1}", modifier = Modifier.width(28.dp), style = MaterialTheme.typography.bodySmall)
                        Box(
                            Modifier.weight(1f).height(14.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            Box(
                                Modifier.fillMaxWidth(populationCountBarFraction(count, maximumCount))
                                    .height(14.dp)
                                    .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(4.dp))
                            )
                        }
                        Text(count.toString(), modifier = Modifier.width(24.dp), style = MaterialTheme.typography.bodySmall)
                    }
                }
                Text("Graph interpretation: describe the highest and lowest counts and any variation. Do not infer the cause of a pattern unless the investigation measured the relevant environmental factor and controlled plausible alternatives.", style = MaterialTheme.typography.bodySmall)
            } else {
                Text("Enter at least ten organism counts and at least ten matching cover-cell counts. Use a positive grid size and area values; the combined sampled quadrat area must not exceed the habitat area.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            Text("Assessment rubric: 30 marks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            populationEcologyProjectRubric.forEach { (criterion, marks) ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(criterion, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                    Text("$marks", fontWeight = FontWeight.SemiBold)
                }
            }
            Text("The record check confirms that required sections and calculations are present. It does not verify the truth of observations, sampling quality at the site or the biological identification; a teacher or examiner must review those.")
            OutlinedButton(onClick = { saved = onSave(record.toJson()) }, modifier = Modifier.fillMaxWidth()) {
                Text("Save field record")
            }
            if (saved) Text("Field record saved on this device.", color = MaterialTheme.colorScheme.primary)
            Button(onClick = {
                verified = true
                onVerified(true)
            }, enabled = complete, modifier = Modifier.fillMaxWidth()) {
                Text(if (verified) "Field record checked" else "Check field record completeness")
            }
            if (verified) Text("Required fields and calculations are present. Complete the separate project verification questions as well.", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        }
    }
}
