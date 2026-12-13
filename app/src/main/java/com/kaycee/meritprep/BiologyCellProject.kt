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
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.platform.LocalContext
import com.kaycee.meritprep.data.MeritDatabase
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
        "bio-respiration" -> BiologyProjectBrief(
            title = "Investigate carbon-dioxide production during yeast fermentation",
            purpose = "Demonstrate fermentation with living yeast cells and sugar solution, then investigate how one selected factor affects the rate of carbon-dioxide production. Use a controlled comparison, preserve raw measurements and explain why gas production is an indirect indicator of fermentation rather than a direct measurement of ATP or ethanol.",
            materials = listOf(
                "Active baker's yeast from one packet or batch and a measured glucose or sucrose solution",
                "Identical fermentation flasks, bungs and delivery tubes with a freely moving gas syringe or an approved carbon-dioxide indicator setup",
                "Measuring cylinder or pipette, balance, thermometer, stopwatch and labels",
                "Water bath or other teacher-approved method for maintaining selected temperatures",
                "A control setup containing sugar solution without live yeast, or an appropriate inactive-yeast control",
                "Data table, graph paper or spreadsheet and suitable personal protective equipment"
            ),
            method = listOf(
                "Write a testable question, such as: how does temperature affect the average carbon-dioxide production rate of baker's yeast fermenting glucose solution?",
                "State the independent variable (temperature), dependent variable (carbon-dioxide volume per unit time) and controlled variables: yeast mass, sugar type and concentration, solution volume, pH, apparatus, mixing and measurement duration.",
                "Prepare equal volumes of sugar solution and equal masses of active yeast for each treatment. Use at least three temperature levels selected with the teacher; avoid hot conditions that may kill yeast.",
                "Prepare a control without live yeast. Keep its volume and temperature treatment comparable so that gas changes unrelated to living yeast can be identified.",
                "Connect each fermentation flask to a gas syringe or another teacher-approved gas-collection arrangement. Check that joints are secure but that the gas outlet is never blocked and pressure cannot build up in a rigid sealed vessel.",
                "Allow each mixture to equilibrate to its assigned temperature. Start the stopwatch at the same defined point after mixing and record gas volume at regular intervals for the same total duration.",
                "Repeat each treatment where materials allow. Record all raw readings, including zero or unexpected values; do not replace missing observations with invented results.",
                "Calculate carbon dioxide produced as final volume minus initial volume. Calculate average production rate as gas produced divided by elapsed time, in mL/min. Calculate a mean for repeated trials.",
                "Plot mean gas-production rate against temperature. Describe the trend before explaining it using enzyme-controlled metabolism, membrane effects and possible loss of yeast viability at excessive temperatures.",
                "Compare the live-yeast treatments with the control. State whether the evidence supports fermentation, identify anomalies and evaluate gas leakage, temperature drift, timing and measurement resolution."
            ),
            deliverables = listOf(
                "A title, biological background, research question and testable hypothesis",
                "A labelled apparatus diagram showing the yeast flask, sugar solution, gas-collection route and safe gas outlet",
                "A variables table and explanation of how the control supports interpretation",
                "A dated raw-data table showing gas volume at each time point for every treatment and repeat",
                "Worked calculations for gas produced and average rate, with units and mean values",
                "A graph of mean carbon-dioxide production rate against the selected independent variable",
                "A conclusion linked to the data and fermentation mechanism, plus limitations and practical improvements"
            ),
            rubric = listOf(
                BiologyProjectRubricItem("Scientific question, background and hypothesis", 3),
                BiologyProjectRubricItem("Variables, control and fair-test design", 4),
                BiologyProjectRubricItem("Apparatus, method and safe gas collection", 4),
                BiologyProjectRubricItem("Raw observations, repeats and data quality", 4),
                BiologyProjectRubricItem("Calculations, units and graph", 4),
                BiologyProjectRubricItem("Biological interpretation and conclusion", 4),
                BiologyProjectRubricItem("Limitations, improvements and scientific communication", 3)
            ),
            safety = listOf(
                "Use teacher-supervised, food-grade baker's yeast and dilute sugar solution; do not taste experimental mixtures.",
                "Use warm water only within the teacher-approved temperature range; never heat a closed fermentation flask.",
                "Keep the gas outlet unobstructed. Do not clamp, plug or seal a rigid vessel in a way that permits pressure to accumulate.",
                "Do not directly inhale fermentation gas or deliberately smell unknown cultures; use limewater or an approved gas sensor for carbon-dioxide testing.",
                "Wash hands after handling cultures, clean spills promptly and dispose of mixtures according to school laboratory rules."
            ),
            scientificLimitations = listOf(
                "Gas volume is an indirect measure of carbon-dioxide production. It does not directly measure ATP yield, sugar consumption or ethanol concentration.",
                "Gas leakage, dissolved carbon dioxide, temperature-dependent gas expansion and differences in apparatus can affect collected volume.",
                "Temperature affects enzyme activity and yeast viability; a lower rate at high temperature may reflect cell damage, not simply a reversible change in enzyme rate.",
                "A control without live yeast helps identify non-biological gas changes but does not remove every source of experimental error.",
                "Results apply to the yeast strain, sugar, pH, temperature range and apparatus tested; do not claim one universal optimum for all yeasts."
            )
        )
        "bio-excretion" -> BiologyProjectBrief(
            title = "Survey local plant excretory products and evaluate their economic uses",
            purpose = "Carry out a safe, evidence-based survey of selected plants and document examples of products that are stored or released, such as latex, tannins, resins, gums and selected alkaloids. Explain how each product is handled by the plant, identify a verified human use and distinguish a useful plant product from a claim that every plant waste is harmless.",
            materials = listOf(
                "Field notebook, pencil and a structured observation/data sheet",
                "Teacher-approved plant identification guide or verified botanical reference",
                "Permission to observe plants in the school compound, garden or community site",
                "Photographs or teacher-provided images of latex, resin, bark, gum and other plant products",
                "A phone or computer for checking reliable agricultural, botanical or industrial references",
                "Gloves and handwashing facilities for supervised field observation"
            ),
            method = listOf(
                "Choose a defined survey area and obtain permission before entering or photographing plants. Do not cut, peel, damage or collect material from living plants.",
                "Select at least five identifiable plant species or teacher-approved plant examples. Record the common name, scientific name where verified, location and source used for identification.",
                "Observe only visible, naturally occurring evidence such as dried latex, resin deposits, gum exudates, fallen leaves or teacher-provided photographs. Do not squeeze unknown plants or deliberately expose yourself to sap.",
                "Use reliable references to identify the plant product. Classify it as latex, tannin, resin, gum, mucilage, alkaloid or another clearly supported category; record uncertainty where evidence is incomplete.",
                "For each product, describe its occurrence or storage in the plant and verify at least one human use, such as rubber manufacture, leather tanning, varnishes, adhesives, food processing or medicine.",
                "Record the evidence and reference for every claimed use. Distinguish established industrial use from a traditional claim that has not been independently verified.",
                "Group verified records by product category and economic use. Count the examples in each group and calculate each category's percentage of the verified sample.",
                "Compare the categories, explain which products appear most frequently in the sample and discuss why a small local survey cannot establish national production or market value.",
                "Present a labelled evidence table, a suitable bar chart and a conclusion that distinguishes biological function, storage or release from human economic value."
            ),
            deliverables = listOf(
                "A defined survey question, study-area description and list of selected plant species",
                "A table containing plant identity, product category, observed evidence, plant location and a traceable reference",
                "An explanation of how plants may store or release metabolic products, including the distinction between useful products and toxic compounds",
                "A verified account of at least one economic use for each selected product category",
                "Worked category counts and percentage calculations, with a labelled bar chart",
                "A conclusion supported by recorded evidence and a discussion of sampling and identification limitations"
            ),
            rubric = listOf(
                BiologyProjectRubricItem("Survey question, scope and plant identification", 3),
                BiologyProjectRubricItem("Observation method and non-destructive field practice", 4),
                BiologyProjectRubricItem("Scientific classification of plant products", 4),
                BiologyProjectRubricItem("Quality and traceability of evidence and references", 4),
                BiologyProjectRubricItem("Economic-use explanations and biological reasoning", 4),
                BiologyProjectRubricItem("Counts, percentage calculations and graph", 4),
                BiologyProjectRubricItem("Conclusion, limitations and communication", 3)
            ),
            safety = listOf(
                "Do not taste, chew, inhale closely, burn or apply unknown plant products to the skin.",
                "Do not cut bark, break stems, puncture fruits or deliberately collect latex, sap, resin or alkaloid-containing material.",
                "Avoid unknown plants and report skin irritation or accidental contact to the supervising teacher; wash hands after fieldwork.",
                "Use photographs or teacher-prepared specimens for products that are irritating, allergenic, toxic or difficult to identify.",
                "Do not claim that a plant product is safe as food or medicine merely because it has a traditional or commercial use."
            ),
            scientificLimitations = listOf(
                "A visible exudate or a photograph may not be enough to identify a compound; confirm product identity from a reliable botanical or industrial reference.",
                "Plant products can have ecological or defensive functions as well as being stored or released metabolic products; not every substance commonly called a waste is biologically useless.",
                "A small survey describes only the selected plants and site. It cannot establish national abundance, commercial yield or market value.",
                "Some plant products, especially certain alkaloids and latexes, can be toxic or irritating. Economic importance does not establish safety for direct handling or consumption."
            )
        )
        "bio-growth" -> BiologyProjectBrief(
            title = "Investigate the conditions for seed germination and early seedling growth",
            purpose = "Plan and carry out a controlled investigation into how water, oxygen or temperature affects germination in one named seed species. Use a separate fair test for each factor, quantify germination, and distinguish germination from later seedling growth. Your report must be based on recorded observations rather than assumed results.",
            materials = listOf(
                "One named seed species from a single fresh seed batch; at least 20 seeds per treatment where practical",
                "Identical transparent containers or Petri dishes, labels and a measuring cylinder or pipette",
                "Clean cotton wool, paper towels or an appropriate germination medium",
                "Water, a balance or thermometer as required by the selected variable",
                "A ruler, data table, graph paper or spreadsheet, and a camera for dated records"
            ),
            method = listOf(
                "Write a testable question, for example: how does water availability affect the percentage germination of bean seeds over seven days?",
                "State the independent variable, dependent variable and controlled variables before starting. Keep seed species, seed batch, number of seeds, container, medium and observation time the same.",
                "Set up a control group with the normal recommended condition and at least two treatment groups that differ only in the chosen factor. For a water investigation, vary water amount while keeping aeration adequate. For a temperature investigation, keep moisture and ventilation the same at each temperature. For an aeration investigation, keep the medium equally moist and compare normal ventilation with restricted ventilation using loosely fitted covers; do not fully seal containers or allow the medium to dry.",
                "Use equal numbers of seeds in each group and arrange them so that they are not piled on top of one another. Label every container clearly with treatment, date and replicate.",
                "Observe at the same time each day. Count a seed as germinated only when the radicle has emerged; record the number newly germinated and the cumulative total without counting a seed twice.",
                "Calculate percentage germination for each group using: (number germinated ÷ total seeds tested) × 100. Show one worked calculation and retain the raw counts.",
                "Plot percentage germination against time, or compare final percentage germination between treatments. Describe the pattern before explaining it using imbibition, respiration and enzyme activity.",
                "Repeat the investigation or use replicate containers where possible. Report unexpected results, contamination, mould, damaged seeds and any departure from the planned method."
            ),
            deliverables = listOf(
                "A title, biological rationale and testable hypothesis that predicts the effect of the chosen factor",
                "A labelled apparatus diagram and a method detailed enough for another student to repeat",
                "A variables table identifying the independent, dependent and controlled variables",
                "A dated raw-results table showing daily counts for every treatment and replicate",
                "A worked percentage-germination calculation with correct units or percentage notation",
                "A suitable graph with labelled axes, scale and title, plus a description of the trend",
                "A conclusion linked to the results and biological explanation, followed by limitations and specific improvements"
            ),
            rubric = listOf(
                BiologyProjectRubricItem("Question, hypothesis and biological rationale", 4),
                BiologyProjectRubricItem("Fair-test design, variables and controls", 5),
                BiologyProjectRubricItem("Accurate method, observations and raw data", 5),
                BiologyProjectRubricItem("Percentage calculation, table and graph", 5),
                BiologyProjectRubricItem("Conclusion, biological explanation and evaluation", 5),
                BiologyProjectRubricItem("Scientific communication and safe practice", 2)
            ),
            safety = listOf(
                "Use clean seeds and containers; do not eat seeds used in the investigation.",
                "Wash hands after handling damp germination media and discard mouldy material safely.",
                "Do not use hot water, electrical heating devices or sealed containers that could create unsafe pressure.",
                "Keep water away from electrical equipment and clean spills promptly."
            ),
            scientificLimitations = listOf(
                "Seed viability varies even within one batch. A low germination percentage does not by itself prove that the tested condition was unsuitable.",
                "A radicle emerging is evidence of germination; seedling height measured later is a separate growth outcome and should not be substituted for germination count.",
                "A small sample or one container may give an unrepresentative result. Replication improves reliability but does not remove every source of variation.",
                "Temperature, light and dormancy requirements differ among species. State the species and conditions rather than claiming one universal optimum.",
                "Restricted ventilation can also change carbon-dioxide removal and other gas exchange, not oxygen alone. Keep moisture equal, use loosely fitted covers rather than airtight seals, and describe the treatment as restricted aeration rather than claiming that oxygen concentration alone was measured."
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

internal fun parseProjectChecklist(serialized: String?, stepCount: Int): Set<Int> =
    serialized.orEmpty()
        .split(',')
        .mapNotNull { it.trim().toIntOrNull() }
        .filter { it in 0 until stepCount }
        .toSet()

@Composable
fun BiologyTopicProjectBrief(topicId: String) {
    val brief = remember(topicId) { BiologyProjectBriefLibrary.find(topicId) } ?: return
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    val checklistNoteId = "biology-project-$topicId-checklist"
    val reportNoteId = "biology-project-$topicId-report"
    var checkedSteps by remember(topicId, brief.method.size) {
        mutableStateOf(parseProjectChecklist(database.getNoteBody(checklistNoteId), brief.method.size))
    }
    val restoredReport = remember(topicId) { database.getNoteBody(reportNoteId).orEmpty() }
    var report by remember(topicId) { mutableStateOf(restoredReport) }
    var reportSaved by remember(topicId) { mutableStateOf(restoredReport.isNotBlank()) }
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
                        val updated = if (checked) checkedSteps + index else checkedSteps - index
                        checkedSteps = updated
                        database.saveNote(
                            checklistNoteId,
                            topicId,
                            "Project checklist · ${brief.title}",
                            updated.sorted().joinToString(",")
                        )
                    })
                    Text(step, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                }
            }
            HorizontalDivider()
            Text("Required submission", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            brief.deliverables.forEachIndexed { index, item -> Text("${index + 1}. $item") }
            HorizontalDivider()
            if (topicId != "bio-growth") {
                Text("Your project report", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text("Record your actual observations, raw results, calculations, graph interpretation and conclusion here. Do not invent results if you have not carried out the investigation.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedTextField(
                    value = report,
                    onValueChange = { report = it; reportSaved = false },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 5,
                    label = { Text("Project observations and report") },
                    placeholder = { Text("Enter your dated observations and findings…") }
                )
                Button(
                    onClick = {
                        database.saveNote(reportNoteId, topicId, "Project report · ${brief.title}", report)
                        reportSaved = true
                    },
                    enabled = report.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Save project report") }
                if (reportSaved) {
                    Text("Project report saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
                }
            }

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
            if (topicId == "bio-growth") BiologyGrowthProjectWorkspace()
        }
    }
}
