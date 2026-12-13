package com.kaycee.meritprep

import org.junit.Assert.assertTrue
import org.junit.Test

class CastorSeedReservePracticalModelTest {
    @Test
    fun castorSeedPartsCoverEmbryoAndStorageStructures() {
        val parts = CastorSeedPracticalModel.parts.associateBy { it.name }
        assertTrue(parts.containsKey("Testa"))
        assertTrue(parts.getValue("Endosperm").identifyingFeature.contains("endospermous", ignoreCase = true))
        assertTrue(parts.getValue("Radicle").function.contains("primary root", ignoreCase = true))
        assertTrue(parts.getValue("Plumule").function.contains("shoot", ignoreCase = true))
        assertTrue(parts.getValue("Caruncle / aril").function.contains("water uptake", ignoreCase = true))
    }

    @Test
    fun iodineTestIdentifiesStarchInTheCastorEndosperm() {
        val result = CastorSeedPracticalModel.evaluate(SeedReserveTest.IODINE)
        assertTrue(result.procedure.contains("iodine", ignoreCase = true))
        assertTrue(result.expectedObservation.contains("blue-black", ignoreCase = true))
        assertTrue(result.inference.contains("starch", ignoreCase = true))
    }

    @Test
    fun filterPaperTestIdentifiesOilAndBiuretTestIdentifiesProtein() {
        val oil = CastorSeedPracticalModel.evaluate(SeedReserveTest.GREASE_SPOT)
        val protein = CastorSeedPracticalModel.evaluate(SeedReserveTest.BIURET)
        assertTrue(oil.expectedObservation.contains("translucent", ignoreCase = true))
        assertTrue(oil.inference.contains("lipid", ignoreCase = true))
        assertTrue(protein.expectedObservation.contains("purple", ignoreCase = true))
        assertTrue(protein.inference.contains("protein", ignoreCase = true))
        assertTrue(protein.safety.contains("goggles", ignoreCase = true))
    }
    @Test
    fun learnerProceduresNeverRequireOpeningOrCrushingRawCastorSeeds() {
        SeedReserveTest.entries.forEach { test ->
            val result = CastorSeedPracticalModel.evaluate(test)
            assertTrue(result.procedure.contains("teacher", ignoreCase = true))
            assertTrue(!result.procedure.contains("crush a small piece", ignoreCase = true))
            assertTrue(!result.procedure.contains("grind a small piece", ignoreCase = true))
            assertTrue(
                result.procedure.contains("must not crush", ignoreCase = true) ||
                    result.procedure.contains("never crush", ignoreCase = true) ||
                    result.procedure.contains("Do not open", ignoreCase = true)
            )
            assertTrue(result.safety.contains("raw castor seed", ignoreCase = true))
        }
    }

    @Test
    fun foodTestInferencesDoNotAssumeModelSamplesAreCastorEndosperm() {
        SeedReserveTest.entries.forEach { test ->
            val inference = CastorSeedPracticalModel.evaluate(test).inference
            assertTrue(inference.contains("tested sample"))
            assertTrue(inference.contains("only if the sample is documented"))
            assertTrue(!inference.contains("tested endosperm sample"))
        }
    }

    @Test
    fun proteinTestUsesTheSeparateAlkalineAndCopperReagentsSpecifiedForBiuretReaction() {
        val protein = CastorSeedPracticalModel.evaluate(SeedReserveTest.BIURET)
        assertTrue(protein.procedure.contains("sodium hydroxide", ignoreCase = true))
        assertTrue(protein.procedure.contains("1% copper(II) sulphate", ignoreCase = true))
        assertTrue(protein.procedure.contains("drop by drop", ignoreCase = true))
        assertTrue(protein.safety.contains("caustic", ignoreCase = true))
    }

}
