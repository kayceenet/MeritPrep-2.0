package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyCellProjectTest {
    @Test
    fun excretionPlantProductProjectHasTraceableEvidenceSafeMethodAndTwentySixMarkRubric() {
        val brief = BiologyProjectBriefLibrary.find("bio-excretion")
        assertNotNull(brief)
        requireNotNull(brief)
        assertEquals("Survey local plant excretory products and evaluate their economic uses", brief.title)
        assertTrue(brief.materials.size >= 5)
        assertTrue(brief.method.size >= 8)
        assertTrue(brief.deliverables.size >= 5)
        assertTrue(brief.safety.size >= 5)
        assertTrue(brief.scientificLimitations.size >= 4)
        assertEquals(26, brief.totalMarks)
        assertTrue(brief.method.any { it.contains("non-destructive", ignoreCase = true) })
        assertTrue(brief.method.any { it.contains("percentage", ignoreCase = true) })
        assertTrue(brief.method.any { it.contains("reference", ignoreCase = true) })
        assertTrue(brief.safety.any { it.contains("Do not taste", ignoreCase = true) })
        assertTrue(brief.scientificLimitations.any { it.contains("national", ignoreCase = true) })
    }

    @Test
    fun excretionProjectVerificationChecksScientificEvidenceAndFieldSafety() {
        val questions = excretionProjectVerificationQuestions()
        assertEquals(5, questions.size)
        questions.forEach { question ->
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[2].second[questions[2].third].contains("50"))
        assertTrue(questions[3].second[questions[3].third].contains("non-destructive"))
    }

    @Test
    fun cellAtlasProjectHasACompletePracticalBriefAndTwentyMarkRubric() {
        val brief = BiologyProjectBriefLibrary.find("bio-cell")
        assertNotNull(brief)
        requireNotNull(brief)
        assertTrue(brief.materials.size >= 4)
        assertTrue(brief.method.size >= 6)
        assertTrue(brief.deliverables.size >= 4)
        assertTrue(brief.safety.size >= 3)
        assertTrue(brief.scientificLimitations.size >= 2)
        assertEquals(20, brief.totalMarks)
        assertEquals(listOf(5, 4, 4, 4, 3), brief.rubric.map { it.marks })
        assertTrue(brief.method.any { it.contains("graticule", ignoreCase = true) })
        assertTrue(brief.deliverables.any { it.contains("calculation", ignoreCase = true) })
    }

    @Test
    fun cellProjectDoesNotInviteUnsafeCollectionOfHumanSpecimens() {
        val brief = requireNotNull(BiologyProjectBriefLibrary.find("bio-cell"))
        assertTrue(brief.materials.any { it.contains("prepared", ignoreCase = true) })
        assertTrue(brief.safety.any { it.contains("Do not scrape", ignoreCase = true) })
    }

    @Test
    fun cellMicroscopyCalculationsRespectObjectiveAndUnitRelationships() {
        val eyepiece = 10
        val fieldAtLowPower = 4.5f * (4f / 4f)
        val fieldAtHighPower = 4.5f * (4f / 40f)
        val lowTotal = eyepiece * 4
        val highTotal = eyepiece * 40
        val assumedCellWidthMicrometres = 100f
        assertEquals(40, lowTotal)
        assertEquals(400, highTotal)
        assertEquals(4.5f, fieldAtLowPower, 0.001f)
        assertEquals(0.45f, fieldAtHighPower, 0.001f)
        assertEquals(45f, fieldAtLowPower * 1000f / assumedCellWidthMicrometres, 0.001f)
        assertEquals(4.5f, fieldAtHighPower * 1000f / assumedCellWidthMicrometres, 0.001f)
        assertTrue(fieldAtHighPower < fieldAtLowPower)
    }
    @Test
    fun yeastFermentationProjectHasControlledMethodSafetyAndTwentySixMarkRubric() {
        val brief = BiologyProjectBriefLibrary.find("bio-respiration")
        assertNotNull(brief)
        requireNotNull(brief)
        assertEquals("Investigate carbon-dioxide production during yeast fermentation", brief.title)
        assertTrue(brief.materials.size >= 5)
        assertTrue(brief.method.size >= 9)
        assertTrue(brief.deliverables.size >= 6)
        assertTrue(brief.deliverables.any { it.contains("raw-data table", ignoreCase = true) })
        assertTrue(brief.deliverables.any { it.contains("graph", ignoreCase = true) })
        assertTrue(brief.safety.size >= 4)
        assertTrue(brief.scientificLimitations.size >= 4)
        assertEquals(26, brief.totalMarks)
        assertTrue(brief.method.any { it.contains("control", ignoreCase = true) })
        assertTrue(brief.method.any { it.contains("production rate", ignoreCase = true) })
        assertTrue(brief.method.any { it.contains("pressure", ignoreCase = true) })
        assertTrue(brief.safety.any { it.contains("outlet", ignoreCase = true) })
        assertTrue(brief.scientificLimitations.any { it.contains("indirect", ignoreCase = true) })
    }

}
