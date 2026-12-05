package com.kaycee.meritprep

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

internal data class BiologyProjectRubricItem(val criterion: String, val marks: Int)

internal data class BiologyProjectBrief(
    val title: String,
    val purpose: String,
    val materials: List<String>,
    val method: List<String>,
    val deliverables: List<String>,
    val rubric: List<BiologyProjectRubricItem>,
    val safety: List<String>,
    val scientificLimitations: List<String>
) {
    val totalMarks: Int get() = rubric.sumOf { it.marks }
}

internal object BiologyProjectBriefLibrary {
    fun find(topicId: String): BiologyProjectBrief? = when (topicId) {
        "bio-cell" -> BiologyProjectBrief(
            title = "Build a comparative cell atlas",
            purpose = "Use prepared microscope slides and supplied micrographs to compare plant, animal and prokaryotic cell organisation. Your atlas must distinguish structures you actually observe from structures inferred from a labelled reference image.",
            materials = listOf(
                "Prepared onion epidermis and cheek epithelial slides supplied by a teacher or laboratory",
                "Light microscope, clean slides/coverslips where preparation is supervised, and lens paper",
                "Eyepiece graticule and stage micrometer for calibrated measurements",
                "Plain drawing paper, sharp pencil, ruler and recording table",
                "Teacher-approved reference micrographs or diagrams of a bacterial cell and a mature mammalian red blood cell"
            ),
            method = listOf(
                "Begin with the low-power objective. Place the prepared slide securely, centre the specimen and focus before changing to a higher-power objective.",
                "Observe the onion epidermal slide. Record the cell boundary, cytoplasm, nucleus and vacuole only where visible; do not assume that bulb epidermal cells contain chloroplasts.",
                "Observe the prepared cheek epithelial slide. Identify the plasma membrane, cytoplasm and nucleus where visible. Do not collect cheek scrapings or share slides.",
                "Calibrate the eyepiece graticule against a stage micrometer at each objective magnification before measuring a cell. Record the objective, eyepiece and calibration.",
                "Use the supplied reference images to compare a mature mammalian red blood cell and a bacterial cell. Record that a mature mammalian red blood cell lacks a nucleus, while a bacterium has no membrane-bound nucleus.",
                "Draw representative cells with clear single label lines, a stated drawing magnification or scale bar, and a note separating observation from reference-image information.",
                "Compare plant, animal and prokaryotic cells in a table. Link each structural difference to a function, and explain at least one limitation of light microscopy."
            ),
            deliverables = listOf(
                "Two labelled biological drawings based on the prepared slides, with title, magnification/scale and a short observation record",
                "A comparison table covering plasma membrane, cell wall, nucleus/nucleoid, chloroplasts, mitochondria and specialised features",
                "One worked cell-size calculation using a calibrated graticule or a supplied scale bar",
                "A short explanation of how structure supports function in one specialised cell",
                "A limitation statement explaining why absence of a visible organelle does not always prove that the organelle is absent"
            ),
            rubric = listOf(
                BiologyProjectRubricItem("Accurate observations and biological drawings", 5),
                BiologyProjectRubricItem("Correct labels, titles and scale/magnification", 4),
                BiologyProjectRubricItem("Cell-size calculation and units", 4),
                BiologyProjectRubricItem("Plant, animal and prokaryotic comparison", 4),
                BiologyProjectRubricItem("Interpretation, limitations and safe method", 3)
            ),
            safety = listOf(
                "Use prepared slides and follow the teacher's microscope-handling instructions.",
                "Carry a microscope with two hands; begin focusing on low power and use coarse focus only at low power.",
                "Do not scrape the mouth, handle another learner's specimen or share unclean slides.",
                "Clean lenses only with lens paper; report broken slides and dispose of them through the teacher."
            ),
            scientificLimitations = listOf(
                "A light microscope does not resolve all cell structures; ribosomes and many membrane details require electron microscopy.",
                "A structure not seen may be outside the field, out of focus, too small or absent from that specialised cell. State what the evidence supports rather than guessing.",
                "Cell dimensions vary with species, tissue, developmental stage and preparation; do not treat one measured cell as a universal size."
            )
        )
        else -> null
    }
}

