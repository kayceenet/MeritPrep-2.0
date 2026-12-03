package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VariationLearningActivitiesTest {
    @Test
    fun summarisesOddSampleAndSortsMeasurements() {
        val result = summariseVariationMeasurements(listOf(9.0, 1.0, 5.0))

        assertNotNull(result)
        assertEquals(3, result!!.count)
        assertEquals(5.0, result.mean, 0.000001)
        assertEquals(5.0, result.median, 0.000001)
        assertEquals(1.0, result.minimum, 0.000001)
        assertEquals(9.0, result.maximum, 0.000001)
        assertEquals(8.0, result.range, 0.000001)
    }

    @Test
    fun summarisesEvenSampleUsingMiddlePairAverage() {
        val result = summariseVariationMeasurements(listOf(7.0, 1.0, 5.0, 3.0))

        assertNotNull(result)
        assertEquals(4, result!!.count)
        assertEquals(4.0, result.mean, 0.000001)
        assertEquals(4.0, result.median, 0.000001)
        assertEquals(1.0, result.minimum, 0.000001)
        assertEquals(7.0, result.maximum, 0.000001)
        assertEquals(6.0, result.range, 0.000001)
    }

    @Test
    fun rejectsEmptyAndInvalidMeasurements() {
        assertNull(summariseVariationMeasurements(emptyList()))
        assertNull(summariseVariationMeasurements(listOf(2.0, -0.1, 3.0)))
        assertNull(summariseVariationMeasurements(listOf(2.0, Double.NaN)))
        assertNull(summariseVariationMeasurements(listOf(2.0, Double.POSITIVE_INFINITY)))
        assertNull(summariseVariationMeasurements(listOf(Double.NEGATIVE_INFINITY)))
    }

    @Test
    fun finiteLargeMeasurementsDoNotOverflowMeanOrMedian() {
        val result = summariseVariationMeasurements(listOf(Double.MAX_VALUE, Double.MAX_VALUE))

        assertNotNull(result)
        assertTrue(result!!.mean.isFinite())
        assertTrue(result.median.isFinite())
        assertEquals(Double.MAX_VALUE, result.mean, 0.0)
        assertEquals(Double.MAX_VALUE, result.median, 0.0)
    }
}
