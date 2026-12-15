package com.kaycee.meritprep

enum class HaemoglobinGenotype(val notation: String, val gametes: List<String>) {
    AA("HbAA", listOf("A", "A")),
    AS("HbAS", listOf("A", "S")),
    SS("HbSS", listOf("S", "S"))
}

data class HaemoglobinOffspringOutcome(
    val genotype: String,
    val countOutOfFour: Int,
    val percentage: Double,
    val interpretation: String
)

data class HaemoglobinCrossResult(
    val parentOne: String,
    val parentTwo: String,
    val fourPossibleCombinations: List<String>,
    val outcomes: List<HaemoglobinOffspringOutcome>
)

/**
 * Introductory HbA/HbS inheritance model. It deliberately excludes HbC,
 * beta-thalassaemia alleles and other modifiers; it is not a clinical risk
 * calculator or a substitute for verified laboratory results and counselling.
 */
object HaemoglobinInheritanceSimulation {
    fun evaluate(
        parentOne: HaemoglobinGenotype,
        parentTwo: HaemoglobinGenotype
    ): HaemoglobinCrossResult {
        val combinations = parentOne.gametes.flatMap { first ->
            parentTwo.gametes.map { second -> canonicalGenotype(first + second) }
        }
        val interpretations = mapOf(
            "AA" to "HbAA: no HbS allele in this simplified model",
            "AS" to "HbAS: sickle-cell trait; not the same as HbSS disease",
            "SS" to "HbSS: sickle-cell disease"
        )
        val outcomes = listOf("AA", "AS", "SS").mapNotNull { genotype ->
            val count = combinations.count { it == genotype }
            if (count == 0) null else HaemoglobinOffspringOutcome(
                genotype = "Hb$genotype",
                countOutOfFour = count,
                percentage = count * 25.0,
                interpretation = interpretations.getValue(genotype)
            )
        }
        return HaemoglobinCrossResult(
            parentOne = parentOne.notation,
            parentTwo = parentTwo.notation,
            fourPossibleCombinations = combinations.map { "Hb$it" },
            outcomes = outcomes
        )
    }

    private fun canonicalGenotype(pair: String): String =
        if (pair == "SA") "AS" else pair
}
