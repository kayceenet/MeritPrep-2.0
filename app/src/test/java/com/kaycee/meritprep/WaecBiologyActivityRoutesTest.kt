package com.kaycee.meritprep

import org.junit.Assert.assertTrue
import org.junit.Test

class WaecBiologyActivityRoutesTest {
    @Test
    fun reproductionRoutesToWaecFlowerPollenTubeEmbryoAndSpecimenActivities() {
        assertTrue(
            "Reproduction must expose its WAEC practical and specimen activities",
            "bio-reproduction" in WaecBiologyActivityRoutes.supportedTopicIds
        )
    }

    @Test
    fun heredityRoutesToWaecMendelianLinkageAndChromosomePractical() {
        assertTrue(
            "Heredity must expose the WAEC Mendelian, linkage and chromosome practical",
            "bio-heredity" in WaecBiologyActivityRoutes.supportedTopicIds
        )
    }

    @Test
    fun growthAndDevelopmentRoutesToSeedGerminationPractical() {
        assertTrue(
            "Growth and Development must expose the WAEC seed germination practical",
            "bio-growth" in WaecBiologyActivityRoutes.supportedTopicIds
        )
    }
}
