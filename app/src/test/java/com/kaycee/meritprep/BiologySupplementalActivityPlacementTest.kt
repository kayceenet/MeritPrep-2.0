package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologySupplementalActivityPlacementTest {
    @Test
    fun soilAndCoordinationSupplementalActivitiesAreVirtualLabOnly() {
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-soil"))
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-coordination"))
        assertTrue(biologySupplementalActivityTopicIds.contains("bio-coordination"))
    }

    @Test
    fun otherSupplementalActivitiesRemainAvailableInExamples() {
        assertTrue(BiologySupplementalActivityPlacement.showInExamples("bio-nutrition"))
        assertTrue(BiologySupplementalActivityPlacement.showInExamples("bio-growth"))
    }
}
