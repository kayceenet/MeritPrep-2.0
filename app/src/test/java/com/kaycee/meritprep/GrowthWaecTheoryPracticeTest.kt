package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GrowthWaecTheoryPracticeTest {
    @Test
    fun structuredTasksHaveCompleteAndConsistentMarkingGuides() {
        val tasks = GrowthWaecTheoryBank.tasks
        assertEquals(12, tasks.size)
        assertEquals(listOf(6, 8, 6, 9, 7, 7, 8, 8, 6, 6, 6, 8), tasks.map { it.marks })
        assertTrue(tasks.all { it.id.isNotBlank() && it.prompt.isNotBlank() })
        assertTrue(tasks.all { it.markingPoints.isNotEmpty() && it.totalAwardedMarks == it.marks })
        assertTrue(tasks.any { it.prompt.contains("epigeal", ignoreCase = true) })
        assertTrue(tasks.any { it.prompt.contains("dry masses", ignoreCase = true) && it.prompt.contains("percentage increase", ignoreCase = true) })
        assertTrue(tasks.any { it.prompt.contains("auxin", ignoreCase = true) && it.prompt.contains("one-sided light", ignoreCase = true) })
        assertTrue(tasks.any { it.prompt.contains("longitudinal section", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("350%") } && task.markingPoints.any { it.contains("0.70 g") } })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("positive phototropism") } && task.markingPoints.any { it.contains("positive gravitropism") } })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("apical meristem") } && task.markingPoints.any { it.contains("Root hairs") } })
        assertTrue(tasks.any { it.prompt.contains("woody dicot stem", ignoreCase = true) && it.prompt.contains("lateral meristems", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("secondary xylem") } && task.markingPoints.any { it.contains("secondary phloem") } && task.markingPoints.any { it.contains("phelloderm") } && task.markingPoints.any { it.contains("suberised") } })
        assertTrue(tasks.any { it.prompt.contains("shoot apex", ignoreCase = true) && it.prompt.contains("primary growth", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("leaf primordia", ignoreCase = true) } && task.markingPoints.any { it.contains("internodes", ignoreCase = true) } })
        assertTrue(tasks.any { it.prompt.contains("agricultural applications", ignoreCase = true) && it.prompt.contains("weed control", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("2,4-D") } && task.markingPoints.any { it.contains("adventitious-root") } && task.markingPoints.any { it.contains("premature fruit drop") } })
        assertTrue(tasks.any { it.prompt.contains("fate of starch, oil and protein", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("amylases", ignoreCase = true) } && task.markingPoints.any { it.contains("lipases", ignoreCase = true) } && task.markingPoints.any { it.contains("proteases", ignoreCase = true) } })
        assertTrue(tasks.any { it.prompt.contains("hypocotyl hook", ignoreCase = true) && it.prompt.contains("epigeal germination", ignoreCase = true) })
        assertTrue(tasks.any { task -> task.markingPoints.any { it.contains("radicle emerges", ignoreCase = true) } && task.markingPoints.any { it.contains("cotyledons above", ignoreCase = true) } && task.markingPoints.any { it.contains("photosynthesis", ignoreCase = true) } })
        assertTrue(tasks.any { it.prompt.contains("mitosis", ignoreCase = true) && it.prompt.contains("meiosis", ignoreCase = true) })
        assertTrue(tasks.all { task -> task.markingPoints.all { it.contains("[") && it.contains("mark") } })
    }
    @Test
    fun growthRateComparisonAndMicroscopyDrawingUseClearExamStandards() {
        val tasks = GrowthWaecTheoryBank.tasks
        val dataTask = tasks.first { it.id == "growth-waec-05" }
        assertTrue(dataTask.markingPoints.any {
            it.contains("0.25 g week⁻¹") && it.contains("0.70 g week⁻¹") && it.contains("0.45 g week⁻¹")
        })
        val microscopyTask = tasks.first { it.id == "growth-waec-07" }
        assertTrue(microscopyTask.markingPoints.any {
            it.contains("unshaded lines") && it.contains("straight label lines") &&
                it.contains("magnification or scale") && it.contains("actually observed")
        })
    }

}
