package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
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
    @Test
    fun heredityConceptStageRequiresEveryCheckInEveryObjective() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val allCheckIds = objectives.flatMap { it.checks }.map { it.id }
        assertEquals(36, allCheckIds.size)
        assertEquals(allCheckIds.size, allCheckIds.toSet().size)
        assertTrue(objectives.all { objective ->
            objective.checks.isNotEmpty() &&
                !isDeepObjectiveComplete(objective.checks.map { it.id }, objective.checks.dropLast(1).map { it.id }.toSet()) &&
                isDeepObjectiveComplete(objective.checks.map { it.id }, objective.checks.map { it.id }.toSet())
        })
        assertFalse(isDeepObjectiveComplete(emptyList(), emptySet()))
    }

    @Test
    fun heredityClassroomStagesRemainSequentialAndRequireConceptCompletionFirst() {
        assertFalse(isLessonStageUnlocked(LessonStage.EXAMPLES, emptySet()))
        assertTrue(isLessonStageUnlocked(LessonStage.EXAMPLES, setOf(LessonStage.CONCEPT)))
        assertFalse(isLessonStageUnlocked(LessonStage.APPLICATIONS, setOf(LessonStage.CONCEPT)))
        assertTrue(isLessonStageUnlocked(LessonStage.APPLICATIONS, setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES)))
        assertTrue(isLessonStageUnlocked(
            LessonStage.LAB,
            setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES, LessonStage.APPLICATIONS)
        ))
        assertFalse(isLessonStageUnlocked(
            LessonStage.QUIZ,
            setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES, LessonStage.APPLICATIONS, LessonStage.LAB)
        ))
        assertTrue(isLessonStageUnlocked(
            LessonStage.QUIZ,
            setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES, LessonStage.APPLICATIONS, LessonStage.LAB, LessonStage.PROJECT)
        ))
    }

    @Test
    fun nextLessonMasteryRequiresMoreThanEightyPercent() {
        assertFalse(hasPassedLessonMastery(80))
        assertTrue(hasPassedLessonMastery(81))
        assertFalse(hasPassedLessonMastery(79))
    }

}
