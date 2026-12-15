package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** JAMB Ecology: abiotic and biotic factors affecting the distribution of organisms. */
internal object JambBiologyEcologyFactorsContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Explain how temperature, rainfall, humidity, wind and altitude affect the distribution of organisms.",
            listOf(
                JambDeepPoint("Temperature and organism distribution",
                    """Temperature affects enzyme activity, respiration, photosynthesis, growth, reproduction and water loss. Each species has a tolerance range with a minimum, optimum and maximum. Near the optimum, growth and reproduction may be highest; below or above the range, physiological processes become less effective and survival may fail. Ectotherms such as many insects and reptiles depend strongly on environmental temperature, while endotherms regulate body temperature metabolically but still face energetic costs in extreme conditions.

                    Temperature changes with latitude, season, time of day, shade and altitude. It also interacts with moisture: high temperature can increase evaporation and water stress, while cold can slow decomposition and nutrient cycling. Distribution patterns should therefore be explained using both temperature and other interacting factors, not a single variable in isolation.""",
                    "A lizard may bask to raise body temperature and become active; a cold high-altitude habitat may support fewer warmth-demanding species.",
                    "Relate temperature to enzyme activity, metabolism, reproduction and the tolerance limits of the organism."),
                JambDeepPoint("Rainfall and relative humidity",
                    """Rainfall determines water availability in soil, ponds and streams and influences plant growth, breeding sites and food supply. Plants in wet habitats may have broad leaves and shallow roots, while plants in dry habitats may have reduced leaves, thick cuticles, deep roots or water-storage tissues. Seasonal rainfall can cause migration, dormancy, breeding or changes in flowering and fruiting.

                    Relative humidity is the amount of water vapour in air expressed relative to the maximum amount the air can hold at that temperature. High humidity reduces the water-vapour gradient between an organism and the air, often reducing evaporation and transpiration. Low humidity increases evaporative water loss and may favour organisms with water-conserving adaptations. Humidity and temperature interact because warm air can hold more water vapour than cool air.""",
                    "Mosses and many amphibians are more common in moist habitats; cacti and some succulents tolerate low rainfall through water conservation.",
                    "Rainfall affects water supply; humidity affects evaporative water loss. Do not treat them as identical factors."),
                JambDeepPoint("Wind and altitude",
                    """Wind speed can increase evaporation and transpiration, cool exposed organisms, influence pollination and disperse seeds and spores. Strong winds can damage tall plants, alter tree shape and restrict the growth of exposed vegetation. Wind direction affects the movement of seeds, pollen, airborne organisms and pollutants. Sheltered habitats may support species that cannot tolerate strong exposure.

                    Altitude influences temperature, atmospheric pressure, oxygen availability, wind exposure and often rainfall. As altitude increases, temperature generally decreases in the lower atmosphere, although local conditions vary. High-altitude habitats may have shorter growing seasons, stronger winds and lower oxygen partial pressure. Organisms living there often show structural or physiological adaptations to cold, wind and reduced oxygen.""",
                    "Wind-pollinated grasses release pollen into moving air; high mountain plants are often low-growing and adapted to cold and exposure.",
                    "Explain wind effects on water loss and dispersal; explain altitude through temperature, pressure, oxygen and exposure.")
            ),
            listOf("Temperature tolerance differs among species and life stages.", "Rainfall is water input; humidity is water vapour in air and influences evaporation.", "Wind and altitude interact with temperature, water loss and dispersal."),
            listOf(
                JambDeepCheck("bio-eco-fac-01","Which abiotic factor supplies most of the water that enters the soil in a typical terrestrial ecosystem?",listOf("Precipitation","Relative humidity","Wind speed","Soil pH"),0,"Precipitation, including rain, snow or hail where relevant, supplies water to the land surface. Some is intercepted, runs off or evaporates; the remainder infiltrates the soil.",mapOf(1 to "Relative humidity describes how close air is to saturation with water vapour; it does not directly measure the water delivered to the soil.",2 to "Wind can increase evaporation and influence local moisture loss, but it is not the main source of water entering soil.",3 to "Soil pH affects chemical conditions and nutrient availability, not the supply of water from the atmosphere."),pointIndex = 0),
                JambDeepCheck("bio-eco-fac-02","A plant is moved from dry air into air with very high relative humidity. If other conditions remain constant, why will its transpiration rate usually fall?",listOf("The water-vapour concentration gradient between the leaf air spaces and the atmosphere becomes smaller","The water potential of the soil necessarily becomes more negative","The stomata are forced to close permanently","The concentration of mineral salts in the xylem immediately increases"),0,"Transpiration depends partly on the water-vapour gradient from moist leaf air spaces to the surrounding atmosphere. High relative humidity reduces this gradient and usually slows diffusion of water vapour out of the leaf.",mapOf(1 to "Atmospheric humidity does not necessarily change soil water potential; soil moisture and solute concentration determine that condition.",2 to "High humidity does not force permanent stomatal closure. Stomatal responses depend on several signals, including light, carbon dioxide and plant water status.",3 to "A change in air humidity does not immediately increase the concentration of mineral salts in xylem."),pointIndex = 1),
                JambDeepCheck("bio-eco-fac-03","A mountain transect shows cooler air and lower atmospheric pressure at its upper stations. Which explanation best accounts for these observations?",listOf("Air pressure falls with altitude and rising air generally expands and cools","Air pressure rises with altitude and rising air is compressed and warmed","Oxygen becomes completely absent above the tree line","The Sun supplies less energy to every highland slope because it is farther from Earth"),0,"Atmospheric pressure decreases with height because there is less air above. Rising air expands in lower pressure and cools; oxygen partial pressure also decreases, although oxygen remains present.",mapOf(1 to "Pressure does not rise with altitude; it decreases. Expansion rather than compression accompanies ascent.",2 to "Oxygen is not completely absent above the tree line. Its partial pressure is lower, which can affect aerobic activity.",3 to "Highlands are not meaningfully farther from the Sun; the temperature pattern is explained mainly by atmospheric conditions and local exposure."),pointIndex = 2),
            )
        ),
        JambDeepObjective(
            "Explain how salinity, turbidity, pH and soil conditions affect the distribution of organisms.",
            listOf(
                JambDeepPoint("Salinity in aquatic and coastal habitats",
                    """Salinity is the concentration of dissolved salts in water or soil. It affects water potential and the ability of organisms to maintain osmotic balance. Freshwater organisms tend to gain water by osmosis, while marine organisms face different water and salt challenges. Estuarine and mangrove organisms experience fluctuating salinity as tides and rainfall change the mixture of fresh and seawater; species living there need tolerance or mechanisms for coping with these changes.

                    High soil salinity lowers soil water potential, making it harder for roots to absorb water even when the soil appears wet. Salt-sensitive crops may wilt or show reduced growth in saline soil. Halophytes tolerate salty environments through salt exclusion, storage, secretion or osmotic adjustment. Salinity is therefore a chemical factor that influences both water movement and ion balance.""",
                    "Mangrove plants tolerate changing salinity in estuaries; many ordinary crop plants show poor growth in saline soil.",
                    "Salinity changes water potential and ion balance; link it to osmoregulation and species tolerance."),
                JambDeepPoint("Turbidity and light penetration",
                    """Turbidity describes the cloudiness of water caused by suspended particles such as silt, clay, plankton and organic matter. High turbidity reduces light penetration, which can limit photosynthesis by submerged plants and algae. It may also interfere with visual feeding, clog the gills of some aquatic animals and cover eggs or bottom habitats with sediment. Turbidity can rise after soil erosion, heavy rainfall, construction or disturbance of river beds.

                    A Secchi disc provides a simple estimate of water transparency: it is lowered until it is no longer visible and the depth is recorded. The Secchi depth is not a direct measurement of all suspended particles and depends on light conditions and observer judgement. Compare readings at similar times and locations when monitoring changes.""",
                    "After heavy erosion, river water may become turbid and less light reaches submerged aquatic plants.",
                    "High turbidity reduces light penetration and may affect photosynthesis, feeding and aquatic habitats."),
                JambDeepPoint("pH and edaphic (soil) factors",
                    """pH measures how acidic or alkaline a solution is. Soil pH influences nutrient availability, microbial activity and toxicity of some ions. Very acidic soils can increase the availability of aluminium and manganese to harmful levels and reduce availability of some nutrients; alkaline soils may reduce availability of iron, phosphorus and other elements. Different species have different pH tolerances, so soil pH helps determine which plants and soil organisms can thrive.

                    Edaphic factors are soil-related conditions, including texture, structure, depth, moisture, aeration, drainage, humus content, mineral nutrients and salinity. Sandy soil drains quickly and holds relatively little water; clay soil holds more water but may have poor aeration when compacted; loamy soil often provides a balance of drainage, aeration and water retention. Soil conditions influence root growth, microbial decomposition and the distribution of plants and soil animals.""",
                    "Acid-loving plants may grow well in acidic soils, while crops sensitive to acidity may require liming after soil testing.",
                    "Define edaphic factors and connect soil texture, pH, water retention, aeration and nutrients to plant distribution.")
            ),
            listOf("Saline soil can cause physiological drought even when water is present.", "Turbidity is cloudiness from suspended particles; it is not the same as water depth.", "Soil pH affects nutrient availability and toxicity; the best pH differs among species."),
            listOf(
                JambDeepCheck("bio-eco-fac-04","A salt-affected soil makes it difficult for a crop plant to absorb water even when the soil appears moist. What is the most direct explanation?",listOf("Dissolved salts make the soil solution's water potential more negative","Dissolved salts make the soil solution's water potential more positive","Salts remove all water molecules from the soil","Salt ions permanently close every root hair"),0,"Dissolved salts lower the water potential of the soil solution. Water uptake becomes more difficult because the water-potential difference between soil and root cells is reduced and may even favour water loss from roots.",mapOf(1 to "Adding solute generally lowers, not raises, the water potential of a solution.",2 to "Salinity does not remove every water molecule; the soil may remain visibly moist while water is physiologically less available.",3 to "Salinity can injure roots and alter membrane function, but it does not literally and permanently close every root hair."),pointIndex = 0),
                JambDeepCheck("bio-eco-fac-05","After heavy soil erosion, suspended particles make a lake more turbid. What is the most likely immediate effect on submerged photosynthetic plants?",listOf("Less light penetrates to depth, reducing photosynthesis in deeper water","More light reaches the bottom because particles act as lenses","Dissolved oxygen must increase because suspended particles contain air","Water transparency increases as the concentration of particles rises"),0,"Suspended particles scatter and absorb light. Reduced light penetration can lower photosynthesis, especially for plants growing deeper in the water.",mapOf(1 to "Suspended particles generally scatter or absorb light rather than focus additional light onto the lake bottom.",2 to "Turbidity does not guarantee higher dissolved oxygen; oxygen depends on photosynthesis, respiration, mixing and temperature.",3 to "An increase in suspended particles normally reduces transparency, not increases it."),pointIndex = 1),
                JambDeepCheck("bio-eco-fac-06","Which investigation is specifically designed to measure an edaphic factor?",listOf("Determining the pH of a soil sample","Recording wind speed above a grassland","Measuring monthly rainfall with a gauge","Recording air temperature at canopy height"),0,"Edaphic factors are properties of soil, including pH, texture, moisture, nutrient content and aeration. Measuring soil pH directly investigates an edaphic factor.",mapOf(1 to "Wind speed describes moving air and is a climatic factor; it does not measure a physical or chemical property of the soil itself.",2 to "Rainfall is a climatic factor that supplies water to the ecosystem, not an edaphic measurement.",3 to "Air temperature is a climatic factor; canopy height is the sampling position, not a soil property."),pointIndex = 2),
            )
        ),
        JambDeepObjective(
            "Select and use appropriate instruments to measure abiotic environmental factors.",
            listOf(
                JambDeepPoint("Weather and microclimate instruments",
                    """A thermometer measures temperature; take readings in shade when estimating air temperature and record the height and location. A rain gauge collects rainfall over a known area and the depth is usually recorded in millimetres. A hygrometer measures relative humidity. An anemometer measures wind speed, while a wind vane indicates wind direction. A light meter measures light intensity, commonly in lux.

                    Measurements should be taken consistently. Record date, time, units, location, height above ground and whether the instrument was exposed to direct sunlight or sheltered. Repeat readings because environmental conditions vary over time. A single measurement may not represent the conditions experienced by organisms across an entire habitat.""",
                    "A rain gauge records rainfall in millimetres; an anemometer records wind speed; a hygrometer measures relative humidity.",
                    "Match the instrument to the variable and record units and sampling conditions."),
                JambDeepPoint("Aquatic and soil measurements",
                    """A Secchi disc estimates water transparency or turbidity by recording the depth at which the disc disappears from view. A pH meter measures acidity or alkalinity; it should be calibrated with buffer solutions and rinsed between samples. A conductivity meter estimates the ability of water to conduct electricity and can be used as an indicator of dissolved ions or salinity, although the relationship depends on ion composition and temperature. A thermometer measures water temperature.

                    Soil moisture can be estimated with a soil moisture probe or by weighing a soil sample before and after drying. Soil texture can be investigated by sedimentation or particle-size analysis. Porosity and water-holding capacity can be compared using equal volumes of soil and controlled water addition. When comparing sites, use similar sample depths, sample volumes and procedures.""",
                    "A Secchi disc is lowered into a lake to compare transparency between sites; a pH meter tests soil-water suspension.",
                    "Secchi disc = transparency; pH meter = acidity; conductivity = dissolved ions; soil probe = moisture."),
                JambDeepPoint("Field sampling, reliability and interpretation",
                    """A good field investigation uses a clear question, an appropriate sampling strategy and repeated measurements. A transect can reveal changes along an environmental gradient, such as from a river bank to dry land. Quadrat sampling estimates the abundance or percentage cover of organisms that do not move rapidly. Random sampling reduces selection bias; systematic sampling is useful for detecting patterns along a gradient. Abiotic readings should be taken at or near the biological sampling points.

                    Control avoidable sources of variation, use replicates, record units and report uncertainty. A correlation between a factor and the abundance of a species does not prove that the factor caused the distribution pattern: other variables may be involved. Where possible, compare several sites or seasons and consider the organism's tolerance range and interactions with other species.""",
                    "Place quadrats at random points along a transect and measure soil moisture and light at each location.",
                    "Use replicates, consistent methods and appropriate sampling; correlation alone does not establish causation.")
            ),
            listOf("A Secchi disc estimates transparency, not salinity.", "A wind vane gives direction; an anemometer measures speed.", "Use replicates and consistent sampling conditions to improve reliability."),
            listOf(
                JambDeepCheck("bio-eco-fac-07","A field ecologist needs to estimate the relative humidity of air near a plant canopy. Which instrument is most appropriate?",listOf("Hygrometer","Anemometer","Rain gauge","Secchi disc"),0,"A hygrometer measures atmospheric humidity. A wet-and-dry-bulb hygrometer, for example, can be used to determine relative humidity from temperature readings and a suitable chart or calculation.",mapOf(1 to "An anemometer measures wind speed, not the amount of water vapour in air.",2 to "A rain gauge measures precipitation collected over a period, not relative humidity.",3 to "A Secchi disc is lowered into water to estimate its transparency or clarity; it does not measure the amount of water vapour in air."),pointIndex = 0),
                JambDeepCheck("bio-eco-fac-08","When a Secchi disc is lowered into a lake, the depth at which it disappears is recorded. What does this measurement estimate?",listOf("Water transparency and light penetration conditions","The concentration of dissolved oxygen","The salinity of the lake water","The rate of water current"),0,"The Secchi depth is a practical estimate of water transparency. A disc remains visible to greater depth in clearer water than in highly turbid water.",mapOf(1 to "Dissolved oxygen requires a suitable oxygen probe or chemical method; Secchi depth does not measure oxygen concentration.",2 to "Salinity is measured using a conductivity or salinity instrument, not a Secchi disc.",3 to "Water current is estimated using flow meters or tracer methods; the disappearance depth of a disc does not measure current speed."),pointIndex = 1),
                JambDeepCheck("bio-eco-fac-09","A student estimates the percentage cover of small, rooted grassland plants in a study area. Which sampling method is most suitable?",listOf("Place quadrats at representative or random positions and estimate the area covered by the plants","Use a rain gauge at the centre of the area and convert rainfall to plant cover","Use an anemometer along a transect and infer cover from wind speed","Count only the tallest plants visible from the edge of the grassland"),0,"Quadrats provide a defined sample area in which abundance, frequency or percentage cover of relatively stationary organisms can be estimated. Random or systematic placement reduces selection bias.",mapOf(1 to "A rain gauge measures precipitation; rainfall alone cannot provide a direct estimate of plant cover.",2 to "An anemometer measures wind speed and does not quantify the area occupied by plants.",3 to "Selecting only the tallest plants from the edge creates a biased sample and ignores smaller plants and variation across the site."),pointIndex = 2),
            )
        ),
        JambDeepObjective(
            "Explain how biotic interactions and human activities influence the distribution of organisms.",
            listOf(
                JambDeepPoint("Competition, predation and parasitism",
                    """Biotic factors arise from living organisms and their interactions. Competition occurs when organisms require the same limited resource, such as food, water, light, space or nesting sites. Intraspecific competition occurs between members of the same species; interspecific competition occurs between different species. Strong competition can restrict a species to habitats where it can obtain enough resources or can lead to resource partitioning.

                    Predation occurs when one organism captures and consumes another; predator and prey populations can influence one another. Parasitism benefits the parasite and harms the host, often reducing host growth, survival or reproduction. Disease organisms can reduce population size and change the distribution of susceptible species. Mutualism, commensalism and other interactions can also influence where organisms occur.""",
                    "A parasite may be more common where its host is abundant; a plant may be excluded from a site by competition for light.",
                    "Name the interaction, identify the organisms involved and explain how it affects survival or reproduction."),
                JambDeepPoint("Food supply, pollinators and habitat structure",
                    """The distribution of consumers depends partly on the availability of food and suitable feeding sites. Herbivores may be abundant where preferred plants grow; predators may follow prey populations. Pollinating insects influence the reproductive success and distribution of plants that depend on them. Seed dispersers can influence where plants establish. Shelter, nesting sites and host organisms may also limit distribution.

                    Relationships are not always simple: a species may use several food sources, and the abundance of one species can depend on multiple predators, competitors and mutualists. When an ecological question asks why a species is absent from a habitat, consider both abiotic tolerance and biotic requirements rather than assuming that temperature or rainfall alone explains the pattern.""",
                    "A flowering plant may be limited where its specialist pollinator is absent, even if soil and rainfall are suitable.",
                    "Distribution can depend on food, hosts, pollinators, competitors, predators and habitat structure."),
                JambDeepPoint("Human activities and distribution",
                    """Human activities can alter habitats and the factors that determine species distribution. Deforestation removes canopy cover, changes temperature and humidity, exposes soil to erosion and destroys shelter. Farming, grazing and burning can replace natural vegetation and change soil fertility and species composition. Urbanisation fragments habitats and creates roads, noise, light and pollution. Mining and construction disturb soil and water bodies. Overfishing and hunting reduce populations and may remove key species from food webs.

                    Pollution can change pH, salinity, turbidity and oxygen availability in aquatic systems. Fertiliser runoff may cause eutrophication: nutrient enrichment stimulates algal growth, and decomposition can reduce dissolved oxygen. Conservation actions such as habitat restoration, protected areas, sustainable harvesting, pollution control and wildlife corridors can help maintain or restore distributions.""",
                    "Fertiliser runoff can cause algal blooms and oxygen depletion, reducing sensitive fish populations in a lake.",
                    "Link a human activity to the environmental change it causes and then to the organism's survival, reproduction or distribution.")
            ),
            listOf("Intraspecific competition occurs within a species; interspecific competition occurs between species.", "A species may be absent because a required pollinator or host is missing, even when abiotic conditions are suitable.", "Human impacts often act through habitat loss, pollution, fragmentation and altered food webs."),
            listOf(
                JambDeepCheck("bio-eco-fac-10","Two maize plants growing close together compete for light, water and mineral ions. This is an example of",listOf("intraspecific competition","interspecific competition","commensalism","mutualism"),0,"Intraspecific competition occurs between members of the same species. The maize plants require some of the same limited resources.",mapOf(1 to "Interspecific competition occurs between different species, whereas both organisms described are maize plants.",2 to "Commensalism benefits one species while the other is neither significantly helped nor harmed; it is not competition between maize plants.",3 to "Mutualism is an interaction in which both species benefit; the example describes competition for limited resources."),pointIndex = 0),
                JambDeepCheck("bio-eco-fac-11","A plant species produces viable seeds at a site but does not establish a population there. The species depends on a particular insect for pollination, and that insect is absent. Which limiting factor is most directly indicated?",listOf("A biotic factor: absence of the required pollinator","An edaphic factor: soil texture must be unsuitable","A climatic factor: rainfall must be zero","A topographic factor: the site must be at excessive altitude"),0,"The pollinator is a living organism, so its absence is a biotic limitation. Without successful pollination, seed production and recruitment may be insufficient to maintain a population.",mapOf(1 to "Soil texture can affect establishment, but the stated evidence identifies a missing pollinator rather than unsuitable soil.",2 to "The scenario gives no evidence that rainfall is zero; it specifically identifies a biological interaction.",3 to "Altitude can affect distribution, but no evidence links the failure to establish to elevation."),pointIndex = 1),
                JambDeepCheck("bio-eco-fac-12","Fertiliser runoff enters a lake and causes a dense algal bloom. After the algae die, fish begin to die in large numbers. Which sequence best explains the fish deaths?",listOf("Decomposers break down dead algae, increasing biological oxygen demand and lowering dissolved oxygen","Algae absorb all the lake's nitrogen, causing fish gills to stop filtering water","The algal bloom permanently increases water transparency, exposing fish to ultraviolet radiation","Fertiliser directly converts dissolved oxygen into carbon dioxide without biological activity"),0,"Decomposition of the large algal biomass increases microbial respiration and biological oxygen demand. Dissolved oxygen can fall to levels too low for fish and other aerobic organisms.",mapOf(1 to "Nitrogen uptake does not directly stop fish gills from filtering water; oxygen depletion during decomposition is the main mechanism.",2 to "Algal blooms usually reduce transparency while present, and the described fish kill is classically associated with oxygen depletion.",3 to "Fertiliser does not chemically convert dissolved oxygen into carbon dioxide by itself; microbial respiration consumes oxygen during decomposition."),pointIndex = 2)
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-ecology-factors") objectives else emptyList()
}

@Composable
internal fun HabitatDistributionInvestigation() {
    var habitat by remember { mutableStateOf("Mangrove estuary") }
    val result = when (habitat) {
        "Mangrove estuary" -> "Key pressures: changing salinity with tides and rainfall, waterlogged low-oxygen mud, tidal flooding and strong sunlight. Mangrove species need salt and waterlogging tolerance and supporting root systems."
        "Mountain grassland" -> "Key pressures: low temperature, stronger wind, reduced oxygen partial pressure and often a short growing season. Low-growing plants can reduce wind exposure and conserve heat."
        "Turbid lake" -> "Key pressures: suspended particles reduce light penetration; turbidity can affect photosynthesis, visual feeding and gill function. Measure transparency with a Secchi disc."
        else -> "Key pressures: low rainfall, high evaporative demand and often high daytime temperature. Water-conserving plants may have reduced leaves, thick cuticles, deep roots or water-storage tissues."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("HABITAT DISTRIBUTION INVESTIGATION", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Predict which factors limit distribution", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Mangrove estuary","Mountain grassland","Turbid lake","Dry savanna").forEach {
                FilterChip(selected = habitat == it, onClick = { habitat = it }, label = { Text(it) })
            }
            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(habitat, fontWeight = FontWeight.Bold)
                    Text(result)
                }
            }
            Text("Field task: choose two abiotic factors to measure, name the instrument for each, then record one biotic interaction that could also affect distribution.", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
internal fun EcologyInstrumentSelectionLab() {
    var variable by remember { mutableStateOf("Relative humidity") }
    val instrument = when (variable) {
        "Temperature" -> "Thermometer"
        "Rainfall" -> "Rain gauge"
        "Relative humidity" -> "Hygrometer"
        "Wind speed" -> "Anemometer"
        "Wind direction" -> "Wind vane"
        "Water transparency" -> "Secchi disc"
        "Soil or water pH" -> "pH meter or suitable indicator"
        else -> "Conductivity meter (estimate of dissolved ionic content; calibrate and account for temperature)"
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("FIELD INSTRUMENT PRACTICAL", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Choose the correct instrument", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Temperature","Rainfall","Relative humidity","Wind speed","Wind direction","Water transparency","Soil or water pH","Dissolved ions / salinity").forEach {
                FilterChip(selected = variable == it, onClick = { variable = it }, label = { Text(it) })
            }
            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Recommended instrument", fontWeight = FontWeight.Bold)
                    Text(instrument)
                }
            }
            Text("Record the unit, location, time and sampling method. Repeat measurements and compare like with like.", style = MaterialTheme.typography.bodySmall)
        }
    }
}


