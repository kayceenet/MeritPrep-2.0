package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class RhDInheritanceSimulationTest {
    @Test
    fun heterozygousPositiveByNegativeCrossGivesHalfPositiveAndHalfNegative() {
        val result = RhDInheritanceSimulation.evaluate(RhDGenotype.HETEROZYGOUS, RhDGenotype.NEGATIVE)
        assertEquals(listOf("Dd", "Dd", "dd", "dd"), result.combinations)
        assertEquals(50.0, result.outcomes.single { it.genotype == "Dd" }.percentage, 0.000001)
        assertEquals(50.0, result.outcomes.single { it.genotype == "dd" }.percentage, 0.000001)
    }

    @Test
    fun twoNegativeParentsCanOnlyProduceNegativeOffspringInThisModel() {
        val result = RhDInheritanceSimulation.evaluate(RhDGenotype.NEGATIVE, RhDGenotype.NEGATIVE)
        assertEquals(listOf("dd", "dd", "dd", "dd"), result.combinations)
        assertEquals("Rh(D)-negative", result.outcomes.single().phenotype)
        assertEquals(100.0, result.outcomes.single().percentage, 0.000001)
    }

    @Test
    fun everyParentalCombinationHasFourOutcomesAndProbabilitiesTotalOneHundred() {
        RhDGenotype.values().forEach { first ->
            RhDGenotype.values().forEach { second ->
                val result = RhDInheritanceSimulation.evaluate(first, second)
                assertEquals(4, result.combinations.size)
                assertEquals(100.0, result.outcomes.sumOf { it.percentage }, 0.000001)
                assertTrue(result.outcomes.all { it.countOutOfFour > 0 })
            }
        }
    }
}
