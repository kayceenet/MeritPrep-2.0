package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.max

internal object WaecBiologyActivityRoutes {
    val supportedTopicIds = setOf(
        "bio-cell", "bio-classification", "bio-nutrition", "bio-plant-anatomy",
        "bio-reproduction", "bio-growth", "bio-interactions", "bio-ecology-factors", "bio-habitats",
        "bio-populations", "bio-environment", "bio-variation", "bio-adaptation",
        "bio-soil", "bio-excretion", "bio-support", "bio-coordination", "bio-biomes", "bio-biotechnology", "bio-heredity"
    )
    val reproductionPracticalActivityIds = setOf(
        "conjugation-observation", "mammalian-reproductive-organs", "flower-pollination",
        "pollen-tube-growth", "vertebrate-reproduction", "embryo-development", "fruit-dispersal"
    )
}

@Composable
fun WaecBiologyNigeriaSupplementalActivity(topicId: String) {
    if (topicId !in WaecBiologyActivityRoutes.supportedTopicIds) return
    when (topicId) {
        "bio-cell" -> {
            WaecCellIrritabilityActivity()
            WaecBiologicalDrawingActivity()
        }
        "bio-excretion" -> WaecExcretoryHealthActivity()
        "bio-support" -> WaecSupportMovementPractical()
        "bio-coordination" -> WaecSenseOrgansActivity()
        "bio-classification" -> WaecDichotomousKeyActivity()
        "bio-nutrition" -> {
            WaecFeedingModesActivity()
            WaecFoodTestActivity()
            WaecNitrogenCycleActivity()
        }
        "bio-plant-anatomy" -> WaecPlantTissueActivity()
        "bio-growth" -> if ("waec-seed-germination-practical" in GrowthLessonActivityPlacement.virtualLabActivityIds) WaecSeedGerminationActivity()
        "bio-reproduction" -> {
            if ("conjugation-observation" in WaecBiologyActivityRoutes.reproductionPracticalActivityIds) WaecConjugationObservationActivity()
            WaecReproductionExtensionActivity()
            WaecBiologySpecimenAssessmentActivity()
            Waec2023ReproductionSpecimenPracticeActivity()
            WaecCourtshipAndHouseflyObservationActivity()
            WaecDevelopingAnimalAdaptationsActivity()
            WaecAnimalReproductionComparisonActivity()
            WaecMammalianReproductionSpecimenActivity()
            WaecFlowerPollinationAdaptationActivity()
            WaecPollenTubePathVirtualLab()
            WaecEmbryoDevelopmentPracticalActivity()
            WaecFruitClassificationAndDispersalActivity()
        }
        "bio-interactions" -> {
            WaecEnergyFlowActivity()
            WaecNutrientCycleActivity()
        }
        "bio-ecology-factors" -> WaecToleranceRangeActivity()
        "bio-habitats" -> WaecHabitatAdaptationActivity()
        "bio-biomes" -> WaecBiomeComparisonActivity()
        "bio-biotechnology" -> WaecBiotechnologyActivity()
        "bio-heredity" -> WaecHereditySupplementalActivity()
        "bio-populations" -> WaecPopulationSamplingActivity()
        "bio-environment" -> WaecMicroorganismsHealthActivity()
        "bio-variation" -> WaecVariationApplicationsActivity()
        "bio-adaptation" -> WaecAdaptationExtensionActivity()
        "bio-soil" -> {
            WaecAgricultureEcologyActivity()
            WaecSoilPracticalActivity()
        }
    }
}

