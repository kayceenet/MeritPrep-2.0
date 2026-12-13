package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun PhotosynthesisFlowCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Photosynthesis: inputs and products", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Plants use light energy to make glucose from carbon dioxide and water.")
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FlowLabel("Carbon dioxide", "CO₂", MaterialTheme.colorScheme.tertiaryContainer)
                FlowLabel("Water", "H₂O", MaterialTheme.colorScheme.tertiaryContainer)
                FlowLabel("Light", "Energy", MaterialTheme.colorScheme.tertiaryContainer)
            }
            Text("↓  Light energy is absorbed by chlorophyll in chloroplasts", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                Text("PHOTOSYNTHESIS", Modifier.fillMaxWidth().padding(14.dp), fontWeight = FontWeight.Bold)
            }
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FlowLabel("Glucose", "C₆H₁₂O₆", MaterialTheme.colorScheme.secondaryContainer)
                FlowLabel("Oxygen", "O₂", MaterialTheme.colorScheme.secondaryContainer)
            }
            Text("Word equation: carbon dioxide + water → glucose + oxygen", fontWeight = FontWeight.SemiBold)
            Text("The balanced chemical equation is 6CO₂ + 6H₂O → C₆H₁₂O₆ + 6O₂. Light energy is required; chlorophyll absorbs the light.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun FoodChainDiagramCard() {
    val chain = listOf("Grass" to "Producer", "Grasshopper" to "Primary consumer", "Frog" to "Secondary consumer", "Snake" to "Tertiary consumer")
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("A simple food chain", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                chain.forEachIndexed { index, pair ->
                    Surface(color = if (index == 0) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                        Column(Modifier.padding(10.dp)) {
                            Text(pair.first, fontWeight = FontWeight.Bold)
                            Text(pair.second, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    if (index < chain.lastIndex) Text("→", style = MaterialTheme.typography.titleLarge)
                }
            }
            Text("The arrows point from the organism being eaten to the organism that receives the food energy.")
            Text("Energy becomes less available at higher trophic levels because organisms use energy in respiration and lose energy as heat, waste and uneaten material.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun PunnettSquareCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Monohybrid cross: Tt × Tt", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("T = tall (dominant); t = short (recessive). Each parent can produce T or t gametes.")
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    PunnettCell("Gametes", true)
                    PunnettCell("T", true)
                    PunnettCell("t", true)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    PunnettCell("T", true)
                    PunnettCell("TT", false)
                    PunnettCell("Tt", false)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    PunnettCell("t", true)
                    PunnettCell("Tt", false)
                    PunnettCell("tt", false)
                }
            }
            Text("Genotype ratio: 1 TT : 2 Tt : 1 tt")
            Text("Phenotype ratio: 3 tall : 1 short, assuming complete dominance.", fontWeight = FontWeight.SemiBold)
            Text("These are expected probabilities across many offspring, not a guarantee for a small number of offspring.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun DoubleCirculationCard() {
    val route = listOf(
        "Body tissues",
        "Venae cavae",
        "Right atrium",
        "Right ventricle",
        "Pulmonary artery",
        "Lungs",
        "Pulmonary veins",
        "Left atrium",
        "Left ventricle",
        "Aorta",
        "Body tissues"
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Double circulation in mammals", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Follow the route of blood through the pulmonary and systemic circuits.")
            route.forEachIndexed { index, label ->
                Surface(
                    color = when {
                        label.contains("Right") || label.contains("Venae") || label == "Pulmonary artery" -> MaterialTheme.colorScheme.tertiaryContainer
                        label.contains("Left") || label == "Aorta" || label == "Pulmonary veins" -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(label, Modifier.fillMaxWidth().padding(9.dp), fontWeight = FontWeight.SemiBold)
                }
                if (index < route.lastIndex) Text("↓", Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold)
            }
            Text("Teal marks deoxygenated blood; red marks oxygenated blood.", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
            Text("The pulmonary circuit carries blood between the heart and lungs. The systemic circuit carries blood between the heart and the rest of the body.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun FlowLabel(title: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Surface(color = color, shape = MaterialTheme.shapes.medium) {
        Column(Modifier.padding(horizontal = 12.dp, vertical = 9.dp)) {
            Text(title, style = MaterialTheme.typography.labelMedium)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun PunnettCell(value: String, header: Boolean) {
    Surface(
        modifier = Modifier.width(100.dp),
        color = if (header) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceVariant,
        shape = MaterialTheme.shapes.small
    ) {
        Box(Modifier.padding(vertical = 12.dp), contentAlignment = androidx.compose.ui.Alignment.Center) {
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}


@Composable
fun PlantTransportCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Transport in plants", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Water and mineral ions mainly travel in xylem. Sugars and other organic solutes move through phloem by translocation.")
            Text("Water pathway", fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FlowLabel("Soil", "Water", MaterialTheme.colorScheme.tertiaryContainer)
                Text("→", fontWeight = FontWeight.Bold)
                FlowLabel("Root hair", "Absorption", MaterialTheme.colorScheme.surfaceVariant)
                Text("→", fontWeight = FontWeight.Bold)
                FlowLabel("Xylem", "Water + ions", MaterialTheme.colorScheme.secondaryContainer)
                Text("→", fontWeight = FontWeight.Bold)
                FlowLabel("Leaf", "Transpiration", MaterialTheme.colorScheme.tertiaryContainer)
            }
            Text("Food pathway", fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FlowLabel("Mature leaf", "Source", MaterialTheme.colorScheme.tertiaryContainer)
                Text("⇄", fontWeight = FontWeight.Bold)
                FlowLabel("Phloem", "Translocation", MaterialTheme.colorScheme.secondaryContainer)
                Text("⇄", fontWeight = FontWeight.Bold)
                FlowLabel("Root / fruit", "Sink", MaterialTheme.colorScheme.surfaceVariant)
            }
            Text("Xylem transport is mainly upward from roots. Phloem moves solutes from sources to sinks; movement can occur in different directions in different sieve tubes.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun NephronFlowCard() {
    val stages = listOf(
        "Glomerulus and Bowman's capsule" to "Pressure-driven ultrafiltration moves water and small dissolved substances into the filtrate. Blood cells and most large plasma proteins remain in the blood.",
        "Proximal convoluted tubule" to "Selective reabsorption returns all glucose in a healthy kidney, amino acids, much of the water and many useful ions to the blood.",
        "Loop of Henle" to "The loop helps establish a concentration gradient in the kidney medulla, supporting the production of concentrated urine.",
        "Distal convoluted tubule" to "Further selective reabsorption and secretion help regulate salts, pH and the composition of the filtrate.",
        "Collecting duct" to "Water reabsorption is adjusted partly by antidiuretic hormone (ADH). The remaining fluid passes towards the renal pelvis as urine."
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("A simplified nephron pathway", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Follow the filtrate from the blood filtration step to the collecting duct.")
            stages.forEachIndexed { index, stage ->
                Surface(
                    color = if (index == 0 || index == stages.lastIndex) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(Modifier.fillMaxWidth().padding(11.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${index + 1}. ${stage.first}", fontWeight = FontWeight.SemiBold)
                        Text(stage.second, style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (index < stages.lastIndex) Text("↓", Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold)
            }
            Text("The nephron diagram is simplified. Real kidney function also depends on blood flow, hormones and exchange between tubules and surrounding capillaries.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun FlowerReproductionCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Sexual reproduction in a flowering plant", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Pollination and fertilisation are different events. Pollination transfers pollen from anther to stigma; fertilisation is the fusion of gamete nuclei inside the ovule.")

            val route = listOf(
                "1. Pollination" to "A pollen grain is transferred from an anther to a compatible stigma.",
                "2. Pollen tube growth" to "The pollen grain germinates. A pollen tube grows down through the style towards an ovule in the ovary.",
                "3. Two male gametes" to "The pollen tube carries two male gametes into the embryo sac of the ovule.",
                "4. First fusion" to "One male gamete fuses with the egg cell to form a diploid zygote (2n), which develops into the embryo.",
                "5. Second fusion" to "The other male gamete fuses with the two polar nuclei (usually treated as a single diploid secondary nucleus, 2n) to form a triploid primary endosperm nucleus (3n). The endosperm nourishes the developing embryo."
            )
            route.forEachIndexed { index, step ->
                Surface(
                    color = if (index == 3 || index == 4) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(Modifier.fillMaxWidth().padding(11.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(step.first, fontWeight = FontWeight.Bold)
                        Text(step.second, style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (index < route.lastIndex) Text("↓", Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold)
            }

            Text("What develops after fertilisation?", fontWeight = FontWeight.Bold)
            Text("The ovule develops into a seed. Its integuments form the seed coat. The ovary usually develops into a fruit. The zygote forms the embryo, while the endosperm provides nourishment.")
            Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = MaterialTheme.shapes.medium) {
                Text(
                    "EXAM CHECK: Double fertilisation means two fusion events occur in the same embryo sac: male gamete + egg (2n zygote), and male gamete + two polar nuclei (usually 3n endosperm nucleus).",
                    Modifier.fillMaxWidth().padding(12.dp),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun NaturalSelectionCard() {
    val stages = listOf(
        "Variation" to "Individuals in a population differ. Some differences are inherited.",
        "Selection pressure" to "A factor such as predation, disease or limited food affects survival or reproduction.",
        "Differential reproduction" to "Individuals with advantageous inherited traits may leave more offspring in that environment.",
        "Population change" to "Over generations, the associated inherited traits can become more common."
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Natural selection over generations", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            stages.forEachIndexed { index, stage ->
                Surface(color = if (index == stages.lastIndex) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant, shape = MaterialTheme.shapes.medium) {
                    Column(Modifier.fillMaxWidth().padding(11.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text("${index + 1}. ${stage.first}", fontWeight = FontWeight.SemiBold)
                        Text(stage.second, style = MaterialTheme.typography.bodySmall)
                    }
                }
                if (index < stages.lastIndex) Text("↓", Modifier.padding(start = 12.dp), fontWeight = FontWeight.Bold)
            }
            Text("Natural selection does not occur because organisms decide to change. Populations evolve as inherited variants contribute differently to later generations.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
fun RespirationComparisonCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Cellular respiration: with and without oxygen", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Respiration is a set of chemical reactions inside cells that transfers energy from glucose into ATP. It is not the same as breathing or simply taking in oxygen.")

            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("AEROBIC RESPIRATION", fontWeight = FontWeight.Bold)
                    Text("Glucose + oxygen → carbon dioxide + water + energy")
                    Text("Most stages occur in mitochondria; glycolysis begins in the cytoplasm.", style = MaterialTheme.typography.bodySmall)
                    Text("It releases much more energy per glucose molecule than the anaerobic pathways described below.", style = MaterialTheme.typography.bodySmall)
                }
            }

            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("ANAEROBIC PATHWAY IN HUMAN MUSCLE", fontWeight = FontWeight.Bold)
                    Text("Glucose → lactate + a small amount of energy")
                    Text("It occurs in the cytoplasm and can help supply ATP when oxygen delivery cannot meet demand.", style = MaterialTheme.typography.bodySmall)
                }
            }

            Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text("ALCOHOLIC FERMENTATION IN YEAST", fontWeight = FontWeight.Bold)
                    Text("Glucose → ethanol + carbon dioxide + a small amount of energy")
                    Text("Yeast uses this pathway when oxygen is unavailable or limited.", style = MaterialTheme.typography.bodySmall)
                }
            }

            Text("Remember", fontWeight = FontWeight.Bold)
            Text("Breathing moves air into and out of the lungs. Gas exchange moves oxygen and carbon dioxide across a respiratory surface. Cellular respiration is the chemical process in cells that transfers energy to ATP.")
        }
    }
}


@Composable
fun BiologyPopulationSamplingCard() {
    var countsText by remember { mutableStateOf("4, 6, 5, 7, 3") }
    var quadratAreaText by remember { mutableStateOf("1") }
    var habitatAreaText by remember { mutableStateOf("100") }
    var occupiedCoverCellsText by remember { mutableStateOf("28") }
    var totalCoverCellsText by remember { mutableStateOf("100") }

    val counts = countsText.split(",").map { it.trim().toIntOrNull() }
    val quadratArea = quadratAreaText.toDoubleOrNull()
    val habitatArea = habitatAreaText.toDoubleOrNull()
    val occupiedCoverCells = occupiedCoverCellsText.toIntOrNull()
    val totalCoverCells = totalCoverCellsText.toIntOrNull()
    val percentageCover = if (occupiedCoverCells != null && totalCoverCells != null) {
        estimatePercentageCover(occupiedCoverCells, totalCoverCells)
    } else null
    val validCounts = counts.isNotEmpty() && counts.all { it != null && it >= 0 }
    val samplingSummary = if (validCounts && quadratArea != null) {
        runCatching {
            QuadratSamplingAnalysis.summarise(counts.filterNotNull(), quadratArea)
        }.getOrNull()
    } else null
    val estimate = if (validCounts && quadratArea != null && habitatArea != null) {
        estimatePopulationFromQuadrats(counts.filterNotNull(), quadratArea, habitatArea)
    } else null

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Estimate a population using quadrats", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("A quadrat is a frame used to sample organisms in a defined area. Place it randomly at several locations, count the organisms inside each frame, then use the mean density to estimate the population in the whole habitat.")
            OutlinedTextField(
                value = countsText,
                onValueChange = { countsText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Counts in each quadrat (comma-separated)") },
                supportingText = { Text("Example: 4, 6, 5, 7, 3") },
                singleLine = true
            )
            OutlinedTextField(
                value = quadratAreaText,
                onValueChange = { quadratAreaText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Area of one quadrat (m²)") },
                singleLine = true
            )
            OutlinedTextField(
                value = habitatAreaText,
                onValueChange = { habitatAreaText = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Total habitat area (m²)") },
                singleLine = true
            )
            Text("Estimate percentage cover with a grid", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("Use the same rule for every grid cell. For example, count a cell when the vertical projection of the plant covers the centre of that cell.")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = occupiedCoverCellsText,
                    onValueChange = { occupiedCoverCellsText = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Occupied cells") },
                    singleLine = true
                )
                OutlinedTextField(
                    value = totalCoverCellsText,
                    onValueChange = { totalCoverCellsText = it },
                    modifier = Modifier.weight(1f),
                    label = { Text("Total grid cells") },
                    singleLine = true
                )
            }
            if (percentageCover != null) {
                Text("Estimated percentage cover: ${"%.1f".format(java.util.Locale.UK, percentageCover)}%")
                Text("Percentage cover = (occupied cells ÷ total grid cells) × 100.", style = MaterialTheme.typography.bodySmall)
            } else {
                Text("Enter whole-number cells, with total cells greater than zero and occupied cells between zero and the total.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            if (estimate != null) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("ESTIMATED POPULATION", fontWeight = FontWeight.Bold)
                        Text("${"%.1f".format(java.util.Locale.UK, estimate.estimatedPopulation)} organisms", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("Total counted: ${estimate.totalCount} in ${estimate.quadratCount} quadrats")
                        Text("Mean per quadrat: ${"%.2f".format(java.util.Locale.UK, estimate.meanPerQuadrat)}")
                        Text("Estimated density: ${"%.2f".format(java.util.Locale.UK, estimate.densityPerM2)} organisms/m²")
                        Text("Sampled area: ${"%.2f".format(java.util.Locale.UK, estimate.sampledAreaM2)} m²")
                        if (samplingSummary != null) {
                            Text("Frequency: ${"%.1f".format(java.util.Locale.UK, samplingSummary.frequencyPercent)}% (${samplingSummary.occupiedQuadrats} of ${samplingSummary.quadratsSampled} quadrats occupied)")
                        }
                    }
                }
                Text("Follow the calculation", fontWeight = FontWeight.Bold)
                Text("1. Add the sample counts: ${counts.filterNotNull().joinToString(" + ")} = ${estimate.totalCount} organisms.")
                Text("2. Find the sampled area: ${estimate.quadratCount} quadrats × ${"%.2f".format(java.util.Locale.UK, quadratArea)} m² = ${"%.2f".format(java.util.Locale.UK, estimate.sampledAreaM2)} m².")
                Text("3. Find the mean density: ${estimate.totalCount} ÷ ${"%.2f".format(java.util.Locale.UK, estimate.sampledAreaM2)} = ${"%.2f".format(java.util.Locale.UK, estimate.densityPerM2)} organisms/m².")
                Text("4. Estimate the habitat population: ${"%.2f".format(java.util.Locale.UK, estimate.densityPerM2)} × ${"%.2f".format(java.util.Locale.UK, estimate.habitatAreaM2)} = ${"%.1f".format(java.util.Locale.UK, estimate.estimatedPopulation)} organisms.")
                Text("Formula: estimated population = (total organisms counted ÷ total sampled area) × habitat area.", fontWeight = FontWeight.SemiBold)
                Text("Frequency = (number of quadrats containing the species ÷ total quadrats sampled) × 100. Density measures individuals per unit area; frequency measures how widely the species occurs among samples. A quadrat with zero individuals remains in the frequency denominator and sampled-area total.", style = MaterialTheme.typography.bodySmall)
            } else {
                Text("Enter whole-number counts of zero or more, and positive area values. Separate each quadrat count with a comma. The combined quadrat area must not exceed the habitat area.", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
            Text("Sampling quality matters: use quadrats of equal known area, place them randomly or with a clearly described unbiased sampling plan, and sample enough locations to represent the habitat. Record the organism and sampling conditions. This method is unsuitable for organisms that move rapidly in and out of the area. The result is an estimate, not an exact census.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


internal data class EcologicalSuccessionStage(
    val name: String,
    val description: String,
    val ecologicalChange: String
)

internal val primarySuccessionStages = listOf(
    EcologicalSuccessionStage(
        "Bare substrate",
        "Newly exposed rock, lava or another surface with no developed soil.",
        "There is little or no soil, so most larger plants cannot establish immediately."
    ),
    EcologicalSuccessionStage(
        "Pioneer colonisation",
        "Hardy pioneer organisms such as lichens, algae and microbes colonise suitable surfaces.",
        "Organisms weather the substrate; dead organic material begins to accumulate."
    ),
    EcologicalSuccessionStage(
        "Early soil formation",
        "Weathered mineral particles mix with organic matter; thin soil pockets develop.",
        "Water and nutrients become more available, allowing mosses and small plants to establish."
    ),
    EcologicalSuccessionStage(
        "Herb and grass community",
        "Grasses and herbs establish where soil depth and moisture permit.",
        "Roots add organic matter and help stabilise the developing soil."
    ),
    EcologicalSuccessionStage(
        "Shrub community",
        "Shrubs and young woody plants become established.",
        "Shade, litter and competition alter light, moisture and habitat conditions."
    ),
    EcologicalSuccessionStage(
        "Developed woodland or local mature community",
        "Trees and other long-lived species may become prominent where the climate and substrate support them.",
        "The community may approach a locally characteristic, relatively stable composition, but it remains subject to change."
    )
)

internal val secondarySuccessionStages = listOf(
    EcologicalSuccessionStage(
        "Disturbed habitat with soil remaining",
        "Fire, cultivation, flooding or another disturbance removes much vegetation while soil remains.",
        "Stored nutrients, soil organisms, seeds, roots or nearby seed sources may survive."
    ),
    EcologicalSuccessionStage(
        "Rapid colonisation",
        "Annual herbs, grasses and other fast-colonising plants establish.",
        "Existing soil and surviving propagules often allow recovery to begin sooner than on bare rock."
    ),
    EcologicalSuccessionStage(
        "Perennial grass and herb community",
        "Longer-lived grasses and herbs increase where conditions permit.",
        "Vegetation cover and root systems increase; competition changes as plants grow."
    ),
    EcologicalSuccessionStage(
        "Shrub community",
        "Shrubs and young woody plants become established.",
        "Shade and litter modify the microclimate and soil surface."
    ),
    EcologicalSuccessionStage(
        "Young woodland or later community",
        "Trees and other later colonisers may increase.",
        "Species composition changes as competition, disturbance and environmental conditions act."
    ),
    EcologicalSuccessionStage(
        "Developed local community",
        "The habitat may approach a locally characteristic mature community.",
        "This is not a guaranteed permanent endpoint; fire, grazing, climate and human activity can redirect succession."
    )
)

@Composable
fun EcologicalSuccessionCard() {
    var primarySelected by remember { mutableStateOf(true) }
    var primaryIndex by remember { mutableStateOf(0) }
    var secondaryIndex by remember { mutableStateOf(0) }
    val stages = if (primarySelected) primarySuccessionStages else secondarySuccessionStages
    val index = if (primarySelected) primaryIndex else secondaryIndex
    val stage = stages[index]

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Explore ecological succession", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Advance through the stages to see how a plant community changes. The sequence is a teaching model: real communities may skip, repeat or follow different pathways depending on climate, soil, disturbance and available species.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = primarySelected,
                    onClick = { primarySelected = true },
                    label = { Text("Primary") }
                )
                FilterChip(
                    selected = !primarySelected,
                    onClick = { primarySelected = false },
                    label = { Text("Secondary") }
                )
            }
            Text(
                if (primarySelected) "PRIMARY SUCCESSION • begins without developed soil"
                else "SECONDARY SUCCESSION • soil remains after disturbance",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                stages.forEachIndexed { stageIndex, _ ->
                    Surface(
                        modifier = Modifier.weight(1f).height(9.dp),
                        color = if (stageIndex <= index) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {}
                }
            }
            Text("Stage ${index + 1} of ${stages.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stage.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(stage.description)
                    Text("What changes:", fontWeight = FontWeight.SemiBold)
                    Text(stage.ecologicalChange)
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(
                    onClick = {
                        if (primarySelected) primaryIndex = (primaryIndex - 1).coerceAtLeast(0)
                        else secondaryIndex = (secondaryIndex - 1).coerceAtLeast(0)
                    },
                    enabled = index > 0,
                    modifier = Modifier.weight(1f)
                ) { Text("Previous") }
                Button(
                    onClick = {
                        if (primarySelected) primaryIndex = (primaryIndex + 1).coerceAtMost(stages.lastIndex)
                        else secondaryIndex = (secondaryIndex + 1).coerceAtMost(stages.lastIndex)
                    },
                    enabled = index < stages.lastIndex,
                    modifier = Modifier.weight(1f)
                ) { Text(if (index == stages.lastIndex) "End of model" else "Next stage") }
            }
            OutlinedButton(
                onClick = {
                    if (primarySelected) primaryIndex = 0 else secondaryIndex = 0
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Restart this sequence") }
            Text("Compare the starting conditions", fontWeight = FontWeight.Bold)
            Text("Primary succession starts where developed soil is absent, so soil formation is an early limiting process. Secondary succession starts after disturbance where soil remains; surviving seeds, roots, nutrients and soil organisms can speed recolonisation.")
            Text("A climax community is a traditional term for a relatively stable community under prevailing conditions. It does not mean that succession stops forever or that every habitat must end in forest.")
        }
    }
}

@Composable
fun AdaptationTypesCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Adaptations: structure, function and behaviour", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("An adaptation is an inherited feature that can improve survival or reproductive success in a particular environment. Adaptations occur in populations over generations.")

            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("STRUCTURAL (BODY FORM)", fontWeight = FontWeight.Bold)
                    Text("A physical feature of an organism.")
                    Text("Examples: a cactus has leaves reduced to spines and a waxy surface that help limit water loss; mangroves may have specialised roots that aid support or gas exchange in waterlogged soils.")
                }
            }
            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("PHYSIOLOGICAL (INTERNAL FUNCTION)", fontWeight = FontWeight.Bold)
                    Text("A process inside the organism.")
                    Text("Examples: some desert animals conserve water by producing concentrated urine; some mangroves regulate salt uptake or remove excess salt.")
                }
            }
            Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("BEHAVIOURAL (WAY OF ACTING)", fontWeight = FontWeight.Bold)
                    Text("A pattern of activity that can reduce risk or improve access to resources.")
                    Text("Examples: some desert animals are active at night to avoid the hottest part of the day; some birds migrate when food or climate conditions change.")
                }
            }

            Text("Do not confuse adaptation with acclimatisation", fontWeight = FontWeight.Bold)
            Text("Adaptation is an inherited population-level feature shaped over generations. Acclimatisation is an adjustment made by an individual during its lifetime and is usually reversible; it does not, by itself, change the genes passed to offspring.")
        }
    }
}


@Composable
fun SoilWaterInvestigationCard() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Practical: compare water movement through soils", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Soil texture affects pore spaces, drainage and water retention. Sandy soil usually drains quickly; clayey soil usually drains slowly and retains more water; loamy soil often provides a useful balance for plant growth.")

            Text("A fair-test method", fontWeight = FontWeight.Bold)
            val steps = listOf(
                "Label three identical funnels: sand, clay-rich soil and loam.",
                "Place the same type and size of filter paper in each funnel.",
                "Measure the same dry mass of each soil sample, for example 50 g.",
                "Pour the same measured volume of water into each sample at the same rate.",
                "Collect the drained water for the same fixed time, then measure its volume.",
                "Repeat the test and calculate the mean drainage volume for each soil."
            )
            steps.forEachIndexed { index, step ->
                Text("${index + 1}. $step", style = MaterialTheme.typography.bodyMedium)
            }

            Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Variables", fontWeight = FontWeight.Bold)
                    Text("Independent: soil type.")
                    Text("Dependent: volume of water drained in the fixed time.")
                    Text("Controlled: dry soil mass, funnel, filter paper, water volume, pouring rate and drainage time.")
                }
            }

            Text("Interpreting results", fontWeight = FontWeight.Bold)
            Text("More water collected in the same time indicates faster drainage under the test conditions. Water retained can be estimated as water added minus water collected, but this is an approximation because some water may remain on the apparatus or be lost during handling.")
            Text("Do not claim that one soil is always best for every crop. Plant suitability also depends on nutrients, pH, structure, climate and the crop's water needs.")
            Text("Safety: do not taste or directly inhale soil. Wash hands after handling samples and follow laboratory or field hygiene procedures.")
        }
    }
}
