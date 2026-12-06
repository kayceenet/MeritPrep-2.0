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
}
