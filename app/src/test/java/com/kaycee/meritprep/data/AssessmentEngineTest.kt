package com.kaycee.meritprep.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class AssessmentEngineTest {
    private val question = AssessmentQuestion(
        id = "bio-cell-001",
        topicId = "bio-cell",
        prompt = "Which organelle is the principal site of aerobic respiration?",
        options = listOf("Mitochondrion", "Ribosome", "Cell wall", "Nucleus"),
        correctOptionIndex = 0,
        explanation = "The mitochondrion is the principal site of aerobic respiration in eukaryotic cells.",
        source = "MeritPrep demonstration item",
        isVerified = false
    )

    @Test fun shuffledOptionsRetainCorrectAnswer() {
        val presented = AssessmentEngine.present(question, Random(42))
        assertEquals("Mitochondrion", presented.options[presented.correctPresentedIndex])
    }

    @Test fun scoringProducesExpectedPercentage() {
        val presented = AssessmentEngine.present(question, Random(42))
        val result = AssessmentEngine.score(listOf(presented), mapOf(question.id to presented.correctPresentedIndex))
        assertEquals(100, result.percentage)
        assertEquals(1, result.correctAnswers)
    }

    @Test fun emptyAssessmentHasZeroPercentage() {
        val result = AssessmentEngine.score(emptyList(), emptyMap())
        assertEquals(0, result.percentage)
        assertTrue(result.answers.isEmpty())
    }
    @Test fun presentationRetainsObjectiveIdsAndRemapsDistractorFeedbackAfterShuffling() {
        val mappedQuestion = question.copy(
            syllabusObjectiveIds = listOf("bio-b9-o1", "bio-b9-o3"),
            distractorExplanations = mapOf(
                1 to "A ribosome synthesises proteins; it is not the main site of aerobic respiration.",
                2 to "A cell wall provides support and protection; it does not carry out aerobic respiration.",
                3 to "The nucleus stores genetic material and controls cell activities; it is not the principal site of aerobic respiration."
            )
        )

        val presented = AssessmentEngine.present(mappedQuestion, Random(91))

        assertEquals(mappedQuestion.syllabusObjectiveIds, presented.syllabusObjectiveIds)
        assertEquals(3, presented.distractorExplanations.size)
        presented.options.forEachIndexed { presentedIndex, option ->
            val originalIndex = mappedQuestion.options.indexOf(option)
            val expectedFeedback = mappedQuestion.distractorExplanations[originalIndex]
            assertEquals(expectedFeedback, presented.distractorExplanations[presentedIndex])
        }
        assertTrue(presented.distractorExplanations.keys.none { it == presented.correctPresentedIndex })
    }


    @Test fun objectiveSelectionReturnsOnlyQuestionsMappedToTheRequestedObjective() {
        val mappedQuestions = listOf(
            question.copy(id = "q1", syllabusObjectiveIds = listOf("jamb-bio-b9-o1")),
            question.copy(id = "q2", syllabusObjectiveIds = listOf("jamb-bio-b9-o2")),
            question.copy(id = "q3", syllabusObjectiveIds = listOf("jamb-bio-b9-o1", "jamb-bio-b9-o2"))
        )
        val selected = AssessmentEngine.forObjective(mappedQuestions, "jamb-bio-b9-o1")
        assertEquals(listOf("q1", "q3"), selected.map { it.id })
    }

    @Test fun objectiveIdsAreDistinctAndSorted() {
        val mappedQuestions = listOf(
            question.copy(syllabusObjectiveIds = listOf("jamb-bio-b9-o2", "jamb-bio-b9-o1")),
            question.copy(id = "q2", syllabusObjectiveIds = listOf("jamb-bio-b9-o2"))
        )
        assertEquals(listOf("jamb-bio-b9-o1", "jamb-bio-b9-o2"), AssessmentEngine.objectiveIds(mappedQuestions))
    }

    @Test fun objectiveSelectionRejectsBlankObjectiveIds() {
        try {
            AssessmentEngine.forObjective(listOf(question), " ")
            throw AssertionError("Expected a blank objective ID to be rejected")
        } catch (expected: IllegalArgumentException) {
            assertTrue(expected.message.orEmpty().contains("objective ID"))
        }
    }

    @Test fun presentedQuestionRetainsItsSyllabusTopicId() {
        val presented = AssessmentEngine.present(question, Random(7))
        assertEquals(question.topicId, presented.topicId)
    }
}

