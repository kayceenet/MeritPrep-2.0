package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MarkReleaseRecaptureSimulationTest {
    @Test
    fun calculatesLincolnPetersenEstimateFromTwoSamples() {
        val estimate = estimatePopulationByMarkReleaseRecapture(
            markedInFirstSample = 40,
            totalInSecondSample = 50,
            markedRecaptured = 10
        )
        assertNotNull(estimate)
        assertEquals(200.0, estimate!!, 0.0001)
    }

    @Test
    fun estimateChangesInverselyWithNumberOfMarkedAnimalsRecaptured() {
        val fewerRecaptured = estimatePopulationByMarkReleaseRecapture(40, 50, 5)
        val moreRecaptured = estimatePopulationByMarkReleaseRecapture(40, 50, 10)
        assertEquals(400.0, fewerRecaptured!!, 0.0001)
        assertEquals(200.0, moreRecaptured!!, 0.0001)
    }

    @Test
    fun markReleaseRecaptureHasSpecificFourOptionConceptChecks() {
        assertEquals(2, markReleaseRecaptureConceptChecks.size)
        markReleaseRecaptureConceptChecks.forEach { question ->
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(markReleaseRecaptureConceptFeedback(0, 1).contains("smaller R"))
        assertTrue(markReleaseRecaptureConceptFeedback(1, 2).contains("immigration"))
        assertTrue(markReleaseRecaptureConceptFeedback(1, 0).contains("Visible marks"))
        assertTrue(markReleaseRecaptureConceptFeedback(0, 0).contains("quotient larger"))
        assertTrue(markReleaseRecaptureConceptFeedback(0, 2).contains("denominator"))
        assertTrue(markReleaseRecaptureConceptFeedback(0, 3).contains("positive"))
        assertTrue(markReleaseRecaptureConceptFeedback(1, 1).contains("mix back"))
        assertTrue(markReleaseRecaptureConceptFeedback(1, 3).contains("similar chance"))
        assertTrue(markReleaseRecaptureConceptFeedback(-1, 0).contains("Unknown"))
    }

    @Test
    fun rejectsZeroNegativeAndImpossibleSampleCounts() {
        assertNull(estimatePopulationByMarkReleaseRecapture(0, 50, 10))
        assertNull(estimatePopulationByMarkReleaseRecapture(40, 0, 10))
        assertNull(estimatePopulationByMarkReleaseRecapture(40, 50, 0))
        assertNull(estimatePopulationByMarkReleaseRecapture(-1, 50, 1))
        assertNull(estimatePopulationByMarkReleaseRecapture(40, 5, 6))
        assertNull(estimatePopulationByMarkReleaseRecapture(5, 50, 6))
    }
}
