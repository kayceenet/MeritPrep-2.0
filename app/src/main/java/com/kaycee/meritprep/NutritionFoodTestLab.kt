package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal enum class FoodTestReagent(val label: String, val procedure: String, val positive: String, val negative: String) {
    IODINE("Iodine test", "Add a few drops of iodine solution to the food sample.", "A blue-black colour indicates starch.", "The iodine remains yellow-brown; starch was not detected."),
    BIURET("Biuret test", "Add sodium hydroxide, then a few drops of dilute copper(II) sulfate solution; mix gently.", "A lilac or violet colour indicates peptide bonds in proteins.", "The mixture remains blue; protein was not detected."),
    BENEDICT("Benedict's test", "Add Benedict's solution and heat the mixture in a hot-water bath.", "A green, yellow, orange or brick-red precipitate indicates reducing sugar; stronger colour generally suggests more sugar.", "The solution remains blue; reducing sugar was not detected."),
    ETHANOL("Ethanol emulsion test", "Shake the sample with ethanol, then add the ethanol extract to water.", "A cloudy white emulsion indicates lipid.", "The mixture remains clear; lipid was not detected.")
}

internal data class FoodTestSample(
    val name: String,
    val containsStarch: Boolean = false,
    val containsProtein: Boolean = false,
    val reducingSugarLevel: Int = 0,
    val containsLipid: Boolean = false
)

internal data class FoodTestOutcome(val positive: Boolean, val observation: String, val inference: String)

internal object FoodTestAnalysis {
    val samples = listOf(
        FoodTestSample("Starch suspension", containsStarch = true),
        FoodTestSample("Glucose solution", reducingSugarLevel = 3),
        FoodTestSample("Egg albumen", containsProtein = true),
        FoodTestSample("Vegetable oil", containsLipid = true),
        FoodTestSample("Milk", containsProtein = true, reducingSugarLevel = 2, containsLipid = true),
        FoodTestSample("Distilled water")
    )

    fun interpret(sample: FoodTestSample, reagent: FoodTestReagent): FoodTestOutcome {
        val positive = when (reagent) {
            FoodTestReagent.IODINE -> sample.containsStarch
            FoodTestReagent.BIURET -> sample.containsProtein
            FoodTestReagent.BENEDICT -> sample.reducingSugarLevel > 0
            FoodTestReagent.ETHANOL -> sample.containsLipid
        }
        val observation = if (reagent == FoodTestReagent.BENEDICT && positive) {
            when (sample.reducingSugarLevel) {
                1 -> "Green precipitate"
                2 -> "Yellow to orange precipitate"
                else -> "Orange to brick-red precipitate"
            }
        } else if (positive) reagent.positive else reagent.negative
        val nutrient = when (reagent) {
            FoodTestReagent.IODINE -> "starch"
            FoodTestReagent.BIURET -> "protein"
            FoodTestReagent.BENEDICT -> "reducing sugar"
            FoodTestReagent.ETHANOL -> "lipid"
        }
        val inference = if (positive) "$nutrient is present in the tested sample." else "$nutrient was not detected by this test."
        return FoodTestOutcome(positive, observation, inference)
    }
}

@Composable
internal fun NutritionFoodTestLab() {
    var sampleName by remember { mutableStateOf(FoodTestAnalysis.samples.first().name) }
    var reagent by remember { mutableStateOf(FoodTestReagent.IODINE) }
    val sample = FoodTestAnalysis.samples.first { it.name == sampleName }
    val outcome = FoodTestAnalysis.interpret(sample, reagent)

    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("FOOD TEST VIRTUAL LAB", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text("Select a prepared sample and reagent. Compare the simulated observation with the nutrient being tested.")
                Text("Food sample", fontWeight = FontWeight.SemiBold)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FoodTestAnalysis.samples.forEach { option ->
                        FilterChip(selected = sampleName == option.name, onClick = { sampleName = option.name }, label = { Text(option.name) })
                    }
                }
                Text("Test reagent", fontWeight = FontWeight.SemiBold)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FoodTestReagent.values().forEach { option ->
                        FilterChip(selected = reagent == option, onClick = { reagent = option }, label = { Text(option.label) })
                    }
                }
                Text("Procedure", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(reagent.procedure)
                Text("Simulated observation", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(outcome.observation, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                Text("Inference: " + outcome.inference)
                Text("Record the reagent, observation and inference separately. A negative result means the nutrient was not detected under these test conditions; it does not prove absolute absence.")
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Practical controls and safety", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("Use clean, labelled test tubes and equal sample volumes. Use a water bath for Benedict's test; do not heat ethanol over a naked flame because it is flammable. Wear eye protection and follow the teacher's instructions for handling iodine, alkali and copper(II) sulfate.")
                Text("This is a deterministic learning simulation, not a real chemical reaction or a substitute for supervised laboratory observation.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
