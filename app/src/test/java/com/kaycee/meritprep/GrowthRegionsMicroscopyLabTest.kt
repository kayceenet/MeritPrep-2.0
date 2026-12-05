package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GrowthRegionsMicroscopyLabTest {
    @Test
    fun rootAndShootModelsExposeDistinctOrderedGrowthRegions() {
        val root = GrowthRegionPracticalModel.regions("Root")
        val shoot = GrowthRegionPracticalModel.regions("Shoot")

        assertEquals(listOf("Root cap", "Cell division zone", "Elongation zone", "Differentiation / maturation zone"), root.map { it.name })
        assertEquals(listOf("Shoot apical meristem", "Elongation region", "Differentiation region"), shoot.map { it.name })
        assertTrue(root.all { it.position.isNotBlank() && it.activity.isNotBlank() && it.identifyingFeatures.isNotBlank() })
        assertTrue(shoot.all { it.position.isNotBlank() && it.activity.isNotBlank() && it.identifyingFeatures.isNotBlank() })
    }

    @Test
    fun measurementAnalysisRejectsMissingOrNonPositiveValues() {
        assertNull(GrowthRegionPracticalModel.meanPositive(listOf("10", "", "12")))
        assertNull(GrowthRegionPracticalModel.meanPositive(listOf("10", "0", "12")))
        assertNull(GrowthRegionPracticalModel.meanPositive(listOf("10", "-2", "12")))
        assertEquals(10.0, GrowthRegionPracticalModel.meanPositive(listOf("8", "10", "12"))!!, 0.0001)
    }

    @Test
    fun elongationRatioComparesStudentEnteredMeans() {
        assertEquals(2.0, GrowthRegionPracticalModel.elongationRatio(10.0, 20.0)!!, 0.0001)
        assertNull(GrowthRegionPracticalModel.elongationRatio(0.0, 20.0))
        assertNull(GrowthRegionPracticalModel.elongationRatio(null, 20.0))
    }
}
