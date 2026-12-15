package com.kaycee.meritprep

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class SecondaryGrowthLayer(
    val id: String,
    val name: String,
    val position: String,
    val function: String
)

internal object SecondaryGrowthModel {
    val layersOutsideToInside = listOf(
        SecondaryGrowthLayer(
            "cork", "Cork (phellem)", "Outer protective tissue",
            "Produced outwards by cork cambium. Cells are generally dead at maturity and have suberised walls that reduce water loss and protect older stems."
        ),
        SecondaryGrowthLayer(
            "phellogen", "Cork cambium (phellogen)", "Lateral meristem in the periderm",
            "Divides to produce cork (phellem) outwards and, in many plants, phelloderm inwards."
        ),
        SecondaryGrowthLayer(
            "phelloderm", "Phelloderm", "Immediately inside cork cambium",
            "A living tissue produced inwards by cork cambium in many woody plants; it forms part of the periderm."
        ),
        SecondaryGrowthLayer(
            "secondary-phloem", "Secondary phloem", "Outside vascular cambium",
            "Produced outwards by vascular cambium and transports sugars and other organic solutes through the plant."
        ),
        SecondaryGrowthLayer(
            "vascular-cambium", "Vascular cambium", "Lateral meristem between xylem and phloem",
            "Produces secondary xylem towards the inside and secondary phloem towards the outside. Its repeated divisions contribute to increased girth."
        ),
        SecondaryGrowthLayer(
            "secondary-xylem", "Secondary xylem (wood)", "Inside vascular cambium",
            "Produced inwards by vascular cambium. It conducts water and mineral salts and provides support; accumulated secondary xylem forms wood."
        ),
        SecondaryGrowthLayer(
            "primary-xylem", "Primary xylem", "Toward the centre of a typical stem",
            "Formed during primary growth. In a typical woody dicot stem it lies inside the secondary xylem."
        ),
        SecondaryGrowthLayer(
            "pith", "Pith", "Central region in many stems",
            "Ground tissue near the centre of many stems. It is not produced by vascular cambium."
        )
    )

    fun layer(id: String): SecondaryGrowthLayer? = layersOutsideToInside.firstOrNull { it.id == id }

    fun productsOfVascularCambium(): Pair<String, String> =
        "Secondary xylem towards the inside" to "Secondary phloem towards the outside"

    fun productsOfCorkCambium(): Pair<String, String> =
        "Cork (phellem) towards the outside" to "Phelloderm towards the inside in many plants"

    fun predictsVascularCambiumProducts(answer: String): Boolean =
        answer == "Secondary xylem inward; secondary phloem outward"
}

@Composable
fun SecondaryGrowthTissueInquiry() {
    var selectedId by remember { mutableStateOf("cork") }
    val selected = remember(selectedId) { SecondaryGrowthModel.layer(selectedId) }
    var cambiumPrediction by remember { mutableStateOf<String?>(null) }
    var cambiumResultRevealed by remember { mutableStateOf(false) }
    val scheme = MaterialTheme.colorScheme
    val layerColors = listOf(
        scheme.tertiaryContainer,
        scheme.tertiary,
        scheme.secondaryContainer,
        scheme.secondary,
        scheme.primary,
        scheme.primaryContainer,
        scheme.surfaceVariant,
        scheme.surface
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Virtual model: secondary growth in a woody dicot stem", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Select a tissue in the simplified cross-section. Follow the layers from outside to inside and identify which cambium produces each tissue. The labels remain available alongside the diagram on narrow screens.")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Canvas(Modifier.size(132.dp)) {
                    val diameter = size.minDimension
                    val radii = listOf(0.49f, 0.43f, 0.37f, 0.31f, 0.25f, 0.19f, 0.13f, 0.075f)
                    radii.forEachIndexed { index, radius ->
                        drawCircle(color = layerColors[index], radius = diameter * radius)
                    }
                    val selectedIndex = SecondaryGrowthModel.layersOutsideToInside.indexOfFirst { it.id == selectedId }
                    if (selectedIndex >= 0) {
                        drawCircle(
                            color = scheme.error,
                            radius = diameter * radii[selectedIndex],
                            style = Stroke(width = 3.dp.toPx())
                        )
                    }
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    SecondaryGrowthModel.layersOutsideToInside.forEachIndexed { index, layer ->
                        FilterChip(
                            selected = selectedId == layer.id,
                            onClick = { selectedId = layer.id },
                            label = { Text("${index + 1}. ${layer.name}", style = MaterialTheme.typography.labelSmall) }
                        )
                    }
                }
            }
            selected?.let { layer ->
                Text(layer.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text(layer.position, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                if (cambiumResultRevealed) {
                    Text(layer.function)
                } else {
                    Text("Select your prediction below before revealing the tissue function.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Text("Predict before checking", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("A student examines a vascular cambium in a woody dicot stem. Which pair of tissues should be produced by its divisions?")
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf(
                    "Secondary xylem inward; secondary phloem outward",
                    "Secondary phloem inward; secondary xylem outward",
                    "Cork outward; phelloderm inward",
                    "Primary xylem inward; primary phloem outward"
                ).forEach { option ->
                    FilterChip(
                        selected = cambiumPrediction == option,
                        onClick = { cambiumPrediction = option; cambiumResultRevealed = false },
                        label = { Text(option) }
                    )
                }
            }
            Button(
                onClick = { cambiumResultRevealed = true },
                enabled = cambiumPrediction != null,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Check my prediction") }
            if (cambiumResultRevealed && cambiumPrediction != null) {
                val correct = SecondaryGrowthModel.predictsVascularCambiumProducts(cambiumPrediction!!)
                Text(
                    if (correct) "Correct. Vascular cambium adds secondary xylem to the inside and secondary phloem to the outside."
                    else "Not quite. Remember that vascular cambium produces secondary xylem inward and secondary phloem outward. Cork cambium produces the periderm tissues.",
                    color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold
                )
            } else {
                Text("Choose an answer to reveal the explanation. Changing your choice resets the check.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (cambiumResultRevealed) {
                Text("Cambium products", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("Vascular cambium: ${SecondaryGrowthModel.productsOfVascularCambium().first}; ${SecondaryGrowthModel.productsOfVascularCambium().second}.")
                Text("Cork cambium: ${SecondaryGrowthModel.productsOfCorkCambium().first}; ${SecondaryGrowthModel.productsOfCorkCambium().second}.")
            }
            Text("Model limitation: this is a labelled teaching schematic, not a microscope image or a scale drawing. It omits some tissues, including cortex and primary phloem, which may be displaced or crushed as the stem expands. Tissue arrangement and the extent of secondary growth vary with species and organ age; some tissues may be compressed or absent in a particular specimen.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
