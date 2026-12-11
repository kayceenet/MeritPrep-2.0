package com.kaycee.meritprep

/** Objective-led teaching for population ecology, quantitative field methods and succession. */
internal object JambBiologyPopulationContent {
    private fun check(
        id: String,
        question: String,
        options: List<String>,
        answer: Int,
        explanation: String,
        distractors: List<String>,
        point: Int
    ) = JambDeepCheck(
        id, question, options, answer, explanation,
        options.indices.filter { it != answer }.associateWith { distractors[it] },
        pointIndex = point
    )

    private val objectives = listOf(
        JambDeepObjective(
            "Explain the meaning and attributes of an ecological population, and distinguish population size, density and dispersion.",
            listOf(
                JambDeepPoint(
                    "Population, species, community and ecosystem",
                    """A population is a group of individuals of the same species living in the same defined area at the same time, with the potential to interact and reproduce. The definition contains three boundaries: species identity, place and time. All the grasshoppers of one species in a particular field during a stated month form a population. Grasshoppers of different species in that field belong to different populations.

A species is not the same as a population. A species may occupy several locations and therefore consist of many populations. A community is the collection of populations of different species living and interacting in an area. An ecosystem includes that community together with the non-living environment, such as soil, water, light and temperature, and the interactions between living and non-living components.

Population ecology examines population size, density, distribution, age structure, growth and the processes that cause these to change. Always identify the spatial and time boundary of a population before interpreting a population count.""",
                    "All tilapia of one species in a named lake during a survey period constitute a population; all fish species and other organisms in that lake form part of its community.",
                    "Do not call all organisms in an area one population. A population contains members of one species; a community contains populations of different species."
                ),
                JambDeepPoint(
                    "Population size, density and dispersion",
                    """Population size (N) is the total number of individuals in the defined population. Population density is the number of individuals per unit area for terrestrial organisms or per unit volume for organisms in water or air. Density allows comparison between areas of different sizes, provided the sampling methods and units are comparable. Always state the sampled area or volume and retain the unit.

Population dispersion describes how individuals are spaced within the habitat. A clumped pattern occurs when individuals gather around patchy resources or social groups. A uniform pattern may result from territorial behaviour or competition. A random pattern occurs when the position of one individual has little predictable influence on another and resources are relatively even. Dispersion is not the same as density: two habitats can have equal density but different spacing patterns.

In community surveys, ecological dominance describes the species that contributes most strongly to a measured feature of the community, such as total abundance, percentage cover or biomass. State which measure is being used: the species with the greatest cover is not necessarily the one with the greatest number of individual organisms. Dominance is a community-level description and should not be confused with population size alone.

Percentage cover is the proportion of the ground surface covered by the vertical projection of a plant species, expressed as a percentage. With a gridded quadrat, use a stated, repeatable and consistent cell-centre rule for deciding whether a cell is occupied; for example, count a cell when the vertical projection of the species covers the centre of that cell. Divide the number of occupied cell centres by the total number of grid cells and multiply by 100. For example, if the species is recorded at 28 of 100 cell centres, its estimated cover is (28 ÷ 100) × 100 = 28%. A point-intercept method can instead estimate cover from the proportion of sampled points at which the species is contacted. Use the same method and sampling effort when comparing sites. Do not confuse percentage cover with frequency: frequency is the percentage of quadrats in which the species occurs, regardless of how much of each quadrat it covers. Different plant layers can overlap in vertical projection, so cover percentages for separate species may sum to more than 100% when each species is recorded independently.

Population structure may also be described by age classes, sex ratio or reproductive status. Such structure can help predict future growth, but a simple head count alone does not reveal it.""",
                    "A field containing 150 shrubs in 50 m² has a density of 3 shrubs m⁻². If a plant species occupies 28 of 100 equal grid cells in a quadrat, its estimated cover is 28%. It may be dominant by cover even if another species has more individual stems.",
                    "State the denominator and unit when reporting density. For percentage cover, identify the area or point-sampling method and calculate occupied cells or contact points divided by the total sampled cells or points, multiplied by 100. Distinguish cover from frequency and numerical density."
                )
            ),
            listOf(
                "A population consists of one species in a defined area and time; a community contains populations of different species.",
                "Population size is a count; density is a count per unit area or volume; dispersion describes spacing.",
                "Equal population densities do not imply equal dispersion patterns."
            ),
            listOf(
                check("bio-pop-01","Which description is a population in the ecological sense?",
                    listOf("All organisms living in a forest, including plants, animals and fungi","All individuals of one frog species occupying a defined pond at the same time","All frog species found across an entire country, regardless of location","All living and non-living components of a pond"),
                    1,"A population contains individuals of the same species within a defined area and time.",
                    listOf("A community contains populations of different species living and interacting in the same area. A population, by contrast, includes individuals of one species within a defined place and time.","Correct: the species, place and time boundaries are defined.","This combines many populations across a very broad region and does not define one local population.","An ecosystem includes the community of organisms together with abiotic factors such as soil, water, light and temperature. A population contains only members of one species."),0),
                check("bio-pop-02","A survey records 90 snails in 30 m². Which statement reports the population density correctly?",
                    listOf("3 snails m⁻²","30 snails m⁻²","90 m² per snail","90 snails, with no area unit required"),
                    0,"Density = number ÷ area = 90 ÷ 30 = 3 snails per square metre.",
                    listOf("Correct: the count is divided by the sampled area and the unit is retained.","This reverses the division; it is the area per snail, not snails per area.","Population density is calculated as the number of individuals divided by the area or volume occupied. Reversing this ratio gives area per individual, not individuals per unit area.","A population count gives the total population size. Density requires that count to be related to a defined area or volume, such as individuals per hectare."),1),
                check("bio-pop-03","Two grassland plots each contain 40 antelope per hectare. Plot A has animals spread fairly evenly; Plot B has animals gathered around water points. What differs?",
                    listOf("Population density only","Species identity necessarily","Population dispersion","The unit of area"),
                    2,"Both plots have the same density, but their spatial arrangements differ: dispersion is uniform-like in A and clumped in B.",
                    listOf("The two populations have equal density only if their counts are divided by their respective areas. Equal counts in plots of different sizes do not imply equal density.","The question compares the same species in two plots, so species identity is not the distinguishing factor. Population density depends on individuals counted relative to the area sampled.","Correct: dispersion describes the spacing pattern of individuals.","Using hectares in both calculations makes the density units comparable, but the numerical densities still depend on each plot's count divided by its own area."),1),
                check("bio-pop-24","A plant species contributes the greatest percentage cover in a vegetation survey. What does this indicate when dominance is being measured by cover?",
                    listOf("It has the greatest number of species","It is dominant by percentage cover in the sampled community","It must have the largest individual plants","It necessarily has the greatest population density by every possible measure"),
                    1,"The species has the greatest share of ground cover in the sample, so it is dominant by the stated cover measure; this does not prove it leads every other measure.",
                    listOf("A species does not become dominant because it has the greatest number of species; dominance compares the contribution of species within a community.","Correct: the survey defines dominance using percentage cover, so the greatest cover identifies the dominant species by that measure.","Percentage cover measures the fraction of ground covered, not the height or size of each individual plant.","Dominance depends on the measure selected. Greatest cover does not automatically mean greatest numerical density or biomass."),1),
                check("bio-pop-25","A quadrat is divided into 100 equal grid cells. The vertical projection of one plant species covers 28 cells. What is its estimated percentage cover?",
                    listOf("28%","72%","3.57%","100%"),
                    0,"Percentage cover = (occupied grid cells ÷ total grid cells) × 100 = (28 ÷ 100) × 100 = 28%.",
                    listOf("Correct: 28 of the 100 equal cells are occupied, so the estimated cover is 28%.","72% is the percentage of cells not occupied by this species (100 − 28), not its cover.","3.57% results from dividing 100 by 28 and does not express the occupied fraction of the quadrat.","100% would mean that the species covers all 100 grid cells, which is not what the observation shows."),1),
                check("bio-pop-26","Two students estimate the percentage cover of the same plant species in quadrats. Which method is most likely to make their grid estimates repeatable?",
                    listOf("Each student counts whichever cells look mostly green","They count a cell as occupied only when the vertical projection covers its centre, using the same grid size","One student counts only cells touching the quadrat edge","They change the grid size between quadrats without adjusting the denominator"),
                    1,"A defined cell-centre rule and the same grid size make the scoring procedure consistent and repeatable.",
                    listOf("‘Mostly green’ is subjective and may lead to different decisions by different observers.","Correct: a clearly stated cell-centre rule and consistent grid size reduce observer variation and keep the denominator comparable.","Counting only edge cells is a biased subset of the quadrat and does not estimate total cover.","Changing grid size changes the denominator and sampling resolution, making results less directly comparable."),1)
            )
        ),
        JambDeepObjective(
            "Explain population change and regulation, including human population growth, overcrowding, competition, niche differentiation and interactions between biotic and abiotic factors.",
            listOf(
                JambDeepPoint(
                    "The four processes that change population size",
                    """A population increases when individuals are added by births or immigration. Births (natality) are new individuals produced within the population. Immigration is the movement of individuals into it. A population decreases when individuals are removed by deaths (mortality) or emigration, which is movement out of the defined area.

A simple population balance over a stated interval is:

Change in population size = (births + immigration) − (deaths + emigration)

If a population begins with 500 individuals and experiences 80 births, 25 immigrants, 40 deaths and 15 emigrants, its final size is 500 + 80 + 25 − 40 − 15 = 550. This assumes the four counts refer to the same interval and the same population boundary. The equation is a bookkeeping relationship; it does not by itself explain why each process occurred.

Rates are often more useful than raw counts when comparing populations of different sizes. A birth rate or death rate should be interpreted with its denominator and time interval clearly stated.""",
                    "A village pond starts with 200 fish. During one season there are 35 births, 12 fish enter from a connected channel, 20 die and 7 leave. Final population = 200 + 35 + 12 − 20 − 7 = 220 fish.",
                    "Immigration adds individuals; emigration removes them. Do not confuse these with births and deaths, which occur within the population."
                ),
                JambDeepPoint(
                    "Biotic, abiotic and density-related regulating factors",
                    """Biotic factors arise from living organisms. They include food availability, pests, disease, predation, competition and reproductive ability. Parasites, pollinators and prey availability can also affect survival or reproduction. Abiotic factors are non-living conditions, including temperature, available space, light intensity, rainfall, topography, atmospheric or water pressure, pH, salinity and oxygen concentration. The importance of each factor depends on the organism and habitat.

A density-dependent factor has an effect that commonly becomes stronger as population density increases. Disease transmission and competition often intensify when individuals are crowded. Density-independent events, such as severe storms or some extreme temperature events, can affect sparse and dense populations, although the damage may still vary with habitat and organism.

A limiting factor restricts population growth, distribution or abundance. Several factors may act together or change in importance across seasons and locations. Do not treat biotic and abiotic influences as isolated: rainfall affects plant growth and food supply, while the abundance of herbivores affects vegetation and competition among plants.""",
                    "A prolonged fall in rainfall can reduce plant growth and food for herbivores; reduced food may lower survival and reproduction, while animals gathering around remaining water can experience greater competition and disease transmission.",
                    "Name the actual factor and explain its effect on survival, reproduction or movement. Distinguish a living influence from a physical or chemical condition."
                ),
                JambDeepPoint(
                    "Human population change and consequences of overcrowding",
                    """Rapid human population change can result from the balance between births, deaths and migration. A high birth rate, a large proportion of people entering reproductive ages, improved survival and reduced death rates can increase population size. Better healthcare, vaccination, nutrition, safe water and sanitation may reduce mortality. Immigration can increase the population of a town or region, while emigration reduces the population of the place people leave. The relative contribution of each factor depends on the population's age structure, fertility, health and movement.

Overcrowding occurs when the number of people in a place places excessive pressure on available living space, housing, water, food, sanitation, transport and public services. Consequences can include competition for scarce resources, poor housing, inadequate waste disposal, faster transmission of some infectious diseases where contact and sanitation risks increase, pressure on schools and health facilities, pollution and the conversion of natural habitats for settlement. High density alone does not prove overcrowding: planning, infrastructure, resource distribution and living conditions also matter.

Population growth can therefore create serious problems when essential services and resource management do not keep pace. Measures include effective urban and regional planning, accessible education and healthcare, safe water, sanitation, housing, environmental protection and informed reproductive-health services.""",
                    "If a town's population rises faster than its water supply, housing and sewage systems expand, households may share limited facilities and waste may be poorly managed; the problem is overcrowding relative to infrastructure, not population size alone.",
                    "Explain demographic causes and link each consequence to pressure on space, resources, services or disease transmission. Do not assume every densely populated settlement is automatically overcrowded."
                ),
                JambDeepPoint(
                    "Intra-specific and inter-specific competition, niche differentiation and succession",
                    """Competition occurs when organisms require the same limited resource, such as food, water, light, minerals, space, shelter or mates. Intra-specific competition is between individuals of the same species. It can intensify as a population increases, especially when food or space is limited. Inter-specific competition occurs between individuals of different species whose resource requirements overlap. Competition can reduce growth, survival or reproductive success and can therefore influence population size.

Niche differentiation reduces direct competition when species use resources in different ways, places or times. For example, two bird species may feed on insects in different parts of the same tree, or plants may obtain water from different soil depths. This resource partitioning reduces overlap; it does not mean that all competition disappears. If two species depend on exactly the same limiting resource in the same way, one may suppress the other under particular conditions.

Competition also contributes to succession. As pioneer plants modify soil, shade and moisture, later species with different resource requirements may establish. Competition for light, water, minerals and space then helps shape which plants become more abundant. Succession is not caused by competition alone: dispersal, soil development, climate, disturbance and other interactions also influence the sequence.""",
                    "Seedlings of one tree species may compete strongly with one another for light and water, while two bird species feeding in different canopy zones can reduce inter-specific competition through niche differentiation.",
                    "Use the words intra-specific and inter-specific precisely. Explain niche differentiation as reduced overlap in resource use, and treat competition as one influence on succession rather than its only cause."
                ),
                JambDeepPoint(
                    "Interactions between biotic and abiotic population factors",
                    """Population size is affected by interacting living and non-living factors. Biotic influences include food supply, pests, disease, predation, competition and reproductive ability. Abiotic influences include temperature, available space, light, rainfall, topography, atmospheric or water pressure and pH. The same factor may affect different species differently, and a change in one factor can alter several others.

Drought illustrates these interactions. Reduced rainfall lowers water availability and can reduce plant growth. Herbivores may then face food shortages, while animals may gather around the remaining water sources. Concentration in a smaller area can intensify competition for food and space and increase contact between individuals, which may favour transmission of some infectious diseases. Reduced food and water can also lower survival and reproductive success. The population response is therefore produced by a chain of linked abiotic and biotic effects, not by rainfall acting in isolation.

When explaining a population change, identify the initial abiotic or biotic factor, describe the intermediate effects and connect them to births, deaths, immigration or emigration.""",
                    "During a drought, reduced rainfall can lower grass production, leaving grazing animals with less food and water. Competition may increase around remaining resources, and disease transmission may rise if animals become crowded.",
                    "Trace the cause-and-effect chain from the physical or chemical condition to food, competition, disease, survival or reproduction; avoid treating interacting factors as independent."
                )
            ),
            listOf(
                "Births and immigration add individuals; deaths and emigration remove them.",
                "A population balance calculation must use counts from the same time interval and defined area.",
                "Density-dependent effects often intensify with crowding; density-independent events can affect sparse and dense populations.",
                "Human population growth can outpace housing, water, sanitation and other services; overcrowding depends on pressure relative to available resources and infrastructure.",
                "Intraspecific competition occurs within one species; interspecific competition occurs between species. Niche differentiation can reduce, but does not necessarily eliminate, competition.",
                "Biotic and abiotic factors interact: drought can reduce food and water, concentrate organisms in smaller areas and increase competition or disease transmission."
            ),
            listOf(
                check("bio-pop-04","A population has 320 individuals. During a month, 45 are born, 10 immigrate, 30 die and 5 emigrate. What is the population at the end of the month?",
                    listOf("330","340","350","370"),1,
                    "Final size = 320 + 45 + 10 − 30 − 5 = 340 individuals.",
                    listOf("Population change must include births and immigration as additions, and deaths and emigration as losses. Omitting a movement term gives an incorrect net change.","Correct: add births and immigration, then subtract deaths and emigration.","To calculate net population change, subtract both deaths and emigration from the sum of births and immigration. Each term represents a distinct addition or loss.","This adds all four flows instead of subtracting deaths and emigration."),0),
                check("bio-pop-05","Which situation is the clearest example of immigration?",
                    listOf("Young fish are born in a pond","Fish die after oxygen levels fall","Adult frogs move from a nearby marsh into a pond","Frogs leave a pond to breed elsewhere"),
                    2,"Immigration is movement into the population's defined area.",
                    listOf("Natality is the addition of new individuals through births within the population. Immigration occurs when individuals enter from another area.","Mortality is the loss of individuals through death. It reduces population size, whereas natality adds new individuals through reproduction.","Correct: individuals enter the defined pond population.","Emigration is movement out of the defined population area. Immigration is movement into that area, so the direction of movement determines the correct term."),0),
                check("bio-pop-06","A disease spreads more rapidly in a very crowded rodent colony than in a sparse colony. The disease is acting mainly as which type of factor?",
                    listOf("Density-dependent biotic factor","Density-independent abiotic factor","Density-independent biotic factor in every circumstance","An immigration factor"),
                    0,"Disease is biotic, and transmission can increase with crowding, making it density-dependent in this example.",
                    listOf("Correct: it is caused by a living pathogen and its effect increases with density.","The pathogen is biotic, not abiotic, and the stated effect varies with density.","The question explicitly links the effect to crowding, so it is not density-independent here.","Immigration is movement into a population and is not the disease mechanism."),1),
                check("bio-pop-20","Which situation best explains how rapid human population growth can produce overcrowding?",
                    listOf("The number of people rises faster than housing, water, sanitation and other services can expand","The birth rate is low while deaths consistently exceed births","Population density always falls when people migrate into a city","Overcrowding is determined only by the number of different species in an area"),
                    0,"When population growth outpaces available space, housing and essential services, more people share limited facilities and overcrowding can result.",
                    listOf("Correct: rapid growth can place pressure on space, housing, water and sanitation when infrastructure does not expand at a similar rate.","A sustained excess of deaths over births would tend to reduce population size unless immigration more than compensates; it does not by itself explain rapid growth.","Migration into a city adds people to its defined population and can increase density, especially when the built area and services do not expand.","Human overcrowding concerns the number of people relative to available space, resources and services; the number of species is not its defining measure."),2),
                check("bio-pop-21","Two bird species feed on insects in the same tree. One mainly feeds among upper leaves while the other searches lower branches. Which idea best explains how this can reduce competition?",
                    listOf("Competitive exclusion","Niche differentiation","Emigration","Density-independent mortality"),
                    1,"Niche differentiation occurs when species use different parts of a habitat, resources or feeding times, reducing direct overlap and interspecific competition.",
                    listOf("Competitive exclusion describes one competitor suppressing or displacing another from a shared limiting resource; the example instead shows resource partitioning.","Correct: using different feeding zones reduces overlap in resource use.","Emigration is movement out of a population's defined area, not the division of resource use between species.","Density-independent mortality is death caused by factors whose effect does not depend on population density; it does not explain different feeding zones."),3),
                check("bio-pop-22","During a prolonged drought, plant growth falls and animals gather around the few remaining water sources. Which explanation best describes the interaction of factors?",
                    listOf("An abiotic water shortage changes food availability and crowding, which can intensify biotic competition and disease spread","A biotic factor changes rainfall into an abiotic factor","Drought affects only plants and cannot influence animal populations","Competition is abiotic because it occurs when resources are scarce"),
                    0,"Drought is an abiotic stress that can reduce plant food and water; concentration around remaining resources can intensify competition and contact-dependent disease among animals.",
                    listOf("Correct: the physical water shortage changes resources and spatial crowding, which then alters competition and disease transmission among living organisms.","Rainfall remains an abiotic factor. Organisms may influence local conditions, but they do not turn rainfall itself into a biotic factor.","Reduced plant growth can affect herbivore food supply, body condition, reproduction and survival; drought can therefore influence animal populations indirectly.","Competition is a biotic interaction between organisms, even when scarcity of an abiotic resource such as water triggers it."),4),
                check("bio-pop-27","Which condition is most likely to intensify competition among individuals of the same plant species?",
                    listOf("Light, water and mineral nutrients are abundant relative to the number of plants","Many plants depend on the same limited light, water, mineral nutrients and growing space","Each plant occupies a separate habitat and uses resources that are not limiting","The plants experience no overlap in their requirements for resources"),
                    1,"Competition becomes stronger when individuals require the same resource and that resource is limited; crowding can increase overlap in demand for light, water, minerals and space.",
                    listOf("When resources are abundant relative to demand, individuals are less likely to restrict one another's access, so this condition does not best explain intensified competition.","Correct: shared demand for limited resources such as light, water, minerals and space creates competition among individuals of the same species.","Separate habitats and non-limiting resources reduce direct overlap, so they are unlikely to intensify competition within the population.","When resource requirements do not overlap, individuals are less likely to compete directly for the same limiting resource."),3),
                check("bio-pop-28","Which group contains only biotic factors that can affect the size of a population?",
                    listOf("Food availability, pests, disease, predation and reproductive ability","Temperature, rainfall, light intensity, pH and topography","Pressure, soil moisture, salinity, light and wind","Rainfall, disease, temperature, food supply and soil pH"),
                    0,"Food supply, pests, pathogens, predators and reproductive ability are all biological influences on survival or the production of offspring.",
                    listOf("Correct: each item is associated with living organisms or their biological activity and can alter survival or reproduction.","Temperature, rainfall, light, pH and topography describe non-living environmental conditions, so this is an abiotic group.","Pressure, soil moisture, salinity, light and wind are physical or chemical environmental conditions rather than living influences.","This option mixes biotic factors such as disease and food with abiotic factors such as rainfall, temperature and pH."),1),
                check("bio-pop-29","Which group contains only abiotic factors that may affect population size?",
                    listOf("Predation, competition, pests and reproductive ability","Temperature, light intensity, rainfall, topography, pressure and pH","Food supply, disease, rainfall and predation","Parasitism, disease, competition and food availability"),
                    1,"Temperature, light, rainfall, topography, pressure and pH are non-living environmental conditions that can influence survival, reproduction and distribution.",
                    listOf("Predation, competition and pests involve living organisms; reproductive ability is also a biological characteristic, so this group is biotic rather than abiotic.","Correct: each listed factor is a physical or chemical condition of the environment, not a living organism or interaction.","Food supply and predation are biotic influences, even though rainfall is abiotic; therefore the group mixes different factor types.","Parasitism, disease, competition and food availability arise from living organisms or their interactions and are biotic influences."),1),
                check("bio-pop-30","A population of one rodent species increases rapidly in a field where food and nesting space are limited. Disease also spreads more quickly as the animals crowd together. Which explanation best links these observations?",
                    listOf("The larger population removes all abiotic influences from the habitat","Intraspecific competition for limited food and space can intensify, while crowding may increase transmission of density-dependent disease","Disease is an abiotic factor and cannot be affected by population density","Food shortage and limited space always increase birth rate and prevent emigration"),
                    1,"As numbers rise, individuals of the same species compete more strongly for limited food and space; crowding can also increase contact and transmission of some infectious diseases.",
                    listOf("Population growth does not remove temperature, water, soil or other abiotic influences; living and non-living factors continue to interact.","Correct: this links population increase to intraspecific competition for scarce resources and to greater disease transmission under crowded conditions.","Disease is caused by pathogens and is therefore biotic; transmission of some diseases can become more frequent as contact rates rise with density.","Food shortage and limited space can reduce survival or reproduction and may encourage movement; they do not automatically increase births or prevent emigration."),3)
            )
        ),
        JambDeepObjective(
            "Estimate population abundance using appropriate field-sampling methods and calculate population density and mark–release–recapture estimates.",
            listOf(
                JambDeepPoint(
                    "Quadrat sampling: density, frequency and percentage cover",
                    """A quadrat is a frame of known area used to sample organisms that are stationary or move slowly, especially plants and some small animals. To estimate density, place quadrats at randomly selected positions, count the target organisms in each, calculate the mean number per quadrat and scale by the quadrat area if a per-square-metre estimate is required.

For example, if five 1 m² quadrats contain 4, 6, 5, 3 and 7 seedlings, the total is 25 and the mean is 5 seedlings per quadrat. Because each quadrat is 1 m², the estimated density is 5 seedlings m⁻². If quadrats are 0.5 m², the mean count must be divided by 0.5 m² to express density per square metre.

Frequency is the percentage of sampled quadrats in which a species occurs: (number of quadrats containing the species ÷ total quadrats) × 100. Percentage cover estimates the proportion of ground covered by the species. Frequency, density and cover measure different properties and should not be used interchangeably.""",
                    "A plant occurs in 12 of 20 quadrats. Its frequency is (12 ÷ 20) × 100 = 60%. This does not mean that it covers 60% of the ground.",
                    "Random placement reduces selection bias. Use a suitable quadrat size, repeat samples and report the area and method."
                ),
                JambDeepPoint(
                    "Mark–release–recapture for mobile animals",
                    """Mark–release–recapture can estimate the size of a population of mobile animals that cannot all be counted directly. First capture and harmlessly mark M individuals, then release them and allow them to mix with the population. Later capture C individuals and record R marked individuals in the second sample.

The Lincoln–Petersen estimate is:

Estimated population (N) = (M × C) ÷ R

If 40 animals are marked and released, a later sample contains 50 animals of which 10 are marked, N = (40 × 50) ÷ 10 = 200. The estimate becomes unreliable if the mark is lost, affects survival, changes the chance of capture, or if marked animals do not mix fully. Births, deaths, immigration and emigration between samples can also bias the estimate. A very small recapture number produces a highly uncertain estimate.

Use ethical, species-appropriate marking and handling. The method estimates abundance under assumptions; it does not provide an exact census count.""",
                    "If M = 30, C = 40 and R = 6, estimated N = (30 × 40) ÷ 6 = 200 individuals.",
                    "R is the number of marked animals in the second sample, not the total number recaptured. State the estimate as an estimate, not an exact count."
                )
            ),
            listOf(
                "Quadrats are appropriate for stationary or slow-moving organisms; they are not a direct census of fast-moving animals.",
                "Frequency is the percentage of quadrats occupied; density is individuals per unit area; cover is the area proportion occupied.",
                "Mark–release–recapture assumes marks persist, do not affect animals, and marked individuals mix before the second sample."
            ),
            listOf(
                check("bio-pop-07","A student finds a plant species in 15 out of 25 quadrats. What is its frequency?",
                    listOf("15%","25%","40%","60%"),3,
                    "Frequency = (15 ÷ 25) × 100 = 60%.",
                    listOf("Fifteen is the number of quadrats in which the species was found. Percentage frequency expresses this as a proportion of all sampled quadrats multiplied by 100.","Twenty-five is the total number of quadrats examined. It is the denominator in the frequency calculation, not the final percentage value.","Percentage frequency is calculated as occupied quadrats ÷ total quadrats × 100. Substituting 15 and 25 gives 60%, not the stated alternative.","Correct: 15 ÷ 25 × 100 = 60%."),0),
                check("bio-pop-08","Five 0.5 m² quadrats contain a total of 20 seedlings. What is the mean estimated density per square metre?",
                    listOf("4 seedlings m⁻²","8 seedlings m⁻²","10 seedlings m⁻²","20 seedlings m⁻²"),
                    1,"Mean count per quadrat = 20 ÷ 5 = 4 seedlings. Each quadrat is 0.5 m², so density = 4 ÷ 0.5 = 8 seedlings m⁻².",
                    listOf("This is the mean number per quadrat but not adjusted for the quadrat area of 0.5 m².","Correct: 4 seedlings per 0.5 m² is 8 seedlings per square metre.","The density calculation must divide the total individuals by the total area sampled. Doubling the correct result would count the same sampled area or individuals twice.","A total count across five quadrats gives abundance in the sample. Density requires dividing by the combined area of those quadrats and stating individuals per unit area."),1),
                check("bio-pop-09","In a mark–release–recapture study, 50 animals are marked and released. A second sample contains 40 animals, 10 of which are marked. Estimate the population.",
                    listOf("100","150","200","250"),2,
                    "N = (M × C) ÷ R = (50 × 40) ÷ 10 = 200 animals.",
                    listOf("This is half the estimate because the recaptured marked fraction is 10/40.","The Lincoln–Petersen estimate uses the first capture, second capture and marked individuals recaptured: estimated population = (first sample × second sample) ÷ marked recaptures.","Correct: 2,000 ÷ 10 = 200 animals.","The Lincoln–Petersen estimate depends on the number of marked individuals recaptured as the denominator. Using a smaller or unrelated denominator can inflate the estimate."),1),
                check("bio-pop-10","Which condition is essential for a reasonably reliable mark–release–recapture estimate?",
                    listOf("Marked animals must become easier for predators to catch","The mark must remain visible and must not alter survival or recapture chance","All animals must remain in one corner of the habitat","The second sample must contain no marked animals"),
                    1,"Marks must persist and should not affect survival, behaviour or the probability of recapture; marked animals should mix back into the population.",
                    listOf("A mark that increases predation changes survival and biases the estimate.","Correct: stable, harmless marks and representative mixing are key assumptions.","Animals concentrated in one corner would undermine representative mixing and sampling.","If no marked animals are recaptured, the estimator cannot provide a meaningful finite estimate."),1)
            )
        ),
        JambDeepObjective(
            "Describe exponential and logistic population growth, interpret their curves and explain carrying capacity and limiting resources.",
            listOf(
                JambDeepPoint(
                    "Exponential growth and the J-shaped curve",
                    """When resources are abundant and environmental resistance is low, a population may grow at an accelerating rate. Each reproducing generation adds individuals that can also reproduce, producing exponential growth. A graph of population size against time has a J-shaped pattern: growth begins slowly when the population is small and becomes increasingly rapid as numbers rise.

The model assumes conditions remain favourable and resources do not become limiting. It is therefore most useful over short periods or in newly colonising populations. No natural population can increase exponentially forever in a finite habitat. Food, water, space, disease, predators and other constraints eventually alter the rate of growth.

When interpreting a graph, distinguish the number of individuals from the rate of increase. A steepening curve means the population is increasing faster, not merely that it is large.""",
                    "A small population of bacteria supplied with abundant nutrients may show near-exponential growth for a limited period before nutrients become depleted and waste products accumulate.",
                    "A J-shaped curve represents accelerating increase under idealised conditions; it is not a claim that unlimited growth can continue indefinitely."
                ),
                JambDeepPoint(
                    "Logistic growth, environmental resistance and carrying capacity",
                    """Logistic growth is an S-shaped model. A population may first grow slowly, then rapidly, but growth slows as resources become limiting. It eventually fluctuates around a level the environment can support over time. This level is called carrying capacity (K).

Environmental resistance is the combined effect of limiting conditions that prevent a population from continuing its potential growth. Competition for food and space, disease, predation, drought and other pressures may increase as density rises. Carrying capacity is not necessarily constant: rainfall, habitat destruction, restoration, food supply and seasonal conditions can raise or lower it.

On a logistic curve, the early phase is slow, the middle phase is rapid, and the later phase decelerates as the population approaches K. The population size at carrying capacity is not the same as the maximum possible birth rate. Real populations often overshoot, decline or fluctuate rather than settle smoothly at one exact value.""",
                    "If a wetland can support about 800 breeding birds under current food and nesting conditions, 800 is an estimated carrying capacity. Habitat restoration may raise it; severe pollution may lower it.",
                    "Carrying capacity is the supportable population under prevailing conditions, not a fixed property of the species."
                )
            ),
            listOf(
                "Exponential growth is commonly represented by a J-shaped curve; logistic growth by an S-shaped curve.",
                "A steep curve indicates a high rate of increase; do not confuse growth rate with population size.",
                "Carrying capacity changes when environmental conditions and resources change."
            ),
            listOf(
                check("bio-pop-11","Which condition most strongly favours exponential population growth?",
                    listOf("Resources are abundant and environmental resistance is low","Food is scarce and disease transmission is high","The population has reached carrying capacity","Deaths consistently exceed births"),
                    0,"Exponential growth is most likely when resources are abundant and constraints are temporarily weak.",
                    listOf("Correct: favourable resources and low resistance allow accelerating growth.","Limited food, water, space, disease and competition can reduce survival or reproduction as density rises. These density-dependent factors can slow population growth.","At carrying capacity, logistic growth slows as environmental resistance balances growth.","If deaths exceed births and there is no compensating immigration, the population declines."),0),
                check("bio-pop-12","Which graph shape is most closely associated with logistic population growth?",
                    listOf("A straight horizontal line from the beginning","A J-shaped curve that accelerates continuously","An S-shaped curve that levels near carrying capacity","A steadily declining curve"),
                    2,"Logistic growth accelerates initially and then slows as the population approaches carrying capacity, producing an S-shaped curve.",
                    listOf("A horizontal line shows no net population change, not the usual logistic pattern.","Exponential growth produces a J-shaped curve when resources are effectively unlimited. Logistic growth slows as limiting factors act and approaches carrying capacity.","Correct: the curve levels as environmental resistance increases near carrying capacity.","A declining curve represents population decrease, not logistic growth."),1),
                check("bio-pop-13","A prolonged drought reduces food and water in a habitat. What is the most likely immediate effect on its carrying capacity for herbivores?",
                    listOf("It increases because competition becomes stronger","It decreases because fewer resources can be supported","It remains permanently unchanged","It becomes equal to the number of predators"),
                    1,"Carrying capacity depends on available resources; drought can reduce food and water and therefore lower the number of herbivores supportable over time.",
                    listOf("Stronger competition does not increase the number the habitat can support.","Correct: reduced resources lower carrying capacity under the drought conditions.","Carrying capacity changes with environmental conditions and is not permanently fixed.","Carrying capacity is the maximum population size an environment can sustain over time with available resources. Predator abundance may affect population size but does not define carrying capacity."),1)
            )
        ),
        JambDeepObjective(
            "Explain ecological succession, identify pioneer and later communities, and distinguish primary from secondary succession.",
            listOf(
                JambDeepPoint(
                    "Succession and the sequence of community change",
                    """Ecological succession is the process by which the species composition and structure of a community change over time. It often begins when organisms colonise a newly available or disturbed habitat. The first successful colonisers are called pioneer species. Their growth and activity can alter conditions by adding organic matter, trapping particles, changing shade, stabilising substrate or modifying moisture.

A sequence of communities through succession is called a sere, and each intermediate community is a seral stage. In a simplified plant-succession sequence on suitable land, pioneer organisms and grasses may be followed by herbs, shrubs and increasingly established trees. As vegetation develops, soil depth, nutrient availability, shade, humidity and competition for light, water, space and minerals change. Species that establish successfully at one stage may be replaced or become less abundant as the habitat changes.

Under relatively stable climatic and soil conditions, succession may approach a climax community: a mature plant community in which composition is comparatively stable over time. This is the syllabus model of a climax stage of stability, not a claim that every ecosystem reaches one permanent endpoint. Disturbance, climate change, grazing, fire, flooding and human activity can redirect succession or maintain a different community. Competition contributes to changes in species composition, but it acts alongside soil development, dispersal, disturbance and abiotic conditions.""",
                    "On suitable land after cultivation stops, grasses and herbs may establish first, followed by shrubs and trees; as canopy cover increases, competition for light changes which plants can persist.",
                    "Trace the sequence from pioneer and seral communities towards a comparatively stable climax community, but do not assume that every habitat follows one fixed pathway."
                ),
                JambDeepPoint(
                    "Primary succession compared with secondary succession",
                    """Primary succession begins on a newly exposed surface where developed soil is absent, such as bare rock exposed by retreating ice or a new volcanic surface. Colonisation and soil development may be slow because organisms must establish on a substrate with little organic matter. Weathering, trapped dust, dead organisms and decomposition gradually contribute to soil formation.

Secondary succession follows disturbance where soil remains, for example on an abandoned farm, after some fires or after vegetation is cleared without removing the soil. Seeds, roots, microorganisms, nutrients and soil structure may survive. These remnants often allow recolonisation to proceed faster than primary succession, although the speed depends on disturbance severity, climate and nearby seed sources.

The decisive distinction is the starting condition of the substrate, especially whether developed soil remains. A fire does not automatically cause primary succession: if soil survives, the recovery is generally secondary succession.""",
                    "Bare rock newly exposed by a receding glacier is a primary-succession setting. An abandoned cultivated field with retained topsoil is a secondary-succession setting.",
                    "Do not classify succession by the disturbance name alone. Ask whether soil and biological legacies remain."
                )
            ),
            listOf(
                "Pioneer species colonise early and can modify the habitat for later organisms.",
                "Primary succession begins without developed soil; secondary succession begins where soil remains after disturbance.",
                "Succession does not always end in one inevitable climax community; disturbance and climate can redirect it."
            ),
            listOf(
                check("bio-pop-14","What is meant by ecological succession?",
                    listOf("The daily movement of individuals between feeding sites","A permanent increase in the number of one species only","A change in community composition and structure over time","The seasonal migration of all organisms in a habitat"),
                    2,"Succession is a directional process of community change over time, often involving colonisation and changes in environmental conditions.",
                    listOf("Succession is a directional change in community composition over time, often as species colonise and replace one another. Daily movement by animals is not succession.","Succession involves changes in community composition, not only an increase in one species.","Correct: the definition concerns change in community composition and structure over time.","Migration may influence communities but is not itself the definition of succession."),0),
                check("bio-pop-15","A new volcanic surface is exposed as bare rock with no developed soil. Which process is most likely to begin?",
                    listOf("Secondary succession because all disturbances produce soil","Primary succession involving pioneer colonisers","No succession because plants cannot colonise rock","Only population growth, not community change"),
                    1,"Bare rock without developed soil is a typical starting condition for primary succession.",
                    listOf("Secondary succession requires soil or biological legacies to remain; the question states that developed soil is absent.","Correct: pioneer organisms can colonise the substrate and contribute to soil development.","Lichens and some microorganisms can colonise exposed rock, contribute organic acids and trap particles. Their activity helps weather the surface and prepares conditions for later plants.","Succession is community change and can involve colonisation by multiple populations."),1),
                check("bio-pop-16","A cultivated field is abandoned after harvest. The topsoil, seeds and some roots remain. Which succession is expected?",
                    listOf("Primary succession because cultivation occurred","Secondary succession because soil and biological legacies remain","No succession because the field was previously farmed","Aquatic succession because the soil is exposed"),
                    1,"Secondary succession occurs after disturbance where soil and often seeds, roots or microorganisms remain.",
                    listOf("The previous cultivation does not remove the soil condition that distinguishes secondary succession.","Correct: retained topsoil and biological legacies support recolonisation.","Secondary succession can occur on an abandoned field because soil remains after cultivation. Grasses, herbs, shrubs and eventually other communities may establish over time.","An abandoned field with exposed soil remains a terrestrial habitat. Aquatic succession occurs in water bodies such as ponds and lakes, not simply wherever moisture is present."),1),
                check("bio-pop-23","Which statement best describes succession towards a relatively stable climax plant community?",
                    listOf("Every habitat follows an identical sequence regardless of climate or disturbance","Pioneer and later seral communities change as conditions and competition change; a mature community may become comparatively stable","The climax stage is reached as soon as the first pioneer species appears","Competition has no influence on which plant species establish during succession"),
                    1,"As the habitat changes, successive plant communities establish; under relatively stable conditions a mature climax community may become comparatively stable, although disturbance can redirect the sequence.",
                    listOf("Successional pathways depend on climate, soil, species available and disturbance; there is no identical sequence for every habitat.","Correct: the sequence involves changing seral communities and may approach a comparatively stable climax stage.","Pioneer species are early colonisers. Their arrival marks the beginning of succession, not the climax stage.","Competition for light, water, space and nutrients can influence establishment and persistence, although it is only one of several processes shaping succession."),0)
            )
        ),
        JambDeepObjective(
            "Interpret population and succession evidence, and explain how disturbance and management alter ecological communities.",
            listOf(
                JambDeepPoint(
                    "Reading population data and ecological graphs",
                    """Population data must be interpreted with attention to the sampling method, units, time interval and uncertainty. A line graph of population size against time shows abundance trends; the slope indicates the rate and direction of change. A steep upward slope means rapid increase, a flat section indicates little net change, and a downward slope indicates decline. If the vertical axis is density rather than total size, retain the stated area or volume unit.

When comparing two populations, check whether both were sampled with comparable effort and methods. A larger count may reflect a larger sample area rather than a denser population. Seasonal counts may be affected by breeding, migration, dormancy or detectability. Correlation between a factor and population change does not alone prove causation; consider alternative explanations and the timing of events.

Succession diagrams and field records should be read as evidence of changing species composition, cover, soil or habitat structure. Do not infer that every later stage must contain more species or greater biomass unless the data show it.""",
                    "If a graph shows density rising from 5 to 15 plants m⁻² over three months, the net increase is 10 plants m⁻². The graph does not show total plant number unless the sampled area is also known.",
                    "Read axis labels, units, scale and sampling interval before describing a trend."
                ),
                JambDeepPoint(
                    "Disturbance, conservation and management",
                    """Disturbance is an event that changes the structure or resources of a community. Examples include fire, flooding, drought, storms, cultivation, logging, pollution and invasive species. Its effect depends on intensity, frequency, duration, timing and the resilience of the ecosystem. Some disturbance removes organisms but leaves soil and seeds, allowing secondary succession; severe disturbance that removes soil may reset succession more fundamentally.

Management should address the cause of ecological decline. Measures may include habitat protection, restoration of native vegetation, sustainable grazing, erosion control, pollution prevention, regulated harvesting, invasive-species management and protection of breeding sites. Monitoring before and after intervention helps determine whether population density, species composition or habitat condition has improved.

There is no single management action suitable for every ecosystem. For example, fire may be a natural process in some savanna systems, while uncontrolled burning can damage other habitats. Decisions should be based on local ecology and evidence rather than assuming that all disturbance is harmful or all disturbance is beneficial.""",
                    "Restoring native vegetation on an eroded slope can reduce soil loss, improve habitat structure and support recolonisation. Monitoring plant cover and soil stability can test whether the restoration is working.",
                    "Distinguish the cause of disturbance from the response. Explain how a proposed management action addresses the identified limiting factor."
                )
            ),
            listOf(
                "A graph's slope describes rate of change; axis labels and units determine what is being measured.",
                "A larger sample count does not necessarily mean greater density if sampling areas differ.",
                "Management must be matched to the ecosystem and the cause of decline; disturbance is not always uniformly harmful."
            ),
            listOf(
                check("bio-pop-17","A population-density graph rises steeply between May and June. What does the steep upward slope indicate?",
                    listOf("The population is declining rapidly","The population density is increasing rapidly","The population has reached zero","The carrying capacity has necessarily doubled"),
                    1,"The positive, steep slope indicates a rapid increase in the measured density over that interval.",
                    listOf("A downward-sloping population graph shows that the measured population size or density is decreasing over the stated interval, not increasing or remaining stable.","Correct: the steep upward slope shows rapid increase.","A steep rise is inconsistent with a density of zero throughout the interval.","A population graph alone does not prove that carrying capacity has doubled."),0),
                check("bio-pop-18","A researcher counts 60 plants in a 10 m² plot and 90 plants in a 30 m² plot. Which plot has the greater density?",
                    listOf("The 10 m² plot, at 6 plants m⁻²","The 30 m² plot, at 3 plants m⁻²","Both have equal density","The comparison is impossible because the counts differ"),
                    0,"The first plot has 60 ÷ 10 = 6 plants m⁻²; the second has 90 ÷ 30 = 3 plants m⁻².",
                    listOf("Correct: 6 plants per square metre is greater than 3 plants per square metre.","The second plot's density is 90 ÷ 30 = 3 plants m⁻², not the greater value.","Density is individuals divided by area. Values of 6 and 3 plants per square metre differ by a factor of two, so the populations do not have equal density.","When both counts and sampled areas are known, calculate individuals per square metre for each plot. Only then can their population densities be compared fairly."),1),
                check("bio-pop-19","A conservation team finds that overgrazing is preventing tree seedlings from surviving. Which action most directly addresses the identified cause?",
                    listOf("Increase grazing intensity around seedlings","Remove all soil organisms from the site","Regulate grazing pressure and protect regenerating seedlings","Introduce unrelated exotic herbivores"),
                    2,"Reducing grazing pressure and protecting seedlings directly addresses browsing and trampling that prevent regeneration.",
                    listOf("If poor seedling survival is caused by water shortage, reducing available soil moisture would worsen the stress. An investigation should change the suspected limiting factor in a controlled way.","Soil organisms are not identified as the cause and are generally important to soil function.","Correct: controlled grazing and seedling protection address the pressure preventing regeneration.","Introducing more herbivores would likely increase grazing pressure and may create new ecological risks."),1)
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-populations") objectives else emptyList()
}
