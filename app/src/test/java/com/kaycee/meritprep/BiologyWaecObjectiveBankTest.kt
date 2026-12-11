package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyWaecObjectiveBankTest {
    @Test
    fun reproductionSectionABankContainsTwelveOriginalBalancedObjectiveItems() {
        val questions = BiologyWaecObjectiveBank.all

        assertEquals(12, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        assertEquals(mapOf(0 to 3, 1 to 3, 2 to 3, 3 to 3), questions.groupingBy { it.correctOptionIndex }.eachCount())
        assertTrue(questions.all { it.topicId == "bio-reproduction" })
        assertTrue(questions.all { it.id.startsWith("waec-bio-rep-") })
        assertTrue(questions.all { !it.isOfficialPastQuestion })
        assertTrue(questions.all { it.sourceLabel.contains("original WAEC-style") })
        questions.forEach { question ->
            assertEquals(4, question.options.size)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.explanation.length >= 70)
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
            assertTrue(question.syllabusObjectiveIds.single().startsWith("waec-bio-a-reproduction-"))
        }
        assertNotEquals(BiologyQuestionBank.reproduction.map { it.id }.toSet(), questions.map { it.id }.toSet())
    }

    @Test
    fun sectionAQuestionsCoverFissionBuddingConjugationGametogenesisMeiosisAndFertilisation() {
        val content = BiologyWaecObjectiveBank.all.joinToString(" ") {
            it.prompt + " " + it.explanation + " " + it.options.joinToString(" ") + " " +
                it.distractorExplanations.values.joinToString(" ")
        }.lowercase()

        listOf(
            "binary fission", "budding", "paramecium", "spirogyra", "conjugation",
            "gametogenesis", "spermatocyte", "oogenesis", "meiosis", "homologous chromosomes",
            "sister chromatids", "fertilisation", "double fertilisation", "zygote",
            "endosperm", "ovule", "ovary"
        ).forEach { term ->
            assertTrue("Missing WAEC Section A reproduction evidence: $term", content.contains(term))
        }
    }


    @Test
    fun reproductionWaecObjectivePracticeIsAvailableInQuizAndQuickStudyOnly() {
        assertTrue(BiologyWaecObjectiveRoutes.hasObjectivePractice("bio-reproduction"))
        assertFalse(BiologyWaecObjectiveRoutes.hasObjectivePractice("bio-growth"))
        assertFalse(BiologyWaecObjectiveRoutes.hasObjectivePractice("bio-heredity"))
        assertFalse(BiologyWaecObjectiveRoutes.hasObjectivePractice("chem-reactions"))
    }

    @Test
    fun globalWaecObjectiveModeUsesATopicDrillAndDoesNotClaimToBeAFullMock() {
        val mode = CbtMode.WAEC_OBJECTIVE

        assertEquals("BIO_WAEC_REPRODUCTION", mode.sessionSubjectId)
        assertEquals(BiologyWaecObjectiveBank.all.size, mode.questionCount)
        assertEquals(12 * 60, mode.durationSeconds)
        assertTrue(mode.title.contains("Reproduction"))
        assertTrue(mode.subtitle.contains("not a full-syllabus WAEC Paper 1 mock"))
    }
}
