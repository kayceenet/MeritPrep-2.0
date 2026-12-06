package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.util.Locale
import com.kaycee.meritprep.data.MeritDatabase

internal data class GrowthRegionInfo(
    val name: String,
    val position: String,
    val activity: String,
    val identifyingFeatures: String
)

internal data class GrowthMeasurementRecord(
    val slideReference: String,
    val objectiveMagnification: String,
    val divisionValues: List<String>,
    val elongationValues: List<String>
)

internal object GrowthRegionPracticalModel {
    fun encodeRecord(record: GrowthMeasurementRecord): String =
        listOf(
            record.slideReference.replace("\n", " ").trim(),
            record.objectiveMagnification.replace("\n", " ").trim(),
            record.divisionValues.joinToString(","),
            record.elongationValues.joinToString(",")
        ).joinToString("\n")

    fun decodeRecord(payload: String): GrowthMeasurementRecord? {
        val lines = payload.split("\n")
        if (lines.size != 4 || lines[0].isBlank() || lines[1].isBlank()) return null
        val division = lines[2].split(",")
        val elongation = lines[3].split(",")
        if (division.size != 3 || elongation.size != 3) return null
        val allMeasurements = division + elongation
        if (allMeasurements.any { value -> value.toDoubleOrNull()?.let { it.isFinite() && it > 0.0 } != true }) return null
        return GrowthMeasurementRecord(lines[0], lines[1], division, elongation)
    }

    fun regions(specimen: String): List<GrowthRegionInfo> = when (specimen) {
        "Root" -> listOf(
            GrowthRegionInfo("Root cap", "At the extreme tip", "Protects the delicate apical meristem as the root pushes through soil; cells are continually replaced.", "A protective cap of cells; mucilage may be present."),
            GrowthRegionInfo("Cell division zone", "Immediately behind the root cap", "Contains the apical meristem. Small, closely packed cells divide by mitosis and produce new cells.", "Small cells with dense cytoplasm and relatively large nuclei; mitotic figures may be seen in prepared material."),
            GrowthRegionInfo("Elongation zone", "Behind the division zone", "Newly formed cells increase in length and volume. This pushes the root tip forward and contributes strongly to increase in root length.", "Cells are longer along the root axis than those nearer the meristem."),
            GrowthRegionInfo("Differentiation / maturation zone", "Further behind the tip", "Cells specialise into tissues such as epidermis, cortex and vascular tissue. Root hairs develop in this region and increase absorptive surface area.", "Root hairs may be visible as fine projections; tissues become more distinct.")
        )
        "Shoot" -> listOf(
            GrowthRegionInfo("Shoot apical meristem", "At the growing shoot apex, between/near young leaf primordia", "Meristematic cells divide to produce new cells for the stem and developing leaves.", "A compact region of small, actively dividing cells; leaf primordia flank the apex."),
            GrowthRegionInfo("Elongation region", "Below the shoot apex", "Cells enlarge and elongate, increasing the length of young internodes and the shoot axis.", "Cells become longer along the shoot axis than those in the meristem."),
            GrowthRegionInfo("Differentiation region", "Further below the apex in developing stem tissues", "Cells mature into epidermal, ground and vascular tissues; conducting and supporting tissues become specialised.", "Tissue organisation becomes clearer; vascular strands differentiate.")
        )
        else -> emptyList()
    }

    fun meanPositive(values: List<String>): Double? {
        val parsed = values.map { it.trim().toDoubleOrNull() ?: return null }
        if (parsed.isEmpty() || parsed.any { !it.isFinite() || it <= 0.0 }) return null
        return parsed.average()
    }

    fun elongationRatio(meristemMean: Double?, elongationMean: Double?): Double? {
        if (meristemMean == null || elongationMean == null || meristemMean <= 0.0 || elongationMean <= 0.0) return null
        return elongationMean / meristemMean
    }
}

