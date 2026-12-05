package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class GrowthWaecTheoryTask(
    val id: String,
    val prompt: String,
    val marks: Int,
    val markingPoints: List<String>
) {
    val totalAwardedMarks: Int get() = markingPoints.sumOf { point ->
        Regex("""\[(\d+) marks?\]""").find(point)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    }
}

internal object GrowthWaecTheoryBank {
    val tasks = listOf(
        GrowthWaecTheoryTask(
            id = "growth-waec-01",
            prompt = " (a) Define growth in a living organism. (2 marks)\n(b) Distinguish between growth and development, giving one example of each. (4 marks)",
            marks = 6,
            markingPoints = listOf(
                "[2 marks] Growth is a permanent or irreversible increase in size, dry mass, volume or cell number through formation of new living material.",
                "[2 marks] Growth is a quantitative increase measurable by size or mass; development is the wider qualitative change in form and function during the life cycle.",
                "[1 mark] Valid growth example, such as an increase in seedling dry mass or root length.",
                "[1 mark] Valid development example, such as metamorphosis of a tadpole into a frog."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-02",
            prompt = "Describe the external conditions required for normal germination of a viable, non-dormant seed. Explain the role of each condition and state why waterlogged soil may inhibit germination. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Water is absorbed by imbibition and rehydrates the embryo and seed tissues.",
                "[1 mark] Water activates enzymes and permits stored food to be mobilised into soluble substances.",
                "[1 mark] Oxygen is required for aerobic respiration.",
                "[1 mark] Respiration releases energy for embryo growth and cell division.",
                "[1 mark] A suitable temperature permits enzyme activity and normal metabolic reactions.",
                "[1 mark] Temperature requirements vary among species; extremes may slow metabolism or damage enzymes and the embryo.",
                "[1 mark] Waterlogging fills soil air spaces and reduces oxygen diffusion to the seed.",
                "[1 mark] Oxygen shortage restricts aerobic respiration and may lead to poor germination or decay."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-03",
            prompt = "Compare epigeal and hypogeal germination under the headings: elongating embryonic axis, position of cotyledons and one example. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] Epigeal germination involves elongation of the hypocotyl.",
                "[1 mark] Its cotyledons are lifted above the soil surface.",
                "[1 mark] Correct example: bean or castor.",
                "[1 mark] Hypogeal germination involves elongation of the epicotyl.",
                "[1 mark] Its cotyledons remain below the soil surface.",
                "[1 mark] Correct example: pea or maize."
            )
        ),
        GrowthWaecTheoryTask(
            id = "growth-waec-04",
            prompt = " (a) State the roles of mitosis in living organisms. (3 marks)\n(b) Give three differences between mitosis and meiosis. (6 marks)",
            marks = 9,
            markingPoints = listOf(
                "[1 mark] Mitosis supports growth by increasing cell number.",
                "[1 mark] Mitosis replaces worn-out or damaged cells and supports tissue repair.",
                "[1 mark] Mitosis enables asexual reproduction in many eukaryotes.",
                "[1 mark] Mitosis has one nuclear division; meiosis has two successive nuclear divisions.",
                "[1 mark] Mitosis usually produces two daughter cells; meiosis usually produces four haploid products.",
                "[1 mark] Mitosis maintains chromosome number; meiosis halves chromosome number.",
                "[1 mark] Mitosis generally produces genetically similar daughter cells; meiosis produces genetic variation.",
                "[1 mark] Homologous chromosomes pair in prophase I of meiosis but not in mitosis.",
                "[1 mark] Crossing over occurs in prophase I of meiosis, not in ordinary mitosis."
            )
        )
    )
}

@Composable
fun GrowthSyllabusScopeCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Syllabus scope: JAMB and WAEC", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("JAMB UTME — Growth (Topic 8)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Core requirements: meaning of growth; seed germination and the conditions necessary for germination; applying germination conditions to plant growth; and distinguishing epigeal from hypogeal germination.")
            Text("WAEC WASSCE — Growth and Development", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("The working WAEC syllabus copy also specifies cell division (mitosis), enlargement and differentiation; increase in dry weight, size/length and cell number; fastest-growing regions in plants; growth hormones and auxins; tropisms; and development. It calls for root/shoot-tip observation and microscopic study of growth regions.")
            Text("Cross-topic placement", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text("Meiosis belongs with reproduction/heredity rather than being counted as a JAMB Growth objective. JAMB also places tropic movements under Support and Movement and plant hormones under Coordination and Control. These links are taught here where they clarify growth, then mapped to their proper syllabus entries.")
            Text("WAEC mapping status: provisional until the current primary WAEC syllabus document is obtained and checked. JAMB mapping is based on the official IBASS Biology PDF.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun GrowthWaecTheoryPractice() {
    var revealed by remember { mutableStateOf(emptySet<String>()) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("WAEC THEORY PRACTICE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("Answer each structured question before revealing the marking guide. The tasks are original MeritPrep practice, not reproduced past questions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        GrowthWaecTheoryBank.tasks.forEachIndexed { index, task ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Structured task ${index + 1}", fontWeight = FontWeight.Bold)
                        Text("${task.marks} marks", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(task.prompt, style = MaterialTheme.typography.bodyLarge)
                    Button(onClick = {
                        revealed = if (task.id in revealed) revealed - task.id else revealed + task.id
                    }, modifier = Modifier.fillMaxWidth()) {
                        Text(if (task.id in revealed) "Hide marking guide" else "Reveal marking guide")
                    }
                    if (task.id in revealed) {
                        Text("Marking guide", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        task.markingPoints.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
                        Text("Award up to ${task.marks} marks. Accept scientifically correct equivalent wording; do not award the same point twice.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
