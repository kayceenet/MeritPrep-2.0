package com.kaycee.meritprep

/** JAMB Biology ecology: interdependence, trophic relationships and nutrient cycling. */
internal object JambBiologyInteractionsContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Explain feeding relationships using food chains, food webs and trophic levels.",
            listOf(
                JambDeepPoint("Food chains and direction of energy transfer",
                    """A food chain is a sequence showing how food and energy pass from one organism to another through feeding. The arrow points from the organism eaten to the organism that eats it: it represents the direction of energy transfer, not simply who attacks whom. A typical grazing chain begins with a green plant (producer), followed by a herbivore (primary consumer), then a carnivore (secondary consumer). Some chains have further consumer levels. A detritus food chain begins with dead organic matter and involves decomposers or detritivores.

                    Producers are autotrophs that manufacture organic food, usually by photosynthesis. Consumers obtain organic material by feeding on other organisms. Decomposers such as bacteria and fungi secrete enzymes onto dead material and absorb soluble products, returning mineral nutrients to the environment. Detritivores ingest fragments of dead organic matter; they are not identical to decomposers.""",
                    "Grass → grasshopper → frog → snake shows energy passing from grass to the grasshopper, then to the frog and snake.",
                    "Read arrows from food to feeder. Identify the producer and each consumer level."),
                JambDeepPoint("Trophic levels and ecological pyramids",
                    """A trophic level is an organism's feeding position in a food chain. Producers occupy the first trophic level; primary consumers occupy the second; secondary consumers the third, and tertiary consumers the fourth. An organism may occupy different trophic levels in different food chains because its diet can vary. Omnivores feed at more than one level.

                    Energy transfer between trophic levels is inefficient. Organisms use much of the energy they assimilate for respiration, movement, maintenance and other metabolic activities; energy is also lost in waste and uneaten material. Consequently, less energy is usually available at higher trophic levels, supporting fewer organisms or less biomass. Ecological pyramids may represent numbers, biomass or energy. A pyramid of energy is always upright because energy available decreases at successive trophic levels; pyramids of numbers or biomass may be inverted in particular ecosystems.""",
                    "A tree may support many insects, so a pyramid of numbers can be inverted at the producer-consumer base even though the energy pyramid remains upright.",
                    "Do not assume every pyramid of numbers or biomass is upright. Energy pyramids are upright."),
                JambDeepPoint("Food webs and stability",
                    """A food web is a network of interconnected food chains. It gives a more realistic picture of feeding relationships because most organisms use more than one food source and may be eaten by several predators. Food webs can provide alternative pathways for energy transfer. If one food source becomes scarce, a consumer may survive by feeding on another available species, although this depends on its feeding adaptations and the structure of the web.

                    Removing or adding a species can have effects beyond that species. Removing a predator may allow its prey population to increase, which can intensify grazing or predation on organisms at lower levels. Removing a producer can reduce the energy entering the web. These indirect effects are called trophic cascades when changes at one trophic level influence other levels through feeding interactions.""",
                    "If a snake population falls, the rodent population may rise and consume more seeds, potentially reducing plant recruitment.",
                    "When interpreting a food web, trace all arrows connected to the affected organism before predicting population changes.")
            ),
            listOf("Arrows show energy transfer from food to feeder.", "A food web is interconnected chains, not a single linear chain.", "Only energy pyramids must always be upright."),
            listOf(
                JambDeepCheck("bio-interactions-01","In a food chain, an arrow points from",listOf("predator to prey","food organism to the organism that eats it","producer to the Sun","decomposer to soil only"),1,"The arrow represents the direction in which energy is transferred: from food to feeder."),
                JambDeepCheck("bio-interactions-02","The first trophic level is occupied by",listOf("primary consumers","secondary consumers","producers","decomposers only"),2,"Producers form the first trophic level because they introduce energy into the food chain."),
                JambDeepCheck("bio-interactions-03","Which ecological pyramid is always upright?",listOf("Pyramid of numbers","Pyramid of biomass","Pyramid of energy","All ecological pyramids"),2,"Energy is lost at each transfer, so energy available decreases at successive trophic levels."),
                JambDeepCheck("bio-interactions-04","A network of interconnected food chains is a",listOf("food web","biome","population","niche"),0,"A food web links multiple feeding pathways in an ecosystem.")
            )
        ),
        JambDeepObjective(
            "Describe competition, predation, parasitism, mutualism, commensalism and saprophytism.",
            listOf(
                JambDeepPoint("Competition and predation",
                    """Competition occurs when organisms require the same limited resource, such as food, light, water, space, nesting sites or mates. Intraspecific competition occurs among members of the same species; interspecific competition occurs between different species. Competition may reduce growth, survival or reproductive success. The competitive exclusion principle describes how two species occupying exactly the same niche and competing for a limiting resource cannot coexist indefinitely under stable conditions; in nature, species may reduce competition through resource partitioning.

                    Predation is an interaction in which one organism (the predator) captures and consumes another (the prey). Predation can regulate population sizes and influence adaptations such as camouflage, warning colouration, speed, spines and defensive chemicals. A predator-prey relationship does not mean the prey population always decreases continuously: both populations may fluctuate in response to food availability, reproduction, disease and environmental conditions.""",
                    "Two plant species competing for light in a dense forest show interspecific competition; a hawk catching a rat is predation.",
                    "Distinguish competition for a shared limited resource from predation, where one organism consumes another."),
                JambDeepPoint("Parasitism and commensalism",
                    """Parasitism is an association in which a parasite obtains food or shelter from a host and harms the host, usually without killing it immediately. Ectoparasites live on the host surface, for example ticks and lice; endoparasites live inside the host, for example tapeworms and some roundworms. Parasites often have adaptations for attachment, feeding, evading host defences and producing many offspring. A vector is an organism that transmits a pathogen between hosts; the vector may or may not itself be the parasite responsible for the disease.

                    Commensalism is an association in which one organism benefits while the other is neither significantly helped nor harmed. Epiphytic orchids may use trees for support and access to light without taking food from the tree. The relationship should not be called parasitism unless the host is harmed or resources are taken from it.""",
                    "A tick feeding on a mammal is an ectoparasite; an orchid growing on a tree for support is commonly used as an example of commensalism.",
                    "In parasitism the host is harmed; in commensalism one benefits and the other is substantially unaffected."),
                JambDeepPoint("Mutualism and saprophytism",
                    """Mutualism is an association in which both partners benefit. In pollination, an insect obtains nectar or pollen while transferring pollen between flowers. In the lichen association, a photosynthetic alga or cyanobacterium supplies organic food while the fungal partner provides protection, water retention and mineral access. Some mutualisms are highly specialised and depend on close coordination between partners.

                    Saprophytism is a mode of nutrition in which organisms such as many fungi and bacteria obtain nutrients from dead and decaying organic matter. They secrete digestive enzymes externally, break complex substances into simpler soluble products and absorb them. Saprophytes are important decomposers in nutrient cycling. They differ from parasites because their food source is dead material rather than a living host that is harmed.""",
                    "A bee obtains nectar while pollinating a flower; bread mould obtains nutrients from dead organic material by external digestion.",
                    "Mutualism benefits both partners; saprophytic nutrition uses dead organic matter and external digestion.")
            ),
            listOf("Intraspecific means within one species; interspecific means between species.", "A vector transmits a pathogen; it is not automatically the parasite itself.", "Saprophytes feed on dead material, whereas parasites depend on living hosts."),
            listOf(
                JambDeepCheck("bio-interactions-05","Competition between members of the same species is",listOf("interspecific","intraspecific","mutualistic","saprophytic"),1,"Intraspecific competition occurs among individuals of the same species."),
                JambDeepCheck("bio-interactions-06","A tick feeding on a dog is an example of",listOf("mutualism","commensalism","parasitism","saprophytism"),2,"The tick benefits while the dog (host) is harmed."),
                JambDeepCheck("bio-interactions-07","An orchid using a tree only for physical support is commonly an example of",listOf("predation","commensalism","parasitism","competition"),1,"The orchid benefits from support while the tree is not significantly affected."),
                JambDeepCheck("bio-interactions-08","Which association benefits both partners?",listOf("Parasitism","Predation","Mutualism","Competition"),2,"Mutualism is an interaction in which both organisms benefit."),
                JambDeepCheck("bio-interactions-09","Saprophytic fungi obtain nutrients mainly by",listOf("photosynthesis","external digestion of dead organic matter","feeding on living blood","filter-feeding"),1,"Saprophytic fungi secrete enzymes onto dead material and absorb soluble products.")
            )
        ),
        JambDeepObjective(
            "Explain energy flow and the roles of decomposers in ecosystem functioning.",
            listOf(
                JambDeepPoint("Energy enters ecosystems and flows in one direction",
                    """Most ecosystems receive energy initially from sunlight. Photosynthetic producers convert some light energy into chemical energy stored in organic compounds. Consumers obtain this chemical energy by feeding. At every trophic transfer, some energy is dissipated as heat during respiration and other metabolic processes; some remains in uneaten material or waste. Energy therefore flows through an ecosystem and is not recycled in the same way as mineral nutrients.

                    Gross primary productivity (GPP) is the total rate at which producers capture energy or fix carbon through photosynthesis. Net primary productivity (NPP) is the energy or biomass remaining after producers' respiratory losses: NPP = GPP − respiration. NPP represents the energy available for producer growth and for consumers that feed on producers. At school level, productivity is a rate and should be expressed per unit area (or volume) per unit time when data are provided.""",
                    "If a grassland captures 10,000 kJ m⁻² yr⁻¹ and producers use 4,000 kJ m⁻² yr⁻¹ in respiration, NPP is 6,000 kJ m⁻² yr⁻¹.",
                    "NPP = GPP − producer respiration. Energy flows; it is not recycled."),
                JambDeepPoint("Decomposers and detritus pathways",
                    """Dead plants, animals, faeces and shed materials form detritus. Detritivores fragment this material, increasing the surface area available to decomposers. Bacteria and fungi release extracellular enzymes that digest complex organic compounds; soluble products are absorbed and used for growth and respiration. Decomposition is influenced by temperature, moisture, oxygen availability, pH and the chemical composition of the material. Warm, moist, well-aerated conditions often favour rapid decomposition, while waterlogged or very dry conditions can slow it.

                    Decomposers release mineral nutrients through mineralisation, making elements such as nitrogen and phosphorus available for uptake by plants. Carbon in organic matter is returned to the atmosphere as carbon dioxide through respiration; under anaerobic conditions, other products such as methane may form. Decomposition therefore connects dead organic material to nutrient cycles and supports ecosystem productivity.""",
                    "Fallen leaves are fragmented by detritivores and decomposed by fungi and bacteria, releasing mineral nutrients that plant roots can absorb.",
                    "Decomposers recycle matter by mineralising nutrients; energy is dissipated as heat rather than recycled."),
                JambDeepPoint("Interpreting energy-transfer data",
                    """Ecological efficiency can be estimated as energy transferred to the next trophic level divided by energy available at the previous level, multiplied by 100%. If 2,000 kJ is available at one level and 200 kJ is transferred to the next, the transfer efficiency is (200 ÷ 2,000) × 100 = 10%. This percentage is not a universal constant; it varies with organisms, food quality, assimilation and environmental conditions.

                    When interpreting a table or pyramid, check whether values represent energy, biomass or numbers, and note the units. Do not compare values with different units as if they measured the same thing. Explain low transfer by referring to respiration, heat loss, waste and uneaten material rather than claiming that energy simply disappears.""",
                    "A transfer from 500 kJ to 50 kJ is 10%; the remaining energy has been used, dissipated or not transferred to the next level.",
                    "Efficiency (%) = energy transferred ÷ energy available × 100. Show the calculation and units.")
            ),
            listOf("Energy is not recycled; matter and mineral nutrients cycle.", "NPP subtracts producer respiration from GPP.", "Decomposers release nutrients from dead organic material; they do not create new elements."),
            listOf(
                JambDeepCheck("bio-interactions-10","Net primary productivity is calculated as",listOf("GPP + respiration","GPP − producer respiration","respiration − GPP","consumer biomass ÷ time"),1,"NPP is the amount remaining after producers' respiratory losses are subtracted from GPP."),
                JambDeepCheck("bio-interactions-11","If 300 kJ is transferred from 3,000 kJ available, transfer efficiency is",listOf("1%","10%","30%","90%"),1,"(300 ÷ 3,000) × 100 = 10%."),
                JambDeepCheck("bio-interactions-12","Which organisms commonly carry out extracellular digestion of dead organic matter?",listOf("Green plants","Fungi and bacteria","Herbivorous mammals only","Birds of prey"),1,"Many fungi and bacteria secrete enzymes onto dead material and absorb soluble products."),
                JambDeepCheck("bio-interactions-13","Which statement about ecosystem energy is correct?",listOf("It is recycled completely","It flows through trophic levels and is dissipated as heat","It is produced by decomposers","It increases at each trophic level"),1,"Energy flows through ecosystems and becomes less available at successive trophic transfers.")
            )
        ),
        JambDeepObjective(
            "Describe the carbon, water and nitrogen cycles and explain their ecological importance.",
            listOf(
                JambDeepPoint("Carbon cycle",
                    """Carbon moves between the atmosphere, organisms, oceans and rocks. Green plants and algae remove carbon dioxide from the atmosphere or water during photosynthesis and incorporate carbon into organic molecules. Carbon passes through food chains when organisms feed. Respiration by plants, animals and microorganisms returns carbon dioxide to the environment. Decomposition returns carbon from dead organisms; combustion of wood and fossil fuels releases carbon dioxide, while some carbon is stored for long periods in sediments, carbonate rocks and fossil fuels.

                    Human activities such as burning fossil fuels, deforestation and cement production increase atmospheric carbon dioxide. This strengthens the greenhouse effect and contributes to global warming. The carbon cycle is not simply a closed loop operating at one speed: carbon may remain in geological stores for millions of years, while biological exchanges occur over shorter periods.""",
                    "A tree fixes atmospheric carbon dioxide into biomass; burning the wood returns much of that carbon to the atmosphere as carbon dioxide.",
                    "Photosynthesis removes CO₂; respiration, decomposition and combustion return carbon to the environment."),
                JambDeepPoint("Water cycle",
                    """Solar energy drives evaporation from water bodies and soil, while plants release water vapour through transpiration. Water vapour rises, cools and condenses into droplets or ice crystals that form clouds. When droplets grow sufficiently, precipitation returns water to land or water bodies as rain, hail or snow. Water may infiltrate the soil, percolate into groundwater, run over the surface into streams and rivers, or be stored temporarily in lakes, oceans, ice and living organisms.

                    Vegetation influences the water cycle by intercepting rainfall, promoting infiltration, taking up soil water and releasing vapour through transpiration. Deforestation can increase surface runoff and erosion and may alter local moisture recycling. Water is essential as a solvent, reactant and transport medium in organisms, so the water cycle connects ecosystems and supports life processes.""",
                    "After rainfall, some water infiltrates soil and is absorbed by roots; some runs into streams, while some evaporates or is transpired.",
                    "Distinguish evaporation (from surfaces) from transpiration (from plants) and condensation (vapour to liquid)."),
                JambDeepPoint("Nitrogen cycle and nitrogen fixation",
                    """Most atmospheric nitrogen exists as N₂, which most plants cannot use directly. Nitrogen fixation converts atmospheric nitrogen into ammonia or related compounds. It is carried out by certain bacteria, including symbiotic Rhizobium in root nodules of legumes, and by some free-living bacteria; lightning and industrial processes also fix nitrogen. Nitrifying bacteria convert ammonium to nitrite and then nitrate. Plants absorb ammonium or nitrate and use nitrogen to make amino acids, proteins and nucleic acids. Animals obtain nitrogen by feeding.

                    Decomposers break down nitrogen-containing compounds in dead organisms and waste, releasing ammonium by ammonification. Denitrifying bacteria convert nitrate to nitrogen gas under suitable low-oxygen conditions, returning nitrogen to the atmosphere. Fertiliser runoff can add excess nitrate to water and contribute to eutrophication. Legumes can improve soil nitrogen availability through their association with nitrogen-fixing bacteria, but they do not directly absorb atmospheric nitrogen through their leaves.""",
                    "Rhizobium in legume root nodules fixes nitrogen; plant proteins enter food chains and are returned to soil through waste and decomposition.",
                    "Know the sequence: fixation → nitrification → assimilation → ammonification → denitrification. Nitrification converts ammonium to nitrite and nitrate.")
            ),
            listOf("Plants do not generally use atmospheric N₂ directly; fixation makes nitrogen compounds available.", "Nitrification and denitrification are different processes with opposite effects on nitrate.", "The water cycle is driven largely by solar energy and gravity."),
            listOf(
                JambDeepCheck("bio-interactions-14","Which process removes carbon dioxide from the atmosphere during the carbon cycle?",listOf("Combustion","Photosynthesis","Respiration","Decomposition"),1,"Photosynthesis fixes carbon dioxide into organic compounds."),
                JambDeepCheck("bio-interactions-15","The change of water vapour into liquid droplets is",listOf("evaporation","transpiration","condensation","infiltration"),2,"Condensation occurs when water vapour cools and forms liquid droplets."),
                JambDeepCheck("bio-interactions-16","Rhizobium bacteria are associated with",listOf("nitrogen fixation in legume root nodules","denitrification in animal lungs","photosynthesis in leaves","water absorption by root hairs"),0,"Rhizobium in root nodules fixes atmospheric nitrogen into compounds usable in the nitrogen cycle."),
                JambDeepCheck("bio-interactions-17","Nitrification involves the conversion of ammonium into",listOf("atmospheric nitrogen directly","nitrite and then nitrate","protein directly","carbon dioxide"),1,"Nitrifying bacteria oxidise ammonium to nitrite and then nitrate."),
                JambDeepCheck("bio-interactions-18","Denitrifying bacteria",listOf("convert nitrate to nitrogen gas","convert nitrogen gas to glucose","release oxygen during photosynthesis","convert water vapour to rain"),0,"Denitrification returns nitrogen to the atmosphere by converting nitrate to nitrogen gas.")
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-interactions") objectives else emptyList()
}
