package com.kaycee.meritprep

enum class RhDGenotype(val notation: String, val gametes: List<String>) {
    HOMOZYGOUS_POSITIVE("DD", listOf("D", "D")),
    HETEROZYGOUS("Dd", listOf("D", "d")),
    NEGATIVE("dd", listOf("d", "d"))
}

data class RhDOffspringOutcome(
    val genotype: String,
    val countOutOfFour: Int,
    val percentage: Double,
    val phenotype: String
)

data class RhDCrossResult(
    val combinations: List<String>,
    val outcomes: List<RhDOffspringOutcome>
)

/** Introductory single-locus model for Rh(D) inheritance; not a clinical risk tool. */
object RhDInheritanceSimulation {
    fun evaluate(parentOne: RhDGenotype, parentTwo: RhDGenotype): RhDCrossResult {
        val combinations = parentOne.gametes.flatMap { first ->
            parentTwo.gametes.map { second ->
                if (first == "D" || second == "D") {
                    if (first == "D" && second == "D") "DD" else "Dd"
                } else "dd"
            }
        }
        val outcomes = listOf("DD", "Dd", "dd").mapNotNull { genotype ->
            val count = combinations.count { it == genotype }
            if (count == 0) null else RhDOffspringOutcome(
                genotype = genotype,
                countOutOfFour = count,
                percentage = count * 25.0,
                phenotype = if (genotype == "dd") "Rh(D)-negative" else "Rh(D)-positive"
            )
        }
        return RhDCrossResult(combinations, outcomes)
    }
}
