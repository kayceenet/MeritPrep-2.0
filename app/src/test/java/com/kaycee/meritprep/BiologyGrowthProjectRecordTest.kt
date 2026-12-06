package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyGrowthProjectRecordTest {
    @Test
    fun reportFieldsRoundTripWithoutLosingMultilineEvidence() {
        val answers = mapOf(
            "germinatedCount" to "12",
            "testedCount" to "20",
            "question" to "How does water affect germination?",
            "hypothesis" to "Moderate water will support imbibition.\nExcess water may restrict oxygen.",
            "observations" to "Day 1: 2\nDay 2: 7\nDay 3: 12"
        )
        assertEquals(answers, BiologyGrowthProjectRecord.decode(BiologyGrowthProjectRecord.encode(answers)))
    }

    @Test
    fun malformedOrMissingSavedReportReturnsAnEmptyRecord() {
        assertTrue(BiologyGrowthProjectRecord.decode(null).isEmpty())
        assertTrue(BiologyGrowthProjectRecord.decode("").isEmpty())
        assertTrue(BiologyGrowthProjectRecord.decode("not-json").isEmpty())
    }

    @Test
    fun percentageGerminationUsesTheCorrectDenominatorAndAcceptsValidBoundaries() {
        assertEquals(60.0, BiologyGrowthProjectRecord.percentageGermination(12, 20)!!, 0.0001)
        assertEquals(0.0, BiologyGrowthProjectRecord.percentageGermination(0, 20)!!, 0.0001)
        assertEquals(100.0, BiologyGrowthProjectRecord.percentageGermination(20, 20)!!, 0.0001)
    }

    @Test
    fun percentageGerminationRejectsImpossibleCounts() {
        assertNull(BiologyGrowthProjectRecord.percentageGermination(-1, 20))
        assertNull(BiologyGrowthProjectRecord.percentageGermination(21, 20))
        assertNull(BiologyGrowthProjectRecord.percentageGermination(0, 0))
    }
}
