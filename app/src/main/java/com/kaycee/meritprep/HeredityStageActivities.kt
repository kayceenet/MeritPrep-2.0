package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class HeredityContextCase(
    val id: String,
    val outcomeId: String,
    val title: String,
    val setting: String,
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String
)

internal val heredityContextCases = listOf(
    HeredityContextCase(
        "heredity-context-o1", "o1", "Inherited and environmental variation",
        "A school compares maize plants grown from the same seed variety in two plots. One plot receives adequate water and nutrients; the other experiences prolonged water stress. Plant height differs, but the seed lot also contains inherited variation.",
        "Which conclusion is scientifically justified?",
        listOf(
            "Every height difference must be genetic because the plants came from seeds.",
            "The observed height may reflect both inherited differences and growing conditions; a controlled comparison is needed to separate their effects.",
            "Water stress changes the DNA in every plant's gametes, so the acquired height difference will be inherited."
        ), 1,
        "Phenotype can reflect genotype and environment. A controlled design using comparable genetic material, adequate replication and measured growing conditions helps investigate environmental effects. An acquired change in height is not automatically transmitted through gametes."
    ),
    HeredityContextCase(
        "heredity-context-o2", "o2", "Reading a DNA model",
        "A learner builds a short DNA model with one strand written 5′-A T G C C-3′. The model must show the complementary strand in the correct orientation.",
        "Which complementary strand is correct?",
        listOf(
            "3′-T A C G G-5′",
            "5′-T A C G G-3′",
            "3′-A T G C C-5′"
        ), 0,
        "A pairs with T and G pairs with C. The strands are antiparallel, so the complementary sequence is written 3′-T A C G G-5′ when the given strand is 5′-A T G C C-3′."
    ),
    HeredityContextCase(
        "heredity-context-o3", "o3", "Allele segregation during gamete formation",
        "A crop plant is heterozygous at two unlinked loci (AaBb). A breeding team records the gamete types expected when the plant undergoes meiosis, assuming independent assortment and no linkage.",
        "Which set of gamete types is expected?",
        listOf(
            "Aa and Bb",
            "AB, Ab, aB and ab",
            "AABB, AaBb and aabb"
        ), 1,
        "A gamete is haploid and carries one allele from each locus. Under independent assortment, AaBb can produce AB, Ab, aB and ab gametes in equal expected proportions. The assumption of unlinked loci matters."
    ),
    HeredityContextCase(
        "heredity-context-o4", "o4", "Random union at fertilisation",
        "Two parents produce genetically varied gametes. Several viable sperm could reach an ovum, but only one normally fertilises it. The class is asked to distinguish fertilisation from the events that formed the gametes.",
        "Which statement best describes the contribution of fertilisation to inherited variation?",
        listOf(
            "It creates crossing over between homologous chromosomes after the zygote forms.",
            "It randomly combines one haploid gamete from each parent, bringing their allele combinations together and restoring diploidy.",
            "It causes the two alleles at every gene locus to separate into different gametes."
        ), 1,
        "Meiosis produces haploid gametes and generates variation through segregation, independent assortment and crossing over. Random fertilisation combines one male and one female gamete and restores the diploid chromosome number."
    ),
    HeredityContextCase(
        "heredity-context-o5", "o5", "Interpreting offspring data",
        "A test cross is recorded as 31 tall and 29 short offspring. The proposed parental cross is Tt × tt, with tallness dominant under a simple complete-dominance model.",
        "Which interpretation is best supported?",
        listOf(
            "The result is close to the expected 1:1 ratio, but a finite sample does not prove the parental genotypes or model.",
            "The result proves that the tall parent is TT.",
            "The result disproves a Tt × tt cross because the counts are not exactly equal."
        ), 0,
        "Tt × tt predicts equal expected proportions of tall and short offspring. Observed counts vary by chance in finite samples. The data are consistent with the model but do not prove it; sample size, method and alternative explanations should be considered."
    ),
    HeredityContextCase(
        "heredity-context-o6", "o6", "Applying cross-breeding to crop improvement",
        "A maize breeding programme aims to combine drought tolerance from one locally adapted line with high grain yield from another line. The breeder plans to assess offspring over more than one season.",
        "Why should the breeder assess later generations and use replicated trials?",
        listOf(
            "A single F1 plant guarantees that both traits will remain fixed in every descendant.",
            "Later generations can reveal segregation and useful combinations; replicated trials help distinguish inherited performance from environmental effects.",
            "Crossing two lines removes all environmental effects from the offspring."
        ), 1,
        "Cross-breeding combines parental alleles, but offspring may segregate in later generations. Selection and replicated multi-season or multi-location trials help assess whether target traits are heritable and stable under different growing conditions."
    ),
    HeredityContextCase(
        "heredity-context-o7", "o7", "Inbreeding and outbreeding decisions",
        "A small livestock flock has been bred within a limited group for several generations. The farmer is concerned about fertility and inherited disorders but also wants to preserve locally adapted traits.",
        "Which advice best reflects the genetic trade-offs?",
        listOf(
            "Inbreeding always creates harmful alleles, so every related mating produces affected offspring.",
            "Inbreeding can increase homozygosity and expose existing recessive alleles; planned outbreeding may increase variation but should consider adaptation and the introduced traits.",
            "Outbreeding guarantees hybrid vigour and cannot introduce undesirable characteristics."
        ), 1,
        "Inbreeding changes the probability that alleles become homozygous; it does not create a harmful allele simply because parents are related. Outbreeding may increase heterozygosity, but its outcome depends on the populations and traits involved."
    ),
    HeredityContextCase(
        "heredity-context-o8-gmo", "o8", "GMO biosafety evidence",
        "A proposed insect-resistant maize variety is being considered for a region where compatible wild or cultivated relatives may occur. Reviewers have incomplete information about pollen movement and non-target organisms.",
        "What is the most defensible next step?",
        listOf(
            "Declare the crop safe because the intended trait targets an insect pest.",
            "Reject every genetically modified crop because all inserted genes have identical effects.",
            "Assess the specific trait, receiving environment, plausible gene-flow routes and relevant non-target evidence before deciding on proportionate controls and monitoring."
        ), 2,
        "Biosafety is case-specific. The crop, inserted trait, exposure, receiving environment and management determine which evidence is relevant. Missing evidence is an uncertainty to investigate, not proof of safety or harm."
    ),
    HeredityContextCase(
        "heredity-context-o8-therapy", "o8", "Somatic and germline gene therapy",
        "A research report describes two proposals: one targets selected blood-forming cells in a patient; the other would alter cells that contribute genetic material to future offspring.",
        "Which distinction is correct?",
        listOf(
            "A somatic intervention is intended to affect the treated patient and is not intended to be inherited; a germline change may be passed to descendants.",
            "Both interventions are necessarily inherited by every child of the patient.",
            "Neither intervention raises questions about delivery, unintended effects or long-term follow-up."
        ), 0,
        "Somatic gene therapy targets non-reproductive cells and is not intended to alter descendants. Germline changes can be inherited. Both raise evidence, safety, consent and governance questions; this classroom distinction is not clinical advice."
    ),
    HeredityContextCase(
        "heredity-context-o9", "o9", "Applying heredity in counselling",
        "Two prospective parents report confirmed HbAS haemoglobin-genotype results. They also have separate ABO and Rh(D) blood-group reports. They ask what the results mean for an educational inheritance exercise.",
        "Which explanation is accurate?",
        listOf(
            "ABO group O means a person must have HbSS.",
            "In the simplified HbA/HbS model, HbAS × HbAS gives 25% expected HbSS per conception; ABO/Rh(D) typing is separate and does not determine haemoglobin genotype.",
            "A 25% probability means exactly one in every four children in that family must have HbSS."
        ), 1,
        "The simplified HbA/HbS cross gives 25% AA, 50% AS and 25% SS per conception. Each conception is a separate event, so the ratio is not a guarantee for a four-child family. ABO/Rh(D) typing and haemoglobin-genotype testing answer different questions; qualified counselling and clinical testing are required for real decisions."
    ),
    HeredityContextCase(
        "heredity-context-o10", "o10", "Recombinant medical products",
        "A biotechnology company uses an engineered microorganism to produce a human protein medicine. The production organism is grown in a controlled vessel, and the final medicine is purified before release.",
        "Which statement best explains why purification and batch testing remain necessary?",
        listOf(
            "The production microorganism itself is the medicine and should be administered alive.",
            "Recombinant production removes all possible impurities and makes testing unnecessary.",
            "The required protein must be recovered and purified; identity, potency, purity and other product-specific quality attributes must be checked."
        ), 2,
        "Recombinant DNA enables a host to express a selected product, but the final medicine is the recovered and purified protein, not necessarily the living production organism. Product quality and safety require appropriate testing and regulatory controls."
    ),
    HeredityContextCase(
        "heredity-context-o11", "o11", "Recognising an X-linked pattern",
        "In a simplified pedigree, an unaffected mother is a confirmed carrier of an X-linked recessive allele and the father is unaffected. A son is affected. The family asks why father-to-son transmission is not expected in this model.",
        "Which explanation is correct?",
        listOf(
            "A son receives his X chromosome from his father and his Y chromosome from his mother.",
            "A son receives the Y chromosome from his father and the X chromosome from his mother; an affected son may therefore inherit the recessive allele from a carrier mother.",
            "The father passes his X chromosome to every son."
        ), 1,
        "In the common XX/XY model, a son receives a Y chromosome from his father and an X chromosome from his mother. An X-linked recessive allele in the maternal X can be expressed in a son who has only one X chromosome. The pedigree pattern supports but does not by itself prove a diagnosis."
    )
)

