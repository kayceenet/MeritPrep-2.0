package com.kaycee.meritprep

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import java.util.Locale
import com.kaycee.meritprep.data.MeritDatabase

internal data class WaecBiologySpecimenTask(
    val id: String,
    val title: String,
    val instruction: String,
    val requiredLabels: List<String>,
    val interpretationPrompt: String
)

internal data class BiologyDrawingAssessmentCriterion(
    val id: String,
    val title: String,
    val points: Int,
    val rationale: String
)

internal data class WaecSpecimenEvidenceSubmission(
    val photoUri: String,
    val observation: String,
    val inference: String,
    val feedback: String,
    val submitted: Boolean,
    val checkedCriteria: List<String>,
    val savedAt: Long
) {
    fun toStorageString(): String = listOf(
        "S1", encode(photoUri), encode(observation), encode(inference),
        encode(feedback), submitted.toString(), savedAt.toString(),
        checkedCriteria.joinToString(",") { encode(it) }
    ).joinToString("|")

    companion object {
        private fun encode(value: String): String {
            val hex = "0123456789abcdef"
            return buildString(value.toByteArray(Charsets.UTF_8).size * 2) {
                value.toByteArray(Charsets.UTF_8).forEach { byte ->
                    val unsigned = byte.toInt() and 0xff
                    append(hex[unsigned ushr 4])
                    append(hex[unsigned and 0x0f])
                }
            }
        }

        private fun decode(value: String): String {
            require(value.length % 2 == 0) { "Corrupt specimen evidence field." }
            val bytes = ByteArray(value.length / 2) { index ->
                val high = Character.digit(value[index * 2], 16)
                val low = Character.digit(value[index * 2 + 1], 16)
                require(high >= 0 && low >= 0) { "Corrupt specimen evidence encoding." }
                ((high shl 4) or low).toByte()
            }
            return String(bytes, Charsets.UTF_8)
        }

        fun fromStorageString(value: String): WaecSpecimenEvidenceSubmission {
            val parts = value.split("|", limit = 8)
            require(parts.size == 8 && parts[0] == "S1") { "Unsupported specimen evidence record." }
            val criteria = parts[7].takeIf { it.isNotEmpty() }
                ?.split(",")
                ?.map(::decode)
                .orEmpty()
            return WaecSpecimenEvidenceSubmission(
                photoUri = decode(parts[1]),
                observation = decode(parts[2]),
                inference = decode(parts[3]),
                feedback = decode(parts[4]),
                submitted = parts[5].toBooleanStrictOrNull() ?: false,
                checkedCriteria = criteria,
                savedAt = parts[6].toLongOrNull() ?: 0L
            )
        }
    }
}

internal object WaecBiologySpecimenAssessment {
    const val practiceDurationSeconds = 20 * 60
    const val maximumScore = 10

    val tasks = listOf(
        WaecBiologySpecimenTask("butterfly", "Butterfly life-cycle drawing", "Draw a clear, labelled sequence showing complete metamorphosis. Use arrows to show the direction of development.", listOf("Egg", "Larva (caterpillar)", "Pupa (chrysalis)", "Adult"), "State why this is complete metamorphosis and identify the principal feeding and growth stage."),
        WaecBiologySpecimenTask("cockroach", "Cockroach life-cycle drawing", "Draw a labelled sequence from the egg case to the adult. Show the nymph as an immature form that resembles the adult.", listOf("Ootheca (egg case)", "Nymph", "Adult"), "Explain why cockroach development is incomplete metamorphosis and state which stage is absent."),
        WaecBiologySpecimenTask("bird-egg", "Bird egg: longitudinal section", "Draw the supplied egg specimen or approved practical image as a longitudinal section. Label only structures visible in the specimen.", listOf("Shell", "Shell membranes", "Air space", "Albumen", "Yolk", "Vitelline membrane", "Germinal disc"), "Explain the functions of albumen and yolk. Distinguish the germinal disc from the yolk mass."),
        WaecBiologySpecimenTask("placenta", "Placental connection", "Draw a simple, accurate labelled diagram of the placenta and fetal connection using the supplied practical image.", listOf("Placenta", "Umbilical cord", "Umbilical arteries", "Umbilical vein", "Amnion", "Amniotic fluid"), "Explain how exchange occurs while maternal and fetal blood normally remain in separate circulations."),
        WaecBiologySpecimenTask("flower", "Flower reproductive structures", "Draw the flower or supplied dissection image. Show reproductive structures in their observed positions.", listOf("Stigma", "Style", "Ovary", "Ovule", "Anther", "Filament", "Petal", "Sepal"), "Trace the route of a compatible pollen tube from stigma to ovule and distinguish pollination from fertilisation."),
        WaecBiologySpecimenTask("fruit", "Fruit internal structure", "Draw the supplied fruit specimen in section. Do not add internal structures that cannot be seen.", listOf("Pericarp", "Locule or segment", "Placenta", "Seed"), "Identify the fruit type from the specimen and explain one feature supporting your classification.")
    )

