package com.kaycee.meritprep

enum class GmoTrait(val label: String) {
    INSECT_RESISTANCE("Insect resistance"),
    HERBICIDE_TOLERANCE("Herbicide tolerance")
}

enum class GmoGeneFlowRoute(val label: String) {
    NOT_ASSESSED("Not assessed"),
    POLLEN("Pollen movement"),
    SEED("Seed movement or spillage"),
    POLLEN_AND_SEED("Pollen and seed movement"),
    NO_PLAUSIBLE_ROUTE_IDENTIFIED("No plausible route identified")
}

data class GmoBiosafetyReviewInput(
    val trait: GmoTrait,
    val geneFlowRoute: GmoGeneFlowRoute,
    val receivingEnvironmentCharacterised: Boolean,
    val geneFlowEvidenceDocumented: Boolean,
    val nonTargetEffectsAssessed: Boolean,
    val foodFeedSafetyAssessed: Boolean,
    val resistanceManagementPlan: Boolean,
    val postReleaseMonitoringPlan: Boolean
)

data class GmoBiosafetyReviewResult(
    val recordedEvidence: List<String>,
    val openQuestions: List<String>
) {
    /** Checklist completion is not a finding that the crop is safe. */
    val checklistRecorded: Boolean get() = openQuestions.isEmpty()
}

object GmoBiosafetyAssessment {
    fun evaluate(input: GmoBiosafetyReviewInput): GmoBiosafetyReviewResult {
        val recorded = mutableListOf<String>()
        val open = mutableListOf<String>()
        if (input.receivingEnvironmentCharacterised) recorded += "Receiving environment has been characterised."
        else open += "Describe the receiving environment, farming practices, biodiversity and compatible relatives."
        when (input.geneFlowRoute) {
            GmoGeneFlowRoute.NOT_ASSESSED -> open += "Investigate plausible pollen and seed movement pathways."
            GmoGeneFlowRoute.POLLEN -> recorded += "Pollen movement is identified as a possible gene-flow route."
            GmoGeneFlowRoute.SEED -> recorded += "Seed movement or spillage is identified as a possible gene-flow route."
            GmoGeneFlowRoute.POLLEN_AND_SEED -> recorded += "Both pollen and seed movement are identified as possible gene-flow routes."
            GmoGeneFlowRoute.NO_PLAUSIBLE_ROUTE_IDENTIFIED -> recorded += "No plausible route has been identified; this conclusion requires site-specific evidence."
        }
        if (input.geneFlowEvidenceDocumented) recorded += "The gene-flow assessment is supported by documented evidence."
        else open += "Document the evidence supporting the identified or apparently absent gene-flow pathway."
        if (input.nonTargetEffectsAssessed) recorded += "Relevant non-target effects have been assessed."
        else open += "Assess exposure and possible effects on relevant non-target organisms."
        if (input.foodFeedSafetyAssessed) recorded += "Food/feed safety questions have been reviewed where relevant."
        else open += "Review food/feed safety evidence where the proposed use creates an exposure pathway."
        if (input.resistanceManagementPlan) recorded += "A trait-specific resistance-management approach has been assessed."
        else open += when (input.trait) {
            GmoTrait.INSECT_RESISTANCE -> "Assess target-pest resistance selection and suitable refuge or integrated pest-management measures."
            GmoTrait.HERBICIDE_TOLERANCE -> "Assess herbicide-resistant weed selection, stewardship and integrated weed-management measures."
        }
        if (input.postReleaseMonitoringPlan) recorded += "Post-release monitoring and response arrangements have been assessed."
        else open += "Define monitoring indicators, duration, response thresholds and corrective actions."
        return GmoBiosafetyReviewResult(recorded, open)
    }
}
