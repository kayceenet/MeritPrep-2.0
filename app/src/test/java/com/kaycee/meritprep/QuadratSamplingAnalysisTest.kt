package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class QuadratSamplingAnalysisTest {
    @Test
    fun calculatesDensityAndFrequencyFromFiveQuadrats() {
        val result = QuadratSamplingAnalysis.summarise(
            counts = listOf(5, 4, 0, 6, 3),
            quadratAreaSquareMetres = 0.25
        )

        assertEquals(5, result.quadratsSampled)
        assertEquals(4, result.occupiedQuadrats)
        assertEquals(18, result.totalIndividuals)
        assertEquals(3.6, result.meanIndividualsPerQuadrat, 0.000001)
        assertEquals(14.4, result.estimatedDensityPerSquareMetre, 0.000001)
        assertEquals(80.0, result.frequencyPercent, 0.000001)
    }

    @Test
    fun emptyQuadratsContributeToAreaButNotFrequencyNumerator() {
        val result = QuadratSamplingAnalysis.summarise(listOf(0, 0, 0, 2), 1.0)

        assertEquals(4, result.quadratsSampled)
        assertEquals(1, result.occupiedQuadrats)
        assertEquals(25.0, result.frequencyPercent, 0.000001)
        assertEquals(0.5, result.estimatedDensityPerSquareMetre, 0.000001)
    }

    @Test
    fun zeroIndividualsProducesZeroDensityAndFrequency() {
        val result = QuadratSamplingAnalysis.summarise(listOf(0, 0, 0), 0.25)

        assertEquals(0.0, result.estimatedDensityPerSquareMetre, 0.000001)
        assertEquals(0.0, result.frequencyPercent, 0.000001)
    }

    @Test
    fun rejectsInvalidSamplingInputs() {
        assertThrows(IllegalArgumentException::class.java) {
            QuadratSamplingAnalysis.summarise(emptyList(), 0.25)
        }
        assertThrows(IllegalArgumentException::class.java) {
            QuadratSamplingAnalysis.summarise(listOf(2, -1), 0.25)
        }
        assertThrows(IllegalArgumentException::class.java) {
            QuadratSamplingAnalysis.summarise(listOf(2), 0.0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            QuadratSamplingAnalysis.summarise(listOf(2), Double.NaN)
        }
    }
}
