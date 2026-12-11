package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Topic-level routing for the separate WAEC Section A objective bank. */
internal object BiologyWaecObjectiveRoutes {
    val objectivePracticeTopicIds = setOf("bio-reproduction")

    fun hasObjectivePractice(topicId: String): Boolean =
        topicId in objectivePracticeTopicIds
}

/**
 * WAEC objective practice is deliberately separate from the JAMB bank and the
 * full-topic mastery quiz. Its focused questions do not affect the lesson's
 * greater-than-80-percent unlock calculation.
 */
@Composable
internal fun BiologyWaecObjectivePractice() {
    Column(
        Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            "WAEC SECTION A · OBJECTIVE PRACTICE",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text(
            "12 original MeritPrep WAEC-style questions on reproduction. These are a focused practice set, not a complete WAEC objective paper and not reproduced past questions.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ObjectivePracticePanel(
            topicId = "bio-reproduction-waec",
            questions = BiologyWaecObjectiveBank.reproduction
        )
    }
}
