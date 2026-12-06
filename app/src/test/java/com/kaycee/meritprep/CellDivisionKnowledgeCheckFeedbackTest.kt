package com.kaycee.meritprep

import org.junit.Assert.assertTrue
import org.junit.Test

class CellDivisionKnowledgeCheckFeedbackTest {
    @Test
    fun everyCellDivisionQuestionHasSpecificFeedbackForEachDistractor() {
        val ids = (11..22).map { "bio-grow-${it.toString().padStart(3, '0')}" }
        val questions = BiologyQuestionBank.all.filter { it.id in ids }.associateBy { it.id }

        assertTrue("All twelve cell-division questions must exist", questions.keys.containsAll(ids))
        ids.forEach { id ->
            val question = questions.getValue(id)
            assertTrue(
                "Incomplete distractor feedback for $id",
                CellDivisionQuestionFeedback.hasCompleteCoverage(
                    id,
                    question.options.size,
                    question.correctOptionIndex
                )
            )
            question.options.indices
                .filter { it != question.correctOptionIndex }
                .forEach { optionIndex ->
                    assertTrue(
                        CellDivisionQuestionFeedback.explanation(id, optionIndex).isNotBlank()
                    )
                }
        }
    }
}
