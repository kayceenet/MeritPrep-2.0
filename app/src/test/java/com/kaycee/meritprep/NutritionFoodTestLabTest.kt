package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NutritionFoodTestLabTest {
    @Test
    fun knownSamplesGiveExpectedResultsForTheirTargetFoodTests() {
        val cases = listOf(
            FoodTestSample.STARCH to FoodTestType.IODINE,
            FoodTestSample.GLUCOSE to FoodTestType.BENEDICT,
            FoodTestSample.ALBUMEN to FoodTestType.BIURET,
            FoodTestSample.OIL to FoodTestType.EMULSION,
            FoodTestSample.MILK to FoodTestType.BENEDICT,
            FoodTestSample.MILK to FoodTestType.BIURET,
            FoodTestSample.MILK to FoodTestType.EMULSION
        )
        cases.forEach { (sample, test) ->
            val result = BiologyFoodTestEngine.evaluate(sample, test)
            assertTrue("${sample.label} should test positive with ${test.label}", result.positive)
            assertTrue(result.procedure.isNotBlank())
            assertTrue(result.observation.isNotBlank())
            assertTrue(result.inference.isNotBlank())
        }
    }

    @Test
    fun knownSamplesGiveNegativeResultsForNonTargetTests() {
        val cases = listOf(
            FoodTestSample.STARCH to FoodTestType.BENEDICT,
            FoodTestSample.STARCH to FoodTestType.BIURET,
            FoodTestSample.STARCH to FoodTestType.EMULSION,
            FoodTestSample.GLUCOSE to FoodTestType.IODINE,
            FoodTestSample.GLUCOSE to FoodTestType.BIURET,
            FoodTestSample.GLUCOSE to FoodTestType.EMULSION,
            FoodTestSample.ALBUMEN to FoodTestType.IODINE,
            FoodTestSample.ALBUMEN to FoodTestType.BENEDICT,
            FoodTestSample.ALBUMEN to FoodTestType.EMULSION,
            FoodTestSample.OIL to FoodTestType.IODINE,
            FoodTestSample.OIL to FoodTestType.BENEDICT,
            FoodTestSample.OIL to FoodTestType.BIURET
        )
        cases.forEach { (sample, test) ->
            val result = BiologyFoodTestEngine.evaluate(sample, test)
            assertFalse("${sample.label} should test negative with ${test.label}", result.positive)
            assertTrue(result.observation.isNotBlank())
        }
    }

    @Test
    fun milkDemonstratesThatOneFoodCanContainSeveralDetectableNutrients() {
        assertTrue(BiologyFoodTestEngine.evaluate(FoodTestSample.MILK, FoodTestType.BENEDICT).positive)
        assertTrue(BiologyFoodTestEngine.evaluate(FoodTestSample.MILK, FoodTestType.BIURET).positive)
        assertTrue(BiologyFoodTestEngine.evaluate(FoodTestSample.MILK, FoodTestType.EMULSION).positive)
        assertFalse(BiologyFoodTestEngine.evaluate(FoodTestSample.MILK, FoodTestType.IODINE).positive)
    }

    @Test
    fun positiveAndNegativeResultsUseDistinctObservationLanguage() {
        val positive = BiologyFoodTestEngine.evaluate(FoodTestSample.STARCH, FoodTestType.IODINE)
        val negative = BiologyFoodTestEngine.evaluate(FoodTestSample.GLUCOSE, FoodTestType.IODINE)
        assertTrue(positive.observation.contains("blue-black", ignoreCase = true))
        assertTrue(negative.observation.contains("remains yellow-brown", ignoreCase = true))
    }
}
