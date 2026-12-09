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

internal data class HeredityWaecTheoryTask(
    val id: String,
    val prompt: String,
    val marks: Int,
    val markingPoints: List<String>
) {
    val totalAwardedMarks: Int get() = markingPoints.sumOf { point ->
        Regex("""\[(\d+) marks?\]""").find(point)?.groupValues?.get(1)?.toIntOrNull() ?: 0
    }
}

internal object HeredityWaecTheoryBank {
    val tasks = listOf(
        HeredityWaecTheoryTask(
            id = "heredity-waec-01",
            prompt = "Describe how Mendel could use true-breeding tall and dwarf pea plants to investigate inheritance. State the expected F1 and F2 results under complete dominance, including the genotype and phenotype ratios. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Select true-breeding parental plants with contrasting forms of the same character, such as tall and dwarf.",
                "[1 mark] Transfer pollen from one selected parent to the stigma of the other and prevent unwanted pollination.",
                "[1 mark] The F1 offspring are expected to show the dominant tall phenotype under complete dominance.",
                "[1 mark] The F1 plants are heterozygous (Tt) in the simple model.",
                "[1 mark] Allow F1 plants to self-pollinate to produce the F2 generation.",
                "[1 mark] Each Tt parent forms T and t gametes.",
                "[1 mark] The F2 genotype ratio is 1 TT : 2 Tt : 1 tt.",
                "[1 mark] The F2 phenotype ratio is 3 tall : 1 dwarf."
            )
        ),
        HeredityWaecTheoryTask(
            id = "heredity-waec-02",
            prompt = "Two pea plants heterozygous for two independently assorting genes (AaBb × AaBb) are crossed. List the gametes, state the assumptions and give the expected F2 phenotype ratio. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] Each parent can form AB, Ab, aB and ab gametes.",
                "[1 mark] The four gamete types are expected in equal proportions under the stated model.",
                "[1 mark] Independent assortment is assumed because the loci are unlinked or sufficiently far apart to behave as unlinked.",
                "[1 mark] Complete dominance is assumed at both loci.",
                "[1 mark] The cross combines the four gamete types from each parent.",
                "[1 mark] The two-dominant-character class is expected in nine parts.",
                "[1 mark] The two mixed phenotype classes are expected in three parts each.",
                "[1 mark] The double-recessive class is expected in one part: 9:3:3:1."
            )
        ),
        HeredityWaecTheoryTask(
            id = "heredity-waec-03",
            prompt = "A tall pea plant of unknown genotype is crossed with a dwarf plant (tt). The offspring include 48 tall and 52 dwarf plants. Name the type of cross, infer the likely genotype of the tall parent and explain why the observed numbers need not be exactly equal. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] This is a test cross because the dominant-phenotype plant is crossed with a homozygous recessive tester.",
                "[1 mark] The dwarf tester has genotype tt.",
                "[1 mark] A heterozygous tall parent (Tt) produces T and t gametes.",
                "[1 mark] Tt × tt gives an expected 1 tall : 1 dwarf phenotype ratio.",
                "[1 mark] The observed 48:52 result is close to the expected ratio and supports Tt.",
                "[1 mark] Finite samples show sampling variation, so an observed ratio need not match the expected ratio exactly."
            )
        ),
        HeredityWaecTheoryTask(
            id = "heredity-waec-04",
            prompt = "Explain genetic linkage. Describe how crossing over can produce recombinant offspring and why closely linked genes are more often inherited together than genes on different chromosomes. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] Linkage occurs when genes are located on the same chromosome.",
                "[1 mark] Alleles at linked loci may travel together into the same gamete.",
                "[1 mark] Closely spaced loci have a lower chance of a crossover occurring between them.",
                "[1 mark] Crossing over occurs between non-sister chromatids of homologous chromosomes during prophase I of meiosis.",
                "[1 mark] A crossover between linked loci can produce recombinant chromatids and recombinant offspring.",
                "[1 mark] Linkage reduces the expectation of independent assortment but does not mean recombination is impossible."
            )
        ),
        HeredityWaecTheoryTask(
            id = "heredity-waec-05",
            prompt = "In a simplified X-linked recessive model, a carrier mother (XᴴXʰ) and an unaffected father (XᴴY) have children. List the possible genotypes of daughters and sons. Explain why the father does not pass his X-linked allele directly to a son. (8 marks)",
            marks = 8,
            markingPoints = listOf(
                "[1 mark] The mother can form Xᴴ and Xʰ ova.",
                "[1 mark] The father can form Xᴴ-bearing sperm or Y-bearing sperm.",
                "[1 mark] A daughter receives the father's Xᴴ chromosome.",
                "[1 mark] Daughters may be XᴴXᴴ or XᴴXʰ in this cross.",
                "[1 mark] A son receives the father's Y chromosome.",
                "[1 mark] Sons may be XᴴY or XʰY depending on the maternal X chromosome.",
                "[1 mark] A son does not receive his father's X chromosome in the usual XX/XY model.",
                "[1 mark] The model is simplified and does not represent every sex-development pattern or every sex-associated condition."
            )
        ),
        HeredityWaecTheoryTask(
            id = "heredity-waec-06",
            prompt = "A prepared onion root-tip slide is supplied for chromosome observation. Explain why the root tip is suitable, outline how to examine the slide and state what should be included in a biological drawing and observation record. (6 marks)",
            marks = 6,
            markingPoints = listOf(
                "[1 mark] The root apical meristem contains many cells undergoing frequent mitosis.",
                "[1 mark] Use a prepared, stained slide and focus first under low power before moving to higher power as directed.",
                "[1 mark] Locate cells with visible condensed chromosomes and identify stages from chromosome arrangement and movement.",
                "[1 mark] Record observations systematically, including the number of cells examined and the stages identified.",
                "[1 mark] Draw one representative cell clearly and label only structures that are visible, such as the cell boundary and chromosomes.",
                "[1 mark] State the specimen, magnification where required and any limitation in what can be identified from the prepared slide."
            )
        )
    )
}

@Composable
fun HeredityWaecTheoryPractice() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("WAEC THEORY PRACTICE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text("Original structured-response tasks on Mendel's experiments, dihybrid inheritance, test crosses, linkage, sex-linked characters and chromosome observation. These are MeritPrep practice tasks, not reproduced past-paper questions.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text("Write and save your answer before revealing the marking guide. The guide is a learning aid, not an official WAEC marking scheme. Formal genetic-probability calculations are not presented as a WAEC requirement.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        HeredityWaecTheoryBank.tasks.forEachIndexed { index, task ->
            HeredityWaecTheoryTaskCard(task, index, database)
        }
    }
}

@Composable
private fun HeredityWaecTheoryTaskCard(
    task: HeredityWaecTheoryTask,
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
                placeholder = { Text("Write a structured response. Use correct biological terms and show each required cross or explanation.") }
            )
            Button(
                onClick = {
                    database.saveNote(noteId, "bio-heredity", "WAEC theory · ${task.id}", response)
                    saved = true
                },
                enabled = response.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save answer")
            }
            if (saved) {
                Text("Answer saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            }
            OutlinedButton(
                onClick = { revealed = !revealed },
                enabled = response.isNotBlank() && saved,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (revealed) "Hide marking guide" else "Reveal marking guide")
            }
            if (revealed) {
                Text("Marking guide", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                task.markingPoints.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
                Text("Award up to ${task.marks} marks. Accept scientifically correct equivalent wording; do not award the same point twice.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
