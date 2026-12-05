package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Practical evidence portfolio for the JAMB/WAEC reproduction unit. */
internal fun reproductionProjectChecklistComplete(
    completedTaskIds: Set<Int>,
    notes: String,
    notesSaved: Boolean
): Boolean = completedTaskIds.containsAll((1..5).toSet()) && notesSaved && notes.trim().length >= 180

internal fun reproductionProjectVerificationQuestions(): List<Triple<String, List<String>, Int>> = listOf(
    Triple(
        "Why must anthers be removed before they shed pollen in a controlled cross?",
        listOf("To prevent self-pollen from fertilising the ovules", "To make the stigma produce ovules", "To stop the ovary from developing", "To cause meiosis in the pollen tube"),
        0
    ),
    Triple(
        "Which pair correctly states the products of double fertilisation in an angiosperm?",
        listOf("Two diploid zygotes", "A diploid zygote and a triploid primary endosperm nucleus", "A haploid embryo and a diploid endosperm", "A seed and a fruit formed directly from pollen"),
        1
    ),
    Triple(
        "Which planting material is correctly matched with vegetative propagation?",
        listOf("Cassava — stem cutting with viable nodes", "Maize — leaf bulb", "Mango — pollen grain", "Onion — root hair"),
        0
    ),
    Triple(
        "Which statement about contraception and STI prevention is accurate?",
        listOf("Hormonal implants prevent most STI transmission", "A copper IUD is a physical barrier against viruses", "Condoms reduce the risk of many STIs but do not eliminate it", "The calendar method blocks infectious fluids"),
        2
    )
)

@Composable
internal fun ReproductionProjectBrief(
    notes: String,
    notesSaved: Boolean,
    onVerified: (Boolean) -> Unit
) {
    val tasks = remember {
        listOf(
            "Dissect a fresh, safe bisexual flower. Draw a large labelled longitudinal view showing sepals, petals, anther, filament, stigma, style, ovary and ovules. Record which structures you actually observed.",
            "Plan a controlled cross-pollination: identify recipient and donor plants, state when to emasculate, explain bagging, apply compatible donor pollen to a receptive stigma, then rebag and tag. Include a control and identify independent, dependent and controlled variables.",
            "Compare sexual reproduction with vegetative propagation. Explain the advantages and limitations of clonal multiplication and correctly match cassava stem cuttings, banana suckers, potato tubers, onion bulbs, ginger rhizomes and mango grafting.",
            "Sequence pollen germination, pollen-tube growth and double fertilisation. State the chromosome complement of the zygote (2n) and primary endosperm nucleus (3n), then explain how the ovule and ovary develop.",
            "Prepare a reproductive-health comparison of condoms, hormonal methods, copper IUD and fertility-awareness methods. Explain which methods reduce pregnancy risk and why condoms also reduce, but do not eliminate, transmission of many STIs."
        )
    }
    var completed by remember { mutableStateOf(emptySet<Int>()) }
    var submitted by remember { mutableStateOf(false) }
    val ready = reproductionProjectChecklistComplete(completed, notes, notesSaved)
    LaunchedEffect(notes, notesSaved, completed) {
        submitted = false
        onVerified(false)
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("REPRODUCTION INVESTIGATION PORTFOLIO", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Project brief", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Build a portfolio from specimen evidence, an experimental plan and accurate reproductive biology. Use photographs or drawings where permitted. Label model-based evidence honestly; never report an expected result as an observation.")
            Text("Required evidence", fontWeight = FontWeight.Bold)
            tasks.forEachIndexed { index, task ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = androidx.compose.ui.Alignment.Top) {
                    Checkbox(
                        checked = index + 1 in completed,
                        onCheckedChange = { checked ->
                            completed = if (checked) completed + (index + 1) else completed - (index + 1)
                        }
                    )
                    Text(task, modifier = Modifier.weight(1f))
                }
            }
            Text("Save at least 180 characters of project notes using the lesson's Save notes on this device control before verification.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Assessment guide — 20 marks: flower drawing and observation (4); controlled pollination plan (4); propagation comparison (4); double fertilisation and seed/fruit development (4); reproductive-health reasoning (4).", style = MaterialTheme.typography.bodySmall)
            Button(onClick = { submitted = true; onVerified(ready) }, enabled = ready, modifier = Modifier.fillMaxWidth()) {
                Text("Verify reproduction project")
            }
            if (submitted) Text(
                if (ready) "Evidence checklist passed. Complete the reasoning checks below."
                else "Not verified. Complete all five tasks and save detailed project notes.",
                color = if (ready) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
