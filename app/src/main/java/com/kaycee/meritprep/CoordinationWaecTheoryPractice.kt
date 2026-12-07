package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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

internal data class CoordinationWaecTheoryTask(
    val id: String,
    val prompt: String,
    val marks: Int,
    val markingPoints: List<String>
) {
    val totalAwardedMarks: Int get() = markingPoints.sumOf { point ->
        Regex("""\[(\d+) marks?\]""").find(point)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    }
}

internal object CoordinationWaecTheoryBank {
    val tasks = listOf(
        CoordinationWaecTheoryTask(
            id = "coordination-waec-01",
            prompt = "Describe the pathway of a spinal reflex action when a person touches a very hot object. State why the response is protective. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] A receptor in the skin detects the harmful heat or pain stimulus.",
                "[1 mark] A sensory neurone carries the nerve impulse towards the spinal cord.",
                "[1 mark] A relay neurone in the spinal cord links the sensory pathway to a motor neurone.",
                "[1 mark] A motor neurone carries the impulse from the central nervous system to an effector.",
                "[1 mark] An arm muscle contracts and withdraws the hand; the muscle is the effector.",
                "[1 mark] The rapid, involuntary response reduces the time the hand remains in contact with the hot object."
            )
        ),
        CoordinationWaecTheoryTask(
            id = "coordination-waec-02",
            prompt = "(a) Name one major receptor or specialised structure in each of the eye, ear, skin, nose and tongue, and state the stimulus detected. (5 marks) (b) Explain myopia and state how it is corrected. (2 marks) (c) Explain hypermetropia and state how it is corrected. (2 marks)",
            marks = 9,
            markingPoints = listOf(
                "[1 mark] Eye: rods/cones in the retina detect light.",
                "[1 mark] Ear: hair cells in the cochlea detect sound-related vibrations; semicircular canals detect rotational movement.",
                "[1 mark] Skin: receptors such as Pacinian corpuscles detect pressure/vibration; other receptors detect temperature or pain.",
                "[1 mark] Nose: olfactory receptors detect airborne chemicals; tongue: taste-bud receptor cells detect dissolved chemicals.",
                "[1 mark] Myopia: distant images focus in front of the retina; a concave (diverging) lens moves the focus back onto the retina.",
                "[1 mark] Hypermetropia: near images tend to focus behind the retina; a convex (converging) lens brings the focus forward onto the retina.",
                "[1 mark] Award the myopia correction only for a correctly identified concave/diverging lens linked to the focal position.",
                "[1 mark] Award the hypermetropia correction only for a correctly identified convex/converging lens linked to the focal position.",
                "[1 mark] Use correct terminology for the receptor/structure and the stimulus detected; do not award a sense organ name alone."
            )
        ),
        CoordinationWaecTheoryTask(
            id = "coordination-waec-03",
            prompt = "Name four endocrine glands in humans. For each gland, state one hormone it secretes and one function of that hormone. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[2 marks] Pituitary gland: a valid hormone such as growth hormone or TSH, with a correct function.",
                "[2 marks] Thyroid gland: thyroxine regulates metabolic rate and supports normal growth and development.",
                "[2 marks] Adrenal gland: adrenaline prepares the body for emergency activity by increasing heart rate and mobilising energy.",
                "[2 marks] Pancreas: insulin lowers blood glucose while glucagon raises it; either hormone with the correct action earns the allocated pair of marks."
            )
        ),
        CoordinationWaecTheoryTask(
            id = "coordination-waec-04",
            prompt = "Explain the roles of auxins, gibberellins, cytokinins and ethylene in plant growth and development. Give one distinct effect of each hormone. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[2 marks] Auxins promote cell elongation in shoots and contribute to tropic responses such as phototropism.",
                "[2 marks] Gibberellins promote stem/internode elongation and can stimulate seed germination or flowering in responsive species.",
                "[2 marks] Cytokinins promote cell division and can delay leaf senescence.",
                "[2 marks] Ethylene promotes ripening in many climacteric fruits and contributes to leaf or flower abscission."
            )
        ),
        CoordinationWaecTheoryTask(
            id = "coordination-waec-05",
            prompt = "Describe how negative feedback helps regulate blood glucose after a carbohydrate-rich meal. Then state how the body responds when blood glucose falls below its normal range. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Blood glucose rises after digestion and absorption of carbohydrate.",
                "[1 mark] Pancreatic beta cells detect the rise and release insulin.",
                "[1 mark] Insulin increases glucose uptake by responsive tissues.",
                "[1 mark] Insulin promotes conversion of glucose to glycogen in liver and muscle, helping blood glucose fall.",
                "[1 mark] As blood glucose returns towards its normal range, the stimulus for insulin release decreases: negative feedback.",
                "[1 mark] When blood glucose falls, pancreatic alpha cells release glucagon.",
                "[1 mark] Glucagon stimulates glycogen breakdown and glucose release by the liver.",
                "[1 mark] Blood glucose rises towards its normal range, reducing the stimulus for further glucagon release."
            )
        )
    )
}

@Composable
fun CoordinationWaecTheoryPractice() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("WAEC THEORY PRACTICE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text("Five original structured tasks cover reflex actions, sense organs, endocrine glands, plant hormones and blood-glucose homeostasis. Write and save your response before revealing the MeritPrep marking guide. These are practice tasks, not reproduced WAEC past questions or an official WAEC marking scheme.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        CoordinationWaecTheoryBank.tasks.forEachIndexed { index, task ->
            CoordinationWaecTheoryTaskCard(task, index, database)
        }
    }
}

@Composable
private fun CoordinationWaecTheoryTaskCard(
    task: CoordinationWaecTheoryTask,
    index: Int,
    database: MeritDatabase
) {
    val noteId = "waec-theory-${task.id}"
    val restoredResponse = remember(task.id) { database.getNoteBody(noteId).orEmpty() }
    var response by remember(task.id) { mutableStateOf(restoredResponse) }
    var saved by remember(task.id) { mutableStateOf(restoredResponse.isNotBlank()) }
    var revealed by remember(task.id) { mutableStateOf(false) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Structured task ${index + 1}", fontWeight = FontWeight.Bold)
                Text("${task.marks} marks", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            }
            Text(task.prompt, style = MaterialTheme.typography.bodyLarge)
            OutlinedTextField(
                value = response,
                onValueChange = { response = it; saved = false; revealed = false },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
                label = { Text("Your answer") },
                placeholder = { Text("Write a structured response using accurate biological terms.") }
            )
            Button(
                onClick = {
                    database.saveNote(noteId, "bio-coordination", "WAEC theory · ${task.id}", response)
                    saved = true
                },
                enabled = response.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Save answer") }
            if (saved) Text("Answer saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            OutlinedButton(
                onClick = { revealed = !revealed },
                enabled = response.isNotBlank() && saved,
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (revealed) "Hide marking guide" else "Reveal marking guide") }
            if (revealed) {
                Text("Marking guide", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                task.markingPoints.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
                Text("Award up to ${task.marks} marks. Accept scientifically correct equivalent wording and do not award the same point twice.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
