package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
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
import java.io.StringReader
import java.io.StringWriter
import java.util.Properties

internal object BiologyGrowthProjectRecord {
    val fields = listOf(
        "germinatedCount" to "Number of seeds that germinated",
        "testedCount" to "Total number of seeds tested",
        "question" to "Research question",
        "hypothesis" to "Hypothesis and biological reason",
        "variables" to "Independent, dependent and controlled variables",
        "method" to "What I did (include treatment groups and replicates)",
        "observations" to "Raw observations and daily germination counts",
        "calculation" to "Worked percentage-germination calculation",
        "graph" to "Graph description and trend",
        "conclusion" to "Conclusion linked to my results",
        "evaluation" to "Limitations and specific improvements"
    )

    fun encode(values: Map<String, String>): String {
        val properties = Properties()
        fields.forEach { (key, _) -> properties.setProperty(key, values[key].orEmpty()) }
        return StringWriter().also { properties.store(it, null) }.toString()
    }

    fun decode(payload: String?): Map<String, String> {
        if (payload.isNullOrBlank()) return emptyMap()
        return runCatching {
            val properties = Properties().apply { load(StringReader(payload)) }
            fields.mapNotNull { (key, _) ->
                properties.getProperty(key)?.takeIf { it.isNotEmpty() }?.let { key to it }
            }.toMap()
        }.getOrDefault(emptyMap())
    }

    fun percentageGermination(germinated: Int, tested: Int): Double? {
        if (tested <= 0 || germinated < 0 || germinated > tested) return null
        return germinated.toDouble() * 100.0 / tested.toDouble()
    }
}

@Composable
fun BiologyGrowthProjectWorkspace() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    val noteId = "biology-growth-project-report"
    val restored = remember(noteId) {
        BiologyGrowthProjectRecord.decode(database.getNoteBody(noteId))
    }
    var answers by remember(noteId) { mutableStateOf(restored) }
    val germinatedText = answers["germinatedCount"].orEmpty()
    val testedText = answers["testedCount"].orEmpty()
    var saved by remember(noteId) { mutableStateOf(restored.isNotEmpty()) }
    val percentage = BiologyGrowthProjectRecord.percentageGermination(
        germinatedText.toIntOrNull() ?: -1,
        testedText.toIntOrNull() ?: 0
    )

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Growth investigation report", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "Use this workspace to record your own investigation. It is separate from the model's expected explanation: enter measured observations, not invented results. Your report is saved locally on this device.",
                style = MaterialTheme.typography.bodyMedium
            )
            Text("Percentage-germination calculator", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = germinatedText,
                onValueChange = { value -> answers = answers + ("germinatedCount" to value.filter { it in '0'..'9' }); saved = false },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("Number of seeds that germinated") }
            )
            OutlinedTextField(
                value = testedText,
                onValueChange = { value -> answers = answers + ("testedCount" to value.filter { it in '0'..'9' }); saved = false },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("Total number of seeds tested") }
            )
            Text(
                percentage?.let { "Percentage germination = %.2f%%".format(java.util.Locale.ROOT, it) }
                    ?: "Enter whole-number counts. Germinated seeds cannot exceed the total tested, and the total must be greater than zero.",
                color = if (percentage == null && (germinatedText.isNotBlank() || testedText.isNotBlank())) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
            Text("Formula: (number germinated ÷ total number tested) × 100", style = MaterialTheme.typography.bodySmall)
            BiologyGrowthProjectRecord.fields.filterNot { it.first == "germinatedCount" || it.first == "testedCount" }.forEach { (key, label) ->
                OutlinedTextField(
                    value = answers[key].orEmpty(),
                    onValueChange = { value ->
                        answers = answers + (key to value)
                        saved = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = if (key == "question" || key == "hypothesis") 2 else 3,
                    label = { Text(label) }
                )
            }
            Button(
                onClick = {
                    val report = BiologyGrowthProjectRecord.encode(answers)
                    database.saveNote(noteId, "bio-growth", "Growth investigation report", report)
                    saved = true
                },
                enabled = answers.values.any { it.isNotBlank() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save investigation report")
            }
            if (saved) {
                Text("Your investigation report is saved on this device.", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}
