package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.MeritDatabase
import org.json.JSONArray
import org.json.JSONObject

private fun decodeBiologyTheoryProgress(raw: String?): Pair<String, Set<Int>> {
    if (raw.isNullOrBlank()) return "" to emptySet()
    return runCatching {
        val payload = JSONObject(raw)
        val points = payload.optJSONArray("checkedPoints") ?: JSONArray()
        val checked = buildSet {
            for (index in 0 until points.length()) {
                val point = points.optInt(index, -1)
                if (point >= 0) add(point)
            }
        }
        payload.optString("response", "") to checked
    }.getOrElse {
        // Preserve answers saved by earlier app versions as plain text.
        raw to emptySet()
    }
}

@Composable
fun BiologyTheoryScreen() {
    BiologyTheoryPracticePanel(topicId = null, embedded = false)
}

private val dedicatedBiologyTheoryTopicIds = setOf(
    "bio-growth", "bio-heredity", "bio-coordination", "bio-interactions",
    "bio-evolution-evidence", "bio-biomes"
)

internal fun hasBiologyTheoryPractice(topicId: String): Boolean =
    topicId !in dedicatedBiologyTheoryTopicIds && BiologyTheoryBank.forTopic(topicId).isNotEmpty()

@Composable
internal fun BiologyTheoryTopicPractice(topicId: String) {
    BiologyTheoryPracticePanel(topicId = topicId, embedded = true)
}

@Composable
private fun BiologyTheoryPracticePanel(topicId: String?, embedded: Boolean) {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    val tasks = remember(topicId) {
        if (topicId == null) BiologyTheoryBank.all else BiologyTheoryBank.forTopic(topicId)
    }
    if (tasks.isEmpty()) {
        Text("No WAEC theory practice is mapped to this lesson yet.")
        return
    }
    var selectedTaskId by remember(topicId) { mutableStateOf(tasks.first().id) }
    var menuExpanded by remember(topicId) { mutableStateOf(false) }
    val task = tasks.firstOrNull { it.id == selectedTaskId } ?: tasks.first()
    val noteId = "waec-theory-${task.id}"
    val restoredProgress = remember(task.id) { decodeBiologyTheoryProgress(database.getNoteBody(noteId)) }
    var response by remember(task.id) { mutableStateOf(restoredProgress.first) }
    var saved by remember(task.id) { mutableStateOf(false) }
    var rubricVisible by remember(task.id) { mutableStateOf(false) }
    var checkedPoints by remember(task.id) { mutableStateOf(restoredProgress.second) }
    val modifier = if (embedded) {
        Modifier.fillMaxWidth().padding(top = 12.dp)
    } else {
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp)
    }

    Column(
        modifier,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            if (embedded) "WAEC structured theory practice" else "WAEC Biology theory practice",
            style = if (embedded) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text("Write a structured response, save your work, then compare it with the marking points.")
        if (tasks.size > 1) {
            Box {
                OutlinedButton(onClick = { menuExpanded = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(task.title)
                }
                DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                    tasks.forEach { item ->
                        DropdownMenuItem(
                            text = { Text(item.title) },
                            onClick = {
                                selectedTaskId = item.id
                                menuExpanded = false
                            }
                        )
                    }
                }
            }
        } else {
            Text(task.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("QUESTION · ${task.marks} MARKS", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                ScientificText(task.instruction, style = MaterialTheme.typography.bodyLarge)
            }
        }
        OutlinedTextField(
            value = response,
            onValueChange = { response = it; saved = false },
            modifier = Modifier.fillMaxWidth(),
            minLines = 7,
            label = { Text("Write your answer") },
            placeholder = { Text("Organise your response into clear points. Use correct biological terms and show calculations where required.") }
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = {
                    val payload = JSONObject()
                        .put("response", response)
                        .put("checkedPoints", JSONArray().apply {
                            checkedPoints.sorted().forEach { put(it) }
                        })
                    database.saveNote(noteId, task.topicId, "WAEC theory · ${task.title}", payload.toString())
                    saved = true
                },
                enabled = response.isNotBlank()
            ) {
                Text("Save answer")
            }
            if (saved) Text("Saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
        }
        OutlinedButton(
            onClick = { rubricVisible = !rubricVisible },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (rubricVisible) "Hide marking guide" else "Reveal marking guide")
        }
        if (rubricVisible) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Marking points", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Tick each distinct point that your answer contains. Use scientifically equivalent wording where appropriate.")
                    task.markingPoints.forEachIndexed { index, point ->
                        Row(verticalAlignment = Alignment.Top) {
                            Checkbox(
                                checked = index in checkedPoints,
                                onCheckedChange = { checked ->
                                    checkedPoints = if (checked) checkedPoints + index else checkedPoints - index
                                    saved = false
                                }
                            )
                            ScientificText(point, modifier = Modifier.weight(1f).padding(top = 11.dp), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    HorizontalDivider()
                    Text(
                        "Self-check: ${checkedPoints.size} / ${task.marks} marking points identified",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text("Model response", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    ScientificText(task.modelAnswer, style = MaterialTheme.typography.bodyLarge)
                    TextButton(onClick = { checkedPoints = emptySet() }) { Text("Reset self-check") }
                }
            }
        }
        Text(
            "These are original MeritPrep WAEC-style practice tasks, not official past questions. The marking points are teaching guidance, not an official WAEC marking scheme. Self-assessment is not examiner marking.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
