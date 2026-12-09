package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WaecHereditySupplementalActivitiesTest {
    @Test
    fun recombinationFrequencyUsesRecombinantOffspringOverTotal() {
        val summary = summariseLinkageFrequency("84", "16")

        assertEquals(84, summary?.parentalCount)
        assertEquals(16, summary?.recombinantCount)
        assertEquals(100, summary?.total)
        assertEquals(16.0, summary?.frequencyPercent ?: 0.0, 0.001)
        assertTrue(summary?.interpretation?.contains("below 50%") == true)
    }

    @Test
    fun recombinationFrequencyNearFiftyIsExplainedAsUnlinkedOrFarApart() {
        val summary = summariseLinkageFrequency("50", "50")

        assertEquals(50.0, summary?.frequencyPercent ?: 0.0, 0.001)
        assertTrue(summary?.interpretation?.contains("close to 50%") == true)
    }

    @Test
    fun invalidLinkageCountsAreRejected() {
        assertNull(summariseLinkageFrequency("", "10"))
        assertNull(summariseLinkageFrequency("-1", "10"))
        assertNull(summariseLinkageFrequency("0", "0"))
    }

    @Test
    fun recombinationFrequencyFlagsImpossibleObservedValueAboveFiftyPercent() {
        val summary = summariseLinkageFrequency("20", "80")

        assertEquals(80.0, summary?.frequencyPercent ?: 0.0, 0.001)
        assertTrue(summary?.interpretation?.contains("above 50%") == true)
    }

    @Test
    fun rootTipPracticalUsesTheSharedMitoticIndexCalculation() {
        val summary = summariseRootTipMitoticIndex("40", "25", "15", "10", "10")

        assertEquals(100, summary?.totalCells)
        assertEquals(60, summary?.dividingCells)
        assertEquals(60.0, summary?.mitoticIndexPercentage ?: 0.0, 0.001)
    }

    @Test
    fun rootTipMitoticIndexRejectsNegativeOrEmptyCounts() {
        assertNull(summariseRootTipMitoticIndex("10", "-1", "2", "3", "4"))
        assertNull(summariseRootTipMitoticIndex("", "1", "2", "3", "4"))
        assertNull(summariseRootTipMitoticIndex("0", "0", "0", "0", "0"))
    }
}
