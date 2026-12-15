package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonStageProgressionTest {
    @Test
    fun onlyTheFirstPillarIsInitiallyUnlocked() {
        assertTrue(isLessonStageUnlocked(LessonStage.CONCEPT, emptySet()))
        LessonStage.entries.drop(1).forEach { stage ->
            assertFalse("$stage must remain locked until the previous pillar is complete", isLessonStageUnlocked(stage, emptySet()))
        }
    }

    @Test
    fun pillarsUnlockSequentiallyAndCompletedPillarsRemainAvailableForRevision() {
        val completed = setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES)
        assertTrue(isLessonStageUnlocked(LessonStage.CONCEPT, completed))
        assertTrue(isLessonStageUnlocked(LessonStage.EXAMPLES, completed))
        assertTrue(isLessonStageUnlocked(LessonStage.APPLICATIONS, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.LAB, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.PROJECT, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.QUIZ, completed))
    }

    @Test
    fun masteryRequiresMoreThanEightyPercent() {
        assertFalse(hasPassedLessonMastery(80))
        assertFalse(hasPassedLessonMastery(79))
        assertTrue(hasPassedLessonMastery(81))
        assertTrue(hasPassedLessonMastery(100))
    }

    @Test
    fun courseTopicsUnlockOnlyAfterEveryEarlierTopicIsCompleted() {
        val ids = listOf("first", "second", "third")
        assertTrue(arePreviousCourseLessonsComplete(0, emptySet(), ids))
        assertFalse(arePreviousCourseLessonsComplete(1, emptySet(), ids))
        assertTrue(arePreviousCourseLessonsComplete(1, setOf("first"), ids))
        assertFalse(arePreviousCourseLessonsComplete(2, setOf("first"), ids))
        assertTrue(arePreviousCourseLessonsComplete(2, setOf("first", "second"), ids))
    }

    @Test
    fun lessonRoutesCannotBypassSequentialCourseUnlocking() {
        val ids = listOf("first", "second", "third")
        assertTrue(isCourseTopicUnlocked("first", emptySet(), ids))
        assertFalse(isCourseTopicUnlocked("second", emptySet(), ids))
        assertFalse(isCourseTopicUnlocked("third", setOf("first"), ids))
        assertTrue(isCourseTopicUnlocked("second", setOf("first"), ids))
        assertTrue(isCourseTopicUnlocked("first", setOf("first"), ids))
        assertFalse(isCourseTopicUnlocked("unknown", emptySet(), ids))
    }

    @Test
    fun objectiveRequiresEveryConceptCheckToBeCorrectlyCompleted() {
        val checks = listOf("a", "b", "c")
        assertFalse(isDeepObjectiveComplete(checks, emptySet()))
        assertFalse(isDeepObjectiveComplete(checks, setOf("a", "b")))
        assertTrue(isDeepObjectiveComplete(checks, setOf("a", "b", "c")))
        assertFalse(isDeepObjectiveComplete(emptyList(), emptySet()))
    }
}
