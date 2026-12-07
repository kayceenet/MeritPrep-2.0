package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CoordinationHomeostasisProjectTest {
    @Test
    fun coolingMetricsCalculateTemperatureDropAndMeanRate() {
        val result = calculateEvaporativeCoolingMetrics(30.0, 25.0, 5.0)
        requireNotNull(result)
        assertEquals(5.0, result.temperatureDropC, 0.0001)
        assertEquals(1.0, result.meanCoolingRateCPerMinute, 0.0001)
    }

    @Test
    fun invalidDurationAndNonFiniteMeasurementsAreRejected() {
        assertNull(calculateEvaporativeCoolingMetrics(30.0, 25.0, 0.0))
        assertNull(calculateEvaporativeCoolingMetrics(30.0, 25.0, -2.0))
        assertNull(calculateEvaporativeCoolingMetrics(Double.NaN, 25.0, 5.0))
        assertNull(calculateEvaporativeCoolingMetrics(30.0, Double.POSITIVE_INFINITY, 5.0))
    }

    @Test
    fun projectRubricHasTwentyMarksAndCoversTheRequiredInvestigation() {
        assertEquals(20, CoordinationHomeostasisProjectSpec.totalMarks)
        assertEquals(7, CoordinationHomeostasisProjectSpec.rubric.size)
        val criteria = CoordinationHomeostasisProjectSpec.rubric.joinToString(" ") { it.first }.lowercase()
        assertTrue(criteria.contains("variables"))
        assertTrue(criteria.contains("observations"))
        assertTrue(criteria.contains("calculations"))
        assertTrue(criteria.contains("sweating"))
        assertTrue(criteria.contains("limitations"))
    }
}
