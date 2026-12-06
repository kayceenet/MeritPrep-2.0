package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SecondaryGrowthModelTest {
    @Test
    fun schematicListsStemTissuesFromOutsideToInside() {
        assertEquals(
            listOf("Cork (phellem)", "Cork cambium (phellogen)", "Phelloderm", "Secondary phloem", "Vascular cambium", "Secondary xylem (wood)", "Primary xylem", "Pith"),
            SecondaryGrowthModel.layersOutsideToInside.map { it.name }
        )
    }

    @Test
    fun vascularCambiumProducesSecondaryXylemInwardsAndPhloemOutwards() {
        val vascularCambium = SecondaryGrowthModel.layer("vascular-cambium")
        assertNotNull(vascularCambium)
        assertTrue(vascularCambium!!.function.contains("secondary xylem towards the inside", ignoreCase = true))
        assertTrue(vascularCambium.function.contains("secondary phloem towards the outside", ignoreCase = true))
        assertEquals(
            "Secondary xylem towards the inside" to "Secondary phloem towards the outside",
            SecondaryGrowthModel.productsOfVascularCambium()
        )
    }

    @Test
    fun corkCambiumProductsAndProtectiveFunctionAreExplicit() {
        val cork = SecondaryGrowthModel.layer("cork")
        val phellogen = SecondaryGrowthModel.layer("phellogen")
        assertNotNull(cork)
        assertNotNull(phellogen)
        assertTrue(cork!!.function.contains("suberised", ignoreCase = true))
        assertTrue(cork.function.contains("water loss", ignoreCase = true))
        assertTrue(phellogen!!.function.contains("phelloderm", ignoreCase = true))
        assertEquals(
            "Cork (phellem) towards the outside" to "Phelloderm towards the inside in many plants",
            SecondaryGrowthModel.productsOfCorkCambium()
        )
    }

    @Test
    fun secondaryGrowthInquiryChecksPredictionOfVascularCambiumProducts() {
        assertTrue(SecondaryGrowthModel.predictsVascularCambiumProducts("Secondary xylem inward; secondary phloem outward"))
        assertTrue(!SecondaryGrowthModel.predictsVascularCambiumProducts("Secondary phloem inward; secondary xylem outward"))
        assertTrue(!SecondaryGrowthModel.predictsVascularCambiumProducts("Cork outward; phelloderm inward"))
    }

}
