package com.kaycee.meritprep

import com.kaycee.meritprep.data.AssessmentEngine
import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyWaecObjectiveBankTest {
    @Test
    fun reproductionSectionABankContainsTwentyOriginalBalancedObjectiveItems() {
        val questions = BiologyWaecObjectiveBank.all

        assertEquals(20, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        assertEquals(mapOf(0 to 5, 1 to 5, 2 to 5, 3 to 5), questions.groupingBy { it.correctOptionIndex }.eachCount())
        assertTrue(questions.all { it.topicId == "bio-reproduction" })
        assertTrue(questions.all { it.id.startsWith("waec-bio-rep-") })
        assertTrue(questions.all { !it.isVerified })
        assertTrue(questions.all { it.source.contains("original WAEC-style") })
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
            "endosperm", "ovule", "ovary", "bacterium", "virus", "fungus", "moss", "vegetative propagation", "suitable temperature", "nutrients", "host cell", "chlamydomonas", "zoospores", "zygospore", "migratory pronucleus", "protoplast"
        ).forEach { term ->
            assertTrue("Missing WAEC Section A reproduction evidence: $term", content.contains(term))
        }
    }


    @Test
    fun answerShufflingPreservesWaecCorrectAnswersAndEveryDistractorExplanation() {
        BiologyWaecObjectiveBank.all.forEach { question ->
            val presented = AssessmentEngine.present(question, Random(41))
            assertEquals(question.id, presented.questionId)
            assertEquals(question.topicId, presented.topicId)
            assertEquals(question.options[question.correctOptionIndex], presented.options[presented.correctPresentedIndex])
            assertEquals(
                presented.options.indices.filter { it != presented.correctPresentedIndex }.toSet(),
                presented.distractorExplanations.keys
            )
            assertTrue(presented.distractorExplanations.values.all { it.isNotBlank() })
        }
    }

    @Test
    fun reproductionWaecObjectivePracticeIsMappedOnlyToItsLessonQuiz() {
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
        assertEquals(20 * 60, mode.durationSeconds)
        assertTrue(mode.title.contains("Reproduction"))
        assertTrue(mode.subtitle.contains("not a full-syllabus WAEC Paper 1 mock"))
    }
    @Test
    fun objectivePracticeLabelsWaecStrandsWithoutPresentingThemAsOfficialCodes() {
        assertEquals("WAEC • Strand 01", objectivePracticeChipLabel("waec-bio-a-reproduction-01"))
        assertEquals("JAMB • Objective 5", objectivePracticeChipLabel("jamb-bio-b7-o5"))
    }

}
