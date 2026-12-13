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
            procedure = "Use only a teacher-supplied, risk-assessed sample approved for student handling. Place a small amount on a clean spotting tile, add two or three drops of iodine solution and observe the colour. Do not open or prepare a raw castor seed.",
            expectedObservation = "The iodine changes from yellow-brown to blue-black.",
            inference = "Starch is present in the tested sample. Attribute it to castor endosperm only if the sample is documented as a safe, approved castor-derived preparation.",
            safety = "Wear eye protection and avoid contact with iodine. Students must not open, cut or prepare raw castor seeds; use only a safe sample supplied and approved by the teacher. Follow the school's disposal instructions."
        )
        SeedReserveTest.GREASE_SPOT -> SeedReserveTestResult(
            procedure = "Press a teacher-supplied, risk-assessed oil-rich sample onto clean, dry filter paper. Allow the paper to dry and inspect it against the light. Never crush or grind castor seed to obtain a sample.",
            expectedObservation = "A persistent translucent spot remains on the filter paper.",
            inference = "Lipid (oil) is present in the tested sample. Attribute it to castor endosperm only if the sample is documented as a safe, approved castor-derived preparation.",
            safety = "Do not handle, cut, crush or grind raw castor seeds. Use only a teacher-supplied sample approved for student handling; do not taste it and wash hands after the practical."
        )
        SeedReserveTest.BIURET -> SeedReserveTestResult(
            procedure = "Use a teacher-supplied, risk-assessed protein sample or safe aqueous model sample. Add sodium hydroxide solution, then add 1% copper(II) sulphate solution drop by drop while mixing; observe the colour. This is the Biuret reaction. Students must not crush castor seeds or prepare seed extracts.",
            expectedObservation = "The blue reagent develops a lilac or purple colour.",
            inference = "Protein is present in the tested sample. Attribute it to castor endosperm only if the sample is documented as a safe, approved castor-derived preparation.",
            safety = "Sodium hydroxide is caustic and copper(II) sulphate must be handled carefully. Wear goggles and suitable gloves, avoid skin/eye contact, and work under teacher supervision. Never prepare the sample by crushing or grinding raw castor seed."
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
                "CASTOR SEED SAFETY: Castor seeds contain ricin, a highly toxic substance. Learners must never taste, chew, open, crush or grind raw castor seeds, and must not handle raw, damaged or leaking seeds. Do not make seed dust or aerosols. Study only a sealed teacher-handled specimen, a prepared permanent section or an image. For reagent work, use only a teacher-supplied sample formally cleared as safe for student handling; otherwise use a clearly identified non-toxic model sample. Wear suitable eye protection and gloves for reagents, keep hands away from the face, wash hands after the session, and follow the school's disposal procedure.",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold
            )
            Text("Study a sealed teacher-handled castor-seed specimen, a prepared permanent section or a clear labelled image; learners must not split or dissect a raw seed. Castor is endospermous: the endosperm stores food around the embryo. Identify the testa, endosperm, cotyledons, radicle and plumule; identify a caruncle only if visible.")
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
            Text("This activity teaches the food-test principles; it does not perform a chemical test or authorise learners to handle raw castor seeds. Use teacher-approved samples cleared for student handling. If no safe castor-derived preparation is available, use clearly identified non-toxic model samples and do not claim their results are direct observations of castor endosperm. The expected test principles follow WAEC 2022 castor-seed practical guidance; record actual observations and report deviations rather than forcing a result.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
