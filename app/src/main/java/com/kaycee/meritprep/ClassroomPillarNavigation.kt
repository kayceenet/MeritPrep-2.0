package com.kaycee.meritprep

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
internal fun ClassroomPillarNavigation(
    stage: LessonStage,
    completed: Set<LessonStage>,
    bodyScroll: androidx.compose.foundation.ScrollState,
    isTablet: Boolean,
    onSelect: (LessonStage) -> Unit,
    forceExpanded: Boolean = false,
    modifier: Modifier = Modifier
) {
        if (isTablet) {
            Column(
                Modifier.width(268.dp).fillMaxHeight().padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("SECTIONS", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                LessonStage.entries.forEachIndexed { index, item ->
                    NavigationDrawerItem(
                        label = {
                            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                Text(item.label, fontWeight = FontWeight.SemiBold)
                                Text(when {
                                    item in completed -> "Completed · available for review"
                                    isLessonStageUnlocked(item, completed) -> "Available to explore"
                                    else -> "Locked · complete previous section"
                                }, style = MaterialTheme.typography.labelSmall)
                            }
                        },
                        selected = stage == item,
                        onClick = { if (isLessonStageUnlocked(item, completed)) onSelect(item) },
                        badge = {
                            Text(if (item in completed) "✓" else if (isLessonStageUnlocked(item, completed)) "›" else "🔒")
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        } else {
            val compact = bodyScroll.value > 56 && !forceExpanded
            Column(Modifier.fillMaxWidth().padding(horizontal = 12.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                Text("LESSON MODES", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                AnimatedVisibility(visible = !compact) {
                    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        LessonStage.entries.chunked(3).forEach { rowItems ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                                rowItems.forEach { item ->
                                    val enabled = isLessonStageUnlocked(item, completed)
                                    Card(
                                        onClick = { if (enabled) onSelect(item) },
                                        modifier = Modifier.weight(1f),
                                        enabled = enabled,
                                        colors = CardDefaults.cardColors(
                                            containerColor = if (stage == item) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                                        )
                                    ) {
                                        Column(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 11.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Text(if (item in completed) "✓" else if (enabled) "○" else "🔒", style = MaterialTheme.typography.labelMedium)
                                            Text(item.shortLabel, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                AnimatedVisibility(visible = compact) {
                    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        LessonStage.entries.forEach { item ->
                            val enabled = isLessonStageUnlocked(item, completed)
                            FilterChip(
                                selected = stage == item,
                                onClick = { if (enabled) onSelect(item) },
                                enabled = enabled,
                                label = { Text((if (item in completed) "✓ " else "") + item.shortLabel) }
                            )
                        }
                    }
                }
            }
        }
}
