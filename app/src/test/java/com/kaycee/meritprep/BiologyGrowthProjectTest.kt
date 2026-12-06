package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyGrowthProjectTest {
    @Test
    fun growthProjectProvidesARepeatableControlledGerminationInvestigation() {
        val project = BiologyProjectBriefLibrary.find("bio-growth")
        assertNotNull(project)
        requireNotNull(project)

        assertTrue(project.title.contains("germination", ignoreCase = true))
        assertTrue(project.purpose.contains("controlled investigation", ignoreCase = true))
        assertTrue(project.materials.size >= 5)
        assertTrue(project.method.size >= 7)
        assertTrue(project.deliverables.any { it.contains("raw-results table", ignoreCase = true) })
        assertTrue(project.deliverables.any { it.contains("graph", ignoreCase = true) })
        assertTrue(project.method.any { it.contains("radicle", ignoreCase = true) })
        assertTrue(project.method.any { it.contains("percentage germination", ignoreCase = true) })
        assertTrue(project.method.any { it.contains("loosely fitted covers", ignoreCase = true) })
        assertTrue(project.safety.isNotEmpty())
        assertTrue(project.scientificLimitations.any { it.contains("viability", ignoreCase = true) })
        assertTrue(project.scientificLimitations.any { it.contains("restricted ventilation", ignoreCase = true) })
        assertEquals(26, project.totalMarks)
    }
}