@Composable
fun CellMicroscopyVirtualLab() {
    var objective by remember { mutableIntStateOf(4) }
    var cellWidthMicrometres by remember { mutableFloatStateOf(100f) }
    val eyepiece = 10
    val totalMagnification = objective * eyepiece
    // Reference field diameter at 4x is a stated teaching setup, not a universal microscope constant.
    val fieldDiameterMm = 4.5f * (4f / objective)
    val fieldDiameterMicrometres = fieldDiameterMm * 1000f
    val cellsAcross = fieldDiameterMicrometres / cellWidthMicrometres
    val imageSizeMm = cellWidthMicrometres * totalMagnification / 1000f

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Virtual lab: microscope magnification and field of view", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose an objective lens and vary the assumed cell width. Observe how total magnification, field diameter and the number of cells visible across the field change.")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(4, 10, 40).forEach { power ->
                    FilterChip(selected = objective == power, onClick = { objective = power }, label = { Text("${power}× objective") })
                }
            }
            Text("Eyepiece: ${eyepiece}× (fixed)")
            Text("Assumed cell width: ${cellWidthMicrometres.roundToInt()} µm")
            Slider(value = cellWidthMicrometres, onValueChange = { cellWidthMicrometres = it }, valueRange = 50f..250f)
            Canvas(Modifier.fillMaxWidth().height(170.dp)) {
                val diameter = size.minDimension * 0.88f
                val left = (size.width - diameter) / 2f
                val top = (size.height - diameter) / 2f
                val centre = Offset(size.width / 2f, size.height / 2f)
                drawCircle(Color(0xFF607D8B), radius = diameter / 2f, center = centre, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f))
                val cellPx = (diameter * (cellWidthMicrometres / fieldDiameterMicrometres)).coerceIn(5f, diameter * 0.65f)
                drawRect(Color(0xFF90CAF9), topLeft = Offset(centre.x - cellPx / 2f, centre.y - cellPx * 0.28f), size = Size(cellPx, cellPx * 0.56f))
                drawCircle(Color(0xFF3949AB), radius = (cellPx * 0.12f).coerceAtLeast(2f), center = Offset(centre.x, centre.y))
                drawLine(Color(0xFF455A64), Offset(left, top + diameter + 7f), Offset(left + diameter, top + diameter + 7f), strokeWidth = 2f)
            }
            Text("Total magnification: ${totalMagnification}×", fontWeight = FontWeight.Bold)
            Text("Estimated field diameter: ${"%.2f".format(fieldDiameterMm)} mm")
            Text("Estimated cells across the field: ${"%.1f".format(cellsAcross)}")
            Text("Calculated image size: ${"%.2f".format(imageSizeMm)} mm")
            HorizontalDivider()
            Text("Working relationships", fontWeight = FontWeight.SemiBold)
            Text("Total magnification = eyepiece magnification × objective magnification")
            Text("Estimated field diameter = 4.5 mm × (4 ÷ objective magnification)")
            Text("Image size = actual object size × total magnification")
            Text("Use consistent units before substituting values. Convert 1 mm = 1,000 µm.")
            Text("Investigation: keep the assumed cell width fixed and switch from 4× to 40×. Explain why fewer cells fit across the field even though the image appears larger.")
            Text("Model assumptions: the 4.5 mm field diameter at 4× is an illustrative reference setup. Real microscopes must be calibrated; the cell is drawn schematically and the calculated image size is a teaching estimate.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun BiologyTopicProjectBrief(topicId: String) {
    val brief = remember(topicId) { BiologyProjectBriefLibrary.find(topicId) } ?: return
    var checkedSteps by remember(topicId) { mutableStateOf(emptySet<Int>()) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text(brief.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(brief.purpose, style = MaterialTheme.typography.bodyLarge)
            Text("Materials", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.materials.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
            HorizontalDivider()
            Text("Investigation procedure", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Tick each step after completing it. The checklist is a working aid; your written evidence is assessed separately.", style = MaterialTheme.typography.bodySmall)
            LinearProgressIndicator(progress = checkedSteps.size.toFloat() / brief.method.size, modifier = Modifier.fillMaxWidth())
            brief.method.forEachIndexed { index, step ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Checkbox(checked = index in checkedSteps, onCheckedChange = { checked ->
                        checkedSteps = if (checked) checkedSteps + index else checkedSteps - index
                    })
                    Text(step, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                }
            }
            HorizontalDivider()
            Text("Required submission", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.deliverables.forEachIndexed { index, item -> Text("${index + 1}. $item") }
            HorizontalDivider()
            Text("Assessment rubric: ${brief.totalMarks} marks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.rubric.forEach { item ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(item.criterion, modifier = Modifier.weight(1f))
                    Text("${item.marks} marks", fontWeight = FontWeight.SemiBold)
                }
            }
            HorizontalDivider()
            Text("Safety", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.safety.forEach { Text("• $it") }
            Text("Interpretation limits", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.scientificLimitations.forEach { Text("• $it") }
        }
    }
}
