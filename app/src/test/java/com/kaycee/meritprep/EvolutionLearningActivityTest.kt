package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertNotNull
import org.junit.Test

class EvolutionLearningActivityTest {
    @Test
    fun selectionProjectRubricTotalsTwentySixMarks() {
        assertEquals(26, evolutionSelectionProjectRubric.sumOf { it.second })
    }

    @Test
    fun projectAcceptsACompleteEvidenceBasedDataset() {
        val result=reviewEvolutionProject(
            population="A beetle population on dark soil",
            variation="Inherited light and dark body colour variants",
            pressure="Bird predators detect pale beetles more often on dark soil",
            evidence="Frequency rises from 20 percent to 65 percent across generations",
            limitation="Migration and genetic drift were not measured",
            initialText="20",
            laterText="65"
        )
        assertNotNull(result)
        assertEquals(45.0,result!!.laterFrequency-result.initialFrequency,0.0001)
        assertEquals("The measured frequency increased.",result.direction)
    }

    @Test
    fun projectRejectsMissingExplanationsAndInvalidFrequencies() {
        assertNull(reviewEvolutionProject("beetles","","predation pressure","evidence present","limitation present","20","65"))
        assertNull(reviewEvolutionProject("beetle population","inherited colour variants","predation pressure","evidence present","limitation present","-1","65"))
        assertNull(reviewEvolutionProject("beetle population","inherited colour variants","predation pressure","evidence present","limitation present","20","101"))
        assertNull(reviewEvolutionProject("beetle population","inherited colour variants","predation pressure","evidence present","limitation present","NaN","65"))
    }

    @Test
    fun equalFrequenciesAreReportedWithoutInventingAChange() {
        val result=reviewEvolutionProject("beetle population","inherited colour variants","predation pressure","frequency measured in both samples","migration not measured","40","40")
        assertNotNull(result)
        assertEquals("The measured frequency did not change.",result!!.direction)
        assertEquals(0.0,result.laterFrequency-result.initialFrequency,0.0001)
    }
}
