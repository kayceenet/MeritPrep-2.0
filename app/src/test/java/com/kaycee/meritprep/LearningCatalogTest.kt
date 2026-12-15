package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LearningCatalogTest {
    @Test
    fun topicIdsAreUnique() {
        val ids = LearningCatalog.topics.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
    }

    @Test
    fun everyLessonHasUsableTeachingContentAndKnowledgeCheck() {
        LearningCatalog.topics.forEach { topic ->
            assertTrue(topic.title.isNotBlank())
            assertTrue(topic.introduction.isNotBlank())
            assertFalse(topic.objectives.isEmpty())
            assertFalse(topic.sections.isEmpty())
            assertTrue(topic.sections.all { it.first.isNotBlank() && it.second.isNotBlank() })
            assertTrue(topic.checkOptions.size >= 2)
            assertTrue(topic.correctOption in topic.checkOptions.indices)
            assertTrue(topic.explanation.isNotBlank())
        }
    }

    @Test
    fun biologyCurriculumCoversAllFiveJambSectionsWithUniqueUnits() {
        val ids = BiologyCurriculum.units.map { it.id }
        assertEquals(ids.size, ids.toSet().size)
        assertEquals(24, BiologyCurriculum.units.size)
        assertEquals(5, BiologyCurriculum.sections.size)
        assertTrue(BiologyCurriculum.units.all { it.title.isNotBlank() && it.scope.isNotBlank() && it.outcomes.isNotBlank() })
        assertTrue(BiologyCurriculum.units.any { it.lessonId == "bio-cell" })
        assertTrue(BiologyCurriculum.waecPracticalStrands.size >= 6)
    }

    @Test
    fun eachInitialSubjectHasAtLeastOneLesson() {
        listOf("BIO", "CHEM", "PHY", "MATH", "ENG", "ECO", "GOV").forEach { code ->
            assertTrue("Missing starter lesson for $code", LearningCatalog.forSubject(code).isNotEmpty())
        }
    }
    @Test
    fun everyBiologySyllabusUnitHasAnAuthoredLessonRoute() {
        val lessonIds = LearningCatalog.topics.filter { it.subjectCode == "BIO" }.map { it.id }.toSet()
        assertEquals(24, lessonIds.size)
        assertTrue(BiologyCurriculum.units.all { it.lessonId != null && it.lessonId in lessonIds })
    }

    @Test
    fun originalBiologyQuestionsCoverEverySyllabusUnit() {
        val questions = BiologyQuestionBank.all
        assertEquals(388, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        val syllabusIds = BiologyCurriculum.units.mapNotNull { it.lessonId }.toSet()
        assertEquals(syllabusIds, questions.map { it.topicId }.toSet())
        assertTrue(questions.all { !it.isVerified && (it.source.startsWith("MeritPrep original practice item") ||
            it.source.startsWith("MeritPrep original supplementary practice")) })
    }

    @Test
    fun biologyLessonsMeetMinimumInstructionalDepth() {
        val biologyLessons = LearningCatalog.topics.filter { it.subjectCode == "BIO" }
        assertEquals(24, biologyLessons.size)
        biologyLessons.forEach { lesson ->
            assertTrue("${lesson.id} needs at least four measurable objectives", lesson.objectives.size >= 4)
            assertTrue("${lesson.id} needs at least eight teaching sections", lesson.sections.size >= 8)
            assertTrue("${lesson.id} needs a four-option knowledge check", lesson.checkOptions.size >= 4)
        }
    }

    @Test
    fun growthCatalogueObjectivesFollowCanonicalDeepLessonAndB8Sequence() {
        val lesson = LearningCatalog.topics.single { it.id == "bio-growth" }
        assertEquals(
            listOf(
                "Define growth and distinguish it from development",
                "Explain the conditions necessary for seed germination and relate them to seedling growth",
                "Differentiate epigeal and hypogeal germination using cotyledon position and embryonic-axis growth",
                "Explain the cell cycle, including G1, S and G2 phases, and describe the stages, products and significance of mitosis",
                "Explain meiosis, homologous chromosome pairing, crossing over and chromosome reduction",
                "Identify regions of growth in roots and shoots and explain how growth is measured",
                "Explain the roles of plant growth regulators and tropic responses"
            ),
            lesson.objectives
        )
        val deepObjectives = JambBiologyGrowthContent.forTopic("bio-growth").map { it.objective }
        assertTrue(deepObjectives[1].contains("conditions necessary for seed germination", ignoreCase = true))
        assertTrue(deepObjectives[2].contains("epigeal and hypogeal germination", ignoreCase = true))
        assertTrue(lesson.objectives[1].contains("seed germination", ignoreCase = true))
        assertTrue(lesson.objectives[2].contains("epigeal and hypogeal", ignoreCase = true))
    }

    @Test
    fun growthLessonTeachesCellCycleMitosisAndMeiosis() {
        val lesson = LearningCatalog.topics.single { it.id == "bio-growth" }
        val sectionText = lesson.sections.joinToString(" ") { it.first + " " + it.second }.lowercase()
        assertEquals(7, lesson.objectives.size)
        assertTrue(lesson.objectives.any { it.contains("cell cycle", ignoreCase = true) && it.contains("mitosis", ignoreCase = true) })
        assertTrue(lesson.objectives.any { it.contains("meiosis", ignoreCase = true) })
        assertTrue(sectionText.contains("g1"))
        assertTrue(sectionText.contains("s phase"))
        assertTrue(sectionText.contains("crossing over"))
        assertTrue(sectionText.contains("homologous chromosomes"))
        assertTrue(sectionText.contains("sister chromatids"))
        assertTrue(sectionText.contains("23"))
    }

    @Test
    fun heredityLessonTeachesABOMultipleAllelesAndCodominance() {
        val lesson = LearningCatalog.topics.single { it.id == "bio-heredity" }
        val content = lesson.sections.joinToString(" ") { it.first + " " + it.second }.lowercase()
        assertTrue(lesson.objectives.any { it.contains("ABO", ignoreCase = true) })
        assertTrue(content.contains("iᴬ"))
        assertTrue(content.contains("iᴮ"))
        assertTrue(content.contains("codominant"))
        assertTrue(content.contains("blood group ab"))
        assertTrue(content.contains("rh(d)"))
    }

    @Test
    fun heredityLessonExplainsXLinkedTransmissionByEachParent() {
        val lesson = LearningCatalog.topics.single { it.id == "bio-heredity" }
        val content = lesson.sections.joinToString(" ") { it.first + " " + it.second }.lowercase()
        assertTrue(content.contains("x-linked inheritance"))
        assertTrue(content.contains("carrier mother"))
        assertTrue(content.contains("father passes his x chromosome to daughters"))
        assertTrue(content.contains("y chromosome to sons"))
        assertTrue(content.contains("affected sons"))
    }

    @Test
    fun growthDeepLessonCoversCellDivisionPlantGrowthAndSeedGermination() {
        val objectives = JambBiologyGrowthContent.forTopic("bio-growth")
        assertEquals(7, objectives.size)
        val checks = objectives.flatMap { it.checks }
        assertEquals(39, checks.size)
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() &&
                objective.points.isNotEmpty() &&
                objective.traps.isNotEmpty() &&
                objective.checks.isNotEmpty() &&
                objective.points.all { point ->
                    point.heading.isNotBlank() && point.teaching.isNotBlank() &&
                        point.example.isNotBlank() && point.examFocus.isNotBlank()
                }
        })
        assertTrue(checks.all { check ->
            check.question.isNotBlank() && check.options.size == 4 &&
                check.answer in check.options.indices && check.explanation.isNotBlank()
        })
    }

    @Test
    fun biologyLessonKnowledgeCheckAnswersAreBalancedAcrossAllFourPositions() {
        val lessons = LearningCatalog.topics.filter { it.subjectCode == "BIO" }
        val counts = lessons.groupingBy { it.correctOption }.eachCount()
        assertEquals(setOf(0, 1, 2, 3), counts.keys)
        (0..3).forEach { optionIndex ->
            assertEquals("Biology lesson answers should be evenly distributed", 6, counts[optionIndex])
        }
    }

    @Test
    fun populationEcologyDeepLessonCoversAllSixSyllabusObjectives() {
        val objectives = JambBiologyPopulationContent.forTopic("bio-populations")
        assertEquals(6, objectives.size)
        assertTrue(JambBiologyPopulationContent.forTopic("bio-cell").isEmpty())
        val checks = objectives.flatMap { it.checks }
        assertEquals(30, checks.size)
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(checks.map { it.id }.containsAll(listOf("bio-pop-27", "bio-pop-28", "bio-pop-29", "bio-pop-30")))
        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() &&
                objective.points.size >= 2 &&
                objective.traps.isNotEmpty() &&
                objective.checks.isNotEmpty() &&
                objective.points.all { point ->
                    point.heading.isNotBlank() &&
                        point.teaching.length >= 700 &&
                        point.example.isNotBlank() &&
                        point.examFocus.isNotBlank()
                } &&
                objective.checks.all { check ->
                    check.pointIndex != null && check.pointIndex in objective.points.indices
                } &&
                objective.points.indices.all { pointIndex ->
                    objective.checks.any { it.pointIndex == pointIndex }
                }
        })
        assertTrue(checks.all { check ->
            check.question.isNotBlank() &&
                check.options.size == 4 &&
                check.options.toSet().size == 4 &&
                check.answer in check.options.indices &&
                check.explanation.isNotBlank() &&
                check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
        })
    }

    @Test
    fun populationEcologyTeachingIncludesCoreCalculationsAndDistinctions() {
        val content = JambBiologyPopulationContent.forTopic("bio-populations")
            .joinToString(" ") { objective ->
                objective.objective + " " + objective.points.joinToString(" ") { it.teaching }
            }.lowercase()
        listOf(
            "births + immigration", "deaths + emigration", "carrying capacity",
            "mark–release–recapture", "lincoln–petersen", "frequency", "percentage cover", "point-intercept", "cell-centre rule", "repeatable",
            "quadrats", "primary succession", "secondary succession",
            "density-dependent", "density-independent"
        ).forEach { term -> assertTrue("Missing population ecology concept: $term", content.contains(term)) }
    }

    @Test
    fun soilEcologyDeepLessonCoversSixObjectivesAndAssessesEachTeachingPoint() {
        val objectives = JambBiologySoilContent.forTopic("bio-soil")
        assertEquals(6, objectives.size)
        assertEquals(listOf(2, 3, 3, 2, 3, 3), objectives.map { it.points.size })
        assertTrue(JambBiologySoilContent.forTopic("bio-cell").isEmpty())
        val checks = objectives.flatMap { it.checks }
        assertEquals(27, checks.size)
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() && objective.points.size in 2..3 &&
                objective.traps.size >= 3 &&
                objective.points.all { point -> point.heading.isNotBlank() &&
                    point.teaching.length >= 700 && point.example.isNotBlank() && point.examFocus.isNotBlank()
                } && objective.checks.isNotEmpty() &&
                objective.points.indices.all { index -> objective.checks.any { it.pointIndex == index } } &&
                objective.checks.all { it.pointIndex != null && it.pointIndex in objective.points.indices }
        })
        assertTrue(checks.all { check -> check.question.isNotBlank() &&
            check.options.size == 4 && check.options.toSet().size == 4 &&
            check.answer in check.options.indices && check.explanation.isNotBlank() &&
            check.pointIndex != null && check.pointIndex >= 0 &&
            check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
        })
    }

    @Test
    fun soilEcologyTeachingCoversCorePropertiesProcessesAndConservation() {
        val content = JambBiologySoilContent.forTopic("bio-soil").joinToString(" ") { objective ->
            objective.objective + " " + objective.points.joinToString(" ") { it.teaching }
        }.lowercase()
        listOf("porosity", "permeability", "capillarity", "infiltration", "humus",
            "soil profile", "rhizobium", "nitrogen fixation", "sheet erosion", "rill erosion",
            "gully erosion", "salinisation", "leaching", "compaction", "fertility can be renewed", "contour farming", "terracing", "windbreaks"
        ).forEach { term -> assertTrue("Missing soil ecology concept: $term", content.contains(term)) }
    }


    @Test
    fun humansHealthEnvironmentDeepLessonCoversEightObjectivesAndAssessesEveryTeachingPoint() {
        val objectives = JambBiologyEnvironmentContent.forTopic("bio-environment")
        assertEquals(8, objectives.size)
        assertEquals(18, objectives.sumOf { it.points.size })
        assertTrue(JambBiologyEnvironmentContent.forTopic("bio-cell").isEmpty())
        val checks = objectives.flatMap { it.checks }
        assertEquals(51, checks.size)
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
        assertTrue(objectives.all { objective ->
            objective.objective.isNotBlank() && objective.points.isNotEmpty() &&
                objective.traps.size >= 3 && objective.checks.isNotEmpty() &&
                objective.points.all { point ->
                    point.heading.isNotBlank() && point.teaching.length >= 700 &&
                        point.example.isNotBlank() && point.examFocus.isNotBlank()
                } && objective.points.indices.all { index ->
                    objective.checks.any { it.pointIndex == index }
                } && objective.checks.all { check ->
                    check.pointIndex != null && check.pointIndex in objective.points.indices
                }
        })
        assertTrue(checks.all { check ->
            check.question.isNotBlank() && check.options.size == 4 &&
                check.options.toSet().size == 4 && check.answer in check.options.indices &&
                check.explanation.isNotBlank() &&
                check.distractorExplanations.keys == check.options.indices.filter { it != check.answer }.toSet()
        })
    }

    @Test
    fun humansHealthEnvironmentTeachingCoversCoreSyllabusAreas() {
        val content = JambBiologyEnvironmentContent.forTopic("bio-environment").joinToString(" ") { objective ->
            objective.objective + " " + objective.points.joinToString(" ") { it.teaching }
        }.lowercase()
        listOf("communicable", "non-communicable", "protozoan", "faecal–oral",
            "female anopheles", "vaccination", "antimicrobial resistance",
            "endemic", "onchocerciasis", "schistosomiasis", "simulium",
            "sedimentation", "activated-sludge", "biological treatment", "fever, chills", "watery diarrhoea", "night sweats",
            "yankari", "okomu", "eutrophication", "bioaccumulation", "biomagnification",
            "in-situ", "ex-situ", "sustainable", "drug abuse", "addiction", "physical dependence",
            "opioid overdose", "desertification", "shelterbelts", "nigeria national park service",
            "federal ministry of health", "who", "unicef", "red cross", "iucn", "wwf",
            "dracunculiasis", "guinea-worm", "meningococcal meningitis", "typhoid", "poliomyelitis",
            "gonorrhoea", "syphilis", "hiv").forEach { term ->
            assertTrue("Missing human/environment concept: $term", content.contains(term))
        }
    }


    @Test
    fun populationEcologyProjectFeedbackExplainsCorrectAndIncorrectChoices() {
        assertTrue(populationEcologyProjectFeedback(0, 1).contains("placement bias"))
        assertTrue(populationEcologyProjectFeedback(0, 0).contains("convenience sampling"))
        assertTrue(populationEcologyProjectFeedback(1, 1).contains("50 ÷ 5 = 10"))
        assertTrue(populationEcologyProjectFeedback(1, 2).contains("5 plants per quadrat"))
        assertTrue(populationEcologyProjectFeedback(2, 2).contains("remain in place"))
        assertTrue(populationEcologyProjectFeedback(2, 1).contains("Freely moving fish"))
    }

    @Test
    fun populationEcologyActivitiesAreRegisteredForTheirLesson() {
        assertTrue("bio-populations" in populationSamplingVirtualLabTopicIds)
        assertFalse("bio-ecology-factors" in populationSamplingVirtualLabTopicIds)
        assertEquals(
            setOf("population-estimator", "quadrat-sampling-simulation", "percentage-cover-point-intercept", "mark-release-recapture", "ecological-succession"),
            populationEcologyInteractiveActivityIds
        )
        assertTrue(LearningCatalog.find("bio-populations") != null)
    }

    @Test
    fun populationEcologyProjectHasSpecificVerificationAndThirtyMarkRubric() {
        assertEquals(30, populationEcologyProjectRubric.sumOf { it.second })
        val questions = populationEcologyProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("placement bias"))
        assertTrue(questions[1].second[questions[1].third].contains("10 plants/m²"))
        assertTrue(questions[2].second[questions[2].third].contains("rooted grass"))
    }

    @Test
    fun cellAtlasProjectHasTopicSpecificVerification() {
        val questions = cellAtlasProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("reference images"))
        assertTrue(questions[1].second[questions[1].third].contains("200×"))
        assertTrue(questions[2].second[questions[2].third].contains("too small"))
    }

    @Test
    fun evolutionSelectionProjectHasAssessedRubricAndSpecificVerification() {
        assertEquals(26, evolutionSelectionProjectRubric.sumOf { it.second })
        val questions = evolutionTheoryProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("reproductive success"))
        assertTrue(questions[1].second[questions[1].third].contains("survive and reproduce"))
        assertTrue(questions[2].second[questions[2].third].contains("random change"))
    }

    @Test
    fun evolutionEvidenceSynthesisProjectHasAssessedRubricAndSpecificVerification() {
        assertEquals(26, evolutionEvidenceSynthesisProjectRubric.sumOf { it.second })
        val questions = evolutionEvidenceProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("homologous structures"))
        assertTrue(questions[1].second[questions[1].third].contains("lower layer"))
        assertTrue(questions[2].second[questions[2].third].contains("other evidence"))
    }

    @Test
    fun biotechnologyIndustryProjectHasTopicSpecificVerification() {
        val questions = biotechnologyIndustryProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("aseptic technique"))
        assertTrue(questions[1].second[questions[1].third].contains("purified"))
        assertTrue(questions[2].second[questions[2].third].contains("controlled heat"))
    }

    @Test
    fun heredityBreedingProjectHasAssessedRubricAndSpecificVerification() {
        assertEquals(26, heredityBreedingProjectRubric.sumOf { it.second })
        assertTrue(heredityBreedingProjectRubric.all { it.first.isNotBlank() && it.second > 0 })

        val questions = heredityBreedingProjectVerificationQuestions()
        assertEquals(9, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("homozygosity"))
        assertTrue(questions[1].second[questions[1].third].contains("offspring vary"))
        assertTrue(questions[2].second[questions[2].third].contains("sample size"))
        assertTrue(questions[3].second[questions[3].third].contains("folding, processing"))
        assertTrue(questions[4].second[questions[4].third].contains("biological activity"))
        assertTrue(questions[5].second[questions[5].third].contains("purified insulin"))
        assertTrue(questions[6].first.contains("post-release monitoring"))
        assertTrue(questions[6].second[questions[6].third].contains("evidence is incomplete"))
        assertTrue(questions[7].first.contains("germline gene editing"))
        assertTrue(questions[7].second[questions[7].third].contains("inherited by descendants"))
        assertTrue(questions[8].first.contains("ABO blood groups"))
        assertTrue(questions[8].second[questions[8].third].contains("haemoglobin genotype"))
    }

    @Test
    fun geneticCounsellingProjectIsRegisteredInTheHeredityProjectStage() {
        val source = java.io.File("src/main/java/com/kaycee/meritprep/LearningCatalog.kt").readText()
        assertTrue(source.contains("GeneticCounsellingCaseStudyProject()"))
    }

    @Test
    fun variationPopulationProjectHasAssessedRubricAndSpecificVerification() {
        assertEquals(26, variationPopulationProjectRubric.sumOf { it.second })
        assertTrue(variationPopulationProjectRubric.all { it.first.isNotBlank() && it.second > 0 })

        val questions = variationPopulationProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("developmental stage"))
        assertTrue(questions[1].second[questions[1].third].contains("histogram"))
        assertTrue(questions[2].second[questions[2].third].contains("confounded"))
    }

    @Test
    fun soilConservationProjectHasACompleteTwentySixMarkRubricAndSpecificVerification() {
        assertEquals(26, soilConservationProjectRubric.sumOf { it.second })
        assertTrue(soilConservationProjectRubric.all { it.first.isNotBlank() && it.second > 0 })

        val questions = soilConservationProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].first.contains("quadrat", ignoreCase = true))
        assertEquals("72%", questions[0].second[questions[0].third])
        assertTrue(questions[1].second[questions[1].third].contains("dissolved substances"))
        assertTrue(questions[2].second[questions[2].third].contains("consistent method"))
    }



    @Test
    fun environmentalHealthProjectHasACompleteRubricAndSpecificVerification() {
        assertEquals(26, communityEnvironmentalHealthProjectRubric.sumOf { it.second })
        assertTrue(communityEnvironmentalHealthProjectRubric.all { it.first.isNotBlank() && it.second > 0 })

        val questions = environmentHealthProjectVerificationQuestions()
        assertEquals(3, questions.size)
        questions.forEach { question ->
            assertTrue(question.first.isNotBlank())
            assertEquals(4, question.second.size)
            assertEquals(4, question.second.toSet().size)
            assertTrue(question.third in question.second.indices)
        }
        assertTrue(questions[0].second[questions[0].third].contains("vector-control"))
        assertTrue(questions[1].second[questions[1].third].contains("dated observable evidence"))
        assertTrue(questions[2].second[questions[2].third].contains("same defined area"))
    }


}
