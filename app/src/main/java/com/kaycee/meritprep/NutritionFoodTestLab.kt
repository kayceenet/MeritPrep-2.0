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

@Composable
internal fun NutritionFoodTestLab() {
    var sample by remember { mutableStateOf(FoodTestSample.STARCH) }
    var test by remember { mutableStateOf(FoodTestType.IODINE) }
    val result = BiologyFoodTestEngine.evaluate(sample, test)

    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("FOOD TEST VIRTUAL LAB", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text("Choose a prepared food sample and a chemical test. Read the procedure before revealing the simulated observation.")
                Text("Food sample", fontWeight = FontWeight.SemiBold)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FoodTestSample.values().forEach { option ->
                        FilterChip(selected = sample == option, onClick = { sample = option }, label = { Text(option.label) })
                    }
                }
                Text("Test reagent", fontWeight = FontWeight.SemiBold)
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    FoodTestType.values().forEach { option ->
                        FilterChip(selected = test == option, onClick = { test = option }, label = { Text(option.label) })
                    }
                }
                Text("Procedure", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(result.procedure)
                Text("Simulated observation", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(result.observation, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                Text("Inference", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(result.inference)
                Text("In a practical answer, keep the reagent, observation and inference in separate columns. A negative result means the substance was not detected by that test under the conditions used; it does not prove absolute absence.")
            }
        }
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Practical controls and safety", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("Use clean, labelled test tubes and equal sample volumes. Heat Benedict's test in a hot-water bath, never directly over a flame. Ethanol is flammable and must be kept away from ignition sources. Wear eye protection and follow teacher instructions when handling iodine, alkali and copper(II) sulfate.")
                Text("This activity uses the app's shared food-test model to simulate expected outcomes. It is not a real chemical reaction or a substitute for supervised laboratory observation.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
