package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WaecBiologySpecimenAssessmentTest {
    @Test
    fun timedPracticalContainsDistinctReproductionSpecimenStations() {
        val tasks = WaecBiologySpecimenAssessment.tasks.associateBy { it.id }
        assertEquals(setOf("butterfly", "cockroach", "bird-egg", "placenta", "flower", "fruit"), tasks.keys)
        assertTrue(tasks.getValue("butterfly").requiredLabels.containsAll(listOf("Egg", "Larva (caterpillar)", "Pupa (chrysalis)", "Adult")))
        assertTrue(tasks.getValue("cockroach").requiredLabels.containsAll(listOf("Ootheca (egg case)", "Nymph", "Adult")))
        assertTrue(tasks.getValue("cockroach").requiredLabels.none { it.contains("pupa", ignoreCase = true) })
        assertTrue(tasks.getValue("bird-egg").requiredLabels.containsAll(listOf("Albumen", "Yolk", "Germinal disc")))
        assertTrue(tasks.getValue("placenta").requiredLabels.containsAll(listOf("Umbilical arteries", "Umbilical vein", "Amnion")))
        assertTrue(tasks.values.all { it.instruction.isNotBlank() && it.interpretationPrompt.isNotBlank() })
    }

    @Test
    fun magnificationUsesImageSizeDividedByActualSizeAndRejectsInvalidMeasurements() {
        assertEquals(4.0, WaecBiologySpecimenAssessment.calculateMagnification(20.0, 5.0)!!, 0.0001)
        assertEquals(0.5, WaecBiologySpecimenAssessment.calculateMagnification(5.0, 10.0)!!, 0.0001)
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(0.0, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(5.0, 0.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(-1.0, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(Double.NaN, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(5.0, Double.POSITIVE_INFINITY))
    }

    @Test
    fun selfMarkingRubricHasUniqueCriteriaAndTransparentTenPointTotal() {
        val criteria = WaecBiologySpecimenAssessment.criteria
        assertEquals(criteria.size, criteria.map { it.id }.toSet().size)
        assertEquals(10, criteria.sumOf { it.points })
        assertEquals(10, WaecBiologySpecimenAssessment.maximumScore)
        assertTrue(criteria.first { it.id == "title" }.title.contains("magnification", ignoreCase = true))
        assertEquals(10, WaecBiologySpecimenAssessment.score(criteria.map { it.id }.toSet()))
        assertEquals(0, WaecBiologySpecimenAssessment.score(emptySet()))
    }

    @Test
    fun rubricScoreIgnoresUnknownCriteriaAndUsesClearPerformanceBands() {
        assertEquals(2, WaecBiologySpecimenAssessment.score(setOf("observed", "unknown")))
        assertEquals("Strong practical presentation", WaecBiologySpecimenAssessment.performanceBand(9))
        assertEquals("Good foundation; refine the missed criteria", WaecBiologySpecimenAssessment.performanceBand(7))
        assertEquals("Developing; revise drawing and labelling technique", WaecBiologySpecimenAssessment.performanceBand(5))
        assertEquals("Needs further practice before examination conditions", WaecBiologySpecimenAssessment.performanceBand(4))
    }

    @Test
    fun practiceTimerIsClearlyConfiguredAsMeritprepPracticeTime() {
        assertEquals(1_200, WaecBiologySpecimenAssessment.practiceDurationSeconds)
    }
}
