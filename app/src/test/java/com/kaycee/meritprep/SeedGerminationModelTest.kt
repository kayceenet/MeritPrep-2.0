package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SeedGerminationModelTest {
    @Test
    fun adequateConditionsAllowTheModelledGerminationSequence() {
        val result = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 25f, true))
        assertEquals(GerminationReadiness.FAVOURABLE, result.readiness)
        assertTrue(result.limitingFactors.isEmpty())
        assertTrue(result.sequence.any { it.contains("Radicle emergence") })
        assertTrue(result.sequence.any { it.contains("Plumule development") })
    }

    @Test
    fun insufficientWaterIsIdentifiedAsAnImbibitionLimitation() {
        val result = SeedGerminationModel.assess(SeedGerminationConditions(20f, 70f, 25f, true))
        assertEquals(GerminationReadiness.WATER_LIMITED, result.readiness)
        assertTrue(result.explanation.contains("imbibition", ignoreCase = true))
        assertTrue(result.limitingFactors.single().contains("water", ignoreCase = true))
    }

    @Test
    fun lowOxygenIsLinkedToAerobicRespiration() {
        val result = SeedGerminationModel.assess(SeedGerminationConditions(65f, 10f, 25f, true))
        assertEquals(GerminationReadiness.OXYGEN_LIMITED, result.readiness)
        assertTrue(result.explanation.contains("aerobic respiration", ignoreCase = true))
    }

    @Test
    fun unsuitableTemperatureAndDormancyAreNotConfused() {
        val cold = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 8f, true))
        val dormant = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 25f, false))
        assertEquals(GerminationReadiness.TEMPERATURE_UNSUITABLE, cold.readiness)
        assertEquals(GerminationReadiness.DORMANT, dormant.readiness)
        assertTrue(dormant.explanation.contains("viable", ignoreCase = true))
    }

    @Test
    fun nonViableSeedIsDistinguishedFromViableDormancy() {
        val nonViable = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 25f, false, viable = false))
        val dormant = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 25f, false, viable = true))

        assertEquals(GerminationReadiness.NON_VIABLE, nonViable.readiness)
        assertTrue(nonViable.explanation.contains("cannot germinate", ignoreCase = true))
        assertTrue(nonViable.explanation.contains("differs from dormancy", ignoreCase = true))
        assertEquals(listOf("Embryo is no longer viable"), nonViable.limitingFactors)
        assertEquals(GerminationReadiness.DORMANT, dormant.readiness)
        assertTrue(dormant.explanation.contains("viable", ignoreCase = true))
    }

    @Test
    fun allLimitingConditionsAreReportedRatherThanOnlyTheFirst() {
        val result = SeedGerminationModel.assess(SeedGerminationConditions(5f, 5f, 42f, false))
        assertEquals(4, result.limitingFactors.size)
        assertFalse(result.limitingFactors.isEmpty())
    }

    @Test
    fun assumedSuitableTemperatureRangeIncludesBothEndpoints() {
        val lower = SeedGerminationModel.assess(SeedGerminationConditions(35f, 30f, 15f, true))
        val upper = SeedGerminationModel.assess(SeedGerminationConditions(35f, 30f, 35f, true))
        val below = SeedGerminationModel.assess(SeedGerminationConditions(35f, 30f, 14.9f, true))
        val above = SeedGerminationModel.assess(SeedGerminationConditions(35f, 30f, 35.1f, true))

        assertEquals(GerminationReadiness.FAVOURABLE, lower.readiness)
        assertEquals(GerminationReadiness.FAVOURABLE, upper.readiness)
        assertEquals(GerminationReadiness.TEMPERATURE_UNSUITABLE, below.readiness)
        assertEquals(GerminationReadiness.TEMPERATURE_UNSUITABLE, above.readiness)
    }

    @Test
    fun nonViabilityTakesPrecedenceOverEnvironmentalConditionsAndDormancy() {
        val result = SeedGerminationModel.assess(
            SeedGerminationConditions(
                waterAvailability = 0f,
                oxygenAvailability = 0f,
                temperatureCelsius = 45f,
                dormancyBroken = false,
                viable = false
            )
        )

        assertEquals(GerminationReadiness.NON_VIABLE, result.readiness)
        assertEquals(listOf("Embryo is no longer viable"), result.limitingFactors)
        assertTrue(result.explanation.contains("cannot germinate", ignoreCase = true))
    }
    @Test
    fun predictionMustMatchTheDominantModelOutcome() {
        val favourable = SeedGerminationModel.assess(SeedGerminationConditions(65f, 70f, 25f, true))
        val oxygenLimited = SeedGerminationModel.assess(SeedGerminationConditions(65f, 10f, 25f, true))
        assertTrue(SeedGerminationModel.predictionMatches(GerminationReadiness.FAVOURABLE, favourable))
        assertFalse(SeedGerminationModel.predictionMatches(GerminationReadiness.WATER_LIMITED, favourable))
        assertTrue(SeedGerminationModel.predictionMatches(GerminationReadiness.OXYGEN_LIMITED, oxygenLimited))
    }


    @Test
    fun germinationTypeModelUsesCotyledonPositionAndElongatingAxisTogether() {
        val epigeal = GerminationTypeEvidence(true, GerminationAxis.HYPOCOTYL)
        val hypogeal = GerminationTypeEvidence(false, GerminationAxis.EPICOTYL)
        assertEquals(GerminationPattern.EPIGEAL, GerminationTypeModel.assess(epigeal).pattern)
        assertEquals(GerminationPattern.HYPOGEAL, GerminationTypeModel.assess(hypogeal).pattern)
        assertTrue(GerminationTypeModel.predictionMatches(GerminationPattern.EPIGEAL, epigeal))
        assertFalse(GerminationTypeModel.predictionMatches(GerminationPattern.EPIGEAL, hypogeal))
    }

    @Test
    fun inconsistentGerminationEvidenceIsNotForcedIntoEitherCategory() {
        val contradictory = GerminationTypeEvidence(cotyledonsAboveSoil = true, elongatingAxis = GerminationAxis.EPICOTYL)
        val result = GerminationTypeModel.assess(contradictory)
        assertEquals(GerminationPattern.INCONSISTENT, result.pattern)
        assertTrue(result.explanation.contains("Recheck the specimen", ignoreCase = true))
        assertFalse(GerminationTypeModel.predictionMatches(GerminationPattern.EPIGEAL, contradictory))
    }

}
