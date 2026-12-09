package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HeredityStageActivitiesTest {
    @Test
    fun examplesStageExposesEveryExistingHeredityTeachingPointExample() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        assertEquals(10, objectives.size)
        assertEquals(22, objectives.sumOf { it.points.size })
        assertTrue(objectives.flatMap { it.points }.all { it.example.isNotBlank() && it.examFocus.isNotBlank() })
    }

    @Test
    fun contextStageMapsRealWorldCasesAcrossAllElevenD2Outcomes() {
        val expected = (1..11).map { "o" + it }.toSet()
        assertEquals(expected, heredityContextCases.map { it.outcomeId }.toSet())
        assertEquals(12, heredityContextCases.size)
        assertTrue(heredityContextCases.all {
            it.id.isNotBlank() && it.title.isNotBlank() && it.setting.isNotBlank() &&
                it.question.isNotBlank() && it.options.size == 3 &&
                it.answer in it.options.indices && it.explanation.length >= 100
        })
    }

    @Test
    fun contextStageKeepsGmoAndGeneTherapyAsSeparateApplicationsOfOutcomeEight() {
        val outcomeEight = heredityContextCases.filter { it.outcomeId == "o8" }
        assertEquals(setOf("heredity-context-o8-gmo", "heredity-context-o8-therapy"), outcomeEight.map { it.id }.toSet())
        assertTrue(outcomeEight.any { it.title.contains("GMO") })
        assertTrue(outcomeEight.any { it.title.contains("gene therapy", ignoreCase = true) })
    }
}
