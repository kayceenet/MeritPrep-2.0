package com.kaycee.meritprep

data class BiologyTheoryTask(
    val id: String,
    val topicId: String,
    val title: String,
    val instruction: String,
    val marks: Int,
    val markingPoints: List<String>,
    val modelAnswer: String
) {
    init {
        require(id.isNotBlank())
        require(topicId.isNotBlank())
        require(title.isNotBlank())
        require(instruction.isNotBlank())
        require(marks > 0)
        require(markingPoints.isNotEmpty())
        require(markingPoints.size == marks) { "Each self-check point must represent one available mark." }
    }
}

/**
 * Original WAEC-style structured-response practice. These are not past questions
 * and their self-marking points are teaching guidance, not an official WAEC scheme.
 */
object BiologyTheoryBank {
    val all = listOf(
        BiologyTheoryTask(
            "theory-cell-01", "bio-cell", "Plant and animal cells",
            "A student is asked to compare a typical photosynthetic plant cell with a typical animal cell. (a) State three structures found in both cells. (b) Give three structural differences. (c) Explain how the cellulose cell wall helps a plant cell.",
            7,
            listOf(
                "Both have a cell-surface membrane.",
                "Both contain cytoplasm.",
                "Both contain a nucleus in the typical cells described.",
                "A typical plant cell has a cellulose cell wall; an animal cell does not.",
                "A typical plant cell has a large permanent vacuole; an animal cell usually has small temporary vacuoles or none.",
                "Photosynthetic plant cells contain chloroplasts; animal cells do not.",
                "The cellulose wall supports the cell, maintains shape and resists excessive expansion when water enters."
            ),
            "Both cell types have a cell membrane, cytoplasm and a nucleus. A typical photosynthetic plant cell also has a cellulose cell wall, a large permanent vacuole and chloroplasts; a typical animal cell lacks the cellulose wall and chloroplasts and does not have a large permanent vacuole. The cell wall provides support, maintains shape and resists excessive expansion as water enters."
        ),
        BiologyTheoryTask(
            "theory-food-02", "bio-nutrition", "Food tests and observations",
            "Describe how you would test separate food samples for starch, reducing sugar, protein and lipid. For each test, name the reagent or procedure and state a positive observation.",
            8,
            listOf(
                "Starch: add iodine solution to the sample.",
                "A positive starch test changes from yellow-brown to blue-black.",
                "Reducing sugar: add Benedict's reagent and heat in a hot-water bath.",
                "A positive reducing-sugar test changes from blue through green/yellow/orange towards brick-red, depending on concentration.",
                "Protein: add Biuret reagent.",
                "A positive protein test develops a lilac or purple colour.",
                "Lipid: shake the sample with ethanol, then add the ethanolic extract to water.",
                "A positive lipid test forms a cloudy white or milky emulsion; ethanol must be kept away from flames."
            ),
            "Use iodine for starch; a positive result is blue-black. Use Benedict's reagent and heat the mixture in a hot-water bath for reducing sugars; a positive result changes from blue towards green, yellow, orange or brick-red. Add Biuret reagent for protein; a positive result is lilac or purple. For lipids, shake with ethanol and then add water; a milky emulsion indicates lipid. Ethanol is flammable and must be kept away from flames."
        ),
        BiologyTheoryTask(
            "theory-osmosis-03", "bio-transport", "Investigating osmosis",
            "Plan an experiment to investigate how sucrose concentration affects the mass of potato cylinders. State the aim, independent variable, dependent variable, two control variables, method and expected trend.",
            8,
            listOf(
                "Aim: investigate the effect of external sucrose concentration on potato mass or percentage mass change.",
                "Independent variable: sucrose concentration.",
                "Dependent variable: change in mass or percentage change in mass of potato cylinders.",
                "Control variables include cylinder dimensions, potato source, solution volume, immersion time and temperature.",
                "Cut equal-sized cylinders and measure their initial masses.",
                "Place cylinders in labelled sucrose solutions of different concentrations for the same time.",
                "Remove, gently blot consistently and measure final masses.",
                "Calculate percentage mass change and plot against sucrose concentration; mass generally increases in dilute solution and decreases in concentrated solution."
            ),
            "Prepare equal-sized potato cylinders and record their initial masses. Place each in a labelled sucrose solution of known concentration, keeping cylinder dimensions, solution volume, temperature and immersion time constant. After the same period, remove and blot each cylinder in the same way, then record its final mass. Calculate percentage mass change and plot it against sucrose concentration. Water enters potato cells in a more dilute external solution and leaves them in a more concentrated solution, so mass usually rises at low concentrations and falls at high concentrations."
        ),
        BiologyTheoryTask(
            "theory-photosynthesis-04", "bio-nutrition", "Photosynthesis and limiting factors",
            "Explain why increasing light intensity may increase the rate of photosynthesis at first but eventually produces little further increase. Name two other factors that can limit the rate.",
            6,
            listOf(
                "Light provides energy for photosynthesis.",
                "At low light intensity, light may be the limiting factor.",
                "Increasing light intensity increases the rate while light is limiting.",
                "At higher intensity, another factor becomes limiting and the rate levels off.",
                "Carbon dioxide concentration can be limiting.",
                "Temperature can be limiting because photosynthesis involves enzyme-controlled reactions."
            ),
            "Light supplies energy for photosynthesis. When light intensity is low, increasing it can increase the rate because more light energy is available. Eventually another factor, such as carbon dioxide concentration or temperature, limits the process, so further increases in light intensity have little effect. Photosynthesis involves enzyme-controlled reactions, and very high temperatures can reduce enzyme activity."
        ),
        BiologyTheoryTask(
            "theory-circulation-05", "bio-transport", "Double circulation in mammals",
            "Trace the route of a red blood cell from the right ventricle until it returns to the left ventricle. Explain one advantage of double circulation.",
            6,
            listOf(
                "Right ventricle pumps blood into the pulmonary artery.",
                "Blood travels to the lungs and passes through pulmonary capillaries.",
                "Oxygenated blood returns through the pulmonary veins to the left atrium.",
                "Blood passes through the mitral/bicuspid valve into the left ventricle.",
                "The left ventricle pumps blood into the aorta for systemic circulation.",
                "Double circulation keeps pulmonary and systemic circuits separate and supports efficient delivery of oxygenated blood at suitable pressure."
            ),
            "The right ventricle pumps deoxygenated blood through the pulmonary artery to the lungs. After gas exchange, oxygenated blood returns in the pulmonary veins to the left atrium, passes through the mitral valve into the left ventricle, and is pumped into the aorta. Double circulation separates the pulmonary and systemic circuits and allows oxygenated blood to be delivered to the body efficiently."
        ),
        BiologyTheoryTask(
            "theory-ecology-06", "bio-interactions", "Food chains and energy transfer",
            "In a grassland ecosystem, grass is eaten by grasshoppers, which are eaten by frogs, which are eaten by snakes. (a) Write the food chain. (b) Identify the producer and the secondary consumer. (c) Explain why less energy is available at each successive trophic level.",
            6,
            listOf(
                "Correct chain: grass → grasshopper → frog → snake.",
                "Grass is the producer.",
                "Grasshopper is the primary consumer.",
                "Frog is the secondary consumer.",
                "Energy is lost through respiration and released as heat.",
                "Energy is also lost in waste, uneaten material and parts that are not digested or assimilated."
            ),
            "The food chain is grass → grasshopper → frog → snake. Grass is the producer, the grasshopper is the primary consumer and the frog is the secondary consumer. Energy becomes less available at higher trophic levels because organisms use energy in respiration and release heat; energy is also lost in waste, uneaten parts and material that is not assimilated."
        ),
        BiologyTheoryTask(
            "theory-quadrat-07", "bio-populations", "Estimating population density",
            "Four 1 m² quadrats contain 8, 12, 10 and 6 plants. (a) Calculate the mean number of plants per square metre. (b) Estimate the number of plants in a 1,000 m² habitat. (c) State two assumptions or limitations of this estimate.",
            6,
            listOf(
                "Total count = 8 + 12 + 10 + 6 = 36 plants.",
                "Total sampled area = 4 m².",
                "Mean density = 36 ÷ 4 = 9 plants/m².",
                "Estimated population = 9 × 1,000 = 9,000 plants.",
                "Quadrats should be placed randomly and representatively.",
                "Patchy distribution, seasonal change or too few samples can reduce reliability."
            ),
            "The total count is 36 plants in a sampled area of 4 m². Mean density is 36 ÷ 4 = 9 plants/m². Estimated population is 9 × 1,000 = 9,000 plants. This estimate assumes the quadrats were placed randomly and represent the habitat. A clumped distribution, seasonal change or too few samples can make the estimate unreliable."
        ),
        BiologyTheoryTask(
            "theory-genetics-08", "bio-heredity", "A monohybrid genetic cross",
            "In a plant, tallness (T) is dominant to shortness (t). Cross two heterozygous tall plants. Show the parental genotypes, gametes, offspring genotypes and expected genotype and phenotype ratios.",
            8,
            listOf(
                "Parental genotypes: Tt × Tt.",
                "Each parent produces gametes T and t.",
                "Correct combinations: TT, Tt, Tt and tt.",
                "Genotype ratio: 1 TT : 2 Tt : 1 tt.",
                "TT and Tt are tall under complete dominance.",
                "tt is short.",
                "Phenotype ratio: 3 tall : 1 short.",
                "The ratios are expected probabilities for many offspring, not a guarantee for a small family or sample."
            ),
            "The cross is Tt × Tt. Each parent produces T and t gametes. The offspring combinations are TT, Tt, Tt and tt. The genotype ratio is 1 TT : 2 Tt : 1 tt. If T shows complete dominance, TT and Tt are tall while tt is short, giving a phenotype ratio of 3 tall : 1 short. These are expected probabilities, not guaranteed outcomes in a small sample."
        ),
        BiologyTheoryTask(
            "theory-classification-09", "bio-classification", "Classification and use of a dichotomous key",
            "Explain why organisms are classified and how a dichotomous key identifies an unfamiliar specimen. State the main taxonomic ranks in order, give the rules for writing a scientific name, and explain why observable diagnostic features are used.",
            8,
            listOf(
                "Classification groups organisms according to shared characteristics and evolutionary relationships, helping identification and systematic study.",
                "A dichotomous key presents a sequence of paired alternative statements (couplets).",
                "At each couplet, choose the statement that best matches the specimen and follow its direction or number until an identification is reached.",
                "Each pair should contain clear, mutually exclusive alternatives based on diagnostic characters.",
                "Use observable and relatively stable features; avoid vague, subjective or environmentally changeable descriptions where possible.",
                "The principal taxonomic ranks are kingdom, phylum (division in plants), class, order, family, genus and species.",
                "In binomial nomenclature, the genus name begins with a capital letter and the specific epithet with a lowercase letter; both are italicised when printed (or separately underlined when handwritten).",
                "Observable diagnostic features make identification repeatable and allow another person to check the classification."
            ),
            "Classification groups organisms using shared characteristics and evidence of evolutionary relationships, making identification and systematic study easier. A dichotomous key presents paired contrasting statements called couplets. At each step, select the statement that matches the specimen and follow its direction until an identification is reached. The alternatives should be clear, mutually exclusive and based on observable diagnostic features. The principal taxonomic ranks, from broad to specific, are kingdom, phylum (division in plants), class, order, family, genus and species. Scientific names use binomial nomenclature: the genus begins with a capital letter and the specific epithet with a lowercase letter; both are italicised in print or separately underlined when handwritten."
        ),
        BiologyTheoryTask(
            "theory-adaptation-10", "bio-adaptation", "Adaptations in contrasting habitats",
            "Compare two adaptations that help a cactus conserve water with two adaptations that help a floating aquatic plant survive. Link each feature to its function.",
            6,
            listOf(
                "Cactus leaves are reduced to spines, lowering leaf surface area and water loss.",
                "A thick waxy cuticle reduces evaporation.",
                "A succulent stem stores water and may carry out photosynthesis.",
                "Floating leaves commonly have stomata mainly on the upper surface exposed to air.",
                "Large air spaces (aerenchyma) provide buoyancy and aid gas movement.",
                "Flexible or reduced supporting tissues may be sufficient because water supports the plant."
            ),
            "A cactus may have leaves reduced to spines, which lowers surface area for water loss, and a thick waxy cuticle that reduces evaporation. Its succulent stem stores water. A floating aquatic plant may have stomata mainly on the upper leaf surface where they contact air, and large air spaces that provide buoyancy and assist gas movement. These features suit the different water conditions of the habitats."
        ),
        BiologyTheoryTask(
            "theory-respiration-11", "bio-respiration", "Aerobic and anaerobic respiration",
            "Compare aerobic respiration with anaerobic respiration in human muscle cells. State where each occurs, the oxygen requirement, the relative energy yield and the products formed.",
            7,
            listOf(
                "Aerobic respiration requires oxygen; anaerobic respiration does not require oxygen.",
                "Glycolysis occurs in the cytoplasm in both pathways.",
                "In eukaryotic cells, most stages of aerobic respiration occur in mitochondria.",
                "Aerobic respiration releases much more energy per glucose molecule than anaerobic glycolysis.",
                "The overall products of aerobic respiration are carbon dioxide and water.",
                "In human muscle cells, anaerobic respiration converts pyruvate to lactate.",
                "Lactate accumulation is associated with intense exercise; it can later be metabolised when oxygen is available."
            ),
            "Both pathways begin with glycolysis in the cytoplasm. Aerobic respiration requires oxygen and, in eukaryotic cells, most of its later stages occur in mitochondria. It releases much more energy per glucose molecule and its overall products are carbon dioxide and water. When oxygen supply cannot meet demand during intense exercise, muscle cells can continue glycolysis by converting pyruvate to lactate. This anaerobic pathway releases far less energy per glucose molecule. Lactate can later be transported and metabolised."
        ),
        BiologyTheoryTask(
            "theory-kidney-12", "bio-excretion", "Urine formation in the nephron",
            "Describe the main stages involved in urine formation in a mammalian kidney, beginning at the glomerulus. Explain why glucose is normally absent from the urine of a healthy person.",
            7,
            listOf(
                "Blood enters the glomerulus through the afferent arteriole.",
                "High hydrostatic pressure drives ultrafiltration into Bowman's capsule.",
                "Water and small solutes enter the filtrate; blood cells and most plasma proteins remain in the blood.",
                "Selective reabsorption returns useful substances such as all filtered glucose, amino acids and needed ions to the blood under normal conditions.",
                "Much water is reabsorbed along the nephron, with the amount regulated partly by antidiuretic hormone.",
                "Tubular secretion moves selected substances from blood into the tubule.",
                "Glucose is normally completely reabsorbed in the proximal convoluted tubule when blood glucose is within the normal range and transport capacity is not exceeded."
            ),
            "Blood enters the glomerulus through the afferent arteriole. The high pressure in its capillaries forces water and small dissolved substances into Bowman's capsule; blood cells and most plasma proteins remain in the blood. As filtrate passes along the nephron, selective reabsorption returns useful substances, including glucose, amino acids and needed ions, to the blood. Water is also reabsorbed, with hormonal regulation helping adjust its amount. Tubular secretion transfers selected substances from blood into the tubule. Glucose is normally absent from urine because it is reabsorbed in the proximal convoluted tubule, provided the filtered load does not exceed the transport capacity."
        ),
        BiologyTheoryTask(
            "theory-support-22", "bio-support", "Plant and animal supporting systems",
            "A student examines a young herbaceous stem, a woody stem and models of animal skeletons. (a) Describe the supporting roles of collenchyma and sclerenchyma. (b) Explain how turgid parenchyma and woody xylem contribute to plant support. (c) Describe the supporting significance of chitin, cartilage and bone in animals. (d) Name examples of bones in the axial and appendicular skeletons. (e) Explain how the skeleton contributes to locomotion and respiratory movement.",
            10,
            listOf(
                "Collenchyma consists of living cells with unevenly thickened primary walls containing cellulose and pectin; it gives flexible support to growing stems, petioles and leaf midribs.",
                "Sclerenchyma cells usually die at maturity and have thick lignified secondary walls; they provide rigid mechanical strength.",
                "Turgid parenchyma supports soft plant organs because water-filled cells press against their walls and maintain firmness.",
                "Woody xylem contains lignified conducting elements and fibres; the lignified secondary walls strengthen the stem while xylem conducts water.",
                "Chitin is a tough structural polysaccharide in the cuticle of arthropods and forms the main material of their exoskeleton.",
                "The arthropod exoskeleton protects soft tissues and provides sites for muscle attachment; moulting is needed because the rigid cuticle cannot expand continuously.",
                "Cartilage is a firm but flexible connective tissue with chondrocytes in an extracellular matrix; it supports structures such as the ear, nose and trachea and covers joint surfaces.",
                "Bone is a strong mineralised connective tissue; collagen gives tensile strength while calcium-phosphate mineral salts provide hardness.",
                "The axial skeleton includes the skull, vertebral column and thoracic cage. The appendicular skeleton includes the pectoral girdle (shoulder girdle) and pelvic girdle (hip girdle), together with the limb bones such as the humerus, radius, ulna, femur, tibia and fibula.",
                "The skeleton supports body shape and posture, protects organs, provides muscle attachment and levers for locomotion; the rib cage also participates in respiratory movement."
            ),
            "Collenchyma is made of living cells with unevenly thickened cellulose- and pectin-containing primary walls. It provides flexible support to growing stems, petioles and leaf midribs. Sclerenchyma cells are usually dead at maturity and have thick lignified secondary walls, giving rigid support. Turgid parenchyma supports soft plant organs through the pressure of water-filled cells against their walls. Woody xylem contains lignified vessels, tracheids and fibres that strengthen stems while conducting water. Chitin is the tough polysaccharide in the arthropod cuticle; the exoskeleton protects the body and provides muscle attachment, but must be shed during moulting for growth. Cartilage is firm but flexible connective tissue found in structures such as the ear, nose, trachea and joint surfaces. Bone is mineralised connective tissue in which collagen provides tensile strength and calcium-phosphate salts provide hardness. The axial skeleton includes the skull, vertebral column and thoracic cage. The appendicular skeleton includes the pectoral girdle and pelvic girdle, together with limb bones such as the humerus, radius, ulna, femur, tibia and fibula. The skeleton maintains body shape and posture, protects delicate organs, provides muscle attachment and acts as a system of levers during locomotion. Movement of the rib cage with the intercostal muscles also contributes to respiratory movement."
        ),
        BiologyTheoryTask(
            "theory-reproduction-13", "bio-reproduction", "Pollination and fertilisation in flowering plants",
            "Distinguish pollination from fertilisation. Trace the events from pollen landing on a compatible stigma to the formation of a seed and fruit.",
            7,
            listOf(
                "Pollination is the transfer of pollen grains from anther to stigma.",
                "Fertilisation is the fusion of male and female gamete nuclei.",
                "A compatible pollen grain hydrates and germinates on the stigma.",
                "A pollen tube grows through the style towards an ovule in the ovary.",
                "The male nucleus or nuclei travel through the pollen tube.",
                "In angiosperms, one haploid male gamete fuses with the haploid egg to form a diploid zygote (2n); the other fuses with the two haploid polar nuclei to form a triploid primary endosperm nucleus (3n). These are the two events of double fertilisation.",
                "The ovule develops into a seed and the ovary usually develops into a fruit."
            ),
            "Pollination is the transfer of pollen from anther to stigma; it is not fertilisation. After compatible pollen lands on the stigma, it can germinate and form a pollen tube that grows down the style towards an ovule. The tube carries two haploid male gametes. One fuses with the haploid egg to form a diploid zygote (2n), which develops into the embryo. The other fuses with the two haploid polar nuclei to form a triploid primary endosperm nucleus (3n); the endosperm nourishes the developing embryo. These two fusion events are called double fertilisation. The ovule develops into a seed, its integuments form the seed coat, and the ovary usually develops into a fruit."
        ),
        BiologyTheoryTask(
            "theory-reproduction-14", "bio-reproduction", "Mammalian reproductive organs and gametes",
            "Describe the functions of the principal male and female reproductive organs in mammals. Trace the route of sperm from its site of production and state where fertilisation and implantation normally occur. Add two structural adaptations of the sperm cell.",
            8,
            listOf(
                "The testes contain seminiferous tubules, where sperm are produced by spermatogenesis; the testes also secrete testosterone.",
                "Sperm mature and are stored in the epididymis.",
                "The vas deferens transports sperm towards the ejaculatory duct and urethra; accessory glands add seminal fluid.",
                "The ovaries contain developing oocytes and follicles and secrete oestrogen and progesterone; the ovulated cell in humans is normally a secondary oocyte, not a completed ovum.",
                "The oviduct receives the ovulated secondary oocyte; fertilisation commonly occurs in the ampulla.",
                "The uterus supports embryo and fetal development; the blastocyst normally implants in the endometrium.",
                "The sperm head contains a haploid nucleus and acrosome; the acrosome helps sperm penetrate egg coverings.",
                "The midpiece contains many mitochondria for ATP supply, while the flagellum propels the sperm."
            ),
            "Sperm are produced in the seminiferous tubules of the testes. They mature and are stored in the epididymis, then pass through the vas deferens and ejaculatory duct into the urethra. Accessory glands add fluids that form semen. The ovaries contain developing oocytes within follicles and secrete oestrogen and progesterone. At ovulation, a secondary oocyte is released into the oviduct; fertilisation commonly occurs in its ampulla. The resulting early embryo travels towards the uterus and the blastocyst normally implants in the endometrium. The sperm head carries a haploid nucleus and an acrosome containing enzymes that assist penetration of egg coverings. The mitochondria-rich midpiece supplies ATP, and the flagellum provides movement."
        ),
        BiologyTheoryTask(
            "theory-reproduction-15", "bio-reproduction", "Controlled cross-pollination and double fertilisation",
            "A plant breeder wants to cross two selected varieties of a flowering plant. Describe how the breeder can prevent unwanted self-pollination, transfer the chosen pollen and confirm the biological events that follow pollination.",
            7,
            listOf(
                "Select a healthy recipient flower before its anthers release pollen (before anther dehiscence).",
                "Remove the recipient flower's anthers carefully (emasculation) without damaging the stigma or ovary.",
                "Cover or bag the flower to prevent pollen from unwanted sources reaching the stigma.",
                "When the stigma is receptive, apply pollen collected from the selected donor plant.",
                "Rebag and label the flower with the cross, date and parent identities; include a suitable control.",
                "A compatible pollen grain germinates on the stigma and forms a pollen tube that grows through the style towards an ovule.",
                "Double fertilisation forms a diploid zygote (2n) and a triploid primary endosperm nucleus (3n); the ovule develops into a seed and the ovary usually into a fruit."
            ),
            "Choose a recipient flower before its anthers dehisce. Remove the anthers (emasculation), taking care not to injure the stigma or ovary, and immediately bag the flower to exclude unwanted pollen. When the stigma is receptive, apply pollen from the selected donor and then rebag and label the flower. A control flower should be included to help interpret the result. Pollination is only pollen transfer. A compatible pollen grain germinates and grows a pollen tube down the style. In angiosperms, one male gamete fuses with the egg to form a diploid zygote (2n), while the other fuses with the two polar nuclei to form a triploid primary endosperm nucleus (3n). The ovule becomes a seed and the ovary usually becomes a fruit."
        ),
        BiologyTheoryTask(
            "theory-reproduction-16", "bio-reproduction", "Seed germination investigation",
            "Plan an experiment to investigate the external conditions required for seed germination. State the variables, describe suitable experimental groups, explain the expected observations and distinguish epigeal from hypogeal germination.",
            8,
            listOf(
                "Aim: determine the effects of water, oxygen and suitable temperature on germination of viable seeds.",
                "Identify the independent variable for each comparison (one condition changed at a time) and the dependent variable (number or percentage of seeds germinated).",
                "Keep seed species, viability, number of seeds, container, observation period and other relevant conditions constant.",
                "A moist, aerated group kept warm provides the favourable comparison; a dry group tests the need for water.",
                "A waterlogged or oxygen-excluded group tests the need for oxygen; a cool group tests the need for a suitable temperature.",
                "Expected results: the favourable group germinates; lack of water or oxygen prevents normal germination, while unsuitable low temperature may delay or inhibit it.",
                "During germination the seed absorbs water (imbibition), metabolism and enzyme activity increase, the radicle usually emerges first and the plumule develops into the shoot.",
                "Epigeal germination lifts cotyledons above the soil through hypocotyl elongation (e.g. bean); hypogeal germination keeps cotyledons below the soil as the epicotyl elongates (e.g. pea)."
            ),
            "Use equal numbers of viable seeds of one species in labelled containers. Keep seed number, container, observation period and other conditions constant. Provide a favourable group with moist but aerated material at a suitable temperature. Compare it with groups lacking water, lacking oxygen (for example, seeds submerged in boiled-and-cooled water under an oil layer) or kept too cold. Change one factor at a time. Record the number germinated daily and calculate percentage germination as (number germinated ÷ total viable seeds) × 100. In germination, the seed absorbs water by imbibition; enzymes and respiration become active; stored food is mobilised; the radicle usually emerges first, followed by the plumule. In epigeal germination, hypocotyl elongation raises the cotyledons above ground, as in bean. In hypogeal germination, the cotyledons remain below ground while the epicotyl elongates, as in pea."
        ),
        BiologyTheoryTask(
            "theory-reproduction-17", "bio-reproduction", "Courtship, insect metamorphosis and embryo nourishment",
            "Explain four forms of courtship behaviour in animals. Describe the life history of a housefly, compare complete metamorphosis in a butterfly with incomplete metamorphosis in a cockroach, and compare yolk and placenta in embryo nourishment.",
            10,
            listOf(
                "Pairing brings a male and female together before mating.",
                "Display involves signals or actions that attract a mate; the peacock's tail display is an example.",
                "Territoriality involves defending an area or resource that may improve access to mates; territorial behaviour occurs in lizards and other animals.",
                "Seasonal migration brings animals to breeding sites; examples include herrings, eels and migratory birds.",
                "The housefly undergoes complete metamorphosis: egg, larva (maggot), pupa and adult.",
                "The larva is the main feeding and growth stage; the pupa is a non-feeding transformation stage from which the adult emerges.",
                "Yolk supplies stored nutrients to embryos in eggs of fish, toads and birds; bird albumen also supplies water/protein and cushions the embryo.",
                "In most mammals, the placenta enables exchange of oxygen, nutrients and wastes between maternal and fetal circulations; maternal and fetal blood normally do not mix directly.",
                "A butterfly undergoes complete metamorphosis: egg, larva (caterpillar), pupa (chrysalis) and adult.",
                "A cockroach undergoes incomplete metamorphosis: egg case (ootheca), nymph and adult; there is no pupal stage."
            ),
            "Courtship may involve pairing, in which a male and female come together; display, such as the peacock's tail display; territoriality, in which an animal defends a breeding area or resource; and seasonal migration to breeding sites, as in herrings, eels and many birds. The housefly undergoes complete metamorphosis: egg → larva (maggot) → pupa → adult. The larva feeds and grows, while the pupa is a non-feeding stage in which adult structures develop. A butterfly also undergoes complete metamorphosis through egg, caterpillar, chrysalis and adult stages. A cockroach undergoes incomplete metamorphosis through an egg case (ootheca), nymph and adult; it has no pupal stage. Yolk stored in eggs of fish, toads and birds nourishes the embryo; bird albumen supplies water and proteins and cushions it. In most mammals, the placenta allows oxygen and nutrients to pass to the fetus and wastes to pass to the mother, while maternal and fetal blood normally remain separate."
        ),
        BiologyTheoryTask(
            "theory-reproduction-18", "bio-reproduction", "Comparison of vertebrate reproduction",
            "Compare reproduction in fish, amphibians, reptiles, birds and mammals. Refer to fertilisation, egg or embryo development, number of offspring and parental care. Include one qualification to avoid overgeneralisation.",
            7,
            listOf(
                "Many bony fish release eggs and sperm into water and commonly have external fertilisation; many produce large numbers of eggs.",
                "Many amphibians, such as frogs, lay jelly-covered eggs in water and commonly have external fertilisation; development may include a tadpole larva.",
                "Reptiles have internal fertilisation; many lay leathery-shelled amniotic eggs on land, although some retain eggs or give birth to live young.",
                "Birds have internal fertilisation and lay hard-shelled amniotic eggs; incubation supports embryonic development.",
                "Mammals have internal fertilisation; most develop embryos in the uterus and nourish them through a placenta, while monotremes lay eggs.",
                "Parental care varies: many birds feed or protect young, while the degree and form of care differ widely among fish, amphibians, reptiles and mammals.",
                "These are broad patterns, not absolute rules; reproductive strategy and parental care vary among species within each vertebrate group."
            ),
            "Many bony fish release eggs and sperm into water, so fertilisation is commonly external and large numbers of eggs may be produced. Many amphibians, including frogs, lay jelly-covered eggs in water and also commonly have external fertilisation; their young may develop as aquatic tadpoles. Reptiles have internal fertilisation and many lay leathery-shelled amniotic eggs on land, although live-bearing species occur. Birds have internal fertilisation, lay hard-shelled amniotic eggs and incubate them. Mammals have internal fertilisation; most develop embryos in the uterus and use a placenta, but monotremes lay eggs. Parental care varies among and within these groups. These descriptions are typical patterns rather than universal rules."
        ),
        BiologyTheoryTask(
            "theory-reproduction-19", "bio-reproduction", "Fruit classification and seed dispersal",
            "Classify mango, tomato, orange, pea pod, maize grain, strawberry and pineapple. Explain how the structure of selected fruits relates to their likely dispersal mechanisms.",
            8,
            listOf(
                "Mango is a simple fleshy drupe with a stony endocarp enclosing one seed.",
                "Tomato is a simple fleshy berry with a soft pericarp and several seeds.",
                "Orange is a hesperidium, a specialised berry with a leathery rind and juicy segments.",
                "Pea pod is a dry dehiscent legume that splits along its sutures at maturity.",
                "Maize grain is a dry indehiscent caryopsis in which the fruit wall is fused to the seed coat.",
                "Strawberry is an aggregate accessory fruit; its small achenes are the individual true fruits.",
                "Pineapple is a multiple fruit formed from the fruits and associated tissues of many flowers in an inflorescence.",
                "Fleshy fruits may be eaten by animals; coconut can be carried by water; dry pods may scatter seeds explosively; winged or light fruits may be carried by wind."
            ),
            "Mango is a drupe with a stony endocarp, tomato is a berry, and orange is a hesperidium. A pea pod is a dry dehiscent legume that splits at maturity, while maize is an indehiscent caryopsis with the fruit wall fused to the seed coat. Strawberry is an aggregate accessory fruit: the achenes are the true fruits. Pineapple is a multiple fruit formed from an inflorescence. Fleshy fruits may be eaten by animals, coconut fruits can float and be carried by water, pea pods can scatter seeds by explosive splitting, and light or winged fruits may be dispersed by wind."
        ),
        BiologyTheoryTask(
            "theory-reproduction-20", "bio-reproduction", "Pollination types and floral adaptations",
            "Distinguish self-pollination from cross-pollination. Compare the features of insect-pollinated and wind-pollinated flowers, and explain axile, marginal and parietal placentation.",
            8,
            listOf(
                "Self-pollination transfers pollen to the stigma of the same flower or another flower on the same plant; cross-pollination transfers pollen between plants of the same species.",
                "Insect-pollinated flowers commonly have conspicuous petals, scent and nectar that attract insect visitors.",
                "Their pollen is often relatively heavy, sticky or spiny, and the stigma is commonly sticky; floral structures may contact visiting insects.",
                "Wind-pollinated flowers commonly have small inconspicuous petals and little or no scent or nectar.",
                "They commonly have exposed dangling anthers, abundant small light pollen and large feathery stigmas that trap airborne pollen.",
                "Axile placentation has ovules attached to a central axis in a multilocular ovary.",
                "Marginal placentation has ovules attached along the margin of a single carpel; parietal placentation has ovules attached to the inner ovary wall.",
                "Pollination is pollen transfer; fertilisation occurs later when male and female gamete nuclei fuse."
            ),
            "Self-pollination transfers pollen to a stigma in the same flower or another flower on the same plant. Cross-pollination transfers pollen between plants of the same species. Insect-pollinated flowers often attract insects with conspicuous petals, scent and nectar; their pollen is commonly sticky or spiny and the stigma sticky. Wind-pollinated flowers are often inconspicuous, produce abundant light pollen, have exposed dangling anthers and possess large feathery stigmas. In axile placentation, ovules attach to a central axis in a multilocular ovary. In marginal placentation, ovules attach along the margin of one carpel. In parietal placentation, ovules attach to the inner wall of the ovary. Pollination is pollen transfer, whereas fertilisation is the later fusion of gamete nuclei."
        ),
        BiologyTheoryTask(
            "theory-reproduction-21", "bio-reproduction", "Gametogenesis and the menstrual cycle",
            "Explain spermatogenesis and oogenesis, then describe the main hormonal events of a typical menstrual cycle. State the roles of FSH, LH, oestrogen and progesterone.",
            8,
            listOf(
                "Spermatogenesis occurs in the seminiferous tubules; diploid germ cells undergo meiosis and differentiation to form haploid sperm cells.",
                "In human oogenesis, a primary oocyte completes meiosis I to form a large haploid secondary oocyte and a small first polar body; the secondary oocyte is ovulated while arrested in metaphase II, and completes meiosis II only after sperm entry, producing the ovum and a second polar body.",
                "FSH from the anterior pituitary stimulates ovarian follicle development and supports oestrogen secretion.",
                "Oestrogen from developing follicles promotes repair and thickening of the endometrium; sustained high oestrogen contributes to the LH surge.",
                "The LH surge triggers ovulation, the release of the secondary oocyte from the mature follicle.",
                "The ruptured follicle forms the corpus luteum, which secretes progesterone and some oestrogen.",
                "Progesterone maintains a thick, secretory endometrium suitable for possible implantation and exerts negative feedback on pituitary gonadotrophins.",
                "If pregnancy does not occur, the corpus luteum degenerates, progesterone and oestrogen levels fall, and the endometrium is shed during menstruation."
            ),
            "Spermatogenesis occurs in the seminiferous tubules of the testes. Diploid spermatogenic cells undergo meiosis and differentiation to form haploid spermatozoa. In human oogenesis, a primary oocyte completes meiosis I to form a secondary oocyte and a first polar body. The secondary oocyte is ovulated while arrested in metaphase II; sperm entry triggers completion of meiosis II, producing the ovum and a second polar body. During the menstrual cycle, FSH stimulates follicle development. The developing follicle secretes oestrogen, which repairs and thickens the endometrium. Sustained high oestrogen contributes to an LH surge, which triggers ovulation. The ruptured follicle becomes the corpus luteum and secretes progesterone. Progesterone maintains the endometrium in a secretory state. If pregnancy does not occur, the corpus luteum degenerates, ovarian hormone levels fall and menstruation occurs."
        ),
        BiologyTheoryTask(
            "theory-reproduction-22", "bio-reproduction", "Implantation, placenta, birth and reproductive health",
            "Trace early human development from fertilisation to implantation. Explain the functions of the placenta and describe the hormonal basis of labour. Compare two contraceptive methods and explain why condoms are also relevant to STI prevention.",
            8,
            listOf(
                "Fertilisation normally occurs in the ampulla of the oviduct and produces a diploid zygote.",
                "The zygote undergoes cleavage divisions to form a morula and then a blastocyst as it moves towards the uterus.",
                "The blastocyst attaches to and implants in the endometrium; implantation is not the same as fertilisation.",
                "The placenta allows exchange of oxygen, nutrients and fetal wastes between maternal and fetal circulations without their blood normally mixing directly.",
                "The placenta also has endocrine functions, including secretion of hormones that help maintain pregnancy; the umbilical cord connects fetus and placenta.",
                "Near term, hormonal and local signals increase uterine responsiveness; oxytocin and prostaglandins promote uterine contractions in a positive-feedback process during labour.",
                "Contraceptive options include abstinence; barrier methods (male/female condoms, diaphragm and spermicides); hormonal pills, injections and implants; copper or hormonal intrauterine devices (IUDs); fertility-awareness or safe-period methods; withdrawal; and sterilisation (vasectomy or tubal ligation). A hormonal implant mainly prevents ovulation and/or thickens cervical mucus; a copper IUD creates local effects that impair fertilisation.",
                "Condoms provide a physical barrier that reduces pregnancy and many STI risks, but protection is not absolute; most other contraceptive methods do not protect against STIs."
            ),
            "Fertilisation normally occurs in the ampulla of the oviduct and forms a diploid zygote. The zygote divides by cleavage to form a morula and then a blastocyst, which travels to the uterus and implants in the endometrium. The placenta enables exchange of oxygen and nutrients from the mother to the fetus and removal of fetal wastes; maternal and fetal blood normally do not mix directly. The placenta also secretes hormones that support pregnancy, and the umbilical cord connects the fetus to it. At term, hormonal and local signals prepare the uterus for labour. Oxytocin and prostaglandins promote contractions, and contractions stimulate further oxytocin release in a positive-feedback process. Contraceptive methods include abstinence; male and female condoms; oral contraceptive pills; hormonal injections and implants; copper and hormonal intrauterine devices (IUDs); diaphragms and spermicides; fertility-awareness or safe-period methods; withdrawal; vasectomy; and tubal ligation. An implant acts mainly through hormonal effects such as suppressing ovulation and thickening cervical mucus, while a copper IUD creates a local environment that impairs fertilisation. Condoms provide a physical barrier that reduces pregnancy and many STI risks, although protection is not absolute. Most other contraceptive methods do not protect against STIs."
        ),
        BiologyTheoryTask(
            "theory-variation-14", "bio-variation", "Continuous and discontinuous variation",
            "Differentiate continuous variation from discontinuous variation. Give two examples of each and explain the roles of genes and the environment in producing variation.",
            7,
            listOf(
                "Continuous variation shows a range of values with many intermediate forms.",
                "Examples include human height and body mass.",
                "Discontinuous variation falls into distinct categories with no usual intermediate category for the trait as measured.",
                "Examples include ABO blood group and the ability to taste PTC (as commonly taught in introductory genetics).",
                "Continuous traits are often influenced by many genes (polygenic inheritance).",
                "Environmental factors such as nutrition and health can also affect continuous traits.",
                "Discontinuous traits are often strongly influenced by one or a few genes, although the genetic basis varies by trait."
            ),
            "Continuous variation shows a range of values, often with many intermediate forms; human height and body mass are examples. Such traits are commonly influenced by many genes and can also be affected by environmental factors such as nutrition and health. Discontinuous variation places individuals into distinct categories, such as ABO blood groups. Discontinuous traits are often controlled by one or a few genes, although this is not a universal rule. The pattern depends on the genetic and environmental influences on the particular characteristic."
        ),
        BiologyTheoryTask(
            "theory-soil-15", "bio-soil", "Comparing soil types and drainage",
            "A farmer compares sandy, clayey and loamy soils. Describe how their particle size, drainage, water retention and suitability for crop growth differ. Explain why loam is often useful for cultivation.",
            7,
            listOf(
                "Sandy soil has relatively large particles and large pore spaces.",
                "Sandy soil usually drains quickly and retains relatively little water and dissolved nutrients.",
                "Clayey soil has very small particles and small pore spaces.",
                "Clayey soil usually drains slowly and retains more water, but may become waterlogged and poorly aerated.",
                "Loam contains a mixture of sand, silt and clay, often with organic matter.",
                "Loam can provide a balance of drainage, water retention, aeration and nutrient-holding capacity.",
                "Soil suitability also depends on structure, organic matter, pH, climate and the crop being grown."
            ),
            "Sandy soil contains relatively large particles with large pore spaces, so water drains quickly and little water or dissolved nutrient is retained. Clayey soil has very small particles and pore spaces; it holds more water but drains slowly and can become waterlogged and poorly aerated. Loam contains a mixture of sand, silt and clay and often organic matter. It can provide a useful balance of drainage, water retention, aeration and nutrient-holding capacity. The best soil for a crop also depends on soil structure, pH, organic matter, climate and the crop's requirements."
        ),
        BiologyTheoryTask(
            "theory-growth-16", "bio-growth", "Comparing mitosis and meiosis",
            "A diploid cell has 2n = 6 chromosomes. (a) Describe the main events of mitosis. (b) Describe the two meiotic divisions, including the behaviour of homologous chromosomes and sister chromatids. (c) State the number and chromosome complement of the products of each process. (d) Explain one biological importance of each process.",
            8,
            listOf(
                "Mitosis is the usual nuclear division in somatic (body) cells; it is one nuclear division following one round of DNA replication, after which replicated chromosomes align individually and sister chromatids separate.",
                "Mitosis produces two daughter cells, each normally diploid with 6 chromosomes and genetically very similar to the parent cell.",
                "Meiosis follows one round of DNA replication but consists of two nuclear divisions, meiosis I and meiosis II, with no DNA replication between them.",
                "In prophase I, homologous chromosomes pair to form bivalents and crossing over may occur between non-sister chromatids.",
                "At anaphase I, homologous chromosomes separate while sister chromatids remain joined; chromosome number is halved in each resulting cell.",
                "At anaphase II, centromeres divide and sister chromatids separate, producing four haploid products.",
                "Each normal meiotic product has 3 chromosomes; crossing over and independent assortment contribute to genetic variation.",
                "In animals, mitosis in somatic cells supports growth and tissue repair; meiosis occurs in germ-line cells in the reproductive organs to produce haploid gametes. In plants, meiosis produces spores. Meiosis helps maintain chromosome number across sexual generations."
            ),
            "Mitosis is the normal nuclear division in somatic (body) cells of multicellular animals and supports growth and tissue repair. It consists of one nuclear division after DNA replication. Replicated chromosomes align individually at the equator, and sister chromatids separate when centromeres divide. Cytokinesis normally produces two daughter cells. For a parent cell with 2n = 6, each daughter normally has six chromosomes and remains diploid. Mitosis supports growth, tissue repair and asexual reproduction.\n\nMeiosis has one round of DNA replication followed by two nuclear divisions. During prophase I, homologous chromosomes pair as bivalents and non-sister chromatids may exchange corresponding segments by crossing over. Homologous chromosomes separate in anaphase I while sister chromatids remain joined, producing two haploid cells. There is no DNA replication between meiosis I and meiosis II. In anaphase II, centromeres divide and sister chromatids separate. The process normally produces four haploid products, each with three chromosomes in this example. Crossing over and independent assortment contribute to genetic variation. In animals, meiosis occurs in germ-line cells in the reproductive organs and produces haploid gametes; in plants it produces spores. It helps maintain the chromosome number of a species after fertilisation."
        ),
        BiologyTheoryTask(
            "theory-coordination-17", "bio-coordination", "Reflex arc and voluntary action",
            "A learner accidentally touches a hot surface and withdraws the hand. (a) Describe the pathway of the reflex response from receptor to effector. (b) State two differences between this reflex and a voluntary action.",
            8,
            listOf(
                "Heat/pain receptors in the skin detect the potentially damaging stimulus.",
                "A sensory (afferent) neurone carries impulses towards the spinal cord, entering through a dorsal root.",
                "A relay neurone or spinal interneurone links the sensory pathway to motor output.",
                "A motor (efferent) neurone carries impulses out through a ventral root towards the effector.",
                "The arm muscle acts as the effector and contracts to withdraw the hand.",
                "The response is rapid and automatic; conscious decision-making is not required before the initial withdrawal.",
                "A voluntary action is consciously initiated or directed by the brain.",
                "Reflex actions are generally stereotyped and protective, whereas voluntary actions are selected or modified according to intention."
            ),
            "Receptors in the skin detect the harmful heat stimulus and generate impulses. A sensory neurone carries the impulses towards the spinal cord through a dorsal root. A relay neurone in the spinal cord connects the sensory pathway to a motor neurone. The motor neurone carries impulses out through a ventral root to the arm muscle, which contracts and withdraws the hand. The response is rapid and automatic, so the initial withdrawal does not wait for conscious decision-making. A voluntary action is consciously initiated or directed by the brain and can be selected or modified according to intention; a reflex is generally more stereotyped and protective."
        ),
        BiologyTheoryTask(
            "theory-coordination-18", "bio-coordination", "Endocrine glands and hormone imbalance",
            "Describe the functions of growth hormone, thyroxine and insulin. For each, give one effect associated with under-secretion or over-secretion. Explain the role of thyroxine in tadpole metamorphosis.",
            8,
            listOf(
                "Growth hormone is secreted by the anterior pituitary and supports body growth and metabolism.",
                "Growth hormone deficiency during childhood can cause pituitary dwarfism.",
                "Excess growth hormone before epiphyseal closure can cause gigantism; excess after closure can cause acromegaly.",
                "Thyroxine is secreted by the thyroid gland and influences metabolic rate, growth and development.",
                "Thyroid hormone deficiency reduces metabolic activity and may impair growth; excess can cause hyperthyroid effects.",
                "Insulin is secreted by pancreatic beta cells and lowers blood glucose by promoting uptake and storage.",
                "Insulin deficiency or reduced action contributes to diabetes mellitus; excessive insulin can cause hypoglycaemia.",
                "Thyroxine coordinates tadpole metamorphosis, including limb development, tail resorption and changes in organ systems."
            ),
            "Growth hormone from the anterior pituitary supports growth. Too little during childhood can cause pituitary dwarfism; too much before the growth plates close can cause gigantism, while excess after closure can cause acromegaly. Thyroxine from the thyroid influences metabolic rate, growth and development. Deficiency reduces metabolic activity and excess produces hyperthyroid effects. Insulin from pancreatic beta cells lowers blood glucose by promoting uptake and storage; deficiency or reduced action contributes to diabetes mellitus, while excessive insulin may cause hypoglycaemia. In tadpoles, thyroxine coordinates metamorphosis, including limb development, tail resorption and changes in the digestive and respiratory systems."
        ),
        BiologyTheoryTask(
            "theory-coordination-19", "bio-coordination", "Homeostasis in mammals",
            "Explain how a mammal responds when body temperature rises, and describe how ADH and the liver contribute to maintaining the internal environment.",
            8,
            listOf(
                "Homeostasis regulates internal conditions within ranges compatible with normal cell function.",
                "Thermoreceptors and the hypothalamus detect and coordinate responses to a rise in body temperature.",
                "Skin arterioles undergo vasodilation, increasing blood flow near the surface and heat loss.",
                "Sweat secretion increases and evaporation removes heat; hairs lie flatter and behaviour may reduce heat gain.",
                "Osmoreceptors in the hypothalamus detect increased blood osmotic concentration and promote ADH release.",
                "ADH increases collecting-duct water permeability, increasing water reabsorption and producing a smaller volume of concentrated urine.",
                "The liver stores excess glucose as glycogen and can release glucose between meals.",
                "The liver deaminates excess amino acids and converts toxic ammonia to urea, which the kidneys excrete."
            ),
            "Homeostasis keeps internal conditions within ranges that allow cells to function. When body temperature rises, thermoreceptors signal the hypothalamus, which coordinates increased skin blood flow by vasodilation and increased sweating. Evaporation removes heat, and behavioural responses can reduce heat gain. When blood water potential falls, hypothalamic osmoreceptors promote ADH release from the posterior pituitary. ADH increases the water permeability of kidney collecting ducts, so more water is reabsorbed and a smaller volume of concentrated urine is produced. The liver helps regulate blood glucose by storing glucose as glycogen after meals and releasing it between meals. It also deaminates excess amino acids and converts toxic ammonia to urea, which is carried to the kidneys for excretion."
        ),
        BiologyTheoryTask(
            "theory-coordination-20", "bio-coordination", "Sense organs and defects",
            "Describe how the eye and ear detect stimuli. Name three eye defects and state an appropriate correction or management for each.",
            8,
            listOf(
                "The cornea and lens refract light to focus an image on the retina.",
                "Rods support dim-light vision; cones support colour vision and high visual acuity.",
                "Retinal signals pass through the optic nerve to the brain.",
                "Cochlear hair cells in the organ of Corti convert mechanical vibration into auditory nerve signals.",
                "Semicircular canals detect rotational head movement and contribute to balance.",
                "Myopia focuses distant images in front of the retina and is corrected with a concave lens.",
                "Hypermetropia focuses near images behind the retina and is commonly corrected with a convex lens.",
                "Presbyopia involves reduced lens elasticity and accommodation; convex reading or multifocal lenses may help. Cataract and glaucoma require different clinical management."
            ),
            "The cornea and lens refract incoming light towards the retina. Rods are sensitive in dim light, while cones support colour vision and high acuity. Retinal signals travel through the optic nerve to the brain. In the ear, vibrations are transmitted through the middle-ear ossicles to the cochlea, where hair cells in the organ of Corti convert mechanical stimulation into nerve signals. The semicircular canals detect rotational head movement and contribute to balance. Myopia causes distant images to focus in front of the retina and is corrected with a concave lens. Hypermetropia causes near images to focus behind the retina and is commonly corrected with a convex lens. Presbyopia is reduced accommodation due to age-related lens changes and may be helped by reading or multifocal lenses. Cataract is lens opacity; glaucoma damages the optic nerve and requires clinical treatment rather than ordinary spectacles."
        ),
        BiologyTheoryTask(
            "theory-coordination-21", "bio-coordination", "WAEC practical observation and drawing",
            "Describe how you would make a biological drawing and observation record of a neurone slide and a mammalian skin section. State two safety or reliability precautions for a reflex demonstration.",
            7,
            listOf(
                "Identify the specimen and record magnification or scale where required.",
                "Draw what is actually visible using clear, single, proportional outlines.",
                "Use straight non-crossing label lines and label only identifiable structures.",
                "For a neurone, identify the cell body, nucleus, dendrites and axon where visible.",
                "For skin, identify epidermis, dermis and structures such as hair follicles, sweat glands or blood vessels where visible.",
                "Use a safe non-harmful stimulus, obtain consent and work under appropriate supervision.",
                "Do not touch the cornea, use a flame or apply painful heat; record observations and limitations honestly."
            ),
            "First identify the specimen and record its magnification or scale. Make a large, clear and proportionate drawing using single outlines without decorative shading. Use straight non-crossing label lines and label only structures that can actually be distinguished. On a neurone slide, identify the cell body, nucleus, dendrites and axon where visible. On a skin section, identify the epidermis, dermis, and structures such as hair follicles, sweat glands or blood vessels where visible. For a reflex demonstration, use a safe non-harmful stimulus, obtain consent and work under appropriate supervision. Never touch the cornea, use a flame or apply painful heat; record observations and limitations honestly."
        ),

        BiologyTheoryTask(
            "theory-reproduction-23", "bio-reproduction", "Puberty, antenatal care, labour and lactation",
            "Explain the development of secondary sexual characteristics at puberty. Define antenatal care and state its purposes. Describe the stages of labour and distinguish the roles of oxytocin and prolactin.",
            15,
            listOf(
                "Puberty is the period when hormonal changes bring reproductive organs towards maturity and secondary sexual characteristics develop.",
                "The pituitary gonadotropins FSH and LH regulate gonadal activity during puberty.",
                "Testosterone contributes to facial/body hair growth, voice deepening and increased muscle development in boys.",
                "Oestrogens contribute to breast development, pelvic widening and changes in fat distribution in girls.",
                "Pubic and axillary hair growth and a growth spurt occur in both sexes.",
                "Primary sexual characteristics are reproductive organs; secondary characteristics are features that develop at puberty but are not themselves gamete-producing organs.",
                "Antenatal care is planned monitoring and support provided during pregnancy before birth.",
                "Antenatal care monitors maternal and fetal wellbeing and helps identify risks early.",
                "Monitoring may include blood pressure, weight, fetal growth, urine and blood tests or infection screening as appropriate.",
                "Counselling includes nutrition, medicine safety, avoidance of alcohol and tobacco, warning signs and birth preparedness.",
                "Antenatal care can reduce preventable risks but cannot guarantee a complication-free pregnancy or birth.",
                "The first stage of labour involves cervical dilation.",
                "The second stage is expulsion or delivery of the baby.",
                "The third stage is delivery of the placenta (afterbirth); oxytocin promotes uterine contractions through positive feedback.",
                "Prolactin stimulates milk production, while oxytocin causes milk ejection from the mammary glands."
            ),
            "Puberty is the period when hormonal changes bring the reproductive system towards maturity and secondary sexual characteristics appear. FSH and LH from the pituitary regulate gonadal activity. Testosterone contributes to facial and body hair growth, deepening of the voice and increased muscle development in boys. Oestrogens contribute to breast development, pelvic widening and changes in fat distribution in girls. Pubic and axillary hair growth and a growth spurt occur in both sexes. Primary sexual characteristics are reproductive organs; secondary sexual characteristics are features that develop at puberty but are not themselves gamete-producing organs. Antenatal care is planned monitoring and support during pregnancy. It assesses maternal and fetal wellbeing, identifies risks early and provides counselling on nutrition, medicine safety, harmful exposures, warning signs and birth preparedness. Monitoring may include blood pressure, weight, fetal growth and appropriate blood and urine tests. Antenatal care reduces some preventable risks but cannot guarantee a complication-free birth. Labour has three stages: cervical dilation, delivery of the baby and delivery of the placenta. Oxytocin stimulates uterine contractions and participates in a positive-feedback cycle; prostaglandins also contribute to cervical ripening and contractions. After birth, prolactin stimulates milk production, while oxytocin causes milk ejection."
        ),
        BiologyTheoryTask(
            "theory-reproduction-24", "bio-reproduction", "Reproduction, reproductive differences and the female flower",
            "Answer all parts. (a) Define reproduction. (b) State six differences between asexual and sexual reproduction. (c) Give three advantages of sexual reproduction. (d) Describe the female reproductive structure of a flowering plant. (e) State two external conditions necessary for seed germination.",
            20,
            listOf(
                "Reproduction is the biological process by which living organisms produce new individuals or offspring.",
                "Reproduction ensures continuity or perpetuation of a species from one generation to the next.",
                "Asexual reproduction involves one parent; sexual reproduction involves fusion of gametes, which may be produced by one or two individuals.",
                "Asexual reproduction does not involve gametes; sexual reproduction involves male and female gametes.",
                "Asexual reproduction has no fertilisation or zygote formation; sexual reproduction involves fertilisation and formation of a zygote.",
                "In eukaryotes, asexual reproduction commonly uses mitotic cell division; prokaryotes such as bacteria divide by binary fission. Sexual life cycles include meiosis to reduce chromosome number and fertilisation to restore diploidy.",
                "Asexual offspring are usually genetically very similar or identical to the parent; sexual offspring show genetic variation.",
                "Asexual reproduction is often faster and can produce many offspring rapidly; sexual reproduction often requires more time for gamete formation, transfer and fertilisation.",
                "Sexual reproduction creates new combinations of alleles through meiosis and fertilisation, increasing genetic variation.",
                "Genetic variation means some offspring may be better suited to survive environmental change or disease; it does not guarantee that every offspring is better adapted.",
                "Variation provides the raw material for natural selection and long-term evolutionary change.",
                "The female reproductive part of a flower is the gynoecium or pistil, made of one or more carpels; a typical carpel has stigma, style and ovary.",
                "The stigma receives compatible pollen and commonly has a surface that retains pollen grains.",
                "The style connects the stigma to the ovary and provides a route through which the pollen tube grows.",
                "The ovary encloses one or more ovules; the ovules are attached to the placenta within the ovary.",
                "Each ovule contains an embryo sac with an egg cell and polar nuclei; integuments surround and protect it.",
                "The pollen tube commonly enters the ovule through the micropyle and releases two male gametes.",
                "Double fertilisation forms a diploid zygote and a primary endosperm nucleus; the ovule develops into a seed and the ovary usually develops into a fruit.",
                "Water is required for imbibition, enzyme activation and the metabolic processes that restart in the germinating seed.",
                "Oxygen is required for aerobic respiration, which releases energy for growth of the embryo; a suitable temperature is also needed for enzyme activity."
            ),
            "Reproduction is the biological process by which organisms produce offspring and ensure continuity of their species. Asexual reproduction involves one parent, no gamete fusion and no fertilisation; it normally relies on mitosis and produces offspring that are genetically very similar to the parent. It is often rapid. Sexual reproduction involves the fusion of gametes, formation of a zygote and meiosis within the sexual life cycle; it produces genetic variation and often takes longer. Sexual reproduction creates new allele combinations, which may help some individuals survive environmental change or disease and provide variation on which natural selection acts. The female reproductive organ of a flower is the gynoecium or pistil, consisting of one or more carpels. A typical carpel has a stigma that receives pollen, a style through which the pollen tube grows, and an ovary containing ovules attached to the placenta. Each ovule contains an embryo sac with an egg cell and polar nuclei and is surrounded by integuments. A pollen tube usually enters through the micropyle and releases two male gametes. Double fertilisation forms a diploid zygote and a primary endosperm nucleus; the ovule develops into a seed and the ovary usually into a fruit. Water is needed for imbibition and metabolic activation, oxygen for aerobic respiration, and a suitable temperature for enzyme-controlled reactions."
        ),
        BiologyTheoryTask(
            "theory-reproduction-26", "bio-reproduction", "Conjugation in Paramecium and Spirogyra",
            "Describe the main stages of conjugation in Paramecium and Spirogyra. Compare the processes and explain why conjugation does not immediately increase the number of organisms in either case.",
            10,
            listOf(
                "In Paramecium, two compatible individuals pair temporarily at their oral surfaces; the macronucleus degenerates while the micronucleus is involved in nuclear exchange.",
                "The micronucleus undergoes meiosis to produce four haploid nuclei; three degenerate and the remaining haploid nucleus divides mitotically to form stationary and migratory pronuclei.",
                "The migratory pronuclei pass through a cytoplasmic bridge and are exchanged between partners.",
                "In each partner, the incoming migratory pronucleus fuses with the stationary pronucleus to form a diploid synkaryon; the conjugants then separate and reorganise their nuclei.",
                "Paramecium conjugation exchanges genetic material but does not immediately increase cell number: the two partners remain two individuals; multiplication follows later by binary fission.",
                "In Spirogyra, two compatible filaments align and adjacent cells form projections that develop into conjugation tubes.",
                "The protoplast of one cell rounds off and moves through the tube into the opposite cell; the two gametic contents fuse.",
                "Fusion forms a diploid zygote that develops a thick resistant wall to become a zygospore, which can remain dormant.",
                "When conditions become favourable, the zygospore germinates; meiosis restores the haploid phase and a new filament develops.",
                "Both processes involve sexual nuclear fusion and genetic recombination, but Paramecium exchanges pronuclei between paired cells whereas Spirogyra transfers a whole protoplast through a conjugation tube."
            ),
            "Paramecium conjugation begins when two compatible cells pair temporarily. The macronucleus degenerates, and the micronucleus undergoes meiosis to form four haploid nuclei; three degenerate. The remaining haploid nucleus divides mitotically into stationary and migratory pronuclei. The migratory pronuclei pass through a cytoplasmic bridge and are exchanged. In each cell, the incoming pronucleus fuses with the stationary pronucleus to form a diploid synkaryon. The partners separate and their nuclei reorganise. Conjugation produces genetic recombination but does not immediately increase the number of Paramecium; the two partners remain two cells until later binary fission. In Spirogyra, two filaments align and adjacent cells form conjugation tubes. The protoplast of one cell moves through a tube into the opposite cell, where the gametic contents fuse. A diploid zygote forms and develops a thick resistant wall, becoming a zygospore. The zygospore may remain dormant and later germinates; meiosis restores the haploid phase and a new filament develops. Both processes involve sexual fusion and genetic recombination, but Paramecium exchanges pronuclei while Spirogyra transfers a whole protoplast through a tube. Neither process immediately produces a larger population; cell multiplication follows later developmental or fission stages."
        ),
        BiologyTheoryTask(
            "theory-reproduction-25", "bio-reproduction", "Comparing toad and bird eggs",
            "Compare the eggs of a toad and a domestic fowl. Include their coverings, usual habitat, fertilisation, embryonic development and food reserves. State two similarities.",
            8,
            listOf(
                "Many toads lay numerous eggs in water, often in gelatinous strings or clusters; a domestic fowl egg is normally laid singly.",
                "Toad eggs are soft and surrounded by a jelly-like covering; a fowl egg has a hard calcareous shell and shell membranes.",
                "Toad eggs are adapted to an aquatic environment; the bird egg is laid on land and its shell reduces water loss while remaining porous for gaseous exchange.",
                "Fertilisation is commonly external in toads and many other amphibians; fertilisation is internal in birds before the egg is laid.",
                "A toad embryo develops in water and commonly hatches as a tadpole larva; a chick develops inside the shelled egg and hatches as a young bird.",
                "Both are oviparous and each egg contains a developing embryo and yolk that supplies stored nutrients.",
                "Bird albumen supplies water and proteins and cushions the embryo; the toad's jelly covering protects the eggs and helps keep them moist but is not albumen.",
                "A typical bird egg has specialised structures such as chalazae and an air space between shell membranes; these are not features of a toad egg."
            ),
            "Many toads lay numerous eggs in water, often in jelly-like strings or clusters, whereas a domestic fowl usually lays one egg at a time. Toad eggs are soft and have a gelatinous covering rather than a hard calcareous shell. The bird egg has a hard shell and shell membranes; its shell is porous, allowing gaseous exchange while reducing water loss. Fertilisation is commonly external in toads and many amphibians but internal in birds before the egg is laid. A toad embryo develops in water and commonly hatches as a tadpole, while a chick develops within the shelled egg and hatches as a young bird. Both organisms are oviparous and their eggs contain an embryo and yolk as a stored food reserve. Bird albumen provides water and proteins and cushions the embryo; the toad's jelly covering protects the eggs and helps retain moisture but is not albumen. Chalazae and an air space are specialised features of a typical bird egg, not a toad egg. These are common patterns; amphibian reproductive strategies vary among species."
        ),
        BiologyTheoryTask(
            "theory-genetics-26", "bio-heredity", "Dihybrid inheritance and chromosome number",
            "A pure-breeding black-furred, short-tailed rat (BBtt) is crossed with a pure-breeding brown-furred, long-tailed rat (bbTT). Black fur (B) is dominant to brown fur (b), and long tail (T) is dominant to short tail (t). (a) State the parental genotypes and gametes. (b) Set out the parental gametes in a genetic cross and give the F1 genotype. (c) State the number of F1 offspring expected to show each of the four possible phenotype combinations in a sample of 16. (d) A plant has 2n = 20. State the chromosome number in a pollen grain, a guard cell, the egg cell within an ovule, and a root cell.",
            16,
            listOf(
                "Parental genotypes: BBtt × bbTT.",
                "The BBtt parent can form only Bt gametes; the bbTT parent can form only bT gametes.",
                "Place the Bt gamete from one parent across the top (horizontal) and the bT gamete from the other parent down the side (vertical); parental gamete placement must be clear.",
                "Every fertilisation combines B with b and t with T, producing BbTt offspring.",
                "All F1 offspring have black fur and long tails because B and T are dominant; a 9:3:3:1 ratio does not apply here because each homozygous parent produces only one type of gamete.",
                "Expected black fur with short tail: 0 of 16.",
                "Expected brown fur with long tail: 0 of 16.",
                "Expected black fur with long tail: 16 of 16.",
                "Expected brown fur with short tail: 0 of 16.",
                "A pollen grain is haploid (n = 10) because it develops from a haploid microspore after meiosis.",
                "A guard cell is diploid (2n = 20), like other ordinary cells of the plant sporophyte.",
                "The egg cell inside the embryo sac of the ovule is haploid (n = 10); the ovule itself is a structure containing diploid tissues as well as the haploid female gametophyte.",
                "A root cell is diploid (2n = 20), because it is a somatic cell of the plant sporophyte.",
                "Haploid cells contain one chromosome set; diploid somatic cells contain two sets.",
                "Meiosis halves chromosome number during spore formation; fertilisation restores diploidy in the zygote.",
                "Do not describe the entire ovule as a single haploid cell: distinguish the haploid egg cell/embryo sac from diploid ovule tissues."
            ),
            "The cross is BBtt × bbTT. The first parent forms only Bt gametes and the second forms only bT gametes. Put Bt horizontally and bT vertically in the cross. Every offspring receives B and b for fur colour and t and T for tail length, so all F1 offspring are BbTt. Since black fur and long tail are dominant, all 16 expected offspring have black fur and long tails; the other three phenotype combinations each have an expected count of zero. A 9:3:3:1 ratio would be incorrect for these homozygous parents because each produces only one gamete type. For a plant with 2n = 20, a pollen grain has n = 10 chromosomes, a guard cell has 2n = 20, the egg cell within the embryo sac of an ovule has n = 10, and a root cell has 2n = 20. Pollen and egg cells are haploid; guard and root cells are diploid sporophyte cells. The ovule is not itself one haploid cell: it contains the haploid female gametophyte and diploid sporophytic tissues such as the integuments and nucellus."
        ),

    )

    fun forTopic(topicId: String): List<BiologyTheoryTask> =
        all.filter { it.topicId == topicId }

}