    val criteria = listOf(
        BiologyDrawingAssessmentCriterion("observed", "Represents the actual specimen; no invented structures", 2, "Record observable evidence, not an idealised specimen from memory."),
        BiologyDrawingAssessmentCriterion("proportion", "Relative sizes, shapes and positions are credible", 2, "Preserve diagnostic features and spatial relationships."),
        BiologyDrawingAssessmentCriterion("labels", "Required structures are correctly identified", 2, "Labels must point to the correct visible structures."),
        BiologyDrawingAssessmentCriterion("lines", "Uses clear, continuous single lines", 1, "Avoid sketching, repeated outlines and broken decorative strokes."),
        BiologyDrawingAssessmentCriterion("no-shading", "Avoids shading and unnecessary colouring", 1, "Use outlines and relevant internal boundaries rather than artistic effects."),
        BiologyDrawingAssessmentCriterion("label-lines", "Label lines are ruled, neat and do not cross", 1, "Each line should terminate clearly at the structure being named."),
        BiologyDrawingAssessmentCriterion("title", "Provides a specific title and magnification or scale when supplied", 1, "Identify the specimen and view; calculate and disclose magnification or scale when image and actual dimensions are provided.")
    )

    fun calculateMagnification(imageSizeMm: Double, actualSizeMm: Double): Double? =
        if (imageSizeMm.isFinite() && actualSizeMm.isFinite() && imageSizeMm > 0.0 && actualSizeMm > 0.0) {
            imageSizeMm / actualSizeMm
        } else null

    fun score(selectedCriterionIds: Set<String>): Int =
        criteria.filter { it.id in selectedCriterionIds }.sumOf { it.points }

    fun performanceBand(score: Int): String = when {
        score >= 9 -> "Strong practical presentation"
        score >= 7 -> "Good foundation; refine the missed criteria"
        score >= 5 -> "Developing; revise drawing and labelling technique"
        else -> "Needs further practice before examination conditions"
    }
}

