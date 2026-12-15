package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class SoilWaterMovementAnalysisTest {
    @Test
    fun calculatesRetainedWaterAndPercentageFromDrainageReading() {
        val result = SoilWaterMovementAnalysis.calculate(appliedWaterMl = 100, drainedWaterMl = 35)

        assertEquals(100, result.appliedWaterMl)
        assertEquals(35, result.drainedWaterMl)
        assertEquals(65, result.retainedWaterMl)
        assertEquals(65.0, result.retentionPercent, 0.000001)
    }

    @Test
    fun handlesNoDrainageAndCompleteDrainageBoundaries() {
        val noDrainage = SoilWaterMovementAnalysis.calculate(100, 0)
        val completeDrainage = SoilWaterMovementAnalysis.calculate(100, 100)

        assertEquals(100, noDrainage.retainedWaterMl)
        assertEquals(100.0, noDrainage.retentionPercent, 0.000001)
        assertEquals(0, completeDrainage.retainedWaterMl)
        assertEquals(0.0, completeDrainage.retentionPercent, 0.000001)
    }

    @Test
    fun rejectsImpossibleOrUndefinedMeasurements() {
        assertThrows(IllegalArgumentException::class.java) {
            SoilWaterMovementAnalysis.calculate(0, 0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoilWaterMovementAnalysis.calculate(100, -1)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoilWaterMovementAnalysis.calculate(100, 101)
        }
    }

    @Test
    fun calculatesWaterContentAirFilledPoresAndOrganicMatterEstimate() {
        assertEquals(21.95121951219512, SoilCompositionAnalysis.gravimetricWaterContentPercent(100.0, 82.0), 0.000001)
        assertEquals(34.0, SoilCompositionAnalysis.airFilledPoreVolumeEstimateMl(100.0, 34.0), 0.000001)
        assertEquals(5.0, SoilCompositionAnalysis.lossOnIgnitionOrganicMatterPercent(100.0, 95.0), 0.000001)
    }

    @Test
    fun rejectsInvalidSoilCompositionMeasurements() {
        assertThrows(IllegalArgumentException::class.java) {
            SoilCompositionAnalysis.gravimetricWaterContentPercent(80.0, 100.0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoilCompositionAnalysis.gravimetricWaterContentPercent(100.0, 0.0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoilCompositionAnalysis.airFilledPoreVolumeEstimateMl(100.0, 101.0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            SoilCompositionAnalysis.lossOnIgnitionOrganicMatterPercent(100.0, 101.0)
        }
    }

}
