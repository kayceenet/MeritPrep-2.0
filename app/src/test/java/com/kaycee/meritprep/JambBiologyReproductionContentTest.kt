package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class JambBiologyReproductionContentTest {
    @Test
    fun everyReproductionTeachingPointHasAnImmediateConceptCheck() {
        val objectives = JambBiologyReproductionContent.forTopic("bio-reproduction")

        assertEquals(8, objectives.size)
        assertEquals(28, objectives.sumOf { it.points.size })
        assertEquals(38, objectives.sumOf { it.checks.size })

        objectives.forEach { objective ->
            assertTrue(objective.points.isNotEmpty())
            assertTrue(objective.traps.isNotEmpty())
            assertTrue(objective.points.all {
                it.heading.isNotBlank() &&
                    it.teaching.length >= 250 &&
                    it.example.isNotBlank() &&
                    it.examFocus.isNotBlank()
            })
            assertTrue(objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            })
            assertTrue(objective.checks.all {
                it.pointIndex != null && it.pointIndex in objective.points.indices
            })
        }
    }

    @Test
    fun reproductionChecksHaveUniqueIdsValidAnswersAndSpecificDistractorFeedback() {
        val checks = JambBiologyReproductionContent.forTopic("bio-reproduction")
            .flatMap { it.checks }

        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(checks.all {
            it.id.isNotBlank() &&
                it.question.isNotBlank() &&
                it.options.size == 4 &&
                it.answer in it.options.indices &&
                it.explanation.isNotBlank() &&
                it.distractorExplanations.keys ==
                    it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
    }

    @Test
    fun syllabusSpecificMaternalHealthIvfAndBirthControlAreExplicitlyTaughtAndAssessed() {
        val objectives = JambBiologyReproductionContent.forTopic("bio-reproduction")
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()
        val checks = objectives.flatMap { it.checks }
        val assessmentText = checks.joinToString(" ") {
            it.question + " " + it.explanation + " " + it.distractorExplanations.values.joinToString(" ")
        }.lowercase()

        assertTrue(teaching.contains("in vitro fertilisation (ivf)"))
        assertTrue(teaching.contains("fertilised with sperm in a laboratory"))
        assertTrue(teaching.contains("maternal nutrition"))
        assertTrue(teaching.contains("folate"))
        assertTrue(teaching.contains("indiscriminate drug use"))
        assertTrue(teaching.contains("birth-control methods"))
        assertTrue(assessmentText.contains("in vitro fertilisation"))
        assertTrue(assessmentText.contains("antenatal care"))
        assertTrue(assessmentText.contains("folate"))
    }

    @Test
    fun unrelatedTopicDoesNotReturnReproductionObjectives() {
        assertTrue(JambBiologyReproductionContent.forTopic("bio-transport").isEmpty())
    }
    @Test
    fun humanFertilisationAccountsForCompletionOfOocyteMeiosisBeforePronuclearUnion() {
        val teaching = JambBiologyReproductionContent.forTopic("bio-reproduction")
            .flatMap { it.points }
            .joinToString(" ") { it.teaching }
            .lowercase()

        assertTrue(teaching.contains("secondary oocyte, which is arrested in metaphase ii"))
        assertTrue(teaching.contains("sperm entry triggers completion of meiosis ii"))
        assertTrue(teaching.contains("male and female pronuclei"))
        assertTrue(teaching.contains("restoring the diploid chromosome number"))

        val mechanismCheck = JambBiologyReproductionContent.forTopic("bio-reproduction")
            .flatMap { it.checks }
            .single { it.id == "bio-repro-31" }
        assertEquals(0, mechanismCheck.pointIndex)
        assertEquals(0, mechanismCheck.answer)
        assertTrue(mechanismCheck.explanation.contains("complete meiosis II"))

        val checks = JambBiologyReproductionContent.forTopic("bio-reproduction").flatMap { it.checks }.associateBy { it.id }
        assertEquals(1, checks.getValue("bio-repro-32").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-33").pointIndex)
        assertTrue(checks.getValue("bio-repro-32").explanation.contains("selective exchange organ"))
        assertTrue(checks.getValue("bio-repro-32").explanation.contains("can cross it"))
        assertTrue(checks.getValue("bio-repro-33").explanation.contains("qualified advice"))
        assertEquals(1, checks.getValue("bio-repro-34").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-35").pointIndex)
        assertTrue(checks.getValue("bio-repro-34").explanation.contains("Parietal placentation"))
        assertTrue(checks.getValue("bio-repro-35").explanation.contains("Aggregate fruits"))
        assertEquals(1, checks.getValue("bio-repro-17").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-34").pointIndex)
        assertEquals("to a central axis in a multilocular ovary", checks.getValue("bio-repro-17").options[checks.getValue("bio-repro-17").answer])
        assertEquals("Parietal", checks.getValue("bio-repro-34").options[checks.getValue("bio-repro-34").answer])
        assertEquals(1, checks.getValue("bio-repro-36").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-37").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-38").pointIndex)
        assertEquals("Marginal", checks.getValue("bio-repro-36").options[checks.getValue("bio-repro-36").answer])
        assertEquals("Free-central placentation", checks.getValue("bio-repro-37").options[checks.getValue("bio-repro-37").answer])
        assertEquals("at the base of the ovary", checks.getValue("bio-repro-38").options[checks.getValue("bio-repro-38").answer])
    }

}
