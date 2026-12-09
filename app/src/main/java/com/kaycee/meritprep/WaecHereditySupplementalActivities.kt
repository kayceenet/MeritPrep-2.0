package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class RootTipMitoticIndexSummary(
    val totalCells: Int,
    val dividingCells: Int,
    val mitoticIndexPercentage: Double
)

/** Calculates mitotic index from observed cells in interphase and the four mitotic stages. */
internal fun summariseRootTipMitoticIndex(
    interphase: String,
    prophase: String,
    metaphase: String,
    anaphase: String,
    telophase: String
): RootTipMitoticIndexSummary? {
    val counts = listOf(interphase, prophase, metaphase, anaphase, telophase)
        .map { it.trim().toIntOrNull() ?: return null }
    if (counts.any { it < 0 }) return null
    val total = counts.sum()
    if (total <= 0) return null
    val dividing = counts.drop(1).sum()
    return RootTipMitoticIndexSummary(total, dividing, dividing.toDouble() / total * 100.0)
}

internal data class LinkageFrequencySummary(
    val parentalCount: Int,
    val recombinantCount: Int,
    val total: Int,
    val frequencyPercent: Double,
    val interpretation: String
)

/** Calculates the observed recombinant fraction from two mutually exclusive offspring classes. */
internal fun summariseLinkageFrequency(
    parentalCount: String,
    recombinantCount: String
): LinkageFrequencySummary? {
    val parental = parentalCount.trim().toIntOrNull() ?: return null
    val recombinant = recombinantCount.trim().toIntOrNull() ?: return null
    if (parental < 0 || recombinant < 0) return null
    val total = parental + recombinant
    if (total <= 0) return null
    val frequency = recombinant.toDouble() / total * 100.0
    val interpretation = when {
        frequency > 50.0 ->
            "The observed value is above 50%. Recheck the parental/recombinant classification and the data: recombination frequency is not interpreted above 50% in this two-locus model."
        frequency >= 45.0 ->
            "The value is close to 50%, which is consistent with independent assortment or loci so far apart that they behave as unlinked. This result alone does not establish their physical positions."
        else ->
            "The value is below 50%, consistent with linkage. Under the simple model, lower recombination frequency generally indicates loci that are closer together. Sample size and accurate phenotype classification matter."
    }
    return LinkageFrequencySummary(parental, recombinant, total, frequency, interpretation)
}

@Composable
internal fun WaecHereditySupplementalActivity() {
    var selected by remember { mutableStateOf("Mendelian crosses") }
    Card(Modifier.fillMaxWidth()) {
        Column(
            Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text("WAEC Biology: heredity theory and practical", fontWeight = FontWeight.Bold)
            Text("A focused WAEC extension for Mendel's experiments, dihybrid crosses, linkage and chromosome observation. These are original teaching exercises, not reproduced past-paper questions.")
            Row(
                Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("Mendelian crosses", "Linkage extension", "Root-tip practical").forEach { tab ->
                    FilterChip(selected == tab, { selected = tab }, { Text(tab) })
                }
            }
            HorizontalDivider()
            when (selected) {
                "Mendelian crosses" -> WaecMendelianCrossExercise()
                "Linkage extension" -> WaecLinkageFrequencyExercise()
                else -> WaecRootTipChromosomePractical()
            }
        }
    }
}

@Composable
private fun WaecMendelianCrossExercise() {
    var cross by remember { mutableStateOf("Monohybrid F2") }
    val explanation = when (cross) {
        "Dihybrid F2" -> "AaBb × AaBb. If the loci assort independently and complete dominance applies at both loci, each parent forms AB, Ab, aB and ab gametes in equal expected proportions. The expected F2 phenotype ratio is 9:3:3:1."
        "Test cross" -> "Cross an individual with a dominant phenotype but unknown genotype with a homozygous recessive tester (aa). An AA parent gives all dominant-phenotype offspring in the simple model; an Aa parent gives an expected 1:1 dominant-to-recessive ratio."
        "Back cross" -> "A back cross mates an F1 hybrid with either parental genotype. A test cross is a particular back cross in which the tester is homozygous recessive."
        else -> "Aa × Aa gives AA, Aa, Aa and aa. The expected genotype ratio is 1:2:1. Under complete dominance, the expected phenotype ratio is 3 dominant:1 recessive."
    }
    Text("Select the inheritance problem", fontWeight = FontWeight.SemiBold)
    listOf("Monohybrid F2", "Dihybrid F2", "Test cross", "Back cross").forEach {
        FilterChip(cross == it, { cross = it }, { Text(it) })
    }
    Text(explanation)
    Text("WAEC response checklist", fontWeight = FontWeight.SemiBold)
    Text("1. State the parental genotypes and the phenotype being followed. 2. Write the gametes from each parent. 3. Complete the cross accurately. 4. Give genotype and phenotype ratios separately. 5. State assumptions such as complete dominance and independent assortment.")
    Text("Exam-scope caution: the accessible older harmonised WAEC syllabus copy says computation of genetic probability is not required. Concentrate on Mendel's experiments, the crosses, segregation and interpretation of ratios. Do not treat probability calculations in external materials as a confirmed WAEC requirement.")
    Text("Marking guide — 8 marks: parental genotypes (1); correct gametes (2); completed cross (2); genotype ratio (1); phenotype ratio (1); assumptions or interpretation (1).")
}

