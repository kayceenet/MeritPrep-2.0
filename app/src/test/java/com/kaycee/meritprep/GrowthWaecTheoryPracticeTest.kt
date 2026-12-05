package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GrowthWaecTheoryPracticeTest {
    @Test
    fun structuredTasksHaveCompleteAndConsistentMarkingGuides() {
        val tasks = GrowthWaecTheoryBank.tasks
        assertEquals(4, tasks.size)
        assertEquals(listOf(6, 8, 6, 9), tasks.map { it.marks })
        assertTrue(tasks.all { it.id.isNotBlank() && it.prompt.isNotBlank() })
        assertTrue(tasks.all { it.markingPoints.isNotEmpty() && it.totalAwardedMarks == it.marks })
        assertTrue(tasks.any { it.prompt.contains("epigeal", ignoreCase = true) })
        assertTrue(tasks.any { it.prompt.contains("mitosis", ignoreCase = true) && it.prompt.contains("meiosis", ignoreCase = true) })
        assertTrue(tasks.all { task -> task.markingPoints.all { it.contains("[") && it.contains("mark]") } })
    }
}
