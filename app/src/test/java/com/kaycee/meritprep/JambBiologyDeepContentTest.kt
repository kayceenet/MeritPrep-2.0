package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class JambBiologyDeepContentTest {
    @Test
    fun livingOrganismsCoversEveryJambCandidateObjectiveWithIndependentChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-cell")

        assertEquals(5, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 2 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(listOf(4, 6, 4, 2, 3), objectives.map { it.checks.size })
        assertEquals(19, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective -> objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } } })
        assertTrue(objectives.all { objective -> objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices } })
    }

    @Test
    fun coreCellBiologyDistractorFeedbackExplainsEveryWrongOptionSpecifically() {
        val checks = JambBiologyDeepContent.forTopic("bio-cell").flatMap { it.checks }
        assertEquals(19, checks.size)
        assertEquals(57, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun cellLessonCoversFiveObjectivesAndEveryTeachingPointIsAssessed() {
        val objectives = JambBiologyDeepContent.forTopic("bio-cell")
        assertEquals(5, objectives.size)
        assertEquals(17, objectives.sumOf { it.points.size })
        val checks = objectives.flatMap { it.checks }
        assertEquals(19, checks.size)
        assertEquals(57, checks.sumOf { it.distractorExplanations.size })
        assertEquals(19, checks.map { it.id }.toSet().size)

        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() && objective.points.isNotEmpty() &&
                objective.traps.isNotEmpty() && objective.checks.isNotEmpty() &&
                objective.points.all { point ->
                    point.heading.isNotBlank() && point.teaching.length >= 250 &&
                        point.example.isNotBlank() && point.examFocus.isNotBlank()
                } &&
                objective.points.indices.all { index -> objective.checks.any { it.pointIndex == index } } &&
                objective.checks.all { check ->
                    check.pointIndex != null && check.pointIndex in objective.points.indices &&
                        check.options.size == 4 && check.options.toSet().size == 4 &&
                        check.answer in check.options.indices &&
                        check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
                }
        })
    }

    @Test
    fun cellTheoryAndProkaryoticOrganisationAreTaughtExplicitly() {
        val objectives = JambBiologyDeepContent.forTopic("bio-cell")
        assertEquals(17, objectives.sumOf { it.points.size })
        val cellPoints = objectives[1].points
        val theory = cellPoints.first { it.heading.contains("Cell theory", ignoreCase = true) }
        val prokaryote = cellPoints.first { it.heading.contains("Prokaryotic", ignoreCase = true) }
        assertTrue(theory.teaching.contains("pre-existing cells", ignoreCase = true))
        assertTrue(theory.teaching.contains("Viruses are acellular", ignoreCase = true))
        assertTrue(theory.teaching.contains("DNA", ignoreCase = true))
        assertTrue(prokaryote.teaching.contains("nucleoid", ignoreCase = true))
        assertTrue(prokaryote.teaching.contains("70S", ignoreCase = true))
        assertTrue(prokaryote.teaching.contains("peptidoglycan", ignoreCase = true))
        assertTrue(prokaryote.teaching.contains("plasmids", ignoreCase = true))
    }

    @Test
    fun objectiveChecksHaveUniqueStableIds() {
        val ids = listOf("bio-cell", "bio-classification", "bio-adaptation", "bio-plant-anatomy", "bio-nutrition", "bio-transport", "bio-respiration", "bio-excretion", "bio-support", "bio-reproduction", "bio-growth", "bio-coordination", "bio-ecology-factors", "bio-interactions", "bio-habitats", "bio-biomes", "bio-populations", "bio-soil", "bio-environment", "bio-variation", "bio-evolution-evidence")
            .flatMap { JambBiologyDeepContent.forTopic(it) }
            .flatMap { it.checks }
            .map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun classificationAndDiversityUnitCoversItsSyllabusDomainsWithIndependentConceptChecksAndDistractorFeedback() {
        val objectives = JambBiologyDeepContent.forTopic("bio-classification")

        assertEquals(10, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 2 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() && it.pointIndex != null && it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() && it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun tapewormDescriptionDistinguishesProglottidsFromAnnelidMetamericSegmentation() {
        val objective = JambBiologyDeepContent.forTopic("bio-classification")
            .flatMap { it.points }
            .first { it.heading == "From simple body plans to segmented animals" }
        assertTrue(objective.teaching.contains("Platyhelminthes"))
        assertTrue(objective.teaching.contains("strobila"))
        assertTrue(objective.teaching.contains("proglottids"))
        assertTrue(objective.teaching.contains("not the true metameric segments"))
        assertTrue(objective.teaching.contains("lacks a digestive tract"))
        assertTrue(objective.examFocus.contains("proglottids"))
        assertTrue(objective.examFocus.contains("true metameric segmentation"))
    }

    @Test
    fun classificationAndDiversityDistractorFeedbackIsSpecificForEveryWrongOption() {
        val objectives = JambBiologyDeepContent.forTopic("bio-classification")
        val checks = objectives.flatMap { it.checks }

        assertEquals(10, objectives.size)
        assertEquals(20, objectives.sumOf { it.points.size })
        assertEquals(30, checks.size)
        assertTrue(checks.all { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            check.distractorExplanations.keys == wrongOptions.toSet() &&
                check.distractorExplanations.values.all { feedback ->
                    feedback.length >= 70 &&
                        !feedback.contains("is not the correct answer", ignoreCase = true) &&
                        !feedback.trim().equals(check.explanation.trim(), ignoreCase = true)
                } &&
                check.distractorExplanations.values.distinct().size == wrongOptions.size
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            }
        })
    }

    @Test
    fun adaptationUnitCoversJambObjectivesAndIndependentChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-adaptation")

        assertEquals(5, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 2 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(16, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }


    @Test
    fun adaptationDistractorFeedbackIsSpecificAndExplainsEveryWrongOption() {
        val checks = JambBiologyDeepContent.forTopic("bio-adaptation").flatMap { it.checks }
        assertEquals(16, checks.size)
        assertEquals(48, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback merely repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun plantAndMammalianStructureUnitCoversFiveObjectivesAndConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-plant-anatomy")

        assertEquals(5, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(15, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun plantAnatomyDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-plant-anatomy").flatMap { it.checks }
        assertEquals(15, checks.size)
        assertEquals(45, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun nutritionUnitCoversSixObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-nutrition")

        assertEquals(6, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(27, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }


    @Test
    fun nutritionDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-nutrition").flatMap { it.checks }
        assertEquals(18, checks.size)
        assertEquals(54, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback merely repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun transportUnitCoversSevenObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-transport")

        assertEquals(7, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(21, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }


    @Test
    fun transportDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-transport").flatMap { it.checks }
        assertEquals(21, checks.size)
        assertEquals(63, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback merely repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun respirationUnitCoversNineObjectiveGroupsAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-respiration")

        assertEquals(9, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(18, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        val ids = objectives.flatMap { it.checks }.map { it.id }.toSet()
        assertTrue((19..27).all { "bio-resp-${it.toString().padStart(2, '0')}" in ids })
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()
        listOf("guard cells", "abscisic acid", "soda lime", "limewater", "heat", "yeast", "sugar solution", "ethanol", "carbon dioxide").forEach {
            assertTrue("Missing respiration teaching evidence: $it", teaching.contains(it))
        }
    }

    @Test
    fun excretionUnitCoversFiveSyllabusObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-excretion")

        assertEquals(5, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(15, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun supportAndMovementUnitCoversNineSyllabusObjectivesAndIndependentChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-support")

        assertEquals(9, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(27, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        assertTrue(objectives.flatMap { it.checks }.all { check ->
            check.distractorExplanations.size == 3 &&
                check.distractorExplanations.values.distinct().size == 3 &&
                check.distractorExplanations.values.all { feedback ->
                    feedback.length >= 35 &&
                        !feedback.contains("is not the correct answer") &&
                        !feedback.endsWith(check.explanation)
                }
        })
    }

    @Test
    fun heredityUnitCoversTenObjectivesAndEveryTeachingPointIsAssessed() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        assertEquals(10, objectives.size)
        assertEquals(22, objectives.sumOf { it.points.size })
        val checks = objectives.flatMap { it.checks }
        assertEquals(36, checks.size)
        assertEquals(36, checks.map { it.id }.toSet().size)
        assertEquals(108, checks.sumOf { it.distractorExplanations.size })
        val recombinantProductsCheck = checks.single { it.id == "bio-heredity-24" }
        assertEquals(0, recombinantProductsCheck.pointIndex)
        val namedProductsAnswer = recombinantProductsCheck.options[recombinantProductsCheck.answer].lowercase()
        assertTrue(namedProductsAnswer.contains("insulin"))
        assertTrue(namedProductsAnswer.contains("interferons"))
        assertTrue(namedProductsAnswer.contains("therapeutic enzymes"))

        val chromosomePairCheck = checks.single { it.id == "bio-heredity-33" }
        assertEquals(0, chromosomePairCheck.pointIndex)
        assertTrue(chromosomePairCheck.options[chromosomePairCheck.answer].contains("Homologous chromosomes"))
        val reductionDivisionCheck = checks.single { it.id == "bio-heredity-34" }
        assertEquals(1, reductionDivisionCheck.pointIndex)
        assertTrue(reductionDivisionCheck.options[reductionDivisionCheck.answer].contains("meiosis I"))
        val independentAssortmentCheck = checks.single { it.id == "bio-heredity-35" }
        assertEquals(0, independentAssortmentCheck.pointIndex)
        assertTrue(independentAssortmentCheck.explanation.contains("2³ = 8"))
        val linkageCheck = checks.single { it.id == "bio-heredity-36" }
        assertEquals(0, linkageCheck.pointIndex)
        assertTrue(linkageCheck.question.contains("genes are close together", ignoreCase = true))
        assertTrue(linkageCheck.explanation.contains("crossing over", ignoreCase = true))
        
        val randomFertilisationCheck = checks.single { it.id == "bio-heredity-26" }
        assertEquals(1, randomFertilisationCheck.pointIndex)
        val randomFertilisationAnswer = randomFertilisationCheck.options[randomFertilisationCheck.answer].lowercase()
        assertTrue(randomFertilisationAnswer.contains("random union"))
        assertTrue(randomFertilisationAnswer.contains("genetically varied gametes"))

        val breedingComparisonCheck = checks.single { it.id == "bio-heredity-27" }
        assertEquals(2, breedingComparisonCheck.pointIndex)
        val breedingComparisonAnswer = breedingComparisonCheck.options[breedingComparisonCheck.answer].lowercase()
        assertTrue(breedingComparisonAnswer.contains("homozygosity"))
        assertTrue(breedingComparisonAnswer.contains("heterozygosity"))
        assertTrue(breedingComparisonAnswer.contains("harmful recessive alleles"))

        val biosafetyCheck = checks.single { it.id == "bio-heredity-28" }
        assertEquals(1, biosafetyCheck.pointIndex)
        val biosafetyAnswer = biosafetyCheck.options[biosafetyCheck.answer].lowercase()
        assertTrue(biosafetyAnswer.contains("gene flow"))
        assertTrue(biosafetyAnswer.contains("non-target effects"))
        assertTrue(biosafetyAnswer.contains("monitoring"))

        val dihybridTeaching = objectives[9].points[1].teaching
        assertTrue(dihybridTeaching.contains("calculate ratios or probabilities when requested"))
        assertFalse(dihybridTeaching.contains("formal probability computation is not required"))

        val dihybridCheck = checks.single { it.id == "bio-heredity-32" }
        assertEquals(1, dihybridCheck.pointIndex)
        assertTrue(dihybridCheck.question.contains("AaBb × AaBb"))
        assertTrue(dihybridCheck.options[dihybridCheck.answer].contains("9:3:3:1"))
        assertTrue(dihybridCheck.explanation.contains("independently"))

        val rootTipPracticalCheck = checks.single { it.id == "bio-heredity-31" }
        assertEquals(2, rootTipPracticalCheck.pointIndex)
        assertTrue(rootTipPracticalCheck.question.contains("onion root-tip slide"))
        assertTrue(rootTipPracticalCheck.options[rootTipPracticalCheck.answer].contains("meristematic cells"))
        assertTrue(rootTipPracticalCheck.explanation.contains("chromosomes condense"))

        val breedingDataCheck = checks.single { it.id == "bio-heredity-30" }
        assertEquals(1, breedingDataCheck.pointIndex)
        assertTrue(breedingDataCheck.question.contains("48 are tall and 52 are short"))
        assertTrue(breedingDataCheck.options[breedingDataCheck.answer].contains("consistent with the simple model"))
        assertTrue(breedingDataCheck.explanation.contains("do not prove it uniquely"))

        val counsellingCheck = checks.single { it.id == "bio-heredity-29" }
        assertEquals(0, counsellingCheck.pointIndex)
        val counsellingAnswer = counsellingCheck.options[counsellingCheck.answer].lowercase()
        assertTrue(counsellingAnswer.contains("abo/rh"))
        assertTrue(counsellingAnswer.contains("haemoglobin-genotype testing"))
        assertTrue(counsellingAnswer.contains("sickle-cell risk"))

        val sexLinkedExamplesCheck = checks.single { it.id == "bio-heredity-25" }
        assertEquals(1, sexLinkedExamplesCheck.pointIndex)
        val sexLinkedAnswer = sexLinkedExamplesCheck.options[sexLinkedExamplesCheck.answer].lowercase()
        assertTrue(sexLinkedAnswer.contains("haemophilia a"))
        assertTrue(sexLinkedAnswer.contains("red-green colour-vision deficiency"))
        assertTrue(sexLinkedAnswer.contains("sex-influenced"))
        assertTrue(sexLinkedAnswer.contains("polygenic"))

        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() && objective.points.isNotEmpty() &&
                objective.traps.isNotEmpty() && objective.checks.isNotEmpty() &&
                objective.points.all { point ->
                    point.heading.isNotBlank() && point.teaching.length >= 250 &&
                        point.example.isNotBlank() && point.examFocus.isNotBlank()
                } &&
                objective.points.indices.all { index -> objective.checks.any { it.pointIndex == index } } &&
                objective.checks.all { check ->
                    check.pointIndex != null && check.pointIndex in objective.points.indices &&
                        check.options.size == 4 && check.options.toSet().size == 4 &&
                        check.answer in check.options.indices &&
                        check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
                }
        })
    }

    @Test
    fun heredityDistractorFeedbackExplainsEveryWrongOptionWithSpecificGenetics() {
        val checks = JambBiologyDeepContent.forTopic("bio-heredity").flatMap { it.checks }
        assertEquals(36, checks.size)
        assertEquals(108, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun supportAndMovementUnitCoversNineObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-support")

        assertEquals(9, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank()
        })
    }

    @Test
    fun supportAndMovementDistractorFeedbackExplainsEveryWrongOptionSpecifically() {
        val checks = JambBiologyDeepContent.forTopic("bio-support").flatMap { it.checks }
        assertEquals(27, checks.size)
        assertEquals(81, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun reproductionTeachingBlocksMapToElevenOfficialJambOutcomesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-reproduction")

        assertEquals(8, objectives.size)
        val statements = JambBiologyReproductionSyllabusMap.statements
        assertEquals(11, statements.size)
        assertEquals((1..11).map { "jamb-bio-b7-o$it" }.toSet(), statements.map { it.id }.toSet())
        val expectedTeachingBlocks = mapOf(
            "jamb-bio-b7-o1" to setOf(0, 1),
            "jamb-bio-b7-o2" to setOf(2),
            "jamb-bio-b7-o3" to setOf(3),
            "jamb-bio-b7-o4" to setOf(4),
            "jamb-bio-b7-o5" to setOf(5),
            "jamb-bio-b7-o6" to setOf(5),
            "jamb-bio-b7-o7" to setOf(6),
            "jamb-bio-b7-o8" to setOf(6),
            "jamb-bio-b7-o9" to setOf(4, 7),
            "jamb-bio-b7-o10" to setOf(7),
            "jamb-bio-b7-o11" to setOf(7)
        )
        assertEquals(expectedTeachingBlocks, statements.associate { it.id to it.teachingObjectiveIndices })
        assertEquals(objectives.indices.toSet(), statements.flatMap { it.teachingObjectiveIndices }.toSet())
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(28, objectives.sumOf { it.points.size })
        assertEquals(38, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun reproductionExamplesStageProvidesWorkedApplicationAndExamFocusForEveryTeachingPoint() {
        val objectives = JambBiologyDeepContent.forTopic("bio-reproduction")

        assertEquals(8, objectives.size)
        assertEquals(28, objectives.sumOf { it.points.size })
        assertTrue(objectives.all { objective ->
            objective.points.all { point ->
                point.example.isNotBlank() && point.examFocus.isNotBlank()
            }
        })
    }

    @Test
    fun reproductionContentRetainsEveryPrimaryJambTopicSevenClause() {
        val objectives = JambBiologyDeepContent.forTopic("bio-reproduction")
        val teaching = objectives.flatMap { it.points }.joinToString(" ") {
            "${it.heading} ${it.teaching} ${it.example} ${it.examFocus}"
        }.lowercase()

        listOf(
            "paramecium", "yeast", "natural vegetative propagation", "grafting",
            "budding", "layering", "flower", "pollination", "fertilisation",
            "cross-pollination", "placentation", "simple fruit", "aggregate fruit",
            "multiple and succulent fruits", "succulent", "male reproductive", "female reproductive",
            "mother", "maternal", "nutrition", "indiscriminate", "drug", "ivf",
            "in vitro", "birth-control"
        ).forEach { required ->
            assertTrue("Missing JAMB Topic 7 clause: $required", teaching.contains(required))
        }
    }

    @Test
    fun evolutionEvidenceObjectivesRetainExplicitStatementToCheckTraceability() {
        val objectives = JambBiologyDeepContent.forTopic("bio-evolution-evidence")
        val expectedIds = (1..28).map { "bio-evolution-evidence-" + it.toString().padStart(2, '0') }

        assertEquals(6, objectives.size)
        assertEquals(28, objectives.sumOf { it.checks.size })
        assertEquals(listOf(4, 4, 5, 4, 5, 6), objectives.map { it.checks.size })
        assertEquals(expectedIds.toSet(), objectives.flatMap { it.checks }.map { it.id }.toSet())
        objectives.forEach { objective ->
            assertEquals(setOf(0, 1), objective.checks.mapNotNull { it.pointIndex }.toSet())
        }
    }

    @Test
    fun evolutionTheoryDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-evolution-theory").flatMap { it.checks }
        assertEquals(24, checks.size)
        assertEquals(72, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun evolutionEvidenceDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-evolution-evidence").flatMap { it.checks }
        assertEquals(28, checks.size)
        assertEquals(84, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun evolutionDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-classification").flatMap { it.checks }
        assertEquals(30, checks.size)
        assertEquals(90, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun growthUnitCoversAllSevenObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-growth")

        assertEquals(7, objectives.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size >= 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertEquals(22, objectives.sumOf { it.points.size })
        assertEquals(39, objectives.sumOf { it.checks.size })
        val growthTeaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }
        assertTrue(growthTeaching.contains("secondary xylem", ignoreCase = true))
        assertTrue(growthTeaching.contains("secondary phloem", ignoreCase = true))
        assertTrue(growthTeaching.contains("cork cambium", ignoreCase = true))
        assertTrue(growthTeaching.contains("adventitious-root", ignoreCase = true))
        assertTrue(growthTeaching.contains("abscission zone", ignoreCase = true))
        assertTrue(growthTeaching.contains("starch is present in a much smaller proportion", ignoreCase = true))
        assertTrue(growthTeaching.contains("64% oil, 18% protein and 1% starch", ignoreCase = true))
        assertTrue(growthTeaching.contains("mass is constant", ignoreCase = true))
        assertTrue(growthTeaching.contains("separate matched plants", ignoreCase = true))
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check -> check.pointIndex != null && check.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun growthUnitHasSevenObjectivesTwentyTwoTeachingPointsAndThirtyNineMappedChecks() {
        val objectives = JambBiologyGrowthContent.forTopic("bio-growth")
        val checks = objectives.flatMap { it.checks }
        assertEquals(7, objectives.size)
        assertEquals(22, objectives.sumOf { it.points.size })
        assertEquals(39, checks.size)
        assertEquals(117, checks.sumOf { it.distractorExplanations.size })
        assertTrue(checks.flatMap { it.distractorExplanations.values }.all { it.length >= 70 })
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(objectives.all { objective ->
            objective.checks.all { check ->
                check.options.size == 4 &&
                    check.options.toSet().size == 4 &&
                    check.answer in check.options.indices &&
                    check.explanation.isNotBlank() &&
                    check.pointIndex != null &&
                    check.pointIndex in objective.points.indices &&
                    check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet() &&
                    check.distractorExplanations.values.all(String::isNotBlank)
            } && objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            }
        })
    }

    @Test
    fun growthSecondaryGrowthAndAuxinChecksTestDistinctMechanisms() {
        val checks = JambBiologyGrowthContent.forTopic("bio-growth").flatMap { it.checks }
        val byId = checks.associateBy { it.id }
        assertTrue(requireNotNull(byId["bio-growth-32"]).explanation.contains("secondary xylem", ignoreCase = true))
        assertTrue(requireNotNull(byId["bio-growth-33"]).explanation.contains("phelloderm", ignoreCase = true))
        val auxin = requireNotNull(byId["bio-growth-34"])
        assertTrue(auxin.explanation.contains("apical dominance", ignoreCase = true))
        assertEquals(setOf(0, 2, 3), auxin.distractorExplanations.keys)
        val agriculturalUse = requireNotNull(byId["bio-growth-35"])
        assertTrue(agriculturalUse.explanation.contains("2,4-D", ignoreCase = true))
        assertTrue(agriculturalUse.explanation.contains("broad-leaved weeds", ignoreCase = true))
        assertEquals(setOf(1, 2, 3), agriculturalUse.distractorExplanations.keys)
    }

    @Test
    fun growthGerminationFeedbackDistinguishesTheThreeCoreRequirements() {
        val checks = JambBiologyGrowthContent.forTopic("bio-growth").flatMap { it.checks }
        val byId = checks.associateBy { it.id }

        val water = requireNotNull(byId["bio-growth-04"])
        assertTrue(water.distractorExplanations.getValue(0).contains("imbibition", ignoreCase = true))
        assertTrue(water.distractorExplanations.getValue(2).contains("embryo", ignoreCase = true))
        assertTrue(water.distractorExplanations.getValue(3).contains("respiration", ignoreCase = true))

        val oxygen = requireNotNull(byId["bio-growth-05"])
        assertTrue(oxygen.distractorExplanations.getValue(0).contains("soil pores", ignoreCase = true))
        assertTrue(oxygen.distractorExplanations.getValue(2).contains("stored food", ignoreCase = true))
        assertTrue(oxygen.distractorExplanations.getValue(3).contains("plumule", ignoreCase = true))

        val light = requireNotNull(byId["bio-growth-06"])
        assertTrue(light.distractorExplanations.getValue(0).contains("darkness", ignoreCase = true))
        assertTrue(light.distractorExplanations.getValue(1).contains("species", ignoreCase = true))
        assertTrue(light.distractorExplanations.getValue(3).contains("oxygen", ignoreCase = true))
        val protein = requireNotNull(byId["bio-growth-36"])
        assertTrue(protein.explanation.contains("amino acids", ignoreCase = true))
        assertTrue(protein.distractorExplanations.getValue(1).contains("lipid", ignoreCase = true))
        assertTrue(protein.distractorExplanations.getValue(2).contains("starch", ignoreCase = true))
        val hook = requireNotNull(byId["bio-growth-37"])
        assertTrue(hook.explanation.contains("hypocotyl", ignoreCase = true) && hook.explanation.contains("hook", ignoreCase = true))
        assertTrue(hook.distractorExplanations.getValue(1).contains("radicle", ignoreCase = true))
        assertTrue(hook.distractorExplanations.getValue(2).contains("hypogeal", ignoreCase = true))
    }

    @Test
    fun coordinationUnitCoversJambObjectivesAndWaecPracticalExtension() {
        val objectives = JambBiologyDeepContent.forTopic("bio-coordination")

        assertEquals(9, objectives.size)
        assertEquals(34, objectives.sumOf { it.points.size })
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()
        listOf(
            "meissner corpuscles", "pacinian corpuscles", "merkel", "ruffini endings",
            "olfactory epithelium", "taste buds", "rods", "cones", "myopia",
            "hypermetropia", "astigmatism", "presbyopia", "cataract", "glaucoma",
            "organ of corti", "cochlea", "semicircular canals", "insulin", "glucagon",
            "parathyroid hormone", "aldosterone", "adh", "auxins", "gibberellins",
            "cytokinins", "ethylene", "negative feedback", "vasodilation",
            "vasoconstriction", "shivering", "sympathetic", "parasympathetic",
            "hyposecretion", "hypersecretion", "thyroxine", "metamorphosis",
            "dorsal root", "ventral root", "ammonia", "urea", "optic nerve", "tympanic membrane", "ossicles", "epidermis", "dermis", "sweat glands", "hair follicles", "ciliary muscles", "suspensory ligaments", "accommodation", "extraocular muscles"
        ).forEach { term ->
            assertTrue("Coordination teaching is missing: $term", teaching.contains(term))
        }
        assertEquals(43, objectives.sumOf { it.checks.size })
        assertEquals(43, objectives.flatMap { it.checks }.map { it.id }.toSet().size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.isNotEmpty() })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        objectives.flatMap { it.checks }.forEach { check ->
            assertTrue(
                "Invalid options, answer, point link or feedback for ${check.id}",
                check.options.size == 4 && check.options.toSet().size == 4 &&
                    check.answer in check.options.indices && check.explanation.isNotBlank() &&
                    check.pointIndex != null && check.pointIndex in 0..4 &&
                    check.distractorExplanations.keys == check.options.indices.filter { option -> option != check.answer }.toSet() &&
                    check.distractorExplanations.values.all(String::isNotBlank)
            )
        }
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }


    @Test
    fun coordinationPlantHormoneChecksMapToTheCorrectTeachingPoints() {
        val checks = JambBiologyDeepContent.forTopic("bio-coordination")
            .flatMap { it.checks }
            .associateBy { it.id }

        assertEquals(2, checks.getValue("bio-coord-16").pointIndex) // Ethylene and fruit ripening
        assertEquals(1, checks.getValue("bio-coord-17").pointIndex) // Gibberellins and cytokinins
        assertEquals(1, checks.getValue("bio-coord-18").pointIndex) // Gibberellins and cytokinins
        assertEquals(0, checks.getValue("bio-coord-41").pointIndex) // Auxins and phototropism
        assertEquals(2, checks.getValue("bio-coord-42").pointIndex) // Ethylene and abscission
        assertEquals(1, checks.getValue("bio-coord-43").pointIndex) // Gibberellins and flowering
        assertTrue(checks.getValue("bio-coord-41").question.contains("auxin", ignoreCase = true))
        assertTrue(checks.getValue("bio-coord-42").question.contains("abscission", ignoreCase = true))
        assertTrue(checks.getValue("bio-coord-43").question.contains("gibberellin", ignoreCase = true))
    }

    @Test
    fun coordinationDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-coordination").flatMap { it.checks }
        assertEquals(43, checks.size)
        assertEquals(129, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun ecologyDistributionUnitCoversFourObjectivesWithInlineChecksAndSpecificDistractorFeedback() {
        val objectives = JambBiologyDeepContent.forTopic("bio-ecology-factors")
        val checks = objectives.flatMap { it.checks }

        assertEquals(4, objectives.size)
        assertEquals(12, checks.size)
        assertTrue(objectives.all { it.points.isNotEmpty() && it.checks.size == 3 })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(checks.all {
            it.options.size == 4 && it.answer in it.options.indices &&
                it.explanation.isNotBlank() && it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            }
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices }
        })
        assertEquals(checks.size, checks.map { it.id }.toSet().size)

        checks.forEach { check ->
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Ecology-factor feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
            }
        }
    }

    @Test
    fun ecologyFactorsChecksRemainGroupedByTheFourTeachingObjectives() {
        val objectives = JambBiologyDeepContent.forTopic("bio-ecology-factors")
        val expectedGroups = listOf(
            listOf("bio-eco-fac-01", "bio-eco-fac-02", "bio-eco-fac-03"),
            listOf("bio-eco-fac-04", "bio-eco-fac-05", "bio-eco-fac-06"),
            listOf("bio-eco-fac-07", "bio-eco-fac-08", "bio-eco-fac-09"),
            listOf("bio-eco-fac-10", "bio-eco-fac-11", "bio-eco-fac-12")
        )

        assertEquals(expectedGroups, objectives.map { objective -> objective.checks.map { it.id } })
        assertTrue(objectives.all { it.points.size == 3 && it.checks.size == 3 })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
    }

    @Test
    fun ecologicalInteractionsUnitCoversFourObjectivesAndIndependentConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-interactions")
        assertEquals(4, objectives.size)
        assertEquals(24, objectives.sumOf { it.checks.size })
        assertEquals(listOf(5, 8, 4, 7), objectives.map { it.checks.size })
        assertTrue(objectives.all { it.points.size >= 3 && it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective -> objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } } })
        assertTrue(objectives.all { objective -> objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices } })
    }

    @Test
    fun ecologicalInteractionsDistractorFeedbackExplainsEveryWrongOptionSpecifically() {
        val checks = JambBiologyDeepContent.forTopic("bio-interactions").flatMap { it.checks }
        assertEquals(24, checks.size)
        assertEquals(72, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun c2NewChecksAndCycleModelCoverMissingJambRequirements() {
        val objectives = JambBiologyDeepContent.forTopic("bio-interactions")
        val checks = objectives.flatMap { it.checks }.associateBy { it.id }
        assertTrue(checks.getValue("bio-interactions-21").question.contains("Penicillium", true))
        assertTrue(checks.getValue("bio-interactions-22").question.contains("ants", true))
        assertTrue(checks.getValue("bio-interactions-23").explanation.contains("atmospheric", true))
        assertTrue(checks.getValue("bio-interactions-24").explanation.contains("runoff", true))
        assertTrue(objectives.flatMap { it.points }.any { it.teaching.contains("leaching", true) })
        assertTrue(nutrientCyclePathways.any { it.name == "Carbon and oxygen" && it.significance.contains("global warming", true) })
        assertTrue(nutrientCyclePathways.any { it.name == "Water" && it.significance.contains("leach", true) })
        assertTrue(nutrientCyclePathways.any { it.name == "Nitrogen" && it.steps.first().description.contains("Rhizobium", true) })
    }

    @Test
    fun naturalHabitatsUnitCoversThreeObjectivesAndFourteenInlineConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-habitats")
        assertEquals(3, objectives.size)
        assertEquals(14, objectives.sumOf { it.checks.size })
        assertEquals(listOf(4, 4, 6), objectives.map { it.checks.size })
        assertEquals("bio-habitats-14", objectives.last().checks.last().id)
        assertTrue(objectives.all { it.points.size >= 3 && it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        assertTrue(objectives.all { objective -> objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } } })
        assertTrue(objectives.all { objective -> objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices } })
    }

    @Test
    fun naturalHabitatsDistractorFeedbackExplainsEveryWrongOptionWithSpecificEcology() {
        val checks = JambBiologyDeepContent.forTopic("bio-habitats").flatMap { it.checks }
        assertEquals(14, checks.size)
        assertEquals(42, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Habitat feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic habitat feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Habitat feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun nigerianBiomesUnitCoversSixObjectivesAndTwentySixInlineConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-biomes")
        assertEquals(6, objectives.size)
        assertEquals(26, objectives.sumOf { it.checks.size })
        assertEquals(listOf(4, 4, 4, 6, 4, 4), objectives.map { it.checks.size })
        assertTrue(objectives.all { it.points.isNotEmpty() && it.traps.isNotEmpty() })
        assertTrue(objectives.all { objective -> objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } } })
        assertTrue(objectives.all { objective -> objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices } })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.pointIndex != null && it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
    }

    @Test
    fun nigerianBiomesTeachingCoversDistinctEcologicalZonesAndFieldEvidence() {
        val objectives = JambBiologyDeepContent.forTopic("bio-biomes")
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()
        listOf("rainforest", "freshwater swamp", "mangrove", "guinea savanna", "sudan savanna", "sahel", "montane", "climograph", "altitude").forEach {
            assertTrue("Missing biome concept: " + it, it in teaching)
        }
        assertTrue(teaching.contains("rainfall"))
        assertTrue(teaching.contains("seasonality"))
        assertTrue(teaching.contains("human"))
        assertTrue(teaching.contains("southern guinea savanna"))
        assertTrue(teaching.contains("northern guinea savanna"))
        assertTrue(teaching.contains("desert biome"))
        assertTrue(teaching.contains("jos plateau"))
        assertTrue(teaching.contains("mambilla plateau"))
        assertTrue(teaching.contains("obudu plateau"))
    }

    @Test
    fun nigerianBiomesMappingObjectiveDistinguishesRegionalBeltsAndDesertification() {
        val objectives = JambBiologyDeepContent.forTopic("bio-biomes")
        val mapping = objectives.last()
        val teaching = mapping.points.joinToString(" ") { it.teaching }.lowercase()
        listOf("lake chad", "mambilla plateau", "obudu highlands", "jos plateau", "taraba", "cross river", "state boundaries", "semi-arid sahel", "desertification").forEach {
            assertTrue("Missing Nigerian biome mapping detail: " + it, it in teaching)
        }
        assertEquals(4, mapping.checks.size)
        assertTrue(mapping.checks.all { it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() })
    }

    @Test
    fun nigerianBiomesDistractorFeedbackExplainsEveryWrongOptionSpecifically() {
        val checks = JambBiologyDeepContent.forTopic("bio-biomes").flatMap { it.checks }
        assertEquals(26, checks.size)
        assertEquals(78, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun ecologyDistributionChecksExplainEveryIncorrectOption() {
        val checks = JambBiologyDeepContent.forTopic("bio-ecology-factors").flatMap { it.checks }
        assertEquals(12, checks.size)
        assertTrue(checks.all {
            it.options.size == 4 &&
                it.answer in it.options.indices &&
                it.explanation.isNotBlank() &&
                it.pointIndex != null &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        val objectives = JambBiologyDeepContent.forTopic("bio-ecology-factors")
        assertTrue(objectives.all { objective -> objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } } })
    }

    @Test
    fun allBiologyDeepConceptChecksUseUniqueIds() {
        val ids = listOf("bio-cell", "bio-classification", "bio-adaptation", "bio-plant-anatomy", "bio-nutrition", "bio-transport", "bio-respiration", "bio-excretion", "bio-support", "bio-reproduction", "bio-growth", "bio-coordination", "bio-ecology-factors", "bio-interactions", "bio-habitats", "bio-biomes", "bio-populations", "bio-soil", "bio-environment", "bio-variation", "bio-heredity", "bio-biotechnology", "bio-evolution-theory", "bio-evolution-evidence")
            .flatMap { JambBiologyDeepContent.forTopic(it) }
            .flatMap { it.checks }
            .map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun evolutionTheoryCoversCoreSyllabusObjectivesAndEveryTeachingPointHasConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-evolution-theory")
        assertEquals(6, objectives.size)
        assertEquals(12, objectives.sumOf { it.points.size })
        assertEquals(24, objectives.sumOf { it.checks.size })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        val teaching = objectives.joinToString(" ") { it.objective + " " + it.points.joinToString(" ") { point -> point.teaching } }.lowercase()
        listOf("organic evolution", "inherited characteristics", "lamarck", "use and disuse",
            "acquired characteristics", "darwin", "natural selection", "heritable variation",
            "reproductive success", "mutation", "recombination", "gene flow", "genetic drift",
            "artificial selection", "acclimatisation").forEach { term ->
            assertTrue("Missing evolution teaching concept: " + term, teaching.contains(term))
        }
    }

    @Test
    fun evolutionTheoryObjectivesRetainExplicitStatementToCheckTraceability() {
        val objectives = JambBiologyDeepContent.forTopic("bio-evolution-theory")
        val expectedIds = (1..24).map { "bio-evolution-theory-" + it.toString().padStart(2, '0') }

        assertEquals(6, objectives.size)
        assertTrue(objectives.all { it.checks.size == 4 && it.points.size == 2 })
        assertEquals(expectedIds, objectives.flatMap { it.checks }.map { it.id })
        objectives.forEach { objective ->
            assertEquals(setOf(0, 1), objective.checks.mapNotNull { it.pointIndex }.toSet())
        }
    }

    @Test
    fun biotechnologyUnitCoversSupplementaryDefinitionAndAllFourApplicationSectors() {
        val objectives = JambBiologyDeepContent.forTopic("bio-biotechnology")
        assertEquals(6, objectives.size)
        assertEquals(12, objectives.sumOf { it.points.size })
        assertEquals(24, objectives.sumOf { it.checks.size })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices }
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
        val teaching = objectives.joinToString(" ") { it.objective + " " + it.points.joinToString(" ") { point -> point.teaching } }.lowercase()
        listOf("agriculture","medicine","pharmaceutical","food industry","tissue culture","micropropagation",
            "rhizobium","bacillus thuringiensis","recombinant dna","insulin","interferon","yeast",
            "lactic acid bacteria","lactase","pasteurisation","kenkey","tanning","bioleaching","methanogens","biogas","bioethanol","hydrogenase","organic acids","alcoholic drinks","citric acid").forEach { term ->
            assertTrue("Missing biotechnology concept: " + term, teaching.contains(term))
        }
    }

    @Test
    fun biotechnologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-biotechnology").flatMap { it.checks }
        assertEquals(24, checks.size)
        assertEquals(72, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun unrelatedTopicsDoNotReceiveBiologyCellContent() {
        assertTrue(JambBiologyDeepContent.forTopic("chem-atomic-bonding").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-excretion").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-support").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-reproduction").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-growth").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-coordination").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-ecology-factors").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-nutrition").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-transport").isEmpty())
        assertFalse(JambBiologyDeepContent.forTopic("bio-respiration").isEmpty())
    }


    @Test
    fun nigerianBiomesQuadratSurveyCalculatesDensityAndFrequencyCorrectly() {
        val result = summariseQuadratCounts(listOf(12, 15, 0, 9, 14), 1.0)
        assertEquals(50, result.totalCount)
        assertEquals(10.0, result.densityPerSquareMetre, 0.0001)
        assertEquals(80.0, result.frequencyPercent, 0.0001)
    }

    @Test
    fun nigerianBiomesQuadratSurveyRejectsInvalidSamplingInputs() {
        assertInvalidQuadratSurvey { summariseQuadratCounts(emptyList(), 1.0) }
        assertInvalidQuadratSurvey { summariseQuadratCounts(listOf(2, -1), 1.0) }
        assertInvalidQuadratSurvey { summariseQuadratCounts(listOf(2, 3), 0.0) }
    }

    @Test
    fun energyTransferInvestigationCalculatesEnergyAtEachTrophicLevel() {
        assertEquals(
            listOf(3000.0, 300.0, 30.0, 3.0),
            calculateEnergyTransfer(producerEnergyKj = 3000, efficiencyPercent = 10, consumerTransfers = 3)
        )
    }

    @Test
    fun energyTransferInvestigationRejectsInvalidInputs() {
        assertInvalidEnergyTransfer { calculateEnergyTransfer(0, 10, 3) }
        assertInvalidEnergyTransfer { calculateEnergyTransfer(3000, 0, 3) }
        assertInvalidEnergyTransfer { calculateEnergyTransfer(3000, 101, 3) }
        assertInvalidEnergyTransfer { calculateEnergyTransfer(3000, 10, 0) }
        assertInvalidEnergyTransfer { calculateEnergyTransfer(3000, 10, 6) }
    }

    private fun assertInvalidEnergyTransfer(block: () -> Unit) {
        var rejected = false
        try {
            block()
        } catch (_: IllegalArgumentException) {
            rejected = true
        }
        assertTrue("Invalid energy-transfer inputs should be rejected", rejected)
    }

    private fun assertInvalidQuadratSurvey(block: () -> Unit) {
        var rejected = false
        try {
            block()
        } catch (_: IllegalArgumentException) {
            rejected = true
        }
        assertTrue("Invalid quadrat survey input should be rejected", rejected)
    }



    @Test
    fun climateInterpretationExplainsEveryDistractorForAllSixQuestions() {
        val explanations = climateQuestionDistractorExplanations()
        assertEquals(6, explanations.size)
        assertEquals(
            listOf(setOf(0, 2, 3), setOf(0, 1, 3), setOf(0, 2, 3), setOf(0, 2, 3), setOf(1, 2, 3), setOf(0, 1, 3)),
            explanations.map { it.keys }
        )
        assertTrue(explanations.all { it.size == 3 && it.values.all(String::isNotBlank) })
    }

    @Test
    fun nigerianBiomesClimateSummaryCalculatesRainfallWetMonthsAndTemperatureRange() {
        val summary = summariseClimateStation(
            monthlyRainfallMm = listOf(180, 160, 190, 210, 220, 180, 140, 120, 100, 80, 60, 40),
            monthlyMeanTemperatureC = listOf(27, 27, 28, 28, 27, 26, 25, 25, 26, 27, 27, 27)
        )
        assertEquals(1680, summary.annualRainfallMm)
        assertEquals(11, summary.wetMonths)
        assertEquals(3, summary.annualTemperatureRangeC)
    }

    @Test
    fun nigerianBiomesClimateSummaryRejectsIncompleteOrInvalidMonthlyData() {
        try {
            summariseClimateStation(List(11) { 50 }, List(12) { 27 })
            throw AssertionError("Expected incomplete rainfall data to be rejected")
        } catch (_: IllegalArgumentException) {
        }
        try {
            summariseClimateStation(List(12) { -1 }, List(12) { 27 })
            throw AssertionError("Expected negative rainfall to be rejected")
        } catch (_: IllegalArgumentException) {
        }
        try {
            summariseClimateStation(List(12) { 50 }, List(12) { 27 }, wetMonthThresholdMm = -1)
            throw AssertionError("Expected negative threshold to be rejected")
        } catch (_: IllegalArgumentException) {
        }
    }


    @Test
    fun variationUnitCoversSixObjectivesAndEveryTeachingPointIsChecked() {
        val objectives = JambBiologyDeepContent.forTopic("bio-variation")
        assertEquals(6, objectives.size)
        assertEquals(12, objectives.sumOf { it.points.size })
        assertEquals(26, objectives.sumOf { it.checks.size })
        assertTrue(objectives.all { it.traps.isNotEmpty() && it.points.size == 2 })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 && it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet()
        })
        val teaching = objectives.joinToString(" ") { it.objective + " " + it.points.joinToString(" ") { point -> point.teaching } }.lowercase()
        listOf("continuous variation","discontinuous variation","morphological","physiological","mutation","crossing over",
            "independent assortment","environmental variation","frequency distribution","histogram","mean","median","mode","range",
            "codominant","rhesus","fingerprint","ptc","paternity","dna","tongue","coat patterns","same age group",
            "frequency-distribution graphs","cross-matching","crime investigation","habitat","genetic constitution","common-garden","group a recipient","group b recipient","group ab recipient","group o recipient","rhd-negative recipients").forEach { term ->
            assertTrue("Missing variation teaching concept: $term", teaching.contains(term))
        }
    }


    @Test
    fun variationDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology() {
        val checks = JambBiologyDeepContent.forTopic("bio-variation").flatMap { it.checks }
        assertEquals(26, checks.size)
        assertEquals(78, checks.sumOf { it.distractorExplanations.size })
        assertEquals((21..26).map { "bio-variation-" + it }.toSet(), checks.filter { it.id in (21..26).map { n -> "bio-variation-" + n } }.map { it.id }.toSet())
        assertTrue(checks.filter { it.id in (21..25).map { n -> "bio-variation-" + n } }.all { it.pointIndex != null })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun evolutionEvidenceUnitCoversSixObjectivesTwelveTeachingPointsAndTwentyEightChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-evolution-evidence")
        assertEquals(6, objectives.size)
        assertEquals(12, objectives.sumOf { it.points.size })
        assertEquals(28, objectives.sumOf { it.checks.size })
        assertTrue(objectives.all { it.traps.isNotEmpty() && it.points.size == 2 && it.checks.size in 4..6 })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 && it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point -> objective.checks.any { it.pointIndex == point } }
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices && it.explanation.isNotBlank() &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet()
        })
        val teaching = objectives.joinToString(" ") { it.objective + " " + it.points.joinToString(" ") { point -> point.teaching } }.lowercase()
        listOf("trace fossil","superposition","radiometric dating","transitional fossil","homologous","analogous",
            "vestigial","comparative physiology","pharyngeal arches","ontogeny recapitulates phylogeny",
            "dna sequence","mutation","recombination","vascular tissue","angiosperms","convergent evolution","serological","cytological","biogeography","adaptive radiation","karyotype","precipitin").forEach { term ->
            assertTrue("Missing evolution evidence concept: $term", teaching.contains(term))
        }
    }


    @Test
    fun reproductionDistractorFeedbackExplainsEachWrongOptionSpecifically() {
        val checks = JambBiologyDeepContent.forTopic("bio-reproduction").flatMap { it.checks }
        assertEquals(38, checks.size)
        assertEquals(114, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("does not satisfy the concept tested", ignoreCase = true))
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback merely repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun reproductionChecksMapToTheirSpecificTeachingPoints() {
        val checks = JambBiologyDeepContent.forTopic("bio-reproduction").flatMap { it.checks }.associateBy { it.id }
        assertEquals(6, checks.getValue("bio-repro-24").pointIndex)
        assertEquals(6, checks.getValue("bio-repro-25").pointIndex)
        assertEquals(3, checks.getValue("bio-repro-26").pointIndex)
        assertEquals(4, checks.getValue("bio-repro-27").pointIndex)
        assertEquals(5, checks.getValue("bio-repro-28").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-29").pointIndex)
        assertEquals(0, checks.getValue("bio-repro-31").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-32").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-33").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-34").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-35").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-36").pointIndex)
        assertEquals(1, checks.getValue("bio-repro-37").pointIndex)
        assertEquals(2, checks.getValue("bio-repro-38").pointIndex)
    }


    @Test
    fun populationEcologyCoversPopulationObjectivesAndAssessesEveryTeachingPoint() {
        val objectives = JambBiologyDeepContent.forTopic("bio-populations")
        val checks = objectives.flatMap { it.checks }.associateBy { it.id }

        assertEquals(6, objectives.size)
        assertEquals(15, objectives.sumOf { it.points.size })
        assertEquals(30, checks.size)
        assertEquals(30, checks.values.map { it.id }.toSet().size)
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.all { objective ->
            objective.points.all { point ->
                point.heading.isNotBlank() && point.teaching.length >= 250 &&
                    point.example.isNotBlank() && point.examFocus.isNotBlank()
            } && objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            } && objective.checks.all { check ->
                check.pointIndex != null && check.pointIndex in objective.points.indices
            }
        })

        val populationTeaching = objectives.flatMap { it.points }
        assertTrue(populationTeaching.any { it.teaching.contains("overcrowding", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("niche differentiation", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("intra-specific", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("inter-specific", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("drought", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("climax", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("percentage cover", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("28 ÷ 100", ignoreCase = true) })
        assertTrue(populationTeaching.any { it.teaching.contains("centre of that cell", ignoreCase = true) })

        assertEquals(2, checks.getValue("bio-pop-20").pointIndex)
        assertEquals(3, checks.getValue("bio-pop-21").pointIndex)
        assertEquals(4, checks.getValue("bio-pop-22").pointIndex)
        assertEquals(0, checks.getValue("bio-pop-23").pointIndex)
        assertEquals(1, checks.getValue("bio-pop-24").pointIndex)
        assertEquals(1, checks.getValue("bio-pop-25").pointIndex)
        assertEquals(1, checks.getValue("bio-pop-26").pointIndex)
        assertEquals(3, checks.getValue("bio-pop-27").pointIndex)
        assertEquals(1, checks.getValue("bio-pop-28").pointIndex)
        assertEquals(1, checks.getValue("bio-pop-29").pointIndex)
        assertEquals(3, checks.getValue("bio-pop-30").pointIndex)
        assertTrue(checks.getValue("bio-pop-27").options.any { it.contains("limited", ignoreCase = true) })
        assertTrue(checks.getValue("bio-pop-28").question.contains("biotic", ignoreCase = true))
        assertTrue(checks.getValue("bio-pop-29").question.contains("abiotic", ignoreCase = true))
        assertTrue(checks.getValue("bio-pop-30").question.contains("increases rapidly", ignoreCase = true))
        assertTrue(checks.values.all { check ->
            check.options.size == 4 &&
                check.answer in check.options.indices &&
                check.explanation.isNotBlank() &&
                check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
        })
    }

    @Test
    fun populationEcologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificEcology() {
        val checks = JambBiologyDeepContent.forTopic("bio-populations").flatMap { it.checks }
        assertEquals(30, checks.size)
        assertEquals(90, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun soilEcologyUnitCoversItsTeachingPointsWithMappedConceptChecks() {
        val objectives = JambBiologyDeepContent.forTopic("bio-soil")

        assertEquals(6, objectives.size)
        assertEquals(16, objectives.sumOf { it.points.size })
        assertEquals(27, objectives.sumOf { it.checks.size })
        assertEquals(listOf(2, 3, 3, 2, 3, 3), objectives.map { it.points.size })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.checks.all { check ->
                check.pointIndex != null && check.pointIndex in objective.points.indices
            } && objective.points.indices.all { point ->
                objective.checks.any { it.pointIndex == point }
            }
        })
        val checks = objectives.flatMap { it.checks }.associateBy { it.id }
        assertEquals(2, checks.getValue("bio-soil-19").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-27").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-27").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-20").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-21").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-22").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-23").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-24").pointIndex)
        assertEquals(0, checks.getValue("bio-soil-25").pointIndex)
        assertEquals(2, checks.getValue("bio-soil-26").pointIndex)
        assertTrue(checks.getValue("bio-soil-19").question.contains("particle-size", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-27").question.contains("water-retention", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-27").question.contains("water-retention", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-20").question.contains("soil air", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-21").question.contains("same crop variety", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-22").options.any { it.contains("Contour ridging", ignoreCase = true) })
        assertTrue(checks.getValue("bio-soil-23").question.contains("strip-cropping", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-24").question.contains("shifting cultivation", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-25").question.contains("degradation process", ignoreCase = true))
        assertTrue(checks.getValue("bio-soil-26").question.contains("soil test", ignoreCase = true))
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices &&
                it.explanation.isNotBlank() &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet()
        })
    }

    @Test
    fun soilEcologyDistractorFeedbackExplainsEveryIncorrectOption() {
        val checks = JambBiologyDeepContent.forTopic("bio-soil").flatMap { it.checks }

        assertEquals(27, checks.size)
        assertEquals(81, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.values.forEach { feedback ->
                assertTrue("Soil feedback is too short for ${check.id}", feedback.length >= 35)
                assertFalse("Generic soil feedback remains for ${check.id}", feedback.contains("is not the correct answer", ignoreCase = true))
            }
        }
    }

    @Test
    fun soilEcologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificSoilScience() {
        val checks = JambBiologyDeepContent.forTopic("bio-soil").flatMap { it.checks }
        assertEquals(27, checks.size)
        assertEquals(81, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun growthFoundationsDistractorFeedbackExplainsTheSpecificMisconceptionInEachWrongOption() {
        val checks = JambBiologyGrowthContent.forTopic("bio-growth").first().checks
        assertEquals(4, checks.size)
        assertEquals(listOf("bio-growth-01", "bio-growth-02", "bio-growth-39", "bio-growth-03"), checks.map { it.id })

        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}", feedback.contains("is not correct", ignoreCase = true))
                assertFalse("Feedback merely repeats the answer for ${check.id}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }

        assertTrue(checks[0].distractorExplanations.getValue(0).contains("water content"))
        assertTrue(checks[0].distractorExplanations.getValue(2).contains("stimulus"))
        assertTrue(checks[0].distractorExplanations.getValue(3).contains("excretion"))
        assertTrue(checks[1].distractorExplanations.getValue(0).contains("Drying"))
        assertTrue(checks[1].distractorExplanations.getValue(2).contains("inorganic"))
        assertTrue(checks[1].distractorExplanations.getValue(3).contains("balance"))
        assertTrue(checks[3].distractorExplanations.getValue(0).contains("undigested"))
        assertTrue(checks[3].distractorExplanations.getValue(2).contains("Excretion"))
        assertTrue(checks[3].distractorExplanations.getValue(3).contains("Pollination"))
        val dryMass = requireNotNull(checks.firstOrNull { it.id == "bio-growth-39" })
        assertEquals(0, dryMass.pointIndex)
        assertTrue(dryMass.explanation.contains("constant mass", ignoreCase = true))
        assertTrue(dryMass.distractorExplanations.getValue(3).contains("cannot resume", ignoreCase = true))
    }
    @Test
    fun growthEpigealAndHypogealChecksExplainEachDistractorSpecifically() {
        val checks = JambBiologyGrowthContent.forTopic("bio-growth")
            .flatMap { it.checks }
            .filter { it.id in setOf("bio-growth-07", "bio-growth-08", "bio-growth-09") }
            .associateBy { it.id }

        assertEquals(setOf("bio-growth-07", "bio-growth-08", "bio-growth-09"), checks.keys)
        val expectedTerms = mapOf(
            "bio-growth-07" to listOf("radicle", "epicotyl", "coleorhiza"),
            "bio-growth-08" to listOf("bean", "castor", "cotton"),
            "bio-growth-09" to listOf("radicle", "plumule", "imbibition")
        )
        expectedTerms.forEach { (id, terms) ->
            val check = checks.getValue(id)
            assertEquals(3, check.distractorExplanations.size)
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for $id option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for $id", feedback.contains("is not correct", ignoreCase = true))
                assertFalse("Feedback repeats the answer for $id", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
            terms.forEachIndexed { index, term ->
                assertTrue(
                    "Feedback for $id distractor $index does not address $term",
                    check.distractorExplanations.values.elementAt(index).contains(term, ignoreCase = true)
                )
            }
        }
    }

    @Test
    fun growthDefinitionDistinguishesDryMassFromLivingProtoplasmAndWaterUptake() {
        val firstPoint = JambBiologyGrowthContent.forTopic("bio-growth").first().points.first()
        val teaching = firstPoint.teaching.lowercase()
        assertTrue(teaching.contains("permanent or irreversible increase"))
        assertTrue(teaching.contains("dry mass"))
        assertTrue(teaching.contains("mineral matter"))
        assertTrue(teaching.contains("accumulated solid matter"))
        assertFalse(teaching.contains("accumulated organic material than fresh mass"))
        assertTrue(teaching.contains("temporary rise in fresh mass"))
        assertFalse(teaching.contains("dry mass is a direct measurement of living protoplasm"))

        val definitionTask = GrowthWaecTheoryBank.tasks.first()
        assertTrue(definitionTask.markingPoints.first().contains("net production and accumulation"))
    }


    @Test
    fun excretionAndRespirationDistractorFeedbackExplainsTheSpecificMisconception() {
        val ids = listOf(
            "bio-excr-06", "bio-excr-10", "bio-excr-15",
            "bio-resp-02", "bio-resp-05", "bio-resp-06",
            "bio-resp-10", "bio-resp-13", "bio-resp-14", "bio-resp-15"
        )
        val checks = (JambBiologyDeepContent.forTopic("bio-excretion") +
            JambBiologyDeepContent.forTopic("bio-respiration"))
            .flatMap { it.checks }
            .filter { it.id in ids }
            .associateBy { it.id }

        assertEquals(ids.toSet(), checks.keys)
        ids.forEach { id ->
            val check = checks.getValue(id)
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals(wrongOptions.toSet(), check.distractorExplanations.keys)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback is too terse for $id option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for $id", feedback.contains("is not the correct answer", ignoreCase = true))
                assertTrue("Feedback repeats the correct explanation for $id", feedback.trim() != check.explanation.trim())
            }
            assertEquals(3, check.distractorExplanations.values.distinct().size)
        }
    }


    @Test
    fun habitatsUnitCoversItsMappedObjectivesAndEveryTeachingPointIsAssessed() {
        val objectives = JambBiologyDeepContent.forTopic("bio-habitats")
        val checks = objectives.flatMap { it.checks }

        assertEquals(3, objectives.size)
        assertEquals(9, objectives.sumOf { it.points.size })
        assertEquals(14, checks.size)
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            } && objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices }
        })
        checks.forEach { check ->
            assertEquals(4, check.options.size)
            assertTrue(check.answer in check.options.indices)
            assertTrue(check.explanation.isNotBlank())
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(),
                check.distractorExplanations.keys)
            assertTrue(check.distractorExplanations.values.all { it.length >= 70 })
        }
    }

    @Test
    fun habitatsDistractorFeedbackIsSpecificForEveryWrongOption() {
        val checks = JambBiologyDeepContent.forTopic("bio-habitats").flatMap { it.checks }

        assertEquals(42, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}",
                    feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback repeats the answer explanation for ${check.id}",
                    feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun nigerianBiomesUnitCoversItsMappedObjectivesAndEveryTeachingPointIsAssessed() {
        val objectives = JambBiologyDeepContent.forTopic("bio-biomes")
        val checks = objectives.flatMap { it.checks }

        assertEquals(6, objectives.size)
        assertEquals(18, objectives.sumOf { it.points.size })
        assertEquals(26, checks.size)
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { pointIndex ->
                objective.checks.any { it.pointIndex == pointIndex }
            }
        })
        checks.forEach { check ->
            assertEquals(4, check.options.size)
            assertTrue(check.answer in check.options.indices)
            assertTrue(check.explanation.isNotBlank())
            assertEquals(check.options.indices.filter { it != check.answer }.toSet(),
                check.distractorExplanations.keys)
            assertTrue(check.distractorExplanations.values.all { it.length >= 70 })
            assertTrue(check.pointIndex != null && check.pointIndex in objectives
                .flatMap { it.points }.indices)
        }
    }

    @Test
    fun nigerianBiomesDistractorFeedbackIsSpecificForEveryWrongOption() {
        val checks = JambBiologyDeepContent.forTopic("bio-biomes").flatMap { it.checks }

        assertEquals(78, checks.sumOf { it.distractorExplanations.size })
        checks.forEach { check ->
            assertEquals(3, check.distractorExplanations.values.distinct().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                assertTrue("Feedback too short for ${check.id} option $optionIndex", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}",
                    feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback repeats the answer explanation for ${check.id}",
                    feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }



    @Test
    fun environmentUnitMapsAllEightObjectivesAndFiftyOneChecksToTeachingPoints() {
        val objectives = JambBiologyDeepContent.forTopic("bio-environment")
        val checks = objectives.flatMap { it.checks }
        val points = objectives.flatMap { it.points }

        assertEquals(8, objectives.size)
        assertEquals(18, points.size)
        assertEquals(51, checks.size)
        assertEquals(153, checks.sumOf { it.distractorExplanations.size })
        assertTrue(checks.map { it.id }.toSet().containsAll(
            (41..51).map { "bio-environment-$it" }
        ))
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.all { objective ->
            objective.checks.isNotEmpty() &&
                objective.checks.all { check ->
                    check.options.size == 4 &&
                        check.options.toSet().size == 4 &&
                        check.answer in check.options.indices &&
                        check.pointIndex != null &&
                        check.pointIndex in objective.points.indices &&
                        check.distractorExplanations.keys ==
                            check.options.indices.filter { it != check.answer }.toSet() &&
                        check.distractorExplanations.values.all { it.length >= 70 }
                } &&
                objective.points.indices.all { pointIndex ->
                    objective.checks.any { it.pointIndex == pointIndex }
                }
        })
    }

    @Test
    fun everyDeepBiologyUnitProvidesSpecificFeedbackForEveryIncorrectOption() {
        val topicIds = listOf(
            "bio-cell", "bio-classification", "bio-adaptation", "bio-plant-anatomy",
            "bio-nutrition", "bio-transport", "bio-respiration", "bio-excretion",
            "bio-support", "bio-reproduction", "bio-growth", "bio-coordination",
            "bio-ecology-factors", "bio-interactions", "bio-habitats", "bio-biomes",
            "bio-populations", "bio-soil", "bio-environment", "bio-variation",
            "bio-heredity", "bio-biotechnology", "bio-evolution-theory",
            "bio-evolution-evidence"
        )
        val objectives = topicIds.flatMap { topicId -> JambBiologyDeepContent.forTopic(topicId) }
        val checks = objectives.flatMap { it.checks }

        assertTrue("Deep Biology topic inventory unexpectedly returned no checks", checks.isNotEmpty())
        checks.forEach { check ->
            val wrongOptions = check.options.indices.filter { it != check.answer }
            assertEquals("Wrong-option feedback mapping is incomplete for ${check.id}", wrongOptions.toSet(), check.distractorExplanations.keys)
            assertEquals("Wrong-option feedback must explain each distractor distinctly for ${check.id}", wrongOptions.size, check.distractorExplanations.values.map { it.trim().lowercase() }.toSet().size)
            check.distractorExplanations.forEach { (optionIndex, feedback) ->
                if (feedback.length < 70) println("SHORT_DISTRACTOR_FEEDBACK id=${check.id} option=${optionIndex + 1} length=${feedback.length} text=[$feedback]")
                assertTrue("Feedback is too short for ${check.id}, option ${optionIndex + 1}: length=${feedback.length}, text=[$feedback]", feedback.length >= 70)
                assertFalse("Generic feedback remains for ${check.id}, option ${optionIndex + 1}", feedback.contains("is not the correct answer", ignoreCase = true))
                assertFalse("Feedback repeats the correct-answer explanation for ${check.id}, option ${optionIndex + 1}", feedback.trim().equals(check.explanation.trim(), ignoreCase = true))
            }
        }
    }

    @Test
    fun malariaSymptomsAreTaughtAsSuggestiveButNotDiagnostic() {
        val objectives = JambBiologyDeepContent.forTopic("bio-environment")
        val diseasePoint = objectives[2].points.first { it.heading == "Hosts, reservoirs and vectors" }
        val teaching = diseasePoint.teaching.lowercase()
        assertTrue(teaching.contains("fever, chills, headache"))
        assertTrue(teaching.contains("cholera"))
        assertTrue(teaching.contains("watery diarrhoea"))
        assertTrue(teaching.contains("tuberculosis"))
        assertTrue(teaching.contains("night sweats"))
        assertTrue(teaching.contains("do not confirm malaria"))

        val check = objectives.flatMap { it.checks }.single { it.id == "bio-environment-22" }
        assertEquals("Fever, chills and headache", check.options[check.answer])
        assertTrue(check.explanation.contains("testing", ignoreCase = true))
        assertEquals(check.options.indices.filter { it != check.answer }.toSet(), check.distractorExplanations.keys)
        assertTrue(check.distractorExplanations.values.all { it.length >= 70 })
    }

    @Test
    fun measlesDistractorExplainsWhyItIsCommunicable() {
        val check = JambBiologyDeepContent.forTopic("bio-environment")
            .flatMap { it.checks }
            .single { it.id == "bio-environment-02" }

        assertEquals("Sickle-cell disease", check.options[check.answer])
        val feedback = check.distractorExplanations.getValue(1).lowercase()
        assertTrue(feedback.contains("measles virus"))
        assertTrue(feedback.contains("respiratory particles"))
        assertTrue(feedback.contains("communicable disease"))
    }

}