@Composable
fun GrowthRegionsMicroscopyLab() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    var specimen by remember { mutableStateOf("Root") }
    val noteId = "waec-growth-microscopy-${specimen.lowercase()}"
    val restoredRecord = remember(noteId) { GrowthRegionPracticalModel.decodeRecord(database.getNoteBody(noteId).orEmpty()) }
    var selectedRegion by remember(specimen) { mutableStateOf(0) }
    var slideReference by remember(specimen) { mutableStateOf(restoredRecord?.slideReference.orEmpty()) }
    var objectiveMagnification by remember(specimen) { mutableStateOf(restoredRecord?.objectiveMagnification.orEmpty()) }
    var divisionValues by remember(specimen) { mutableStateOf(restoredRecord?.divisionValues ?: listOf("", "", "")) }
    var elongationValues by remember(specimen) { mutableStateOf(restoredRecord?.elongationValues ?: listOf("", "", "")) }
    var saved by remember(specimen) { mutableStateOf(restoredRecord != null) }
    val regions = remember(specimen) { GrowthRegionPracticalModel.regions(specimen) }
    val divisionMean = GrowthRegionPracticalModel.meanPositive(divisionValues)
    val elongationMean = GrowthRegionPracticalModel.meanPositive(elongationValues)
    val ratio = GrowthRegionPracticalModel.elongationRatio(divisionMean, elongationMean)

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC practical: growth regions in root and shoot tips", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Explore the position and function of growing regions, then record measurements from a teacher-provided prepared slide or a suitable microscope specimen. The model does not invent microscope observations.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = specimen == "Root", onClick = { specimen = "Root" }, label = { Text("Root tip") })
                FilterChip(selected = specimen == "Shoot", onClick = { specimen = "Shoot" }, label = { Text("Shoot tip") })
            }
            Text("Growth-region sequence", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                "Select one region to study its position, function and identifying features.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            regions.forEachIndexed { index, region ->
                FilterChip(
                    selected = selectedRegion == index,
                    onClick = { selectedRegion = index },
                    label = { Text("${index + 1}. ${region.name}") }
                )
            }
            val activeRegion = regions.getOrNull(selectedRegion) ?: regions.first()
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(activeRegion.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    Text("Position: ${activeRegion.position}", style = MaterialTheme.typography.bodySmall)
                    Text(activeRegion.activity, style = MaterialTheme.typography.bodyMedium)
                    Text("What to look for: ${activeRegion.identifyingFeatures}", style = MaterialTheme.typography.bodySmall)
                }
            }
            Text("Microscope procedure", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            listOf(
                "Use a teacher-prepared longitudinal section of a root or shoot tip. Record the specimen and slide reference.",
                "Begin with the low-power objective. Locate the growing tip and orient the specimen before moving to higher power.",
                "Calibrate an eyepiece graticule with a stage micrometer at the objective being used. Do not assume one graticule division has the same length at every magnification.",
                "Compare cells in the meristematic region with cells in the elongation region. Identify the region from its position and cell appearance, not from size alone.",
                "Draw a clear low-power plan first, then a more detailed high-power drawing of a representative region. Add a title, magnification or scale bar and straight label lines.",
                "Record actual observations. If the section is damaged, poorly stained or incorrectly oriented, state that limitation rather than inventing labels."
            ).forEachIndexed { index, step -> Text("${index + 1}. $step", style = MaterialTheme.typography.bodyMedium) }

            Text("Specimen record", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = slideReference,
                onValueChange = { slideReference = it; saved = false },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("Specimen / slide reference") }
            )
            OutlinedTextField(
                value = objectiveMagnification,
                onValueChange = { objectiveMagnification = it; saved = false },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("Objective magnification and calibration") },
                placeholder = { Text("e.g. 10× objective; graticule calibrated with stage micrometer") }
            )
            Text("Your cell-length record (µm)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Enter three cell lengths measured in the division/meristem region and three in the elongation region. Use the same calibrated objective and units for all six measurements.", style = MaterialTheme.typography.bodySmall)
            Text("Division / meristem region", fontWeight = FontWeight.SemiBold)
            GrowthMeasurementInputs(divisionValues) { divisionValues = it; saved = false }
            Text("Elongation region", fontWeight = FontWeight.SemiBold)
            GrowthMeasurementInputs(elongationValues) { elongationValues = it; saved = false }
            if (divisionMean != null && elongationMean != null) {
                Text("Mean meristem cell length: ${String.format(Locale.ROOT, "%.2f", divisionMean)} µm")
                Text("Mean elongation-zone cell length: ${String.format(Locale.ROOT, "%.2f", elongationMean)} µm")
                Text("Elongation-to-meristem mean ratio: ${String.format(Locale.ROOT, "%.2f", ratio ?: 0.0)}")
                Text(
                    if ((ratio ?: 0.0) > 1.0) "Your measurements show longer cells in the elongation region. Interpret this alongside cell position and the slide quality."
                    else "Your measurements do not show longer cells in the elongation region. Recheck calibration, region identification, specimen orientation and measurement technique.",
                    fontWeight = FontWeight.SemiBold
                )
            } else {
                Text("Enter six positive measurements to calculate the two means and compare the regions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Button(
                onClick = {
                    val record = GrowthMeasurementRecord(slideReference, objectiveMagnification, divisionValues, elongationValues)
                    database.saveNote(noteId, "bio-growth", "WAEC practical · ${specimen} growth-region measurements", GrowthRegionPracticalModel.encodeRecord(record))
                    saved = true
                },
                enabled = slideReference.isNotBlank() && objectiveMagnification.isNotBlank() && divisionMean != null && elongationMean != null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save ${specimen.lowercase()} measurements")
            }
            if (saved) Text("Measurements and slide details saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            Text("Evaluation limits", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Cell size varies with species, developmental stage, section orientation, fixation and microscope calibration. A few cells do not represent the whole organ. The ratio is calculated only from your entered measurements; it is not a universal biological constant.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun GrowthMeasurementInputs(values: List<String>, onChange: (List<String>) -> Unit) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        values.forEachIndexed { index, value ->
            OutlinedTextField(
                value = value,
                onValueChange = { updated -> onChange(values.toMutableList().also { it[index] = updated }) },
                label = { Text("Cell ${index + 1} length (µm)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
        }
    }
}
