package com.kaycee.meritprep.data

import kotlin.random.Random

data class PresentedQuestion(
    val questionId: String,
    val topicId: String,
    val prompt: String,
    val options: List<String>,
    val correctPresentedIndex: Int,
    val explanation: String,
    val syllabusObjectiveIds: List<String> = emptyList(),
    val distractorExplanations: Map<Int, String> = emptyMap()
)

data class AssessmentResult(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val percentage: Int,
    val answers: List<AnswerRecord>
)

object AssessmentEngine {
    fun objectiveIds(questions: List<AssessmentQuestion>): List<String> =
        questions.flatMap { it.syllabusObjectiveIds }.distinct().sorted()

    fun forObjective(
        questions: List<AssessmentQuestion>,
        objectiveId: String
    ): List<AssessmentQuestion> {
        require(objectiveId.isNotBlank()) { "A syllabus objective ID is required." }
        return questions.filter { objectiveId in it.syllabusObjectiveIds }
    }

    fun present(question: AssessmentQuestion, random: Random = Random.Default): PresentedQuestion {
        val indexed = question.options.mapIndexed { index, value -> index to value }.shuffled(random)
        val correctIndex = indexed.indexOfFirst { it.first == question.correctOptionIndex }
        return PresentedQuestion(
            questionId = question.id,
            topicId = question.topicId,
            prompt = question.prompt,
            options = indexed.map { it.second },
            correctPresentedIndex = correctIndex,
            explanation = question.explanation,
            syllabusObjectiveIds = question.syllabusObjectiveIds,
            distractorExplanations = indexed.mapIndexedNotNull { presentedIndex, (originalIndex, _) ->
                question.distractorExplanations[originalIndex]?.let { presentedIndex to it }
            }.toMap()
        )
    }

    fun score(
        questions: List<PresentedQuestion>,
        selectedIndices: Map<String, Int>
    ): AssessmentResult {
        val answers = questions.map { question ->
            val selected = selectedIndices[question.questionId] ?: -1
            AnswerRecord(
                questionId = question.questionId,
                selectedOptionIndex = selected,
                isCorrect = selected == question.correctPresentedIndex
            )
        }
        val correct = answers.count { it.isCorrect }
        val total = questions.size
        return AssessmentResult(
            totalQuestions = total,
            correctAnswers = correct,
            percentage = if (total == 0) 0 else (correct * 100) / total,
            answers = answers
        )
    }
}
