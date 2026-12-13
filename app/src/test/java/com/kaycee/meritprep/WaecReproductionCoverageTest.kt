package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WaecReproductionCoverageTest {
    @Test
    fun vertebrateComparisonIncludesAllFiveRequiredGroupsAndDistinguishingFeatures() {
        val profiles = waecAnimalReproductionProfiles()
        assertEquals(listOf("Fish", "Amphibians", "Reptiles", "Birds", "Mammals"), profiles.map { it.first })
        val fish = profiles.first { it.first == "Fish" }.second
        val amphibian = profiles.first { it.first == "Amphibians" }.second
        val reptile = profiles.first { it.first == "Reptiles" }.second
        val bird = profiles.first { it.first == "Birds" }.second
        val mammal = profiles.first { it.first == "Mammals" }.second
        assertTrue(fish.contains("external", ignoreCase = true))
        assertTrue(amphibian.contains("tadpole", ignoreCase = true))
        assertTrue(reptile.contains("leathery", ignoreCase = true))
        assertTrue(bird.contains("incubation", ignoreCase = true))
        assertTrue(mammal.contains("placenta", ignoreCase = true))
        assertTrue(mammal.contains("Monotremes", ignoreCase = true))
    }

    @Test
    fun fruitProfilesCoverDryFleshyAggregateMultipleAndDispersalExamples() {
        val profiles = waecFruitProfiles()
        assertTrue(profiles.size >= 8)
        val all = profiles.joinToString(" ") { "${it.specimen} ${it.classification} ${it.dispersal}" }
        listOf("drupe", "berry", "hesperidium", "legume", "caryopsis", "aggregate", "multiple fruit", "explosive", "water").forEach {
            assertTrue("Missing fruit or dispersal concept: $it", all.contains(it, ignoreCase = true))
        }
    }
    @Test
    fun mammalianReproductiveSpecimenCoversMaleFemaleOrgansAndTheirFunctions() {
        val structures = waecMammalianReproductiveStructures()
        val male = structures.filter { it.system == "Male" }.map { it.structure }.toSet()
        val female = structures.filter { it.system == "Female" }.map { it.structure }.toSet()
        assertTrue(male.containsAll(setOf("Scrotum", "Testis", "Epididymis", "Vas deferens", "Seminal vesicles", "Prostate gland", "Bulbourethral glands", "Urethra", "Penis")))
        assertTrue(female.containsAll(setOf("Ovary", "Oviduct", "Uterus", "Endometrium", "Cervix", "Vagina", "Vulva")))
        assertTrue(structures.all { it.location.isNotBlank() && it.function.length >= 35 })
        assertTrue(structures.first { it.structure == "Oviduct" }.function.contains("ampulla"))
        assertTrue(structures.first { it.structure == "Endometrium" }.function.contains("implantation"))
    }

    @Test
    fun birdEggAndMammalianPlacentalConnectionCoverNourishmentAndProtection() {
        val egg = waecBirdEggParts()
        val placenta = waecPlacentalConnectionParts()
        assertTrue(egg.map { it.part }.containsAll(setOf("Shell", "Shell membranes", "Albumen", "Yolk", "Chalazae", "Germinal disc")))
        assertTrue(egg.first { it.part == "Albumen" }.function.contains("water"))
        assertTrue(egg.first { it.part == "Yolk" }.function.contains("nutrient"))
        assertTrue(placenta.map { it.part }.containsAll(setOf("Placenta", "Umbilical cord", "Amnion", "Amniotic fluid")))
        val placentalFunction = placenta.first { it.part == "Placenta" }.function
        assertTrue(placentalFunction.contains("separate circulations"))
        val cord = placenta.first { it.part == "Umbilical cord" }.function
        assertTrue(cord.contains("two umbilical arteries"))
        assertTrue(cord.contains("one umbilical vein"))
        assertTrue(placenta.first { it.part == "Amnion" }.function.contains("cushions"))
    }

    @Test
    fun oviparityAndViviparityAreDistinguishedWithoutOvergeneralising() {
        val modes = waecReproductiveModes()
        assertEquals(listOf("Oviparity", "Viviparity"), modes.map { it.mode })
        assertTrue(modes.first().description.contains("outside"))
        assertTrue(modes.last().description.contains("inside"))
        assertTrue(modes.last().description.contains("placenta"))
        assertTrue(modes.last().example.contains("placental mammals"))
    }

    @Test
    fun houseflyLifeHistoryAndCourtshipObservationPromptsCoverNigeriaSectionC() {
        val stages = waecHouseflyLifeStages()
        assertEquals(listOf("Egg", "Larva (maggot)", "Pupa", "Adult"), stages.map { it.first })
        assertTrue(stages.first { it.first == "Larva (maggot)" }.second.contains("moults"))
        assertTrue(stages.first { it.first == "Pupa" }.second.contains("puparium"))
        val prompts = waecCourtshipObservationPrompts()
        assertEquals(listOf("Pairing", "Display", "Territoriality", "Seasonal migration"), prompts.map { it.first })
        assertTrue(prompts.first { it.first == "Display" }.second.contains("peacock"))
        assertTrue(prompts.first { it.first == "Territoriality" }.second.contains("lizard"))
        assertTrue(prompts.first { it.first == "Seasonal migration" }.second.contains("herrings"))
        assertTrue(prompts.all { it.second.contains("observ", ignoreCase = true) })
    }

    @Test
    fun flowerPollinationProfilesContrastAdaptationsAndNamedExamples() {
        val profiles = waecFlowerPollinationProfiles().toMap()
        assertEquals(setOf("Insect-pollinated", "Wind-pollinated"), profiles.keys)
        val insect = profiles.getValue("Insect-pollinated")
        val wind = profiles.getValue("Wind-pollinated")
        listOf("conspicuous petals", "nectar", "sticky", "hibiscus").forEach {
            assertTrue("Insect-pollinated profile is missing $it", insect.contains(it, ignoreCase = true))
        }
        listOf("dangling anthers", "light pollen", "feathery stigma", "maize").forEach {
            assertTrue("Wind-pollinated profile is missing $it", wind.contains(it, ignoreCase = true))
        }
    }

    @Test
    fun pollenTubeVirtualLabSeparatesPollinationFromDoubleFertilisation() {
        val stages = waecPollenTubeLabStages()
        assertEquals(listOf("Pollen deposition", "Pollen germination", "Tube growth", "Ovule entry", "Double fertilisation"), stages.map { it.first })
        assertTrue(stages.first().second.contains("not fertilisation"))
        val doubleFertilisation = stages.last().second
        assertTrue(doubleFertilisation.contains("2n"))
        assertTrue(doubleFertilisation.contains("3n"))
        assertTrue(waecPollenTubeCanProgress(true, true))
        assertTrue(!waecPollenTubeCanProgress(false, true))
        assertTrue(!waecPollenTubeCanProgress(true, false))
        assertTrue(!waecPollenTubeCanProgress(false, false))
    }

    @Test
    fun pollenGerminationPracticalAndEmbryoDevelopmentHaveObservableAssessmentSteps() {
        val steps = waecPollenGerminationPracticalSteps()
        assertTrue(steps.size >= 7)
        val method = steps.joinToString(" ").lowercase()
        listOf("sucrose", "same species", "moist chamber", "microscope", "pollen tube", "percentage germination", "draw").forEach {
            assertTrue("Pollen practical is missing $it", method.contains(it))
        }
        val stages = waecFlowerEmbryoDevelopmentStages()
        assertEquals(listOf("Zygote", "Proembryo", "Globular stage", "Heart-shaped stage", "Torpedo stage", "Mature embryo"), stages.map { it.first })
        assertTrue(stages.last().second.contains("scutellum"))
        assertTrue(stages.first().second.contains("diploid"))
    }

    @Test
    fun pollenGerminationPercentageCalculatesValidCountsAndRejectsInvalidObservations() {
        assertEquals(75.0, pollenGerminationPercentage(15, 20)!!, 0.0001)
        assertEquals(0.0, pollenGerminationPercentage(0, 20)!!, 0.0001)
        assertEquals(100.0, pollenGerminationPercentage(20, 20)!!, 0.0001)
        assertEquals(null, pollenGerminationPercentage(1, 0))
        assertEquals(null, pollenGerminationPercentage(-1, 10))
        assertEquals(null, pollenGerminationPercentage(11, 10))
    }

    @Test
    fun butterflyAndCockroachMetamorphosisStagesAreDistinguished() {
        val profiles = waecInsectMetamorphosisProfiles().associateBy { it.insect }
        val butterfly = profiles.getValue("Butterfly")
        val cockroach = profiles.getValue("Cockroach")
        assertEquals("Complete metamorphosis", butterfly.type)
        assertEquals(listOf("Egg", "Larva (caterpillar)", "Pupa (chrysalis)", "Adult"), butterfly.stages.map { it.first })
        assertEquals("Incomplete metamorphosis", cockroach.type)
        assertEquals(listOf("Egg case (ootheca)", "Nymph", "Adult"), cockroach.stages.map { it.first })
        assertTrue(cockroach.stages.none { it.first.contains("pupa", ignoreCase = true) })
        assertTrue(cockroach.stages[1].second.contains("moults"))
    }

    @Test
    fun mammalianGameteDrawingLabelsCoverSpermAndOvumAdaptations() {
        val labels = waecGameteDrawingLabels()
        assertTrue(labels.getValue("Sperm").containsAll(setOf("Acrosome", "Haploid nucleus", "Mitochondria", "Flagellum")))
        assertTrue(labels.getValue("Ovum").containsAll(setOf("Haploid nucleus", "Cytoplasm", "Zona pellucida", "Corona radiata")))
    }

    @Test
    fun fruitSpecimenDrawingLabelsCoverWaecInternalStructures() {
        val labels = waecFruitInternalStructureLabels()
        assertEquals(setOf("Pea pod", "Orange", "Maize grain", "Tomato"), labels.keys)
        assertTrue(labels.getValue("Pea pod").containsAll(setOf("Pericarp (pod wall)", "Dorsal and ventral sutures", "Seeds")))
        assertTrue(labels.getValue("Orange").containsAll(setOf("Epicarp (flavedo)", "Mesocarp (white albedo)", "Endocarp segments", "Juice vesicles")))
        assertTrue(labels.getValue("Maize grain").containsAll(setOf("Pericarp fused to seed coat", "Endosperm", "Scutellum", "Plumule", "Radicle")))
        assertTrue(labels.getValue("Tomato").containsAll(setOf("Pericarp", "Locules", "Placenta", "Seeds")))
    }


    @Test
    fun practicalStationsIncludeWaec2023ReproductiveSpecimenTypes() {
        val tasks = WaecBiologySpecimenAssessment.tasks.associateBy { it.id }
        assertTrue(tasks.keys.containsAll(setOf(
            "catfish-eggs", "bird-egg", "uterus-fetus", "flower-ovary", "female-reproductive-system", "placenta"
        )))
        val catfish = tasks.getValue("catfish-eggs")
        assertTrue(catfish.title.contains("Catfish"))
        assertTrue(catfish.requiredLabels.contains("Egg cluster"))
        assertTrue(catfish.interpretationPrompt.contains("WAEC 2023 Paper 3"))
        assertTrue(catfish.markingPoints.any { it.contains("external fertilisation") })
        val birdEgg = tasks.getValue("bird-egg")
        assertTrue(birdEgg.requiredLabels.containsAll(setOf("Shell", "Albumen", "Yolk", "Chalaza")))
        val uterus = tasks.getValue("uterus-fetus")
        assertTrue(uterus.requiredLabels.containsAll(setOf("Uterus", "Foetus", "Placenta", "Umbilical cord")))
        assertTrue(uterus.interpretationPrompt.contains("viviparity"))
        val ovary = tasks.getValue("flower-ovary")
        assertTrue(ovary.requiredLabels.containsAll(setOf("Ovary wall", "Locule", "Placenta", "Ovules")))
        assertTrue(ovary.interpretationPrompt.contains("ovules develop into seeds"))
        val femaleSystem = tasks.getValue("female-reproductive-system")
        assertTrue(femaleSystem.requiredLabels.containsAll(setOf("Two ovaries", "Two oviducts / fallopian tubes", "Fallopian funnels / fimbriae", "Uterus", "Cervix", "Vagina", "Vulva")))
        assertTrue(femaleSystem.interpretationPrompt.contains("site of fertilisation"))
        assertTrue(femaleSystem.markingPoints.any { it.contains("Fimbriae") })
        listOf(catfish, birdEgg, uterus, ovary, femaleSystem).forEach { task ->
            assertTrue("${task.id} is missing marking guidance", task.markingPoints.size >= 4)
            assertTrue(task.markingPoints.all { it.length >= 35 })
        }
        assertTrue(catfish.markingPoints.any { it.contains("external fertilisation") })
        assertTrue(birdEgg.markingPoints.any { it.contains("Germinal disc") })
        assertTrue(uterus.markingPoints.any { it.contains("umbilical vein") })
        assertTrue(ovary.markingPoints.any { it.contains("pericarp") })
    }

    @Test
    fun metamorphosisDataPracticeUsesTransparentSimulatedCohortsAndCorrectStagePatterns() {
        val butterfly = WaecMetamorphosisDataPractice.butterflyObservations
        val cockroach = WaecMetamorphosisDataPractice.cockroachObservations
        assertEquals(listOf(0, 3, 6, 9, 12, 15, 18), butterfly.map { it.day })
        assertEquals(listOf(0, 5, 10, 15, 20, 25, 30), cockroach.map { it.day })
        assertTrue(butterfly.all { it.observedTotal <= 20 })
        assertTrue(cockroach.all { it.observedTotal <= 20 })
        assertEquals(20, butterfly.first().observedTotal)
        assertEquals(18, butterfly.last().observedTotal)
        assertEquals(18, cockroach.last().observedTotal)
        assertTrue(butterfly.any { it.pupae > 0 })
        assertTrue(cockroach.all { it.pupae == 0 })
        assertTrue(butterfly.last().adults == 18)
        assertTrue(cockroach.last().adults == 18)
    }

    @Test
    fun sourcedMetamorphosisDurationRangesAreSpeciesSpecificAndAddCorrectly() {
        val references = WaecMetamorphosisDataPractice.sourcedDevelopmentReferences.associateBy { it.species }
        val monarch = references.getValue("Monarch butterfly")
        val germanCockroach = references.getValue("German cockroach")
        assertEquals("Danaus plexippus", monarch.scientificName)
        assertTrue(monarch.reportedDuration.contains("17–37 days"))
        assertTrue(germanCockroach.reportedDuration.contains("70–100 days"))
        assertTrue(germanCockroach.conditions.contains("6–10 days"))
        assertTrue(monarch.conditions.contains("22–32°C"))
        assertTrue(monarch.sourceUrl.startsWith("https://www.fws.gov/"))
        assertTrue(germanCockroach.sourceUrl.startsWith("https://content.ces.ncsu.edu/"))
        assertTrue(references.values.all { profile ->
            profile.stages.isNotEmpty() &&
                profile.stages.all { it.minimumDays > 0 && it.maximumDays >= it.minimumDays }
        })
    }

    @Test
    fun metamorphosisDataPracticeCalculatesPercentagesUsingValidDenominators() {
        assertEquals(40.0, WaecMetamorphosisDataPractice.percentage(8, 20)!!, 0.0001)
        assertEquals(33.3333, WaecMetamorphosisDataPractice.percentage(6, 18)!!, 0.001)
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(1, 0))
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(-1, 10))
        assertEquals(null, WaecMetamorphosisDataPractice.percentage(11, 10))
    }

    @Test
    fun metamorphosisQuestionsExplainEveryCorrectAndIncorrectOption() {
        val questions = WaecMetamorphosisDataPractice.questions
        assertEquals(6, questions.size)
        questions.forEach { question ->
            assertTrue(question.prompt.isNotBlank())
            assertTrue(question.explanation.length > 40)
            assertTrue(question.options.contains(question.correctOption))
            val incorrect = question.options.filterNot { it == question.correctOption }
            assertEquals(incorrect.toSet(), question.distractorExplanations.keys)
            assertTrue(question.distractorExplanations.values.all { it.length > 25 })
        }
        assertTrue(questions.first { it.id == "cockroach-stage" }.explanation.contains("no pupal stage"))
        assertTrue(questions.first { it.id == "missing-individuals" }.explanation.contains("cannot decide"))
        assertTrue(questions.first { it.id == "timing" }.explanation.contains("simulated"))
    }
}
