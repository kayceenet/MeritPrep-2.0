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
    ),
    Triple(
        "Which statement correctly distinguishes placentation from fruit classification?",
        listOf(
            "Placentation describes ovule attachment; simple, aggregate and multiple describe fruit origin, while succulent describes texture.",
            "Placentation describes fruit texture, while succulence describes ovule attachment.",
            "Aggregate fruits develop from many flowers, while multiple fruits develop from several free carpels of one flower.",
            "A simple fruit is always dry, while a succulent fruit is always multiple."
        ),
        0
    ),
    Triple(
        "Which advice about medicine use during pregnancy is most appropriate?",
        listOf(
            "Stop every prescribed medicine as soon as pregnancy is suspected.",
            "Assume herbal products are safe because they are natural.",
            "Discuss medicine risks and benefits with a qualified health professional before starting or changing treatment.",
            "Use over-the-counter medicines freely without checking or seeking advice."
        ),
        2
    )
)

internal fun reproductionProjectFeedback(questionIndex: Int, selectedOption: Int): String = when (questionIndex) {
    0 -> when (selectedOption) {
        0 -> "Correct. Emasculation removes the recipient flower's anthers before they shed pollen, reducing self-pollination so the chosen donor pollen can be used in the controlled cross."
        1 -> "Incorrect. The stigma receives compatible pollen; it does not produce ovules. Ovules are found inside the ovary, and emasculation is used to prevent unwanted self-pollen."
        2 -> "Incorrect. Removing anthers does not stop the ovary from developing. It reduces the chance of self-pollination before the selected pollen is applied."
        else -> "Incorrect. Meiosis occurs during formation of reproductive cells, not in a pollen tube. Emasculation removes anthers to prevent unwanted pollen from reaching the stigma."
    }
    1 -> when (selectedOption) {
        0 -> "Incorrect. Double fertilisation does not produce two zygotes. One male gamete fuses with the egg; the other fuses with the polar nuclei in the embryo sac."
        1 -> "Correct. One male gamete forms a diploid zygote with the egg, while the second forms the usually triploid primary endosperm nucleus with the polar nuclei."
        2 -> "Incorrect. The embryo develops from the diploid zygote, and the primary endosperm nucleus is usually triploid, not diploid."
        else -> "Incorrect. Pollen does not directly form a seed or fruit. The ovule develops into a seed and the ovary commonly develops into a fruit after fertilisation."
    }
    2 -> when (selectedOption) {
        0 -> "Correct. Cassava is commonly propagated using stem cuttings that retain viable nodes or buds capable of producing new shoots and roots."
        1 -> "Incorrect. Maize is normally propagated by seed, not by a leaf bulb. A bulb is a modified shoot such as onion, with a short stem and fleshy leaf bases."
        2 -> "Incorrect. A mango pollen grain is involved in sexual reproduction; it is not planting material for vegetative propagation. Grafting uses a scion and rootstock."
        else -> "Incorrect. Onion is propagated by a bulb, not by root hairs. Root hairs are absorptive extensions and do not form the onion bulb."
    }
    3 -> when (selectedOption) {
        0 -> "Incorrect. Hormonal implants prevent pregnancy through hormonal action but do not form a barrier against sexually transmitted pathogens."
        1 -> "Incorrect. A copper IUD is placed in the uterus and acts as contraception; it is not a physical barrier that blocks viruses during sexual contact."
        2 -> "Correct. Condoms reduce the risk of pregnancy and transmission of many sexually transmitted infections when used correctly and consistently, although they do not eliminate all risk."
        else -> "Incorrect. The calendar method estimates fertile days; it does not block infectious fluids or provide barrier protection against sexually transmitted infections."
    }
    4 -> when (selectedOption) {
        0 -> "Correct. Placentation is the arrangement of ovules within the ovary. Simple, aggregate and multiple describe fruit origin, while succulent describes a fleshy texture that can overlap with simple fruits."
        1 -> "Incorrect. Placentation is about ovule attachment inside the ovary, not fruit texture. Succulence describes the fleshy or juicy pericarp, not the arrangement of ovules."
        2 -> "Incorrect. The definitions are reversed. Aggregate fruits develop from several free carpels of one flower; multiple fruits develop from an inflorescence containing many flowers."
        else -> "Incorrect. A simple fruit develops from one ovary of one flower and may be fleshy or dry. Succulence describes texture and does not mean that a fruit is multiple."
    }
    5 -> when (selectedOption) {
        0 -> "Incorrect. Abruptly stopping prescribed treatment can also harm the pregnant person or fetus. A qualified health professional should review the medicine's risks and benefits before any change."
        1 -> "Incorrect. Herbal products contain biologically active substances and are not automatically safe in pregnancy. Their use should also be discussed with a qualified health professional."
        2 -> "Correct. Medicine risks depend on the substance, dose and stage of development. Obtain qualified advice before starting, stopping or changing treatment; do not stop prescribed medicine abruptly."
        else -> "Incorrect. Over-the-counter medicines can still have pregnancy-specific risks. Check with a qualified health professional rather than assuming that non-prescription status means safe use."
    }
    else -> "Review the project question and compare the selected option with the biological evidence and the relevant reproductive-health principle."
}

@Composable
internal fun ReproductionProjectBrief(
    notes: String,
    notesSaved: Boolean,
    onVerified: (Boolean) -> Unit
) {
    val tasks = remember {
        listOf(
            "Dissect a fresh, safe bisexual flower. Draw and label sepals, petals, anther, filament, stigma, style, ovary and ovules. Where a suitable specimen is available, section the ovary and identify its placentation pattern. Compare it with labelled diagrams of marginal, axile, parietal, free-central and basal placentation. Classify examples of simple, aggregate and multiple fruits, and explain that succulent describes texture and may overlap with a simple fruit. Separate actual observations from diagram-based evidence.",
            "Plan a controlled cross-pollination: identify recipient and donor plants, state when to emasculate, explain bagging, apply compatible donor pollen to a receptive stigma, then rebag and tag. Include a control and identify independent, dependent and controlled variables.",
            "Compare sexual reproduction with vegetative propagation. Explain the advantages and limitations of clonal multiplication and correctly match cassava stem cuttings, banana suckers, potato tubers, onion bulbs, ginger rhizomes and mango grafting.",
            "Sequence pollen germination, pollen-tube growth and double fertilisation. State the chromosome complement of the zygote (2n) and primary endosperm nucleus (3n), then explain how the ovule and ovary develop.",
            "Prepare a reproductive-health and maternal-care comparison. Compare condoms, hormonal methods, copper IUD and fertility-awareness methods for pregnancy and STI prevention. Explain the importance of folate before conception and in early pregnancy, balanced maternal nutrition and antenatal monitoring. Identify risks associated with alcohol, tobacco and unsupervised medicine use; explain why a pregnant person should seek qualified advice before starting or changing treatment and should not stop prescribed medicine abruptly."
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
            Text("Assessment guide — 20 marks: flower, ovary, placentation and fruit evidence (6); controlled pollination plan (4); propagation comparison (3); double fertilisation and seed/fruit development (4); contraception and maternal-health reasoning (3).", style = MaterialTheme.typography.bodySmall)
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
