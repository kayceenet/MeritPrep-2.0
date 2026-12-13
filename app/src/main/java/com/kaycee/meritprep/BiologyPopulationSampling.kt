package com.kaycee.meritprep

data class PopulationEstimate(
    val totalCount: Int,
    val quadratCount: Int,
    val sampledAreaM2: Double,
    val habitatAreaM2: Double,
    val meanPerQuadrat: Double,
    val densityPerM2: Double,
    val estimatedPopulation: Double
)

/**
 * Nullable lesson-facing adapter for the shared ecology sampling engine.
 * Invalid learner input is represented as null so the screen can show guidance.
 */
fun estimatePopulationFromQuadrats(
    counts: List<Int>,
    quadratAreaM2: Double,
    habitatAreaM2: Double
): PopulationEstimate? {
    val estimate = try {
        EcologySamplingEngine.estimate(
            individualsPerQuadrat = counts,
            quadratAreaSquareMetres = quadratAreaM2,
            habitatAreaSquareMetres = habitatAreaM2
        )
    } catch (_: IllegalArgumentException) {
        return null
    }

    return PopulationEstimate(
        totalCount = estimate.totalIndividuals,
        quadratCount = estimate.quadratCount,
        sampledAreaM2 = estimate.sampledAreaSquareMetres,
        habitatAreaM2 = habitatAreaM2,
        meanPerQuadrat = estimate.totalIndividuals.toDouble() / estimate.quadratCount,
        densityPerM2 = estimate.meanDensityPerSquareMetre,
        estimatedPopulation = estimate.estimatedHabitatPopulation
    )
}


/** Estimates vegetation cover from a gridded quadrat using a consistent cell-scoring rule. */
internal fun estimatePercentageCover(occupiedCells: Int, totalCells: Int): Double? {
    if (totalCells <= 0 || occupiedCells < 0 || occupiedCells > totalCells) return null
    return occupiedCells.toDouble() / totalCells.toDouble() * 100.0
}
