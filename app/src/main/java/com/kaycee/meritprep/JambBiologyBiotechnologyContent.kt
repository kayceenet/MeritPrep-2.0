package com.kaycee.meritprep

/** Objective-led biotechnology course content aligned to the JAMB Biology syllabus. */
internal object JambBiologyBiotechnologyContent {
    private fun point(heading: String, teaching: String, example: String, examFocus: String) =
        JambDeepPoint(heading, teaching.trimIndent(), example, examFocus)

    private fun check(
        id: String,
        question: String,
        options: List<String>,
        answer: Int,
        explanation: String,
        distractors: List<String>,
        pointIndex: Int
    ): JambDeepCheck {
        require(options.size == 4 && distractors.size == 4 && answer in options.indices)
        return JambDeepCheck(
            id, question, options, answer, explanation,
            distractors.indices.filter { it != answer }.associateWith { distractors[it] },
            pointIndex
        )
    }

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-biotechnology") objectives else emptyList()

    private val objectives = listOf(
        JambDeepObjective(
            "Define biotechnology and distinguish traditional from modern biotechnology.",
            listOf(
                point(
                    "Meaning, scope and biological basis of biotechnology",
                    """Biotechnology is the deliberate use of living organisms, cells, cellular components or biological processes to make useful products or provide services. The central idea is that a biological system is used for a practical purpose. A baker uses yeast metabolism to make dough rise; a dairy processor uses selected bacteria to convert milk sugars into lactic acid; a plant scientist uses sterile tissue culture to multiply valuable crop plants. Biotechnology therefore includes whole organisms, isolated enzymes, cells and genetic material. It is not restricted to laboratories, genetic engineering or computers. The method must be understood from the biological process involved: microorganisms grow and metabolise; enzymes catalyse reactions; plant cells can divide and differentiate; and genes contain information that can be transferred or expressed. The product may be food, a medicine, a crop plant, an industrial chemical or a diagnostic tool. A biotechnology application should be described by naming the biological agent or process, the useful product or service, and the human need it addresses.""",
                    "Yeast is a living microorganism whose fermentation releases carbon dioxide used to make bread dough expand. The yeast is the biological agent; fermentation is the process; raised dough is the useful result.",
                    "A definition should mention the purposeful use of organisms, cells or biological processes and a useful product or service. Merely saying 'the study of living things' is too broad."
                ),
                point(
                    "Traditional and modern approaches",
                    """Traditional biotechnology uses biological processes that people have applied for generations, often without manipulating DNA directly. Examples include fermentation by yeast and bacteria, the use of moulds in selected food processes, and the selection and breeding of plants or animals with desirable characteristics. Modern biotechnology uses more controlled cell, biochemical and molecular methods. Examples include plant tissue culture, recombinant DNA technology, molecular diagnosis and genetic modification. The distinction is about the methods used, not whether the product is old or new. Fermentation can be performed in a modern industrial bioreactor while remaining a microbial process; a traditional crop-breeding programme can use modern DNA markers to select parents more accurately. Tissue culture grows cells, tissues or organs under sterile, controlled conditions on a nutrient medium. Genetic engineering deliberately changes or transfers genetic material. These methods are related but are not synonyms: every genetic-engineering method is a biotechnology application, but not every biotechnology application involves genetic engineering.""",
                    "Making yoghurt with a starter culture is a traditional microbial biotechnology process. Producing human insulin from genetically modified bacteria is a modern recombinant-DNA application.",
                    "Do not define biotechnology as genetic engineering alone. Be ready to classify a named example by the process it uses."
                )
            ),
            listOf(
                "Biotechnology uses biological organisms, cells, components or processes for a useful purpose.",
                "Traditional fermentation is biotechnology even when no DNA is deliberately altered.",
                "Tissue culture, recombinant DNA and genetic engineering are modern applications, but they are not interchangeable terms."
            ),
            listOf(
                check("bio-biotech-01","Which statement best defines biotechnology?",listOf("The classification of all living organisms","The deliberate use of organisms, cells or biological processes to produce useful products or services","The study of fossils and extinct organisms","The treatment of every disease using antibiotics"),1,"Biotechnology applies a biological system or process to a practical purpose, such as food production, crop improvement or medicine.",listOf("Classification is taxonomy, not the definition of biotechnology.","Correct: the definition includes organisms, cells and biological processes used for a practical benefit.","Fossils are studied in palaeontology and evolutionary biology.","Antibiotics are only one class of medical product and do not define the whole field."),0),
                check("bio-biotech-02","Which activity is an example of traditional biotechnology?",listOf("Using yeast fermentation to raise bread dough","Sequencing an entire human genome","Editing a crop gene with CRISPR","Producing a DNA probe in a molecular laboratory"),0,"Bread-making uses the metabolism of yeast to produce carbon dioxide that expands the dough. It is a traditional microbial process.",listOf("Correct: yeast fermentation is a long-established biological process used in food production.","Genome sequencing is a modern molecular technique.","CRISPR gene editing deliberately alters genetic material and is a modern method.","DNA probes are molecular tools used in modern biotechnology."),1),
                check("bio-biotech-03","Which statement correctly distinguishes tissue culture from genetic engineering?",listOf("They are identical terms for changing DNA","Tissue culture grows cells or tissues under controlled sterile conditions; genetic engineering alters genetic material","Tissue culture can only be performed in animals","Genetic engineering always requires growing a whole organism in soil"),1,"Tissue culture is the controlled in-vitro growth of cells, tissues or organs. Genetic engineering changes DNA; the two can be used together but are distinct techniques.",listOf("They are related but not synonymous methods.","Correct: this distinguishes in-vitro growth from deliberate genetic modification.","Plant tissue culture is widely used in crop multiplication; animal cell culture also exists.","Genetic engineering may be carried out in cells or microorganisms under laboratory conditions."),1),
                check("bio-biotech-04","A biotechnology answer is most complete when it identifies",listOf("only the name of a laboratory instrument","the biological agent or process, the useful result and the application","only the country where the product is manufactured","the colour and shape of the finished product"),1,"Naming the biological agent or process, the useful product and its application demonstrates how biotechnology is being used.",listOf("An instrument alone does not explain the biological process or its purpose.","Correct: agent/process, product and application form a clear explanation.","The location of manufacture does not define the biotechnology.","Appearance alone does not explain the biological mechanism or usefulness."),0)
            )
        ),
        JambDeepObjective(
            "Explain applications of biotechnology in agriculture.",
            listOf(
                point(
                    "Plant tissue culture and rapid crop multiplication",
                    """Plant tissue culture is the growth of plant cells, tissues or organs on a sterile nutrient medium under controlled conditions. A small piece of plant tissue called an explant is taken from a suitable parent plant, surface-sterilised, placed on a nutrient medium and maintained under aseptic conditions. The medium supplies mineral nutrients, a carbon source and appropriate plant growth regulators. Cells may divide to form a callus; with suitable hormone balance, shoots and roots can develop, producing plantlets. The plantlets are gradually acclimatised before transfer to field conditions. Micropropagation can multiply selected plants rapidly, throughout the year and from relatively little starting material. It is useful for crops such as banana, plantain, pineapple, cassava and some ornamental or horticultural plants. Properly managed cultures can provide uniform planting material and help produce disease-free stock when clean explants and suitable sanitation procedures are used. Contamination by fungi or bacteria can destroy cultures, and genetic changes during culture may produce off-types, so quality control is essential.""",
                    "A clean shoot tip from a selected banana plant can be multiplied in culture vessels to produce many plantlets for nursery establishment.",
                    "Explain explant, sterile nutrient medium, aseptic technique, multiplication, rooting and acclimatisation. Do not claim that every tissue-cultured plant is automatically virus-free."
                ),
                point(
                    "Crop improvement, biofertilisers and biological pest control",
                    """Biotechnology can support crop production through improved planting material, useful microorganisms and biological control. Biofertilisers contain living microorganisms that make nutrients more available to plants or add nutrients to the soil. Rhizobium inoculants, for example, establish symbiosis with suitable legume roots and fix atmospheric nitrogen into forms that enter the nitrogen cycle. Some free-living or associative bacteria and mycorrhizal fungi can also improve nutrient acquisition. Biopesticides use organisms or biological products to suppress pests; examples include the bacterium Bacillus thuringiensis (Bt), whose selected strains produce proteins toxic to susceptible insect larvae, and certain insect-pathogenic fungi. These methods can reduce dependence on some synthetic inputs, but their effectiveness depends on the target pest, environmental conditions, correct application and resistance management. Crop varieties may also be improved by conventional crossing, selection and, in some cases, genetic engineering. Selective breeding combines inherited variation; genetic engineering introduces or modifies particular genetic material. Neither method removes the need to assess yield, nutritional quality, ecological effects and biosafety.""",
                    "Legume seeds may be inoculated with an appropriate Rhizobium strain to encourage effective root-nodule formation where compatible bacteria are absent or scarce.",
                    "Differentiate biofertiliser from chemical fertiliser and biopesticide from synthetic pesticide. Link each named organism to its actual role."
                )
            ),
            listOf(
                "Tissue culture requires sterile conditions, nutrient medium and suitable plant growth regulators.",
                "Micropropagation can rapidly multiply selected plants but requires acclimatisation and contamination control.",
                "Rhizobium is a nitrogen-fixing symbiont of legumes; Bt is used in biological control of susceptible insect pests."
            ),
            listOf(
                check("bio-biotech-05","In plant tissue culture, the small piece of plant tissue first placed on a nutrient medium is called the",listOf("explant","zygote","pollen grain","stoma"),0,"An explant is the plant tissue or organ selected as the starting material for an in-vitro culture.",listOf("Correct: the explant is the starting plant material used in culture.","A zygote is a fertilised egg cell, not the general name for the starting tissue in micropropagation.","Pollen may be cultured for particular research or breeding purposes, but it is not the general term asked for.","A stoma is a leaf epidermal pore and is not the name of the starting tissue sample."),0),
                check("bio-biotech-06","Why must plant tissue culture vessels and instruments be kept sterile?",listOf("To prevent microbial contamination from outcompeting or damaging the plant culture","To make the plantlets photosynthesise without light","To convert plant cells into bacteria","To remove the need for nutrients in the medium"),0,"Fungi and bacteria can grow rapidly on nutrient media, contaminate the culture and damage or kill the plant tissue.",listOf("Correct: aseptic technique reduces contamination by unwanted microorganisms.","Plantlets still require suitable light during appropriate stages of development.","Plant cells do not become bacteria through tissue culture.","The nutrient medium remains necessary for growth and development."),1),
                check("bio-biotech-07","Rhizobium is used in agriculture mainly because it",listOf("causes leaf rust in cereal crops","fixes atmospheric nitrogen in association with legume roots","produces carbon dioxide for bread-making","kills all soil microorganisms"),1,"Compatible Rhizobium bacteria form root nodules on legumes and fix atmospheric nitrogen into biologically useful nitrogen compounds.",listOf("Leaf rust is caused by pathogenic fungi, not the agricultural role of Rhizobium.","Correct: Rhizobium fixes nitrogen in a symbiotic association with legumes.","Yeast fermentation is used in bread-making; Rhizobium is not the agent.","Rhizobium does not sterilise soil or kill all microorganisms."),2),
                check("bio-biotech-08","Which is an example of a biological pest-control agent used against susceptible insect larvae?",listOf("Bacillus thuringiensis","A synthetic nitrogen fertiliser","A herbicide used to kill weeds","A mechanical hand hoe"),0,"Selected strains of Bacillus thuringiensis produce insecticidal proteins active against susceptible insect larvae.",listOf("Correct: Bt is a microbial biological-control agent.","A fertiliser supplies nutrients; it is not an insect pest-control organism.","A herbicide targets plants, not insect larvae.","A hand hoe is a mechanical tool rather than a biological agent."),2)
            )
        ),
        JambDeepObjective(
            "Explain applications of biotechnology in medicine and the pharmaceutical industry.",
            listOf(
                point(
                    "Medical diagnosis, prevention and treatment",
                    """Medical biotechnology uses cells, microorganisms, enzymes and genetic information to help prevent, diagnose or treat disease. Vaccines expose the immune system to a safe form or component of an infectious agent so that immune memory can develop; vaccine technologies include attenuated or inactivated organisms, purified antigens, recombinant proteins and nucleic-acid platforms. Diagnostic biotechnology includes antigen or antibody tests, polymerase chain reaction (PCR) to amplify selected DNA or RNA sequences after appropriate preparation, and other molecular tests that detect pathogens or inherited variants. These tests can support early diagnosis, outbreak investigation, blood screening and treatment decisions. Biotechnology-derived medicines include some hormones, clotting factors, antibodies and therapeutic enzymes. A test result must be interpreted with the patient's symptoms, timing, test sensitivity and specificity; a positive molecular result does not automatically establish the severity of disease. Safe use depends on validated manufacturing, quality control, correct storage and clinical oversight.""",
                    "A PCR-based test can amplify a selected genetic sequence from a pathogen so that the sequence can be detected in a clinical sample.",
                    "Separate prevention (vaccination), diagnosis (tests) and treatment (therapeutic products). Avoid saying that all vaccines or all medicines are made by genetic engineering."
                ),
                point(
                    "Recombinant products and pharmaceutical manufacture",
                    """Recombinant DNA technology joins selected DNA sequences and introduces the resulting construct into a suitable host cell so that the host can copy the DNA or produce the encoded product. In a simplified insulin example, the human insulin gene sequence or a suitable coding sequence is placed in an expression system, commonly using a plasmid-based method in bacteria or yeast. The engineered cells are grown in controlled fermentation vessels; the product is recovered, processed and purified, and its identity, potency, purity and safety are tested before use. Recombinant methods can also produce some interferons, enzymes, vaccine antigens and other therapeutic proteins. Pharmaceutical biotechnology therefore includes strain or cell-line development, controlled bioprocessing, downstream purification, formulation and quality assurance. A medicine is not ready for use merely because a microorganism makes the desired protein: contaminants, incorrect folding, impurities, endotoxins in relevant bacterial processes and batch variation must be controlled. Some products require complex post-translational modifications, so the choice of host cell matters.""",
                    "Recombinant human insulin can be produced using engineered bacteria or yeast, followed by purification and quality testing before pharmaceutical formulation.",
                    "For a production question, trace DNA construct → host cell → controlled culture/fermentation → product recovery → purification and quality testing. Do not imply that crude culture broth is injected into patients."
                )
            ),
            listOf(
                "Vaccines help prevent disease; diagnostic tests detect pathogens or biological markers; therapeutic products treat disease.",
                "Recombinant DNA products require host cells, controlled production, purification and quality testing.",
                "Insulin, interferons and some enzymes are examples of medically important products that can be produced using recombinant methods."
            ),
            listOf(
                check("bio-biotech-09","Which biotechnology application is primarily used to stimulate immune protection before exposure to a disease?",listOf("Vaccination","Plant micropropagation","Food pasteurisation","Selective breeding of livestock"),0,"Vaccination presents an antigen or safe form of an infectious agent to the immune system and can establish immune memory.",listOf("Correct: vaccination is a preventive medical application.","Micropropagation is used to multiply plants.","Pasteurisation reduces microorganisms in food; it is not vaccination.","Selective breeding is an agricultural improvement method."),2),
                check("bio-biotech-10","The main purpose of PCR in molecular diagnosis is to",listOf("amplify a selected nucleic-acid sequence so it can be detected","convert all proteins into DNA","sterilise every microorganism in a sample","measure the blood pressure of a patient"),0,"PCR makes many copies of a selected DNA target, enabling detection and analysis. RNA targets require a reverse-transcription step before PCR amplification.",listOf("Correct: PCR amplifies a target DNA sequence for detection or analysis.","Proteins are not converted into DNA by PCR.","PCR is not a sterilisation procedure.","Blood pressure is measured using physiological equipment, not PCR."),2),
                check("bio-biotech-11","Which sequence best describes recombinant insulin manufacture?",listOf("Engineered host cells produce insulin, followed by recovery, purification and quality testing","Insulin is collected from untreated soil and injected without processing","A vaccine is mixed with starch to form insulin","Human blood is fermented until insulin appears"),0,"Recombinant insulin production uses an engineered expression system, controlled cell culture and downstream processing to obtain a purified product.",listOf("Correct: expression, recovery, purification and quality assurance are essential stages.","Soil is not a source of pharmaceutical-grade human insulin, and crude material cannot be injected safely.","A vaccine and starch do not produce insulin.","Blood is not fermented to manufacture insulin."),2),
                check("bio-biotech-12","Why is purification and quality testing essential after a host microorganism produces a therapeutic protein?",listOf("To remove unwanted materials and confirm product identity, purity, potency and safety","To make the medicine contain every microorganism from the fermenter","To increase contamination deliberately","To avoid checking the amount of active ingredient"),0,"Therapeutic products must meet strict quality standards. Recovery and purification remove process-related impurities, while testing confirms that the product is suitable and consistent.",listOf("Correct: purification and testing protect patients and ensure consistent product quality.","The final medicine should not contain uncontrolled production microorganisms.","Deliberately increasing contamination would make the product unsafe.","The amount and activity of the therapeutic ingredient must be measured."),0)
            )
        ),
        JambDeepObjective(
            "Explain applications of biotechnology in the food industry.",
            listOf(
                point(
                    "Food fermentation and starter cultures",
                    """Food biotechnology uses selected microorganisms and their enzymes to transform raw materials, develop flavour and texture, improve keeping quality and produce food ingredients. In bread-making, baker's yeast (usually Saccharomyces cerevisiae) metabolises fermentable sugars and releases carbon dioxide; gas bubbles become trapped in the dough and expand it. In yoghurt production, selected lactic acid bacteria ferment lactose to lactic acid. The fall in pH causes milk proteins, especially casein, to form a gel, producing the characteristic texture and sour taste. Other controlled microbial fermentations are used in cheese, fermented cereals, cassava products and other foods. A starter culture is a selected microorganism or mixture added to begin and control a fermentation. The organisms, temperature, time, salt concentration, oxygen availability and cleanliness affect the result. Fermentation is not the same as food spoilage: controlled fermentation uses selected organisms and conditions, while spoilage involves undesirable changes that may make food unacceptable or unsafe.""",
                    "In yoghurt manufacture, a defined starter culture converts lactose to lactic acid; the acid lowers pH and helps milk proteins form the yoghurt gel.",
                    "Name the microorganism or group, substrate, product and effect on the food. Yeast releases carbon dioxide in bread; lactic acid bacteria acidify milk in yoghurt."
                ),
                point(
                    "Food enzymes, processing, preservation and quality",
                    """Enzymes are biological catalysts used in food processing because they speed up specific reactions under suitable conditions. Amylases break starch into smaller sugars and are used in baking and some starch-processing operations. Proteases break proteins into peptides and amino acids and may be used in selected tenderising or processing applications. Pectinases break down pectin and can improve juice extraction and clarification. Lactase hydrolyses lactose into glucose and galactose and is used to make lactose-reduced dairy products. Enzymes are substrate-specific and their activity depends on temperature, pH and other conditions; excessive heat can denature many enzymes and reduce activity. Biotechnology also supports food testing, controlled starter-culture production and the manufacture of ingredients. Preservation methods such as pasteurisation use heat to reduce harmful or spoilage microorganisms; fermentation may improve keeping quality through acid production, but it does not make every fermented food automatically safe. Good hygiene, validated processing, correct storage and contamination control remain necessary.""",
                    "Lactase-treated milk contains less lactose because the enzyme hydrolyses lactose into the simpler sugars glucose and galactose.",
                    "Match each enzyme to its substrate and application. Do not confuse fermentation with pasteurisation: one uses microbial metabolism; the other uses controlled heat."
                )
            ),
            listOf(
                "Yeast fermentation releases carbon dioxide that makes bread dough rise.",
                "Lactic acid bacteria lower milk pH and help form yoghurt; starter cultures control the process.",
                "Food enzymes are specific biological catalysts; processing conditions affect their activity."
            ),
            listOf(
                check("bio-biotech-13","Which gas released by yeast helps bread dough rise?",listOf("Oxygen","Carbon dioxide","Nitrogen","Hydrogen"),1,"Yeast fermentation releases carbon dioxide. Gas bubbles are retained in the dough and expand, increasing its volume.",listOf("Oxygen is not the gas responsible for the rise in this fermentation example.","Correct: carbon dioxide forms bubbles that expand the dough.","Nitrogen is not produced as the relevant fermentation product.","Hydrogen is not the gas responsible for bread dough expansion."),0),
                check("bio-biotech-14","In yoghurt production, lactic acid bacteria mainly",listOf("convert lactose to lactic acid, lowering the pH","convert milk proteins directly into oxygen","remove all water from the milk","produce alcohol as the main cause of milk coagulation"),0,"Lactic acid bacteria ferment lactose to lactic acid. The decrease in pH changes milk-protein interactions and helps form the yoghurt gel.",listOf("Correct: lactose fermentation produces lactic acid and lowers pH.","Milk proteins are not converted into oxygen.","Yoghurt formation does not depend on removing all water.","Alcohol is not the main product responsible for the characteristic acid gel in yoghurt."),0),
                check("bio-biotech-15","Which enzyme is used to hydrolyse lactose in lactose-reduced milk?",listOf("Amylase","Lactase","Pectinase","Lipase"),1,"Lactase hydrolyses lactose into glucose and galactose.",listOf("Amylase acts on starch.","Correct: lactase acts on lactose.","Pectinase acts on pectin in plant materials.","Lipase acts on fats and oils."),1),
                check("bio-biotech-16","Which statement correctly distinguishes fermentation from pasteurisation?",listOf("Fermentation uses microbial metabolism; pasteurisation uses controlled heat to reduce microorganisms","Both processes always use the same living yeast cells","Pasteurisation is the conversion of lactose to lactic acid","Fermentation means freezing food below 0 °C"),0,"Fermentation is a biological process driven by microorganisms; pasteurisation is a heat treatment designed to reduce harmful or spoilage microorganisms.",listOf("Correct: the processes have different mechanisms and purposes.","Pasteurisation does not require yeast cells.","Lactose-to-lactic-acid conversion is a fermentation process, not pasteurisation.","Freezing is a different preservation method and is not the definition of fermentation."),0)
            )
        )
    )
}