@Composable
private fun WaecLinkageFrequencyExercise() {
    var parental by remember { mutableStateOf("84") }
    var recombinant by remember { mutableStateOf("16") }
    val result = remember(parental, recombinant) {
        summariseLinkageFrequency(parental, recombinant)
    }
    Text("Optional linkage-data extension — not a confirmed WAEC calculation requirement", fontWeight = FontWeight.SemiBold)
    Text("The accessible older harmonised WAEC syllabus copy asks candidates to explain linkage, sex determination and sex-linked characters; it does not specify recombination-frequency calculations. This interactive calculator is enrichment for interpreting genetic data, not a claimed WAEC examinable calculation. A test cross can produce parental and recombinant classes; enter their combined counts to explore the relationship.")
    OutlinedTextField(
        value = parental,
        onValueChange = { parental = it },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Parental offspring count") },
        singleLine = true
    )
    OutlinedTextField(
        value = recombinant,
        onValueChange = { recombinant = it },
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Recombinant offspring count") },
        singleLine = true
    )
    if (result == null) {
        Text("Enter non-negative whole-number counts with a combined total greater than zero.")
    } else {
        Text("Total offspring: ${result.total}")
        Text(
            "Recombination frequency = (${result.recombinantCount} ÷ ${result.total}) × 100 = ${"%.1f".format(result.frequencyPercent)}%",
            fontWeight = FontWeight.Bold
        )
        Text(result.interpretation)
    }
    Text("WAEC response checklist", fontWeight = FontWeight.SemiBold)
    Text("Identify the recombinant phenotypes before counting. Add all parental classes and all recombinant classes separately. Show the formula, substitute the values, include the percentage sign, then explain what the result suggests about linkage.")
    Text("Remember: linked genes may still be separated by crossing over. A recombination frequency near 50% behaves like independent assortment; it does not mean that crossing over occurs in every meiosis. Treat this numerical model as optional enrichment unless a current official syllabus or teacher specifically requires it.")
}

@Composable
private fun WaecRootTipChromosomePractical() {
    var interphase by remember { mutableStateOf("40") }
    var prophase by remember { mutableStateOf("25") }
    var metaphase by remember { mutableStateOf("15") }
    var anaphase by remember { mutableStateOf("10") }
    var telophase by remember { mutableStateOf("10") }
    val result = remember(interphase, prophase, metaphase, anaphase, telophase) {
        summariseRootTipMitoticIndex(interphase, prophase, metaphase, anaphase, telophase)
    }
    Text("Onion root-tip chromosome observation", fontWeight = FontWeight.SemiBold)
    Text("Use a prepared, stained root-tip slide or the supplied simulated cell counts. The root apical meristem is suitable because many cells are actively dividing. Observation of chromosomes in prepared onion or lily root-tip slides is stated in the accessible harmonised WAEC syllabus copy; the mitotic-index calculation below is an optional data-analysis extension, not a confirmed required calculation.")
    Text("Enter the number of cells observed at each stage.")
    OutlinedTextField(interphase, { interphase = it }, Modifier.fillMaxWidth(), label = { Text("Interphase cells") }, singleLine = true)
    OutlinedTextField(prophase, { prophase = it }, Modifier.fillMaxWidth(), label = { Text("Prophase cells") }, singleLine = true)
    OutlinedTextField(metaphase, { metaphase = it }, Modifier.fillMaxWidth(), label = { Text("Metaphase cells") }, singleLine = true)
    OutlinedTextField(anaphase, { anaphase = it }, Modifier.fillMaxWidth(), label = { Text("Anaphase cells") }, singleLine = true)
    OutlinedTextField(telophase, { telophase = it }, Modifier.fillMaxWidth(), label = { Text("Telophase cells") }, singleLine = true)
    if (result == null) {
        Text("Enter non-negative whole-number counts. At least one cell must be recorded.")
    } else {
        Text("Total cells: ${result.totalCells}; cells in mitosis: ${result.dividingCells}")
        Text("Mitotic index = (dividing cells ÷ total cells) × 100 = ${"%.1f".format(result.mitoticIndexPercentage)}%", fontWeight = FontWeight.Bold)
    }
    Text("Practical method", fontWeight = FontWeight.SemiBold)
    Text("1. Identify the root apical meristem on the prepared slide. 2. Focus under low power, then use higher power as directed. 3. Locate cells with visible condensed chromosomes. 4. Identify mitotic stages from chromosome arrangement and movement. 5. Record a fixed number of cells in a results table. 6. Draw one representative cell and label only structures that are visible.")
    Text("Safety and accuracy: follow the teacher's instructions for prepared slides, stains and glassware. Do not infer structures that cannot be seen clearly. State the total number of cells counted when reporting the mitotic index.")
    Text("Marking guide — 6 marks: suitable meristem identified (1); safe slide observation method (1); accurate labelled drawing (2); correct count/calculation (1); valid conclusion from the data (1).")
}
