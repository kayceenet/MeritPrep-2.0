package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TopicScenarioActivitiesTest {
    @Test
    fun coordinationContextConnectsDehydrationToAdhAndNegativeFeedback() {
        val scenario = TopicScenarioLibrary.find("bio-coordination")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        listOf("osmolarity", "ADH", "posterior pituitary", "collecting ducts", "negative feedback").forEach { term ->
            assertTrue("Coordination context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("sweating", ignoreCase = true))
    }

    @Test
    fun supportContextDistinguishesRootAndShootGravitropismFromTaxis() {
        val scenario = TopicScenarioLibrary.find("bio-support")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        val explanation = scenario.explanation.lowercase()
        listOf("positive gravitropism", "negative gravitropism", "directional growth", "taxis").forEach { term ->
            assertTrue("Support context is missing: $term", explanation.contains(term))
        }
        assertTrue(scenario.setting.contains("dark", ignoreCase = true))
    }

    @Test
    fun cellMicroscopyContextTestsFieldOfViewReasoningWithAWorkedExplanation() {
        val scenario = TopicScenarioLibrary.find("bio-cell")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        assertTrue(scenario.question.contains("cells", ignoreCase = true))
        assertTrue(scenario.explanation.contains("fourfold", ignoreCase = true))
        assertTrue(scenario.explanation.contains("36 ÷ 4 = 9"))
        assertTrue(scenario.explanation.contains("actual cells do not shrink", ignoreCase = true))
    }
    @Test
    fun excretionContextCoversFiveB5LearningRequirementsWithSpecificFeedback() {
        val scenarios = TopicScenarioLibrary.findAll("bio-excretion")
        assertEquals(5, scenarios.size)
        assertEquals(5, scenarios.map { it.title }.toSet().size)
        assertEquals((1..5).map { "jamb-bio-b5-o$it" }.toSet(), scenarios.flatMap { it.syllabusObjectiveIds }.toSet())
        scenarios.forEach { scenario ->
            assertTrue(scenario.setting.isNotBlank())
            assertTrue(scenario.question.isNotBlank())
            assertEquals(3, scenario.options.size)
            assertEquals(3, scenario.options.toSet().size)
            assertTrue(scenario.answer in scenario.options.indices)
            assertTrue(scenario.explanation.length >= 150)
            assertEquals(scenario.options.indices.filter { it != scenario.answer }.toSet(), scenario.distractorExplanations.keys)
            assertTrue(scenario.distractorExplanations.values.all { it.length >= 70 })
        }
        val byObjective = scenarios.flatMap { scenario -> scenario.syllabusObjectiveIds.map { it to scenario } }
            .groupBy({ it.first }, { it.second })
        val evidence = mapOf(
            "jamb-bio-b5-o1" to listOf("urea", "egestion"),
            "jamb-bio-b5-o2" to listOf("Malpighian tubules", "hindgut", "uric acid"),
            "jamb-bio-b5-o3" to listOf("proximal convoluted tubule", "glucose", "reabsorption"),
            "jamb-bio-b5-o4" to listOf("carbon dioxide", "water vapour", "sweat"),
            "jamb-bio-b5-o5" to listOf("latex", "tannins", "economic")
        )
        evidence.forEach { (objectiveId, terms) ->
            assertTrue("Missing Context coverage for $objectiveId", byObjective.containsKey(objectiveId))
            assertTrue("Insufficient Context evidence for $objectiveId", byObjective.getValue(objectiveId).any { scenario ->
                val evidenceText = scenario.setting + " " + scenario.question + " " + scenario.explanation
                terms.all { evidenceText.contains(it, ignoreCase = true) }
            })
        }
    }

    @Test
    fun reproductionContextTestsControlledCrossPollinationAndSeparatesItFromFertilisation() {
        val scenario = TopicScenarioLibrary.find("bio-reproduction")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        listOf("emasculation", "bagging", "receptive stigma", "rebagged", "tagging", "pollen tube", "fertilisation").forEach { term ->
            assertTrue("Reproduction context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("hibiscus", ignoreCase = true))
    }

    @Test
    fun ecologyFactorsContextDistinguishesAssociationFromCausationInHabitatSurvey() {
        val scenario = TopicScenarioLibrary.find("bio-ecology-factors")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(2, scenario.answer)
        listOf("association", "salinity", "substrate", "tidal", "replicated").forEach { term ->
            assertTrue("Ecology factors context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("mangrove", ignoreCase = true))
        assertTrue(scenario.setting.contains("parts per thousand", ignoreCase = true))
    }

    @Test
    fun ecologyInteractionsContextLinksRunoffAndNitrateToLegumeNitrogenFixation() {
        val scenario = TopicScenarioLibrary.find("bio-interactions")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        listOf("runoff", "nitrate", "Rhizobium", "root nodules", "nitrogen").forEach { term ->
            assertTrue(scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("heavy rain", ignoreCase = true))
        assertTrue(scenario.setting.contains("leguminous", ignoreCase = true))
    }

    @Test
    fun evolutionTheoryContextExplainsAntibioticResistanceThroughNaturalSelection() {
        val scenario = TopicScenarioLibrary.find("bio-evolution-theory")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(1, scenario.answer)
        listOf("heritable variation", "selection pressure", "survive and reproduce", "over generations").forEach { term ->
            assertTrue("Evolution theory context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("antibiotic", ignoreCase = true))
    }

    @Test
    fun evolutionEvidenceContextCombinesHomologyAndMolecularEvidenceWithoutClaimingDirectAncestry() {
        val scenario = TopicScenarioLibrary.find("bio-evolution-evidence")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(2, scenario.answer)
        listOf("homology", "DNA sequences", "common ancestry", "direct ancestor").forEach { term ->
            assertTrue("Evolution evidence context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("island", ignoreCase = true))
    }


    @Test
    fun nigerianBiomesContextInterpretsRegionalEvidenceAcrossGuineaSudanAndSahel() {
        val scenario = TopicScenarioLibrary.find("bio-biomes")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(1, scenario.answer)
        listOf("Guinea savanna", "Sudan savanna", "Sahel", "shorter rainy season", "gradual transitions").forEach { term ->
            assertTrue("Nigerian biomes context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("Lake Chad", ignoreCase = true))
        assertTrue(scenario.setting.contains("north", ignoreCase = true))
    }


    @Test
    fun naturalHabitatsContextTestsUnbiasedQuadratSamplingAndDensityCalculation() {
        val scenario = TopicScenarioLibrary.find("bio-habitats")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        listOf("random", "quadrat", "0.25", "44 plants m⁻²", "placement bias").forEach { term ->
            assertTrue("Natural habitats context is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertTrue(scenario.setting.contains("five", ignoreCase = true))
    }

    @Test
    fun supportContextCoversAllNineJambObjectivesWithSpecificOptionFeedback() {
        val scenarios = TopicScenarioLibrary.findAll("bio-support")
        assertEquals(9, scenarios.size)
        assertEquals(scenarios.size, scenarios.map { it.title }.toSet().size)
        assertEquals(scenarios.size, scenarios.map { it.question }.toSet().size)
        val expectedObjectives = (1..9).map { "jamb-bio-b6-o$it" }.toSet()
        assertEquals(expectedObjectives, scenarios.flatMap { it.syllabusObjectiveIds }.toSet())

        scenarios.forEach { scenario ->
            assertTrue(scenario.setting.isNotBlank())
            assertEquals(3, scenario.options.size)
            assertEquals(3, scenario.options.toSet().size)
            assertTrue(scenario.answer in scenario.options.indices)
            assertTrue(scenario.explanation.length >= 150)
            assertEquals(
                scenario.options.indices.filter { it != scenario.answer }.toSet(),
                scenario.distractorExplanations.keys
            )
            assertEquals(2, scenario.distractorExplanations.values.toSet().size)
            assertTrue(scenario.distractorExplanations.values.all { it.length >= 70 })
        }

        val objectiveCases = scenarios.flatMap { scenario ->
            scenario.syllabusObjectiveIds.map { objectiveId -> objectiveId to scenario }
        }.groupBy({ it.first }, { it.second })
        val requiredTerms = mapOf(
            "jamb-bio-b6-o1" to "hydrostatic skeleton",
            "jamb-bio-b6-o2" to "collenchyma",
            "jamb-bio-b6-o3" to "dicot root",
            "jamb-bio-b6-o4" to "thigmotropism",
            "jamb-bio-b6-o5" to "auxin",
            "jamb-bio-b6-o6" to "chitin",
            "jamb-bio-b6-o7" to "appendicular",
            "jamb-bio-b6-o8" to "pivot",
            "jamb-bio-b6-o9" to "thoracic volume"
        )
        requiredTerms.forEach { (objectiveId, term) ->
            assertTrue(
                "Context coverage missing for $objectiveId",
                objectiveCases.getValue(objectiveId).any { case ->
                    (case.explanation + " " + case.setting + " " + case.question).contains(term, ignoreCase = true)
                }
            )
        }
    }


    @Test
    fun growthContextIntegratesAllFourDirectJambB8ObjectivesWithDataAndSpecificFeedback() {
        val scenarios = TopicScenarioLibrary.findAll("bio-growth")
        assertEquals(1, scenarios.size)
        val scenario = scenarios.single()

        assertEquals("Seed germination and early growth investigation", scenario.title)
        assertEquals(0, scenario.answer)
        assertEquals(3, scenario.options.size)
        assertEquals(
            setOf("jamb-bio-b8-o1", "jamb-bio-b8-o2", "jamb-bio-b8-o3", "jamb-bio-b8-o4"),
            scenario.syllabusObjectiveIds.toSet()
        )
        listOf("34", "40", "waterlogged", "fresh mass", "dry mass", "hypocotyl", "epicotyl").forEach { term ->
            assertTrue("Growth context setting is missing: $term", scenario.setting.contains(term, ignoreCase = true))
        }
        listOf("85%", "15%", "oxygen", "epigeal", "hypogeal", "dry mass").forEach { term ->
            assertTrue("Growth context explanation is missing: $term", scenario.explanation.contains(term, ignoreCase = true))
        }
        assertEquals(setOf(1, 2), scenario.distractorExplanations.keys)
        assertTrue(scenario.distractorExplanations.values.all { it.length >= 70 })
    }

    @Test
    fun reproductionContextCoversAllElevenOfficialJambOutcomesWithSpecificOptionFeedback() {
        val scenarios = TopicScenarioLibrary.findAll("bio-reproduction")
        val expectedObjectives = (1..11).map { "jamb-bio-b7-o$it" }.toSet()

        assertEquals(9, scenarios.size)
        assertEquals(9, scenarios.map { it.title }.toSet().size)
        assertEquals(expectedObjectives, scenarios.flatMap { it.syllabusObjectiveIds }.toSet())

        scenarios.forEach { scenario ->
            assertTrue(scenario.setting.isNotBlank())
            assertTrue(scenario.question.isNotBlank())
            assertEquals(3, scenario.options.size)
            assertEquals(3, scenario.options.toSet().size)
            assertTrue(scenario.answer in scenario.options.indices)
            assertTrue(scenario.explanation.length >= 150)
            assertEquals(
                scenario.options.indices.filter { it != scenario.answer }.toSet(),
                scenario.distractorExplanations.keys
            )
            assertEquals(2, scenario.distractorExplanations.values.toSet().size)
            assertTrue(scenario.distractorExplanations.values.all { it.length >= 70 })
        }

        val casesByObjective = scenarios.flatMap { scenario ->
            scenario.syllabusObjectiveIds.map { it to scenario }
        }.groupBy({ it.first }, { it.second })
        val requiredEvidence = mapOf(
            "jamb-bio-b7-o1" to listOf("gamete", "sexual"),
            "jamb-bio-b7-o2" to listOf("potato", "bud"),
            "jamb-bio-b7-o3" to listOf("scion", "rootstock", "cambial"),
            "jamb-bio-b7-o4" to listOf("stigma", "pollen tube", "ovule"),
            "jamb-bio-b7-o5" to listOf("cross-pollination", "genetic variation"),
            "jamb-bio-b7-o6" to listOf("placentation", "seed", "fruit"),
            "jamb-bio-b7-o7" to listOf("testes", "ovaries", "ovarian follicles"),
            "jamb-bio-b7-o8" to listOf("sperm", "oocyte", "oviduct", "uterus"),
            "jamb-bio-b7-o9" to listOf("fertilisation", "gamete", "zygote"),
            "jamb-bio-b7-o10" to listOf("folate", "antenatal", "drug"),
            "jamb-bio-b7-o11" to listOf("IVF", "contraception", "condom")
        )
        requiredEvidence.forEach { (objectiveId, terms) ->
            assertTrue("No Context case for $objectiveId", casesByObjective.containsKey(objectiveId))
            assertTrue(
                "Context evidence for $objectiveId is incomplete",
                casesByObjective.getValue(objectiveId).any { scenario ->
                    val evidence = scenario.setting + " " + scenario.question + " " + scenario.explanation
                    terms.all { evidence.contains(it, ignoreCase = true) }
                }
            )
        }
    }

    @Test
    fun respirationContextCoversAllTenJambB4ObjectivesWithSpecificFeedback() {
        val scenarios = TopicScenarioLibrary.findAll("bio-respiration")
        assertEquals(6, scenarios.size)
        assertEquals(scenarios.size, scenarios.map { it.title }.toSet().size)
        assertEquals(scenarios.size, scenarios.map { it.question }.toSet().size)
        assertEquals((1..10).map { "jamb-bio-b4-o$it" }.toSet(), scenarios.flatMap { it.syllabusObjectiveIds }.toSet())

        scenarios.forEach { scenario ->
            assertTrue(scenario.setting.isNotBlank())
            assertEquals(3, scenario.options.size)
            assertEquals(3, scenario.options.toSet().size)
            assertTrue(scenario.answer in scenario.options.indices)
            assertTrue(scenario.explanation.length >= 150)
            assertEquals(
                scenario.options.indices.filter { it != scenario.answer }.toSet(),
                scenario.distractorExplanations.keys
            )
            assertEquals(2, scenario.distractorExplanations.values.toSet().size)
            assertTrue(scenario.distractorExplanations.values.all { it.length >= 70 })
        }

        val byObjective = scenarios.flatMap { scenario ->
            scenario.syllabusObjectiveIds.map { it to scenario }
        }.groupBy({ it.first }, { it.second })
        val requiredEvidence = mapOf(
            "jamb-bio-b4-o1" to listOf("ATP", "respiration"),
            "jamb-bio-b4-o2" to listOf("glycolysis", "Krebs cycle"),
            "jamb-bio-b4-o3" to listOf("respirometer", "heat"),
            "jamb-bio-b4-o4" to listOf("stomatal", "guard cells"),
            "jamb-bio-b4-o5" to listOf("abscisic acid", "potassium"),
            "jamb-bio-b4-o6" to listOf("germinating seeds", "oxygen"),
            "jamb-bio-b4-o7" to listOf("final electron acceptor", "oxygen"),
            "jamb-bio-b4-o8" to listOf("lactate", "sprint"),
            "jamb-bio-b4-o9" to listOf("fermentation", "yeast"),
            "jamb-bio-b4-o10" to listOf("bread", "brewing")
        )
        requiredEvidence.forEach { (objectiveId, terms) ->
            assertTrue("No Context case for $objectiveId", byObjective.containsKey(objectiveId))
            terms.forEach { term ->
                assertTrue(
                    "Context evidence for $objectiveId is missing: $term",
                    byObjective.getValue(objectiveId).any { scenario ->
                        (scenario.setting + " " + scenario.question + " " + scenario.explanation).contains(term, ignoreCase = true)
                    }
                )
            }
        }
    }

}
