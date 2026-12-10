package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HeredityLearningActivitiesTest {
    @Test
    fun gmoBiosafetyCaseStudyHasTwentyMarkEvidenceBasedRubric() {
        assertEquals(20,gmoBiosafetyCaseStudyRubric.sumOf { it.second })
        assertTrue(gmoBiosafetyCaseStudyRubric.all { it.first.isNotBlank() && it.second > 0 })
        assertTrue(gmoBiosafetyCaseStudyRubric.any { it.first.contains("gene flow") })
        assertTrue(gmoBiosafetyCaseStudyRubric.any { it.first.contains("non-target") })
        assertTrue(gmoBiosafetyCaseStudyRubric.any { it.first.contains("monitoring") })
    }


    @Test
    fun geneTherapyEvidenceReviewDistinguishesSomaticAndGermlineInheritance() {
        val somatic=evaluateGeneTherapyEvidenceReview(
            GeneTherapyTarget.SOMATIC,
            GeneTherapyApproach.GENE_ADDITION,
            emptySet()
        )
        val germline=evaluateGeneTherapyEvidenceReview(
            GeneTherapyTarget.GERMLINE,
            GeneTherapyApproach.GENE_EDITING,
            emptySet()
        )
        assertTrue(somatic.inheritanceImplication.contains("not intended to be passed"))
        assertTrue(germline.inheritanceImplication.contains("inherited by descendants"))
        assertTrue(germline.inheritanceImplication.contains("unintended edits"))
        assertEquals(geneTherapyEvidenceDomains.size,somatic.openQuestions.size)
        assertEquals(geneTherapyEvidenceDomains.size,germline.openQuestions.size)
    }

    @Test
    fun geneTherapyEvidenceReviewTracksMissingAndRecordedEvidenceWithoutSafetyScoring() {
        val first=geneTherapyEvidenceDomains.first()
        val last=geneTherapyEvidenceDomains.last()
        val review=evaluateGeneTherapyEvidenceReview(
            GeneTherapyTarget.GERMLINE,
            GeneTherapyApproach.GENE_SILENCING,
            setOf(first,last)
        )
        assertEquals(listOf(first,last),review.recordedEvidence)
        assertEquals(geneTherapyEvidenceDomains.size-2,review.openQuestions.size)
        assertTrue(review.inheritanceImplication.contains("reduces gene expression"))
        assertEquals(geneTherapyEvidenceDomains.toSet(),review.recordedEvidence.toSet()+review.openQuestions.toSet())
    }

    @Test
    fun breedingSampleCalculatesObservedPercentage() {
        val result = summariseBreedingSample(observed = 18, total = 40)
        assertNotNull(result)
        assertEquals(18, result!!.observed)
        assertEquals(40, result.total)
        assertEquals(45.0, result.percentage, 0.000001)
    }

    @Test
    fun breedingSampleComparesObservedAndExpectedPercentagesWhenProvided() {
        val result = summariseBreedingSample(18, 40, 50.0)
        assertNotNull(result)
        assertEquals(45.0, result!!.percentage, 0.000001)
        assertEquals(50.0, result.expectedPercentage!!, 0.000001)
        assertEquals(-5.0, result.differencePercentagePoints!!, 0.000001)
        assertNull(summariseBreedingSample(18, 40)?.expectedPercentage)
    }

    @Test
    fun breedingSampleRejectsInvalidExpectedPercentages() {
        assertNull(summariseBreedingSample(18, 40, -0.1))
        assertNull(summariseBreedingSample(18, 40, 100.1))
        assertNull(summariseBreedingSample(18, 40, Double.NaN))
        assertNull(summariseBreedingSample(18, 40, Double.POSITIVE_INFINITY))
    }

    @Test
    fun breedingSampleAcceptsZeroObservedTraitButRejectsInvalidCounts() {
        assertEquals(0.0, summariseBreedingSample(0, 12)!!.percentage, 0.000001)
        assertNull(summariseBreedingSample(1, 0))
        assertNull(summariseBreedingSample(-1, 10))
        assertNull(summariseBreedingSample(11, 10))
    }

    @Test
    fun breedingRawDataRetainsIndividualObservationsAndSummarisesReplicates() {
        val records=listOf(
            BreedingOffspringRecord("R1",true,"Irrigated"),
            BreedingOffspringRecord("R1",false,"Irrigated"),
            BreedingOffspringRecord("R2",true,"Rain-fed"),
            BreedingOffspringRecord("R2",true,"Rain-fed"),
            BreedingOffspringRecord("R2",false,"Rain-fed")
        )
        val summary=summariseBreedingRawData(records,50.0)
        assertNotNull(summary)
        assertEquals(3,summary!!.sample.observed)
        assertEquals(5,summary.sample.total)
        assertEquals(60.0,summary.sample.percentage,0.000001)
        assertEquals(50.0,summary.sample.expectedPercentage!!,0.000001)
        assertEquals(10.0,summary.sample.differencePercentagePoints!!,0.000001)
        assertEquals(2,summary.replicateSummaries.size)
        assertEquals(2,summary.replicateSummaries[0].totalOffspring)
        assertEquals(50.0,summary.replicateSummaries[0].targetTraitPercentage,0.000001)
        assertEquals(listOf("Irrigated"),summary.replicateSummaries[0].environmentConditions)
        assertEquals(3,summary.replicateSummaries[1].totalOffspring)
        assertEquals(2,summary.replicateSummaries[1].targetTraitCount)
        assertEquals(listOf("Rain-fed"),summary.replicateSummaries[1].environmentConditions)
        assertEquals(2,summary.environmentSummaries.size)
        assertEquals("Irrigated",summary.environmentSummaries[0].environment)
        assertEquals(1,summary.environmentSummaries[0].targetTraitCount)
        assertEquals(2,summary.environmentSummaries[0].totalOffspring)
        assertEquals(50.0,summary.environmentSummaries[0].targetTraitPercentage,0.000001)
        assertEquals("Rain-fed",summary.environmentSummaries[1].environment)
        assertEquals(2,summary.environmentSummaries[1].targetTraitCount)
        assertEquals(3,summary.environmentSummaries[1].totalOffspring)
        assertEquals(200.0/3.0,summary.environmentSummaries[1].targetTraitPercentage,0.000001)
    }

    @Test
    fun breedingRawDataRejectsMissingReplicateOrEnvironmentAndEmptyRecords() {
        assertNull(summariseBreedingRawData(emptyList()))
        assertNull(summariseBreedingRawData(listOf(BreedingOffspringRecord("",true,"Field"))))
        assertNull(summariseBreedingRawData(listOf(BreedingOffspringRecord("R1",true," "))))
        assertNull(summariseBreedingRawData(listOf(BreedingOffspringRecord("R1",true,"Field")),100.1))
    }

    @Test
    fun maizeCobInvestigationRetainsReplicatesAndDistinguishesPooledFromMeanPercentages() {
        val result=summariseMaizeCobRecords(listOf(
            MaizeCobCountRecord("Cob 1","30","10"),
            MaizeCobCountRecord("Cob 2","0","10")
        ))
        assertNotNull(result)
        assertEquals(30,result!!.pooled.dominantCount)
        assertEquals(20,result.pooled.recessiveCount)
        assertEquals(50,result.pooled.total)
        assertEquals(60.0,result.pooled.dominantPercentage,0.000001)
        assertEquals(37.5,result.meanReplicateDominantPercentage,0.000001)
        assertEquals(2,result.replicates.size)
        assertEquals("Cob 1",result.replicates[0].cobLabel)
        assertEquals("3:1",result.replicates[0].observedRatio)
        assertEquals("0:1",result.replicates[1].observedRatio)
    }

    @Test
    fun maizeCobInvestigationRejectsMissingLabelsAndInvalidOrEmptyCounts() {
        assertNull(summariseMaizeCobRecords(emptyList()))
        assertNull(summariseMaizeCobRecords(listOf(MaizeCobCountRecord(" ","3","1"))))
        assertNull(summariseMaizeCobRecords(listOf(MaizeCobCountRecord("Cob 1","","1"))))
        assertNull(summariseMaizeCobRecords(listOf(MaizeCobCountRecord("Cob 1","-1","2"))))
        assertNull(summariseMaizeCobRecords(listOf(MaizeCobCountRecord("Cob 1","1.5","2"))))
        assertNull(summariseMaizeCobRecords(listOf(MaizeCobCountRecord("Cob 1","0","0"))))
    }

    @Test
    fun heredityBreedingProjectRubricTotalsTwentySixMarks() {
        assertEquals(26,heredityBreedingProjectRubric.sumOf { it.second })
        assertTrue(heredityBreedingProjectRubric.all { it.first.isNotBlank() && it.second>0 })
        assertTrue(heredityBreedingProjectRubric.any { it.first.contains("raw offspring data") })
        assertTrue(heredityBreedingProjectRubric.any { it.first.contains("observed and expected") })
    }

    @Test
    fun maizeKernelCountsReduceRatioAndCompareExpectedThreeToOneCounts() {
        val result = summariseMendelianPhenotypeSample(30, 10)
        assertNotNull(result)
        assertEquals("3:1", result!!.observedRatio)
        assertEquals(40, result.total)
        assertEquals(30.0, result.expectedDominantAtThreeToOne, 0.000001)
        assertEquals(10.0, result.expectedRecessiveAtThreeToOne, 0.000001)
        assertEquals(75.0, result.dominantPercentage, 0.000001)
    }

    @Test
    fun maizeKernelCountsReduceUnequalRatioAndRejectInvalidSamples() {
        assertEquals("2:1", summariseMendelianPhenotypeSample(20, 10)!!.observedRatio)
        assertEquals("0:1", summariseMendelianPhenotypeSample(0, 5)!!.observedRatio)
        assertNull(summariseMendelianPhenotypeSample(0, 0))
        assertNull(summariseMendelianPhenotypeSample(-1, 4))
        assertNull(summariseMendelianPhenotypeSample(4, -1))
    }

    @Test
    fun dihybridCrossProducesSixteenCombinationsAndNineThreeThreeOneRatio() {
        val result = evaluateDihybridHeterozygoteCross()
        assertEquals(listOf("AB", "Ab", "aB", "ab"), result.gametes)
        assertEquals(4, result.offspringGrid.size)
        assertEquals(16, result.offspringGrid.flatten().size)
        assertEquals(9, result.phenotypeCounts["Both dominant"])
        assertEquals(3, result.phenotypeCounts["A dominant, b recessive"])
        assertEquals(3, result.phenotypeCounts["a recessive, B dominant"])
        assertEquals(1, result.phenotypeCounts["Both recessive"])
    }

    @Test
    fun recombinantMedicalProductCaseStudyHasCompleteTwentyMarkRubric() {
        assertEquals(20, recombinantMedicalProductProjectRubric.sumOf { it.second })
        assertTrue(recombinantMedicalProductProjectRubric.all { it.first.isNotBlank() && it.second > 0 })
        assertTrue(recombinantMedicalProductProjectRubric.any { it.first.contains("host-selection") })
        assertTrue(recombinantMedicalProductProjectRubric.any { it.first.contains("purity") })
        RecombinantMedicalProduct.entries.forEach { product ->
            assertEquals(5, recombinantProductionStages(product).size)
        }
    }

    @Test
    fun recombinantMedicalProductLabDistinguishesThreeProductClassesAndTheirQualityNeeds() {
        val insulin = recombinantProductLearningProfile(RecombinantMedicalProduct.INSULIN)
        val interferon = recombinantProductLearningProfile(RecombinantMedicalProduct.INTERFERON)
        val enzyme = recombinantProductLearningProfile(RecombinantMedicalProduct.ENZYME)

        assertTrue(insulin.productRole.contains("protein hormone"))
        assertTrue(insulin.hostConsideration.contains("bacterial or yeast"))
        assertTrue(insulin.qualityChecks.contains("potency"))
        assertTrue(interferon.productRole.contains("immune responses"))
        assertTrue(interferon.hostConsideration.contains("specific interferon"))
        assertTrue(interferon.qualityChecks.contains("biological activity"))
        assertTrue(enzyme.productRole.contains("protein catalyst"))
        assertTrue(enzyme.application.contains("deficient enzyme activity"))
        assertTrue(enzyme.application.contains("diagnostic reagents"))
        assertTrue(enzyme.qualityChecks.contains("enzyme activity"))

        RecombinantMedicalProduct.entries.forEach { product ->
            val stages = recombinantProductionStages(product)
            assertEquals(5, stages.size)
            assertTrue(stages.first().first.contains("gene"))
            assertTrue(stages.last().first.contains("purify"))
            assertTrue(stages.last().second.contains("Confirm identity"))
        }
    }

    @Test
    fun breedingRiskInvestigationDistinguishesSpecifiedCarrierCrossFromAaByAaCross() {
        val relatedCarrierCross = MendelianInheritanceSimulation.evaluate(
            MendelianGenotype.HETEROZYGOUS, MendelianGenotype.HETEROZYGOUS
        )
        val lessRelatedKnownNonCarrierCross = MendelianInheritanceSimulation.evaluate(
            MendelianGenotype.HETEROZYGOUS, MendelianGenotype.HOMOZYGOUS_DOMINANT
        )

        assertEquals(25.0, relatedCarrierCross.recessivePhenotypePercentage, 0.000001)
        assertEquals(50.0, relatedCarrierCross.outcomes.first { it.genotype == "Aa" }.percentage, 0.000001)
        assertEquals(0.0, lessRelatedKnownNonCarrierCross.recessivePhenotypePercentage, 0.000001)
        assertEquals(50.0, lessRelatedKnownNonCarrierCross.outcomes.first { it.genotype == "Aa" }.percentage, 0.000001)
        assertTrue(lessRelatedKnownNonCarrierCross.outcomes.none { it.genotype == "aa" })
    }

    @Test
    fun dnaReplicationLabExplainsTheFiveCoreStagesAndStrandDirection() {
        assertEquals(5,dnaReplicationStages.size)
        assertTrue(dnaReplicationStages[0].second.contains("Helicase"))
        assertTrue(dnaReplicationStages[1].second.contains("RNA primers"))
        assertTrue(dnaReplicationStages[2].second.contains("5′ to 3′"))
        assertTrue(dnaReplicationStages[3].second.contains("Okazaki fragments"))
        assertTrue(dnaReplicationStages[3].second.contains("DNA ligase"))
        assertTrue(dnaReplicationStages[4].second.contains("semi-conservative"))
        assertTrue(dnaReplicationStages[4].second.contains("proofreading"))
    }

    @Test
    fun dnaModelBuildsComplementaryStrandInTemplateOrder() {
        assertEquals("TACG", complementaryDnaStrand("ATGC"))
        assertEquals("TACG", complementaryDnaStrand("at gc"))
    }

    @Test
    fun rootTipMitoticIndexUsesDividingCellsOverAllCells() {
        val summary=summariseRootTipMitoticIndex("30","12","4","2","2")
        assertNotNull(summary)
        val validSummary=summary!!
        assertEquals(50,validSummary.totalCells)
        assertEquals(20,validSummary.dividingCells)
        assertEquals(40.0,validSummary.mitoticIndexPercentage,0.000001)
    }

    @Test
    fun rootTipMitoticIndexRejectsInvalidOrZeroTotalCounts() {
        assertNull(summariseRootTipMitoticIndex("","","","",""))
        assertNull(summariseRootTipMitoticIndex("0","0","0","0","0"))
        assertNull(summariseRootTipMitoticIndex("3","-1","0","0","0"))
        assertNull(summariseRootTipMitoticIndex("3","two","0","0","0"))
    }

    @Test
    fun inheritedAcquiredAndMultifactorialTraitCasesAreCorrectlyClassified() {
        val correctAnswers = heredityTraitCases.associate { it.id to it.correctCategory }
        assertEquals(6, heredityTraitCases.size)
        assertEquals(6, evaluateHeredityTraitClassification(correctAnswers))
        assertEquals(2, heredityTraitCases.count { it.correctCategory == HeredityTraitCategory.INHERITED })
        assertEquals(3, heredityTraitCases.count { it.correctCategory == HeredityTraitCategory.ACQUIRED })
        assertEquals(1, heredityTraitCases.count { it.correctCategory == HeredityTraitCategory.MULTIFACTORIAL })
    }

    @Test
    fun inheritedTraitClassificationRequiresEveryResponseAndScoresIncorrectAnswers() {
        val incomplete = heredityTraitCases.dropLast(1).associate { it.id to it.correctCategory }
        assertNull(evaluateHeredityTraitClassification(incomplete))
        val answers = heredityTraitCases.associate { it.id to it.correctCategory }.toMutableMap()
        answers["trait-height"] = HeredityTraitCategory.INHERITED
        assertEquals(5, evaluateHeredityTraitClassification(answers))
    }

    @Test
    fun inheritedTraitClassificationLabIsRegisteredAsTheFourteenthPanel() {
        val source = java.io.File("src/main/java/com/kaycee/meritprep/HeredityLearningActivities.kt").readText()
        assertTrue(source.contains("Trait classification"))
        assertTrue(source.contains("HeredityTraitClassificationLabPanel()"))
        assertTrue(source.contains("inherited and environmental components"))
    }

    @Test
    fun meiosisGameteCombinationsProduceCorrectDihybridZygotes() {
        assertEquals("AaBb", combineDihybridGametes("AB", "ab"))
        assertEquals("Aabb", combineDihybridGametes("Ab", "ab"))
        assertEquals("aaBB", combineDihybridGametes("aB", "aB"))
        assertEquals("aabb", combineDihybridGametes("ab", "ab"))
    }

    @Test
    fun meiosisGameteCombinationRejectsInvalidGameteNotation() {
        assertNull(combineDihybridGametes("", "ab"))
        assertNull(combineDihybridGametes("AB", "aBz"))
        assertNull(combineDihybridGametes("AX", "ab"))
    }

    @Test
    fun meiosisAndFertilisationLabIsRegisteredAsTheThirteenthHeredityPanel() {
        val source = java.io.File("src/main/java/com/kaycee/meritprep/HeredityLearningActivities.kt").readText()
        assertTrue(source.contains("Meiosis & fertilisation"))
        assertTrue(source.contains("MeiosisFertilisationLabPanel()"))
        assertTrue(source.contains("Homologues separate in meiosis I"))
        assertTrue(source.contains("random fertilisation"))
    }

    @Test
    fun dnaModelRejectsEmptyOrNonDnaCharacters() {
        assertNull(complementaryDnaStrand(""))
        assertNull(complementaryDnaStrand("ATGX"))
        assertNull(complementaryDnaStrand("123"))
    }
    @Test
    fun geneticCounsellingCaseStudyHasTwentyMarkNonDirectiveEvidenceRubric() {
        assertEquals(20, geneticCounsellingCaseStudyRubric.sumOf { it.second })
        assertTrue(geneticCounsellingCaseStudyRubric.all { it.first.isNotBlank() && it.second > 0 })
        assertTrue(geneticCounsellingCaseStudyRubric.any { it.first.contains("haemoglobin genotype") && it.first.contains("ABO/Rh(D)") })
        assertTrue(geneticCounsellingCaseStudyRubric.any { it.first.contains("probabilities") })
        assertTrue(geneticCounsellingCaseStudyRubric.any { it.first.contains("non-directive") && it.first.contains("privacy") })
        assertTrue(geneticCounsellingCaseStudyRubric.any { it.first.contains("qualified testing/counselling") })
    }

    @Test
    fun geneTherapyCaseStudyHasCompleteTwentyMarkEthicsAndEvidenceRubric() {
        assertEquals(20, geneTherapyCaseStudyRubric.sumOf { it.second })
        assertTrue(geneTherapyCaseStudyRubric.all { it.first.isNotBlank() && it.second > 0 })
        assertTrue(geneTherapyCaseStudyRubric.any { it.first.contains("somatic") && it.first.contains("germline") })
        assertTrue(geneTherapyCaseStudyRubric.any { it.first.contains("immune response") })
        assertTrue(geneTherapyCaseStudyRubric.any { it.first.contains("consent") && it.first.contains("equity") })
        assertTrue(geneTherapyCaseStudyRubric.any { it.first.contains("uncertainty") })
    }

}


    @Test
    fun heredityContextCasesCoverEveryD2OutcomeWithValidReasoningOptions() {
        val cases = heredityContextCases
        assertEquals(12, cases.size)
        assertEquals(cases.size, cases.map { it.id }.toSet().size)
        assertEquals((1..11).map { "o$it" }.toSet(), cases.map { it.outcomeId }.toSet())
        assertEquals(2, cases.count { it.outcomeId == "o8" })

        cases.forEach { case ->
            assertTrue(case.title.isNotBlank())
            assertTrue(case.setting.isNotBlank())
            assertTrue(case.question.isNotBlank())
            assertEquals(3, case.options.size)
            assertEquals(3, case.options.toSet().size)
            assertTrue(case.answer in case.options.indices)
            assertTrue(case.explanation.length >= 70)
            val incorrectOptionIndices = case.options.indices.filter { it != case.answer }.toSet()
            assertEquals(incorrectOptionIndices, case.distractorExplanations.keys)
            assertEquals(incorrectOptionIndices.size, case.distractorExplanations.values.toSet().size)
            assertTrue(case.distractorExplanations.values.all { it.length >= 70 })
        }
    }

    @Test
    fun heredityExamplesStageProvidesWorkedApplicationAndExamFocusForEveryTeachingPoint() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        assertEquals(10, objectives.size)
        assertEquals(22, objectives.sumOf { it.points.size })

        objectives.forEachIndexed { objectiveIndex, objective ->
            assertTrue("Objective ${objectiveIndex + 1} needs an outcome statement", objective.objective.isNotBlank())
            objective.points.forEachIndexed { pointIndex, point ->
                assertTrue("Objective ${objectiveIndex + 1}, point ${pointIndex + 1} needs a worked example", point.example.isNotBlank())
                assertTrue("Objective ${objectiveIndex + 1}, point ${pointIndex + 1} needs examination focus", point.examFocus.isNotBlank())
            }
        }
    }
