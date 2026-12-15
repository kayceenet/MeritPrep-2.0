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
    fun savedProjectDraftRestoresMeasurementsAndReport() {
        val body = """
            Initial temperature: 30.0 °C
            Still-air final temperature: 26.0 °C
            Airflow final temperature: 23.0 °C
            Duration: 5 minutes
            Still-air result: saved
            Airflow result: saved
            Report:
            The airflow condition cooled faster in the repeated trials.
        """.trimIndent()
        val draft = parseCoordinationHomeostasisProjectDraft(body)
        assertEquals("30.0", draft.initialTemperature)
        assertEquals("26.0", draft.stillAirFinalTemperature)
        assertEquals("23.0", draft.airflowFinalTemperature)
        assertEquals("5", draft.durationMinutes)
        assertTrue(draft.report.contains("cooled faster"))
        assertTrue(draft.hasSavedData)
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
