package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReproductionProjectTest {
    private val notes = "Flower and ovary specimen drawing completed; placentation and fruit types compared; controlled pollination variables explained; vegetative propagation compared; double fertilisation, maternal nutrition and medicine safety recorded."

    @Test
    fun portfolioRequiresAllFiveEvidenceTasksAndSavedDetailedNotes() {
        val all = setOf(1, 2, 3, 4, 5)
        assertTrue(reproductionProjectChecklistComplete(all, notes, true))
        assertFalse(reproductionProjectChecklistComplete(setOf(1, 2, 3, 4), notes, true))
        assertFalse(reproductionProjectChecklistComplete(all, notes, false))
        assertFalse(reproductionProjectChecklistComplete(all, "Short note", true))
    }

    @Test
    fun projectReasoningChecksCoverPollinationFertilisationPropagationHealthAndSyllabusDistinctions() {
        val checks = reproductionProjectVerificationQuestions()
        assertEquals(6, checks.size)
        assertTrue(checks.all { it.first.isNotBlank() && it.second.size == 4 && it.third in it.second.indices })
        assertEquals(listOf(0, 1, 0, 2, 0, 2), checks.map { it.third })
        assertTrue(checks[4].first.contains("placentation"))
        assertTrue(checks[5].first.contains("pregnancy"))
    }

    @Test
    fun projectReasoningFeedbackExplainsEveryCorrectAndIncorrectOption() {
        val checks = reproductionProjectVerificationQuestions()
        checks.forEachIndexed { questionIndex, question ->
            val feedback = question.second.indices.map { optionIndex ->
                reproductionProjectFeedback(questionIndex, optionIndex)
            }
            assertEquals(4, feedback.toSet().size)
            assertTrue(feedback.all { it.length >= 70 })
            assertTrue(feedback[question.third].startsWith("Correct."))
            assertTrue(feedback.filterIndexed { optionIndex, _ -> optionIndex != question.third }
                .all { it.startsWith("Incorrect.") })
        }
    }
}
