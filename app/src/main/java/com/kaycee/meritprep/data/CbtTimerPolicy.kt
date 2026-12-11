package com.kaycee.meritprep.data

/**
 * Restores a CBT countdown without charging paused time against the candidate.
 *
 * Active sessions use their absolute deadline; paused sessions use the
 * remaining duration captured when the candidate paused the session.
 */
object CbtTimerPolicy {
    fun restoredRemainingSeconds(
        status: String,
        persistedRemainingSeconds: Int?,
        endsAtMillis: Long,
        nowMillis: Long
    ): Int = if (status == "PAUSED") {
        persistedRemainingSeconds?.coerceAtLeast(0) ?: 0
    } else {
        ((endsAtMillis - nowMillis) / 1_000L).coerceAtLeast(0L)
            .coerceAtMost(Int.MAX_VALUE.toLong()).toInt()
    }
}
