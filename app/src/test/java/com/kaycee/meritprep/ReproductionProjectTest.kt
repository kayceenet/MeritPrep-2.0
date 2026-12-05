package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReproductionProjectTest {
    private val notes = "Flower specimen drawing completed; controlled pollination sequence and variables explained; vegetative propagation examples compared; double fertilisation and ploidy recorded; contraception and STI prevention compared."

    @Test
    fun portfolioRequiresAllFiveEvidenceTasksAndSavedDetailedNotes() {
        val all = setOf(1, 2, 3, 4, 5)
        assertTrue(reproductionProjectChecklistComplete(all, notes, true))
        assertFalse(reproductionProjectChecklistComplete(setOf(1, 2, 3, 4), notes, true))
        assertFalse(reproductionProjectChecklistComplete(all, notes, false))
        assertFalse(reproductionProjectChecklistComplete(all, "Short note", true))
    }

    @Test
    fun projectReasoningChecksCoverPollinationDoubleFertilisationPropagationAndHealth() {
        val checks = reproductionProjectVerificationQuestions()
        assertEquals(4, checks.size)
        assertTrue(checks.all { it.first.isNotBlank() && it.second.size == 4 && it.third in it.second.indices })
        assertEquals(listOf(0, 1, 0, 2), checks.map { it.third })
    }
}
