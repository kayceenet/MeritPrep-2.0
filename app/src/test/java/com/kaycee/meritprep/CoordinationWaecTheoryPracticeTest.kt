package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CoordinationWaecTheoryPracticeTest {
    @Test
    fun theoryBankHasFiveCompleteTasksWithConsistentMarkAllocations() {
        val tasks = CoordinationWaecTheoryBank.tasks
        assertEquals(5, tasks.size)
        assertEquals(41, tasks.sumOf { it.marks })
        assertEquals(tasks.size, tasks.map { it.id }.toSet().size)
        assertTrue(tasks.all { it.prompt.isNotBlank() && it.markingPoints.isNotEmpty() })
        assertTrue(tasks.all { it.totalAwardedMarks == it.marks })
    }

    @Test
    fun theoryBankCoversNervousSenseHormonalAndHomeostaticContent() {
        val assessedContent = CoordinationWaecTheoryBank.tasks.joinToString(" ") { task -> (task.prompt + " " + task.markingPoints.joinToString(" ")).lowercase() }
        assertTrue(assessedContent.contains("reflex"))
        assertTrue(assessedContent.contains("sense"))
        assertTrue(assessedContent.contains("endocrine"))
        assertTrue(assessedContent.contains("auxins"))
        assertTrue(assessedContent.contains("gibberellins"))
        assertTrue(assessedContent.contains("cytokinins"))
        assertTrue(assessedContent.contains("ethylene"))
        assertTrue(assessedContent.contains("blood glucose"))
        assertTrue(assessedContent.contains("adh"))
    }
}
