package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Evidence-based project for the JAMB Biology support-and-movement unit. */
internal fun supportMovementProjectChecklistComplete(
    completedTaskIds: Set<Int>,
    notes: String,
    notesSaved: Boolean
): Boolean = completedTaskIds.containsAll((1..5).toSet()) && notesSaved && notes.trim().length >= 150

internal fun supportMovementProjectVerificationQuestions(): List<Triple<String, List<String>, Int>> = listOf(
    Triple(
        "Which design makes a phototropism investigation a fair test?",
        listOf(
            "Use different plant species and change light, water and temperature together",
            "Use comparable seedlings, change light direction only, and control water, temperature and duration",
            "Use one seedling, remove its leaves and record only the final height",
            "Place every seedling in darkness and assume the expected response"
        ),
        1
    ),
    Triple(
        "Which tissue is best associated with flexible support in a young, growing dicot stem?",
        listOf("Sclerenchyma", "Collenchyma", "Cork", "Epidermal cuticle"),
        1
    ),
    Triple(
        "At a movable limb joint, which statement correctly distinguishes a tendon from a ligament?",
        listOf(
            "A tendon joins bone to bone; a ligament joins muscle to bone",
            "Both structures join muscle to muscle",
            "A tendon joins muscle to bone; a ligament joins bone to bone",
            "A tendon covers the ends of bones; a ligament lubricates the joint cavity"
        ),
        2
    )
)

@Composable
internal fun SupportMovementProjectBrief(
    notes: String,
    notesSaved: Boolean,
    onVerified: (Boolean) -> Unit
) {
    val tasks = remember {
        listOf(
            "Prepare labelled low-power drawings of transverse sections of a herbaceous stem and root. Identify epidermis, cortex and stele, then label supporting and vascular tissues where they can be distinguished.",
            "Compare a herbaceous stem with a woody stem. Explain how turgor, cellulose walls and lignified tissues contribute differently to support.",
            "Design a controlled plant-response investigation for light, gravity, water or touch. State the independent variable, dependent variable, at least three controlled variables and the control arrangement.",
            "Compare one hydrostatic skeleton, one exoskeleton and one endoskeleton. Give an organism example and explain one advantage and one limitation of each. On a mammalian skeleton, identify the vertebral column, pectoral and pelvic girdles, and selected long bones.",
            "Examine a joint or movement model. Identify the joint type, permitted movement, relevant bones and the roles of muscle, tendon, ligament, cartilage and synovial fluid where applicable."
        )
    }
    var completedTaskIds by remember { mutableStateOf(emptySet<Int>()) }
    var submitted by remember { mutableStateOf(false) }
    val ready = supportMovementProjectChecklistComplete(completedTaskIds, notes, notesSaved)

    LaunchedEffect(notes, notesSaved, completedTaskIds) {
        submitted = false
        onVerified(false)
    }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                "SUPPORT AND MOVEMENT FIELD PORTFOLIO",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text("Project brief", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(
                "Prepare an evidence-based portfolio showing how plants and animals maintain support and produce movement. " +
                    "Use actual specimen observations, a clearly labelled drawing or a cited model observation. " +
                    "Do not present a predicted result as an observation."
            )
            Text("Required evidence", fontWeight = FontWeight.Bold)
            tasks.forEachIndexed { index, task ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = androidx.compose.ui.Alignment.Top
                ) {
                    Checkbox(
                        checked = index + 1 in completedTaskIds,
                        onCheckedChange = { checked ->
                            completedTaskIds = if (checked) completedTaskIds + (index + 1)
                            else completedTaskIds - (index + 1)
                        }
                    )
                    Text(task, modifier = Modifier.weight(1f))
                }
            }
            Text(
                "Your project notes must contain at least 150 characters and be saved using the lesson's Save notes on this device control before verification.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text("Assessment guide — 20 marks", fontWeight = FontWeight.Bold)
            Text(
                "Plant tissue identification and labelled evidence: 4 marks. " +
                    "Comparison of plant support mechanisms: 4 marks. " +
                    "Fair tropism investigation with variables and control: 4 marks. " +
                    "Comparison of skeleton types: 4 marks. " +
                    "Joint mechanics, interpretation and a stated limitation: 4 marks."
            )
            Button(
                onClick = {
                    submitted = true
                    onVerified(ready)
                },
                enabled = ready,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verify support and movement project")
            }
            if (submitted) {
                Text(
                    if (ready) "Project evidence checklist passed. Complete the topic-specific reasoning checks below."
                    else "Project not verified. Complete all five evidence tasks and save a sufficiently detailed project report.",
                    color = if (ready) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold
                )
            } else if (!notesSaved) {
                Text("Save your project notes before verification.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
