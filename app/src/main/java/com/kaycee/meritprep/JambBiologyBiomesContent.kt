package com.kaycee.meritprep

/** Nigerian ecological zones: climate, vegetation, fauna, adaptations and human pressures. */
internal object JambBiologyBiomesContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Describe the major Nigerian ecological zones and explain how climate and location influence their distribution.",
            listOf(
                JambDeepPoint("Ecological zones as a climatic and vegetation gradient",
                    """An ecological zone is a broad region whose climate, soils, vegetation and characteristic organisms form a recognisable pattern. In Nigeria, rainfall generally decreases from the humid south towards the drier north, while the length of the rainy season also becomes shorter. This broad gradient helps explain the sequence from mangrove and freshwater swamp vegetation through tropical rainforest and derived savanna to Guinea savanna, Sudan savanna and the more semi-arid Sahel transition in the far north-east. The boundaries are not sharp lines: rainfall, relief, drainage, soil, fire, grazing and human land use create local variation and transitional belts.

                    Temperature is warm through much of Nigeria, but seasonal variation, altitude and cloud cover influence local conditions. Rainfall seasonality, meaning the timing and duration of wet and dry periods, affects leaf growth, flowering, fruiting, water availability, breeding and migration. A biome is therefore not identified by latitude alone. Its vegetation structure and ecological conditions provide stronger evidence than a place name by itself.""",
                    "A journey from the humid coast towards the north commonly passes through increasingly seasonal and open vegetation, although local wetlands and highlands interrupt the pattern.",
                    "Use rainfall amount and seasonality, vegetation structure and location together; avoid treating ecological zones as perfectly separated bands."),
                JambDeepPoint("Reading a climograph and comparing zones",
                    """A climograph commonly combines monthly rainfall bars with a temperature line. To compare two Nigerian locations, examine annual rainfall, the number of wet months, the length of the dry season and the temperature pattern. A high annual rainfall total with a short dry season is consistent with humid forest conditions; a lower total concentrated into a shorter wet season is more consistent with savanna conditions. A climograph does not by itself identify every plant species or soil type, so conclusions should be limited to what the data support.

                    When interpreting a graph, check its axes and units before comparing values. Add monthly rainfall values to estimate annual rainfall if required. Do not confuse a high rainfall month with a high annual total. Two places may have similar annual totals but different seasonal distributions, which can produce different growing conditions.""",
                    "If Station A receives rain in nine months and Station B in four months, Station A generally has a shorter dry season even before annual totals are calculated.",
                    "Read axes, units and monthly values; distinguish annual rainfall from rainfall seasonality.")
            ),
            listOf("Ecological zones have transitional boundaries rather than perfectly sharp borders.", "Rainfall seasonality can matter as much as annual rainfall total.", "A climograph supports climate comparisons but does not prove the identity of every organism."),
            listOf(
                JambDeepCheck("bio-biomes-01","Which broad climatic trend helps explain the change from humid forest to savanna in Nigeria?",listOf("Rainfall generally decreases northwards","Rainfall increases uniformly northwards","Altitude increases continuously from coast to north","Salinity increases inland"),0,"The south-to-north rainfall gradient and shorter wet season help explain the broad vegetation transition."),
                JambDeepCheck("bio-biomes-02","A climograph is most useful for comparing",listOf("monthly rainfall and temperature patterns","chromosome number in trees","soil mineral composition without sampling","the exact age of an animal"),0,"A climograph presents monthly rainfall and temperature, allowing comparison of amount and seasonality."),
                JambDeepCheck("bio-biomes-03","Two stations have equal annual rainfall, but one has a much longer dry season. This shows that",listOf("annual total alone does not describe rainfall distribution","both stations must have identical vegetation","temperature is irrelevant to vegetation","rainfall seasonality has no ecological effect"),0,"Seasonal distribution influences soil moisture and growing conditions even when annual totals are equal."),
                JambDeepCheck("bio-biomes-04","The boundaries between Nigerian ecological zones are best described as",listOf("always sharp and fixed","transitional and influenced by local conditions","determined only by political state borders","unrelated to rainfall"),1,"Climate, relief, soils, drainage, fire and land use create transition zones and local variation.")
            )
        ),
        JambDeepObjective(
            "Explain the characteristics and adaptations of the tropical rainforest and derived savanna.",
            listOf(
                JambDeepPoint("Tropical rainforest structure and conditions",
                    """The tropical rainforest occurs in the humid southern part of Nigeria where rainfall is relatively high and the dry season is generally shorter than farther north. The vegetation is dense, evergreen or semi-evergreen in many areas, and contains several vertical layers. Tall emergent trees rise above a canopy formed by crowns of trees; beneath it are smaller trees, shrubs, herbs, seedlings and a forest floor. Competition for light is strong, so many trees grow tall and some young plants tolerate shade until a gap appears.

                    Rainforest plants commonly have broad leaves that capture light in shaded conditions. Drip tips and smooth or waxy leaf surfaces can help water run off, although these features are not universal and should not be treated as a defining feature of every rainforest plant. Climbers and lianas use trees for support to reach light. Epiphytes grow on branches and trunks for support without necessarily obtaining nutrients from the host plant. Decomposition is rapid under warm, moist conditions, but heavy rainfall can leach soluble nutrients from exposed soil.""",
                    "A liana climbs through the vegetation towards brighter canopy conditions; a shade-tolerant seedling can persist on the forest floor until a canopy gap forms.",
                    "Describe vertical stratification, competition for light, high moisture and adaptations; do not claim all rainforest trees are evergreen or all leaves have drip tips."),
                JambDeepPoint("Rainforest organisms and ecological relationships",
                    """A humid forest can support diverse trees, shrubs, ferns, fungi, insects, birds, reptiles and mammals because it offers varied food sources and microhabitats. Different species occupy different forest layers and may feed on leaves, fruits, nectar, seeds, insects or other animals. Pollination and seed dispersal may involve insects, birds, bats and other mammals. Decomposers such as fungi and bacteria break down dead organic matter and release mineral nutrients for reuse by plants.

                    High species diversity does not mean every species is abundant. Some organisms have specialised diets or habitat requirements and may be vulnerable to forest fragmentation. When large trees are removed, canopy structure, humidity, food supply and nesting sites change. Forest fragments may have more edge effects, including increased light, wind and drying, which can alter the organisms able to survive there.""",
                    "Fruit-eating birds can disperse seeds away from parent trees, while fungi decompose fallen wood and recycle nutrients.",
                    "Link biodiversity to layered habitats, food resources, pollination, seed dispersal and decomposition."),
                JambDeepPoint("Derived savanna and human-modified vegetation",
                    """Derived savanna is a grass-dominated vegetation that has developed in areas that were formerly more forested, often through repeated clearing, cultivation, burning and other human disturbance. It may contain grasses with scattered shrubs and trees. It should be distinguished from climatic savanna, whose vegetation is associated with naturally more seasonal and drier conditions. The present vegetation of a site may reflect both climate and its land-use history.

                    Repeated burning and cultivation can prevent tree seedlings from reaching maturity, while grazing and soil disturbance influence the balance between grasses and woody plants. When pressure is reduced and conditions permit, woody vegetation may regenerate. Derived savanna is therefore an example of how human activities can modify vegetation structure without changing the regional climate itself.""",
                    "A formerly forested farm-fallow area repeatedly cleared and burnt may develop a grass-dominated derived savanna appearance.",
                    "Derived savanna is linked to modification of forest vegetation; do not automatically classify every grassland as derived savanna.")
            ),
            listOf("Rainforest has vertical layers and strong competition for light.", "Drip tips and broad leaves are examples, not universal rules for every rainforest species.", "Derived savanna reflects vegetation change and land use, not simply a naturally dry climate."),
            listOf(
                JambDeepCheck("bio-biomes-05","The vertical arrangement of emergent trees, canopy, understorey and forest floor is called",listOf("stratification","succession only","salinity","desertification"),0,"Stratification describes the vertical layers of rainforest vegetation."),
                JambDeepCheck("bio-biomes-06","A liana is best described as a plant that",listOf("climbs using other plants for support","lives only under seawater","feeds on animal blood","has no vascular tissue by definition"),0,"Lianas are woody climbing plants that use other vegetation for support as they grow towards light."),
                JambDeepCheck("bio-biomes-07","Which process returns mineral nutrients from dead forest material to the ecosystem?",listOf("Decomposition","Pollination","Transpiration alone","Predation alone"),0,"Decomposers break down dead organic matter and release nutrients for reuse."),
                JambDeepCheck("bio-biomes-08","Derived savanna commonly develops through",listOf("repeated forest clearing, cultivation and burning","increasing ocean salinity","permanent snow cover","volcanic activity alone"),0,"Repeated disturbance can prevent tree regeneration and favour grasses and scattered woody plants.")
            )
        ),
        JambDeepObjective(
            "Compare freshwater swamp, mangrove swamp and tropical rainforest ecosystems.",
            listOf(
                JambDeepPoint("Freshwater swamp forest",
                    """Freshwater swamp forests occur in low-lying areas that are seasonally or permanently waterlogged by freshwater. Flooding and poor soil aeration influence root systems and the organisms that can survive. Trees may possess buttress roots for support in soft ground, while some species tolerate waterlogged soils and reduced oxygen around roots. Swamp vegetation may include trees, palms, climbers and aquatic or semi-aquatic plants, depending on depth and duration of flooding.

                    Freshwater swamps provide habitat for fish, amphibians, insects, birds and other wildlife. They store water, slow flood flows, trap sediments and support nutrient cycling. Their ecological conditions differ from mangroves because salinity is generally low; a freshwater swamp should not be described as a saltwater habitat simply because it is flooded.""",
                    "A lowland forest that remains flooded by river water during part of the year is a freshwater swamp environment.",
                    "Identify freshwater conditions, waterlogging and root adaptations; distinguish it from tidal saline mangrove."),
                JambDeepPoint("Mangrove swamp and tidal adaptation",
                    """Mangrove forests occur along sheltered tropical coasts, estuaries and tidal creeks where seawater mixes with freshwater and salinity fluctuates. The mud is frequently waterlogged and oxygen-poor. Mangrove plants show adaptations that may include prop or stilt roots for anchorage, pneumatophores for gas exchange, salt exclusion at roots or salt excretion through leaves. Different mangrove species use different combinations of these features; not every species has all of them.

                    Some mangroves produce viviparous or advanced propagules that begin development while attached to the parent plant. These propagules can later detach, float and establish in suitable mud. Mangroves trap sediments, reduce wave energy and erosion, store carbon and provide nursery habitat for juvenile fish and crustaceans. Clearing mangroves can therefore affect fisheries, coastal protection and biodiversity.""",
                    "Pneumatophores projecting above mud provide access to air in poorly aerated sediment; prop roots support trees in unstable tidal mud.",
                    "Explain each root adaptation by linking it to low oxygen, unstable sediment or tidal flooding; distinguish fluctuating brackish salinity from freshwater."),
                JambDeepPoint("Comparing the three southern ecosystems",
                    """Tropical rainforest generally occupies humid, well-drained or variably drained inland sites and is characterised by dense, layered tree vegetation. Freshwater swamp forest occupies waterlogged freshwater sites and contains plants tolerant of flooding and low soil oxygen. Mangrove swamp occupies tidal coastal or estuarine mud and is shaped by fluctuating salinity, tides and oxygen-poor sediments. These ecosystems can occur near one another, but their controlling conditions and characteristic adaptations differ.

                    A comparison question should use clear criteria: water source, salinity, flooding regime, soil aeration, vegetation structure, root adaptations and ecological services. Avoid comparing only the names of plants. A good answer explains why an adaptation is useful under the conditions of that ecosystem.""",
                    "A pneumatophore is stronger evidence for mangrove adaptation than simply observing that a tree grows near water.",
                    "Compare by water regime and salinity first, then explain vegetation and adaptations.")
            ),
            listOf("Freshwater swamp is not the same as mangrove swamp.", "Not all mangrove species possess identical root systems or salt-handling mechanisms.", "Waterlogged soil is often oxygen-poor even when the surrounding water contains dissolved oxygen."),
            listOf(
                JambDeepCheck("bio-biomes-09","Which condition most clearly distinguishes mangrove swamp from freshwater swamp?",listOf("Tidal influence and fluctuating salinity","Presence of all types of rainforest trees","Absence of water","Permanent frost"),0,"Mangroves occupy tidal coastal or estuarine habitats where salinity commonly fluctuates."),
                JambDeepCheck("bio-biomes-10","Pneumatophores are useful in mangrove mud mainly because they",listOf("assist gas exchange in oxygen-poor sediment","absorb sunlight for photosynthesis underground","anchor flowers to insects","store salt in fruits"),0,"Pneumatophores project above poorly aerated sediment and support gas exchange."),
                JambDeepCheck("bio-biomes-11","A freshwater swamp is characterised by",listOf("waterlogged freshwater conditions","regular tidal saltwater flooding","permanent desert drought","high-altitude snow"),0,"Freshwater swamp forest occurs in low-lying areas flooded or waterlogged by freshwater."),
                JambDeepCheck("bio-biomes-12","A strong ecological service provided by mangrove forests is",listOf("coastal protection and nursery habitat","increasing desert sand movement","removing all coastal nutrients","preventing every flood event"),0,"Mangroves trap sediment, reduce wave energy and provide nursery grounds for aquatic organisms.")
            )
        ),
        JambDeepObjective(
            "Compare Guinea, Sudan and Sahel savanna zones and relate organisms to their adaptations.",
            listOf(
                JambDeepPoint("Southern and northern Guinea savanna",
                    """The Guinea savanna is not uniform from south to north. The southern Guinea savanna generally receives more rainfall and has a longer wet season than the northern Guinea savanna. Its grasses are commonly taller and woody plants are more numerous or more developed. The northern Guinea savanna is generally drier, has a shorter wet season and shorter grasses, and grades towards the Sudan savanna. These are broad ecological tendencies, not fixed boundaries: soil, fire, grazing, cultivation and local relief modify vegetation.

                    When comparing the two subdivisions, use the same criteria for each: rainfall amount and seasonality, grass height, tree density, length of the dry season and land-use pressure. Explain the relationship between moisture availability and vegetation rather than memorising a single plant as if it occurs everywhere.""",
                    "A transect moving north may show a shorter rainy season and a shift from taller grass with more woody cover towards shorter grass and more open tree cover.",
                    "State the south-to-north trend and compare rainfall, wet-season length and vegetation structure; avoid claiming a sharp boundary."),
                JambDeepPoint("Guinea savanna",
                    """Guinea savanna is a broad belt of tropical grassland with scattered trees and shrubs, lying broadly south of the Sudan savanna and north of the more humid forest and derived-savanna regions. It generally receives more rainfall and has a longer wet season than the Sudan and Sahel zones. Grasses may grow tall during the rainy season, while trees are more widely spaced than in closed rainforest. Fire, grazing, soil conditions and farming influence the exact vegetation at a site.

                    Common savanna plant forms include grasses and drought-tolerant woody plants. Many grasses have basal growing points that can survive grazing or burning and regrow when moisture returns. Trees may have deep roots, thick bark or seasonal leaf shedding. The zone supports grazing herbivores, rodents, insects, reptiles, birds and predators, although the species present vary with habitat condition and human pressure.""",
                    "A grassland with scattered trees and a pronounced wet and dry season is consistent with Guinea savanna conditions.",
                    "Compare rainfall and wet-season length with Sudan and Sahel; explain grass regrowth and woody plant adaptations."),
                JambDeepPoint("Sudan savanna",
                    """Sudan savanna occurs farther north than Guinea savanna and is generally drier, with a shorter rainy season and longer dry season. Vegetation is more open and grasses are commonly shorter or less luxuriant than in wetter savanna. Trees and shrubs are often widely spaced and may possess small leaves, thorns, thick bark or deep root systems. Some species shed leaves during the dry season to reduce water loss.

                    Seasonal water shortage affects plant growth, food availability and animal activity. Herbivores may move in response to changing grass and water availability, while some animals burrow, become less active or use shade during the hottest periods. Fire and grazing can maintain open vegetation, but excessive burning, overgrazing and cultivation can degrade soils and reduce plant cover.""",
                    "A thorny, drought-tolerant tree that sheds leaves during the dry season illustrates adaptations to seasonal water shortage.",
                    "The Sudan savanna is drier than the Guinea savanna; link its vegetation to the longer dry season."),
                JambDeepPoint("Desert conditions and the Sahel transition",
                    """A desert biome is characterised by very low and unreliable rainfall, high potential evaporation, sparse vegetation and organisms adapted to water shortage and temperature extremes. Plants may have reduced leaves or spines, thick cuticles, water-storage tissues, extensive roots or short life cycles that allow rapid growth after rain. Animals may avoid daytime heat by being nocturnal, sheltering in burrows or reducing activity during the hottest periods. These are possible adaptations, not features shared by every desert organism.

                    Nigeria's far north-east lies in the semi-arid Sahel transition towards the Sahara. It is essential to distinguish this transition from a true hyper-arid desert: the Sahel receives more seasonal rainfall and supports more continuous vegetation than the core Sahara. The JAMB syllabus includes desert as a biome, so candidates should know the general desert features while describing Nigeria's northern conditions precisely. Desertification is land degradation in drylands; it is not the same as the natural existence of a desert biome and can be intensified by interacting climatic and human pressures.""",
                    "A plant that remains dormant as a seed through a long dry period and germinates rapidly after rain illustrates drought avoidance through its life cycle.",
                    "Describe desert adaptations, but do not label every semi-arid Sahel landscape as a true hyper-arid desert."),
                JambDeepPoint("Sahel semi-arid transition",
                    """The Sahel is a semi-arid transition zone at the southern margin of the Sahara. In Nigeria it is most relevant to the far north-east and areas approaching the Lake Chad basin. Rainfall is low and unreliable, the wet season is short, and drought risk is high. Vegetation is sparse and may include drought-resistant grasses, thorny shrubs and scattered trees. Bare ground may be extensive where vegetation is degraded.

                    Plants may reduce leaf area, develop deep or widespread roots, possess protective cuticles or complete their life cycles rapidly after rainfall. Animals may migrate, range widely for food and water, shelter in burrows or reduce activity during extreme heat. Overgrazing, fuelwood collection, poor farming practices and prolonged drought can contribute to land degradation and desertification, although desertification has multiple interacting causes and should not be attributed to climate alone.""",
                    "Short-lived annual grasses may germinate rapidly after rainfall and complete reproduction before the soil dries again.",
                    "Sahel is semi-arid and more sparsely vegetated than Sudan savanna; distinguish drought, land degradation and desertification.")
            ),
            listOf("Guinea savanna is generally wetter than Sudan savanna, which is generally wetter than the Sahel transition.", "Savanna grasses can regrow from basal growing points after grazing or fire.", "Desertification has interacting climatic and human causes; it is not simply the arrival of a desert overnight."),
            listOf(
                JambDeepCheck("bio-biomes-13","Which sequence represents a general decrease in rainfall from south to north?",listOf("Guinea savanna → Sudan savanna → Sahel","Sahel → Sudan savanna → Guinea savanna","Mangrove → Sahel → rainforest","Montane forest → mangrove → rainforest"),0,"The Guinea savanna is generally wetter than the Sudan savanna, followed by the semi-arid Sahel transition."),
                JambDeepCheck("bio-biomes-14","A plant that sheds its leaves during the dry season is reducing",listOf("water loss by transpiration","mineral uptake by roots permanently","the need for sunlight in all seasons","the oxygen content of the atmosphere"),0,"Leaf shedding reduces leaf area and can lower water loss during dry conditions."),
                JambDeepCheck("bio-biomes-15","The Sahel is best described as",listOf("a semi-arid transition south of the Sahara","a permanently flooded freshwater forest","a humid equatorial rainforest","a marine coral reef"),0,"The Sahel is a semi-arid transition zone at the southern margin of the Sahara."),
                JambDeepCheck("bio-biomes-16","A grass survives repeated grazing because its growing point is close to the ground. This is an example of",listOf("structural adaptation","genetic drift only","pollination","parasitism"),0,"A basal growing point can remain protected and allow regrowth after grazing or fire.")
            )
        ),
        JambDeepObjective(
            "Describe montane ecological zones in Nigeria and explain the influence of altitude.",
            listOf(
                JambDeepPoint("Nigerian highland environments",
                    """Montane habitats occur at higher elevations where relief modifies temperature, rainfall, wind exposure, cloud cover and soil conditions. In Nigeria, important highland areas include the Jos Plateau, the Mambilla Plateau and the Obudu Plateau and surrounding highlands. These places are not identical in climate or vegetation, but their elevation can produce cooler conditions than nearby lowlands and create local habitats for grassland, woodland and montane forest communities.

                    As altitude increases in the lower atmosphere, air temperature generally decreases. Orographic uplift can cause moist air to rise, cool and produce rainfall on windward slopes, while leeward slopes may be drier. Steep slopes, shallow soils, exposure and local drainage further influence vegetation. Therefore, altitude should be considered together with rainfall, aspect, soil and human land use.""",
                    "A high plateau may support cooler-climate crops and grassland vegetation compared with warmer surrounding lowlands.",
                    "Name the Jos, Mambilla and Obudu highlands and explain how elevation changes local temperature and moisture."),
                JambDeepPoint("Montane vegetation and adaptations",
                    """Montane vegetation varies with elevation, moisture and exposure. Lower slopes may support woodland or forest, while higher or more exposed areas may support grassland and shrubs. Plants may be shorter or more compact in windy exposed sites; some have small leaves or growth forms that reduce damage and water loss. In moist highland areas, cloud, mist and frequent rainfall can support specialised forest communities. Do not assume that all highlands are cold, treeless grasslands: vegetation changes along elevation gradients and differs between mountain systems.

                    Animals in montane habitats must cope with local temperature, food availability, steep terrain and habitat fragmentation. Some species have restricted distributions because suitable conditions occur only at certain elevations. Such species can be vulnerable to climate change and land conversion because there may be limited suitable habitat at higher elevations.""",
                    "A low-growing shrub on an exposed ridge may experience less wind damage than a tall, weak-stemmed plant.",
                    "Relate plant form and species distribution to temperature, exposure, moisture and restricted highland habitat."),
                JambDeepPoint("Human pressure and conservation in highlands",
                    """Highland ecosystems may be affected by farming, grazing, settlement, fuelwood collection, mining, fire and road construction. Clearing vegetation on steep slopes can increase runoff, soil erosion and sediment movement into streams. Repeated burning or overgrazing can reduce plant cover and hinder regeneration. Conservation measures include maintaining vegetation cover, controlling erosion, managing grazing and fire, protecting forest remnants and planning development to avoid sensitive habitats.

                    Field comparisons between elevations should use consistent sampling methods. Record altitude, slope aspect, temperature, rainfall or humidity, soil conditions and vegetation. If plant abundance changes with altitude, other factors such as grazing, soil depth and exposure may also be responsible. A sound investigation distinguishes a pattern from a proven cause.""",
                    "Compare plant cover at several elevations using equal-sized quadrats and record slope aspect and evidence of grazing at each site.",
                    "For highland fieldwork, record altitude and confounding variables; do not attribute every difference to temperature alone.")
            ),
            listOf("Jos, Mambilla and Obudu are Nigerian highland areas.", "Altitude generally lowers temperature but does not determine vegetation by itself.", "A correlation between altitude and species abundance does not prove altitude is the only cause."),
            listOf(
                JambDeepCheck("bio-biomes-17","Which group contains Nigerian highland areas?",listOf("Jos, Mambilla and Obudu","Sokoto, Lagos and Calabar","Niger Delta, Bonny and Badagry only","Lake Chad, Maiduguri and Kano only"),0,"Jos, Mambilla and Obudu are recognised Nigerian highland areas."),
                JambDeepCheck("bio-biomes-18","A general environmental change with increasing altitude is",listOf("decreasing air temperature","increasing seawater salinity","permanent increase in soil fertility","elimination of wind"),0,"Temperature generally decreases with altitude in the lower atmosphere, although local patterns vary."),
                JambDeepCheck("bio-biomes-19","Orographic rainfall occurs when moist air",listOf("rises over high ground, cools and condenses","moves underground and becomes saline","is heated by desert sand at night","stops moving over flat land"),0,"Air forced up a slope expands and cools, encouraging condensation and rainfall."),
                JambDeepCheck("bio-biomes-20","When comparing vegetation at different altitudes, a researcher should also record",listOf("slope aspect, soil and grazing pressure","only the colour of the researcher’s clothing","the number of vehicles in the country","the political boundary alone"),0,"Slope aspect, soil and grazing can affect vegetation and confound an apparent altitude effect.")
            )
        ),
        JambDeepObjective(
            "Locate the listed Nigerian biomes and use their features to identify regions of the country.",
            listOf(
                JambDeepPoint("Mapping Nigeria's broad vegetation and ecological belts",
                    """Nigeria's broad ecological pattern changes from wetter coastal and southern environments towards drier northern savanna. The southern belt includes mangrove vegetation along tidal coasts and estuaries, freshwater swamp forests in low-lying riverine areas, and tropical rainforest farther inland. The forest belt is not a single uniform habitat: drainage and salinity help distinguish mangrove, freshwater swamp and inland rainforest.

                    The savanna belts extend across central and northern Nigeria. Southern Guinea savanna occurs broadly in parts of the Middle Belt and east-central Nigeria; northern Guinea savanna lies farther north and grades towards Sudan savanna. Sudan savanna occupies much of the northern belt, while Sahel savanna is found in the far north and north-east, especially towards the Lake Chad basin and the borders with Niger and Chad. These are broad zones, not state-sized compartments: ecological boundaries cross administrative borders. State boundaries are administrative lines, not ecological limits, and a single state may contain more than one zone.

                    Representative regional associations help with map questions. Humid forest and swamp environments occur across the southern coastal and riverine states, including parts of Lagos, Ogun, Ondo, Edo, Delta, Bayelsa, Rivers, Akwa Ibom and Cross River. Guinea savanna is prominent across parts of the central belt, including Niger, Kwara, Kogi, Benue, Nasarawa, Kaduna, Plateau and adjoining areas. Sudan and Sahel conditions occur progressively farther north; the Sahel is particularly associated with the far north-east and the Lake Chad region. Use a vegetation map for precise boundaries rather than memorising a state as belonging wholly to one biome.""",
                    "On a north-to-south transect, a candidate may identify Sahel and Sudan savanna in the north, Guinea savanna in the Middle Belt, then derived savanna and humid forest farther south.",
                    "Locate zones by broad geographic position and map evidence; do not assume state boundaries are ecological boundaries."),
                JambDeepPoint("Montane areas and the special case of desert in the syllabus",
                    """The syllabus names the Jos, Mambilla and Obudu highlands as Nigerian montane environments. They are localised highland areas rather than continuous belts. Their elevation modifies temperature, exposure, rainfall and vegetation. On a map, identify the Jos Plateau in north-central Nigeria, the Mambilla Plateau in south-eastern Taraba State, and the Obudu highlands in Cross River State. Their highland vegetation differs from the surrounding lowland vegetation, but it is not identical at every elevation or on every slope.

                    The syllabus also includes desert as a biome. Candidates should know the general characteristics of true desert environments: very low and unreliable rainfall, sparse vegetation, high evaporative demand, and organisms with adaptations that conserve water or avoid heat. However, Nigeria is generally described as extending into the semi-arid Sahel at its northern edge; it should not be casually described as containing the core Sahara desert. The Sahel is a transition zone with seasonal rainfall and vegetation, while desertification is the degradation of dryland ecosystems. In examination answers, explain the desert biome as a general ecological type and describe Nigeria's far north as Sahel or semi-arid where that is the more accurate regional term.""",
                    "A map question may ask candidates to locate Jos, Mambilla and Obudu; a written question may ask them to distinguish the Sahel from a true desert.",
                    "Keep the syllabus term 'desert' distinct from the geographical statement that Nigeria's far north is predominantly semi-arid Sahel.")
            ),
            listOf("Ecological zones cross state boundaries; a state can contain more than one zone.", "Mangrove, freshwater swamp and rainforest are different southern habitats controlled by salinity, drainage and location.", "The syllabus includes desert, but Nigeria's far north is more accurately described as Sahel or semi-arid rather than core Sahara desert."),
            listOf(
                JambDeepCheck("bio-biomes-21","Which broad sequence best represents the north-to-south ecological transition across Nigeria?",listOf("Sahel/Sudan savanna → Guinea savanna → humid forest","Humid forest → Sahel → mangrove","Montane forest → marine reef → desert","Mangrove → Sudan savanna → polar tundra"),0,"Rainfall generally increases southwards, with savanna belts giving way to the wetter southern forest and swamp environments."),
                JambDeepCheck("bio-biomes-22","The Mambilla Plateau is located in which Nigerian state?",listOf("Taraba","Lagos","Sokoto","Bayelsa"),0,"The Mambilla Plateau is in Taraba State; Jos is in Plateau State and Obudu is in Cross River State."),
                JambDeepCheck("bio-biomes-23","Which statement about ecological zones and state boundaries is most accurate?",listOf("One state may contain more than one ecological zone","Each state has exactly one biome","Ecological boundaries always follow state borders","Political boundaries determine rainfall"),0,"Ecological zones are determined by environmental conditions and may cross administrative boundaries."),
                JambDeepCheck("bio-biomes-24","Which statement most accurately describes the far north of Nigeria?",listOf("It includes semi-arid Sahel environments, not the core Sahara desert","It is entirely covered by tropical rainforest","It is permanently flooded by tides","It has no seasonal rainfall"),0,"Nigeria's far north grades into the semi-arid Sahel; desertification is land degradation and does not mean the core Sahara extends across Nigeria.")
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-biomes") objectives else emptyList()
}
