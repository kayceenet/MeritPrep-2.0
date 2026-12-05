package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NutritionFoodTestLabTest {
    @Test
    fun eachFoodReagentDetectsItsTargetNutrient() {
        val cases = listOf(
            FoodTestReagent.IODINE to FoodTestSample("starch", containsStarch = true),
            FoodTestReagent.BIURET to FoodTestSample("protein", containsProtein = true),
            FoodTestReagent.BENEDICT to FoodTestSample("glucose", reducingSugarLevel = 2),
            FoodTestReagent.ETHANOL to FoodTestSample("oil", containsLipid = true)
        )
        cases.forEach { (reagent, sample) ->
            val result = FoodTestAnalysis.interpret(sample, reagent)
            assertTrue(reagent.label + " should detect its target", result.positive)
            assertTrue(result.observation.isNotBlank())
            assertTrue(result.inference.isNotBlank())
        }
    }

    @Test
    fun negativeResultsDoNotClaimNutrientPresence() {
        FoodTestReagent.values().forEach { reagent ->
            val result = FoodTestAnalysis.interpret(FoodTestSample("water"), reagent)
            assertFalse(reagent.label + " should be negative for water", result.positive)
            assertTrue(result.observation.isNotBlank())
            assertTrue(result.inference.contains("not detected", ignoreCase = true))
        }
    }

    @Test
    fun benedictsObservationReflectsTheTeachingModelConcentrationBands() {
        val low = FoodTestAnalysis.interpret(FoodTestSample("low", reducingSugarLevel = 1), FoodTestReagent.BENEDICT)
        val medium = FoodTestAnalysis.interpret(FoodTestSample("medium", reducingSugarLevel = 2), FoodTestReagent.BENEDICT)
        val high = FoodTestAnalysis.interpret(FoodTestSample("high", reducingSugarLevel = 3), FoodTestReagent.BENEDICT)
        assertEquals("Green precipitate", low.observation)
        assertEquals("Yellow to orange precipitate", medium.observation)
        assertEquals("Orange to brick-red precipitate", high.observation)
    }

    @Test
    fun mixedFoodSampleCanGiveDifferentResultsAcrossTests() {
        val milk = FoodTestAnalysis.samples.first { it.name == "Milk" }
        assertFalse(FoodTestAnalysis.interpret(milk, FoodTestReagent.IODINE).positive)
        assertTrue(FoodTestAnalysis.interpret(milk, FoodTestReagent.BIURET).positive)
        assertTrue(FoodTestAnalysis.interpret(milk, FoodTestReagent.BENEDICT).positive)
        assertTrue(FoodTestAnalysis.interpret(milk, FoodTestReagent.ETHANOL).positive)
    }

    @Test
    fun zeroAndNegativeSugarLevelsAreNotTreatedAsPositive() {
        listOf(-1, 0).forEach { level ->
            val result = FoodTestAnalysis.interpret(FoodTestSample("control", reducingSugarLevel = level), FoodTestReagent.BENEDICT)
            assertFalse(result.positive)
        }
    }
}
