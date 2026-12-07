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
        val prompts = CoordinationWaecTheoryBank.tasks.joinToString(" ") { it.prompt.lowercase() }
        assertTrue(prompts.contains("reflex"))
        assertTrue(prompts.contains("sense"))
        assertTrue(prompts.contains("endocrine"))
        assertTrue(prompts.contains("auxins"))
        assertTrue(prompts.contains("gibberellins"))
        assertTrue(prompts.contains("cytokinins"))
        assertTrue(prompts.contains("ethylene"))
        assertTrue(prompts.contains("blood glucose"))
        assertTrue(prompts.contains("adh"))
    }
}
