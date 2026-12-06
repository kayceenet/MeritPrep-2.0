package com.kaycee.meritprep

/**
 * Authored, option-specific misconception feedback for the twelve cell-division practice items.
 * Keys use the original option order in BiologyQuestionBank; the UI never assumes shuffled order.
 */
internal object CellDivisionQuestionFeedback {
    private val explanations: Map<String, Map<Int, String>> = mapOf(
        "bio-grow-011" to mapOf(
            0 to "DNA is copied during S phase; the chromosome does not disappear.",
            2 to "Replication doubles DNA amount rather than halving it.",
            3 to "Sister chromatids are copies of one chromosome, not a new homologous pair."
        ),
        "bio-grow-012" to mapOf(
            0 to "Chromosomes align at the equator before they move to the poles.",
            1 to "Bivalents form in prophase I of meiosis, not mitotic metaphase.",
            3 to "Crossing over occurs in prophase I of meiosis, not mitosis."
        ),
        "bio-grow-013" to mapOf(
            0 to "Four is half the diploid number; mitosis does not halve chromosome number.",
            1 to "Sixteen would incorrectly count replicated chromatids as separate chromosomes.",
            3 to "Two is not the chromosome number of either daughter cell in this example."
        ),
        "bio-grow-014" to mapOf(
            0 to "Centromeres do not divide in anaphase I; sister chromatids remain joined.",
            1 to "Cell membranes and cell walls are not the structures separated in this stage.",
            2 to "DNA strands do not separate as whole structures during anaphase I."
        ),
        "bio-grow-015" to mapOf(
            0 to "Sister chromatids do not separate in prophase I.",
            1 to "Metaphase I aligns homologous pairs; it does not separate sister chromatids.",
            2 to "In anaphase I, homologues separate while sister chromatids remain joined."
        ),
        "bio-grow-016" to mapOf(
            1 to "Crossing over is associated with paired homologues in prophase I, not mitotic metaphase.",
            2 to "Unrelated chromosomes do not normally exchange corresponding segments in cytokinesis.",
            3 to "Crossing over occurs during prophase I, before the meiotic divisions are completed."
        ),
        "bio-grow-017" to mapOf(
            1 to "DNA replication occurs before meiosis I, not during cytokinesis.",
            2 to "Sister-chromatid separation is not the basis of independent assortment.",
            3 to "Fertilisation combines gametes; independent assortment occurs earlier during meiosis."
        ),
        "bio-grow-018" to mapOf(
            0 to "There is no second DNA-replication phase between meiosis I and meiosis II.",
            1 to "DNA must replicate once before meiosis I so each chromosome has sister chromatids.",
            2 to "Replication occurs before meiosis I, not after meiosis II."
        ),
        "bio-grow-019" to mapOf(
            0 to "Forty-six is the normal diploid number in human body cells.",
            1 to "Ninety-two is not the normal chromosome number of a human gamete.",
            3 to "Forty-four omits the two sex chromosomes from the normal human haploid complement."
        ),
        "bio-grow-020" to mapOf(
            1 to "Mitosis copies a nucleus; it does not combine two haploid chromosome sets.",
            2 to "DNA replication duplicates DNA but does not restore the missing parental chromosome set.",
            3 to "Homologue separation reduces chromosome number during meiosis rather than restoring diploidy."
        ),
        "bio-grow-021" to mapOf(
            0 to "In humans, meiosis produces haploid gametes; mitosis maintains body-cell chromosome number.",
            2 to "Mitosis normally maintains, rather than halves, chromosome number.",
            3 to "Crossing over occurs in meiosis I, not as the principal role of mitosis."
        ),
        "bio-grow-022" to mapOf(
            0 to "Eight is the diploid number before meiosis, not the haploid number in each product.",
            2 to "Sixteen would double the original diploid number rather than halve it.",
            3 to "Two is not half of the stated diploid number of eight."
        )
    )

    fun explanation(questionId: String, optionIndex: Int): String =
        explanations[questionId]?.get(optionIndex)
            ?: error("Missing cell-division distractor explanation: $questionId option $optionIndex")

    fun hasCompleteCoverage(questionId: String, optionCount: Int, correctOptionIndex: Int): Boolean {
        val wrongOptions = (0 until optionCount).filter { it != correctOptionIndex }.toSet()
        return explanations[questionId]?.keys == wrongOptions &&
            explanations[questionId]?.values?.all { it.isNotBlank() } == true
    }
}
