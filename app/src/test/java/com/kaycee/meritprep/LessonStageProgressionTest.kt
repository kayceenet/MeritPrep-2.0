package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonStageProgressionTest {
    @Test
    fun onlyConceptsAreUnlockedAtTheStart() {
        assertTrue(isLessonStageUnlocked(LessonStage.CONCEPT, emptySet()))
        LessonStage.entries.filter { it != LessonStage.CONCEPT }.forEach { stage ->
            assertFalse("$stage must remain locked until the preceding pillar is completed",
                isLessonStageUnlocked(stage, emptySet()))
        }
    }

    @Test
    fun eachPillarUnlocksOnlyAfterItsPredecessorIsCompleted() {
        val stages = LessonStage.entries
        stages.forEachIndexed { index, stage ->
            val completed = stages.take(index).toSet()
            assertTrue("$stage should unlock after all preceding pillars are completed",
                isLessonStageUnlocked(stage, completed))
            stages.drop(index + 1).forEach { later ->
                assertFalse("$later must not skip the incomplete $stage pillar",
                    isLessonStageUnlocked(later, completed))
            }
        }
    }

    @Test
    fun completedPillarsRemainAccessibleForRevision() {
        val completed = setOf(LessonStage.CONCEPT, LessonStage.EXAMPLES)
        assertTrue(isLessonStageUnlocked(LessonStage.CONCEPT, completed))
        assertTrue(isLessonStageUnlocked(LessonStage.EXAMPLES, completed))
        assertTrue(isLessonStageUnlocked(LessonStage.APPLICATIONS, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.LAB, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.PROJECT, completed))
        assertFalse(isLessonStageUnlocked(LessonStage.QUIZ, completed))
    }

    @Test
    fun conceptProjectAndQuizRequireTheirOwnEvidenceBeforeCompletion() {
        assertFalse(canCompleteLessonStage(LessonStage.CONCEPT, false, false, false))
        assertTrue(canCompleteLessonStage(LessonStage.CONCEPT, true, false, false))

        assertFalse(canCompleteLessonStage(LessonStage.PROJECT, true, false, true))
        assertTrue(canCompleteLessonStage(LessonStage.PROJECT, true, true, false))

        assertFalse(canCompleteLessonStage(LessonStage.QUIZ, true, true, false))
        assertTrue(canCompleteLessonStage(LessonStage.QUIZ, true, true, true))
    }

    @Test
    fun aSavedLaterPillarCannotSkipAnEarlierIncompletePillar() {
        val inconsistentLegacyState = setOf(LessonStage.EXAMPLES)
        assertFalse(isLessonStageUnlocked(LessonStage.EXAMPLES, inconsistentLegacyState))
        assertFalse(isLessonStageUnlocked(LessonStage.APPLICATIONS, inconsistentLegacyState))
    }

    @Test
    fun finalPillarUnlocksOnlyAfterProjectCompletion() {
        val beforeProject = setOf(
            LessonStage.CONCEPT,
            LessonStage.EXAMPLES,
            LessonStage.APPLICATIONS,
            LessonStage.LAB
        )
        assertTrue(isLessonStageUnlocked(LessonStage.PROJECT, beforeProject))
        assertFalse(isLessonStageUnlocked(LessonStage.QUIZ, beforeProject))
        assertTrue(isLessonStageUnlocked(LessonStage.QUIZ, beforeProject + LessonStage.PROJECT))
    }
}
