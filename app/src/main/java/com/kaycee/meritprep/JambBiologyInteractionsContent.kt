package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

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
                JambDeepCheck("bio-interactions-01","In a food chain, an arrow points from",listOf("predator to prey","food organism to the organism that eats it","producer to the Sun","decomposer to soil only"),1,"The arrow represents the direction in which energy is transferred: from the food organism to the organism that consumes it.",mapOf(0 to "This reverses the direction of energy transfer. The arrow points from prey to predator, not predator to prey.",2 to "Energy enters most food chains from sunlight, but the food-chain arrow does not point from a producer back to the Sun.",3 to "Decomposers act on dead material from different trophic levels; the arrow is not restricted to decomposers and soil."),pointIndex = 0),
                JambDeepCheck("bio-interactions-02","The first trophic level in a grazing food chain is occupied by",listOf("primary consumers","secondary consumers","producers","tertiary consumers"),2,"Producers form the first trophic level because they capture light energy or, in some ecosystems, chemical energy and convert it into organic matter.",mapOf(0 to "Primary consumers feed on producers and therefore occupy the second trophic level.",1 to "Secondary consumers feed on primary consumers and occur above the first trophic level.",3 to "Tertiary consumers feed at a higher trophic level; they are not the energy-entry point of a grazing food chain."),pointIndex = 1),
                JambDeepCheck("bio-interactions-03","Which ecological pyramid must remain upright at every trophic level?",listOf("Pyramid of numbers","Pyramid of biomass","Pyramid of energy","All three types of pyramid"),2,"A pyramid of energy is always upright because usable energy is lost through respiration, heat and other processes at each trophic transfer; less energy is available at higher levels.",mapOf(0 to "A pyramid of numbers can be inverted, for example when one large tree supports many insects.",1 to "A pyramid of biomass can be inverted in some aquatic ecosystems where producer biomass is low at a given moment but turnover is rapid.",3 to "Numbers and biomass pyramids can be inverted; only the energy pyramid is necessarily upright."),pointIndex = 1),
                JambDeepCheck("bio-interactions-04","Several food chains that share organisms and feeding links form a",listOf("food web","trophic level","ecological niche","biomass pyramid"),0,"A food web is a network of interconnected food chains. It represents the multiple feeding relationships in a community.",mapOf(1 to "A trophic level is the feeding position occupied by an organism, not the network of feeding pathways.",2 to "An ecological niche describes a species' role and requirements in its environment, not a set of linked food chains.",3 to "A biomass pyramid represents the mass of organisms at trophic levels; it does not show all feeding links."),pointIndex = 2),
                JambDeepCheck("bio-interactions-19","Why can a food web sometimes make a community less vulnerable to the decline of one food species than a single food chain?",listOf("Some consumers may use alternative food sources when one prey population becomes scarce","Energy is recycled completely and no organism depends on another","All organisms occupy the same trophic level and compete equally","The number of producers always increases when a consumer disappears"),0,"A food web contains alternative feeding pathways. Some consumers may switch to other available food sources if one prey species declines, although the effect depends on the species and links in that web.",mapOf(1 to "Energy is not recycled completely; it flows through the ecosystem and is eventually dissipated as heat.",2 to "Organisms in a food web occupy different trophic levels and have different feeding relationships.",3 to "The disappearance of a consumer does not guarantee an increase in producers; population responses depend on the whole food web."),pointIndex = 2),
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

                    Commensalism is an association in which one organism benefits while the other is neither significantly helped nor harmed. Epiphytic orchids may use trees for support and access to light without taking food from the tree. Amensalism is an interaction in which one organism is harmed while the other is not significantly affected; Penicillium mould may release substances that inhibit nearby bacteria without gaining food from them. Do not call a relationship parasitism unless a living host is harmed through exploitation.""",
                    "A tick feeding on a mammal is an ectoparasite; an orchid growing on a tree for support is commonly used as an example of commensalism.",
                    "In parasitism the host is harmed; in commensalism one benefits and the other is substantially unaffected."),
                JambDeepPoint("Mutualism and saprophytism",
                    """Mutualism is an association in which both partners benefit. In pollination, an insect obtains nectar or pollen while transferring pollen between flowers. In the lichen association, a photosynthetic alga or cyanobacterium supplies organic food while the fungal partner provides protection, water retention and mineral access. Cooperation is coordinated activity for a shared task, often within a social group; ants cooperate in nest construction, food collection and defence. Cooperation within one species is not automatically mutualism, which describes an association in which partners benefit.

                    Saprophytism is a mode of nutrition in which organisms such as many fungi and bacteria obtain nutrients from dead and decaying organic matter. They secrete digestive enzymes externally, break complex substances into simpler soluble products and absorb them. Saprophytes are important decomposers in nutrient cycling. They differ from parasites because their food source is dead material rather than a living host that is harmed.""",
                    "A bee obtains nectar while pollinating a flower; bread mould obtains nutrients from dead organic material by external digestion.",
                    "Mutualism benefits both partners; saprophytic nutrition uses dead organic matter and external digestion.")
            ),
            listOf("Intraspecific means within one species; interspecific means between species.", "A vector transmits a pathogen; it is not automatically the parasite itself.", "Saprophytes feed on dead material, whereas parasites depend on living hosts."),
            listOf(
                JambDeepCheck("bio-interactions-05","Two male antelopes of the same species compete for access to mates. This is",listOf("interspecific competition","intraspecific competition","commensalism","mutualism"),1,"Intraspecific competition occurs between members of the same species. It may involve mates, food, territory or shelter.",mapOf(0 to "Interspecific competition is between different species; the two antelopes belong to the same species.",2 to "Commensalism benefits one organism while the other is not significantly affected; the example describes competition.",3 to "Mutualism benefits both partners, whereas competition occurs when organisms require the same limited resource."),pointIndex = 0),
                JambDeepCheck("bio-interactions-06","A tick attaches to a dog, feeds on its blood and may transmit disease. The relationship is",listOf("mutualism","commensalism","parasitism","saprophytism"),2,"The tick benefits by obtaining food while the dog is harmed. A parasite lives on or in a host and obtains resources at the host's expense.",mapOf(0 to "Mutualism benefits both partners; the dog is harmed rather than benefited.",1 to "Commensalism benefits one partner without significantly affecting the other; blood loss and disease risk harm the dog.",3 to "Saprophytism involves feeding on dead or decaying organic matter, not taking nutrients from a living host."),pointIndex = 1),
                JambDeepCheck("bio-interactions-20","A hawk captures, kills and eats a mouse. Which feature distinguishes this interaction from parasitism?",listOf("The predator kills and consumes its prey, whereas a parasite usually obtains resources from a living host over time","Both organisms benefit from the association","The hawk obtains nutrients only from dead leaves","The mouse benefits while the hawk is harmed"),0,"Predation involves a predator capturing and consuming prey. A parasite usually lives on or in a host and obtains resources while harming it, often without killing it immediately.",mapOf(1 to "This describes mutualism, not predation; the prey is killed and eaten.",2 to "Feeding on dead leaves is saprophytic nutrition, not predation by a hawk.",3 to "The predator benefits and the prey is harmed; the option reverses the effects."),pointIndex = 0),
                JambDeepCheck("bio-interactions-07","An orchid grows on a tree branch and obtains support and better access to light without taking nutrients from the tree. This relationship is",listOf("predation","commensalism","parasitism","interspecific competition"),1,"The orchid benefits from physical support and improved light access while the tree is not significantly helped or harmed; this is commensalism.",mapOf(0 to "Predation involves one organism capturing and consuming another; the orchid does not consume the tree.",2 to "A parasite obtains resources from a living host and harms it; the orchid described uses the tree only for support.",3 to "Competition occurs when organisms require the same limited resource; the example describes one-sided benefit without significant effect on the tree."),pointIndex = 1),
                JambDeepCheck("bio-interactions-08","A flowering plant supplies nectar to an insect, and the insect transfers pollen between flowers. Which interaction is illustrated?",listOf("Parasitism","Predation","Mutualism","Competition"),2,"The plant gains pollination while the insect obtains food. Both partners benefit, so the interaction is mutualism.",mapOf(0 to "Parasitism benefits one partner at the expense of the host; the example describes benefits to both organisms.",1 to "Predation involves capturing and consuming prey, which is not the relationship described.",3 to "Competition occurs when organisms use the same limited resource; here the plant and insect exchange benefits."),pointIndex = 2),
                JambDeepCheck("bio-interactions-09","Saprophytic fungi obtain nutrients from dead leaves mainly by",listOf("photosynthesising with chlorophyll","secreting enzymes onto the material and absorbing soluble products","taking blood from a living animal","filtering suspended food particles from water"),1,"Saprophytic fungi digest dead organic matter externally by secreting enzymes, then absorb the soluble products through their hyphae.",mapOf(0 to "Most fungi lack chlorophyll and do not photosynthesise. They obtain organic nutrients by absorption, often after secreting digestive enzymes onto the material they are decomposing.",2 to "Taking nutrients from a living host is parasitic nutrition, not saprophytic nutrition.",3 to "Filter-feeding is a feeding method used by some aquatic animals; fungi absorb dissolved products after external digestion."),pointIndex = 2),                JambDeepCheck("bio-interactions-21","Penicillium mould inhibits nearby bacteria while the mould is not significantly affected. Which interaction is shown?",listOf("Amensalism","Mutualism","Parasitism","Cooperation"),0,"Amensalism harms one organism while the other is not significantly affected; the mould inhibits bacteria without obtaining a resource from them.",mapOf(1 to "Mutualism benefits both partners; here the bacteria are harmed by the inhibitory substance, so both organisms do not benefit.",2 to "Parasitism involves a parasite exploiting a living host; that is not the interaction described.",3 to "Cooperation involves organisms coordinating activity for shared benefit, not one organism inhibiting another."),pointIndex = 1),                JambDeepCheck("bio-interactions-22","Worker ants jointly gather food and defend their nest. This behaviour is",listOf("amensalism","cooperation","predation","commensalism"),1,"The ants coordinate food collection and nest defence. This is cooperation within a social group.",mapOf(0 to "Amensalism harms one partner while the other is unaffected; it does not describe group activity.",2 to "Predation is capture and consumption of prey, not coordinated colony work.",3 to "Commensalism benefits one organism while the other is unaffected; this example describes cooperation."),pointIndex = 2),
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
                JambDeepCheck("bio-interactions-10","Net primary productivity (NPP) is calculated as",listOf("GPP + producer respiration","GPP − producer respiration","producer respiration − GPP","consumer biomass ÷ time"),1,"Net primary productivity is the energy or organic matter stored by producers after subtracting the energy used in their own respiration: NPP = GPP − R.",mapOf(0 to "Adding respiration would count energy already used by producers rather than subtracting that loss.",2 to "Reversing the subtraction would usually give a negative value and does not represent stored production.",3 to "Consumer biomass per time is not the definition of producer net primary productivity."),pointIndex = 2),
                JambDeepCheck("bio-interactions-11","If 300 kJ is transferred from 3,000 kJ available at one trophic level, what is the transfer efficiency?",listOf("1%","10%","30%","90%"),1,"Transfer efficiency = (energy transferred ÷ energy available) × 100 = (300 ÷ 3,000) × 100 = 10%.",mapOf(0 to "One per cent of 3,000 kJ is 30 kJ. Since the stated transfer is 300 kJ, the efficiency is ten times that value: 300 ÷ 3,000 × 100 = 10%.",2 to "Thirty per cent of 3,000 kJ is 900 kJ, which is three times the stated transfer.",3 to "Ninety per cent would be 2,700 kJ transferred, far above the stated 300 kJ."),pointIndex = 2),
                JambDeepCheck("bio-interactions-12","Which organisms commonly digest dead organic matter externally and absorb the soluble products?",listOf("Green plants","Fungi and many bacteria","Herbivorous mammals only","Birds of prey"),1,"Many fungi and bacteria are decomposers. They secrete enzymes onto dead material, digest it externally and absorb soluble products.",mapOf(0 to "Green plants are mainly producers; they do not obtain most of their nutrients by externally digesting dead material.",2 to "Herbivorous mammals ingest food and digest it internally; they are not the typical external decomposers described.",3 to "Birds of prey are consumers that ingest other animals and digest food internally."),pointIndex = 1),
                JambDeepCheck("bio-interactions-13","Which statement best describes energy transfer in an ecosystem?",listOf("Energy is recycled completely between organisms and the environment","Energy flows through trophic levels and becomes less available at successive transfers","Decomposers create new energy for the ecosystem","The amount of energy increases at each higher trophic level"),1,"Energy enters ecosystems, passes through producers and consumers, and is eventually dissipated as heat. Unlike nutrients, energy is not recycled completely.",mapOf(0 to "Matter and nutrients can be recycled; energy is transferred and ultimately dissipated rather than recycled completely.",2 to "Decomposers release and transfer energy already stored in organic matter; they do not create energy.",3 to "Energy available generally decreases at higher trophic levels because organisms use energy for metabolism and lose heat."),pointIndex = 0),
            )
        ),
        JambDeepObjective(
            "Describe the carbon, water and nitrogen cycles and explain their ecological importance.",
            listOf(
                JambDeepPoint("Carbon cycle",
                    """Carbon moves between the atmosphere, organisms, oceans and rocks. Green plants and algae remove carbon dioxide from the atmosphere or water during photosynthesis and incorporate carbon into organic molecules. Carbon passes through food chains when organisms feed. Respiration by plants, animals and microorganisms returns carbon dioxide to the environment. Decomposition returns carbon from dead organisms; combustion of wood and fossil fuels releases carbon dioxide, while some carbon is stored for long periods in sediments, carbonate rocks and fossil fuels.

                    Photosynthesis also releases oxygen, while aerobic respiration, decomposition and combustion use oxygen and return carbon dioxide. These linked processes contribute to the atmospheric balance of oxygen and carbon dioxide, but not in a fixed one-to-one ratio. Burning fossil fuels adds carbon dioxide and deforestation can reduce its uptake. The resulting enhancement of the greenhouse effect contributes to global warming. Carbon may remain in geological stores for millions of years, while biological exchanges occur over shorter periods.""",
                    "A tree fixes atmospheric carbon dioxide into biomass; burning the wood returns much of that carbon to the atmosphere as carbon dioxide.",
                    "Photosynthesis removes CO₂; respiration, decomposition and combustion return carbon to the environment."),
                JambDeepPoint("Water cycle",
                    """Solar energy drives evaporation from water bodies and soil, while plants release water vapour through transpiration. Water vapour rises, cools and condenses into droplets or ice crystals that form clouds. When droplets grow sufficiently, precipitation returns water to land or water bodies as rain, hail or snow. Water may infiltrate the soil, percolate into groundwater, run over the surface into streams and rivers, or be stored temporarily in lakes, oceans, ice and living organisms.

                    Vegetation influences the water cycle by intercepting rainfall, promoting infiltration, taking up soil water and releasing vapour through transpiration. Water movement also affects nutrient cycles: runoff carries dissolved ions and organic matter into streams; infiltration and percolation can move soluble nitrate below plant roots (leaching); soil moisture affects plant uptake and decomposer activity. Heavy runoff may contribute to nutrient enrichment and eutrophication. Deforestation can increase runoff and erosion. Water therefore links nutrient stores and ecosystem processes.""",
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
                JambDeepCheck("bio-interactions-14","Which process removes carbon dioxide from the atmosphere and incorporates carbon into organic molecules?",listOf("Combustion","Photosynthesis","Aerobic respiration","Decomposition"),1,"Photosynthetic organisms fix carbon dioxide into organic compounds using light energy, transferring carbon into living biomass.",mapOf(0 to "Combustion generally releases carbon dioxide from carbon-containing fuels into the atmosphere.",2 to "Aerobic respiration releases carbon dioxide as organic molecules are broken down.",3 to "Decomposition releases carbon dioxide as decomposers break down organic matter."),pointIndex = 0),
                JambDeepCheck("bio-interactions-15","Water vapour cools and changes into tiny liquid droplets that form clouds. This process is",listOf("evaporation","transpiration","condensation","infiltration"),2,"Condensation occurs when water vapour cools to its dew point and changes into liquid droplets, often on tiny particles in the atmosphere.",mapOf(0 to "Evaporation is the change from liquid water to water vapour, the reverse of the process described.",1 to "Transpiration is the loss of water vapour from plant surfaces, especially through stomata; it is not vapour changing into droplets.",3 to "Infiltration is the movement of water from the ground surface into soil."),pointIndex = 1),
                JambDeepCheck("bio-interactions-16","Rhizobium bacteria in the root nodules of leguminous plants are important because they",listOf("fix atmospheric nitrogen into nitrogen compounds","convert nitrate directly into atmospheric oxygen","carry out photosynthesis for the plant","absorb water through root hairs"),0,"Rhizobium fixes atmospheric nitrogen (N₂) into ammonia or related nitrogen compounds that can enter the nitrogen cycle. The plant supplies carbohydrates and a protected nodule environment.",mapOf(1 to "Nitrate reduction and nitrogen fixation are nitrogen-cycle processes; neither converts nitrate into atmospheric oxygen.",2 to "Rhizobium is not a photosynthetic organism; it obtains energy from organic compounds supplied by the host plant.",3 to "Root hairs are plant structures that absorb water and mineral ions; Rhizobium's key role is nitrogen fixation."),pointIndex = 2),
                JambDeepCheck("bio-interactions-17","During nitrification, ammonium compounds are oxidised first to",listOf("atmospheric nitrogen directly","nitrite and then nitrate","protein directly","carbon dioxide"),1,"Nitrifying microorganisms oxidise ammonium to nitrite and then nitrate. Nitrate can be absorbed by plants or used by other microorganisms.",mapOf(0 to "Conversion of nitrate to nitrogen gas is denitrification, not nitrification.",2 to "Proteins are synthesised by organisms using amino acids; nitrification is an oxidation process in the soil.",3 to "Carbon dioxide belongs to the carbon cycle and is not the product sequence of nitrification."),pointIndex = 2),
                JambDeepCheck("bio-interactions-18","Denitrifying bacteria contribute to the nitrogen cycle by",listOf("converting nitrate to nitrogen gas under suitable low-oxygen conditions","converting nitrogen gas directly into glucose","releasing oxygen during photosynthesis","converting water vapour into rainfall"),0,"Denitrifying bacteria use nitrate as an electron acceptor under low-oxygen conditions and reduce it to gaseous nitrogen forms, returning nitrogen to the atmosphere.",mapOf(1 to "Nitrogen gas cannot be converted directly into glucose; nitrogen fixation first converts it into biologically usable nitrogen compounds.",2 to "Oxygen release during photosynthesis is carried out by photosynthetic organisms, not denitrifying bacteria.",3 to "Condensation and precipitation form rainfall; this is part of the water cycle, not denitrification."),pointIndex = 2),
                JambDeepCheck("bio-interactions-23","Which statement links the carbon cycle with atmospheric oxygen and carbon dioxide balance?",listOf("Photosynthesis uses carbon dioxide and releases oxygen, while respiration and combustion use oxygen and release carbon dioxide","Photosynthesis and respiration both remove oxygen and carbon dioxide","Decomposers convert carbon dioxide directly into nitrogen gas","Atmospheric oxygen and carbon dioxide never change"),0,"Photosynthesis removes carbon dioxide from the atmosphere, fixes its carbon into organic matter and releases oxygen. Respiration and combustion use atmospheric oxygen and return carbon dioxide, helping maintain the balance of these gases.",mapOf(1 to "Photosynthesis releases oxygen, while aerobic respiration uses oxygen; the two do not both remove both gases.",2 to "Nitrogen gas belongs to the nitrogen cycle; decomposers return carbon through respiration and mineralisation.",3 to "Atmospheric gas concentrations change through biological processes and human activities such as fossil-fuel combustion and deforestation."),pointIndex = 0),                JambDeepCheck("bio-interactions-24","Heavy rainfall on a cleared farm is followed by higher nitrate levels in a nearby stream. Which process links the water cycle to nitrogen movement?",listOf("Runoff carries dissolved nitrate from soil into the stream","Condensation converts nitrate into nitrogen gas","Transpiration turns nitrate into oxygen","Denitrification is the physical movement of water downhill"),0,"Surface runoff can carry dissolved nitrate from exposed soil into streams; infiltration and percolation can also move nitrate below plant roots by leaching.",mapOf(1 to "Condensation changes water vapour into droplets; it does not convert nitrate into nitrogen gas.",2 to "Transpiration is water-vapour loss from plants and does not transform nitrate into oxygen.",3 to "Denitrification is a microbial reduction of nitrate under suitable low-oxygen conditions, not water movement."),pointIndex = 1),            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-interactions") objectives else emptyList()
}


internal fun calculateEnergyTransfer(producerEnergyKj: Int, efficiencyPercent: Int, consumerTransfers: Int): List<Double> {
    require(producerEnergyKj > 0) { "Producer energy must be positive." }
    require(efficiencyPercent in 1..100) { "Transfer efficiency must be between 1 and 100 percent." }
    require(consumerTransfers in 1..5) { "Choose between one and five consumer transfers." }
    val values = mutableListOf<Double>()
    var available = producerEnergyKj.toDouble()
    values += available
    repeat(consumerTransfers) {
        available *= efficiencyPercent / 100.0
        values += available
    }
    return values
}

@Composable
internal fun EnergyTransferInvestigationLab() {
    var producerEnergy by remember { mutableStateOf(3000f) }
    var efficiency by remember { mutableStateOf(10f) }
    var transfers by remember { mutableStateOf(3f) }
    val values = calculateEnergyTransfer(producerEnergy.toInt(), efficiency.toInt(), transfers.toInt())
    val trophicLabels = listOf("Producers", "Primary consumers", "Secondary consumers", "Tertiary consumers", "Quaternary consumers", "Quinary consumers")
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("VIRTUAL ECOLOGY INVESTIGATION", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Model energy transfer between trophic levels", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Change the energy stored by producers, the percentage transferred at each feeding step and the number of consumer transfers. Observe how the available energy changes.")
            Text("Producer energy: ${producerEnergy.toInt()} kJ", fontWeight = FontWeight.SemiBold)
            Slider(value = producerEnergy, onValueChange = { producerEnergy = it }, valueRange = 1000f..10000f, steps = 8)
            Text("Transfer efficiency: ${efficiency.toInt()}%", fontWeight = FontWeight.SemiBold)
            Slider(value = efficiency, onValueChange = { efficiency = it }, valueRange = 5f..20f, steps = 14)
            Text("Consumer transfers: ${transfers.toInt()}", fontWeight = FontWeight.SemiBold)
            Slider(value = transfers, onValueChange = { transfers = it }, valueRange = 1f..5f, steps = 3)
            Text("Calculated energy remaining", fontWeight = FontWeight.SemiBold)
            values.forEachIndexed { index, energy ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                    Row(Modifier.fillMaxWidth().padding(10.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(trophicLabels[index], modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        Text(String.format("%.2f kJ", energy), fontWeight = FontWeight.Bold)
                    }
                }
            }
            Text("Interpretation: energy available decreases at each transfer because organisms use energy for respiration and other life processes, lose heat, and leave some biomass uneaten or undigested.", style = MaterialTheme.typography.bodyMedium)
            Text("Model limitation: this is a simplified model that applies one constant transfer efficiency at every step. Real efficiencies vary between trophic levels and ecosystems; energy is transferred, not recycled.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

internal data class NutrientCycleStep(val process: String, val description: String)
internal data class NutrientCyclePathway(val name: String, val steps: List<NutrientCycleStep>, val significance: String)
internal val nutrientCyclePathways = listOf(
    NutrientCyclePathway("Carbon and oxygen", listOf(
        NutrientCycleStep("Photosynthesis", "Plants and algae take up carbon dioxide and build organic compounds, releasing oxygen."),
        NutrientCycleStep("Feeding", "Carbon in organic molecules moves through food chains as consumers feed."),
        NutrientCycleStep("Respiration", "Organisms use oxygen during aerobic respiration and release carbon dioxide."),
        NutrientCycleStep("Decomposition", "Microorganisms break down dead material and return carbon; respiration releases carbon dioxide."),
        NutrientCycleStep("Combustion and storage", "Combustion releases stored carbon dioxide; some carbon remains in sediments, carbonate rocks and fossil fuels.")
    ), "Photosynthesis, respiration, decomposition and combustion link carbon movement with atmospheric oxygen and carbon dioxide. Increased greenhouse-gas emissions strengthen the greenhouse effect and contribute to global warming."),
    NutrientCyclePathway("Water", listOf(
        NutrientCycleStep("Evaporation and transpiration", "Water enters the atmosphere from surfaces and as vapour released by plants."),
        NutrientCycleStep("Condensation", "Water vapour cools and forms droplets or ice crystals in clouds."),
        NutrientCycleStep("Precipitation", "Water returns to land and water bodies as rain and other forms of precipitation."),
        NutrientCycleStep("Runoff and infiltration", "Water flows over land or enters soil; percolation can recharge groundwater."),
        NutrientCycleStep("Uptake and return", "Organisms absorb water; transpiration, excretion and decomposition return water to the environment.")
    ), "Runoff transports dissolved nutrients into water bodies, while infiltration can leach soluble ions such as nitrate below plant roots. Soil moisture affects plant uptake and microbial decomposition. These pathways link water with carbon and nitrogen cycling."),
    NutrientCyclePathway("Nitrogen", listOf(
        NutrientCycleStep("Nitrogen fixation", "Certain bacteria, including Rhizobium in legume root nodules, convert atmospheric nitrogen into ammonia or related compounds."),
        NutrientCycleStep("Nitrification", "Nitrifying microorganisms oxidise ammonium to nitrite and then nitrate."),
        NutrientCycleStep("Assimilation", "Plants absorb ammonium or nitrate and build amino acids and nucleic acids; animals obtain nitrogen by feeding."),
        NutrientCycleStep("Ammonification", "Decomposers release ammonium from nitrogen-containing wastes and dead organisms."),
        NutrientCycleStep("Denitrification", "Denitrifying bacteria reduce nitrate to gaseous nitrogen forms under suitable low-oxygen conditions.")
    ), "Bacteria drive several nitrogen transformations. Leguminous plants provide root-nodule environments and carbohydrates to symbiotic nitrogen-fixing bacteria; the plant does not directly absorb atmospheric nitrogen gas.")
)
@Composable
internal fun NutrientCyclePathwayLab() {
    var selectedCycle by remember { mutableIntStateOf(0) }
    var selectedStep by remember { mutableIntStateOf(0) }
    val pathway = nutrientCyclePathways[selectedCycle]
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("VIRTUAL CYCLE INVESTIGATION", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Trace matter through ecosystem cycles", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose a cycle, select a process and explain what moves between organisms and the environment.")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                nutrientCyclePathways.forEachIndexed { index, item ->
                    FilterChip(selected = selectedCycle == index, onClick = { selectedCycle = index; selectedStep = 0 }, label = { Text(item.name) })
                }
            }
            pathway.steps.forEachIndexed { index, step ->
                OutlinedButton(onClick = { selectedStep = index }, modifier = Modifier.fillMaxWidth()) {
                    Text("${index + 1}. ${step.process}", fontWeight = if (selectedStep == index) FontWeight.Bold else FontWeight.Normal)
                }
            }
            val step = pathway.steps[selectedStep]
            Text(step.process, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(step.description)
            Text("Why this cycle matters", fontWeight = FontWeight.Bold)
            Text(pathway.significance)
            Text("This is a process model, not a measurement of a real ecosystem.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun EcologicalInteractionsProjectBrief() {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("ECOSYSTEM INVESTIGATION PROJECT", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Construct and analyse a food web from a familiar ecosystem", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Research question: How are organisms in a selected local ecosystem connected through feeding relationships, and what could happen if one population changes?")
            Text("1. Select and document an ecosystem", fontWeight = FontWeight.SemiBold)
            Text("Choose a recognisable habitat such as a school garden, farm, grassland, pond edge or woodland. Describe its location, dominant vegetation and major physical conditions. Use organisms you can identify reliably; do not collect them.")
            Text("2. Build a food web", fontWeight = FontWeight.SemiBold)
            Text("Include at least eight organisms: one or more producers, primary consumers, secondary or higher consumers, and decomposers. Draw arrows from the food organism to the organism that consumes it. Identify at least four valid food chains within the web and label the trophic level of each organism. Show decomposers acting on dead material from different trophic levels.")
            Text("3. Analyse energy transfer", fontWeight = FontWeight.SemiBold)
            Text("Use this constructed model: producers store 8,000 kJ of energy and 10% is transferred at each feeding step. Calculate the energy available after one, two and three transfers. Explain why the values decrease and state why a single fixed percentage is a simplification of real ecosystems.")
            Text("4. Predict a disturbance", fontWeight = FontWeight.SemiBold)
            Text("Predict two direct and two indirect effects if a pesticide greatly reduces an insect population in your food web. Identify which organisms may increase, decrease or switch food sources. Explain why a food web can provide alternative feeding pathways but does not guarantee that every species will survive a disturbance.")
            Text("5. Connect feeding relationships to nutrient cycling", fontWeight = FontWeight.SemiBold)
            Text("Explain how decomposers return mineral nutrients to the environment. Include one link to the carbon or nitrogen cycle and distinguish the recycling of matter from the one-way flow of energy.")
            Text("Submit: habitat description and labelled sketch; organism-role table; food web with correctly directed arrows; four food chains; trophic-level labels; energy calculations; disturbance analysis; nutrient-cycle explanation; references and limitations.")
            Text("Assessment guide • 20 marks", fontWeight = FontWeight.SemiBold)
            Text("Ecosystem description and organism selection 2; accurate food web and arrows 5; food chains and trophic levels 3; energy calculations and explanation 3; disturbance analysis 3; nutrient cycling and distinction between energy and matter 2; presentation and sources 2.")
            Text("Use observations and credible identification references. Avoid disturbing nests, handling unknown organisms or entering unsafe habitats.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}


@Composable
internal fun EcologicalInteractionsWaecTheoryPractice() {
    var showAnswers by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("WAEC-STYLE BIOLOGY THEORY", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Feeding relationships in a pond ecosystem", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("The organisms recorded in a pond include green algae, zooplankton, insect larvae, small fish, large fish, herons, bacteria and fungi. This is an original structured practice question, not a reproduced WAEC past question.")
            Text("Answer all parts", fontWeight = FontWeight.SemiBold)
            Text("(a) Define a food web. (2 marks)")
            Text("(b) Construct two different food chains using the organisms listed. Use arrows correctly. (2 marks)")
            Text("(c) In one chain, identify the producer, primary consumer and secondary consumer. (3 marks)")
            Text("(d) Explain why the energy available generally decreases at successive trophic levels. (2 marks)")
            Text("(e) State two roles of bacteria and fungi in the pond ecosystem. (2 marks)")
            Text("(f) Predict one likely effect if insect larvae are greatly reduced by pollution. (1 mark)")
            Button(onClick = { showAnswers = !showAnswers }, modifier = Modifier.fillMaxWidth()) {
                Text(if (showAnswers) "Hide model answer" else "Reveal model answer and marking points")
            }
            if (showAnswers) {
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = MaterialTheme.shapes.medium) {
                    Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Model answer", fontWeight = FontWeight.Bold)
                        Text("(a) A food web is a network of interconnected food chains showing the feeding relationships among organisms in a community.")
                        Text("(b) Examples: green algae → zooplankton → small fish → large fish → heron; green algae → insect larvae → small fish → heron. Other chains may be accepted if each feeding link is biologically valid.")
                        Text("(c) Producer: green algae. Primary consumer: zooplankton. Secondary consumer: small fish, when it feeds on zooplankton.")
                        Text("(d) Organisms use energy for respiration, movement, growth and other life processes; energy is also lost as heat and in uneaten or undigested material. Less energy is therefore transferred to the next trophic level.")
                        Text("(e) Bacteria and fungi decompose dead organisms and wastes, releasing mineral nutrients for reuse and helping prevent the accumulation of dead organic matter.")
                        Text("(f) Small fish may lose one food source and decline or switch to other prey; algae may increase if grazing pressure falls. The exact response depends on alternative food sources and other links in the food web.")
                        Text("Marking: food-web definition 2; two valid chains and arrow direction 2; trophic roles 3; energy-loss explanation 2; decomposer roles 2; reasoned prediction 1.", fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
