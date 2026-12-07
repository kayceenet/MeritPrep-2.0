package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EcologicalSuccessionSimulationTest {
    @Test
    fun primaryAndSecondarySequencesHaveOrderedMeaningfulStages() {
        assertEquals(6, primarySuccessionStages.size)
        assertEquals(6, secondarySuccessionStages.size)
        (primarySuccessionStages + secondarySuccessionStages).forEach { stage ->
            assertTrue(stage.name.isNotBlank())
            assertTrue(stage.description.length > 30)
            assertTrue(stage.ecologicalChange.length > 30)
        }
        assertTrue(primarySuccessionStages.first().description.contains("no developed soil"))
        assertTrue(secondarySuccessionStages.first().description.contains("soil remains"))
    }

    @Test
    fun primarySequenceTeachesSoilFormationAndPioneerColonisation() {
        assertTrue(primarySuccessionStages.any { it.name.contains("Pioneer") })
        assertTrue(primarySuccessionStages.any { it.ecologicalChange.contains("soil") })
        assertTrue(primarySuccessionStages.last().description.contains("mature community"))
    }

    @Test
    fun secondarySequenceRecognisesSurvivingSoilAndPropagules() {
        assertTrue(secondarySuccessionStages.first().ecologicalChange.contains("seeds"))
        assertTrue(secondarySuccessionStages.any { it.name.contains("Rapid colonisation") })
        assertFalse(secondarySuccessionStages.first().description.contains("bare rock"))
    }

    @Test
    fun bothModelsAvoidClaimingAUniversalPermanentClimaxEndpoint() {
        assertTrue(primarySuccessionStages.last().ecologicalChange.contains("subject to change"))
        assertTrue(secondarySuccessionStages.last().ecologicalChange.contains("not a guaranteed permanent endpoint"))
    }
}
