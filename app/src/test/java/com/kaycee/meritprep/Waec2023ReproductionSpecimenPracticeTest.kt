package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class Waec2023ReproductionSpecimenPracticeTest {
    @Test
    fun sixQuestionsCoverWaec2023ReproductionSpecimensAndSkills() {
        val questions = Waec2023ReproductionSpecimenPractice.questions
        assertEquals(6, questions.size)
        val ids = questions.map { it.id }.toSet()
        assertEquals(
            setOf("fertilisation-process", "classification-specimens", "egg-observations",
                "egg-function", "egg-structures", "specimen-habitats"),
            ids
        )
    }

    @Test
    fun everyQuestionHasOneAnswerAndSpecificFeedbackForEachDistractor() {
        Waec2023ReproductionSpecimenPractice.questions.forEach { question ->
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.contains(question.answer))
            assertEquals(question.options.size, question.options.toSet().size)
            assertEquals(
                question.options.filterNot { it == question.answer }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.explanation.length >= 70)
            assertTrue(question.distractorExplanations.values.all { it.length >= 45 })
        }
    }

    @Test
    fun fertilisationAndReproductiveProcessesAreCorrectlyDistinguished() {
        val q = Waec2023ReproductionSpecimenPractice.questions.first { it.id == "fertilisation-process" }
        assertTrue(q.answer.contains("A: external fertilisation, oviparous"))
        assertTrue(q.answer.contains("B: internal fertilisation, oviparous"))
        assertTrue(q.answer.contains("C: internal fertilisation, viviparous"))
    }

    @Test
    fun classificationQuestionCoversAllFourWaecSpecimens() {
        val q = Waec2023ReproductionSpecimenPractice.questions.first { it.id == "classification-specimens" }
        assertTrue(q.prompt.contains("specimens A"))
        assertTrue(q.prompt.contains("B"))
        assertTrue(q.prompt.contains("C"))
        assertTrue(q.prompt.contains("D"))
        assertTrue(q.answer.contains("Osteichthyes"))
        assertTrue(q.answer.contains("Aves"))
        assertTrue(q.answer.contains("Mammalia"))
        assertTrue(q.answer.contains("Magnoliophyta/Magnoliopsida"))
    }

    @Test
    fun eggStructureFunctionsDoNotConfuseAlbumenYolkAndChalaza() {
        val q = Waec2023ReproductionSpecimenPractice.questions.first { it.id == "egg-structures" }
        assertTrue(q.explanation.contains("chalaza"))
        assertTrue(q.explanation.contains("albumen"))
        assertTrue(q.explanation.contains("yolk"))
        assertTrue(q.explanation.contains("shell"))
    }
}
