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
        assertTrue(result.modes.isEmpty())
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
        assertTrue(result.modes.isEmpty())
    }


    @Test
    fun calculatesSingleAndMultipleModesAndReportsNoModeForUniqueValues() {
        val singleMode = summariseVariationMeasurements(listOf(12.0, 14.0, 14.0, 16.0, 19.0))
        assertNotNull(singleMode)
        assertEquals(listOf(14.0), singleMode!!.modes)
        val multipleModes = summariseVariationMeasurements(listOf(1.0, 1.0, 2.0, 2.0, 3.0))
        assertNotNull(multipleModes)
        assertEquals(listOf(1.0, 2.0), multipleModes!!.modes)
        val noMode = summariseVariationMeasurements(listOf(3.0, 1.0, 4.0, 2.0))
        assertNotNull(noMode)
        assertTrue(noMode!!.modes.isEmpty())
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
    fun buildsFrequencyDistributionForContinuousMeasurements() {
        val bins = buildVariationFrequencyDistribution(
            listOf(42.0, 45.0, 47.0, 48.0, 49.0, 50.0, 51.0, 53.0, 55.0, 58.0),
            5.0
        )

        assertNotNull(bins)
        assertEquals(listOf(1, 4, 3, 2), bins!!.map { it.frequency })
        assertEquals(40.0, bins.first().lowerBound, 0.000001)
        assertEquals(45.0, bins.first().upperBound, 0.000001)
        assertTrue(bins.last().upperBoundInclusive)
        assertTrue(bins.dropLast(1).all { !it.upperBoundInclusive })
    }

    @Test
    fun frequencyDistributionPlacesBoundaryValuesInTheNextClass() {
        val bins = buildVariationFrequencyDistribution(listOf(40.0, 45.0, 50.0), 5.0)

        assertNotNull(bins)
        assertEquals(listOf(1, 1, 1), bins!!.map { it.frequency })
        assertEquals(50.0, bins.last().lowerBound, 0.000001)
    }

    @Test
    fun frequencyDistributionRejectsInvalidWidthMeasurementsAndExcessiveClasses() {
        assertNull(buildVariationFrequencyDistribution(emptyList(), 5.0))
        assertNull(buildVariationFrequencyDistribution(listOf(1.0, 2.0), 0.0))
        assertNull(buildVariationFrequencyDistribution(listOf(1.0, 2.0), Double.NaN))
        assertNull(buildVariationFrequencyDistribution(listOf(1.0, -2.0), 1.0))
        assertNull(buildVariationFrequencyDistribution(listOf(1.0, Double.POSITIVE_INFINITY), 1.0))
        assertNull(buildVariationFrequencyDistribution(listOf(0.0, 100.0), 1.0))
    }

    @Test
    fun practicePresetsCoverSameAgePupilHeightAndWeight() {
        assertEquals(listOf("Pupil height", "Pupil weight"), variationMeasurementPracticePresets.map { it.name })
        assertEquals(listOf("cm", "kg"), variationMeasurementPracticePresets.map { it.unit })
        assertTrue(variationMeasurementPracticePresets.all { preset ->
            preset.values.size >= 10 && preset.values.all { it.isFinite() && it >= 0.0 } &&
                buildVariationFrequencyDistribution(preset.values, 5.0) != null
        })
        assertTrue(variationMeasurementPracticePresets.all { it.context.contains("same-age") })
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
