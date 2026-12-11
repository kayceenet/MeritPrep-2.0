package com.kaycee.meritprep

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GmoBiosafetyAssessmentTest {
    private fun completeInput(
        trait: GmoTrait = GmoTrait.INSECT_RESISTANCE,
        route: GmoGeneFlowRoute = GmoGeneFlowRoute.POLLEN_AND_SEED
    ) = GmoBiosafetyReviewInput(
        trait=trait,geneFlowRoute=route,
        receivingEnvironmentCharacterised=true,geneFlowEvidenceDocumented=true,
        nonTargetEffectsAssessed=true,foodFeedSafetyAssessed=true,
        resistanceManagementPlan=true,postReleaseMonitoringPlan=true
    )

    @Test
    fun unassessedScenarioListsEvidenceQuestionsWithoutDeclaringCropSafeOrUnsafe() {
        val result=GmoBiosafetyAssessment.evaluate(GmoBiosafetyReviewInput(
            trait=GmoTrait.INSECT_RESISTANCE,geneFlowRoute=GmoGeneFlowRoute.NOT_ASSESSED,
            receivingEnvironmentCharacterised=false,geneFlowEvidenceDocumented=false,
            nonTargetEffectsAssessed=false,foodFeedSafetyAssessed=false,
            resistanceManagementPlan=false,postReleaseMonitoringPlan=false
        ))
        assertFalse(result.checklistRecorded)
        assertTrue(result.openQuestions.any { it.contains("receiving environment") })
        assertTrue(result.openQuestions.any { it.contains("pollen and seed") })
        assertTrue(result.openQuestions.any { it.contains("non-target") })
        assertTrue(result.openQuestions.any { it.contains("target-pest resistance") })
        assertTrue(result.openQuestions.any { it.contains("monitoring") })
    }

    @Test
    fun noPlausibleGeneFlowRouteStillRequiresSiteSpecificEvidence() {
        val result=GmoBiosafetyAssessment.evaluate(
            completeInput(route=GmoGeneFlowRoute.NO_PLAUSIBLE_ROUTE_IDENTIFIED)
                .copy(geneFlowEvidenceDocumented=false)
        )
        assertFalse(result.checklistRecorded)
        assertTrue(result.openQuestions.single().contains("gene-flow pathway"))
    }

    @Test
    fun resistanceManagementQuestionDependsOnTheIntroducedTrait() {
        val insect=GmoBiosafetyAssessment.evaluate(completeInput().copy(resistanceManagementPlan=false))
        val herbicide=GmoBiosafetyAssessment.evaluate(
            completeInput(GmoTrait.HERBICIDE_TOLERANCE).copy(resistanceManagementPlan=false)
        )
        assertTrue(insect.openQuestions.single().contains("target-pest"))
        assertTrue(herbicide.openQuestions.single().contains("herbicide-resistant weed"))
    }

    @Test
    fun completeChecklistMeansEvidenceFieldsAreRecordedNotThatSafetyIsProven() {
        val result=GmoBiosafetyAssessment.evaluate(completeInput())
        assertTrue(result.checklistRecorded)
        assertTrue(result.openQuestions.isEmpty())
        assertTrue(result.recordedEvidence.any { it.contains("non-target") })
        assertTrue(result.recordedEvidence.any { it.contains("food/feed", ignoreCase=true) })
    }
}
