package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WaecEmbryoDevelopmentPracticalTest {
    @Test
    fun dicotAndMonocotPathwaysAreDistinguished() {
        val dicot = WaecEmbryoDevelopmentPractical.sequence(false)
        val monocot = WaecEmbryoDevelopmentPractical.sequence(true)

        assertEquals(
            listOf("Zygote", "Proembryo", "Globular stage", "Heart-shaped stage (typical dicot)",
                "Torpedo stage (typical dicot)", "Mature dicot embryo"),
            dicot
        )
        assertEquals(
            listOf("Zygote", "Proembryo", "Globular stage", "Scutellar stage",
                "Coleoptilar stage", "Mature monocot embryo"),
            monocot
        )
        assertFalse(monocot.any { it.contains("heart", ignoreCase = true) })
        assertFalse(monocot.any { it.contains("two cotyledons", ignoreCase = true) })
    }

    @Test
    fun embryoStagesExplainDiagnosticFeaturesAndDrawingLimits() {
        val stages = WaecEmbryoDevelopmentPractical.dicotStages
        assertEquals(6, stages.size)
        assertEquals(listOf("zygote", "proembryo", "globular", "heart", "torpedo", "mature"), stages.map { it.id })
        assertTrue(stages.all { it.diagnosticFeature.isNotBlank() })
        assertTrue(stages.all { it.biologicalExplanation.length >= 80 })
        assertTrue(stages.all { it.drawingInstruction.contains("Draw") || it.drawingInstruction.contains("Show") || it.drawingInstruction.contains("Use") || it.drawingInstruction.contains("Label") })
        assertTrue(stages.first().biologicalExplanation.contains("2n"))
        assertTrue(stages[3].biologicalExplanation.contains("monocot"))
        assertTrue(stages.last().biologicalExplanation.contains("endosperm"))
    }

    @Test
    fun monocotStageExplorerExplainsScutellumColeoptileAndColeorhiza() {
        val stages = WaecEmbryoDevelopmentPractical.monocotStageDetails
        assertEquals(WaecEmbryoDevelopmentPractical.monocotStages, stages.map { it.name })
        assertTrue(stages.all { it.biologicalExplanation.length >= 60 })
        assertTrue(stages.first { it.id == "scutellar" }.biologicalExplanation.contains("endosperm"))
        assertTrue(stages.first { it.id == "coleoptilar" }.biologicalExplanation.contains("coleorhiza"))
        assertTrue(stages.last().biologicalExplanation.contains("scutellum"))
        assertTrue(stages.last().drawingInstruction.contains("coleoptile"))
    }

    @Test
    fun everyChartQuestionHasAValidAnswerAndSpecificDistractorFeedback() {
        val questions = WaecEmbryoDevelopmentPractical.questions
        assertEquals(6, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertTrue(question.options.contains(question.answer))
            assertEquals(question.options.size, question.options.toSet().size)
            assertEquals(question.options.filterNot { it == question.answer }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.explanation.length >= 40)
            assertTrue(question.distractorExplanations.values.all { it.length >= 35 })
        }
    }

    @Test
    fun drawingRubricTotalsTenMarksAndScoreRejectsUnknownCriteria() {
        assertEquals(10, WaecEmbryoDevelopmentPractical.drawingCriteria.sumOf { it.marks })
        assertEquals(10, WaecEmbryoDevelopmentPractical.scoreDrawing(WaecEmbryoDevelopmentPractical.drawingCriteria.map { it.id }.toSet()))
        assertEquals(4, WaecEmbryoDevelopmentPractical.scoreDrawing(setOf("sequence", "labels")))
        assertEquals(0, WaecEmbryoDevelopmentPractical.scoreDrawing(setOf("not-a-criterion")))
    }
}
