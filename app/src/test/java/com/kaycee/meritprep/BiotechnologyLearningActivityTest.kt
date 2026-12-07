package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiotechnologyLearningActivityTest {
    @Test
    fun fermentationRateUsesChangeInGasVolumeOverElapsedTime() {
        val result = calculateFermentationRate(5.0, 29.0, 20.0)
        assertEquals(24.0, result!!.gasProducedMl, 0.000001)
        assertEquals(1.2, result.rateMlPerMinute, 0.000001)
    }

    @Test
    fun biotechnologyProjectRequiresSpecificEntriesForEveryProjectComponent() {
        assertEquals(true,isBiotechnologyProjectReady("Food industry","Saccharomyces cerevisiae","Sugar solution","Anaerobic fermentation","Carbon dioxide and raised dough","Clean equipment and safe gas release"))
        assertEquals(false,isBiotechnologyProjectReady("Food","Yeast","Sugar","Fermentation","Bread","Clean"))
        assertEquals(false,isBiotechnologyProjectReady("Food industry","","Sugar solution","Anaerobic fermentation","Raised dough","Clean equipment and safe gas release"))
    }

    @Test
    fun biotechnologyIndustryProjectRubricTotalsTwentySixMarks() {
        assertEquals(26, biotechnologyIndustryProjectRubric.sumOf { it.second })
        assertTrue(biotechnologyIndustryProjectRubric.all { it.first.isNotBlank() && it.second > 0 })
    }

    @Test
    fun fermentationRateRejectsInvalidReadingsAndTime() {
        assertNull(calculateFermentationRate(-1.0, 10.0, 5.0))
        assertNull(calculateFermentationRate(10.0, 9.0, 5.0))
        assertNull(calculateFermentationRate(0.0, 10.0, 0.0))
        assertNull(calculateFermentationRate(0.0, Double.NaN, 5.0))
        assertNull(calculateFermentationRate(0.0, Double.POSITIVE_INFINITY, 5.0))
    }
}