@Composable
fun WaecBiologySpecimenAssessmentActivity() {
    var selectedTaskId by remember { mutableStateOf(WaecBiologySpecimenAssessment.tasks.first().id) }
    val task = WaecBiologySpecimenAssessment.tasks.first { it.id == selectedTaskId }
    val context = LocalContext.current
    val evidenceDatabase = remember(context) { MeritDatabase(context) }
    val evidenceNoteId = "waec-specimen-evidence-${task.id}"
    val savedEvidence = remember(selectedTaskId) {
        runCatching {
            evidenceDatabase.getNoteBody(evidenceNoteId)
                ?.let(WaecSpecimenEvidenceSubmission::fromStorageString)
        }.getOrNull() ?: WaecSpecimenEvidenceSubmission("", "", "", "", false, emptyList(), 0L)
    }
    var selectedPhotoUri by remember(selectedTaskId) {
        mutableStateOf(savedEvidence.photoUri.takeIf { it.isNotBlank() })
    }
    var observationNotes by remember(selectedTaskId) { mutableStateOf(savedEvidence.observation) }
    var inferenceNotes by remember(selectedTaskId) { mutableStateOf(savedEvidence.inference) }
    var examinerFeedback by remember(selectedTaskId) { mutableStateOf(savedEvidence.feedback) }
    var evidenceSubmitted by remember(selectedTaskId) { mutableStateOf(savedEvidence.submitted) }
    val checkedCriteria = remember(selectedTaskId) {
        androidx.compose.runtime.mutableStateListOf<String>().apply {
            addAll(savedEvidence.checkedCriteria)
        }
    }
    val photoPicker = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri, Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            selectedPhotoUri = uri.toString()
            evidenceSubmitted = false
        }
    }
    var remainingSeconds by remember(selectedTaskId) { mutableIntStateOf(WaecBiologySpecimenAssessment.practiceDurationSeconds) }
    var isRunning by remember(selectedTaskId) { mutableStateOf(false) }
    var imageSizeMm by remember(selectedTaskId) { mutableStateOf("") }
    var actualSizeMm by remember(selectedTaskId) { mutableStateOf("") }
    var magnificationAnswer by remember(selectedTaskId) { mutableStateOf<String?>(null) }
    val magnification = WaecBiologySpecimenAssessment.calculateMagnification(
        imageSizeMm.toDoubleOrNull() ?: Double.NaN,
        actualSizeMm.toDoubleOrNull() ?: Double.NaN
    )

    LaunchedEffect(isRunning, remainingSeconds) {
        if (isRunning && remainingSeconds > 0) {
            delay(1_000)
            remainingSeconds -= 1
        } else if (remainingSeconds == 0) {
            isRunning = false
        }
    }

    val score = WaecBiologySpecimenAssessment.score(checkedCriteria.toSet())
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("WAEC practical practice: timed specimen drawing", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose one station. Draw from the specimen or approved image supplied by your teacher, then use the rubric to self-assess your paper drawing.")
            Text("Specimen station", fontWeight = FontWeight.SemiBold)
            WaecBiologySpecimenAssessment.tasks.forEach { option ->
                FilterChip(selected = selectedTaskId == option.id, onClick = { selectedTaskId = option.id }, label = { Text(option.title) })
            }
            HorizontalDivider()
            Text(task.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(task.instruction)
            Text("Required labels to check", fontWeight = FontWeight.SemiBold)
            Text(task.requiredLabels.joinToString(" • "))
            Text("Biological drawing magnification", fontWeight = FontWeight.SemiBold)
            Text("When the image size and actual specimen size are supplied, convert both measurements to millimetres before calculating: magnification = image size ÷ actual size. Do not invent a scale when no measurement is provided.", style = MaterialTheme.typography.bodySmall)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = imageSizeMm,
                    onValueChange = { imageSizeMm = it.filter { ch -> ch.isDigit() || ch == '.' } },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Image size (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                OutlinedTextField(
                    value = actualSizeMm,
                    onValueChange = { actualSizeMm = it.filter { ch -> ch.isDigit() || ch == '.' } },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Actual size (mm)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
            }
            Text(
                magnification?.let { "Calculated magnification: %.2f×".format(Locale.US, it) }
                    ?: "Enter two positive measurements to calculate magnification.",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Text("Quick concept check", fontWeight = FontWeight.SemiBold)
            Text("A drawing measures 30 mm while the actual specimen measures 10 mm. What is the magnification?")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("2×", "3×", "0.33×").forEach { choice ->
                    FilterChip(
                        selected = magnificationAnswer == choice,
                        onClick = { magnificationAnswer = choice },
                        label = { Text(choice) }
                    )
                }
            }
            magnificationAnswer?.let { answer ->
                Text(
                    if (answer == "3×") {
                        "Correct. 30 mm ÷ 10 mm = 3. Magnification is a ratio and has no unit."
                    } else {
                        "Not quite. Divide image size by actual size: 30 ÷ 10 = 3. The ratio has no unit; 0.33 reverses the division."
                    },
                    color = if (answer == "3×") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                )
            }
            Text("Interpretation question", fontWeight = FontWeight.SemiBold)
            Text(task.interpretationPrompt)
            HorizontalDivider()
            Text("Specimen evidence submission", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Attach a clear photograph of your completed drawing. Record what you directly observed separately from the biological inference you made. Evidence is saved on this device; it is not sent to a teacher or examiner.")
            OutlinedButton(
                onClick = {
                    photoPicker.launch(
                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (selectedPhotoUri == null) "Choose drawing photograph" else "Replace drawing photograph") }
            selectedPhotoUri?.let { uri ->
                AsyncImage(
                    model = uri,
                    contentDescription = "Selected specimen drawing evidence",
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    contentScale = ContentScale.Fit
                )
                Text("Drawing photograph attached", color = MaterialTheme.colorScheme.primary)
            }
            OutlinedTextField(
                value = observationNotes,
                onValueChange = { observationNotes = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Observation: what can you directly see?") },
                minLines = 3
            )
            OutlinedTextField(
                value = inferenceNotes,
                onValueChange = { inferenceNotes = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Inference: what does the observation suggest biologically?") },
                minLines = 3
            )
            OutlinedTextField(
                value = examinerFeedback,
                onValueChange = { examinerFeedback = it; evidenceSubmitted = false },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Feedback notes (after review, if applicable)") },
                minLines = 2
            )
            Button(
                onClick = {
                    val evidence = WaecSpecimenEvidenceSubmission(
                        photoUri = selectedPhotoUri.orEmpty(),
                        observation = observationNotes.trim(),
                        inference = inferenceNotes.trim(),
                        feedback = examinerFeedback.trim(),
                        submitted = true,
                        checkedCriteria = checkedCriteria.toList(),
                        savedAt = System.currentTimeMillis()
                    )
                    evidenceDatabase.saveNote(
                        evidenceNoteId,
                        "bio-reproduction",
                        "Specimen evidence: ${task.title}",
                        evidence.toStorageString()
                    )
                    evidenceSubmitted = true
                },
                enabled = selectedPhotoUri != null && observationNotes.isNotBlank() && inferenceNotes.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (evidenceSubmitted) "Update saved record" else "Save practical record") }
            Text(
                if (evidenceSubmitted) "Practical record saved on this device. If this is for assessment, a teacher/examiner must review the photograph and feedback. The app does not mark it or send it remotely."
                else "To save a practical record, attach a photograph and complete both the observation and inference fields.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider()
            Text("Practice timer: %02d:%02d".format(minutes, seconds), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("The 20-minute duration is a MeritPrep practice setting, not an official WAEC paper allocation.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { isRunning = !isRunning }, enabled = remainingSeconds > 0) {
                    Text(if (isRunning) "Pause" else "Start")
                }
                Button(onClick = {
                    isRunning = false
                    remainingSeconds = WaecBiologySpecimenAssessment.practiceDurationSeconds
                    checkedCriteria.clear()
                }) { Text("Reset station") }
            }
            if (remainingSeconds == 0) {
                Text("Time is up. Complete the self-assessment, then repeat the station to improve your score.", color = MaterialTheme.colorScheme.error)
            }
            HorizontalDivider()
            Text("Self-marking rubric", fontWeight = FontWeight.Bold)
            Text("Tick a criterion only after checking your completed paper drawing. This is guided self-assessment; the app does not inspect or automatically mark an uploaded drawing.")
            WaecBiologySpecimenAssessment.criteria.forEach { criterion ->
                Column(Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = criterion.id in checkedCriteria,
                            onCheckedChange = { checked ->
                                if (checked) checkedCriteria.add(criterion.id) else checkedCriteria.remove(criterion.id)
                                evidenceSubmitted = false
                            }
                        )
                        Text("${criterion.title} (${criterion.points} ${if (criterion.points == 1) "mark" else "marks"})", fontWeight = FontWeight.Medium)
                    }
                    Text(criterion.rationale, style = MaterialTheme.typography.bodySmall)
                }
            }
            HorizontalDivider()
            Text("Self-assessment score: $score / ${WaecBiologySpecimenAssessment.maximumScore}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(WaecBiologySpecimenAssessment.performanceBand(score), color = MaterialTheme.colorScheme.primary)
            Text("This is a MeritPrep formative rubric, not an official WAEC marking scheme. It does not replace examiner assessment of the actual specimen, drawing or labels.")
        }
    }
}