@Composable
internal fun EcologyFactorsFieldStudyProject() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("FIELD ECOLOGY PROJECT", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Investigate why a plant species is more abundant in one part of a habitat", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Research question: Is the distribution of a selected small, rooted plant associated with a measurable environmental gradient such as soil moisture, light intensity or soil pH?")
            Text("1. Plan a fair investigation", fontWeight = FontWeight.SemiBold)
            Text("Choose one accessible habitat and one common, easily recognised plant. Select one main abiotic factor to investigate. State a prediction and explain the biological reason for it. Do not deliberately alter a natural habitat.")
            Text("2. Collect repeatable field data", fontWeight = FontWeight.SemiBold)
            Text("Lay a 20 m transect across the suspected gradient. Place a 1 m² quadrat at 2 m intervals, giving 11 sampling positions. At each position, record the plant count or percentage cover, the selected abiotic factor, the time and the position along the transect. Use the same quadrat size, measurement method and instrument throughout.")
            Text("3. Control other influences", fontWeight = FontWeight.SemiBold)
            Text("Record obvious differences in shade, slope, grazing, trampling and soil disturbance. If possible, repeat the transect or use a second transect nearby. Avoid choosing only places where the plant is already abundant.")
            Text("4. Analyse the evidence", fontWeight = FontWeight.SemiBold)
            Text("Prepare a table and a scatter graph of plant abundance or percentage cover against the measured factor. Calculate mean abundance for comparable sampling positions if you use repeats. Describe the pattern, identify anomalous points and state whether the data support your prediction. A relationship does not by itself prove that the measured factor caused the distribution.")
            Text("5. Explain biological significance", fontWeight = FontWeight.SemiBold)
            Text("Use the plant's requirements and tolerance limits to explain the pattern. Discuss at least one possible biotic influence, such as competition, grazing or pollinator availability, and explain how it could modify the distribution.")
            Text("Submit: research question and prediction; labelled site sketch; method and equipment list; raw results table with units; graph; interpretation; limitations; safety and ethical considerations; conclusion with evidence.")
            Text("Assessment guide • 20 marks", fontWeight = FontWeight.SemiBold)
            Text("Question and testable prediction 2; sampling design and repeatability 4; accurate measurements and recording 4; graph and data interpretation 4; biological explanation including a biotic factor 3; limitations, safety and conclusion 3.")
            Text("Safety: obtain permission, work with a partner, avoid roads, deep water, unstable ground and unknown plants or animals. Do not taste, uproot or collect organisms. Wash hands after soil sampling.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}


@Composable
internal fun EcologyFactorsWaecPracticalAssessment() {
    var showMarkingGuide by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("WAEC-STYLE BIOLOGY PRACTICAL", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Quadrat sampling and environmental conditions", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("A student investigated a small rooted plant in two grassland sites. Five 1 m² quadrats were placed at representative positions in each site. The table below contains constructed practice data, not an official WAEC question.")
            Text("Plant individuals counted in each quadrat", fontWeight = FontWeight.SemiBold)
            listOf(
                listOf("Site A", "8", "10", "12", "10", "10"),
                listOf("Site B", "2", "0", "3", "1", "4")
            ).forEach { values ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Column(Modifier.fillMaxWidth().padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(values.first(), fontWeight = FontWeight.Bold)
                        Text("Q1: ${values[1]}   Q2: ${values[2]}   Q3: ${values[3]}   Q4: ${values[4]}   Q5: ${values[5]}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            Text("Additional site observations", fontWeight = FontWeight.SemiBold)
            Text("Site A: mean soil pH 6.2; mean soil moisture 24%.")
            Text("Site B: mean soil pH 4.8; mean soil moisture 11%.")
            Text("Tasks", fontWeight = FontWeight.SemiBold)
            Text("1. Calculate the total number of plants and mean number per quadrat at each site.")
            Text("2. Calculate the frequency of occurrence at each site.")
            Text("3. State which site has the greater plant abundance and support your answer with two calculated values.")
            Text("4. Name suitable instruments for measuring soil pH and soil moisture.")
            Text("5. Explain why these observations do not prove that soil pH alone caused the difference in plant abundance.")
            Text("6. Suggest two ways to improve the reliability of the investigation.")
            Button(onClick = { showMarkingGuide = !showMarkingGuide }, modifier = Modifier.fillMaxWidth()) {
                Text(if (showMarkingGuide) "Hide marking guide" else "Reveal worked answers and marking guide")
            }
            if (showMarkingGuide) {
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Worked answers", fontWeight = FontWeight.Bold)
                        Text("Site A: total = 50 plants; mean = 50 ÷ 5 = 10 plants per quadrat; frequency = 5 ÷ 5 × 100 = 100%.")
                        Text("Site B: total = 10 plants; mean = 10 ÷ 5 = 2 plants per quadrat; frequency = 4 ÷ 5 × 100 = 80%.")
                        Text("Site A has the greater abundance: its mean count is 10 compared with 2 at Site B, and it occurs in all five quadrats compared with four at Site B.")
                        Text("Use a calibrated soil pH meter or suitable soil pH test kit; use a soil-moisture meter or a stated gravimetric method.")
                        Text("Soil pH and moisture both differ, and other factors such as light, grazing, competition, soil nutrients and sampling position may also differ. The observations show association, not proof of a single cause.")
                        Text("Improve reliability by increasing the number of quadrats, using random or systematic placement, repeating the survey, keeping quadrat size constant and measuring at comparable times.")
                        Text("Mark allocation • 12 marks: totals and means 3; frequency calculations 2; evidence-based comparison 2; instruments 2; limitation of inference 2; reliability 1.", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
