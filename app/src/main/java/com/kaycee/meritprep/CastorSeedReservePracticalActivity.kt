package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kaycee.meritprep.data.MeritDatabase

internal enum class SeedReserveTest(val label: String) {
    IODINE("Iodine · starch"),
    GREASE_SPOT("Filter paper · oil"),
    BIURET("Biuret · protein")
}

internal data class SeedReservePart(
    val name: String,
    val identifyingFeature: String,
    val function: String
)

internal data class SeedReserveTestResult(
    val procedure: String,
    val expectedObservation: String,
    val inference: String,
    val safety: String
)

internal object CastorSeedPracticalModel {
    val parts = listOf(
        SeedReservePart("Testa", "Outer seed coat", "Protects the seed and reduces mechanical injury and pathogen entry."),
        SeedReservePart("Endosperm", "Food-storage tissue surrounding the embryo in this endospermous seed", "Stores food reserves that are mobilised to support early embryo growth."),
        SeedReservePart("Cotyledons", "Embryonic seed leaves", "Absorb and transfer mobilised reserves to the growing embryo axis."),
        SeedReservePart("Radicle", "Embryonic root", "Emerges to form the primary root."),
        SeedReservePart("Plumule", "Embryonic shoot", "Develops into the shoot system."),
        SeedReservePart("Caruncle / aril", "External outgrowth near the micropyle when present", "Can assist water uptake in castor seed.")
    )

    fun evaluate(test: SeedReserveTest): SeedReserveTestResult = when (test) {
        SeedReserveTest.IODINE -> SeedReserveTestResult(
            procedure = "Place a small piece of castor endosperm on a clean spotting tile. Add two or three drops of iodine solution and observe the colour.",
            expectedObservation = "The iodine changes from yellow-brown to blue-black.",
            inference = "Starch is present in the tested endosperm sample.",
            safety = "Wear eye protection and avoid contact with iodine. Use a small specimen piece and follow the teacher's disposal instructions."
        )
        SeedReserveTest.GREASE_SPOT -> SeedReserveTestResult(
            procedure = "Crush a small piece of castor endosperm and rub it on clean, dry filter paper. Allow the paper to dry and inspect it against the light.",
            expectedObservation = "A persistent translucent spot remains on the filter paper.",
            inference = "Lipid (oil) is present in the tested endosperm sample.",
            safety = "Use clean forceps or a spatula. Do not taste the specimen; wash hands after handling."
        )
        SeedReserveTest.BIURET -> SeedReserveTestResult(
            procedure = "Crush a small piece of endosperm, add a little water and mix. Add teacher-prepared Biuret reagent and observe the colour.",
            expectedObservation = "The blue reagent develops a lilac or purple colour.",
            inference = "Protein is present in the tested endosperm sample.",
            safety = "Biuret reagent contains alkaline and copper compounds. Wear goggles and gloves, avoid skin/eye contact, and use teacher supervision."
        )
    }
}

@Composable
fun CastorSeedReservePracticalActivity() {
    val context = LocalContext.current
    val database = remember(context) { MeritDatabase(context) }
    var test by remember { mutableStateOf(SeedReserveTest.IODINE) }
    val noteId = "waec-practical-castor-seed-reserves-${test.name.lowercase()}"
    val restored = remember(noteId) { database.getNoteBody(noteId).orEmpty() }
    var actualObservation by remember(test) { mutableStateOf(restored) }
    var saved by remember(test) { mutableStateOf(restored.isNotBlank()) }
    var comparisonRevealed by remember(test) { mutableStateOf(false) }
    val result = remember(test) { CastorSeedPracticalModel.evaluate(test) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC practical: food reserves in a castor seed", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Specimen study", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(
                "CASTOR SEED SAFETY: Castor seeds contain ricin, a highly toxic substance. Do not taste, chew, crush, grind or open seeds outside a teacher-controlled practical. Do not make seed dust or aerosols. Use only a teacher-prepared, safely handled specimen; wear suitable gloves and eye protection, keep hands away from the face, wash hands after the session, and follow the school's hazardous biological waste procedure. If a seed is damaged or leaking, do not handle it; notify the teacher.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold
            )
            Text("Study a longitudinally split castor seed. It is endospermous: the endosperm stores food around the embryo. Identify the testa, endosperm, cotyledons, radicle and plumule; identify a caruncle only if it is visible on the specimen.")
            CastorSeedPracticalModel.parts.forEach { part ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(part.name, fontWeight = FontWeight.SemiBold)
                    Text(part.identifyingFeature, style = MaterialTheme.typography.bodySmall)
                    Text("Function: ${part.function}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Text("Choose a food test", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                SeedReserveTest.entries.forEach { item ->
                    FilterChip(selected = test == item, onClick = { test = item }, label = { Text(item.label) })
                }
            }
            Text("Procedure", fontWeight = FontWeight.SemiBold)
            Text(result.procedure)
            Text("Safety", fontWeight = FontWeight.SemiBold)
            Text(result.safety, style = MaterialTheme.typography.bodySmall)
            Text("Record your actual specimen observation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            OutlinedTextField(
                value = actualObservation,
                onValueChange = { actualObservation = it; saved = false; comparisonRevealed = false },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                label = { Text("Observed colour, spot or other evidence") },
                placeholder = { Text("Record what you actually saw. Do not copy the expected model observation if your specimen gave a different result.") }
            )
            Button(
                onClick = {
                    database.saveNote(noteId, "bio-growth", "WAEC practical · Castor seed · ${test.label}", actualObservation)
                    saved = true
                    comparisonRevealed = false
                },
                enabled = actualObservation.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save practical observation")
            }
            if (saved) Text("Observation saved on this device", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
            Button(
                onClick = { comparisonRevealed = true },
                enabled = saved && actualObservation.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Compare with expected result")
            }
            if (comparisonRevealed) {
                Text("Expected model observation", fontWeight = FontWeight.SemiBold)
                Text(result.expectedObservation)
                Text("Inference", fontWeight = FontWeight.SemiBold)
                Text(result.inference)
                Text("Compare the expected result with your recorded observation. If they differ, report the difference and consider specimen condition, reagent quality, contamination, procedure and observation error. Do not alter your recorded result to match the expected answer.", style = MaterialTheme.typography.bodySmall)
            } else {
                Text("The expected result and inference stay hidden until you save your own observation and request the comparison.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text("Fate of stored food during germination: starch is hydrolysed to soluble sugars used in respiration; oils are broken down into fatty acids and glycerol for metabolism; proteins are hydrolysed to amino acids used to build new cells and tissues. The soluble products are transferred to growing regions of the embryo.", style = MaterialTheme.typography.bodySmall)
            Text("This activity teaches the expected method and results; it does not perform a chemical test. The expected positive results follow the WAEC 2022 castor-seed practical marking guidance; seed composition can vary, so the supplied specimen and your actual observations take priority. In an actual practical, report your own specimen observations and note any deviation from the expected result.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
