package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class JambBiologyReproductionContentTest {
    @Test
    fun everyReproductionTeachingPointHasAnImmediateConceptCheck() {
        val objectives = JambBiologyReproductionContent.forTopic("bio-reproduction")

        assertEquals(8, objectives.size)
        assertEquals(28, objectives.sumOf { it.points.size })
        assertEquals(29, objectives.sumOf { it.checks.size })

        objectives.forEach { objective ->
            assertTrue(objective.points.isNotEmpty())
            assertTrue(objective.traps.isNotEmpty())
            assertTrue(objective.points.all {
                it.heading.isNotBlank() &&
                    it.teaching.length >= 250 &&
                    it.example.isNotBlank() &&
                    it.examFocus.isNotBlank()
            })
            assertTrue(objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            })
            assertTrue(objective.checks.all {
                it.pointIndex != null && it.pointIndex in objective.points.indices
            })
        }
    }

    @Test
    fun reproductionChecksHaveUniqueIdsValidAnswersAndSpecificDistractorFeedback() {
        val checks = JambBiologyReproductionContent.forTopic("bio-reproduction")
            .flatMap { it.checks }

        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(checks.all {
            it.id.isNotBlank() &&
                it.question.isNotBlank() &&
                it.options.size == 4 &&
                it.answer in it.options.indices &&
                it.explanation.isNotBlank() &&
                it.distractorExplanations.keys ==
                    it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
    }

    @Test
    fun unrelatedTopicDoesNotReturnReproductionObjectives() {
        assertTrue(JambBiologyReproductionContent.forTopic("bio-transport").isEmpty())
    }
}