@Composable
private fun WaecCellIrritabilityActivity() {
    var example by remember { mutableStateOf("Euglena moving towards light") }
    val result = when (example) {
        "Euglena moving towards light" -> "Positive phototaxis: the whole motile organism moves towards a light stimulus."
        "Earthworm moving away from light" -> "Negative phototaxis: directional movement is away from the light stimulus."
        "Root growing towards water" -> "Positive hydrotropism: a plant organ grows directionally in response to water."
        "Mimosa leaves folding after touch" -> "Thigmonastic response: a non-directional movement response to touch."
        else -> "Positive geotropism: the root grows in the direction of gravity."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: cell theory and irritability", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Irritability is the ability to detect and respond to a stimulus. Select an example and classify the response.")
            listOf("Euglena moving towards light", "Earthworm moving away from light", "Root growing towards water", "Mimosa leaves folding after touch", "Root growing downwards").forEach {
                FilterChip(example == it, { example = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(result)
            Text("Cell theory reminder: organisms are made of cells; the cell is the basic structural and functional unit; new cells arise from pre-existing cells. A response may occur at cell, tissue, organ or organism level.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecFeedingModesActivity() {
    var mode by remember { mutableStateOf("Chemosynthetic") }
    val detail = when (mode) {
        "Chemosynthetic" -> "Certain bacteria obtain energy by oxidising inorganic substances and use that energy to fix carbon dioxide. Light is not the energy source."
        "Carnivorous plant" -> "Sundew and bladderwort trap small animals, usually to supplement mineral nutrients such as nitrogen; they still photosynthesise."
        "Filter feeding" -> "Water is passed across a filtering structure that retains suspended food particles, as in some aquatic animals."
        "Fluid feeding" -> "Liquid food is taken using specialised mouthparts, as in mosquitoes and butterflies."
        "Parasitic" -> "A parasite obtains nutrients from a host and may harm it; tapeworm is a standard example."
        else -> "Saprophytes obtain nutrients from dead organic matter by extracellular digestion and absorption; Rhizopus is a standard example."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: specialised feeding modes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Chemosynthetic", "Carnivorous plant", "Filter feeding", "Fluid feeding", "Parasitic", "Saprophytic").forEach {
                FilterChip(mode == it, { mode = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("Do not confuse carnivorous plants with heterotrophic animals: carnivorous plants retain chlorophyll and make sugars by photosynthesis.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecReproductionExtensionActivity() {
    var stage by remember { mutableIntStateOf(0) }
    var behaviour by remember { mutableStateOf("Display") }
    var insect by remember { mutableStateOf("Butterfly") }
    var insectStage by remember { mutableIntStateOf(0) }
    val metamorphosis = waecInsectMetamorphosisProfiles().first { it.insect == insect }
    val stages = listOf("Egg", "Larva (maggot)", "Pupa", "Adult")
    val explanation = when (stage) {
        0 -> "The egg is laid by the adult female. Development proceeds within the egg before hatching."
        1 -> "The larva feeds and grows through moults. It is the main feeding and growth stage."
        2 -> "The pupa is a non-feeding transformation stage in complete metamorphosis."
        else -> "The adult emerges, disperses and reproduces. The cycle begins again when eggs are laid."
    }
    val courtship = when (behaviour) {
        "Pairing" -> "A male and female come together before mating. Pair bonds may be temporary or persist through breeding or parental care, depending on the species."
        "Display" -> "A male peacock spreads its conspicuous tail feathers and performs courtship movements; displays can signal condition and attract a mate."
        "Territoriality" -> "An animal, such as a male lizard, defends a breeding territory or resource. The territory may provide access to mates, nesting sites or food."
        else -> "Seasonal migration brings animals to breeding areas. Herrings move towards spawning grounds; eels migrate between feeding waters and oceanic spawning areas; many birds migrate to seasonal breeding sites."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: housefly life history and courtship", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Housefly and butterfly undergo complete metamorphosis: egg → larva → pupa → adult. Cockroaches undergo incomplete metamorphosis: egg → nymph → adult, with no pupal stage.")

            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                stages.forEachIndexed { index, name -> FilterChip(stage == index, { stage = index }, { Text(name) }) }
            }
            Text(stages[stage], style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(explanation)
            HorizontalDivider()
            Text("Compare butterfly and cockroach metamorphosis", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(insect == "Butterfly", { insect = "Butterfly"; insectStage = 0 }, { Text("Butterfly") })
                FilterChip(insect == "Cockroach", { insect = "Cockroach"; insectStage = 0 }, { Text("Cockroach") })
            }
            Text(metamorphosis.type, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                metamorphosis.stages.forEachIndexed { index, item ->
                    FilterChip(insectStage == index, { insectStage = index }, { Text(item.first) })
                }
            }
            Text(metamorphosis.stages[insectStage].second)
            Text("Butterfly: egg → larva → pupa → adult. Cockroach: egg case → nymph → adult. The time from egg to adult varies with species and environmental conditions; record the observed period rather than assuming one fixed duration.", style = MaterialTheme.typography.bodySmall)
            Text("Courtship behaviour")
            listOf("Pairing", "Display", "Territoriality", "Seasonal migration").forEach {
                FilterChip(behaviour == it, { behaviour = it }, { Text(it) })
            }
            Text(courtship)
            Text("Embryo nourishment: yolk in fish, toad and bird eggs supplies food to the developing embryo. A bird's egg also has albumen, which supplies water and proteins and cushions the embryo. In most mammals, the placenta enables exchange of oxygen, nutrients and wastes between maternal and fetal blood without their blood normally mixing directly. The placenta is not a storage yolk.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecEnergyFlowActivity() {
    var producerEnergy by remember { mutableFloatStateOf(1000f) }
    val herbivore = producerEnergy * 0.1f
    val carnivore = herbivore * 0.1f
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: energy transformation in ecosystems", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Set energy captured by producers: " + producerEnergy.toInt() + " kJ")
            Slider(producerEnergy, { producerEnergy = it }, valueRange = 100f..10000f)
            Text("Illustrative energy passed to primary consumers: " + "%.1f".format(herbivore) + " kJ")
            Text("Illustrative energy passed to secondary consumers: " + "%.1f".format(carnivore) + " kJ")
            Text("Energy not transferred to the next trophic level is used in respiration and movement, lost as heat, or remains in uneaten/undigested material.")
            Text("The 10% transfer figure is a teaching approximation, not a universal biological constant. Real efficiencies vary by ecosystem, organisms and trophic level.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecToleranceRangeActivity() {
    var factor by remember { mutableFloatStateOf(50f) }
    val response = when {
        factor <= 20f || factor >= 80f -> 0f
        factor <= 50f -> (factor - 20f) / 30f * 100f
        else -> (80f - factor) / 30f * 100f
    }
    val zone = when {
        factor < 20f -> "Below the modelled minimum: the organism cannot maintain a viable population."
        factor > 80f -> "Above the modelled maximum: the condition exceeds the tolerance range."
        factor in 40f..60f -> "Near the optimum: the model predicts the highest performance."
        else -> "Within the tolerance range but away from the optimum: performance is reduced."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: ecological tolerance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Change one environmental factor (for example temperature or salinity): " + "%.0f".format(factor))
            Slider(factor, { factor = it }, valueRange = 0f..100f)
            Text("Relative performance index: " + "%.0f".format(response), style = MaterialTheme.typography.headlineSmall)
            Text(zone)
            Text("A tolerance curve has minimum and maximum limits and an optimum range. Different species have different tolerance ranges; this triangular model is illustrative only.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecHabitatAdaptationActivity() {
    var habitat by remember { mutableStateOf("Marine") }
    val detail = when (habitat) {
        "Marine" -> "High salinity and wave action are important conditions. Examples include salt regulation, streamlined bodies and attachment structures."
        "Estuarine" -> "Salinity changes with tides and freshwater input. Organisms tolerate fluctuating salinity."
        "Freshwater" -> "The surrounding water is dilute relative to body fluids in many animals; osmoregulation is essential."
        "Marsh" -> "Waterlogged soils may have low oxygen. Plants may show air spaces, shallow roots or specialised support."
        "Forest" -> "Light varies vertically. Climbing, shade tolerance, broad leaves and canopy structure influence distribution."
        "Grassland" -> "Seasonal drought, fire and grazing shape adaptations such as deep roots, narrow leaves and rapid regrowth."
        else -> "Water is scarce and evaporation is high. Water storage, reduced leaves, deep roots and nocturnal activity can reduce water loss."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: habitat distribution and adaptations", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Marine", "Estuarine", "Freshwater", "Marsh", "Forest", "Grassland", "Arid land").forEach {
                FilterChip(habitat == it, { habitat = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("Describe the habitat condition first, then link each adaptation to a survival function. Do not assume every species in a habitat has the same adaptation.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecPopulationSamplingActivity() {
    var countA by remember { mutableFloatStateOf(18f) }
    var countB by remember { mutableFloatStateOf(12f) }
    var area by remember { mutableFloatStateOf(2f) }
    var habitatArea by remember { mutableFloatStateOf(40f) }
    val densityA = countA / area.coerceAtLeast(0.1f)
    val densityB = countB / area.coerceAtLeast(0.1f)
    val estimatedA = densityA * habitatArea
    val estimatedB = densityB * habitatArea
    val dominant = if (densityA > densityB) "Species A" else if (densityB > densityA) "Species B" else "Neither; equal sampled density"
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: population size, dominance and density", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Species A counted: " + countA.toInt())
            Slider(countA, { countA = it }, valueRange = 0f..100f)
            Text("Species B counted: " + countB.toInt())
            Slider(countB, { countB = it }, valueRange = 0f..100f)
            Text("Sampled area: " + "%.1f".format(area) + " m²")
            Slider(area, { area = it }, valueRange = 0.5f..10f)
            Text("Total habitat area: " + "%.0f".format(habitatArea) + " m²")
            Slider(habitatArea, { habitatArea = it }, valueRange = 1f..200f)
            HorizontalDivider()
            Text("Species A density: " + "%.2f".format(densityA) + " m⁻²")
            Text("Species B density: " + "%.2f".format(densityB) + " m⁻²")
            Text("Estimated A population: " + "%.0f".format(estimatedA))
            Text("Estimated B population: " + "%.0f".format(estimatedB))
            Text("Dominant in the sample: " + dominant, style = MaterialTheme.typography.headlineSmall)
            Text("Density = count ÷ sampled area. Estimated population = mean density × habitat area. A representative sampling design and repeated quadrats are needed; clumped distributions and uneven sampling can bias estimates.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecMicroorganismsHealthActivity() {
    var context by remember { mutableStateOf("Food hygiene") }
    val detail = when (context) {
        "Food hygiene" -> "Prevent contamination through clean hands and utensils, safe storage temperatures, separation of raw and cooked foods and adequate cooking."
        "Water hygiene" -> "Protect sources from sewage and animal waste; use approved filtration/disinfection and safe storage. Clear water is not necessarily microbiologically safe."
        "Vector control" -> "Reduce breeding sites, use physical barriers and approved vector-control programmes. Control depends on the vector's life cycle and local ecology."
        "Microbial benefits" -> "Microorganisms decompose organic matter and are used in fermentation, medicine and industrial biotechnology."
        else -> "Pathogens may spread by contaminated food/water, droplets, direct contact or vectors. Prevention includes sanitation, vaccination where available and interrupting transmission."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: microorganisms, man and health", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Food hygiene", "Water hygiene", "Vector control", "Microbial benefits", "Disease transmission").forEach {
                FilterChip(context == it, { context = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("Microorganisms include bacteria, viruses, protozoa, algae and fungi. Not all microorganisms are harmful; distinguish pathogen, vector, reservoir and route of transmission.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecVariationApplicationsActivity() {
    var donor by remember { mutableStateOf("O") }
    var recipient by remember { mutableStateOf("A") }
    val compatible = when (donor) {
        "O" -> true
        "A" -> recipient == "A" || recipient == "AB"
        "B" -> recipient == "B" || recipient == "AB"
        else -> recipient == "AB"
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: applications of variation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Educational ABO red-cell compatibility model (Rh factor is not included).")
            Text("Donor group")
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                listOf("O", "A", "B", "AB").forEach { FilterChip(donor == it, { donor = it }, { Text(it) }) }
            }
            Text("Recipient group")
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                listOf("O", "A", "B", "AB").forEach { FilterChip(recipient == it, { recipient = it }, { Text(it) }) }
            }
            Text(if (compatible) "ABO red-cell compatibility: compatible in this simplified model." else "ABO red-cell compatibility: incompatible in this simplified model.", color = if (compatible) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
            Text("Blood-group evidence can exclude some proposed biological relationships but ABO type alone cannot establish paternity. Real transfusion requires full compatibility testing, including Rh and crossmatching.", style = MaterialTheme.typography.bodySmall)
            Text("Variation also supports identification through fingerprints and other inherited traits; evidence must be interpreted with appropriate limitations.")
        }
    }
}

@Composable
private fun WaecAdaptationExtensionActivity() {
    var feature by remember { mutableStateOf("Camouflage") }
    val detail = when (feature) {
        "Camouflage" -> "Colour or pattern reduces detection by predators or prey. Its effectiveness depends on background and behaviour."
        "Warning colouration" -> "Conspicuous colour can signal chemical defence or unpalatability, reducing attacks after predators learn the signal."
        "Mimicry" -> "A harmless organism resembles a harmful or unpalatable organism; the benefit depends on predator responses."
        "Feeding structures" -> "Beaks, legs and mouthparts differ in shape and function, matching the food type and feeding method."
        else -> "Competition occurs when organisms require the same limited resource. Intra-specific competition occurs within a species; inter-specific competition occurs between species."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: adaptation, competition and colouration", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Camouflage", "Warning colouration", "Mimicry", "Feeding structures", "Competition").forEach {
                FilterChip(feature == it, { feature = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("A sound explanation links an observable feature to a selective advantage in a particular environment. Avoid describing an adaptation as a deliberate change made because an organism needed it.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecAgricultureEcologyActivity() {
    var practice by remember { mutableStateOf("Crop rotation") }
    val detail = when (practice) {
        "Crop rotation" -> "Growing different crops in sequence can interrupt pest cycles and improve nutrient management, especially when legumes are included."
        "Mulching" -> "A soil cover reduces evaporation and erosion, moderates temperature and can suppress weeds."
        "Tillage" -> "Tillage can prepare a seedbed but excessive disturbance may increase erosion, compaction and loss of soil structure."
        "Fertiliser use" -> "Apply nutrients according to crop need and soil evidence. Excess nutrients can leach or run off and cause eutrophication."
        "Bush burning" -> "Burning may temporarily clear land but can destroy organisms, expose soil, reduce organic matter and increase erosion."
        else -> "Integrated pest management combines monitoring, cultural, biological and carefully selected chemical controls to reduce harm."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: agriculture and ecological management", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Crop rotation", "Mulching", "Tillage", "Fertiliser use", "Bush burning", "Pest control").forEach {
                FilterChip(practice == it, { practice = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("Evaluate agricultural practices by their effects on soil, water, biodiversity, crop yield and long-term ecosystem stability.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
private fun WaecBiologicalDrawingActivity() {
    var magnification by remember { mutableFloatStateOf(100f) }
    val actualSize = 0.1f
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: biological drawing and microscopy", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Assumed actual specimen dimension: " + actualSize + " mm")
            Text("Magnification: " + magnification.toInt() + "×")
            Slider(magnification, { magnification = it }, valueRange = 40f..400f)
            Text("Expected image dimension: " + "%.1f".format(actualSize * magnification) + " mm", style = MaterialTheme.typography.headlineSmall)
            Text("Magnification = image size ÷ actual size. Convert both measurements to the same unit before dividing.")
            Text("Drawing checklist: large and centred; clear single lines; no shading or sketching; accurate proportions; a concise title; straight label lines that do not cross; labels placed outside the drawing.")
            Text("For microscopy, begin with low power, focus carefully, use the fine adjustment at high power and record the objective/eyepiece magnification.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecFoodTestActivity() {
    var food by remember { mutableStateOf("Starch") }
    val observation = when (food) {
        "Starch" -> "Add iodine solution: yellow-brown changes to blue-black."
        "Reducing sugar" -> "Warm with Benedict's solution in a hot-water bath: blue may form a green/yellow/orange/brick-red precipitate."
        "Protein" -> "Add sodium hydroxide followed by a few drops of copper(II) sulfate (Biuret): violet/lilac colour."
        "Lipid" -> "Shake with ethanol, then add water: a milky-white emulsion forms."
        "Vitamin C" -> "Add sample to blue DCPIP: the dye is decolourised when sufficient vitamin C is present."
        else -> "For a non-reducing sugar, first hydrolyse with dilute acid, cool and neutralise, then carry out Benedict's test."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: food tests", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Starch", "Reducing sugar", "Protein", "Lipid", "Vitamin C", "Non-reducing sugar").forEach {
                FilterChip(food == it, { food = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(observation)
            Text("Use a separate clean sample for each test and record the actual colour change before making an inference. Ethanol is flammable; use a water bath for heating and follow teacher supervision.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecDichotomousKeyActivity() {
    var leaf by remember { mutableStateOf("Parallel venation") }
    var structure by remember { mutableStateOf("Simple leaf") }
    val identification = if (leaf == "Parallel venation") {
        if (structure == "Simple leaf") "Likely a monocot leaf such as maize or grass; confirm using other diagnostic characters."
        else "A compound leaf with parallel-veined leaflets is unusual; recheck the specimen and key choices."
    } else {
        if (structure == "Simple leaf") "Likely a dicot simple leaf such as mango; confirm margin, arrangement and other features."
        else "Likely a dicot compound leaf such as flamboyant; confirm leaflet arrangement and other characters."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: identification using a dichotomous key", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose observable features, not a guessed name.")
            listOf("Parallel venation", "Net-like venation").forEach {
                FilterChip(leaf == it, { leaf = it }, { Text(it) })
            }
            listOf("Simple leaf", "Compound leaf").forEach {
                FilterChip(structure == it, { structure = it }, { Text(it) })
            }
            Text(identification)
            Text("A dichotomous key uses paired, mutually exclusive statements. Each choice should be based on a visible character, and each step should lead to another pair or a taxon.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecPlantTissueActivity() {
    var organ by remember { mutableStateOf("Root") }
    val detail = when (organ) {
        "Root" -> "The root cross-section shows an outer epidermis, cortex and central vascular tissue. Xylem and phloem arrangement helps distinguish root types."
        "Stem" -> "The stem cross-section contains epidermis, cortex and vascular bundles. In many dicots, bundles form a ring; in many monocots, bundles are scattered."
        else -> "The leaf cross-section includes upper/lower epidermis, mesophyll and vascular bundles. Palisade mesophyll is commonly rich in chloroplasts."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: internal structure of flowering plants", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Root", "Stem", "Leaf").forEach {
                FilterChip(organ == it, { organ = it }, { Text(it) })
            }
            Text(detail)
            Text("When drawing a transverse section, orient the specimen correctly, draw only structures visible at the given magnification and label xylem, phloem and tissues only where they are actually present.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

internal data class WaecMetamorphosisProfile(
    val insect: String,
    val type: String,
    val stages: List<Pair<String, String>>
)

internal fun waecInsectMetamorphosisProfiles(): List<WaecMetamorphosisProfile> = listOf(
    WaecMetamorphosisProfile(
        "Butterfly",
        "Complete metamorphosis",
        listOf(
            "Egg" to "The embryo develops inside the egg before hatching.",
            "Larva (caterpillar)" to "The caterpillar feeds actively, grows and moults through larval instars.",
            "Pupa (chrysalis)" to "The pupa is a non-feeding stage in which larval tissues are reorganised as adult structures develop.",
            "Adult" to "The adult butterfly emerges, expands and hardens its wings, feeds and reproduces."
        )
    ),
    WaecMetamorphosisProfile(
        "Cockroach",
        "Incomplete metamorphosis",
        listOf(
            "Egg case (ootheca)" to "The female produces an ootheca containing eggs; embryos develop inside it.",
            "Nymph" to "The nymph resembles a small, wingless adult. It grows through successive moults; wings and reproductive maturity develop gradually.",
            "Adult" to "The adult has fully developed wings in winged species and functional reproductive organs. There is no pupal stage."
        )
    )
)

internal fun waecCourtshipObservationPrompts(): List<Pair<String, String>> = listOf(
    "Pairing" to "Observation: record the visible approach, recognition, following or association of a male and female before mating. State what you observed and avoid assuming mating occurred unless it was seen.",
    "Display" to "Observation: describe a courtship signal such as the peacock's tail display. Identify the displaying sex where known and explain how the signal may influence mate choice.",
    "Territoriality" to "Observation: record a lizard's defence of a defined area, including threat displays or chasing of rivals. Distinguish direct observation from the inference that the area provides access to mates or resources.",
    "Seasonal migration" to "Observation: describe movement to a breeding area, using herrings, eels or migratory birds as examples. State the evidence linking the movement to reproduction."
)

internal fun waecHouseflyLifeStages(): List<Pair<String, String>> = listOf(
    "Egg" to "The female deposits eggs, commonly in moist decaying organic matter. Embryonic development occurs before hatching.",
    "Larva (maggot)" to "The legless larva feeds actively, grows and moults through larval instars. It is the main feeding and growth stage.",
    "Pupa" to "The larva forms a puparium from its hardened final larval skin. Internal reorganisation produces the adult; the pupa is not a feeding stage.",
    "Adult" to "The winged adult emerges, disperses, feeds and reproduces. The female lays eggs and the life cycle repeats."
)

@Composable
private fun WaecCourtshipAndHouseflyObservationActivity() {
    var selectedBehaviour by remember { mutableStateOf("Pairing") }
    var selectedStage by remember { mutableStateOf("Larva (maggot)") }
    var observation by remember { mutableStateOf("") }
    var inference by remember { mutableStateOf("") }
    val behaviour = waecCourtshipObservationPrompts().first { it.first == selectedBehaviour }
    val stage = waecHouseflyLifeStages().first { it.first == selectedStage }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical record: courtship behaviour and housefly life history", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Use a safely prepared specimen, teacher-approved video or labelled sequence. Do not handle live houseflies or decaying material.")
            Text("Housefly complete metamorphosis", fontWeight = FontWeight.Bold)
            waecHouseflyLifeStages().forEach { item ->
                FilterChip(selectedStage == item.first, { selectedStage = item.first }, { Text(item.first) })
            }
            Text(stage.second)
            Text("Draw and label the four stages in sequence: egg → larva → pupa (puparium) → adult. Add arrows and a short note describing the change at each transition.")
            HorizontalDivider()
            Text("Courtship observation", fontWeight = FontWeight.Bold)
            waecCourtshipObservationPrompts().forEach { item ->
                FilterChip(selectedBehaviour == item.first, { selectedBehaviour = item.first }, { Text(item.first) })
            }
            Text(behaviour.second)
            OutlinedTextField(observation, { observation = it }, label = { Text("What did you actually observe?") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
            OutlinedTextField(inference, { inference = it }, label = { Text("What biological inference can you make?") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
            Text("Evidence quality: an observation describes visible evidence; an inference explains what it may mean. If you used a video or diagram rather than a live animal, state that source. Do not invent a field observation.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

internal data class PollenGerminationRecord(
    val solution: String,
    val concentration: String,
    val totalGrains: String = "",
    val germinatedGrains: String = ""
)

internal fun pollenGerminationPercentage(germinated: Int, total: Int): Double? {
    if (total <= 0 || germinated < 0 || germinated > total) return null
    return germinated.toDouble() * 100.0 / total.toDouble()
}

internal fun waecPollenTubeLabStages(): List<Pair<String, String>> = listOf(
    "Pollen deposition" to "Pollination has occurred when a pollen grain is transferred from anther to stigma. This transfer alone is not fertilisation.",
    "Pollen germination" to "If the pollen is compatible and the stigma is receptive, the pollen grain hydrates and germinates, producing a pollen tube.",
    "Tube growth" to "The pollen tube grows through the stigma and style towards the ovary. The male gametes travel within the tube.",
    "Ovule entry" to "The pollen tube reaches an ovule, commonly entering through the micropyle, and releases the male gametes into the embryo sac.",
    "Double fertilisation" to "One male gamete fuses with the egg to form a diploid zygote (2n). The other fuses with the two polar nuclei to form the triploid primary endosperm nucleus (3n)."
)

internal fun waecPollenTubeCanProgress(compatiblePollen: Boolean, receptiveStigma: Boolean): Boolean =
    compatiblePollen && receptiveStigma

internal fun waecPollenGerminationPracticalSteps(): List<String> = listOf(
    "Prepare and label sucrose solutions of different concentrations. Keep the pH, temperature and observation period controlled; include a suitable comparison such as a water-only preparation.",
    "Place the same volume of each solution on separate clean slides and add approximately equal amounts of fresh pollen from the same species, using one plant type for every slide.",
    "Apply a coverslip carefully and keep the preparations in a moist chamber so they do not dry out. Use the same incubation conditions for each slide.",
    "Observe at regular intervals under a microscope, beginning with low power and then using higher power to examine pollen tubes.",
    "Count a pollen grain as germinated only when a pollen tube has emerged. Count the total and germinated grains in several fields of view.",
    "Calculate percentage germination = (number of germinated pollen grains ÷ total pollen grains counted) × 100. Compare tube growth while keeping observation time constant.",
    "Draw a representative ungerminated grain and a germinated grain with its pollen tube. Add a title, clear label lines and magnification or a scale bar where known."
)

internal fun waecFlowerEmbryoDevelopmentStages(): List<Pair<String, String>> = listOf(
    "Zygote" to "The diploid zygote forms after fusion of a male gamete and the egg. It divides mitotically to begin embryo development.",
    "Proembryo" to "Early divisions form a multicellular proembryo. In a typical dicot, an apical cell lineage contributes to the embryo proper and a basal lineage contributes to the suspensor.",
    "Globular stage" to "The embryo becomes roughly spherical as cell division and differentiation continue.",
    "Heart-shaped stage" to "In many dicot embryos, the two cotyledon primordia become visible, giving the embryo a heart-like outline.",
    "Torpedo stage" to "The embryo elongates; cotyledons and the embryonic axis become more distinct.",
    "Mature embryo" to "A mature dicot embryo has two cotyledons, plumule, hypocotyl and radicle. Monocot embryos differ, commonly having one cotyledon called the scutellum."
)

@Composable
private fun WaecPollenTubePathVirtualLab() {
    var observations by remember {
        mutableStateOf(listOf(
            PollenGerminationRecord("A", "Enter concentration"),
            PollenGerminationRecord("B", "Enter concentration"),
            PollenGerminationRecord("C", "Enter concentration")
        ))
    }
    fun updateObservation(index: Int, update: (PollenGerminationRecord) -> PollenGerminationRecord) {
        observations = observations.toMutableList().also { it[index] = update(it[index]) }
    }
    var compatible by remember { mutableStateOf(true) }
    var receptive by remember { mutableStateOf(true) }
    var stageIndex by remember { mutableIntStateOf(0) }
    var revealed by remember { mutableStateOf(false) }
    var embryoStage by remember { mutableStateOf("Zygote") }
    val stages = waecPollenTubeLabStages()
    val canGrow = waecPollenTubeCanProgress(compatible, receptive)
    val stage = stages[stageIndex]
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Virtual lab: investigate pollen germination and tube growth", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Change the two biological conditions and advance the model. This is a qualitative teaching simulation, not measured growth-rate data; real compatibility and receptivity depend on plant species and developmental timing.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(compatible, { compatible = !compatible; stageIndex = 0 }, { Text("Compatible pollen") })
                FilterChip(receptive, { receptive = !receptive; stageIndex = 0 }, { Text("Receptive stigma") })
            }
            Text(
                if (canGrow) "Conditions permit the modelled pollen tube sequence."
                else "The model predicts no successful pollen-tube growth: check compatibility and stigma receptivity.",
                color = if (canGrow) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.SemiBold
            )
            Text("Stage ${stageIndex + 1} of ${stages.size}: ${stage.first}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(stage.second)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { stageIndex = (stageIndex - 1).coerceAtLeast(0); revealed = false }, enabled = stageIndex > 0) { Text("Previous") }
                Button(onClick = { if (canGrow) stageIndex = (stageIndex + 1).coerceAtMost(stages.lastIndex); revealed = false }, enabled = canGrow && stageIndex < stages.lastIndex) { Text("Advance process") }
                OutlinedButton(onClick = { stageIndex = 0; revealed = false }) { Text("Reset") }
            }
            HorizontalDivider()
            Text("Check your interpretation", fontWeight = FontWeight.Bold)
            Text("At which stage has pollination occurred?")
            OutlinedButton(onClick = { revealed = true }) { Text("Reveal answer") }
            if (revealed) Text("At Stage 1, pollen deposition: transfer from anther to stigma is pollination. Fertilisation occurs only later, when male gametes fuse with the egg and polar nuclei.", color = MaterialTheme.colorScheme.primary)
            HorizontalDivider()
            Text("Practical protocol: germinating pollen in sucrose solution", fontWeight = FontWeight.Bold)
            waecPollenGerminationPracticalSteps().forEachIndexed { index, step ->
                Text("${index + 1}. $step")
            }
            HorizontalDivider()
            Text("Record your microscope observations", fontWeight = FontWeight.Bold)
            Text("Enter the sucrose concentration and counts from each slide. Use the same pollen species and observation time for all solutions. These are your experimental results, not preset or simulated data.")
            observations.forEachIndexed { index, record ->
                Text("Solution ${record.solution}", fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = record.concentration,
                    onValueChange = { value -> updateObservation(index) { it.copy(concentration = value) } },
                    label = { Text("Sucrose concentration") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = record.totalGrains,
                        onValueChange = { value -> updateObservation(index) { it.copy(totalGrains = value.filter(Char::isDigit)) } },
                        label = { Text("Total grains") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = record.germinatedGrains,
                        onValueChange = { value -> updateObservation(index) { it.copy(germinatedGrains = value.filter(Char::isDigit)) } },
                        label = { Text("Germinated") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
                val total = record.totalGrains.toIntOrNull()
                val germinated = record.germinatedGrains.toIntOrNull()
                val percentage = if (total != null && germinated != null) pollenGerminationPercentage(germinated, total) else null
                Text(
                    when {
                        record.totalGrains.isBlank() || record.germinatedGrains.isBlank() -> "Enter both counts to calculate percentage germination."
                        percentage == null -> "Check the counts: total must be greater than zero and germinated cannot exceed total."
                        else -> "Percentage germination: ${"%.1f".format(java.util.Locale.ROOT, percentage)}%"
                    },
                    color = if (record.totalGrains.isNotBlank() && record.germinatedGrains.isNotBlank() && percentage == null) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text("Compare the percentages only after checking that sampling effort, pollen source, temperature, pH and observation time were controlled. A higher percentage in one solution does not by itself establish a universal optimum.", style = MaterialTheme.typography.bodySmall)
            HorizontalDivider()
            Text("Embryo development in flowering plants", fontWeight = FontWeight.Bold)
            waecFlowerEmbryoDevelopmentStages().forEach { embryo ->
                FilterChip(embryoStage == embryo.first, { embryoStage = embryo.first }, { Text(embryo.first) })
            }
            Text(waecFlowerEmbryoDevelopmentStages().first { it.first == embryoStage }.second)
        }
    }
}

internal data class WaecEggPart(val part: String, val function: String)
internal data class WaecPlacentalPart(val part: String, val function: String)
internal data class WaecReproductiveMode(val mode: String, val description: String, val example: String)

internal fun waecBirdEggParts(): List<WaecEggPart> = listOf(
    WaecEggPart("Shell", "A hard, porous protective covering that reduces water loss while allowing gas exchange."),
    WaecEggPart("Shell membranes", "Inner and outer membranes provide protective barriers; an air space commonly forms at the broad end."),
    WaecEggPart("Albumen", "The egg white supplies water and proteins and cushions the developing embryo."),
    WaecEggPart("Yolk", "The yolk is a nutrient store, especially rich in lipid and protein, used by the developing embryo."),
    WaecEggPart("Chalazae", "Twisted strands of albumen help keep the yolk and embryo positioned within the egg."),
    WaecEggPart("Germinal disc", "The blastodisc on the yolk is the site where embryonic development begins after fertilisation.")
)

internal fun waecPlacentalConnectionParts(): List<WaecPlacentalPart> = listOf(
    WaecPlacentalPart("Placenta", "A temporary exchange organ formed from fetal chorionic tissue and maternal uterine tissue. It enables oxygen and nutrient uptake and carbon dioxide and waste removal; maternal and fetal blood normally remain in separate circulations."),
    WaecPlacentalPart("Umbilical cord", "Connects the fetus to the placenta. It normally contains two umbilical arteries carrying fetal blood towards the placenta and one umbilical vein returning oxygenated, nutrient-rich blood to the fetus."),
    WaecPlacentalPart("Amnion", "A membrane enclosing the amniotic cavity. Amniotic fluid cushions the fetus, permits movement and helps maintain a relatively stable environment."),
    WaecPlacentalPart("Amniotic fluid", "Surrounds the fetus, absorbs mechanical shocks, allows movement and helps prevent adhesion of fetal tissues to the amnion.")
)

internal fun waecReproductiveModes(): List<WaecReproductiveMode> = listOf(
    WaecReproductiveMode("Oviparity", "The female lays eggs; embryonic development occurs outside the mother's body and the embryo obtains nourishment mainly from yolk.", "Most birds, many fish, amphibians and reptiles."),
    WaecReproductiveMode("Viviparity", "The embryo develops inside the mother's reproductive tract and the young are born alive. In placental mammals, exchange with the mother occurs through the placenta.", "Humans and most other placental mammals.")
)

@Composable
private fun WaecDevelopingAnimalAdaptationsActivity() {
    var specimen by remember { mutableStateOf("Bird egg") }
    var selectedEggPart by remember { mutableStateOf("Yolk") }
    var selectedPlacentalPart by remember { mutableStateOf("Placenta") }
    var mode by remember { mutableStateOf("Oviparity") }
    val eggPart = waecBirdEggParts().first { it.part == selectedEggPart }
    val placentalPart = waecPlacentalConnectionParts().first { it.part == selectedPlacentalPart }
    val reproductiveMode = waecReproductiveModes().first { it.mode == mode }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical: egg contents, placenta and embryonic adaptations", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(specimen == "Bird egg", { specimen = "Bird egg" }, { Text("Bird egg") })
                FilterChip(specimen == "Mammalian connection", { specimen = "Mammalian connection" }, { Text("Placenta") })
                FilterChip(specimen == "Reproductive modes", { specimen = "Reproductive modes" }, { Text("Modes") })
            }
            when (specimen) {
                "Bird egg" -> {
                    Text("Select an egg structure and state its function. In a practical examination, observe a boiled or otherwise safely prepared egg and distinguish visible structures from structures that require a fertilised incubated egg.")
                    waecBirdEggParts().forEach { part ->
                        FilterChip(selectedEggPart == part.part, { selectedEggPart = part.part }, { Text(part.part) })
                    }
                    Text(eggPart.part, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(eggPart.function)
                    Text("Practical record: draw and label the shell, shell membranes where visible, albumen, yolk and chalazae. A germinal disc may be visible as a small pale spot on an unfertilised or non-incubated egg; do not claim to observe an embryo unless one is actually present.")
                }
                "Mammalian connection" -> {
                    Text("Study the connection between a fetus and its mother. A dissected pregnant mammal or a clear approved diagram may be used; identify each structure and explain exchange or protection.")
                    waecPlacentalConnectionParts().forEach { part ->
                        FilterChip(selectedPlacentalPart == part.part, { selectedPlacentalPart = part.part }, { Text(part.part) })
                    }
                    Text(placentalPart.part, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(placentalPart.function)
                    Text("Practical record: draw the placenta, umbilical cord, amnion and fetus as observed. Label the two umbilical arteries and one umbilical vein only where the specimen or diagram makes them identifiable.")
                }
                else -> {
                    Text("Compare the two reproductive modes.")
                    waecReproductiveModes().forEach { item ->
                        FilterChip(mode == item.mode, { mode = item.mode }, { Text(item.mode) })
                    }
                    Text(reproductiveMode.mode, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Text(reproductiveMode.description)
                    Text("Examples: ${reproductiveMode.example}")
                    Text("Do not equate viviparity exclusively with placental mammals: some non-mammalian animals also give birth to live young, and reproductive patterns vary among species.")
                }
            }
        }
    }
}

internal data class WaecReproductiveStructure(
    val system: String,
    val structure: String,
    val location: String,
    val function: String
)

internal fun waecMammalianReproductiveStructures(): List<WaecReproductiveStructure> = listOf(
    WaecReproductiveStructure("Male", "Scrotum", "External pouch below the pelvic cavity", "Houses the testes and helps maintain a temperature slightly below core body temperature for normal sperm production."),
    WaecReproductiveStructure("Male", "Testis", "Paired organs within the scrotum", "Produces sperm in seminiferous tubules and secretes testosterone."),
    WaecReproductiveStructure("Male", "Epididymis", "A coiled duct on the posterior surface of each testis", "Sperm mature and are stored here before transport."),
    WaecReproductiveStructure("Male", "Vas deferens", "Duct running from epididymis towards the ejaculatory duct", "Transports sperm during ejaculation."),
    WaecReproductiveStructure("Male", "Seminal vesicles", "Paired glands behind the urinary bladder", "Add fructose-rich secretion that provides an energy source for sperm and forms part of semen."),
    WaecReproductiveStructure("Male", "Prostate gland", "Below the urinary bladder, surrounding the proximal urethra", "Adds fluid to semen that supports sperm function; it does not produce sperm."),
    WaecReproductiveStructure("Male", "Bulbourethral glands", "Small paired glands below the prostate near the base of the penis", "Secrete mucus-like fluid that lubricates and helps prepare the urethra."),
    WaecReproductiveStructure("Male", "Urethra", "Tube passing through the prostate and penis to the exterior", "Conducts semen out of the male body during ejaculation; it also carries urine at a different time."),
    WaecReproductiveStructure("Male", "Penis", "External copulatory organ", "Deposits semen in the female reproductive tract during intercourse."),
    WaecReproductiveStructure("Female", "Ovary", "One on each side of the uterus", "Produces ova and secretes oestrogen and progesterone."),
    WaecReproductiveStructure("Female", "Oviduct", "Tube extending from near an ovary towards the uterus", "Receives the ovulated secondary oocyte; fertilisation commonly occurs in its ampulla."),
    WaecReproductiveStructure("Female", "Uterus", "Muscular organ in the pelvic cavity", "Supports implantation and development of the embryo and fetus."),
    WaecReproductiveStructure("Female", "Endometrium", "Inner lining of the uterus", "Changes during the menstrual cycle and is the usual site of blastocyst implantation."),
    WaecReproductiveStructure("Female", "Cervix", "Narrow lower part of the uterus", "Connects the uterus to the vagina and dilates during childbirth."),
    WaecReproductiveStructure("Female", "Vagina", "Muscular canal between cervix and exterior", "Receives semen, allows menstrual flow and forms the birth canal."),
    WaecReproductiveStructure("Female", "Vulva", "External female genital structures", "Protects the openings of the reproductive and urinary tracts.")
)

internal fun waecGameteDrawingLabels(): Map<String, List<String>> = mapOf(
    "Sperm" to listOf("Head", "Acrosome", "Haploid nucleus", "Midpiece", "Mitochondria", "Flagellum"),
    "Ovum" to listOf("Haploid nucleus", "Cytoplasm", "Zona pellucida", "Corona radiata")
)

@Composable
private fun WaecMammalianReproductionSpecimenActivity() {
    var system by remember { mutableStateOf("Male") }
    var selected by remember { mutableStateOf("Testis") }
    val structures = waecMammalianReproductiveStructures().filter { it.system == system }
    val item = structures.firstOrNull { it.structure == selected } ?: structures.first()
    val gameteLabels = waecGameteDrawingLabels()
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: mammalian reproductive anatomy", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Identify the organ, state its position and relate its structure to its function. Use this as a guide when examining a labelled specimen or approved dissection image.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(system == "Male", { system = "Male"; selected = "Testis" }, { Text("Male system") })
                FilterChip(system == "Female", { system = "Female"; selected = "Ovary" }, { Text("Female system") })
            }
            structures.forEach { structure ->
                FilterChip(selected == structure.structure, { selected = structure.structure }, { Text(structure.structure) })
            }
            Text(item.structure, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text("Position: ${item.location}")
            Text("Function: ${item.function}")
            HorizontalDivider()
            Text("Gamete drawing guide", fontWeight = FontWeight.Bold)
            Text("Sperm labels: " + gameteLabels.getValue("Sperm").joinToString(", "))
            Text("The sperm head contains the haploid nucleus and acrosome; the mitochondria-rich midpiece supplies ATP and the flagellum provides propulsion.")
            Text("Ovum labels: " + gameteLabels.getValue("Ovum").joinToString(", "))
            Text("The ovum has abundant cytoplasm; the zona pellucida is a protective glycoprotein layer and the corona radiata consists of surrounding follicle cells.")
            Text("Practical drawing: use a large clear outline, single ruled label lines that do not cross, a title and magnification where supplied. Draw only structures visible in the specimen or image.")
        }
    }
}

internal fun waecFlowerPollinationProfiles(): List<Pair<String, String>> = listOf(
    "Insect-pollinated" to "Common features include conspicuous petals, scent and nectar rewards; pollen may be relatively heavy, sticky or spiny; anthers and stigma are often positioned so visiting insects contact them. The stigma is commonly sticky. Hibiscus is a familiar example.",
    "Wind-pollinated" to "Common features include small inconspicuous petals, little or no scent or nectar, exposed dangling anthers, abundant small light pollen and a large feathery stigma that traps pollen from air currents. Maize and many grasses are familiar examples."
)

@Composable
private fun WaecFlowerPollinationAdaptationActivity() {
    var flowerType by remember { mutableStateOf("Insect-pollinated") }
    val detail = waecFlowerPollinationProfiles().first { it.first == flowerType }.second
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: compare insect- and wind-pollinated flowers", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(flowerType == "Insect-pollinated", { flowerType = "Insect-pollinated" }, { Text("Insect-pollinated") })
                FilterChip(flowerType == "Wind-pollinated", { flowerType = "Wind-pollinated" }, { Text("Wind-pollinated") })
            }
            Text(detail)
            Text("Pollination is pollen transfer; fertilisation is the later fusion of gamete nuclei. Self-pollination occurs within the same flower or plant; cross-pollination transfers pollen between plants of the same species.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

internal fun waecAnimalReproductionProfiles(): List<Pair<String, String>> = listOf(
    "Fish" to "Many bony fish release eggs and sperm into water; fertilisation is commonly external. Large numbers of eggs may be produced, and parental care varies greatly among species.",
    "Amphibians" to "In many frogs, eggs are laid in water and fertilisation is external. The jelly-like coverings protect eggs from drying; development commonly includes an aquatic tadpole larva and metamorphosis.",
    "Reptiles" to "Fertilisation is internal. Many reptiles lay leathery-shelled amniotic eggs on land; some retain eggs internally or give birth to live young. Parental care varies.",
    "Birds" to "Fertilisation is internal. Birds lay hard-shelled amniotic eggs; incubation maintains suitable conditions for embryonic development, and many species provide post-hatching care.",
    "Mammals" to "Fertilisation is internal. Most mammals develop embryos in the uterus and nourish them through a placenta, then feed young with milk. Monotremes lay eggs, while marsupials and placental mammals differ in gestation and development."
)

@Composable
private fun WaecAnimalReproductionComparisonActivity() {
    var selected by remember { mutableStateOf("Fish") }
    val comparisons = waecAnimalReproductionProfiles()
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical and theory: compare reproduction in vertebrates", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Select a vertebrate group and compare fertilisation, egg structure or embryo nourishment, offspring number and parental care.")
            comparisons.forEach { (name, _) ->
                FilterChip(selected == name, { selected = name }, { Text(name) })
            }
            Text(comparisons.first { it.first == selected }.second)
            Text("Do not treat these patterns as universal rules for every species. There are important exceptions within each vertebrate group.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

internal data class WaecFruitProfile(
    val specimen: String,
    val classification: String,
    val dispersal: String
)

internal fun waecFruitInternalStructureLabels(): Map<String, List<String>> = mapOf(
    "Pea pod" to listOf("Pericarp (pod wall)", "Dorsal and ventral sutures", "Seeds", "Funicle", "Placenta"),
    "Orange" to listOf("Epicarp (flavedo)", "Mesocarp (white albedo)", "Endocarp segments", "Juice vesicles", "Seeds", "Central axis"),
    "Maize grain" to listOf("Pericarp fused to seed coat", "Endosperm", "Embryo", "Scutellum", "Plumule", "Radicle"),
    "Tomato" to listOf("Pericarp", "Locules", "Placenta", "Seeds", "Fleshy fruit wall")
)

internal fun waecFruitProfiles(): List<WaecFruitProfile> = listOf(
    WaecFruitProfile("Mango", "Simple fleshy drupe; one seed enclosed by a hard stony endocarp.", "Animals eat the fleshy part and may disperse the seed; humans also disperse mango by cultivation."),
    WaecFruitProfile("Tomato", "Simple fleshy berry; the pericarp remains soft and contains several seeds.", "Animals may disperse seeds after eating the fruit; human cultivation is also important."),
    WaecFruitProfile("Orange", "Hesperidium, a specialised berry with a leathery rind and juicy segments.", "Animals and people disperse seeds; many cultivated oranges are seedless or have few viable seeds."),
    WaecFruitProfile("Pea pod", "Dry dehiscent legume formed from one carpel; it splits along sutures at maturity.", "The dry pod may split suddenly and scatter seeds by an explosive mechanism."),
    WaecFruitProfile("Maize grain", "Dry indehiscent caryopsis; the fruit wall is fused to the seed coat.", "The grain is dispersed by animals and people; cultivated maize is mainly spread through planting."),
    WaecFruitProfile("Coconut", "Fibrous, one-seeded drupe with a buoyant fibrous mesocarp.", "Water can carry the floating fruit to another shore."),
    WaecFruitProfile("Strawberry", "Aggregate accessory fruit formed from several free carpels; the small achenes are the true fruits.", "Animals may eat the fleshy receptacle and disperse achenes; runners provide vegetative spread."),
    WaecFruitProfile("Pineapple", "Multiple fruit formed from the fruits and associated tissues of many flowers in an inflorescence.", "Animals and people can disperse seeds or vegetative propagules; cultivated pineapple is often propagated vegetatively.")
)

@Composable
private fun WaecFruitClassificationAndDispersalActivity() {
    var selected by remember { mutableStateOf("Mango") }
    val profile = waecFruitProfiles().first { it.specimen == selected }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: classify fruits and explain seed dispersal", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Select a specimen. State the fruit type from its origin and structure, then connect its features to a plausible dispersal mechanism.")
            waecFruitProfiles().forEach { item ->
                FilterChip(selected == item.specimen, { selected = item.specimen }, { Text(item.specimen) })
            }
            Text(profile.specimen, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(profile.classification)
            Text(profile.dispersal)
            val internalLabels = waecFruitInternalStructureLabels()[profile.specimen]
            if (internalLabels != null) {
                Text("Internal specimen drawing: identify these structures where visible", fontWeight = FontWeight.Bold)
                Text(internalLabels.joinToString(" • "))
            }
            Text("Practical response: make a labelled longitudinal or transverse drawing where appropriate; identify the pericarp, seed(s), and any specialised structures you can actually observe. Do not call the strawberry's fleshy receptacle the true fruit: its achenes are the individual fruits.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecSeedGerminationActivity() {
    var water by remember { mutableStateOf(true) }
    var oxygen by remember { mutableStateOf(true) }
    var warmth by remember { mutableStateOf(true) }
    var seedType by remember { mutableStateOf("Bean") }
    var germinationType by remember { mutableStateOf("Epigeal") }
    val germination = water && oxygen && warmth
    val typeExplanation = if (germinationType == "Epigeal") {
        "During epigeal germination, hypocotyl elongation lifts the cotyledons above the soil surface; bean and castor are familiar examples."
    } else {
        "During hypogeal germination, the cotyledons remain below the soil while the epicotyl elongates; pea and maize are commonly used examples."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: seed structure, germination and experimental design", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Essential external conditions")
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) { Checkbox(water, { water = it }); Text("Water available") }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) { Checkbox(oxygen, { oxygen = it }); Text("Oxygen available") }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) { Checkbox(warmth, { warmth = it }); Text("Suitable temperature") }
            Text(if (germination) "The three basic external conditions are present in this simplified model." else "At least one essential external condition is absent; normal germination is inhibited.", fontWeight = FontWeight.Bold)
            Text("Viability and species-specific requirements also matter. Some seeds require light, darkness, scarification or a dormancy-breaking treatment.", style = MaterialTheme.typography.bodySmall)
            HorizontalDivider()
            Text("Germination sequence", fontWeight = FontWeight.Bold)
            Text("A viable seed absorbs water (imbibition); metabolism and enzyme activity increase; stored food is mobilised; the radicle usually emerges first to form the primary root; the plumule develops into the shoot. Respiration supplies energy for growth.")
            Text("A typical dicot seed contains a seed coat, embryo (radicle and plumule) and one or two cotyledons. In many monocots, the endosperm remains a major food store and the embryo has a scutellum.")
            HorizontalDivider()
            Text("Compare germination types", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(germinationType == "Epigeal", { germinationType = "Epigeal" }, { Text("Epigeal") })
                FilterChip(germinationType == "Hypogeal", { germinationType = "Hypogeal" }, { Text("Hypogeal") })
            }
            Text(typeExplanation)
            HorizontalDivider()
            Text("Plan a fair test", fontWeight = FontWeight.Bold)
            Text("Set up four groups using equal numbers of viable seeds of the same species. Keep container, seed number and observation period constant; vary one condition at a time.")
            Text("A: moist cotton, air and suitable warmth — expected germination. B: dry cotton, air and warmth — water is absent. C: seeds fully submerged in boiled-and-cooled water with an oil layer — oxygen is limited. D: moist cotton and air at a low temperature — germination is slowed or inhibited.")
            Text("Record the number germinated each day, calculate percentage germination = (number germinated ÷ total viable seeds) × 100, and state that these are predicted outcomes until observations are actually made.")
        }
    }
}

@Composable
private fun WaecSoilPracticalActivity() {
    var soil by remember { mutableStateOf("Sandy") }
    val detail = when (soil) {
        "Sandy" -> "Large particles and larger pore spaces usually give rapid drainage, good aeration and low water retention."
        "Clayey" -> "Very small particles and fine pores usually give slow drainage and high water retention; aeration may be poor when waterlogged."
        else -> "A balanced mixture of sand, silt, clay and organic matter often supports good drainage, aeration and nutrient retention."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical skill: soil texture and water retention", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Sandy", "Clayey", "Loamy").forEach {
                FilterChip(soil == it, { soil = it }, { Text(it) })
            }
            Text(detail)
            Text("A simple settling test separates particles by settling rate, but soil classification should use a recognised texture method. Soil structure and organic matter also influence field performance.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
private fun WaecSupportMovementPractical() {
    val specimens = listOf("Young dicot stem", "Herbaceous root section", "Woody stem", "Arthropod exoskeleton", "Mammalian skeleton and joints")
    var specimen by remember { mutableStateOf(specimens.first()) }
    var drawingCompleted by remember { mutableStateOf(false) }
    var observations by remember { mutableStateOf("") }
    var guideVisible by remember { mutableStateOf(false) }
    val task = when (specimen) {
        "Young dicot stem" -> "Make a large labelled drawing of the transverse section. Record the position and visible features of supporting tissues and vascular bundles."
        "Herbaceous root section" -> "Make a low-power transverse-section drawing of a herbaceous root. Label the epidermis, cortex and stele, and identify vascular tissues where they can be distinguished."
        "Woody stem" -> "Examine the cut surface or a teaching model. Identify the wood and other visible tissues; explain how lignified tissues strengthen the stem."
        "Arthropod exoskeleton" -> "Examine an insect or crustacean specimen/model. Record the external supporting material, jointed appendages and how the covering relates to growth."
        else -> "Examine an articulated mammalian skeleton. Identify the vertebral column, pectoral and pelvic girdles, selected long bones and examples of movable joints. Explain how the rib cage contributes to breathing."
    }
    val guide = when (specimen) {
        "Young dicot stem" -> "A typical young dicot stem has collenchyma beneath the epidermis, often in strands or ridges. Collenchyma cells are living and have unevenly thickened primary walls. Vascular bundles contain xylem towards the inner side and phloem towards the outer side; lignified xylem and associated fibres contribute support. Label epidermis, cortex, vascular bundle, xylem and phloem only where they can be identified."
        "Herbaceous root section" -> "A transverse section of a herbaceous root has an outer epidermis, a cortex and a central stele. The stele contains the vascular tissues. In a typical dicot root, xylem is central and often star-shaped, with phloem between its arms; many monocot roots have several xylem poles around a central pith. Identify the specimen type and label epidermis, cortex and stele accurately before adding vascular labels."
        "Woody stem" -> "Wood is mainly secondary xylem produced by the vascular cambium. Lignified vessel elements, tracheids and fibres strengthen the stem while conducting water. Secondary phloem lies outside the cambium. Growth rings may be visible in some species, but they are not equally distinct in every woody plant."
        "Arthropod exoskeleton" -> "The exoskeleton is a non-living cuticle containing chitin. It protects soft tissues, reduces water loss in many terrestrial arthropods and provides attachment for muscles on its inner surface. Jointed regions allow movement. Because the rigid cuticle cannot expand continuously, growth requires moulting (ecdysis)."
        else -> "The axial skeleton includes the skull, vertebral column, ribs and sternum. The appendicular skeleton includes the pectoral and pelvic girdles and limb bones. Long bones include the humerus, radius, ulna, femur, tibia and fibula. At the elbow, the humerus, radius and ulna form a synovial hinge joint. Articular cartilage reduces friction; synovial fluid lubricates the joint; ligaments connect bone to bone; tendons attach muscle to bone. Biceps contraction flexes the forearm, while triceps contraction extends it. The rib cage moves with the intercostal muscles during ventilation."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC-STYLE PRACTICAL · SUPPORT AND MOVEMENT", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Specimen observation and biological drawing", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("This is original MeritPrep practical practice, not an official WAEC past question. Use a real specimen or teaching model where available. If you use a model, identify it as a model in your record.")
            specimens.forEach { item ->
                FilterChip(selected = specimen == item, onClick = {
                    specimen = item
                    drawingCompleted = false
                    observations = ""
                    guideVisible = false
                }, label = { Text(item) })
            }
            Text("Practical task", fontWeight = FontWeight.Bold)
            Text(task)
            Text("Draw the specimen on paper using clear single lines, a suitable title and straight label lines. Avoid shading and do not invent structures that are not visible.")
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = drawingCompleted, onCheckedChange = { drawingCompleted = it; guideVisible = false })
                Text("I have completed the labelled drawing")
            }
            OutlinedTextField(
                value = observations,
                onValueChange = { observations = it; guideVisible = false },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                label = { Text("Record your observations") },
                placeholder = { Text("Describe at least two visible features and relate each to its function.") }
            )
            Button(
                onClick = { guideVisible = true },
                enabled = drawingCompleted && observations.trim().length >= 80,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Compare with observation guide") }
            if (guideVisible) {
                HorizontalDivider()
                Text("Observation guide", fontWeight = FontWeight.Bold)
                Text(guide)
                Text("Self-assessment · 10 marks", fontWeight = FontWeight.Bold)
                Text("Specimen identification: 2. Drawing quality and title: 2. Accurate labels: 2. Relevant observations: 2. Structure-function explanation: 2.")
                Text("Check that your answer distinguishes what you actually observed from what you inferred about function.", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun WaecExcretoryHealthActivity() {
    var condition by remember { mutableStateOf("Kidney stones") }
    val detail = when (condition) {
        "Nephritis" -> "Inflammation of kidney tissue can impair filtration and cause blood/protein in urine, swelling or reduced kidney function. Clinical assessment and cause-specific care are required."
        "Kidney stones" -> "Mineral crystals form stones that may cause severe flank pain, blood in urine or urinary obstruction. Management depends on size, location and clinical assessment."
        "Diuresis" -> "Increased urine production may follow increased fluid intake, diuretic substances or disease. Excessive diuresis can disturb water and electrolyte balance."
        "Infective hepatitis" -> "Inflammation of the liver due to infection can impair liver function. Prevention depends on the virus and includes hygiene, safe practices and vaccination where available."
        "Liver cancer" -> "Malignant growth in liver tissue can impair metabolism and other liver functions. Risk reduction and treatment require medical care."
        else -> "Gallstones form from components of bile and may obstruct bile flow, causing pain or inflammation. Symptoms require clinical evaluation."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: kidney and liver disorders", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Nephritis", "Kidney stones", "Diuresis", "Infective hepatitis", "Liver cancer", "Gallstones").forEach {
                FilterChip(condition == it, { condition = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("This is syllabus-level biology, not a diagnostic or treatment guide. Suspected kidney or liver disease requires assessment by a qualified health professional.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecSenseOrgansActivity() {
    var organ by remember { mutableStateOf("Eye") }
    val detail = when (organ) {
        "Eye" -> "Light passes through the cornea, pupil and lens to the retina. Rods support dim-light vision; cones support colour and high acuity. Accommodation changes lens curvature for near and distant objects. Myopia is corrected with a concave lens; hypermetropia and presbyopia commonly use convex lenses; astigmatism may require a cylindrical or toric lens. Cataract is lens opacity; glaucoma damages the optic nerve and needs clinical treatment to lower eye pressure."
        "Ear" -> "The pinna collects sound; the auditory canal directs it to the tympanic membrane. The malleus, incus and stapes transmit vibration to the oval window. Cochlear hair cells in the organ of Corti transduce vibration into nerve signals. The Eustachian tube equalises pressure. Semicircular canals detect rotational head movement; the utricle and saccule detect linear acceleration and head position."
        "Skin" -> "The skin contains mechanoreceptors for touch, pressure and vibration, thermoreceptors for temperature and nociceptors for potentially damaging stimuli. Meissner corpuscles are associated with light touch; Pacinian corpuscles respond to deep pressure and vibration; Merkel complexes contribute to sustained pressure and texture; Ruffini endings respond to skin stretch. Sweat glands and skin blood vessels also contribute to temperature regulation."
        "Nose" -> "Olfactory receptor cells in the olfactory epithelium detect airborne chemicals that dissolve in mucus and bind receptor proteins. Signals travel through the olfactory nerve to the olfactory bulb and brain. Smell contributes strongly to flavour perception."
        else -> "Taste receptor cells in taste buds detect chemicals dissolved in saliva. The commonly taught taste qualities are sweet, salty, sour, bitter and umami. Flavour also depends on smell, texture and temperature; taste buds do not detect all aspects of flavour alone."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: sense organs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Eye", "Ear", "Skin", "Nose", "Tongue").forEach {
                FilterChip(organ == it, { organ = it }, { Text(it) })
            }
            Text(detail)
            Text("For a practical record, identify the structure, state the stimulus detected, link the receptor to its function and distinguish visible specimen features from details supplied by a diagram.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecNitrogenCycleActivity() {
    var process by remember { mutableStateOf("Nitrogen fixation") }
    val detail = when (process) {
        "Nitrogen fixation" -> "Nitrogen gas (N₂) is converted into ammonia/ammonium by nitrogen-fixing bacteria, some in legume root nodules, or by lightning and industrial processes."
        "Nitrification" -> "Nitrifying bacteria oxidise ammonium first to nitrite and then nitrate under suitable aerobic conditions."
        "Assimilation" -> "Plants absorb nitrate or ammonium and incorporate nitrogen into amino acids, proteins and nucleic acids. Animals obtain nitrogen by feeding."
        "Ammonification" -> "Decomposers convert organic nitrogen in dead material and waste into ammonia/ammonium."
        else -> "Denitrifying bacteria reduce nitrate to gaseous nitrogen forms, returning nitrogen to the atmosphere, commonly under low-oxygen conditions."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: nitrogen cycle", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Nitrogen fixation", "Nitrification", "Assimilation", "Ammonification", "Denitrification").forEach {
                FilterChip(process == it, { process = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("The cycle depends on soil conditions, oxygen, microbial communities and plant uptake. Nitrogen fixation and denitrification are not the same process.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecNutrientCycleActivity() {
    var cycle by remember { mutableStateOf("Carbon cycle") }
    val detail = if (cycle == "Carbon cycle") {
        "Photosynthesis removes carbon dioxide from the atmosphere; feeding transfers carbon through food chains; respiration, decomposition and combustion return carbon dioxide. Fossil fuel use changes the rate of transfer."
    } else {
        "Evaporation and transpiration move water to the atmosphere; condensation forms clouds; precipitation returns water to land and oceans; infiltration, runoff and groundwater flow redistribute it."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: nutrient cycles", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Carbon cycle", "Water cycle").forEach {
                FilterChip(cycle == it, { cycle = it }, { Text(it) })
            }
            Text(detail)
            Text("Distinguish a matter cycle from energy flow: atoms are recycled through ecosystems, while energy flows through trophic levels and is eventually dissipated as heat.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
private fun WaecBiomeComparisonActivity() {
    var biome by remember { mutableStateOf("Tropical rainforest") }
    val detail = when (biome) {
        "Tropical rainforest" -> "High annual rainfall, humid conditions and layered evergreen vegetation in parts of Cross River, Edo, Ondo and the southern belt. Species show competition for light, climbing habits and shade adaptations."
        "Southern Guinea savanna" -> "Distinct wet and dry seasons, tall grasses and scattered trees across parts of the Middle Belt, including Niger, Kogi and Benue. Fire and grazing influence vegetation structure."
        "Northern Guinea savanna" -> "Lower rainfall and a shorter wet season than the southern zone, with more open grassland and drought-tolerant trees in areas such as Kaduna, Bauchi and Plateau."
        "Sudan savanna" -> "Shorter grasses, widely spaced drought-resistant trees and a longer dry season in the far north, including parts of Sokoto, Katsina, Kano and Borno."
        "Montane" -> "High altitude produces cooler conditions and specialised montane forest or grassland communities, including the Mambilla and Obudu plateaux."
        else -> "The far north-east grades into a semi-arid Sahelian environment with sparse vegetation and strong water limitation; Nigeria has a semi-arid fringe rather than a true hyper-arid desert. Plants may reduce leaf area, store water or develop deep roots."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC Nigeria focus: compare Nigerian biomes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Tropical rainforest", "Southern Guinea savanna", "Northern Guinea savanna", "Sudan savanna", "Montane", "Desert").forEach {
                FilterChip(biome == it, { biome = it }, { Text(it) })
            }
            HorizontalDivider()
            Text(detail)
            Text("Compare rainfall seasonality, temperature, vegetation structure, soil and characteristic adaptations. Biome boundaries are gradual and local conditions vary.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaecBiotechnologyActivity() {
    var step by remember { mutableIntStateOf(0) }
    val stages = listOf(
        "Identify and isolate the gene" to "The DNA sequence coding for human insulin is identified and obtained using an appropriate molecular method.",
        "Prepare a vector" to "A bacterial plasmid is isolated and cut at a specific recognition site using a restriction enzyme.",
        "Join gene and vector" to "The insulin gene is joined to the plasmid using DNA ligase, producing recombinant DNA.",
        "Transform and select host cells" to "The recombinant plasmid is introduced into suitable bacterial cells; selection identifies cells carrying the vector.",
        "Express and harvest product" to "Selected cells are cultured under controlled conditions. Insulin is expressed, then harvested and purified to pharmaceutical standards."
    )
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Biotechnology: recombinant insulin production", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Follow the stages in order. This is a conceptual process model, not a laboratory protocol.")
            Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                stages.forEachIndexed { index, pair ->
                    FilterChip(step == index, { step = index }, { Text((index + 1).toString()) })
                }
            }
            Text(stages[step].first, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Text(stages[step].second)
            Text("Other applications include recombinant interferons and industrial enzymes. Genetically modified organisms may improve useful traits, but require assessment of gene flow, ecological effects, resistance and food safety. Gene therapy aims to alter genetic material in target cells; somatic and germline interventions raise different ethical issues.", style = MaterialTheme.typography.bodySmall)
            Text("Biosafety and quality control: recombinant organisms are handled in approved containment systems; the final medicine must be purified and tested for identity, potency, purity and safety. Industrial insulin production may use different expression and processing routes.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
private fun WaecConjugationObservationActivity() {
    var organism by remember { mutableStateOf("Paramecium") }
    var step by remember { mutableIntStateOf(0) }
    val parameciumStages = listOf(
        "Temporary pairing" to "Two compatible Paramecium individuals attach temporarily at their oral surfaces. The macronucleus degenerates; the micronucleus is retained for nuclear exchange.",
        "Meiosis in the micronucleus" to "The micronucleus undergoes meiosis to form four haploid nuclei. Three usually degenerate; the remaining haploid nucleus divides mitotically.",
        "Pronucleus formation" to "The mitotic products become a stationary pronucleus and a migratory pronucleus in each conjugant.",
        "Exchange through the bridge" to "The migratory pronuclei pass through the cytoplasmic bridge and are exchanged between the two paired cells.",
        "Fusion and separation" to "In each cell, the incoming migratory pronucleus fuses with the stationary pronucleus to form a diploid synkaryon. The partners then separate.",
        "Reorganisation and later fission" to "Nuclear reorganisation follows. Conjugation changes genetic material but does not immediately increase cell number; later binary fission multiplies the cells."
    )
    val spirogyraStages = listOf(
        "Filament alignment" to "Two compatible Spirogyra filaments lie parallel, bringing opposite cells into contact.",
        "Conjugation-tube formation" to "Opposing cells form papillae that grow towards one another and develop into conjugation tubes.",
        "Protoplast transfer" to "The protoplast of one cell rounds off and moves through the tube into the opposite cell.",
        "Gamete fusion" to "The transferred protoplast acts as a gamete and fuses with the contents of the receiving cell to form a diploid zygote.",
        "Zygospore formation" to "The zygote develops a thick resistant wall and becomes a zygospore, which may remain dormant during unfavourable conditions.",
        "Germination and meiosis" to "When conditions become favourable, the zygospore germinates. Meiosis restores the haploid phase and a new haploid filament develops."
    )
    val stages = if (organism == "Paramecium") parameciumStages else spirogyraStages
    if (step >= stages.size) step = 0
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("WAEC practical: observing conjugation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Use prepared slides or approved photomicrographs. This guided model helps you identify the stages and interpret what is visible; it is not an instruction to culture unknown microorganisms.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(organism == "Paramecium", { organism = "Paramecium"; step = 0 }, { Text("Paramecium") })
                FilterChip(organism == "Spirogyra", { organism = "Spirogyra"; step = 0 }, { Text("Spirogyra") })
            }
            Text("Stage ${step + 1} of ${stages.size}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                stages.forEachIndexed { index, _ ->
                    FilterChip(step == index, { step = index }, { Text((index + 1).toString()) })
                }
            }
            Text(stages[step].first, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(stages[step].second)
            HorizontalDivider()
            Text("What to identify on a prepared slide", fontWeight = FontWeight.SemiBold)
            val observations = if (organism == "Paramecium") {
                "Paired cells; macronucleus; micronucleus; cytoplasmic bridge; migratory and stationary pronuclei."
            } else {
                "Parallel filaments; opposite cells; conjugation tube; transferred protoplast; zygote; thick-walled zygospore."
            }
            Text(observations)
            Text("Practical interpretation: conjugation is a sexual process involving genetic exchange and nuclear fusion. It is distinct from binary fission, which directly increases cell number.", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { step = (step - 1).coerceAtLeast(0) }, enabled = step > 0) { Text("Previous") }
                Button(onClick = { step = (step + 1).coerceAtMost(stages.lastIndex) }, enabled = step < stages.lastIndex) { Text("Next stage") }
            }
            Text("Safety: handle prepared slides carefully, use the microscope at low power before high power, and wash hands after practical work. Do not collect or culture unknown microorganisms.", style = MaterialTheme.typography.bodySmall)
        }
    }
}
