package com.kaycee.meritprep

/** JAMB Biology ecology: natural aquatic, terrestrial and arboreal habitats. */
internal object JambBiologyHabitatsContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Classify natural habitats and distinguish aquatic, terrestrial and arboreal habitats.",
            listOf(
                JambDeepPoint("Habitat, microhabitat and ecological niche",
                    """A habitat is the natural place where an organism lives and obtains the conditions and resources it needs. It includes physical conditions such as temperature, water, light and soil, as well as the living organisms with which it interacts. A microhabitat is a small, more specific part of a larger habitat with its own conditions, such as the underside of a decaying log, a rock pool or the soil around plant roots.

                    An ecological niche describes the role of a species in its ecosystem, including the resources it uses, the conditions it tolerates, its feeding relationships and interactions with other organisms. Habitat answers the question "where does it live?"; niche is broader and describes "how does it live and function there?" Two species may share a habitat while occupying different niches, reducing direct competition.""",
                    "A frog may live in a pond habitat but use the shallow vegetated margin as a microhabitat for feeding and breeding.",
                    "Do not use habitat and niche as synonyms. A niche includes resource use and ecological role."),
                JambDeepPoint("Aquatic habitats",
                    """Aquatic habitats include freshwater and marine environments. Freshwater habitats include ponds, lakes, streams and rivers; marine or coastal habitats include seashores, estuaries and mangrove swamps. Aquatic conditions vary with salinity, depth, water movement, dissolved oxygen, light penetration, temperature, turbidity and substrate. These factors influence which organisms can survive in each zone.

                    Plankton drift in water; nekton swim actively against currents; benthic organisms live on or in the bottom sediments. Aquatic plants may be floating, submerged or emergent. In mangrove swamps, organisms tolerate changing salinity, tidal flooding and waterlogged, oxygen-poor mud. Mangrove plants may possess specialised roots that provide support and improve gas exchange in anoxic sediment.""",
                    "Tilapia may occur in freshwater, while mangrove trees and specialised crabs occupy tidal brackish environments.",
                    "Use salinity, dissolved oxygen, light, water movement and substrate to explain aquatic distribution."),
                JambDeepPoint("Terrestrial and arboreal habitats",
                    """Terrestrial habitats occur on land and include forests, grasslands, savannas, deserts, farmland and soil environments. Organisms experience challenges such as water loss, temperature fluctuation, wind, gravity and variation in soil nutrients. Adaptations may include waterproof coverings, deep roots, reduced leaves, burrowing, nocturnal activity and water-conserving physiology.

                    Arboreal habitats are associated with trees and other elevated vegetation, including trunks, branches, leaves and tree-tops. Organisms living there may possess grasping limbs, claws, adhesive pads, prehensile tails, flattened bodies or gliding membranes. A burrow or hole is a terrestrial microhabitat that may buffer temperature and humidity and provide protection from predators.""",
                    "A tree frog with adhesive toe pads can cling to leaves and branches; a mole rat uses underground burrows.",
                    "Relate each adaptation to a specific environmental challenge and habitat feature.")
            ),
            listOf("A habitat is the place an organism lives; a niche describes its ecological role and resource use.", "Aquatic does not mean only freshwater; mangrove and seashore habitats are coastal.", "Arboreal organisms use trees; burrows are terrestrial microhabitats."),
            listOf(
                JambDeepCheck("bio-habitats-01","The small underside of a decaying log within a forest is best described as a",listOf("biome","microhabitat","trophic level","food web"),1,"A microhabitat is a small, specific part of a larger habitat with distinct local conditions."),
                JambDeepCheck("bio-habitats-02","Which factor is especially important in distinguishing freshwater from marine habitats?",listOf("Salinity","Wind direction only","Soil humus","Altitude only"),0,"Salinity is a major factor distinguishing freshwater, brackish and marine environments."),
                JambDeepCheck("bio-habitats-03","An organism that lives on tree branches occupies an",listOf("arboreal habitat","abyssal habitat","aquifer","estuary only"),0,"Arboreal habitats are associated with trees and elevated vegetation."),
                JambDeepCheck("bio-habitats-04","The ecological niche of a species includes its",listOf("name alone","role, resource use and interactions","body colour only","geographical coordinates only"),1,"A niche describes how a species uses resources and functions in its ecosystem.")
            )
        ),
        JambDeepObjective(
            "Associate plants and animals with aquatic, terrestrial and arboreal habitats.",
            listOf(
                JambDeepPoint("Pond, lake, stream and river communities",
                    """Ponds and lakes are standing-water habitats, although wind and temperature can create circulation and layers. Shallow margins often support rooted emergent plants, insects, amphibian larvae and small fish. Open water may contain phytoplankton, zooplankton and swimming fish. Bottom sediments support benthic worms, insect larvae, molluscs and decomposers. Streams and rivers have flowing water; organisms may have streamlined bodies, strong attachment structures or behaviours that prevent them from being swept away.

                    Oxygen availability, current speed, depth and light determine which organisms occupy different parts of a water body. Aquatic plants and algae provide food and oxygen through photosynthesis, while respiration and decomposition consume oxygen. Excess organic pollution can increase microbial decomposition and lower dissolved oxygen, harming fish and other aerobic organisms.""",
                    "Mayfly nymphs are associated with well-oxygenated flowing water; water lilies are rooted in shallow still water.",
                    "Associate each organism with the water movement, oxygen and light conditions it tolerates."),
                JambDeepPoint("Seashores, estuaries and mangroves",
                    """Seashore organisms face waves, changing tides, desiccation during low tide and variations in salinity and temperature. Many attach firmly to rocks, shelter in crevices or possess shells that reduce water loss. Estuaries are transition zones where freshwater mixes with seawater, creating variable salinity. Mangrove swamps are intertidal coastal habitats with waterlogged, often oxygen-poor sediments and fluctuating salinity.

                    Mangrove plants may have prop roots or stilt roots for support and pneumatophores that project above mud to aid gas exchange. Some species show salt exclusion or salt excretion and may produce propagules adapted for dispersal in water. Mangrove habitats serve as nursery grounds for fish and crustaceans, trap sediments and reduce coastal erosion.""",
                    "Periwinkles and barnacles attach to rocky shores; juvenile fish and crabs use mangrove roots as shelter.",
                    "Explain mangrove adaptations by reference to tides, salinity, unstable substrate and low oxygen in mud."),
                JambDeepPoint("Terrestrial and arboreal organisms",
                    """Forest-floor organisms experience shade, humid conditions and abundant leaf litter; decomposers, earthworms, snails and many insects are common there. Grassland and savanna organisms experience greater exposure to sunlight, wind and seasonal water shortage. Grasses often have basal growing points and narrow leaves; grazing mammals may have long limbs for running and teeth adapted to grinding plant material. Burrowing animals avoid some surface extremes and gain protection.

                    Tree-top communities include insects, birds, monkeys, squirrels, epiphytes and climbers. Organisms may use branches for feeding, nesting and movement. Epiphytes grow on other plants for physical support but obtain water and minerals from rain, dust and organic debris rather than parasitising the host. Habitat association should be supported by observable adaptations and resource needs, not by memorising an organism name alone.""",
                    "An epiphytic orchid grows on a tree branch for support; it is not automatically a parasite of the tree.",
                    "Connect the organism's structure and behaviour to the resources and physical conditions of its habitat.")
            ),
            listOf("Flowing-water organisms often show attachment or streamlining adaptations.", "Mangrove roots help with support and gas exchange; they are not simply ordinary underground roots.", "Epiphytes use another plant for support and are not necessarily parasitic."),
            listOf(
                JambDeepCheck("bio-habitats-05","A mayfly nymph is commonly associated with",listOf("well-oxygenated flowing water","dry desert sand","tree-top canopy only","saline desert soil"),0,"Many mayfly nymphs are indicators of well-oxygenated freshwater streams."),
                JambDeepCheck("bio-habitats-06","Pneumatophores in some mangroves mainly assist",listOf("gas exchange in waterlogged soil","seed digestion","pollination by wind","water storage in fruits"),0,"Pneumatophores project above poorly aerated mud and allow gas exchange."),
                JambDeepCheck("bio-habitats-07","An epiphytic orchid commonly obtains support from a tree but",listOf("always absorbs food from the tree's phloem","does not necessarily parasitise the tree","kills the tree by feeding on its roots","fixes nitrogen in its flowers"),1,"Epiphytes use the host plant as physical support and obtain water and minerals from the environment."),
                JambDeepCheck("bio-habitats-08","A burrow may benefit an animal by",listOf("increasing exposure to midday heat","buffering temperature and providing shelter","removing the need for respiration","preventing all competition"),1,"Burrows can provide shelter and reduce exposure to environmental extremes.")
            )
        ),
        JambDeepObjective(
            "Explain how habitat conditions and adaptations influence the distribution of organisms.",
            listOf(
                JambDeepPoint("Distribution reflects tolerance and resource availability",
                    """The distribution of a species depends on whether environmental conditions fall within its tolerance limits and whether essential resources are available. Limiting factors may include water, light, temperature, oxygen, salinity, food, shelter, breeding sites and suitable substrate. A species may be absent from a habitat because conditions exceed its tolerance, because a resource is unavailable, because competitors or predators restrict it, or because it has not dispersed there.

                    Organisms have structural, physiological and behavioural adaptations. Structural adaptations are physical features such as thick cuticles, gills, streamlined bodies or specialised roots. Physiological adaptations involve internal processes such as salt regulation, water conservation or temperature control. Behavioural adaptations include migration, burrowing, basking and nocturnal activity. An adaptation improves performance in a particular environment but may involve trade-offs in another.""",
                    "A freshwater fish may be unable to maintain water and salt balance in seawater because its osmoregulatory system is adapted to a different salinity.",
                    "Explain distribution by connecting environmental conditions, tolerance, resources and adaptations."),
                JambDeepPoint("Habitat change and human influence",
                    """Human activities can alter habitats and change the distribution and abundance of organisms. Deforestation removes shelter and food, fragments populations and changes humidity and soil conditions. Drainage of wetlands removes breeding and feeding sites. Pollution may change water pH, turbidity, oxygen concentration or soil chemistry. Overfishing and hunting reduce populations directly, while invasive species may compete with native organisms, prey on them or introduce pathogens.

                    Conservation measures include protecting representative habitats, restoring degraded areas, controlling pollution, regulating harvesting and maintaining ecological corridors. A conservation proposal should address the cause of habitat degradation and the needs of the organisms affected. Simply moving animals elsewhere may fail if the new habitat lacks food, shelter, breeding sites or suitable physical conditions.""",
                    "Clearing mangroves for coastal development can reduce nursery habitat for fish and expose shorelines to greater erosion.",
                    "State the human activity, the habitat change, the biological consequence and a suitable management response."),
                JambDeepPoint("Field observation and evidence",
                    """A habitat study should record observable organisms and the environmental conditions that may influence them. Quadrat sampling is useful for estimating abundance or percentage cover of relatively stationary organisms, while transects help examine changes along an environmental gradient. Mobile animals may require timed searches, traps or indirect evidence such as tracks and feeding signs, using ethical and safe methods.

                    Record sampling location, date, time, weather, equipment, sampling effort and units. Repeat samples to reduce the effect of chance and avoid selecting only places where the target organism is easy to see. Correlation between an environmental factor and abundance does not by itself prove causation; other variables may also influence distribution.""",
                    "Place equal-sized quadrats at regular intervals from a stream edge to drier ground and compare plant frequency or percentage cover.",
                    "Use repeated, standardised sampling and distinguish an observed association from a proven cause.")
            ),
            listOf("A species may be absent because of biotic interactions as well as abiotic conditions.", "An adaptation is useful in a particular context and may involve trade-offs.", "Correlation in field data does not by itself prove causation."),
            listOf(
                JambDeepCheck("bio-habitats-09","A factor that restricts the distribution of a species when it is outside its tolerance range is a",listOf("limiting factor","trophic level","food web","decomposer"),0,"A limiting factor restricts survival, growth or reproduction when conditions or resources are unsuitable."),
                JambDeepCheck("bio-habitats-10","Which is a behavioural adaptation?",listOf("Thick waxy cuticle","Nocturnal activity","Streamlined body","Pneumatophore"),1,"Nocturnal activity is behaviour that can reduce exposure to daytime heat or predators."),
                JambDeepCheck("bio-habitats-11","A suitable method for estimating the percentage cover of grass is",listOf("quadrat sampling","counting clouds","measuring wind direction only","dissecting a fish"),0,"Quadrats can be used to estimate the frequency, density or percentage cover of stationary organisms."),
                JambDeepCheck("bio-habitats-12","A field study finds more snails in moist plots. This observation alone",listOf("proves moisture is the only cause","shows an association but does not prove causation","proves snails cannot live elsewhere","shows that snails photosynthesise"),1,"Other factors may covary with moisture, so correlation alone does not establish causation.")
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-habitats") objectives else emptyList()
}
