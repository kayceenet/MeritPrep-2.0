package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Objective-led JAMB coverage of respiration and gaseous exchange. */
internal object JambBiologyRespirationContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Distinguish breathing, gaseous exchange and cellular respiration and explain the role of ATP.",
            listOf(
                JambDeepPoint("Three processes with different meanings",
                    """Breathing or ventilation is the physical movement of air into and out of lungs or water across gills. Gaseous exchange is the diffusion of oxygen and carbon dioxide across an exchange surface between an organism and its environment, or between blood and tissues. Cellular respiration is a series of enzyme-controlled chemical reactions in cells that transfers energy from organic molecules to ATP. Respiration is significant because ATP supplies usable energy for active transport, muscle contraction, biosynthesis, cell division and other cellular work; heat released during the process can also contribute to temperature regulation in some organisms. Breathing supplies oxygen for aerobic respiration and removes carbon dioxide, but breathing itself is not the chemical process that releases energy from glucose.

                    Respiration occurs in living cells, including plant cells, animal cells and microorganisms. Plants respire day and night; photosynthesis occurs only when suitable light is available. During the day, photosynthesis may exceed respiration, giving net oxygen release and carbon dioxide uptake. At night, photosynthesis stops but respiration continues, so plants take in oxygen and release carbon dioxide. Do not say plants respire only at night or that breathing and respiration mean the same thing.""",
                    "A germinating seed respires even though it has no lungs; a human breathes to ventilate lungs, while every body cell carries out cellular respiration.",
                    "Breathing = ventilation; gaseous exchange = diffusion across surfaces; cellular respiration = metabolic energy transfer in cells."),
                JambDeepPoint("ATP as an immediate energy carrier",
                    """Energy released during respiration is transferred to adenosine triphosphate (ATP). ATP consists of adenine, ribose and three phosphate groups. Hydrolysis of ATP to ADP and inorganic phosphate can release usable energy that is coupled to processes such as active transport, muscle contraction, synthesis of macromolecules, cell division and movement of cilia. ATP is continually regenerated from ADP and phosphate using energy from respiration or photosynthesis.

                    ATP is an immediate energy-transfer molecule, not a long-term energy store. Cells store energy mainly in molecules such as glycogen and lipids. Respiration does not create energy; it transfers energy from chemical bonds into ATP and heat. The amount of ATP available from a molecule of glucose depends on the pathway, organism and conditions, so school-level values are estimates rather than universal fixed numbers.""",
                    "ATP hydrolysis supplies energy for the sodium-potassium pump to move ions against their gradients.",
                    "ATP couples energy-releasing reactions to energy-requiring cellular work; it is recycled, not stored as the body's main energy reserve.")
            ),
            listOf("Plants respire continuously; photosynthesis requires light.",
                  "Breathing is not cellular respiration; respiration occurs inside cells.",
                  "ATP is an immediate energy carrier, not a long-term storage molecule."),
            listOf(
                JambDeepCheck("bio-resp-01","Cellular respiration is best described as",listOf("movement of air into lungs","diffusion of gases across alveoli","enzyme-controlled transfer of energy from food to ATP","movement of blood through arteries"),2,"Cellular respiration is a metabolic process that transfers energy from organic molecules to ATP.",mapOf(0 to "Movement of air into lungs is ventilation, not cellular energy metabolism.", 1 to "Diffusion across alveoli is gas exchange; it is not the full cellular process of respiration.", 3 to "Blood flow through arteries is circulation, not the transfer of energy from food to ATP."),0),
                JambDeepCheck("bio-resp-02","Which statement about plant respiration is correct?",listOf("It occurs only at night","It occurs continuously in living cells","It occurs only in green leaves","It stops whenever photosynthesis occurs"),1,"Plant cells respire day and night; photosynthesis may occur at the same time in light.",mapOf(0 to "Living plant cells carry out respiration in daylight and darkness; light affects photosynthesis, not the basic requirement for cells to release energy through respiration.", 2 to "Respiration occurs in all living plant tissues, including roots, stems, flowers and non-green cells; it is not restricted to green leaves.", 3 to "Photosynthesis and respiration can occur simultaneously in illuminated green cells; photosynthesis does not stop respiration."),1),
                JambDeepCheck("bio-resp-03","ATP is especially important because it",listOf("stores all body energy permanently","transfers usable energy to cellular processes","forms the cell wall","carries oxygen in blood"),1,"ATP is an immediate energy carrier that couples energy release to cellular work.",mapOf(0 to "ATP is continuously used and regenerated; it is not a permanent store of all body energy.", 2 to "Cell walls are built from structural materials such as cellulose in plants, not formed by ATP.", 3 to "Haemoglobin carries oxygen; ATP supplies energy to cellular processes."),1)
            )
        ),
        JambDeepObjective(
            "Describe aerobic respiration, its equation, stages and sites in eukaryotic cells.",
            listOf(
                JambDeepPoint("Overall equation and glycolysis",
                    """Aerobic respiration is the breakdown and oxidation of organic molecules using oxygen as the final electron acceptor in the electron transport chain. The simplified balanced equation for glucose is C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O, with energy transferred to ATP and released as heat. The equation summarises the overall process; it does not mean glucose reacts with oxygen in a single step.

                    Glycolysis occurs in the cytosol. One six-carbon glucose molecule is converted into two three-carbon pyruvate molecules. The pathway uses ATP in early steps and produces ATP and reduced NAD (NADH) later, giving a net gain of two ATP per glucose in glycolysis. Glycolysis does not require oxygen directly and can occur in both aerobic and anaerobic pathways. In the presence of oxygen and suitable mitochondrial function, pyruvate is transported into mitochondria for further oxidation.""",
                    "Glycolysis occurs in the cytosol and produces two pyruvate molecules from one glucose molecule.",
                    "Glycolysis is in the cytosol, yields a net 2 ATP per glucose and does not directly require oxygen."),
                JambDeepPoint("Link reaction, Krebs cycle and electron transport",
                    """In eukaryotic cells, pyruvate enters the mitochondrial matrix and is converted to acetyl coenzyme A in the link reaction. Carbon dioxide is released and NAD is reduced. Acetyl-CoA enters the Krebs (citric acid) cycle in the mitochondrial matrix. The cycle releases carbon dioxide, produces a small amount of ATP (or an equivalent nucleotide), and transfers high-energy electrons to NAD and FAD, forming NADH and FADH₂.

                    The electron transport chain is located on the inner mitochondrial membrane. Electrons from NADH and FADH₂ pass through carriers; the released energy pumps protons across the membrane. Protons flow back through ATP synthase, driving ATP formation by oxidative phosphorylation. Oxygen accepts electrons at the end of the chain and combines with protons to form water. Most ATP from aerobic respiration is generated through oxidative phosphorylation. Do not claim that all stages occur in mitochondria: glycolysis occurs in the cytosol.""",
                    "The inner mitochondrial membrane contains the electron transport chain and ATP synthase; oxygen is the final electron acceptor.",
                    "Link reaction and Krebs cycle occur in the matrix; electron transport and oxidative phosphorylation occur at the inner mitochondrial membrane.")
            ),
            listOf("Glycolysis occurs in the cytosol, not inside mitochondria.",
                  "Oxygen is the final electron acceptor in the electron transport chain, not a reactant used directly in glycolysis.",
                  "Most ATP in aerobic respiration is made by oxidative phosphorylation."),
            listOf(
                JambDeepCheck("bio-resp-04","Glycolysis takes place in the",listOf("mitochondrial matrix","cytosol","nucleus","inner mitochondrial membrane"),1,"Glycolysis is a cytosolic pathway that converts glucose into pyruvate.",mapOf(0 to "The mitochondrial matrix hosts the link reaction and Krebs cycle, not glycolysis.", 2 to "The nucleus contains genetic material and is not the site of glycolysis.", 3 to "The inner mitochondrial membrane hosts the electron transport chain and ATP synthase, not glycolysis."),0),
                JambDeepCheck("bio-resp-05","The Krebs cycle occurs mainly in the",listOf("mitochondrial matrix","cytosol","ribosome","Golgi apparatus"),0,"In eukaryotic cells, the Krebs cycle takes place in the mitochondrial matrix.",mapOf(1 to "Glycolysis takes place in the cytosol and produces pyruvate; in aerobic eukaryotic cells, the Krebs cycle then occurs in the mitochondrial matrix.", 2 to "Ribosomes translate messenger RNA to make proteins; the Krebs cycle is a sequence of enzyme-controlled reactions in the mitochondrial matrix.", 3 to "The Golgi apparatus modifies and packages cell products, not respiratory intermediates."),0),
                JambDeepCheck("bio-resp-06","Oxygen acts as the final electron acceptor in the",listOf("glycolysis pathway","electron transport chain","formation of glucose in the Calvin cycle","protein synthesis pathway"),1,"Oxygen accepts electrons at the end of the mitochondrial electron transport chain and is reduced to water.",mapOf(0 to "Glycolysis is an oxygen-independent pathway in the cytosol; oxygen accepts electrons at the end of the electron transport chain, not during glycolysis.", 2 to "The Calvin cycle is part of photosynthesis and fixes carbon dioxide in the chloroplast stroma; the terminal electron acceptor in aerobic respiration is oxygen in the mitochondrial electron transport chain.", 3 to "Protein synthesis uses ribosomes and transfer RNA; oxygen is the terminal electron acceptor in aerobic respiration."),1)
            )
        ),
        JambDeepObjective(
            "Compare aerobic respiration with anaerobic pathways in animals, plants and microorganisms.",
            listOf(
                JambDeepPoint("Anaerobic pathways in animals and yeast",
                    """When oxygen delivery cannot meet the demand for ATP, human skeletal muscle can convert pyruvate to lactate. This regenerates NAD so glycolysis can continue, producing a net two ATP per glucose. Lactate can be transported in blood and metabolised, including by the liver. The older term oxygen debt describes the additional oxygen required after strenuous activity to restore resting conditions, process lactate and replenish energy stores; recovery involves several processes, not simply removal of all lactate by breathing.

                    Yeast carries out alcoholic fermentation under anaerobic conditions. Pyruvate is converted to ethanol and carbon dioxide, regenerating NAD so glycolysis continues. The net ATP yield remains two ATP per glucose from glycolysis. Fermentation is important in bread making and brewing; carbon dioxide makes dough rise, while ethanol is produced in alcoholic fermentation. Some school texts use anaerobic respiration broadly for these pathways; strict microbiology distinguishes fermentation from anaerobic respiration using alternative electron acceptors.""",
                    "Yeast fermentation produces ethanol and carbon dioxide; human muscle may produce lactate when oxygen supply is insufficient.",
                    "Muscle pathway = lactate; yeast pathway = ethanol + CO₂. Both depend on glycolysis and yield much less ATP than aerobic respiration."),
                JambDeepPoint("Comparison and biological significance",
                    """Aerobic respiration uses oxygen as the final electron acceptor and usually oxidises glucose more completely, yielding far more ATP than anaerobic pathways. Anaerobic pathways allow ATP production when oxygen is absent or limited, but only the small ATP yield from glycolysis is obtained per glucose. The products differ by organism and pathway. In some microorganisms, anaerobic respiration uses nitrate, sulfate or another acceptor in an electron transport chain; this is different from fermentation.

                    Anaerobic metabolism is useful during short bursts of intense muscular activity and in microorganisms living in oxygen-poor habitats. It is less energy-efficient per glucose and cannot sustain the same long-term ATP demand as aerobic respiration in many animal tissues. Do not write that anaerobic respiration produces no energy, and do not state that all anaerobic processes produce lactic acid: yeast produces ethanol and carbon dioxide.""",
                    "A sprinting muscle may temporarily rely more on anaerobic glycolysis; yeast uses alcoholic fermentation when oxygen is unavailable.",
                    "Aerobic = oxygen-dependent electron transport and high ATP yield; anaerobic pathways = no oxygen as final acceptor and low ATP yield.")
            ),
            listOf("Anaerobic pathways still produce ATP; the yield is low, not zero.",
                  "Yeast produces ethanol and carbon dioxide; human muscle produces lactate.",
                  "Fermentation and anaerobic respiration are distinguished in strict microbiology."),
            listOf(
                JambDeepCheck("bio-resp-07","The main end products of alcoholic fermentation in yeast are",listOf("lactate and oxygen","ethanol and carbon dioxide","water and oxygen","glucose and starch"),1,"Yeast converts pyruvate to ethanol and carbon dioxide during alcoholic fermentation.",mapOf(0 to "Lactate is associated with anaerobic metabolism in animal muscle, not alcoholic fermentation in yeast.", 2 to "Water and oxygen are associated with aerobic respiration and photosynthesis, not yeast alcoholic fermentation.", 3 to "Glucose is the substrate and starch is a storage carbohydrate, not the fermentation end-product pair."),0),
                JambDeepCheck("bio-resp-08","Anaerobic glycolysis in human skeletal muscle produces",listOf("lactate","ethanol","oxygen","urea"),0,"When oxygen delivery is insufficient, pyruvate can be reduced to lactate to regenerate NAD.",mapOf(1 to "Ethanol is the characteristic fermentation product in yeast, not human skeletal muscle.", 2 to "Oxygen is consumed in aerobic respiration; it is not the anaerobic end product.", 3 to "Urea is a nitrogenous excretory product formed mainly in the liver, not the product of muscle glycolysis."),0),
                JambDeepCheck("bio-resp-09","Compared with aerobic respiration, anaerobic pathways generally",listOf("yield more ATP per glucose","yield less ATP per glucose","require more oxygen","occur only in plants"),1,"Anaerobic pathways obtain only the small ATP yield from glycolysis per glucose.",mapOf(0 to "Anaerobic pathways yield less ATP per glucose because glucose is only partially broken down.", 2 to "Anaerobic pathways do not require oxygen; oxygen is needed for aerobic respiration.", 3 to "Anaerobic metabolism occurs in many organisms and tissues, not only in plants."),1)
            )
        ),
        JambDeepObjective(
            "Relate respiratory structures in organisms to their habitats and modes of gaseous exchange.",
            listOf(
                JambDeepPoint("Exchange surfaces in aquatic and terrestrial organisms",
                    """Small unicellular organisms exchange gases directly across their cell surface by diffusion because their surface-area-to-volume ratio is large and diffusion distances are short. Fish use gills with many filaments and lamellae, providing a large moist surface and rich blood supply. Water flows over the gills while blood flows through lamellae in the opposite direction in many bony fish, maintaining a concentration gradient by countercurrent exchange. This allows efficient oxygen uptake from water, which contains less oxygen per unit volume than air.

                    Insects use a tracheal system: air enters through spiracles, passes along branching tracheae and reaches tissues through fine tracheoles. Oxygen can diffuse directly to cells, so insect blood (haemolymph) usually plays little role in oxygen transport. Earthworms exchange gases through moist skin supplied with blood capillaries. Amphibians may exchange gases through lungs and moist skin. These structures are adapted to the organism's size, habitat and metabolic needs.""",
                    "Fish gill lamellae provide a large surface area; insect tracheoles deliver air close to body cells.",
                    "Fish = gills; insects = tracheal system; earthworm = moist skin; unicellular organisms = cell surface."),
                JambDeepPoint("Plant gaseous exchange",
                    """Plants exchange gases mainly by diffusion through stomata in leaves and young green stems, and through lenticels in woody stems. Air spaces in spongy mesophyll connect stomata to photosynthetic cells. During photosynthesis, carbon dioxide diffuses inward and oxygen diffuses outward when the concentration gradients favour those directions. During respiration, oxygen is taken up and carbon dioxide released, but net gas exchange depends on the balance between photosynthesis and respiration.

                    Roots exchange gases through air spaces in soil and by diffusion across root surfaces. Waterlogged soil contains less air, limiting oxygen supply to roots and potentially reducing aerobic respiration. Some wetland plants have air spaces (aerenchyma) that help move gases internally. Do not state that plants use only stomata for all gaseous exchange: roots and woody stems also exchange gases through appropriate surfaces.""",
                    "A waterlogged root may receive too little oxygen for normal aerobic respiration; aerenchyma can help some wetland plants move gases.",
                    "Stomata are important in leaves; lenticels occur in woody stems; roots exchange gases with soil air.")
            ),
            listOf("Insects use tracheae and tracheoles; their haemolymph usually does not carry most oxygen.",
                  "Fish gills exchange dissolved oxygen in water, not atmospheric air directly.",
                  "Plants respire continuously; net daytime gas exchange may be dominated by photosynthesis."),
            listOf(
                JambDeepCheck("bio-resp-10","The respiratory surface of an earthworm is its",listOf("dry cuticle","moist skin","spiracle","gill lamella"),1,"Earthworms exchange gases through moist skin with an underlying capillary network.",mapOf(0 to "A dry surface would impede diffusion of respiratory gases; earthworms need moist skin so oxygen can dissolve and diffuse into the capillary network beneath it.", 2 to "Spiracles are openings in insect tracheal systems, not the earthworm respiratory surface.", 3 to "Gill lamellae provide a large, thin exchange surface in aquatic animals such as fish; earthworms exchange gases through moist skin."),0),
                JambDeepCheck("bio-resp-11","In insects, oxygen reaches tissues mainly through",listOf("red blood cells","tracheae and tracheoles","the pulmonary artery","xylem vessels"),1,"The tracheal system delivers air through branching tubes close to cells.",mapOf(0 to "Insects do not rely on red blood cells to deliver oxygen; their tracheal system supplies tissues directly.", 2 to "The pulmonary artery is a mammalian blood vessel, not the insect gas-delivery pathway.", 3 to "Xylem transports water and minerals in plants, not oxygen through insect tissues."),1),
                JambDeepCheck("bio-resp-12","Countercurrent flow in fish gills helps to",listOf("remove all water from the gills","maintain a diffusion gradient for oxygen uptake","stop blood circulation","prevent water from touching lamellae"),1,"Opposite flow directions help maintain a gradient along the length of the lamellae.",mapOf(0 to "Fish gills must remain in contact with flowing water for gas exchange; countercurrent flow does not remove all water.", 2 to "Countercurrent exchange supports oxygen uptake and does not stop circulation.", 3 to "Water flows over gill lamellae; countercurrent arrangement maintains the oxygen gradient."),1)
            )
        ),
        JambDeepObjective(
            "Describe the mammalian respiratory system and explain how alveoli are adapted for gaseous exchange.",
            listOf(
                JambDeepPoint("Air pathway and conducting structures",
                    """Air normally enters through the nose or mouth, passes through the pharynx and larynx, then the trachea, bronchi and bronchioles before reaching alveoli. The nasal cavity filters, warms and moistens air. The trachea and bronchi are supported by C-shaped cartilage rings or plates that help keep airways open. Their lining contains mucus-secreting cells and cilia; mucus traps dust and microbes, while cilia move it towards the throat for removal. Bronchioles have smooth muscle that changes airway diameter.

                    The right lung usually has three lobes and the left lung two, leaving space for the heart. The pleural membranes and a thin layer of pleural fluid reduce friction during breathing. The diaphragm and intercostal muscles change thoracic volume to move air. The alveoli are the main exchange surfaces; conducting airways move and condition air but do not provide most gas exchange.""",
                    "Mucus traps particles in the airways and cilia move the mucus towards the pharynx.",
                    "Air pathway: nose/mouth → pharynx → larynx → trachea → bronchi → bronchioles → alveoli."),
                JambDeepPoint("Alveolar adaptations",
                    """Alveoli occur in enormous numbers, creating a very large total surface area. Their walls are one squamous epithelial cell thick, and capillary walls are also thin, producing a short diffusion distance. The lining is moist so gases dissolve before diffusing. A dense capillary network maintains blood flow and concentration gradients. Elastic fibres allow alveoli to expand during inhalation and recoil during exhalation. Surfactant reduces surface tension and helps prevent alveolar collapse, especially at low lung volumes.

                    Oxygen diffuses from alveolar air into blood because its partial pressure is higher in alveoli than in incoming pulmonary capillary blood. Carbon dioxide diffuses from blood into alveoli because its partial pressure is higher in blood. Ventilation continually refreshes alveolar air, while blood flow removes oxygen and brings carbon dioxide. Effective exchange therefore depends on ventilation-perfusion matching as well as surface structure.""",
                    "Thin moist alveolar walls, large surface area and dense capillaries support rapid diffusion of oxygen and carbon dioxide.",
                    "Large area + short diffusion distance + moisture + rich blood supply + ventilation maintain efficient gas exchange.")
            ),
            listOf("Most gaseous exchange occurs in alveoli, not in the trachea or bronchi.",
                  "Cartilage supports the trachea and bronchi; bronchioles contain smooth muscle.",
                  "Surfactant reduces surface tension and helps prevent alveolar collapse."),
            listOf(
                JambDeepCheck("bio-resp-13","The main site of gaseous exchange in mammalian lungs is the",listOf("trachea","larynx","alveoli","nasal cavity"),2,"Alveoli provide the thin, moist and highly vascular surface for gas exchange.",mapOf(0 to "The trachea conducts air towards the bronchi; its cartilage-supported wall is not the thin, extensive surface where most lung gas exchange occurs.", 1 to "The larynx helps conduct air and protects the entrance to the lower airway during swallowing; its lining is not the thin, extensive gas-exchange surface provided by alveoli.", 3 to "The nasal cavity conditions incoming air by filtering, warming and moistening it; oxygen and carbon dioxide diffuse mainly across the thin walls of alveoli."),1),
                JambDeepCheck("bio-resp-14","The main function of cartilage in the trachea is to",listOf("produce oxygen","keep the airway open","digest mucus","pump blood"),1,"Cartilage supports the tracheal wall and helps prevent collapse.",mapOf(0 to "Tracheal cartilage is supportive tissue; it neither produces oxygen nor performs gas exchange. Oxygen enters the blood by diffusion across alveolar walls in the lungs.", 2 to "Mucus is secreted by goblet cells and airway glands to trap particles; cartilage has a different role, supporting the trachea and helping keep its lumen open.", 3 to "The heart generates the pressure that moves blood through vessels; tracheal cartilage is part of the respiratory airway wall and has no pumping function."),0),
                JambDeepCheck("bio-resp-15","Pulmonary surfactant helps to",listOf("increase surface tension","reduce surface tension and prevent alveolar collapse","carry oxygen in plasma","close the bronchi permanently"),1,"Surfactant lowers surface tension in alveoli, making them easier to inflate and less likely to collapse.",mapOf(0 to "Pulmonary surfactant reduces the cohesive forces at the air-water interface lining alveoli; it therefore lowers surface tension and makes alveolar expansion easier.", 2 to "Most oxygen is transported bound to haemoglobin in red blood cells, with a small amount dissolved in plasma; surfactant lines alveoli and reduces surface tension.", 3 to "Surfactant acts on the alveolar lining to reduce surface tension and lower the tendency of alveoli to collapse; it does not close bronchi or block airflow."),1)
            )
        ),
        JambDeepObjective(
            "Explain the mechanics of inhalation and exhalation and relate ventilation to pressure changes.",
            listOf(
                JambDeepPoint("Inhalation",
                    """During quiet inhalation, the diaphragm contracts and flattens, moving downwards. The external intercostal muscles contract, lifting the ribs and sternum upwards and outwards. These actions increase thoracic cavity volume. Intrapulmonary pressure falls slightly below atmospheric pressure, so air flows into the lungs down the pressure gradient. The lungs expand because they are coupled to the chest wall through the pleural membranes and fluid.

                    In deep or forced inhalation, accessory muscles can assist. The movement of air is caused by pressure differences created by changes in thoracic volume, not by the lungs actively sucking air. Boyle's law describes the inverse relationship between pressure and volume for a fixed amount of gas at constant temperature: increasing volume lowers pressure.""",
                    "When the diaphragm contracts and flattens, thoracic volume increases and air enters the lungs.",
                    "Inhalation: diaphragm contracts/flattens; ribs move up and out; thoracic volume rises; pressure falls; air enters."),
                JambDeepPoint("Exhalation and control of breathing",
                    """During quiet exhalation, the diaphragm and external intercostal muscles relax. The diaphragm becomes dome-shaped again, ribs move downwards and inwards, and elastic recoil of lungs and chest wall reduces thoracic volume. Intrapulmonary pressure rises above atmospheric pressure, so air flows out. Quiet exhalation is mainly passive. During forced exhalation, internal intercostal and abdominal muscles contract to reduce thoracic volume more strongly.

                    Breathing rhythm is regulated by respiratory centres in the brainstem, especially the medulla and pons. Chemoreceptors respond strongly to changes associated with carbon dioxide and hydrogen ion concentration in blood and cerebrospinal fluid; oxygen levels also influence ventilation, especially when low. During exercise, increased carbon dioxide production and other signals raise ventilation. Do not say that oxygen concentration is the only factor controlling breathing rate.""",
                    "During forced exhalation, internal intercostal and abdominal muscles contract to push air out more rapidly.",
                    "Exhalation: diaphragm relaxes; thoracic volume falls; pressure rises; air leaves. CO₂/H⁺ changes are major drivers of ventilation control.")
            ),
            listOf("Quiet exhalation is usually passive due to muscle relaxation and elastic recoil.",
                  "Air flows from higher pressure to lower pressure.",
                  "Carbon dioxide and hydrogen ion concentration are major chemical drivers of breathing regulation."),
            listOf(
                JambDeepCheck("bio-resp-16","During inhalation, the diaphragm",listOf("relaxes and becomes dome-shaped","contracts and flattens","moves into the lungs","closes the trachea"),1,"Contraction flattens the diaphragm and increases thoracic volume.",mapOf(0 to "During inhalation the diaphragm contracts and flattens; relaxation occurs during quiet exhalation.", 2 to "The diaphragm forms the floor of the thoracic cavity and moves downwards when it contracts.", 3 to "The diaphragm does not close the trachea; the airway remains open during normal inhalation."),0),
                JambDeepCheck("bio-resp-17","Air enters the lungs during inhalation because intrapulmonary pressure",listOf("rises above atmospheric pressure","falls below atmospheric pressure","becomes zero","equals blood pressure"),1,"Increasing thoracic volume lowers intrapulmonary pressure below atmospheric pressure.",mapOf(0 to "Air flows into the lungs when intrapulmonary pressure falls below atmospheric pressure, not rises above it.", 2 to "Intrapulmonary pressure does not need to become zero; it falls slightly below atmospheric pressure.", 3 to "Blood pressure is not the pressure gradient that drives airflow into the lungs."),1),
                JambDeepCheck("bio-resp-18","Quiet exhalation occurs mainly because",listOf("the diaphragm contracts more strongly","the diaphragm relaxes and elastic recoil reduces lung volume","the ribs move up and out","alveoli actively pump air out"),1,"Relaxation and elastic recoil reduce thoracic and lung volume, raising intrapulmonary pressure.",mapOf(0 to "Quiet exhalation is mainly passive; the diaphragm relaxes rather than contracts more strongly.", 2 to "The ribs move down and in during quiet exhalation, reducing thoracic volume.", 3 to "Alveoli do not actively pump air; elastic recoil and respiratory muscle relaxation drive quiet exhalation."),1)
            )
        ),
        JambDeepObjective(
            "Explain stomatal opening and closing and relate gaseous exchange in plants to respiration.",
            listOf(
                JambDeepPoint("Guard-cell mechanism of stomatal opening and closing",
                    """A stoma is a pore in the epidermis of a leaf or young green stem. It is bordered by two guard cells. In most dicot leaves, guard cells are kidney-shaped and have thicker inner walls and thinner outer walls; this unequal wall thickness helps the cells curve apart when they become turgid. Guard cells contain chloroplasts, unlike most surrounding epidermal cells.

                    When guard cells accumulate potassium ions and other osmotically active solutes, their water potential becomes lower than that of neighbouring cells. Water enters by osmosis, the guard cells become turgid and their curved walls pull apart, opening the pore. When solutes leave, water moves out, guard cells become flaccid and the pore closes. Light, internal carbon-dioxide concentration and water status influence the process. During water stress, abscisic acid (ABA) promotes ion loss and stomatal closure, reducing water loss. Do not claim that stomata open simply because the leaf becomes warm or that guard cells actively pump water into themselves.""",
                    "In bright light with adequate water, guard cells may become turgid and open the pore; during drought, ABA signalling promotes closure.",
                    "Solute uptake → lower guard-cell water potential → osmosis → turgid guard cells → pore opens. Solute and water loss reverses the sequence."),
                JambDeepPoint("Plant gaseous exchange and respiration",
                    """Plants have no lungs or ventilation system like mammals. Oxygen and carbon dioxide diffuse through stomata, lenticels and root surfaces according to concentration gradients. Internal intercellular air spaces bring gases close to living cells. Woody stems exchange gases through lenticels; roots depend on air in soil spaces, so waterlogging can restrict oxygen diffusion and reduce aerobic respiration.

                    All living plant cells respire continuously. In illuminated green tissues, photosynthesis may occur at the same time and may exceed respiration, producing net carbon-dioxide uptake and oxygen release. In darkness, photosynthesis stops while respiration continues, so the net exchange is oxygen uptake and carbon-dioxide release. The direction of net gas movement therefore depends on the balance of photosynthesis and respiration as well as the conditions.""",
                    "A waterlogged plant root may receive too little oxygen for normal aerobic respiration even though the shoot is exposed to air.",
                    "Plants respire day and night; stomata, lenticels and roots support diffusion. Net daytime gas exchange may be dominated by photosynthesis.")
            ),
            listOf("Stomatal opening depends on guard-cell turgor created by osmotic water entry.", "ABA and water stress promote stomatal closure; guard cells do not pump water directly.", "Plants respire continuously, including in darkness and in non-green tissues."),
            listOf(
                JambDeepCheck("bio-resp-19","A guard cell becomes turgid after solute uptake mainly because",listOf("water enters by osmosis","water is actively pumped through the cell wall","carbon dioxide is converted directly into water","the stomatal pore pulls water into the guard cell"),0,"Solute accumulation lowers guard-cell water potential, so water enters by osmosis and raises turgor.",mapOf(1 to "Water crosses the selectively permeable membrane by osmosis; the cell wall is not a pump.",2 to "Carbon dioxide fixation is part of photosynthesis and does not directly turn carbon dioxide into water to open stomata.",3 to "The pore does not pull water into guard cells. Osmosis occurs because solute accumulation lowers their water potential."),0),
                JambDeepCheck("bio-resp-20","Which condition is most likely to promote stomatal closure during drought?",listOf("ABA signalling causes guard cells to lose solutes and water","Guard cells accumulate potassium ions and become more turgid","Photosynthesis stops in every cell and guard cells burst","Lenticels actively close all leaf pores"),0,"Abscisic acid signalling during water stress promotes ion and water loss from guard cells, reducing turgor.",mapOf(1 to "Solute accumulation draws water into guard cells and tends to open the pore, not close it.",2 to "Photosynthesis stopping does not make guard cells burst; stomatal closure is regulated by changes in guard-cell ion balance and turgor.",3 to "Lenticels are openings in woody stems and do not close the stomata in leaves."),0),
                JambDeepCheck("bio-resp-21","At night, a green leaf continues to",listOf("carry out photosynthesis at the daytime rate","respire even though photosynthesis has stopped","stop all cellular metabolism","take in carbon dioxide only for photosynthesis"),1,"Photosynthesis requires light, but living leaf cells continue to respire in darkness.",mapOf(0 to "Photosynthesis requires light and therefore does not continue at the daytime rate in darkness.",2 to "Cells remain metabolically active at night; respiration and other cellular processes continue.",3 to "The leaf is not fixing carbon dioxide by photosynthesis in darkness; respiration releases carbon dioxide."),1)
            )
        ),
        JambDeepObjective(
            "Deduce gaseous exchange, respiratory products and heat production from experimental set-ups.",
            listOf(
                JambDeepPoint("Experiments that demonstrate respiratory gas exchange",
                    """A respirometer can be used to investigate oxygen uptake by respiring organisms such as germinating seeds. A known mass of germinating seeds is placed in an airtight chamber connected to a capillary tube containing a coloured liquid marker. A carbon-dioxide absorbent such as soda lime or potassium hydroxide is kept separate from the organisms but within the sealed chamber. As the seeds use oxygen and the carbon dioxide produced is absorbed, gas volume and pressure in the chamber fall; the marker moves towards the chamber. The movement over a measured time gives an indication of oxygen uptake.

                    A control chamber containing an equal volume of inert glass beads, or an appropriate non-respiring sample, helps identify changes caused by temperature or atmospheric pressure rather than respiration. Keep the apparatus at a constant temperature, check for leaks, use equal sample masses where comparisons are made and state what the absorbent removes. If carbon dioxide is not absorbed, the net gas-volume change may not equal oxygen uptake.""",
                    "If the marker moves towards a chamber containing germinating seeds while the control remains nearly stationary, the result supports oxygen uptake by the seeds under the stated conditions.",
                    "Soda lime/KOH absorbs carbon dioxide; marker movement then indicates oxygen uptake, provided temperature, pressure and leaks are controlled."),
                JambDeepPoint("Evidence for carbon dioxide and heat release",
                    """Carbon dioxide released during respiration can be detected by passing the gas through clear limewater; it turns milky because insoluble calcium carbonate forms. Hydrogencarbonate indicator can also show changes in carbon-dioxide concentration by colour. A suitable control is needed, because atmospheric carbon dioxide or other processes may affect indicators. Do not infer oxygen production from a carbon-dioxide indicator.

                    Heat production can be demonstrated by placing equal masses of actively germinating seeds in an insulated flask with a thermometer and comparing the temperature change with a control containing boiled, cooled seeds or inert material. A greater temperature rise in the living-seed flask supports heat release during respiration. Insulation reduces heat loss; equal starting temperatures, similar flask arrangements and repeat readings improve the comparison. Boiled seeds are a control for non-living material, but boiling may change their physical properties, so interpret the result with that limitation in mind.""",
                    "Limewater turning milky is evidence of carbon dioxide; a temperature rise in an insulated flask of living germinating seeds supports heat release.",
                    "Use a gas indicator for carbon dioxide and a controlled insulated-flask comparison for heat. Separate observation from inference.")
            ),
            listOf("In a respirometer with carbon dioxide absorbed, marker movement can indicate oxygen uptake.", "Limewater turning milky indicates carbon dioxide; it does not show oxygen production.", "A temperature rise in a controlled insulated flask supports heat release during respiration."),
            listOf(
                JambDeepCheck("bio-resp-22","Why is soda lime placed in a respirometer containing germinating seeds?",listOf("to absorb carbon dioxide so marker movement indicates oxygen uptake","to supply oxygen for the seeds","to absorb all oxygen and leave carbon dioxide unchanged","to provide glucose for respiration"),0,"Absorbing the carbon dioxide produced prevents it from offsetting the decrease in gas volume caused by oxygen uptake.",mapOf(1 to "Soda lime is a carbon-dioxide absorbent; oxygen must remain available to the seeds for aerobic respiration.",2 to "Soda lime absorbs carbon dioxide, not oxygen. The oxygen uptake is the gas-volume change being investigated.",3 to "Glucose is a respiratory substrate used by the seeds. Soda lime is a carbon-dioxide absorbent and does not supply glucose to the organisms."),0),
                JambDeepCheck("bio-resp-23","Limewater becomes milky when gas from a respiring organism is bubbled through it. The observation indicates the presence of",listOf("oxygen","nitrogen","carbon dioxide","hydrogen"),2,"Carbon dioxide reacts with limewater to form insoluble calcium carbonate, making it appear milky.",mapOf(0 to "Oxygen does not produce the characteristic milky limewater reaction; carbon dioxide does.",1 to "Nitrogen is not identified by the limewater test; the milkiness is caused by carbon dioxide.",3 to "Hydrogen does not turn limewater milky; the precipitate forms when carbon dioxide reacts with calcium hydroxide."),1),
                JambDeepCheck("bio-resp-24","A thermometer rises in an insulated flask containing germinating seeds but not in the control flask. The best inference is that",listOf("living seeds release heat during respiration","the seeds absorb all heat from the surroundings","photosynthesis is producing the heat in darkness","the control proves that all seeds respire at the same rate"),0,"A greater temperature rise in the living-seed flask, with suitable controls, supports heat release during respiration.",mapOf(1 to "A temperature rise is evidence of heat gain, not complete heat absorption by the seeds.",2 to "Germinating seeds in an insulated flask are not demonstrating photosynthesis; the comparison is designed to show heat from respiration.",3 to "The control helps interpret the temperature change but does not prove identical respiration rates in all seeds."),1)
            )
        ),
        JambDeepObjective(
            "Demonstrate fermentation using yeast cells and sugar solution and state the economic importance of yeasts.",
            listOf(
                JambDeepPoint("A practical demonstration of yeast fermentation",
                    """Prepare a suspension of active baker's yeast and add it to a measured volume of glucose or sucrose solution in a suitable flask. Use warm conditions, commonly around 30–35 °C for a school demonstration, rather than hot water that can damage or kill the yeast. Fit a bung and delivery tube leading to a gas syringe or a suitable carbon-dioxide indicator such as limewater. The gas syringe must move freely; never block the outlet or seal a rigid vessel so pressure can build up. A shallow oil layer may be used in an appropriate setup to limit oxygen entry, but the apparatus must still allow gas to escape safely.

                    Keep the mixture warm and observe bubbles or gas-volume increase. Carbon dioxide turns limewater milky. Under anaerobic conditions, yeast metabolises sugar through glycolysis and converts pyruvate to ethanol and carbon dioxide, regenerating NAD so glycolysis can continue. Include a control without live yeast, such as sugar solution alone or a suitable inactive-yeast preparation. Record the organism, sugar, temperature, time, gas-volume readings and any control observations; do not taste or directly inhale the products.""",
                    "In a supervised bakery-science practical, active baker’s yeast in warm sugar solution produces carbon dioxide that can be collected in a gas syringe; the no-live-yeast control should show little or no biological gas production.",
                    "Yeast + fermentable sugar + suitable warm anaerobic conditions → ethanol + carbon dioxide + net 2 ATP per glucose from glycolysis."),
                JambDeepPoint("Variables, rate measurement and economic importance of yeasts",
                    """To investigate a factor affecting fermentation, change only one independent variable, such as temperature or sugar concentration. Keep yeast mass, sugar volume, sugar concentration when it is not the tested variable, pH, apparatus, mixing and observation time constant. Repeat each treatment and calculate a mean. If gas is collected, calculate average carbon-dioxide production rate as (final gas volume − initial gas volume) ÷ elapsed time, using mL/min. Gas volume is an indirect indicator of fermentation activity, not a direct measurement of ATP production or ethanol concentration.

                    Yeasts are economically useful in bread making because carbon dioxide expands dough; in brewing and wine making because ethanol is produced; and in industrial fermentation for ethanol and other useful products. Yeast biomass can also be used as a source of single-cell protein after appropriate processing. Yeasts can cause spoilage and some species cause disease, so their value depends on species, product and controlled use. Do not claim that every yeast is harmless or that all fermentation products are safe to consume.""",
                    "Compare mean carbon-dioxide production rates at different controlled temperatures; explain the role of baker’s yeast in Nigerian bread production and the role of fermentation in beverage and industrial production.",
                    "Bread: carbon dioxide raises dough. Brewing: ethanol is produced. Industrial fermentation: yeast can produce ethanol and other useful products; some yeasts also cause spoilage or disease.")
            ),
            listOf("Warm, active yeast with fermentable sugar produces carbon dioxide and ethanol under fermentation conditions.", "The gas outlet must remain safe and unobstructed; pressure must not build in a sealed rigid vessel.", "Yeast is used in bread making and brewing, but not every yeast species is harmless."),
            listOf(
                JambDeepCheck("bio-resp-25","In a school demonstration of yeast fermentation, which combination is required to produce carbon dioxide from sugar?",listOf("Active yeast, fermentable sugar and suitable warm conditions","Boiled yeast, water and no sugar","Dry sugar alone in a sealed flask","Limewater and oxygen without yeast"),0,"Active yeast cells metabolise fermentable sugar and release carbon dioxide during alcoholic fermentation.",mapOf(1 to "Boiling kills yeast cells, so the preparation cannot carry out fermentation; water without sugar also lacks the required substrate.",2 to "Sugar alone does not ferment without living yeast or another fermenting microorganism. A sealed rigid flask is also unsafe if gas pressure builds.",3 to "Limewater is a carbon-dioxide indicator, not a fermenting organism or substrate; oxygen alone cannot replace yeast and sugar."),0),
                JambDeepCheck("bio-resp-26","Why must the gas outlet remain unobstructed during a yeast-fermentation practical?",listOf("to prevent pressure building up in the apparatus","to stop all carbon dioxide from escaping","to make yeast cells photosynthesise","to convert ethanol back into glucose"),0,"Fermentation releases gas; an unobstructed outlet allows gas collection or testing without dangerous pressure build-up.",mapOf(1 to "The outlet must allow gas to reach the gas syringe or indicator; blocking it can create pressure and damage the apparatus.",2 to "Yeast is a fungus and does not photosynthesise; the gas outlet is a safety and measurement feature.",3 to "The gas outlet has no role in converting ethanol into glucose; it safely directs carbon dioxide for measurement or testing."),0),
                JambDeepCheck("bio-resp-27","Which pairing correctly describes two economic uses of yeast?",listOf("Bread making—carbon dioxide raises dough; brewing—ethanol is produced","Bread making—oxygen inflates dough; brewing—lactic acid is the main product","Bread making—yeast digests starch into cellulose; brewing—carbon dioxide is converted to nitrogen","Bread making—yeast removes all sugar; brewing—water is the only product"),0,"Carbon dioxide released by yeast expands dough, while alcoholic fermentation produces ethanol for brewing.",mapOf(1 to "Yeast fermentation releases carbon dioxide rather than oxygen, and brewing uses alcoholic fermentation rather than lactic-acid production.",2 to "Yeast does not convert starch into cellulose or carbon dioxide into nitrogen; the key bread-making gas is carbon dioxide.",3 to "Fermentation converts some sugar into ethanol and carbon dioxide; it does not remove all sugar or produce only water."),1)
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-respiration") objectives else emptyList()
}

@Composable
internal fun VentilationMechanicsLab() {
    var phase by remember { mutableStateOf("Inhalation") }
    val explanation = if (phase == "Inhalation") {
        "Diaphragm contracts and flattens; external intercostal muscles lift ribs up and out. Thoracic volume increases, intrapulmonary pressure falls below atmospheric pressure, and air enters."
    } else {
        "Diaphragm relaxes and becomes dome-shaped; ribs move down and in. Thoracic volume decreases, intrapulmonary pressure rises above atmospheric pressure, and air leaves."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("VENTILATION MECHANICS", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Switch between the two phases and trace the sequence from muscle action to airflow.")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Inhalation", "Exhalation").forEach { option ->
                    FilterChip(selected = phase == option, onClick = { phase = option }, label = { Text(option) })
                }
            }
            Surface(color = MaterialTheme.colorScheme.tertiaryContainer, shape = MaterialTheme.shapes.medium) {
                Column(Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(phase.uppercase(), fontWeight = FontWeight.Bold)
                    Text(explanation)
                }
            }
            Text("Exam chain: muscle action → thoracic volume change → pressure change → direction of airflow.", style = MaterialTheme.typography.bodySmall)
        }
    }
    BiologyExternalLabLinks(
        "FREE RESPIRATION SIMULATIONS",
        listOf(
            BiologyLabResource("SciSim: Cellular Respiration", "Interactive simulation exploring energy release and the role of oxygen in muscle cells.", "https://scisim.org/"),
            BiologyLabResource("Harvard LabXchange: Photosynthesis and Cellular Respiration", "A free virtual lab comparing plant photosynthesis and respiration using a BTB indicator.", "https://about.labxchange.org/sim-landing-page/photosynthesis-and-cellular-respiration")
        )
    )
}
