package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HeredityWaecTheoryPracticeTest {
    @Test
    fun structuredTasksHaveUniqueIdsAndCompleteMarkingGuides() {
        val tasks = HeredityWaecTheoryBank.tasks

        assertEquals(6, tasks.size)
        assertEquals(tasks.size, tasks.map { it.id }.toSet().size)
        tasks.forEach { task ->
            assertTrue(task.prompt.isNotBlank())
            assertTrue(task.markingPoints.isNotEmpty())
            assertEquals(task.marks, task.totalAwardedMarks)
            assertTrue(task.markingPoints.all { it.contains("[1 mark]") || it.contains("[2 marks]") })
        }
    }

    @Test
    fun tasksCoverMendelianDihybridTestCrossLinkageSexLinkedAndRootTipContent() {
        val tasks = HeredityWaecTheoryBank.tasks

        assertTrue(tasks[0].prompt.contains("Mendel"))
        assertTrue(tasks[1].prompt.contains("AaBb × AaBb"))
        assertTrue(tasks[2].prompt.contains("test cross"))
        assertTrue(tasks[3].prompt.contains("linkage", ignoreCase = true))
        assertTrue(tasks[4].prompt.contains("X-linked"))
        assertTrue(tasks[5].prompt.contains("root-tip"))
        assertFalse(tasks.any { it.prompt.contains("calculate the probability", ignoreCase = true) })
    }
}
