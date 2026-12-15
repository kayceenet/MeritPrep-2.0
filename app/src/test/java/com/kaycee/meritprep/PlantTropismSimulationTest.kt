package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PlantTropismSimulationTest {
    @Test
    fun simulationProvidesThreeControlledGroupsWithThreeReplicatesAtFourTimePoints() {
        val treatments = PlantTropismSimulation.treatments

        assertEquals(setOf("one-sided", "uniform", "dark"), treatments.map { it.id }.toSet())
        treatments.forEach { treatment ->
            assertEquals(listOf(0, 2, 4, 6), treatment.readings.map { it.day })
            assertTrue(treatment.readings.all { it.replicateAnglesDegrees.size == 3 })
            assertTrue(treatment.readings.flatMap { it.replicateAnglesDegrees }.all { it in 0..90 })
        }
    }

    @Test
    fun oneSidedLightProducesTheGreatestFinalMeanCurvature() {
        val finalMeans = PlantTropismSimulation.treatments.associate {
            it.id to it.readings.last().meanAngleDegrees
        }

        assertTrue(finalMeans.getValue("one-sided") > finalMeans.getValue("uniform"))
        assertTrue(finalMeans.getValue("one-sided") > finalMeans.getValue("dark"))
        assertEquals(40.3333333333, finalMeans.getValue("one-sided"), 0.0001)
    }

    @Test
    fun meanAngleUsesAllReplicateReadings() {
        assertEquals(20.0, PlantTropismSimulation.meanAngleDegrees(listOf(10, 20, 30)), 0.0001)
    }

    @Test(expected = IllegalArgumentException::class)
    fun meanAngleRejectsAnEmptyReplicateSet() {
        PlantTropismSimulation.meanAngleDegrees(emptyList())
    }

    @Test(expected = IllegalArgumentException::class)
    fun meanAngleRejectsAnImpossibleCurvatureReading() {
        PlantTropismSimulation.meanAngleDegrees(listOf(0, 91))
    }
}
