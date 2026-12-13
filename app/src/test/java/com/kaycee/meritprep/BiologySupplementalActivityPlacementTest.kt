package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologySupplementalActivityPlacementTest {
    @Test
    fun soilAndCoordinationSupplementalActivitiesAreVirtualLabOnly() {
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-soil"))
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-coordination"))
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-support"))
        assertTrue(biologySupplementalActivityTopicIds.contains("bio-coordination"))
        assertTrue(biologySupplementalActivityTopicIds.contains("bio-support"))
    }

    @Test
    fun reproductionFlowerExplorerIsReservedForTheVirtualLab() {
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-reproduction"))
    }

    @Test
    fun respirationFermentationInvestigationIsReservedForTheVirtualLab() {
        assertFalse(BiologySupplementalActivityPlacement.showInExamples("bio-respiration"))
        assertTrue(biologySupplementalActivityTopicIds.contains("bio-respiration"))
    }

    @Test
    fun otherSupplementalActivitiesRemainAvailableInExamples() {
        assertTrue(BiologySupplementalActivityPlacement.showInExamples("bio-nutrition"))
        assertTrue(BiologySupplementalActivityPlacement.showInExamples("bio-growth"))
    }
}
