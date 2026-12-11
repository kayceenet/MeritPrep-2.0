package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.MeritDatabase
import com.kaycee.meritprep.data.MistakeNote
import com.kaycee.meritprep.data.SavedStudyNote

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotebookScreen(onOpenLesson: (String) -> Unit) {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    var selectedTab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }
    var refreshKey by remember { mutableIntStateOf(0) }
    var pendingDelete by remember { mutableStateOf<SavedStudyNote?>(null) }
    var createNoteOpen by remember { mutableStateOf(false) }
    var draftTitle by remember { mutableStateOf("") }
    var draftBody by remember { mutableStateOf("") }
    val notes = remember(refreshKey, search) { database.getStudyNotes(search).filterNot { it.noteId.startsWith("waec-specimen-evidence-") } }
    val specimenEvidence = remember(refreshKey) { database.getStudyNotes().filter { it.noteId.startsWith("waec-specimen-evidence-") } }
    val bookmarks = remember(refreshKey) { database.getBookmarkedItemIds("lesson") }
    val mistakes = remember(refreshKey) { database.getMistakes() }

    Column(Modifier.fillMaxSize().padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column(Modifier.padding(horizontal = 18.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text("YOUR NOTEBOOK", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Saved learning", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Button(onClick = { createNoteOpen = true }) { Text("New note") }
            }
            Text("Keep your explanations, bookmarked lessons and corrections together.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            edgePadding = 16.dp
        ) {
            listOf("Notes", "Saved lessons", "Mistakes", "Practicals").forEachIndexed { index, label ->
                Tab(selected = selectedTab == index, onClick = { selectedTab = index }, text = { Text(label, maxLines = 1) })
            }
        }
        when (selectedTab) {
            0 -> {
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    singleLine = true,
                    placeholder = { Text("Search saved notes") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) }
                )
                if (notes.isEmpty()) {
                    NotebookEmptyState("No saved notes yet", "Save a lesson note, investigation record or project response. It will appear here for later revision.")
                } else {
                    LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                        items(notes, key = { it.noteId }) { note ->
                            Card(Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                    Text(LearningCatalog.find(note.topicId)?.title ?: note.topicId, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                                    Text(note.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    Text(note.body, style = MaterialTheme.typography.bodyMedium, maxLines = 5)
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        if (LearningCatalog.find(note.topicId) != null) {
                                            OutlinedButton(onClick = { onOpenLesson(note.topicId) }, modifier = Modifier.weight(1f)) { Text("Open lesson") }
                                        } else {
                                            Spacer(Modifier.weight(1f))
                                        }
                                        IconButton(onClick = { pendingDelete = note }) { Icon(Icons.Default.Delete, contentDescription = "Delete note", tint = MaterialTheme.colorScheme.error) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            1 -> {
                if (bookmarks.isEmpty()) {
                    NotebookEmptyState("No saved lessons", "Use the bookmark control in a lesson to keep it in this list.")
                } else {
                    LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(bookmarks, key = { it }) { id ->
                            Card(onClick = { onOpenLesson(id) }, modifier = Modifier.fillMaxWidth()) {
                                ListItem(
                                    headlineContent = { Text(LearningCatalog.find(id)?.title ?: id, fontWeight = FontWeight.SemiBold) },
                                    supportingContent = { Text("Bookmarked lesson") },
                                    leadingContent = { Icon(Icons.Default.Bookmark, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
                                    trailingContent = { IconButton(onClick = { database.removeBookmark(id); refreshKey++ }) { Icon(Icons.Default.Delete, contentDescription = "Remove bookmark") } }
                                )
                            }
                        }
                    }
                }
            }
            2 -> {
                if (mistakes.isEmpty()) {
                    NotebookEmptyState("No outstanding mistakes", "Incorrect and unanswered practice questions will appear here when they are recorded.")
                } else {
                    LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                        items(mistakes, key = { it.mistakeId }) { note ->
                            NotebookMistakeCard(note, database) { refreshKey++ }
                        }
                    }
                }
            }
            else -> {
                if (specimenEvidence.isEmpty()) {
                    NotebookEmptyState("No practical evidence saved", "Photographs and observation records from the WAEC Biology specimen-drawing stations will appear here.")
                } else {
                    LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        item {
                            Text(
                                "Your saved practical records stay on this device. They are not automatically sent to a teacher or marked by the app.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        items(specimenEvidence, key = { it.noteId }) { evidenceNote ->
                            val evidence = remember(evidenceNote.noteId, evidenceNote.body) {
                                runCatching { WaecSpecimenEvidenceSubmission.fromStorageString(evidenceNote.body) }.getOrNull()
                            }
                            Card(Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(evidenceNote.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    if (evidence == null) {
                                        Text("This practical record could not be read. It has been kept unchanged.", color = MaterialTheme.colorScheme.error)
                                    } else {
                                        if (evidence.photoUri.isNotBlank()) {
                                            AsyncImage(
                                                model = evidence.photoUri,
                                                contentDescription = "Saved specimen drawing",
                                                modifier = Modifier.fillMaxWidth().heightIn(max = 280.dp),
                                                contentScale = ContentScale.Fit
                                            )
                                        }
                                        Text("Self-assessment: " + WaecBiologySpecimenAssessment.score(evidence.checkedCriteria.toSet()) + "/10", fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                                        Text("Observation", fontWeight = FontWeight.SemiBold)
                                        Text(evidence.observation)
                                        Text("Biological inference", fontWeight = FontWeight.SemiBold)
                                        Text(evidence.inference)
                                        if (evidence.feedback.isNotBlank()) {
                                            Text("Feedback notes", fontWeight = FontWeight.SemiBold)
                                            Text(evidence.feedback)
                                        }
                                        Text(if (evidence.submitted) "Saved on this device" else "Draft record", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                                        IconButton(onClick = { pendingDelete = evidenceNote }) {
                                            Icon(Icons.Default.Delete, contentDescription = "Delete practical evidence", tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (createNoteOpen) {
        AlertDialog(
            onDismissRequest = { createNoteOpen = false },
            title = { Text("Create a note") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
                    OutlinedTextField(value = draftTitle, onValueChange = { draftTitle = it }, label = { Text("Note title") }, singleLine = true)
                    OutlinedTextField(value = draftBody, onValueChange = { draftBody = it }, label = { Text("Your note") }, minLines = 4)
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val id = java.util.UUID.randomUUID().toString()
                        database.saveNote(id, "general", draftTitle.trim(), draftBody.trim())
                        draftTitle = ""
                        draftBody = ""
                        createNoteOpen = false
                        refreshKey++
                    },
                    enabled = draftTitle.isNotBlank() && draftBody.isNotBlank()
                ) { Text("Save note") }
            },
            dismissButton = { TextButton(onClick = { createNoteOpen = false }) { Text("Cancel") } }
        )
    }
    if (pendingDelete != null) {
        AlertDialog(
            onDismissRequest = { pendingDelete = null },
            title = { Text("Delete saved note?") },
            text = { Text("This removes this note from the device. It does not delete the lesson or investigation.") },
            confirmButton = {
                TextButton(onClick = {
                    database.deleteStudyNote(pendingDelete!!.noteId)
                    pendingDelete = null
                    refreshKey++
                }) { Text("Delete") }
            },
            dismissButton = { TextButton(onClick = { pendingDelete = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun NotebookMistakeCard(note: MistakeNote, database: MeritDatabase, onChanged: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(LearningCatalog.find(note.topicId)?.title ?: note.topicId, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Text(note.prompt, fontWeight = FontWeight.SemiBold)
            Text("Your answer: " + note.selectedAnswer, color = MaterialTheme.colorScheme.error)
            Text("Correct answer: " + note.correctAnswer, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Text(note.explanation, style = MaterialTheme.typography.bodySmall)
            OutlinedButton(onClick = { database.setMistakeResolved(note.mistakeId, true); onChanged() }, modifier = Modifier.fillMaxWidth()) {
                Text("Mark as reviewed")
            }
        }
    }
}

@Composable
private fun NotebookEmptyState(title: String, description: String) {
    Column(Modifier.fillMaxWidth().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(34.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
