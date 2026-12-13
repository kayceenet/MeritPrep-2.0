package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class NaturalHabitatActivitiesTest {
    @Test
    fun quadratDensityUsesMeanCountAndTheActualSampledArea() {
        assertEquals(44.0, calculateMeanHabitatPlantDensity(listOf(12, 9, 15, 8, 11), 0.25), 0.0001)
        assertEquals(16.0, calculateMeanHabitatPlantDensity(listOf(3, 5, 2, 4, 6), 0.25), 0.0001)
        assertEquals(36.8, calculateMeanHabitatPlantDensity(listOf(7, 10, 8, 12, 9), 0.25), 0.0001)
    }

    @Test
    fun quadratDensityRejectsInvalidSamplingInputs() {
        listOf(
            { calculateMeanHabitatPlantDensity(emptyList(), 0.25) },
            { calculateMeanHabitatPlantDensity(listOf(2, -1, 4), 0.25) },
            { calculateMeanHabitatPlantDensity(listOf(2, 4), 0.0) }
        ).forEach { calculation ->
            var rejected = false
            try {
                calculation()
            } catch (_: IllegalArgumentException) {
                rejected = true
            }
            assertTrue("Invalid quadrat input should be rejected", rejected)
        }
    }

    @Test
    fun habitatLabProvidesReplicatedComparableDatasets() {
        assertEquals(3, habitatQuadratDatasets.size)
        assertTrue(habitatQuadratDatasets.all {
            it.counts.size == 5 && it.counts.all { count -> count >= 0 } && it.quadratAreaM2 == 0.25
        })
    }

    @Test
    fun fieldProjectVerificationTestsSamplingCalculationRawDataAndCautiousInference() {
        val questions = naturalHabitatProjectVerificationQuestions()
        assertEquals(4, questions.size)
        assertTrue(questions.all { it.first.isNotBlank() && it.second.size == 4 && it.third in 0..3 })
        assertTrue(questions[0].first.contains("random", ignoreCase = true))
        assertTrue(questions[1].first.contains("0.25"))
        assertTrue(questions[2].second[1].contains("replicate", ignoreCase = true))
        assertTrue(questions[3].second[2].contains("association", ignoreCase = true))
    }
}
