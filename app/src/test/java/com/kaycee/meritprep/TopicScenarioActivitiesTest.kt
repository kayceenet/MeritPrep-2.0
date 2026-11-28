package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TopicScenarioActivitiesTest {
    @Test
    fun cellMicroscopyContextTestsFieldOfViewReasoningWithAWorkedExplanation() {
        val scenario = TopicScenarioLibrary.find("bio-cell")
        requireNotNull(scenario)
        assertEquals(3, scenario.options.size)
        assertEquals(0, scenario.answer)
        assertTrue(scenario.question.contains("cells", ignoreCase = true))
        assertTrue(scenario.explanation.contains("fourfold", ignoreCase = true))
        assertTrue(scenario.explanation.contains("36 ÷ 4 = 9"))
        assertTrue(scenario.explanation.contains("actual cells do not shrink", ignoreCase = true))
    }
}
