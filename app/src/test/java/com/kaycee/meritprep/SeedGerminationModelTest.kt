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
}
