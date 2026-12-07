package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GrowthWaecObjectivePracticeTest {
    @Test
    fun objectivePracticeRouteIsLimitedToTheGrowthLesson() {
        assertTrue(GrowthWaecAssessmentRoutes.hasObjectivePractice("bio-growth"))
        assertTrue("bio-cell" !in GrowthWaecAssessmentRoutes.objectivePracticeTopicIds)
        assertTrue("bio-reproduction" !in GrowthWaecAssessmentRoutes.objectivePracticeTopicIds)
    }

    @Test
    fun objectiveBankHasUniqueFourOptionQuestionsWithCompleteDistractorFeedback() {
        val questions = GrowthWaecObjectiveBank.questions
        assertEquals(13, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertTrue(question.prompt.isNotBlank())
            assertEquals(4, question.options.size)
            assertTrue(question.answerIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertEquals(
                question.options.indices.filter { it != question.answerIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.distractorExplanations.values.all { it.isNotBlank() })
        }
    }

    @Test
    fun objectiveBankCoversGrowthMeasurementDivisionGerminationAndTropisms() {
        val prompts = GrowthWaecObjectiveBank.questions.joinToString(" ") { it.prompt + " " + it.explanation }
        listOf("dry mass", "mitotic", "apical meristem", "elongation", "epigeal", "hypogeal", "imbibition", "oxygen", "auxin", "gravitropism", "vascular cambium", "2,4-D", "broad-leaved weeds").forEach {
            assertTrue("Missing Growth objective coverage: $it", prompts.contains(it, ignoreCase = true))
        }
    }
}
