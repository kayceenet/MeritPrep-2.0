package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyQuestionBankTest {
    @Test
    fun completeBiologyBankMaintainsBalancedCorrectOptionPositions() {
        val questions = BiologyQuestionBank.all
        assertEquals(392, questions.size)
        val distribution = questions.groupingBy { it.correctOptionIndex }.eachCount()
        assertEquals(mapOf(0 to 98, 1 to 98, 2 to 98, 3 to 98), distribution)
    }

    @Test
    fun cellBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.cellBiology
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-cell", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") ||
                question.source.startsWith("MeritPrep original supplementary practice"))
        }
    }
    @Test
    fun classificationBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.classification
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-classification", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun adaptationBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.adaptation
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-adaptation", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") || question.source.startsWith("MeritPrep original supplementary practice"))
        }
    }
    @Test
    fun plantAnatomyBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.plantAnatomy
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-plant-anatomy", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") || question.source.startsWith("MeritPrep original supplementary practice"))
        }
    }
    @Test
    fun nutritionBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.nutrition
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-nutrition", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") || question.source.startsWith("MeritPrep original supplementary practice"))
        }
    }
    @Test
    fun transportBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.transport
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-transport", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun respirationBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.respiration
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-respiration", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
            assertTrue("Every B4 practice item must map to an official objective: ${question.id}", question.syllabusObjectiveIds.isNotEmpty())
            assertEquals(
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
        }
        assertEquals(19, questions.size)
        assertEquals((1..10).map { "jamb-bio-b4-o$it" }.toSet(), questions.flatMap { it.syllabusObjectiveIds }.toSet())
        val requiredIds = (12..19).map { "bio-resp-${it.toString().padStart(3, '0')}" }
        val byId = questions.associateBy { it.id }
        assertTrue(requiredIds.all { it in byId })
        requiredIds.forEach { id ->
            val question = byId.getValue(id)
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.distractorExplanations.values.all { it.length >= 50 })
        }
    }
    @Test
    fun excretionBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.excretion
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-excretion", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun excretionBankMapsAllFiveB5RequirementGroupsAndExplainsEveryDistractor() {
        val questions = BiologyQuestionBank.excretion
        assertEquals(14, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        val expectedObjectives = mapOf(
            "bio-exc-001" to "jamb-bio-b5-o1",
            "bio-exc-002" to "jamb-bio-b5-o1",
            "bio-exc-003" to "jamb-bio-b5-o1",
            "bio-exc-004" to "jamb-bio-b5-o2",
            "bio-exc-005" to "jamb-bio-b5-o2",
            "bio-exc-006" to "jamb-bio-b5-o3",
            "bio-exc-007" to "jamb-bio-b5-o3",
            "bio-exc-008" to "jamb-bio-b5-o3",
            "bio-exc-009" to "jamb-bio-b5-o3",
            "bio-exc-010" to "jamb-bio-b5-o1",
            "bio-exc-011" to "jamb-bio-b5-o4",
            "bio-exc-012" to "jamb-bio-b5-o4",
            "bio-exc-013" to "jamb-bio-b5-o5",
            "bio-exc-014" to "jamb-bio-b5-o5"
        )
        assertEquals(expectedObjectives, questions.associate { it.id to it.syllabusObjectiveIds.single() })
        assertEquals((1..5).map { "jamb-bio-b5-o$it" }.toSet(), questions.flatMap { it.syllabusObjectiveIds }.toSet())
        questions.forEach { question ->
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue("Short feedback in ${question.id}", question.distractorExplanations.values.all { it.length >= 70 })
        }
        assertTrue(questions.any { it.id == "bio-exc-011" && it.prompt.contains("lungs", ignoreCase = true) })
        assertTrue(questions.any { it.id == "bio-exc-012" && it.prompt.contains("Sweat", ignoreCase = true) })
        assertTrue(questions.any { it.id == "bio-exc-013" && it.prompt.contains("Tannins", ignoreCase = true) })
        assertTrue(questions.any { it.id == "bio-exc-014" && it.prompt.contains("rubber", ignoreCase = true) })
    }

    @Test
    fun supportBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.support
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-support", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun reproductionBankMapsAllElevenOfficialB7OutcomesAndExplainsEveryDistractor() {
        val expectedObjectives = mapOf(
            "bio-rep-001" to "jamb-bio-b7-o1",
            "bio-rep-002" to "jamb-bio-b7-o1",
            "bio-rep-003" to "jamb-bio-b7-o1",
            "bio-rep-004" to "jamb-bio-b7-o4",
            "bio-rep-005" to "jamb-bio-b7-o4",
            "bio-rep-006" to "jamb-bio-b7-o4",
            "bio-rep-007" to "jamb-bio-b7-o9",
            "bio-rep-008" to "jamb-bio-b7-o9",
            "bio-rep-009" to "jamb-bio-b7-o8",
            "bio-rep-010" to "jamb-bio-b7-o10",
            "bio-rep-011" to "jamb-bio-b7-o2",
            "bio-rep-012" to "jamb-bio-b7-o3",
            "bio-rep-013" to "jamb-bio-b7-o5",
            "bio-rep-014" to "jamb-bio-b7-o2",
            "bio-rep-015" to "jamb-bio-b7-o3",
            "bio-rep-016" to "jamb-bio-b7-o6",
            "bio-rep-017" to "jamb-bio-b7-o6",
            "bio-rep-018" to "jamb-bio-b7-o2",
            "bio-rep-019" to "jamb-bio-b7-o3",
            "bio-rep-020" to "jamb-bio-b7-o5",
            "bio-rep-021" to "jamb-bio-b7-o6",
            "bio-rep-022" to "jamb-bio-b7-o1",
            "bio-rep-023" to "jamb-bio-b7-o8",
            "bio-rep-024" to "jamb-bio-b7-o10",
            "bio-rep-025" to "jamb-bio-b7-o10",
            "bio-rep-026" to "jamb-bio-b7-o7",
            "bio-rep-027" to "jamb-bio-b7-o8",
            "bio-rep-028" to "jamb-bio-b7-o11",
            "bio-rep-029" to "jamb-bio-b7-o11",
            "bio-rep-030" to "jamb-bio-b7-o7",
            "bio-rep-031" to "jamb-bio-b7-o7",
            "bio-rep-032" to "jamb-bio-b7-o8",
            "bio-rep-033" to "jamb-bio-b7-o8",
            "bio-rep-034" to "jamb-bio-b7-o9",
            "bio-rep-035" to "jamb-bio-b7-o9",
            "bio-rep-036" to "jamb-bio-b7-o11",
            "bio-rep-037" to "jamb-bio-b7-o11",
            "bio-rep-038" to "jamb-bio-b7-o5",
            "bio-rep-039" to "jamb-bio-b7-o6",
            "bio-rep-040" to "jamb-bio-b7-o10",
            "bio-rep-041" to "jamb-bio-b7-o11"
        )
        val questions = BiologyQuestionBank.reproduction.associateBy { it.id }
        assertEquals(expectedObjectives.keys, questions.keys)
        assertEquals((1..11).map { "jamb-bio-b7-o$it" }.toSet(), expectedObjectives.values.toSet())
        expectedObjectives.forEach { (id, objectiveId) ->
            val question = questions.getValue(id)
            assertEquals(listOf(objectiveId), question.syllabusObjectiveIds)
            assertEquals(
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
        }
    }
    @Test
    fun growthBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.growth
        assertEquals(24, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-growth", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun growthBankAssessesTheDirectJambB8Outcomes() {
        val questions = BiologyQuestionBank.growth.associateBy { it.id }
        assertTrue(
            questions.keys.containsAll(
                setOf("bio-grow-001", "bio-grow-004", "bio-grow-006", "bio-grow-023", "bio-grow-024")
            )
        )
        assertEquals(0, questions.getValue("bio-grow-023").correctOptionIndex)
        assertEquals(1, questions.getValue("bio-grow-024").correctOptionIndex)
        assertTrue(questions.getValue("bio-grow-023").explanation.contains("hypogeal"))
        assertTrue(questions.getValue("bio-grow-024").explanation.contains("oxygen"))
    }

    @Test
    fun growthBankMapsOnlyDirectJambB8QuestionsAndExplainsEveryDistractor() {
        val expectedObjectives = mapOf(
            "bio-grow-001" to "jamb-bio-b8-o1",
            "bio-grow-004" to "jamb-bio-b8-o2",
            "bio-grow-006" to "jamb-bio-b8-o4",
            "bio-grow-023" to "jamb-bio-b8-o4",
            "bio-grow-024" to "jamb-bio-b8-o3"
        )
        val questions = BiologyQuestionBank.growth.associateBy { it.id }
        val mappedQuestions = questions.filterValues { it.syllabusObjectiveIds.isNotEmpty() }
        assertEquals(expectedObjectives.keys, mappedQuestions.keys)
        expectedObjectives.forEach { (id, objectiveId) ->
            val question = questions.getValue(id)
            assertEquals(listOf(objectiveId), question.syllabusObjectiveIds)
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
        }
        assertEquals(19, questions.values.count { it.syllabusObjectiveIds.isEmpty() })
    }

    @Test
    fun coordinationBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.coordination
        assertEquals(26, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-coordination", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun coordinationBankAssessesAllFourNamedPlantHormones() {
        val questions = BiologyQuestionBank.coordination.associateBy { it.id }
        assertTrue(
            questions.keys.containsAll(
                setOf("bio-coord-011", "bio-coord-012", "bio-coord-013", "bio-coord-014")
            )
        )
        assertEquals(0, questions.getValue("bio-coord-011").correctOptionIndex)
        assertEquals(1, questions.getValue("bio-coord-012").correctOptionIndex)
        assertEquals(2, questions.getValue("bio-coord-013").correctOptionIndex)
        assertEquals(3, questions.getValue("bio-coord-014").correctOptionIndex)
        assertTrue(questions.getValue("bio-coord-011").explanation.contains("auxin", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-012").explanation.contains("gibberellin", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-013").explanation.contains("cytokinin", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-014").explanation.contains("ethylene", ignoreCase = true))
    }

    @Test
    fun coordinationBankCoversSkinNoseTongueEarAndVisionDefects() {
        val questions = BiologyQuestionBank.coordination.associateBy { it.id }
        val senseOrganIds = listOf("bio-coord-005") + (15..26).map { "bio-coord-" + it.toString().padStart(3, '0') }
        assertTrue(questions.keys.containsAll(senseOrganIds))
        assertEquals(13, senseOrganIds.size)
        val senseItems = senseOrganIds.map { questions.getValue(it) }
        assertTrue(senseItems.all { it.syllabusObjectiveIds == listOf("jamb-bio-b9-o4") })
        assertTrue(questions.getValue("bio-coord-005").explanation.contains("retina", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-015").prompt.contains("skin", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-016").prompt.contains("smell", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-017").prompt.contains("Taste", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-018").prompt.contains("sound", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-019").explanation.contains("myopia", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-020").explanation.contains("hypermetropia", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-021").explanation.contains("near vision", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-022").explanation.contains("thermoreceptors", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-023").explanation.contains("olfactory epithelium", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-024").explanation.contains("papillae", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-025").explanation.contains("semicircular canals", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-026").explanation.contains("organ of Corti", ignoreCase = true))
        assertTrue(questions.getValue("bio-coord-026").explanation.contains("basilar membrane", ignoreCase = true))
    }

    @Test
    fun coordinationBankMapsEachQuestionToJambObjectivesAndExplainsEveryDistractor() {
        val expectedObjectives = mapOf(
            "bio-coord-001" to setOf("jamb-bio-b9-o7", "jamb-bio-b9-o8"),
            "bio-coord-002" to setOf("jamb-bio-b9-o1"),
            "bio-coord-003" to setOf("jamb-bio-b9-o2"),
            "bio-coord-004" to setOf("jamb-bio-b9-o3"),
            "bio-coord-005" to setOf("jamb-bio-b9-o4"),
            "bio-coord-006" to setOf("jamb-bio-b9-o5"),
            "bio-coord-007" to setOf("jamb-bio-b9-o7"),
            "bio-coord-008" to setOf("jamb-bio-b9-o7"),
            "bio-coord-009" to setOf("jamb-bio-b9-o7"),
            "bio-coord-010" to setOf("jamb-bio-b9-o8"),
            "bio-coord-011" to setOf("jamb-bio-b9-o6"),
            "bio-coord-012" to setOf("jamb-bio-b9-o6"),
            "bio-coord-013" to setOf("jamb-bio-b9-o6"),
            "bio-coord-014" to setOf("jamb-bio-b9-o6"),
            "bio-coord-015" to setOf("jamb-bio-b9-o4"),
            "bio-coord-016" to setOf("jamb-bio-b9-o4"),
            "bio-coord-017" to setOf("jamb-bio-b9-o4"),
            "bio-coord-018" to setOf("jamb-bio-b9-o4"),
            "bio-coord-019" to setOf("jamb-bio-b9-o4"),
            "bio-coord-020" to setOf("jamb-bio-b9-o4"),
            "bio-coord-021" to setOf("jamb-bio-b9-o4"),
            "bio-coord-022" to setOf("jamb-bio-b9-o4"),
            "bio-coord-023" to setOf("jamb-bio-b9-o4"),
            "bio-coord-024" to setOf("jamb-bio-b9-o4"),
            "bio-coord-025" to setOf("jamb-bio-b9-o4"),
            "bio-coord-026" to setOf("jamb-bio-b9-o4")
        )
        val questions = BiologyQuestionBank.coordination.associateBy { it.id }
        assertEquals(expectedObjectives.keys, questions.keys)
        questions.forEach { (id, question) ->
            assertEquals(expectedObjectives.getValue(id), question.syllabusObjectiveIds.toSet())
            assertEquals(
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
        }
    }

    @Test
    fun ecologyFactorsBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.ecologyFactors
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-ecology-factors", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun ecologyInteractionsBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.ecologyInteractions
        assertEquals(11, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-interactions", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun ecologyInteractionsBankMapsAllSixOfficialJambObjectives() {
        val questions = BiologyQuestionBank.ecologyInteractions
        val expected = setOf("jamb-bio-c2-o1", "jamb-bio-c2-o2", "jamb-bio-c2-o3", "jamb-bio-c2-o4", "jamb-bio-c2-o5", "jamb-bio-c2-o6")
        assertEquals(expected, questions.flatMap { it.syllabusObjectiveIds }.toSet())
        assertTrue(questions.all { it.syllabusObjectiveIds.isNotEmpty() })
    }

    @Test
    fun habitatsBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.habitats
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-habitats", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
        val mapped = questions.filter { it.id in setOf("bio-hab-011", "bio-hab-012", "bio-hab-013", "bio-hab-014", "bio-hab-015") }
        assertEquals(5, mapped.size)
        assertEquals(setOf("jamb-bio-c3-o1", "jamb-bio-c3-o2"), mapped.flatMap { it.syllabusObjectiveIds }.toSet())
        mapped.forEach { question ->
            assertTrue(question.syllabusObjectiveIds.isNotEmpty())
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
        }
    }

    @Test
    fun legacyHabitatQuestionsRemainSupportingItemsWithSpecificDistractorFeedback() {
        val questions = BiologyQuestionBank.habitats.associateBy { it.id }
        val legacyIds = (1..10).map { "bio-hab-%03d".format(it) }.toSet()
        assertTrue(questions.keys.containsAll(legacyIds))
        legacyIds.forEach { id ->
            val question = questions.getValue(id)
            assertTrue("Supporting item should not be mislabelled as direct C3 evidence: $id", question.syllabusObjectiveIds.isEmpty())
            assertEquals(
                "Every incorrect option needs specific feedback: $id",
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue("Short feedback in $id", question.distractorExplanations.values.all { it.length >= 70 })
            assertEquals(3, question.distractorExplanations.values.distinct().size)
        }
        assertEquals(setOf("jamb-bio-c3-o1", "jamb-bio-c3-o2"),
            questions.values.flatMap { it.syllabusObjectiveIds }.toSet())
    }

    @Test
    fun habitatsLessonTeachesAndAssessesPhysiologicalOsmoregulation() {
        val objectives = JambBiologyHabitatsContent.forTopic("bio-habitats")
        val checks = objectives.flatMap { it.checks }
        val check = checks.single { it.id == "bio-habitats-14" }
        val question = BiologyQuestionBank.habitats.single { it.id == "bio-hab-015" }
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()

        assertTrue(teaching.contains("marine bony fish"))
        assertTrue(teaching.contains("ion-transport cells"))
        assertTrue(teaching.contains("gills"))
        assertTrue(teaching.contains("relatively small volume of urine"))
        assertTrue(check.question.contains("marine bony fish"))
        assertEquals(setOf(1, 2, 3), check.distractorExplanations.keys)
        assertEquals(listOf("jamb-bio-c3-o2"), question.syllabusObjectiveIds)
        assertEquals(0, question.correctOptionIndex)
        assertEquals(setOf(1, 2, 3), question.distractorExplanations.keys)
        assertTrue(question.explanation.contains("gills"))
    }

    @Test
    fun nigerianBiomesBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.nigerianBiomes
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-biomes", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun nigerianBiomesPracticeMapsOnlyDirectC4ObjectivesAndExplainsEveryDistractor() {
        val questions = BiologyQuestionBank.nigerianBiomes.associateBy { it.id }
        val expected = mapOf(
            "bio-biome-001" to listOf("jamb-bio-c4-o1", "jamb-bio-c4-o2"),
            "bio-biome-004" to listOf("jamb-bio-c4-o2"),
            "bio-biome-005" to listOf("jamb-bio-c4-o2"),
            "bio-biome-007" to listOf("jamb-bio-c4-o2"),
            "bio-biome-008" to listOf("jamb-bio-c4-o1", "jamb-bio-c4-o2"),
            "bio-biome-011" to listOf("jamb-bio-c4-o1"),
            "bio-biome-012" to listOf("jamb-bio-c4-o1"),
            "bio-biome-013" to listOf("jamb-bio-c4-o1", "jamb-bio-c4-o2"),
            "bio-biome-014" to listOf("jamb-bio-c4-o1", "jamb-bio-c4-o2")
        )
        assertEquals(14, questions.size)
        assertEquals(expected.keys, questions.filterValues { it.syllabusObjectiveIds.isNotEmpty() }.keys)
        expected.forEach { (id, objectiveIds) ->
            assertEquals(objectiveIds, questions.getValue(id).syllabusObjectiveIds)
        }
        listOf("bio-biome-002", "bio-biome-003", "bio-biome-006", "bio-biome-009", "bio-biome-010").forEach { id ->
            assertTrue(questions.getValue(id).syllabusObjectiveIds.isEmpty())
        }
        assertEquals(setOf("jamb-bio-c4-o1", "jamb-bio-c4-o2"), questions.values.flatMap { it.syllabusObjectiveIds }.toSet())
        assertTrue(questions.getValue("bio-biome-013").prompt.contains("desert biome", ignoreCase = true))
        assertTrue(questions.getValue("bio-biome-013").explanation.contains("semi-arid Sahel", ignoreCase = true))
        questions.values.forEach { question ->
            val wrongOptions = question.options.indices.filter { it != question.correctOptionIndex }
            assertEquals(wrongOptions.toSet(), question.distractorExplanations.keys)
            assertEquals(3, question.distractorExplanations.values.distinct().size)
            assertTrue(question.distractorExplanations.values.all { it.length >= 70 })
        }
    }

    @Test
    fun populationsBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.populations
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-populations", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun soilBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.soil
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-soil", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun humanEnvironmentBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.humanEnvironment
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-environment", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun variationBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.variation
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-variation", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun heredityBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.heredity
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-heredity", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun heredityQuizAssessesRecombinantInsulinInterferonAndEnzymeApplications() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val insulinProcess = questions.getValue("bio-her-015")
        val insulinQuality = questions.getValue("bio-her-016")
        val interferon = questions.getValue("bio-her-017")
        val enzyme = questions.getValue("bio-her-018")

        assertTrue(insulinProcess.prompt.contains("recombinant human insulin"))
        assertTrue(insulinProcess.options[insulinProcess.correctOptionIndex].contains("expression vector"))
        assertTrue(insulinQuality.options[insulinQuality.correctOptionIndex].contains("Purification"))
        assertTrue(interferon.options[interferon.correctOptionIndex].contains("immune-signalling"))
        assertTrue(enzyme.options[enzyme.correctOptionIndex].contains("replace or supplement"))
        listOf(insulinProcess, insulinQuality, interferon, enzyme).forEach { question ->
            assertEquals("bio-heredity", question.topicId)
            assertTrue(question.explanation.isNotBlank())
            assertTrue(question.source.contains("Recombinant"))
        }
    }

    @Test
    fun heredityJambD2QuestionSetMapsAllElevenOutcomesAndExplainsEveryDistractor() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val expectedObjectives = (1..11).map { "jamb-bio-d2-o$it" }.toSet()
        val legacyIds = (1..18).map { "bio-her-%03d".format(it) }.toSet()
        val addedIds = (19..51).map { "bio-her-%03d".format(it) }.toSet()

        assertEquals(51, questions.size)
        assertEquals(legacyIds + addedIds, questions.keys)
        assertEquals(expectedObjectives, questions.values.flatMap { it.syllabusObjectiveIds }.toSet())

        val expectedAddedMappings = mapOf(
            "bio-her-019" to "jamb-bio-d2-o1",
            "bio-her-020" to "jamb-bio-d2-o2",
            "bio-her-021" to "jamb-bio-d2-o3",
            "bio-her-022" to "jamb-bio-d2-o4",
            "bio-her-023" to "jamb-bio-d2-o5",
            "bio-her-024" to "jamb-bio-d2-o6",
            "bio-her-025" to "jamb-bio-d2-o7",
            "bio-her-026" to "jamb-bio-d2-o8",
            "bio-her-027" to "jamb-bio-d2-o8",
            "bio-her-028" to "jamb-bio-d2-o9",
            "bio-her-029" to "jamb-bio-d2-o9",
            "bio-her-030" to "jamb-bio-d2-o11",
            "bio-her-031" to "jamb-bio-d2-o1",
            "bio-her-032" to "jamb-bio-d2-o6",
            "bio-her-033" to "jamb-bio-d2-o7",
            "bio-her-034" to "jamb-bio-d2-o2",
            "bio-her-035" to "jamb-bio-d2-o2",
            "bio-her-036" to "jamb-bio-d2-o9",
            "bio-her-037" to "jamb-bio-d2-o9",
            "bio-her-038" to "jamb-bio-d2-o5",
            "bio-her-039" to "jamb-bio-d2-o5",
            "bio-her-040" to "jamb-bio-d2-o5",
            "bio-her-041" to "jamb-bio-d2-o5",
            "bio-her-042" to "jamb-bio-d2-o3",
            "bio-her-043" to "jamb-bio-d2-o3",
            "bio-her-044" to "jamb-bio-d2-o4",
            "bio-her-045" to "jamb-bio-d2-o4",
            "bio-her-046" to "jamb-bio-d2-o6",
            "bio-her-047" to "jamb-bio-d2-o6",
            "bio-her-048" to "jamb-bio-d2-o7",
            "bio-her-049" to "jamb-bio-d2-o7",
            "bio-her-050" to "jamb-bio-d2-o8",
            "bio-her-051" to "jamb-bio-d2-o8"
        )
        expectedAddedMappings.forEach { (id, objective) ->
            assertEquals("Incorrect direct D2 mapping: $id", listOf(objective), questions.getValue(id).syllabusObjectiveIds)
        }
        assertEquals(listOf("jamb-bio-d2-o1"), questions.getValue("bio-her-010").syllabusObjectiveIds)

        questions.values.forEach { question ->
            assertTrue("Missing objective mapping: ${question.id}", question.syllabusObjectiveIds.isNotEmpty())
            assertEquals(
                "Every incorrect option needs its own rationale: ${question.id}",
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue("Short answer explanation: ${question.id}", question.explanation.length >= 70)
            assertTrue("Short distractor rationale: ${question.id}", question.distractorExplanations.values.all { it.length >= 60 })
            assertFalse(question.isVerified)
        }
        (15..18).forEach { number ->
            assertEquals(listOf("jamb-bio-d2-o10"), questions.getValue("bio-her-%03d".format(number)).syllabusObjectiveIds)
        }
    }

    @Test
    fun heredityOutcomeFiveDirectlyAssessesObservedExpectedReplicateAndControlledData() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val observed = questions.getValue("bio-her-038")
        val expected = questions.getValue("bio-her-039")
        val replicate = questions.getValue("bio-her-040")
        val controls = questions.getValue("bio-her-041")
        assertTrue(observed.prompt.contains("76 purple-flowered"))
        assertTrue(observed.explanation.contains("finite sample") && observed.explanation.contains("differ by chance"))
        assertTrue(expected.explanation.contains("160 ÷ 4 = 40"))
        assertTrue(replicate.prompt.contains("cob A") && replicate.prompt.contains("cob B"))
        assertTrue(replicate.explanation.contains("81:27"))
        assertTrue(controls.options[controls.correctOptionIndex].contains("same controlled conditions"))
        listOf(observed, expected, replicate, controls).forEach { question ->
            assertEquals(listOf("jamb-bio-d2-o5"), question.syllabusObjectiveIds)
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
        }
    }

    @Test
    fun heredityOutcomesThreeAndFourAssessMeioticSegregationAndRandomGameteUnion() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val segregation = questions.getValue("bio-her-042")
        val crossingOver = questions.getValue("bio-her-043")
        val gametes = questions.getValue("bio-her-044")
        val zygote = questions.getValue("bio-her-045")
        assertTrue(segregation.explanation.contains("one allele, A or a"))
        assertTrue(crossingOver.explanation.contains("prophase I"))
        assertTrue(crossingOver.explanation.contains("distinct from random fertilisation"))
        assertTrue(gametes.options[gametes.correctOptionIndex].contains("AB, Ab, aB and ab"))
        assertTrue(zygote.explanation.contains("AaBb"))
        listOf(segregation, crossingOver).forEach {
            assertEquals(listOf("jamb-bio-d2-o3"), it.syllabusObjectiveIds)
        }
        listOf(gametes, zygote).forEach {
            assertEquals(listOf("jamb-bio-d2-o4"), it.syllabusObjectiveIds)
        }
        listOf(segregation, crossingOver, gametes, zygote).forEach { question ->
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
        }
    }

    @Test
    fun heredityOutcomesSixAndSevenAssessBreedingApplicationAndInbreedingTradeoffs() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val livestockPlan = questions.getValue("bio-her-046")
        val breedingEvidence = questions.getValue("bio-her-047")
        val inbreedingRisk = questions.getValue("bio-her-048")
        val plantLine = questions.getValue("bio-her-049")

        assertTrue(livestockPlan.prompt.contains("heat tolerance") && livestockPlan.prompt.contains("milk yield"))
        assertTrue(livestockPlan.explanation.contains("Parentage records"))
        assertTrue(breedingEvidence.prompt.contains("parasite resistance"))
        assertTrue(breedingEvidence.explanation.contains("comparable conditions"))
        assertTrue(inbreedingRisk.prompt.contains("fertility has declined"))
        assertTrue(inbreedingRisk.explanation.contains("inbreeding depression"))
        assertTrue(plantLine.prompt.contains("self-pollinates"))
        assertTrue(plantLine.explanation.contains("increases homozygosity"))

        listOf(livestockPlan, breedingEvidence).forEach {
            assertEquals(listOf("jamb-bio-d2-o6"), it.syllabusObjectiveIds)
        }
        listOf(inbreedingRisk, plantLine).forEach {
            assertEquals(listOf("jamb-bio-d2-o7"), it.syllabusObjectiveIds)
        }
        listOf(livestockPlan, breedingEvidence, inbreedingRisk, plantLine).forEach { question ->
            assertEquals(question.options.indices.filter { it != question.correctOptionIndex }.toSet(), question.distractorExplanations.keys)
            assertTrue(question.explanation.length >= 70)
            assertTrue(question.distractorExplanations.values.all { it.length >= 60 })
        }
    }

    @Test
    fun heredityOutcomeEightAssessesGmoBiosafetyGeneTherapyEvidenceAndGermlineEthics() {
        val questions = BiologyQuestionBank.heredity.associateBy { it.id }
        val gmo = questions.getValue("bio-her-026")
        val somatic = questions.getValue("bio-her-027")
        val evidence = questions.getValue("bio-her-050")
        val germline = questions.getValue("bio-her-051")

        assertTrue(gmo.explanation.contains("Biosafety assessment is case-specific"))
        assertTrue(somatic.prompt.contains("somatic gene therapy"))
        assertTrue(evidence.prompt.contains("target protein increased"))
        assertTrue(evidence.explanation.contains("off-target effects"))
        assertTrue(germline.explanation.contains("transmitted to descendants"))
        assertTrue(germline.explanation.contains("consent"))

        listOf(gmo, somatic, evidence, germline).forEach { question ->
            assertEquals(listOf("jamb-bio-d2-o8"), question.syllabusObjectiveIds)
            assertEquals(
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.explanation.length >= 70)
            assertTrue(question.distractorExplanations.values.all { it.length >= 60 })
        }
    }

    @Test
    fun biotechnologyBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.biotechnology
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-biotechnology", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") || question.source.startsWith("MeritPrep original supplementary practice"))
        }
    }
    @Test
    fun evolutionTheoryBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.evolutionTheory
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-evolution-theory", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }
    @Test
    fun evolutionEvidenceBankHasUniqueIdsAndValidKeys() {
        val questions = BiologyQuestionBank.evolutionEvidence
        assertTrue(questions.size >= 10)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals("bio-evolution-evidence", question.topicId)
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.options.size >= 4)
            assertTrue(question.correctOptionIndex in question.options.indices)
            assertTrue(question.explanation.isNotBlank())
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item"))
        }
    }

    @Test
    fun completeBankHasNoDuplicatePromptsOrRepeatedOptionsWithinAnItem() {
        val questions = BiologyQuestionBank.all
        assertEquals(392, questions.size)
        assertEquals(questions.size, questions.map { it.prompt.trim().lowercase() }.toSet().size)
        questions.forEach { question ->
            assertTrue(question.options.all { it.isNotBlank() })
            assertEquals(
                "Repeated distractor in ${question.id}",
                question.options.size,
                question.options.map { it.trim().lowercase() }.toSet().size
            )
        }
    }


    @Test
    fun evolutionTheoryPracticeMapsOnlyDirectJambE1Statements() {
        val questions = BiologyQuestionBank.evolutionTheory.associateBy { it.id }
        val expected = mapOf(
            "bio-evo-t-001" to "jamb-bio-e1-o1",
            "bio-evo-t-002" to "jamb-bio-e1-o2",
            "bio-evo-t-003" to "jamb-bio-e1-o2",
            "bio-evo-t-010" to "jamb-bio-e1-o1"
        )
        assertEquals(expected.keys, questions.filterValues { it.syllabusObjectiveIds.isNotEmpty() }.keys)
        expected.forEach { (id, objective) ->
            assertEquals(listOf(objective), questions.getValue(id).syllabusObjectiveIds)
        }
        assertEquals(setOf("jamb-bio-e1-o1", "jamb-bio-e1-o2"), questions.values.flatMap { it.syllabusObjectiveIds }.toSet())
        assertTrue((4..9).all { questions.getValue("bio-evo-t-%03d".format(it)).syllabusObjectiveIds.isEmpty() })
    }

    @Test
    fun evolutionEvidencePracticeMapsAllFourJambE2ObjectivesWithoutOverclaimingBiogeography() {
        val questions = BiologyQuestionBank.evolutionEvidence.associateBy { it.id }
        val expected = mapOf(
            "bio-evo-e-001" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-002" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-003" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-004" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-005" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o4"),
            "bio-evo-e-007" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-008" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o2"),
            "bio-evo-e-009" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o3"),
            "bio-evo-e-010" to listOf("jamb-bio-e2-o1", "jamb-bio-e2-o3")
        )
        assertEquals(expected.keys, questions.filterValues { it.syllabusObjectiveIds.isNotEmpty() }.keys)
        expected.forEach { (id, objectives) ->
            assertEquals(objectives, questions.getValue(id).syllabusObjectiveIds)
        }
        assertTrue(questions.getValue("bio-evo-e-006").syllabusObjectiveIds.isEmpty())
        val trendsItem = questions.getValue("bio-evo-e-010")
        assertTrue(trendsItem.prompt.contains("plants and animals", ignoreCase = true))
        listOf("vascular tissues", "seeds", "flowers", "branching histories").forEach { term ->
            assertTrue("Evolutionary-trends item is missing: $term", trendsItem.explanation.contains(term, ignoreCase = true))
        }
        assertEquals(
            setOf("jamb-bio-e2-o1", "jamb-bio-e2-o2", "jamb-bio-e2-o3", "jamb-bio-e2-o4"),
            questions.values.flatMap { it.syllabusObjectiveIds }.toSet()
        )
    }

    @Test
    fun ecologyFactorsPracticeMapsAllThreeJambC1Objectives() {
        val questions = BiologyQuestionBank.ecologyFactors.associateBy { it.id }
        val expected = mapOf(
            "bio-eco-f-003" to "jamb-bio-c1-o1",
            "bio-eco-f-004" to "jamb-bio-c1-o2",
            "bio-eco-f-005" to "jamb-bio-c1-o2",
            "bio-eco-f-006" to "jamb-bio-c1-o1",
            "bio-eco-f-007" to "jamb-bio-c1-o3",
            "bio-eco-f-008" to "jamb-bio-c1-o1",
            "bio-eco-f-009" to "jamb-bio-c1-o2",
            "bio-eco-f-010" to "jamb-bio-c1-o2",
            "bio-eco-f-011" to "jamb-bio-c1-o1",
            "bio-eco-f-012" to "jamb-bio-c1-o2",
            "bio-eco-f-013" to "jamb-bio-c1-o3"
        )
        assertEquals(expected.keys, questions.filterValues { it.syllabusObjectiveIds.isNotEmpty() }.keys)
        expected.forEach { (id, objective) ->
            assertEquals(listOf(objective), questions.getValue(id).syllabusObjectiveIds)
        }
        assertEquals(setOf("jamb-bio-c1-o1", "jamb-bio-c1-o2", "jamb-bio-c1-o3"), questions.values.flatMap { it.syllabusObjectiveIds }.toSet())
        assertTrue(questions.getValue("bio-eco-f-001").syllabusObjectiveIds.isEmpty())
        assertTrue(questions.getValue("bio-eco-f-002").syllabusObjectiveIds.isEmpty())
    }

    @Test
    fun correctAnswerPositionsAreBalancedAcrossTheCompleteBank() {
        val questions = BiologyQuestionBank.all
        val counts = questions.groupingBy { it.correctOptionIndex }.eachCount()

        assertEquals(setOf(0, 1, 2, 3), counts.keys)
        val frequencies = (0..3).map { counts[it] ?: 0 }
        assertTrue(
            "Correct answers should be distributed evenly across A-D",
            frequencies.maxOrNull()!! - frequencies.minOrNull()!! <= 1
        )
    }

    @Test
    fun anatomyQuestionsAreMappedToTheirRelevantBiologyTopics() {
        assertTrue(BiologyQuestionBank.plantAnatomy.any { it.id == "bio-plant-007" && it.prompt.contains("root", ignoreCase = true) })
        assertTrue(BiologyQuestionBank.plantAnatomy.any { it.id == "bio-plant-008" && it.prompt.contains("dicot stem", ignoreCase = true) })
        assertTrue(BiologyQuestionBank.nutrition.any { it.id == "bio-nut-011" && it.prompt.contains("villi", ignoreCase = true) })
        assertTrue(BiologyQuestionBank.respiration.any { it.id == "bio-resp-011" && it.prompt.contains("alveoli", ignoreCase = true) })
        assertFalse(BiologyQuestionBank.plantAnatomy.any { it.prompt.contains("alveoli", ignoreCase = true) || it.prompt.contains("villi", ignoreCase = true) })
    }

    @Test
    fun selectedBiologyItemsUseTopicRelevantDistractors() {
        val photosynthesis = BiologyQuestionBank.nutrition.first { it.id == "bio-nut-010" }
        assertEquals(setOf("Light intensity", "Temperature", "Carbon dioxide concentration", "Water availability"), photosynthesis.options.toSet())

        val habitat = BiologyQuestionBank.all.first { it.id == "bio-hab-001" }
        assertTrue(habitat.options.any { it.contains("niche", ignoreCase = true) })
        assertTrue(habitat.options.any { it.contains("community", ignoreCase = true) })

        val porosity = BiologyQuestionBank.all.first { it.id == "bio-soil-005" }
        assertTrue(porosity.options.any { it.contains("bulk volume", ignoreCase = true) })
        assertTrue(porosity.options.any { it.contains("water", ignoreCase = true) })
    }

    @Test
    fun classificationQuestionsAssessDistinctCoreConceptsWithoutCommonMisconceptions() {
        val fungi = BiologyQuestionBank.classification.first { it.id == "bio-class-004" }
        assertTrue(fungi.options.any { it.contains("absorption", ignoreCase = true) })
        assertTrue(fungi.options.any { it.contains("chitin", ignoreCase = true) })

        val viruses = BiologyQuestionBank.classification.first { it.id == "bio-class-005" }
        assertTrue(viruses.explanation.contains("DNA or RNA", ignoreCase = true))
        assertTrue(viruses.explanation.contains("host-cell", ignoreCase = true))

        val identification = BiologyQuestionBank.classification.first { it.id == "bio-class-008" }
        assertTrue(identification.explanation.contains("Classification", ignoreCase = true))
        assertTrue(identification.explanation.contains("nomenclature", ignoreCase = true))

        val scientificNames = BiologyQuestionBank.classification.first { it.id == "bio-class-009" }
        assertTrue(scientificNames.options.any { it.contains("specific epithet", ignoreCase = true) })
    }

    @Test
    fun biotechnologyQuestionsRemainSupplementaryAndDoNotClaimAnAbsentJambD3Topic() {
        val questions = BiologyQuestionBank.biotechnology.associateBy { it.id }
        assertEquals(14, questions.size)
        assertTrue(questions.values.all { it.syllabusObjectiveIds.isEmpty() })

        val feedbackIds = setOf(
            "bio-bio-tech-001", "bio-bio-tech-002", "bio-bio-tech-003",
            "bio-bio-tech-005", "bio-bio-tech-006", "bio-bio-tech-011",
            "bio-bio-tech-012", "bio-bio-tech-013", "bio-bio-tech-014"
        )
        feedbackIds.forEach { id ->
            val question = questions.getValue(id)
            assertEquals(
                question.options.indices.filter { it != question.correctOptionIndex }.toSet(),
                question.distractorExplanations.keys
            )
            assertTrue(question.explanation.length >= 70)
            assertTrue(question.distractorExplanations.values.all { it.length >= 60 })
            assertFalse(question.isVerified)
            assertTrue(question.source.startsWith("MeritPrep original practice item") ||
                question.source.startsWith("MeritPrep original supplementary practice"))
        }

        val newApplicationItems = listOf("bio-bio-tech-011", "bio-bio-tech-012", "bio-bio-tech-013", "bio-bio-tech-014")
        val applicationEvidence = newApplicationItems.map {
            questions.getValue(it).prompt + " " + questions.getValue(it).options.joinToString(" ") + " " + questions.getValue(it).explanation
        }.joinToString(" ").lowercase()
        listOf("cassava", "polymerase chain reaction", "pharmaceutical", "lactase").forEach {
            assertTrue("Missing supplementary application evidence: $it", applicationEvidence.contains(it))
        }
        assertTrue(newApplicationItems.all {
            questions.getValue(it).source.contains("supplementary", ignoreCase = true)
        })
    }
}