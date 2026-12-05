package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyLearningCatalogTest {
    @Test
    fun everyBiologySyllabusUnitOpensOneMatchingBeginnerLesson() {
        val biologyTopics = LearningCatalog.topics.filter { it.subjectCode == "BIO" }
        val lessonIds = biologyTopics.map { it.id }
        val syllabusLessonIds = BiologyCurriculum.units.mapNotNull { it.lessonId }

        assertEquals("The course should provide one Biology lesson for each mapped syllabus unit.", BiologyCurriculum.units.size, biologyTopics.size)
        assertEquals("Biology lesson IDs must be unique.", lessonIds.size, lessonIds.toSet().size)
        assertEquals("Every syllabus unit must map to a unique lesson.", syllabusLessonIds.size, syllabusLessonIds.toSet().size)
        assertEquals("Every mapped syllabus lesson must exist in the learning catalogue.", syllabusLessonIds.toSet(), lessonIds.toSet())
    }

    @Test
    fun biologyLessonsContainTheMinimumElementsOfACompleteLearningExperience() {
        LearningCatalog.topics.filter { it.subjectCode == "BIO" }.forEach { topic ->
            assertTrue("${topic.id}: title is required", topic.title.isNotBlank())
            assertTrue("${topic.id}: beginner introduction is required", topic.introduction.isNotBlank())
            assertTrue("${topic.id}: learning objectives are required", topic.objectives.isNotEmpty())
            assertTrue("${topic.id}: objectives must not be blank", topic.objectives.all { it.isNotBlank() })
            assertTrue("${topic.id}: lesson sections are required", topic.sections.isNotEmpty())
            assertTrue("${topic.id}: section headings and explanations are required", topic.sections.all { it.first.isNotBlank() && it.second.isNotBlank() })
            assertTrue("${topic.id}: a retrieval-practice question is required", topic.checkQuestion.isNotBlank())
            assertTrue("${topic.id}: at least two answer options are required", topic.checkOptions.size >= 2)
            assertTrue("${topic.id}: answer options must not be blank", topic.checkOptions.all { it.isNotBlank() })
            assertTrue("${topic.id}: the correct answer index must be valid", topic.correctOption in topic.checkOptions.indices)
            assertTrue("${topic.id}: feedback must explain the answer", topic.explanation.isNotBlank())
        }
    }

    @Test
    fun cellLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-cell") ?: error("Cell lesson must exist")
        assertEquals("Each cell-lesson section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun classificationLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-classification") ?: error("Classification lesson must exist")
        assertEquals("Each classification section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every classification section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun adaptationLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-adaptation") ?: error("Adaptation lesson must exist")
        assertEquals("Each adaptation section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every adaptation teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun plantAnatomyLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-plant-anatomy") ?: error("Plant anatomy lesson must exist")
        assertEquals("Each plant anatomy section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every plant anatomy teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun nutritionLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-nutrition") ?: error("Nutrition lesson must exist")
        assertEquals("Each nutrition section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every nutrition teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun transportLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-transport") ?: error("Transport lesson must exist")
        assertEquals("Each transport section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every transport teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun respirationLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-respiration") ?: error("Respiration lesson must exist")
        assertEquals("Each respiration section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every respiration teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun excretionLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-excretion") ?: error("Excretion lesson must exist")
        assertEquals("Each excretion section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every excretion teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun supportAndMovementLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-support") ?: error("Support and movement lesson must exist")
        assertEquals("Each support and movement section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every support and movement teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun reproductionLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-reproduction") ?: error("Reproduction lesson must exist")
        assertEquals("Each reproduction section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every reproduction teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun growthLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-growth") ?: error("Growth and development lesson must exist")
        assertEquals("Each growth section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every growth teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun coordinationLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-coordination") ?: error("Coordination and homeostasis lesson must exist")
        assertEquals("Each coordination section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every coordination teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun ecologyFactorsLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-ecology-factors") ?: error("Ecology factors lesson must exist")
        assertEquals("Each ecology factors section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every ecology factors teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun ecologicalRelationshipsLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-interactions") ?: error("Ecological relationships lesson must exist")
        assertEquals("Each ecological relationships section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every ecological relationships teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun habitatsLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-habitats") ?: error("Habitats and niches lesson must exist")
        assertEquals("Each habitats section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every habitats teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun biomesLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-biomes") ?: error("Nigerian biomes lesson must exist")
        assertEquals("Each biomes section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every biomes teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun populationsLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-populations") ?: error("Population ecology lesson must exist")
        assertEquals("Each population ecology section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every population ecology teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun soilEcologyLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-soil") ?: error("Soil ecology lesson must exist")
        assertEquals("Each soil ecology section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every soil ecology teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun humanHealthEnvironmentLessonHasAValidCheckpointForEveryTeachingSection() {
        val topic = LearningCatalog.find("bio-environment") ?: error("Humans, health and environment lesson must exist")
        assertEquals("Each human health and environment section must have its own concept checkpoint.", topic.sections.size, topic.conceptChecks.size)
        assertEquals(
            "Every human health and environment teaching section must be mapped explicitly and in lesson order.",
            topic.sections.map { it.first },
            topic.conceptChecks.map { it.sectionTitle }
        )
        topic.conceptChecks.forEachIndexed { index, check ->
            assertTrue("Checkpoint ${index + 1} prompt is required", check.prompt.isNotBlank())
            assertTrue("Checkpoint ${index + 1} needs plausible answer options", check.options.size >= 4)
            assertTrue("Checkpoint ${index + 1} options must not be blank", check.options.all { it.isNotBlank() })
            assertTrue("Checkpoint ${index + 1} answer index must be valid", check.correctOption in check.options.indices)
            assertTrue("Checkpoint ${index + 1} must explain the answer", check.explanation.isNotBlank())
        }
    }

    @Test
    fun syllabusUnitsHaveLearningOutcomesAndPracticalLinks() {
        BiologyCurriculum.units.forEach { unit ->
            assertTrue("${unit.id}: title is required", unit.title.isNotBlank())
            assertTrue("${unit.id}: scope is required", unit.scope.isNotBlank())
            assertTrue("${unit.id}: measurable learning outcomes are required", unit.outcomes.isNotBlank())
            assertTrue("${unit.id}: WAEC cross-references are required", unit.waecLinks.isNotEmpty())
            assertTrue("${unit.id}: a matching lesson ID is required", unit.lessonId?.let { id -> LearningCatalog.topics.any { it.id == id } } == true)
        }
        assertTrue("The practical strand list must be available.", BiologyCurriculum.waecPracticalStrands.isNotEmpty())
    }
}
