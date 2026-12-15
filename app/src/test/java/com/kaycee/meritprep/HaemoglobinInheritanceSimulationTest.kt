package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HaemoglobinInheritanceSimulationTest {
    @Test
    fun carrierByCarrierCrossProducesOneTwoOneHbGenotypeRatio() {
        val result = HaemoglobinInheritanceSimulation.evaluate(
            HaemoglobinGenotype.AS,
            HaemoglobinGenotype.AS
        )
        assertEquals(listOf("HbAA", "HbAS", "HbAS", "HbSS"), result.fourPossibleCombinations)
        assertEquals(25.0, result.outcomes.single { it.genotype == "HbAA" }.percentage, 0.000001)
        assertEquals(50.0, result.outcomes.single { it.genotype == "HbAS" }.percentage, 0.000001)
        assertEquals(25.0, result.outcomes.single { it.genotype == "HbSS" }.percentage, 0.000001)
        assertTrue(result.outcomes.single { it.genotype == "HbAS" }.interpretation.contains("not the same as HbSS"))
    }

    @Test
    fun allParentCombinationsHaveFourOutcomesAndProbabilitiesSumToOneHundred() {
        HaemoglobinGenotype.values().forEach { first ->
            HaemoglobinGenotype.values().forEach { second ->
                val result = HaemoglobinInheritanceSimulation.evaluate(first, second)
                assertEquals(4, result.fourPossibleCombinations.size)
                assertEquals(100.0, result.outcomes.sumOf { it.percentage }, 0.000001)
            }
        }
    }

    @Test
    fun twoHbSSParentsCanOnlyProduceHbSSInThisModel() {
        val result = HaemoglobinInheritanceSimulation.evaluate(
            HaemoglobinGenotype.SS,
            HaemoglobinGenotype.SS
        )
        assertEquals(listOf("HbSS", "HbSS", "HbSS", "HbSS"), result.fourPossibleCombinations)
        assertEquals(100.0, result.outcomes.single().percentage, 0.000001)
    }
}
