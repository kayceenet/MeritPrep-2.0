package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class PopulationSamplingSimulationTest {
    @Test
    fun bothHabitatPatternsHaveTwentyFiveCellsAndEqualKnownPopulations() {
        val uniform = populationHabitatGrid(PopulationHabitatPattern.UNIFORM)
        val clumped = populationHabitatGrid(PopulationHabitatPattern.CLUMPED)
        assertEquals(25, uniform.size)
        assertEquals(25, clumped.size)
        assertEquals(62, uniform.sum())
        assertEquals(62, clumped.sum())
        assertTrue(clumped.count { it == 6 } == 9)
        assertTrue(clumped.count { it == 1 } == 8)
    }

    @Test
    fun randomSamplesAreReproducibleAndContainNoDuplicateCells() {
        val first = simulatePopulationQuadratSample(
            PopulationHabitatPattern.CLUMPED,
            PopulationSamplingMethod.RANDOM,
            10,
            seed = 42
        )
        val repeated = simulatePopulationQuadratSample(
            PopulationHabitatPattern.CLUMPED,
            PopulationSamplingMethod.RANDOM,
            10,
            seed = 42
        )
        assertEquals(first.sampledCellIndices, repeated.sampledCellIndices)
        assertEquals(10, first.sampledCellIndices.size)
        assertEquals(10, first.sampledCellIndices.toSet().size)
        assertTrue(first.sampledCellIndices.all { it in 0..24 })
    }

    @Test
    fun systematicSampleUsesEvenlySpacedPositions() {
        val result = simulatePopulationQuadratSample(
            PopulationHabitatPattern.UNIFORM,
            PopulationSamplingMethod.SYSTEMATIC,
            5,
            seed = 999
        )
        assertEquals(listOf(0, 6, 12, 18, 24), result.sampledCellIndices)
        assertEquals(5, result.sampledAreaM2)
    }

    @Test
    fun largerSystematicSamplesCoverEveryGridRowWithoutDuplicateCells() {
        listOf(10, 15, 25).forEach { sampleSize ->
            val result = simulatePopulationQuadratSample(
                PopulationHabitatPattern.CLUMPED,
                PopulationSamplingMethod.SYSTEMATIC,
                sampleSize,
                seed = 2
            )
            assertEquals(sampleSize, result.sampledCellIndices.toSet().size)
            assertEquals(5, result.sampledCellIndices.map { it / POPULATION_SIMULATION_GRID_SIZE }.toSet().size)
        }
    }

    @Test
    fun fullGridCensusReturnsTheKnownPopulationExactly() {
        PopulationHabitatPattern.entries.forEach { pattern ->
            PopulationSamplingMethod.entries.forEach { method ->
                val result = simulatePopulationQuadratSample(pattern, method, 25, seed = 7)
                assertEquals(result.actualPopulation.toDouble(), result.estimatedPopulation, 0.0001)
                assertEquals(0.0, result.percentageError, 0.0001)
            }
        }
    }

    @Test
    fun estimatedDensityAndPopulationUseSampledAreaCorrectly() {
        val result = simulatePopulationQuadratSample(
            PopulationHabitatPattern.UNIFORM,
            PopulationSamplingMethod.SYSTEMATIC,
            5,
            seed = 1
        )
        assertEquals(10, result.sampledTotal)
        assertEquals(2.0, result.estimatedDensityPerM2, 0.0001)
        assertEquals(50.0, result.estimatedPopulation, 0.0001)
        assertEquals(62, result.actualPopulation)
        assertFalse(result.percentageError == 0.0)
    }

    @Test
    fun pointInterceptCoverUsesHitsOverAllValidPoints() {
        assertEquals(0.0, calculatePercentageCover(0, 25), 0.0001)
        assertEquals(40.0, calculatePercentageCover(10, 25), 0.0001)
        assertEquals(100.0, calculatePercentageCover(25, 25), 0.0001)
    }

    @Test
    fun pointInterceptCoverRejectsImpossibleHitAndPointCounts() {
        assertThrows(IllegalArgumentException::class.java) { calculatePercentageCover(-1, 25) }
        assertThrows(IllegalArgumentException::class.java) { calculatePercentageCover(26, 25) }
        assertThrows(IllegalArgumentException::class.java) { calculatePercentageCover(0, 0) }
    }

    @Test
    fun rejectsSampleSizesOutsideTheHabitatGrid() {
        assertThrows(IllegalArgumentException::class.java) {
            simulatePopulationQuadratSample(PopulationHabitatPattern.UNIFORM, PopulationSamplingMethod.RANDOM, 0, 1)
        }
        assertThrows(IllegalArgumentException::class.java) {
            simulatePopulationQuadratSample(PopulationHabitatPattern.UNIFORM, PopulationSamplingMethod.SYSTEMATIC, 26, 1)
        }
    }
}
