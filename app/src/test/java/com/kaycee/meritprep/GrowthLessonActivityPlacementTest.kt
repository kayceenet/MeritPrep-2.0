package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GrowthLessonActivityPlacementTest {
    @Test
    fun examplesAndVirtualLabActivitiesHaveDistinctPurposesAndNoDuplicateIds() {
        val examples = GrowthLessonActivityPlacement.examplesStageActivityIds
        val virtualLab = GrowthLessonActivityPlacement.virtualLabActivityIds

        assertEquals(
            setOf(
                "seed-germination-condition-model",
                "cell-division-overview",
                "cell-division-knowledge-check"
            ),
            examples
        )
        assertEquals(
            setOf(
                "growth-regions-microscopy",
                "cell-division-inquiry",
                "seed-germination-inquiry",
                "germination-type-comparison",
                "castor-seed-reserve-practical",
                "plant-tropism-inquiry",
                "secondary-growth-tissue-inquiry",
                "waec-seed-germination-practical"
            ),
            virtualLab
        )
        assertTrue(examples.intersect(virtualLab).isEmpty())
    }

    @Test
    fun growthInteractiveDispatcherIsNotRenderedAgainInExamples() {
        assertFalse(GrowthLessonActivityPlacement.showInteractiveDispatcherInExamples("bio-growth"))
        assertTrue(GrowthLessonActivityPlacement.showInteractiveDispatcherInExamples("bio-nutrition"))
    }
}
