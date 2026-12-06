package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlantTropismModelTest {
    @Test
    fun predictionCheckpointComparesTheLearnerChoiceWithTheModelledDirection() {
        val result = PlantTropismModel.assess(TropismScenario.SHOOT_PHOTOTROPISM, StimulusSide.LEFT)
        assertTrue(PlantTropismModel.predictionMatches("Towards the left light source", result))
        assertTrue(!PlantTropismModel.predictionMatches("Towards the right light source", result))
    }

    @Test
    fun phototropismBendsShootTowardsLightAndChangesWhenLightSideChanges() {
        val left = PlantTropismModel.assess(TropismScenario.SHOOT_PHOTOTROPISM, StimulusSide.LEFT)
        val right = PlantTropismModel.assess(TropismScenario.SHOOT_PHOTOTROPISM, StimulusSide.RIGHT)
        assertEquals("Positive phototropism", left.response)
        assertTrue(left.growthDirection.contains("left", ignoreCase = true))
        assertTrue(right.growthDirection.contains("right", ignoreCase = true))
        assertTrue(left.auxinDistribution.contains("shaded side", ignoreCase = true))
        assertTrue(left.mechanism.contains("elongate more", ignoreCase = true))
    }

    @Test
    fun rootsAndShootsRespondDifferentlyToGravityBecauseAuxinEffectsDiffer() {
        val root = PlantTropismModel.assess(TropismScenario.ROOT_GRAVITROPISM, StimulusSide.LEFT)
        val shoot = PlantTropismModel.assess(TropismScenario.SHOOT_GRAVITROPISM, StimulusSide.LEFT)
        assertEquals("Positive gravitropism", root.response)
        assertEquals("Negative gravitropism", shoot.response)
        assertTrue(root.mechanism.contains("inhibited", ignoreCase = true))
        assertTrue(shoot.mechanism.contains("promotes cell elongation", ignoreCase = true))
        assertTrue(root.growthDirection.contains("Downwards", ignoreCase = true))
        assertTrue(shoot.growthDirection.contains("Upwards", ignoreCase = true))
    }

    @Test
    fun hydrotropismAndThigmotropismUseTheCorrectStimulusAndDirection() {
        val water = PlantTropismModel.assess(TropismScenario.ROOT_HYDROTROPISM, StimulusSide.RIGHT)
        val touch = PlantTropismModel.assess(TropismScenario.TENDRIL_THIGMOTROPISM, StimulusSide.LEFT)
        assertEquals("Positive hydrotropism", water.response)
        assertTrue(water.growthDirection.contains("right", ignoreCase = true))
        assertEquals("Positive thigmotropism", touch.response)
        assertTrue(touch.mechanism.contains("contact", ignoreCase = true))
        assertTrue(touch.growthDirection.contains("left", ignoreCase = true))
    }
}