@Composable
internal fun JambBiologyHeredityExamplesStage() {
    val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Worked examples across the D2 lesson", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("These are the worked applications attached to the lesson's teaching points. Use them after studying the concept, then explain each step in your own words.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        objectives.forEachIndexed { objectiveIndex, objective ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("LESSON OBJECTIVE " + (objectiveIndex + 1), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Text(objective.objective, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    objective.points.forEachIndexed { pointIndex, point ->
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Text(point.heading, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(point.example, style = MaterialTheme.typography.bodyLarge)
                            Text("Examination focus: " + point.examFocus, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (pointIndex < objective.points.lastIndex) androidx.compose.material3.HorizontalDivider()
                    }
                }
            }
        }
    }
}

@Composable
internal fun HeredityContextCaseStage() {
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }
    val revealedCases = remember { mutableStateMapOf<String, Boolean>() }
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Heredity in real decisions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Work through each case. Select the conclusion supported by the stated evidence, then check the reasoning. The cases are educational models, not medical or agricultural professional advice.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        heredityContextCases.forEachIndexed { index, scenario ->
            val selected = selectedAnswers[scenario.id] ?: -1
            val revealed = revealedCases[scenario.id] == true
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("CASE " + (index + 1) + " · JAMB D2 " + scenario.outcomeId.uppercase(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    Text(scenario.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Text(scenario.setting, style = MaterialTheme.typography.bodyLarge)
                    Text(scenario.question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    scenario.options.forEachIndexed { optionIndex, option ->
                        OutlinedButton(
                            onClick = { if (!revealed) selectedAnswers[scenario.id] = optionIndex },
                            enabled = !revealed,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(('A' + optionIndex).toString() + ". " + option, modifier = Modifier.fillMaxWidth())
                        }
                    }
                    if (revealed) {
                        Text(if (selected == scenario.answer) "Reasoning supported" else "Review the evidence", color = if (selected == scenario.answer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
                        Text("Best answer: " + ('A' + scenario.answer) + ". " + scenario.options[scenario.answer], fontWeight = FontWeight.SemiBold)
                        Text(scenario.explanation, style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(onClick = { selectedAnswers.remove(scenario.id); revealedCases.remove(scenario.id) }, modifier = Modifier.fillMaxWidth()) {
                            Text("Retry case")
                        }
                    } else {
                        androidx.compose.material3.Button(
                            onClick = { revealedCases[scenario.id] = true },
                            enabled = selected >= 0,
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Check case reasoning") }
                    }
                }
            }
        }
    }
}
