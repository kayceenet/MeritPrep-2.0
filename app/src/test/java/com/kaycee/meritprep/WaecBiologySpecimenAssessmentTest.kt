package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WaecBiologySpecimenAssessmentTest {
    @Test
    fun evidenceSubmissionRoundTripsAllFieldsAndCheckedCriteria() {
        val original = WaecSpecimenEvidenceSubmission(
            photoUri = "content://photos/specimen-1",
            observation = "Three distinct structures are visible.",
            inference = "The specimen is consistent with the identified stage.",
            feedback = "Improve label-line placement.",
            submitted = true,
            checkedCriteria = listOf("observed", "labels", "title"),
            savedAt = 1_800_000_000_000L
        )

        val restored = WaecSpecimenEvidenceSubmission.fromStorageString(
            original.toStorageString()
        )

        assertEquals(original, restored)
    }

    @Test
    fun evidenceSubmissionHandlesOlderOrIncompleteSavedRecordsSafely() {
        val incomplete = WaecSpecimenEvidenceSubmission(
            photoUri = "content://legacy/photo",
            observation = "Observed detail",
            inference = "",
            feedback = "",
            submitted = false,
            checkedCriteria = emptyList(),
            savedAt = 0L
        )
        val restored = WaecSpecimenEvidenceSubmission.fromStorageString(
            incomplete.toStorageString()
        )

        assertEquals(incomplete, restored)
    }

    @Test
    fun evidenceSubmissionEscapesDelimitersAndUnicodeInLearnerNotes() {
        val original = WaecSpecimenEvidenceSubmission(
            photoUri = "content://photos/a|b",
            observation = "I observed a label, line and shell: ✓",
            inference = "The structure's function is not inferred from appearance alone.",
            feedback = "Check comma, pipe | and line breaks.\nThen revise.",
            submitted = true,
            checkedCriteria = listOf("observed|actual", "labels, correct", "title"),
            savedAt = 123456L
        )
        assertEquals(
            original,
            WaecSpecimenEvidenceSubmission.fromStorageString(original.toStorageString())
        )
    }

    @Test
    fun timedPracticalContainsDistinctReproductionSpecimenStations() {
        val tasks = WaecBiologySpecimenAssessment.tasks.associateBy { it.id }
        assertEquals(
            setOf("butterfly", "cockroach", "catfish-eggs", "bird-egg", "uterus-fetus", "placenta", "flower", "flower-ovary", "female-reproductive-system", "orange", "coconut", "chilli"),
            tasks.keys
        )
        assertTrue(tasks.getValue("butterfly").requiredLabels.containsAll(listOf("Egg", "Larva (caterpillar)", "Pupa (chrysalis)", "Adult")))
        assertTrue(tasks.getValue("cockroach").requiredLabels.containsAll(listOf("Ootheca (egg case)", "Nymph", "Adult")))
        assertTrue(tasks.getValue("cockroach").requiredLabels.none { it.contains("pupa", ignoreCase = true) })
        assertTrue(tasks.getValue("butterfly").markingPoints.any { it.contains("complete metamorphosis") })
        assertTrue(tasks.getValue("cockroach").markingPoints.any { it.contains("no pupal stage") })
        assertTrue(tasks.getValue("placenta").markingPoints.any { it.contains("placental barrier") })
        assertTrue(tasks.getValue("placenta").markingPoints.any { it.contains("umbilical arteries") })
        assertTrue(tasks.getValue("placenta").markingPoints.any { it.contains("umbilical vein") })
        assertTrue(tasks.getValue("orange").markingPoints.any { it.contains("hesperidium") })
        assertTrue(tasks.getValue("coconut").markingPoints.any { it.contains("fibrous drupe") })
        assertTrue(tasks.getValue("chilli").markingPoints.any { it.contains("berry") })
        assertTrue(tasks.getValue("catfish-eggs").requiredLabels.contains("Egg cluster"))
        assertTrue(tasks.getValue("bird-egg").requiredLabels.containsAll(listOf("Albumen", "Yolk", "Germinal disc", "Chalaza")))
        assertTrue(tasks.getValue("uterus-fetus").requiredLabels.containsAll(listOf("Uterus", "Foetus", "Placenta", "Umbilical cord")))
        assertTrue(tasks.getValue("placenta").requiredLabels.containsAll(listOf("Umbilical arteries", "Umbilical vein", "Amnion")))
        assertTrue(tasks.getValue("flower-ovary").requiredLabels.containsAll(listOf("Ovary wall", "Locule", "Placenta", "Ovules")))
        assertTrue(tasks.values.all { it.instruction.isNotBlank() && it.interpretationPrompt.isNotBlank() })
    }

    @Test
    fun everySpecimenStationHasUniqueIdentityAndAUsableMarkingGuide() {
        val tasks = WaecBiologySpecimenAssessment.tasks

        assertTrue(tasks.isNotEmpty())
        assertEquals(tasks.size, tasks.map { it.id }.toSet().size)
        tasks.forEach { task ->
            assertTrue(task.id.isNotBlank())
            assertTrue(task.title.isNotBlank())
            assertTrue(task.instruction.isNotBlank())
            assertTrue(task.interpretationPrompt.isNotBlank())
            assertTrue(task.requiredLabels.isNotEmpty())
            assertEquals(task.requiredLabels.size, task.requiredLabels.toSet().size)
            assertTrue(task.requiredLabels.all { it.isNotBlank() })
            assertTrue(task.markingPoints.isNotEmpty())
            assertTrue(task.markingPoints.all { it.isNotBlank() })
        }
    }

    @Test
    fun waec2023PaperThreeMarkingPointsCoverClassificationReproductiveModesAndObservation() {
        val tasks = WaecBiologySpecimenAssessment.tasks.associateBy { it.id }
        val catfish = tasks.getValue("catfish-eggs").markingPoints.joinToString(" ").lowercase()
        val birdEgg = tasks.getValue("bird-egg").markingPoints.joinToString(" ").lowercase()
        val uterus = tasks.getValue("uterus-fetus").markingPoints.joinToString(" ").lowercase()
        val ovary = tasks.getValue("flower-ovary").markingPoints.joinToString(" ").lowercase()

        assertTrue(catfish.contains("external fertilisation and oviparous"))
        assertTrue(catfish.contains("chordata"))
        assertTrue(catfish.contains("osteichthyes"))
        assertTrue(catfish.contains("pond"))
        assertTrue(catfish.contains("more numerous and clustered"))
        assertTrue(catfish.contains("hard calcareous shell"))
        assertTrue(catfish.contains("small versus large"))
        assertTrue(catfish.contains("soft versus hard"))
        assertTrue(catfish.contains("actual specimen colour"))
        assertTrue(birdEgg.contains("albumen"))
        assertTrue(birdEgg.contains("reduces water loss"))
        assertTrue(birdEgg.contains("gaseous exchange"))
        assertTrue(birdEgg.contains("supplies water and protein"))
        assertTrue(birdEgg.contains("principal stored food reserve"))
        assertTrue(birdEgg.contains("suspend and help keep the yolk"))
        assertTrue(birdEgg.contains("chalaza"))
        assertTrue(birdEgg.contains("vitelline membrane"))
        assertTrue(birdEgg.contains("shell membranes lie just inside the shell"))
        assertTrue(birdEgg.contains("vitelline membrane surrounds the yolk"))
        assertTrue(birdEgg.contains("do not label them as the same structure"))
        assertTrue(birdEgg.contains("unfertilised egg"))
        assertTrue(uterus.contains("mammalia"))
        assertTrue(uterus.contains("viviparity"))
        assertTrue(ovary.contains("angiospermophyta"))
        assertTrue(ovary.contains("magnoliopsida"))
        assertTrue(ovary.contains("ovule normally develops into a seed"))
        assertTrue(ovary.contains("ovary develops into the fruit"))
        assertTrue(ovary.contains("marginal placentation"))
    }

    @Test
    fun flowerStationTeachesDoubleFertilisationAndFruitDevelopmentWithWaecEvidence() {
        val task = WaecBiologySpecimenAssessment.tasks.first { it.id == "flower" }
        val points = task.markingPoints.joinToString(" ").lowercase()

        assertTrue(task.requiredLabels.containsAll(listOf(
            "Stigma", "Style", "Ovary", "Ovule", "Anther", "Filament"
        )))
        assertTrue(task.instruction.contains("papilionaceous"))
        assertTrue(points.contains("pollen tube"))
        assertTrue(points.contains("two male gametes"))
        assertTrue(points.contains("double fertilisation"))
        assertTrue(points.contains("primary endosperm nucleus"))
        assertTrue(points.contains("zygote develops into the embryo"))
        assertTrue(points.contains("ovule develops into a seed"))
        assertTrue(points.contains("ovary develops into the fruit"))
        assertTrue(points.contains("waec biology paper 3, aug–sept 2021"))
        assertTrue(points.contains("marginal placentation"))
        assertTrue(points.contains("explosive fruit dispersal"))
        assertTrue(points.contains("standard petal attracts"))
        assertTrue(points.contains("hairy stigma"))
        assertTrue(points.contains("long filament"))
        assertTrue(points.contains("ovary develops into the pod"))
        assertTrue(points.contains("pericarp or fruit wall"))
        assertTrue(points.contains("delonix"))
        assertTrue(points.contains("moringa"))
        assertTrue(points.contains("explosive mechanism"))
    }

    @Test
    fun femaleReproductiveDiagramStationMatchesWaecFrontViewRequirements() {
        val task = WaecBiologySpecimenAssessment.tasks.first { it.id == "female-reproductive-system" }
        assertTrue(task.requiredLabels.containsAll(listOf(
            "Two ovaries", "Two oviducts / fallopian tubes", "Fallopian funnels / fimbriae",
            "Uterus", "Endometrium / uterine lining", "Cervix", "Vagina", "Vulva"
        )))
        assertTrue(task.instruction.contains("both ovaries"))
        assertTrue(task.instruction.contains("8–10 cm"))
        assertTrue(task.instruction.contains("ruled label lines"))
        assertTrue(task.instruction.contains("Do not include kidneys"))
        assertTrue(task.markingPoints.any { it.contains("8–10 cm") })
        assertTrue(task.markingPoints.any { it.contains("funnel-shaped ends") })
        assertTrue(task.markingPoints.any { it.contains("ruled label lines") })
        assertTrue(task.markingPoints.any { it.contains("urinary/urinogenital-system") })
        assertTrue(task.markingPoints.any { it.contains("developing oocytes within follicles") })
        assertTrue(task.markingPoints.any { it.contains("secondary oocyte") })
        assertFalse(task.markingPoints.any { it.contains("Ovaries produce ova") })
    }

    @Test
    fun magnificationUsesImageSizeDividedByActualSizeAndRejectsInvalidMeasurements() {
        assertEquals(4.0, WaecBiologySpecimenAssessment.calculateMagnification(20.0, 5.0)!!, 0.0001)
        assertEquals(0.5, WaecBiologySpecimenAssessment.calculateMagnification(5.0, 10.0)!!, 0.0001)
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(0.0, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(5.0, 0.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(-1.0, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(Double.NaN, 5.0))
        assertEquals(null, WaecBiologySpecimenAssessment.calculateMagnification(5.0, Double.POSITIVE_INFINITY))
    }

    @Test
    fun selfMarkingRubricHasUniqueCriteriaAndTransparentTenPointTotal() {
        val criteria = WaecBiologySpecimenAssessment.criteria
        assertEquals(criteria.size, criteria.map { it.id }.toSet().size)
        assertEquals(10, criteria.sumOf { it.points })
        assertEquals(10, WaecBiologySpecimenAssessment.maximumScore)
        assertTrue(criteria.first { it.id == "title" }.title.contains("magnification", ignoreCase = true))
        assertEquals(10, WaecBiologySpecimenAssessment.score(criteria.map { it.id }.toSet()))
        assertEquals(0, WaecBiologySpecimenAssessment.score(emptySet()))
    }

    @Test
    fun rubricScoreIgnoresUnknownCriteriaAndUsesClearPerformanceBands() {
        assertEquals(2, WaecBiologySpecimenAssessment.score(setOf("observed", "unknown")))
        assertEquals("Strong practical presentation", WaecBiologySpecimenAssessment.performanceBand(9))
        assertEquals("Good foundation; refine the missed criteria", WaecBiologySpecimenAssessment.performanceBand(7))
        assertEquals("Developing; revise drawing and labelling technique", WaecBiologySpecimenAssessment.performanceBand(5))
        assertEquals("Needs further practice before examination conditions", WaecBiologySpecimenAssessment.performanceBand(4))
    }

    @Test
    fun practiceTimerIsClearlyConfiguredAsMeritprepPracticeTime() {
        assertEquals(1_200, WaecBiologySpecimenAssessment.practiceDurationSeconds)
    }

    @Test
    fun fruitStationsTeachDistinctPericarpStructuresAndAvoidGenericFruitAssumptions() {
        val tasks = WaecBiologySpecimenAssessment.tasks.associateBy { it.id }
        val orange = tasks.getValue("orange")
        val coconut = tasks.getValue("coconut")
        val chilli = tasks.getValue("chilli")
        val orangeGuide = orange.markingPoints.joinToString(" ").lowercase()
        val coconutGuide = coconut.markingPoints.joinToString(" ").lowercase()
        val chilliGuide = chilli.markingPoints.joinToString(" ").lowercase()

        assertTrue(orange.instruction.contains("transverse section"))
        assertTrue(orange.requiredLabels.containsAll(listOf(
            "Exocarp / flavedo", "Albedo / spongy mesocarp",
            "Endocarp / juice vesicles", "Segment wall"
        )))
        assertTrue(orangeGuide.contains("oil glands"))
        assertTrue(orangeGuide.contains("membranous septa"))
        assertTrue(orangeGuide.contains("not a drupe"))

        assertTrue(coconut.instruction.contains("longitudinal section"))
        assertTrue(coconut.requiredLabels.containsAll(listOf(
            "Fibrous mesocarp / husk", "Hard endocarp / shell",
            "Solid endosperm / kernel", "Liquid endosperm"
        )))
        assertTrue(coconutGuide.contains("coconut water"))
        assertTrue(coconutGuide.contains("seed coat lies inside it"))
        assertTrue(coconutGuide.contains("fibrous drupe"))

        assertTrue(chilli.instruction.contains("longitudinal section"))
        assertTrue(chilli.requiredLabels.containsAll(listOf(
            "Exocarp", "Mesocarp", "Endocarp", "Placenta", "Attached seeds"
        )))
        assertTrue(chilliGuide.contains("ovary wall"))
        assertTrue(chilliGuide.contains("ovules develop into seeds"))
        assertTrue(chilliGuide.contains("locule number or seed distribution"))
        assertFalse(tasks.containsKey("fruit"))
    }


    @Test
    fun metamorphosisPercentagesUseObservedDenominatorsAndRejectInvalidCounts() {
        assertEquals(40.0, WaecMetamorphosisDataPractice.percentage(8, 20)!!, 0.0001)
        assertEquals(0.0, WaecMetamorphosisDataPractice.percentage(0, 20)!!, 0.0001)
        assertEquals(100.0, WaecMetamorphosisDataPractice.percentage(20, 20)!!, 0.0001)
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(-1, 20))
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(21, 20))
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(1, 0))
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(0, -1))
    }

    @Test
    fun speciesDevelopmentReferencesHaveValidRangesAndDirectSourceLinks() {
        val references = WaecMetamorphosisDataPractice.sourcedDevelopmentReferences

        assertEquals(2, references.size)
        assertEquals(
            setOf("Danaus plexippus", "Blattella germanica"),
            references.map { it.scientificName }.toSet()
        )
        references.forEach { reference ->
            assertTrue(reference.species.isNotBlank())
            assertTrue(reference.reportedDuration.isNotBlank())
            assertTrue(reference.conditions.isNotBlank())
            assertTrue(reference.sourceName.isNotBlank())
            assertTrue(reference.sourceUrl.startsWith("https://"))
            assertTrue(reference.stages.isNotEmpty())
            reference.stages.forEach { stage ->
                assertTrue(stage.stage.isNotBlank())
                assertTrue(stage.minimumDays >= 0)
                assertTrue(stage.maximumDays >= stage.minimumDays)
            }
        }
    }

    @Test
    fun metamorphosisQuestionsHaveUniqueOptionsAndSpecificFeedbackForEveryDistractor() {
        val questions = WaecMetamorphosisDataPractice.questions
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        questions.forEach { question ->
            assertEquals(4, question.options.size)
            assertTrue(question.options.contains(question.correctOption))
            assertEquals(question.options.size, question.options.toSet().size)
            assertEquals(
                question.options.toSet() - question.correctOption,
                question.distractorExplanations.keys
            )
            assertTrue(question.explanation.isNotBlank())
            assertTrue(question.distractorExplanations.values.all { it.isNotBlank() })
        }
    }

    @Test
    fun butterflyAndCockroachDatasetsUseBiologicallyDistinctStages() {
        val butterfly = WaecMetamorphosisDataPractice.butterflyObservations
        val cockroach = WaecMetamorphosisDataPractice.cockroachObservations

        assertTrue(butterfly.any { it.larvaeOrNymphs > 0 })
        assertTrue(butterfly.any { it.pupae > 0 })
        assertTrue(butterfly.any { it.adults > 0 })

        assertEquals(20, cockroach.first().eggs)
        assertEquals(18, cockroach[1].larvaeOrNymphs)
        assertTrue(cockroach.any { it.larvaeOrNymphs > 0 })
        assertTrue(cockroach.any { it.adults > 0 })
        assertTrue(cockroach.all { it.pupae == 0 })
    }

    @Test
    fun metamorphosisObservationTablesHaveOrderedDaysAndValidObservedCounts() {
        listOf(
            WaecMetamorphosisDataPractice.butterflyObservations,
            WaecMetamorphosisDataPractice.cockroachObservations
        ).forEach { observations ->
            assertTrue(observations.isNotEmpty())
            assertTrue(observations.all { it.day >= 0 && it.observedTotal > 0 })
            assertTrue(observations.all {
                it.eggs >= 0 && it.larvaeOrNymphs >= 0 && it.pupae >= 0 && it.adults >= 0
            })
            assertTrue(observations.zipWithNext().all { (first, second) -> second.day > first.day })
        }
        assertTrue(WaecMetamorphosisDataPractice.butterflyObservations.any { it.pupae > 0 })
        assertTrue(WaecMetamorphosisDataPractice.cockroachObservations.all { it.pupae == 0 })
    }

}
