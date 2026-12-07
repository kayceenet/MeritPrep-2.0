package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LessonMasteryThresholdTest {
    @Test
    fun exactlyEightyPercentDoesNotMeetTheStrictMasteryThreshold() {
        assertFalse(hasPassedLessonMastery(80))
    }

    @Test
    fun scoresAboveEightyPercentMeetTheMasteryThreshold() {
        assertTrue(hasPassedLessonMastery(81))
        assertTrue(hasPassedLessonMastery(100))
    }

    @Test
    fun scoresAtOrBelowEightyPercentDoNotMeetTheMasteryThreshold() {
        assertFalse(hasPassedLessonMastery(79))
        assertFalse(hasPassedLessonMastery(0))
    }
}
