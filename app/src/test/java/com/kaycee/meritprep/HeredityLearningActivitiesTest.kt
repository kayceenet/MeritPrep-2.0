package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Test

class HeredityLearningActivitiesTest {
    @Test
    fun breedingSampleCalculatesObservedPercentage() {
        val result = summariseBreedingSample(observed = 18, total = 40)
        assertNotNull(result)
        assertEquals(18, result!!.observed)
        assertEquals(40, result.total)
        assertEquals(45.0, result.percentage, 0.000001)
    }

    @Test
    fun breedingSampleAcceptsZeroObservedTraitButRejectsInvalidCounts() {
        assertEquals(0.0, summariseBreedingSample(0, 12)!!.percentage, 0.000001)
        assertNull(summariseBreedingSample(1, 0))
        assertNull(summariseBreedingSample(-1, 10))
        assertNull(summariseBreedingSample(11, 10))
    }

    @Test
    fun dnaModelBuildsComplementaryStrandInTemplateOrder() {
        assertEquals("TACG", complementaryDnaStrand("ATGC"))
        assertEquals("TACG", complementaryDnaStrand("at gc"))
    }

    @Test
    fun dnaModelRejectsEmptyOrNonDnaCharacters() {
        assertNull(complementaryDnaStrand(""))
        assertNull(complementaryDnaStrand("ATGX"))
        assertNull(complementaryDnaStrand("123"))
    }
}
