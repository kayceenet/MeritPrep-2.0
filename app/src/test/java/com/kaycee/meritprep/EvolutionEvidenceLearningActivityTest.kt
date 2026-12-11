package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class EvolutionEvidenceLearningActivityTest {
    @Test
    fun evidenceSynthesisProjectRubricTotalsTwentySixMarks() {
        assertEquals(26, evolutionEvidenceSynthesisProjectRubric.sumOf { it.second })
    }

    @Test
    fun stratigraphyAcceptsNumericallyConsistentUndisturbedLayers() {
        val result=reviewStratigraphy("120","80",true)
        assertNotNull(result)
        assertTrue(result!!.consistent)
        assertEquals(40.0,result.lowerLayerAge-result.upperLayerAge,0.0001)
    }

    @Test
    fun stratigraphyFlagsAnAgeOrderConflictInUndisturbedLayers() {
        val result=reviewStratigraphy("70","110",true)
        assertNotNull(result)
        assertFalse(result!!.consistent)
    }

    @Test
    fun disturbedSequenceDoesNotClaimSuperpositionEstablishesTheOrder() {
        val result=reviewStratigraphy("70","110",false)
        assertNotNull(result)
        assertTrue(result!!.consistent)
        assertTrue(result.interpretation.contains("disturbed"))
    }

    @Test
    fun stratigraphyRejectsMissingNonPositiveAndNonFiniteAges() {
        assertNull(reviewStratigraphy("","80",true))
        assertNull(reviewStratigraphy("0","80",true))
        assertNull(reviewStratigraphy("-2","80",true))
        assertNull(reviewStratigraphy("NaN","80",true))
        assertNull(reviewStratigraphy("Infinity","80",true))
    }

    @Test
    fun evidenceMatrixRequiresFiveCategoriesAndSpecificObservationInferenceAndLimitation() {
        val observations=List(5){"Specific observation from evidence type $it"}
        val inferences=List(5){"A reasoned evolutionary inference for category $it"}
        val limitations=List(5){"A scientific limitation or alternative for $it"}
        assertTrue(isEvolutionEvidenceProjectReady(observations,inferences,limitations))
        assertFalse(isEvolutionEvidenceProjectReady(observations,inferences.dropLast(1),limitations))
        assertFalse(isEvolutionEvidenceProjectReady(observations,inferences,limitations.toMutableList().also{it[2]="short"}))
    }
    @Test
    fun waecTheoryPracticeRequiresFourSubstantialWrittenResponses() {
        assertFalse(isEvolutionWaecTheoryAttemptReady(emptyList()))
        assertFalse(isEvolutionWaecTheoryAttemptReady(List(3) { "A sufficiently long response for this question." }))
        assertFalse(isEvolutionWaecTheoryAttemptReady(List(4) { "Too short" }))
        assertTrue(isEvolutionWaecTheoryAttemptReady(List(4) { "A complete written response with explanation and relevant biological detail." }))
    }

    @Test
    fun waecTheoryTasksHaveDistinctQuestionsAndMarkingGuides() {
        assertEquals(4, evolutionWaecTheoryTasks.size)
        assertEquals(27, evolutionWaecTheoryTasks.sumOf { it.marks })
        assertEquals(4, evolutionWaecTheoryTasks.map { it.heading }.distinct().size)
        assertTrue(evolutionWaecTheoryTasks.all { it.markingPoints.isNotEmpty() })
        assertTrue(evolutionWaecTheoryTasks.all { it.modelResponse.length >= 100 })
    }

}
