package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class CbtModeTest {
    @Test fun jambAndWaecModesUseDistinctPracticeSessionConfigurations() {
        assertEquals(40, CbtMode.JAMB_UTME.questionCount)
        assertEquals(30 * 60, CbtMode.JAMB_UTME.durationSeconds)
        assertEquals("BIO", CbtMode.JAMB_UTME.sessionSubjectId)

        assertEquals(12, CbtMode.WAEC_OBJECTIVE.questionCount)
        assertEquals(12 * 60, CbtMode.WAEC_OBJECTIVE.durationSeconds)
        assertEquals("BIO_WAEC_REPRODUCTION", CbtMode.WAEC_OBJECTIVE.sessionSubjectId)
        assertNotEquals(CbtMode.JAMB_UTME.sessionSubjectId, CbtMode.WAEC_OBJECTIVE.sessionSubjectId)
    }
}
