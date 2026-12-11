package com.kaycee.meritprep.data

import org.junit.Assert.assertEquals
import org.junit.Test

class CbtTimerPolicyTest {
    @Test
    fun activeSessionRestoresFromItsDeadline() {
        assertEquals(
            90,
            CbtTimerPolicy.restoredRemainingSeconds(
                status = "IN_PROGRESS",
                persistedRemainingSeconds = null,
                endsAtMillis = 200_000L,
                nowMillis = 110_000L
            )
        )
    }

    @Test
    fun pausedSessionKeepsSavedTimeEvenWhenItsOldDeadlineHasPassed() {
        assertEquals(
            420,
            CbtTimerPolicy.restoredRemainingSeconds(
                status = "PAUSED",
                persistedRemainingSeconds = 420,
                endsAtMillis = 100_000L,
                nowMillis = 900_000L
            )
        )
    }

    @Test
    fun missingPausedDurationRestoresAsZeroRatherThanResumingAnExpiredDeadline() {
        assertEquals(
            0,
            CbtTimerPolicy.restoredRemainingSeconds(
                status = "PAUSED",
                persistedRemainingSeconds = null,
                endsAtMillis = 100_000L,
                nowMillis = 900_000L
            )
        )
    }

    @Test
    fun expiredActiveSessionAndNegativePausedDurationAreClampedToZero() {
        assertEquals(
            0,
            CbtTimerPolicy.restoredRemainingSeconds(
                status = "IN_PROGRESS",
                persistedRemainingSeconds = 12,
                endsAtMillis = 99_000L,
                nowMillis = 100_000L
            )
        )
        assertEquals(
            0,
            CbtTimerPolicy.restoredRemainingSeconds(
                status = "PAUSED",
                persistedRemainingSeconds = -12,
                endsAtMillis = 99_000L,
                nowMillis = 100_000L
            )
        )
    }
}
