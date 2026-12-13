package com.kaycee.meritprep

/**
 * Authored, option-specific misconception feedback for the twelve cell-division practice items.
 * Keys use the original option order in BiologyQuestionBank; the UI never assumes shuffled order.
 */
internal object CellDivisionQuestionFeedback {
    private val explanations: Map<String, Map<Int, String>> = mapOf(
        "bio-grow-011" to mapOf(
            0 to "During S phase, DNA replication produces a second copy of each chromatid's DNA. The chromosome remains present as two sister chromatids joined at the centromere.",
            2 to "S phase doubles the DNA content of the cell; it does not halve the DNA amount. Chromosome number is still counted by centromeres at this stage.",
            3 to "Sister chromatids are near-identical copies made by DNA replication and remain joined at one centromere. Homologous chromosomes are the corresponding maternal and paternal chromosomes."
        ),
        "bio-grow-012" to mapOf(
            0 to "In mitotic metaphase, chromosomes first align individually at the equator with spindle fibres attached to their kinetochores; they move to opposite poles later, during anaphase.",
            1 to "Bivalents are paired homologous chromosomes formed during prophase I of meiosis. Mitotic metaphase aligns individual duplicated chromosomes and does not form bivalents.",
            3 to "Crossing over is the exchange of DNA between non-sister chromatids of homologous chromosomes during prophase I of meiosis; it is not a normal event of mitotic metaphase."
        ),
        "bio-grow-013" to mapOf(
            0 to "Four is the haploid number for this cell. Mitosis preserves the diploid chromosome number, so each daughter cell receives eight chromosomes when the parent has 2n = 8.",
            1 to "Sixteen is not the chromosome number in each daughter cell. Replication temporarily doubles DNA content, but mitosis distributes one copy of each chromosome to each daughter nucleus.",
            3 to "Two is far below the chromosome number expected. Mitosis preserves the parent's diploid number, so each daughter cell should contain eight chromosomes."
        ),
        "bio-grow-014" to mapOf(
            0 to "In anaphase I, homologous chromosomes separate and move to opposite poles. Their centromeres do not divide, so each chromosome still consists of two joined sister chromatids.",
            1 to "Anaphase I separates homologous chromosomes, not the cell membrane or a plant cell wall. Cytokinesis later divides the cytoplasm into daughter cells.",
            2 to "Anaphase I separates whole homologous chromosomes. The two DNA strands within each chromatid remain paired; sister chromatids separate only in anaphase II."
        ),
        "bio-grow-015" to mapOf(
            0 to "During prophase I, homologous chromosomes pair and crossing over may occur; sister chromatids remain attached at their centromeres until the second meiotic division.",
            1 to "At metaphase I, homologous chromosome pairs align at the equator. The homologues separate in anaphase I, while sister chromatids remain joined until anaphase II.",
            2 to "Anaphase I separates homologous chromosomes, not sister chromatids. Sister chromatids remain joined at their centromeres and are pulled apart during anaphase II."
        ),
        "bio-grow-016" to mapOf(
            1 to "Crossing over occurs when homologous chromosomes pair during prophase I; non-sister chromatids exchange corresponding segments at chiasmata, not during mitotic metaphase.",
            2 to "Crossing over is a meiotic exchange between non-sister chromatids of homologous chromosomes. Cytokinesis divides the cytoplasm and is not a stage of chromosome segment exchange.",
            3 to "Crossing over takes place during prophase I after homologous chromosomes pair. It increases genetic variation before the first meiotic division separates the homologues."
        ),
        "bio-grow-017" to mapOf(
            1 to "DNA replication occurs in the S phase before meiosis I. Cytokinesis divides the cytoplasm and does not duplicate the chromosomes or their DNA.",
            2 to "Independent assortment results from the random orientation of homologous pairs at metaphase I. Sister-chromatid separation occurs later and is not the source of this assortment.",
            3 to "Fertilisation combines two gametes after meiosis. Independent assortment occurs earlier, when each homologous pair orients randomly at metaphase I."
        ),
        "bio-grow-018" to mapOf(
            0 to "There is no second S phase between meiosis I and meiosis II. The chromosomes proceed to the second division without another round of DNA replication.",
            1 to "DNA replicates once before meiosis I, creating sister chromatids for each chromosome. A second replication before meiosis II would prevent the normal reduction in chromosome number.",
            2 to "The single premeiotic S phase occurs before meiosis I. After meiosis II, haploid products are formed; DNA replication does not occur as a normal step after that division."
        ),
        "bio-grow-019" to mapOf(
            0 to "Forty-six is the normal diploid chromosome number in most human body cells. Meiosis reduces this to 23 in each normal gamete.",
            1 to "Ninety-two is not the haploid number in a human gamete. It is twice the normal diploid count of 46 and would represent an abnormal chromosome complement.",
            3 to "Forty-four omits the sex chromosome from the normal haploid complement. A human gamete normally contains 22 autosomes plus one sex chromosome, making 23."
        ),
        "bio-grow-020" to mapOf(
            1 to "Mitosis separates replicated chromosomes into daughter nuclei and normally preserves ploidy. The fusion of two haploid nuclei during fertilisation restores diploidy.",
            2 to "DNA replication copies the chromosomes already present; it does not add a second parental chromosome set. Diploidy is restored when two haploid gamete nuclei fuse.",
            3 to "Separation of homologous chromosomes during meiosis I reduces chromosome number from diploid to haploid. Their fusion at fertilisation, not their separation, restores diploidy."
        ),
        "bio-grow-021" to mapOf(
            0 to "In humans, meiosis reduces chromosome number to produce haploid gametes. Mitosis is used for growth and repair and normally maintains the diploid number in body cells.",
            2 to "Mitosis normally preserves chromosome number in daughter cells. Reduction from diploid to haploid occurs through meiosis, not ordinary mitotic division.",
            3 to "Crossing over between non-sister chromatids occurs during prophase I of meiosis and creates new allele combinations; it is not a principal role of mitosis."
        ),
        "bio-grow-022" to mapOf(
            0 to "Eight is the starting diploid number (2n). Meiosis halves this number, so each normal product receives four chromosomes, one from each homologous pair.",
            2 to "Sixteen would be twice the starting diploid number. Meiosis reduces 2n = 8 to n = 4; it does not double the chromosome number.",
            3 to "Two is not half of eight. The haploid number is calculated as n = 2n ÷ 2, giving four chromosomes in each normal meiotic product."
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
