package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PopulationEcologyFieldProjectTest {
    private val completeRecord = PopulationFieldProjectRecord(
        site = "School field, eastern grass plot",
        investigationQuestion = "How do grass density and percentage cover vary with distance from the footpath?",
        apparatus = "0.5 m × 0.5 m quadrat with 100-cell grid, measuring tape, field guide, clipboard and pencil.",
        independentVariable = "Distance from the footpath, recorded at each quadrat position.",
        dependentVariable = "Grass abundance in individuals per square metre and percentage cover.",
        controlledVariables = "Same quadrat area, 100-cell grid, cell-centre scoring rule, target species, boundary rule and sampling period.",
        species = "A rooted grass species",
        quadratLocations = "0 m; 2 m; 4 m; 6 m; 8 m; 10 m; 12 m; 14 m; 16 m; 18 m",
        samplingMethod = "Systematic",
        methodRationale = "Place the quadrat at fixed intervals along a transect running away from the footpath to compare abundance across the gradient.",
        habitatAreaM2 = "500",
        quadratAreaM2 = "0.25",
        rawCounts = "4, 0, 3, 5, 2, 6, 1, 4, 3, 2",
        rawCoverCellCounts = "20, 0, 30, 40, 20, 60, 10, 40, 30, 20",
        totalGridCells = "100",
        prediction = "Counts may be higher near the moist edge because water is more available.",
        interpretation = "Counts vary between quadrats, suggesting that individuals are not evenly distributed.",
        conclusion = "The sampled quadrats estimate the population density for the defined grass plot.",
        limitation = "Ten quadrats may miss patches; increase sample size and improve spatial coverage."
    )

    @Test
    fun quadratBarFractionsAreBoundedAndHandleZeroCounts() {
        assertEquals(1f, populationCountBarFraction(8, 8), 0.0001f)
        assertEquals(0.5f, populationCountBarFraction(4, 8), 0.0001f)
        assertEquals(0f, populationCountBarFraction(0, 8), 0.0001f)
        assertEquals(0f, populationCountBarFraction(8, 0), 0.0001f)
        assertEquals(0f, populationCountBarFraction(-2, 8), 0.0001f)
        assertEquals(1f, populationCountBarFraction(12, 8), 0.0001f)
    }

    @Test
    fun requiresOneRecordedLocationForEveryQuadrat() {
        val locations = parsePopulationQuadratLocations(
            "0 m;2 m;4 m;6 m;8 m;10 m;12 m;14 m;16 m;18 m",
            10
        )
        assertEquals(10, locations?.size)
        assertEquals("18 m", locations?.last())
        assertNull(parsePopulationQuadratLocations("0 m;2 m;4 m", 10))
        assertNull(parsePopulationQuadratLocations("0 m;1 m;2 m;3 m;4 m;5 m;6 m;7 m;8 m; ", 10))
        assertNull(parsePopulationQuadratLocations("0 m;1 m;2 m;3 m;4 m;5 m;6 m;7 m;8 m;9 m;10 m", 10))
    }

    @Test
    fun parsesAndAveragesPercentageCoverForMatchingQuadrats() {
        val coverCounts = parsePopulationCoverCounts("20,0,30,40,20,60,10,40,30,20", 100)
        assertEquals(listOf(20, 0, 30, 40, 20, 60, 10, 40, 30, 20), coverCounts)
        assertEquals(27.0, meanPopulationPercentageCover(coverCounts!!, 100)!!, 0.0001)
        assertNull(parsePopulationCoverCounts("1,2,3,4,5,6,7,8,9", 100))
        assertNull(parsePopulationCoverCounts("1,2,3,4,5,6,7,8,9,101", 100))
        assertNull(parsePopulationCoverCounts("1,2,3,4,5,6,7,8,9,-1", 100))
        assertNull(parsePopulationCoverCounts("1,2,3,4,5,6,7,8,9,0", 0))
        assertNull(meanPopulationPercentageCover(listOf(1, 2, 3), 100))
    }

    @Test
    fun rejectsFieldRecordMissingQuestionApparatusOrVariablePlan() {
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(investigationQuestion = "")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(apparatus = "Tape")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(independentVariable = "")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(dependentVariable = "")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(controlledVariables = "Same")))
    }

    @Test
    fun rejectsFieldRecordWhenCoverCountsDoNotMatchQuadratCount() {
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(quadratLocations = "0 m;1 m;2 m")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(rawCoverCellCounts = "1,2,3,4,5,6,7,8,9,10,11")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(rawCoverCellCounts = "1,2,3,4,5,6,7,8,9,101")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(totalGridCells = "0")))
    }

    @Test
    fun fieldRecordSaveRestorePreservesPercentageCoverMeasurements() {
        val restored = populationRecordFromJson(completeRecord.toJson())
        assertEquals(completeRecord.rawCoverCellCounts, restored.rawCoverCellCounts)
        assertEquals(completeRecord.totalGridCells, restored.totalGridCells)
        assertEquals(completeRecord, restored)
    }

    @Test
    fun projectRubricAllocatesThirtyMarksIncludingFieldCoverMethod() {
        assertEquals(30, populationEcologyProjectRubric.sumOf { it.second })
        assertTrue(populationEcologyProjectRubric.any { it.first.contains("percentage-cover", ignoreCase = true) && it.second == 4 })
    }

    @Test
    fun acceptsCompleteTenQuadratFieldRecord() {
        assertTrue(isPopulationFieldProjectRecordComplete(completeRecord))
        assertEquals(listOf(4, 0, 3, 5, 2, 6, 1, 4, 3, 2), parsePopulationFieldCounts(completeRecord.rawCounts))
        val estimate = estimatePopulationFromQuadrats(
            parsePopulationFieldCounts(completeRecord.rawCounts)!!,
            0.25,
            500.0
        )
        assertNotNull(estimate)
        assertEquals(30, estimate!!.totalCount)
        assertEquals(12.0, estimate.densityPerM2, 0.0001)
        assertEquals(6000.0, estimate.estimatedPopulation, 0.0001)
    }

    @Test
    fun rejectsTooFewMalformedOrNegativeQuadratCounts() {
        assertNull(parsePopulationFieldCounts("1,2,3,4,5,6,7,8,9"))
        assertNull(parsePopulationFieldCounts("1,2,3,4,5,6,7,8,9,"))
        assertNull(parsePopulationFieldCounts("1,2,3,4,5,6,7,8,9,ten"))
        assertNull(parsePopulationFieldCounts("1,2,3,4,5,6,7,8,9,-1"))
    }

    @Test
    fun rejectsMissingMethodRationaleAndImpossibleSamplingArea() {
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(methodRationale = "Random.")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(quadratAreaM2 = "60")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(habitatAreaM2 = "NaN")))
        assertFalse(isPopulationFieldProjectRecordComplete(completeRecord.copy(samplingMethod = "Convenient")))
    }
}
