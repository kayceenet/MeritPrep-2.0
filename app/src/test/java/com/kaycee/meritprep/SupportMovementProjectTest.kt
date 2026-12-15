package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SupportMovementProjectTest {
    private val completeNotes = "Observed and compared plant support tissues, described the controls in a tropism investigation, and explained the structural advantages and limitations of the selected animal skeleton and joint model."

    @Test
    fun projectRequiresAllFiveEvidenceTasksAndSavedDetailedNotes() {
        val allTasks = setOf(1, 2, 3, 4, 5)
        assertTrue(supportMovementProjectChecklistComplete(allTasks, completeNotes, notesSaved = true))
        assertFalse(supportMovementProjectChecklistComplete(setOf(1, 2, 3, 4), completeNotes, notesSaved = true))
        assertFalse(supportMovementProjectChecklistComplete(allTasks, completeNotes, notesSaved = false))
        assertFalse(supportMovementProjectChecklistComplete(allTasks, "Too short", notesSaved = true))
    }

    @Test
    fun projectReasoningChecksAreTopicSpecificAndHaveValidAnswerIndexes() {
        val questions = supportMovementProjectVerificationQuestions()
        assertEquals(3, questions.size)
        assertTrue(questions.all { it.first.isNotBlank() && it.second.size == 4 && it.third in it.second.indices })
        assertEquals(1, questions[0].third)
        assertEquals(1, questions[1].third)
        assertEquals(2, questions[2].third)
    }
    @Test
    fun hydrostaticSkeletonModelDistinguishesCircularAndLongitudinalContraction() {
        val circular = HydrostaticSkeletonModel.assess(HydrostaticMuscleAction.CIRCULAR)
        assertTrue(circular.lengthResponse.contains("lengthens", ignoreCase = true))
        assertTrue(circular.diameterResponse.contains("narrower", ignoreCase = true))
        assertTrue(circular.explanation.contains("coelomic fluid", ignoreCase = true))
        assertTrue(circular.explanation.contains("setae", ignoreCase = true))

        val longitudinal = HydrostaticSkeletonModel.assess(HydrostaticMuscleAction.LONGITUDINAL)
        assertTrue(longitudinal.lengthResponse.contains("shortens", ignoreCase = true))
        assertTrue(longitudinal.diameterResponse.contains("wider", ignoreCase = true))
        assertTrue(longitudinal.explanation.contains("peristaltic", ignoreCase = true))
    }

}
