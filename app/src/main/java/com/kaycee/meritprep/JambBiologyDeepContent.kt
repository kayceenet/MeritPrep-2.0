package com.kaycee.meritprep

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class JambDeepCheck(val id:String,val question:String,val options:List<String>,val answer:Int,val explanation:String,val distractorExplanations:Map<Int,String> = emptyMap(),val pointIndex:Int? = null)
internal data class JambDeepPoint(val heading:String,val teaching:String,val example:String,val examFocus:String)
internal data class JambDeepObjective(val objective:String,val points:List<JambDeepPoint>,val traps:List<String>,val checks:List<JambDeepCheck>)

/** Objective-led JAMB content. Every stated candidate objective is taught and assessed separately. */
internal object JambBiologyDeepContent {
 private val livingOrganisms = listOf(
  JambDeepObjective("Differentiate between the characteristics of living and non-living things.",
   listOf(
    JambDeepPoint("Characteristics of life and MRS GREN",
     """Living organisms carry out coordinated life processes. MRS GREN is a useful memory aid: movement, respiration, sensitivity, growth, reproduction, excretion and nutrition. It is not a rigid test requiring every individual to display all seven processes visibly at every moment. A dormant seed is alive even when activity is very low; a sterile animal is alive even though it may not reproduce. Life is recognised from cellular organisation and the integrated capacity for metabolism, regulation, response and continuity.

Movement includes movement of the whole organism or parts of it. Animals may locomote, while plants show directional growth movements such as shoots bending towards light and roots responding to gravity. Sensitivity is detection of and response to stimuli: light, touch, temperature, chemicals, water availability or gravity. Growth is a permanent increase in size, dry mass or cell number due to synthesis of new cellular material, not simply temporary swelling.

Nutrition supplies materials for energy, growth and repair. Green plants make organic food through photosynthesis; animals obtain nutrients by feeding. Excretion removes metabolic waste and substances in excess. Reproduction produces new individuals and allows a species to continue, but it is not a necessary activity of every individual organism.""",
     "A shoot bending towards a window demonstrates sensitivity (phototropism) and growth. A germinating seed demonstrates renewed metabolism and growth even though it appeared inactive.",
     "Questions may describe a dormant seed, a flame or a moving machine. Consider cellular organisation and biological metabolism, not movement alone."),
    JambDeepPoint("Respiration is not breathing",
     """Respiration is the enzyme-controlled release and transfer of energy from organic molecules to ATP. Aerobic respiration uses oxygen as the final electron acceptor and usually releases much more usable energy from glucose than anaerobic pathways. Glycolysis occurs in the cytoplasm; later aerobic stages occur in mitochondria in eukaryotic cells. Anaerobic pathways can produce lactate in human muscle or ethanol and carbon dioxide in yeast.

Breathing (ventilation) is the physical movement of air into and out of respiratory surfaces in many animals. It supports gas exchange but is not the chemical process of cellular respiration. A bacterium, Amoeba, plant root or germinating seed respires without lungs. Living plant cells respire during the day and at night; photosynthesis, unlike respiration, requires light.""",
     "A fish moves water over its gills for gas exchange, while its cells use oxygen in aerobic respiration. A germinating seed respires although it has no lungs.",
     "If an option defines respiration as inhaling and exhaling, it is describing ventilation, not cellular respiration."),
    JambDeepPoint("Excretion, egestion and secretion",
     """Excretion removes metabolic products such as carbon dioxide, urea and excess salts or water. Egestion is the removal of undigested food from the alimentary canal as faeces. Secretion is the release of a useful substance such as an enzyme, hormone, mucus or saliva by a cell or gland. The distinction depends on the origin and role of the material.

In mammals, lungs remove carbon dioxide and water vapour, kidneys remove urea and regulate water and ions, and sweat glands remove small quantities of water, salts and urea. Plants may diffuse oxygen or carbon dioxide out, store wastes in leaves, bark or resins, and remove some wastes when parts are shed.""",
     "Kidney removal of urea is excretion; elimination of undigested food is egestion; release of amylase by a salivary gland is secretion.",
     "Ask whether the material is a metabolic product or undigested food when distinguishing excretion from egestion.")
   ),
   listOf("Respiration is not the same as breathing.","Egestion is not excretion.","A living individual need not reproduce.","Plants respire day and night."),
   listOf(
    JambDeepCheck("bio-life-01","A dry seed appears inactive. Which observation best demonstrates that it is living?",listOf("It has a hard coat","It can germinate and resume metabolism under suitable conditions","It has a fixed shape","It absorbs water only in soil"),1,"Germination demonstrates living tissues capable of renewed metabolism, growth and development.",mapOf(0 to "A hard seed coat protects the embryo from physical damage and water loss, but its presence alone does not show that the seed is alive or metabolically capable.",2 to "A fixed external shape is a physical property shared by living and non-living things. Evidence of life comes from cellular organisation and biological processes such as metabolism and growth.",3 to "Soil is not essential to germination; suitable moisture, oxygen and temperature are the key conditions."),0),
    JambDeepCheck("bio-life-02","Which process is correctly matched with its meaning?",listOf("Egestion — removal of urea","Secretion — removal of carbon dioxide","Respiration — cellular release of energy from food","Excretion — elimination of undigested food"),2,"Respiration is cellular energy metabolism. Urea removal is excretion; undigested food removal is egestion.",mapOf(0 to "Urea is produced during amino-acid metabolism and removed from the blood by the kidneys in urine. This is excretion; egestion removes undigested food from the alimentary canal.",1 to "Carbon dioxide is a metabolic waste removed by excretion, not secretion.",3 to "Undigested food remains in the alimentary canal and is expelled as faeces by egestion. Excretion removes metabolic wastes such as urea and carbon dioxide from the body."),2),
    JambDeepCheck("bio-life-03","A shoot bends towards a window. This is primarily an example of",listOf("locomotion","sensitivity to light","excretion","anaerobic respiration"),1,"The shoot detects directional light and grows in response. This is sensitivity (phototropism).",mapOf(0 to "A shoot bending towards light does not locomote from one place to another. Cells grow at different rates on opposite sides of the shoot, producing directional growth called phototropism.",2 to "Excretion removes metabolic wastes from an organism. A shoot bending towards a light source is a growth response to a stimulus, known as positive phototropism.",3 to "Anaerobic respiration releases energy without oxygen, for example during oxygen shortage in some tissues. It does not explain a shoot's directional growth response to light."),0),
    JambDeepCheck("bio-life-04","Which statement correctly distinguishes breathing from cellular respiration?",listOf("Breathing releases energy from glucose inside cells","Respiration is the physical movement of air into lungs","Breathing moves air or water over respiratory surfaces; respiration releases energy in cells","Only animals respire because plants do not breathe"),2,"Breathing is ventilation that supports gas exchange; cellular respiration is the enzyme-controlled release of energy from food.",mapOf(0 to "The release of energy from glucose inside cells is cellular respiration. Ventilation is the physical movement of air into and out of lungs or water across respiratory surfaces.",1 to "Ventilation is the movement of air into and out of lungs, whereas cellular respiration is a chemical pathway that transfers energy from organic molecules to ATP.",3 to "Plants respire in living cells in darkness and daylight; they do not need lungs."),1),   )
  ),
  JambDeepObjective("Explain cell theory and identify the structures of plant and animal cells.",
   listOf(
    JambDeepPoint("Cell theory and the cell as the basic unit of life",
     """Cell theory provides the foundation for understanding biological organisation. Its three classical statements are: all living organisms are composed of one or more cells; the cell is the basic structural and functional unit of life; and new cells arise from pre-existing cells through cell division. Schleiden related plants to cellular organisation, Schwann extended the principle to animals, and Virchow emphasised that cells arise from existing cells.

Modern cell theory adds that cells contain hereditary information (DNA) that is passed to daughter cells, energy flow occurs within cells, and cells share a broadly similar chemical composition. The theory explains why the cell is the smallest unit that can independently perform the integrated processes of life. Viruses are acellular and are not classified as cells.

Some structures challenge a simplistic picture but do not invalidate cell theory. Skeletal muscle fibres may be long and multinucleate; some fungal hyphae are coenocytic; and some algae are exceptionally large single cells. Mature mammalian red blood cells lose their nucleus during differentiation, but they develop from nucleated precursor cells.""",
     "A bacterium is a complete unicellular organism, while a human is multicellular. In both cases, the cell is the basic structural and functional unit.",
     "Know the three classical statements and distinguish the cell theory from the claim that every cell must look alike or contain a nucleus."),
    JambDeepPoint("Prokaryotic and eukaryotic cell organisation",
     """Prokaryotic cells, such as bacteria, have no membrane-bound nucleus. Their DNA lies in a nucleoid region; many also contain small circular plasmids. They possess a plasma membrane, cytoplasm and ribosomes, but lack membrane-bound organelles such as mitochondria, chloroplasts and Golgi apparatus. Most bacteria have a cell wall containing peptidoglycan, not cellulose.

Eukaryotic cells, including plant and animal cells, have a membrane-bound nucleus containing linear chromosomes and membrane-bound organelles. Their cytoplasm contains 80S ribosomes, while prokaryotic bacterial cells typically have 70S ribosomes. Plant and animal cells are both eukaryotic, although their structures differ: plant cells commonly have cellulose walls and may have chloroplasts; animal cells do not have cellulose walls.

Prokaryotic cells are generally smaller and less internally compartmentalised than eukaryotic cells, but size alone is not a reliable way to identify a cell. Both types have DNA, ribosomes, cytoplasm and a plasma membrane.""",
     "A bacterial cell and a human cheek epithelial cell both contain DNA, ribosomes, cytoplasm and a plasma membrane. Only the cheek cell has a membrane-bound nucleus and mitochondria.",
     "Do not say that bacteria have no DNA or ribosomes. Identify the absence of a membrane-bound nucleus and membrane-bound organelles."),
    JambDeepPoint("Cell boundary and internal organisation",
     """A cell is the smallest structural and functional unit capable of carrying out life processes. Typical plant and animal cells are eukaryotic: they have a membrane-bound nucleus and membrane-bound organelles. The plasma membrane encloses the cytoplasm and controls exchange with the surroundings. The cytoplasm contains cytosol and suspended structures; many metabolic reactions occur there.

A plant cell has a cellulose cell wall outside the plasma membrane. The wall provides support and resists excessive expansion but is not the selectively permeable boundary. Many mature plant cells have a large permanent central vacuole containing cell sap, bounded by the tonoplast. Animal cells lack a cellulose wall and commonly have a more flexible outline and smaller temporary vacuoles.""",
     "In a typical leaf cell, identify the wall as the outer rigid boundary and the plasma membrane immediately inside it. In a cheek epithelial cell, the plasma membrane is the outer boundary.",
     "Distinguish the cell wall from the plasma membrane: support versus selective control of exchange."),
    JambDeepPoint("Plant-cell structures",
     """Chloroplasts contain chlorophyll in thylakoid membranes; stacks of thylakoids are grana and the surrounding fluid is stroma. Chloroplasts carry out photosynthesis in suitable green tissues. Not every plant cell contains chloroplasts: root hair cells and many storage cells normally lack them. Mitochondria, ribosomes, endoplasmic reticulum, Golgi apparatus and a nucleus are also found in typical living plant cells, although specialised cells may lose some structures.

The large vacuole stores dissolved substances and helps maintain turgor pressure. The cellulose wall supports the cell and helps prevent it from bursting when water enters. Plant cells may contain other plastids: leucoplasts are associated with storage, while chromoplasts contain pigments that colour flowers and fruits.""",
     "Onion bulb epidermal cells usually show a wall, membrane, cytoplasm, nucleus and vacuole, but normally lack chloroplasts. Leaf palisade cells contain many chloroplasts.",
     "Do not identify a cell as plant solely because chloroplasts are visible; many plant cells do not contain them."),
    JambDeepPoint("Animal-cell structures and specialised examples",
     """A typical animal cell has a plasma membrane, cytoplasm, nucleus, mitochondria, ribosomes, endoplasmic reticulum and Golgi apparatus. Lysosomes contain hydrolytic enzymes that digest material taken into the cell and worn-out cell components. Many animal cells have a centrosome with centrioles that helps organise microtubules during cell division. Cilia and flagella contain microtubules and enable movement of cells or materials over cell surfaces.

Specialised cells differ from a generalised diagram. A mature mammalian red blood cell has no nucleus or mitochondria and is packed with haemoglobin. A sperm cell has a haploid nucleus, an acrosome, a mitochondria-rich midpiece and a flagellum. A ciliated epithelial cell has many cilia that move mucus or fluid.""",
     "A sperm cell's midpiece contains many mitochondria to supply ATP for flagellar movement. Its acrosome contains enzymes that assist penetration of egg coverings.",
     "Use the cell type shown in the question. Do not assume every animal cell has the same organelles.")
   ),
   listOf("The cell wall is not the selectively permeable membrane.","Not every plant cell has chloroplasts.","Mature mammalian red blood cells lack a nucleus.","Animal cells do not have cellulose cell walls."),
   listOf(
    JambDeepCheck("bio-cell-05","Which statement is one of the classical principles of cell theory?",listOf("Every cell contains a cell wall","All living organisms are made of cells, and new cells arise from pre-existing cells","Every cell contains a membrane-bound nucleus","Cells arise spontaneously from non-living matter during normal growth"),1,"Cell theory states that organisms consist of one or more cells, the cell is the basic unit of life, and new cells arise from pre-existing cells.",mapOf(0 to "Typical animal cells lack a cell wall, and some specialised plant or animal cells may lose particular structures during differentiation. A cell wall is therefore not universal to every cell.",2 to "Prokaryotic cells have no membrane-bound nucleus, and mature mammalian red blood cells lose theirs.",3 to "Cell theory rejects spontaneous generation of cells; new cells arise from existing cells."),0),
    JambDeepCheck("bio-cell-06","Which feature distinguishes a typical bacterial cell from a cheek epithelial cell?",listOf("It contains no DNA","It lacks a membrane-bound nucleus and membrane-bound organelles","It has no ribosomes","It has no plasma membrane"),1,"A bacterium is prokaryotic: its DNA lies in a nucleoid region and it lacks a membrane-bound nucleus and membrane-bound organelles.",mapOf(0 to "Bacterial cells contain DNA, usually in a circular chromosome and sometimes in plasmids.",2 to "Bacteria contain 70S ribosomes, which translate mRNA into proteins. The absence of a membrane-bound nucleus does not mean that prokaryotic cells lack the machinery for protein synthesis.",3 to "Bacteria have a plasma membrane that controls exchange with the environment."),1),
    JambDeepCheck("bio-cell-01","Which structure controls movement of substances into and out of both plant and animal cells?",listOf("Cellulose wall","Plasma membrane","Nucleolus","Central vacuole"),1,"The plasma membrane is selectively permeable and regulates exchange in both cell types.",mapOf(0 to "The cellulose wall supports the cell but is not the selectively permeable exchange barrier.",2 to "The nucleolus produces ribosomal components; it does not control general membrane transport.",3 to "The vacuole stores cell sap and contributes to turgor; it does not control all cell exchange."),2),
    JambDeepCheck("bio-cell-02","An onion bulb epidermal cell lacks visible chloroplasts because",listOf("it is prokaryotic","all onion cells are dead","it is not normally exposed to light for photosynthesis","it has no cytoplasm"),2,"Bulb epidermal cells are storage tissues and are not normally exposed to light. Plant cells do not all contain chloroplasts.",mapOf(0 to "Onion bulb epidermal cells have a nucleus and membrane-bound organelles, so they are eukaryotic plant cells. Their lack of visible chloroplasts is related to their storage role and limited light exposure.",1 to "A living plant cell may lack chloroplasts if its tissue is not specialised for photosynthesis or receives little light. Onion bulb epidermal cells remain alive despite lacking visible chloroplasts.",3 to "Onion epidermal cells contain cytoplasm; chloroplast absence reflects tissue function and light exposure."),3),
    JambDeepCheck("bio-cell-03","Which feature is characteristic of a typical plant cell but absent from a typical animal cell?",listOf("Plasma membrane","Cytoplasm","Mitochondrion","Cellulose cell wall"),3,"Both have plasma membranes, cytoplasm and mitochondria; the cellulose wall is characteristic of plant cells.",mapOf(0 to "The plasma membrane surrounds both plant and animal cells and regulates movement of substances into and out of the cytoplasm. It is not unique to plants.",1 to "Cytoplasm is present in typical plant and animal cells and contains organelles and the medium for many metabolic reactions. It is not a plant-specific structure.",2 to "Mitochondria are found in most eukaryotic plant and animal cells and carry out aerobic respiration. Their presence does not distinguish a plant cell from an animal cell."),3),
    JambDeepCheck("bio-cell-04","Which statement about a mature mammalian red blood cell is correct?",listOf("It retains a nucleus to control its activities","It lacks a nucleus and mitochondria, leaving more space for haemoglobin","It contains chloroplasts for ATP production","It has a cellulose wall to resist bursting"),1,"A mature mammalian red blood cell loses its nucleus and mitochondria during development and is packed with haemoglobin for oxygen transport.",mapOf(0 to "During maturation, mammalian red blood cells expel the nucleus. The resulting cells cannot undergo mitosis and have limited capacity for repair, but their biconcave shape supports gas transport.",2 to "Mature mammalian red blood cells are specialised for oxygen transport and contain haemoglobin. They are animal cells and do not contain chloroplasts or carry out photosynthesis.",3 to "Cellulose walls are plant structures; red blood cells have a plasma membrane and flexible cytoskeleton."),4),   )
  ),
  JambDeepObjective("Analyse the functions of the components of plant and animal cells.",
   listOf(
    JambDeepPoint("Nucleus and nucleolus",
     """The nucleus is enclosed by a double nuclear envelope with pores that regulate exchange. It contains most of the cell's DNA, organised with proteins into chromatin and chromosomes. Genes are DNA sequences that influence the production of functional RNA and proteins. Regulation of gene expression allows cells to control their activities, specialise and respond to conditions. During cell division, chromatin condenses into visible chromosomes.

The nucleolus is a dense region within the nucleus where ribosomal RNA is produced and ribosomal subunits begin assembly. It is not a membrane-bound organelle. Prokaryotic cells have DNA in a nucleoid region but no membrane-bound nucleus.""",
     "A cell producing large amounts of protein may have a prominent nucleolus because it needs many ribosomes.",
     "The nucleus regulates cell activities but does not directly assemble proteins; ribosomes do that."),
    JambDeepPoint("Mitochondria and ATP",
     """Mitochondria have an outer membrane and a highly folded inner membrane. The folds, called cristae, provide surface area for electron transport and ATP synthesis. The matrix contains enzymes for the link reaction and Krebs cycle. Mitochondria contain their own DNA and ribosomes. In eukaryotes, glycolysis occurs in the cytoplasm, while the link reaction, Krebs cycle and oxidative phosphorylation occur in mitochondria.

ATP is a transferable energy currency. Cells use ATP to drive active transport, muscle contraction, biosynthesis, movement of cilia and other energy-requiring processes. Cells with high energy demand often contain many mitochondria.""",
     "Root hair cells may use ATP for active uptake of mineral ions from dilute soil solution. Sperm cells have many mitochondria in the midpiece to support movement.",
     "Do not state that all respiration occurs in mitochondria: glycolysis occurs in the cytoplasm."),
    JambDeepPoint("Ribosomes, endoplasmic reticulum and Golgi apparatus",
     """Ribosomes are the sites of protein synthesis. Free ribosomes commonly make proteins used within the cytosol; ribosomes attached to rough endoplasmic reticulum make many proteins destined for secretion, membranes or the endomembrane system. Rough ER helps newly made proteins fold and move. Smooth ER lacks attached ribosomes and is involved in lipid synthesis, detoxification and calcium storage in specialised cells.

The Golgi apparatus modifies, sorts and packages proteins and lipids into vesicles. Secretory vesicles may fuse with the plasma membrane and release contents by exocytosis. Lysosomes contain digestive enzymes and are involved in intracellular digestion and recycling.""",
     "A pancreatic cell that secretes digestive enzymes has abundant rough ER and Golgi apparatus because it makes, modifies and packages proteins for export.",
     "Ribosomes synthesise polypeptides; Golgi apparatus modifies, sorts and packages. Do not reverse these functions."),
    JambDeepPoint("Membrane, vacuole, cytoskeleton and plastids",
     """The plasma membrane is a phospholipid bilayer with embedded proteins. It contains channels, carriers, receptors and enzymes and controls exchange, communication and cell recognition. The cytoskeleton supports cell shape, positions organelles and enables intracellular movement. Microtubules form part of the spindle during cell division and the internal framework of cilia and flagella.

The plant vacuole stores cell sap and contributes to turgor. Chloroplasts capture light energy for photosynthesis; other plastids may store starch or contain pigments. The cell wall provides mechanical support. Each structure contributes to the function of the whole cell rather than acting independently.""",
     "When a plant loses water, the vacuole shrinks and turgor pressure falls; the tissue becomes flaccid and may wilt.",
     "Explain the mechanism linking an organelle to the cell's activity, rather than memorising a one-word function.")
   ),
   listOf("Glycolysis occurs in cytoplasm, not mitochondria.","Ribosomes synthesise proteins; Golgi modifies and packages.","Nucleolus is not membrane-bound.","Mitochondria transfer energy to ATP; they do not manufacture glucose."),
   listOf(
    JambDeepCheck("bio-organelle-01","A cell secreting large quantities of protein is expected to have abundant",listOf("rough ER and Golgi apparatus","cell wall and chloroplasts","lipid droplets only","contractile vacuoles only"),0,"Ribosomes on rough ER synthesise secreted proteins; the Golgi apparatus modifies and packages them.",mapOf(1 to "A cell wall and chloroplasts are not the main machinery for secreting proteins.",2 to "Lipid droplets alone cannot synthesise, modify and package secreted proteins.",3 to "Contractile vacuoles are osmoregulatory structures in some unicellular organisms, not the secretory pathway of a pancreatic cell."),2),
    JambDeepCheck("bio-organelle-02","Which statement about respiration in a eukaryotic cell is correct?",listOf("All stages occur in the nucleus","Glycolysis occurs in cytoplasm and later aerobic stages occur in mitochondria","Mitochondria manufacture glucose","Ribosomes are the main sites of ATP synthesis"),1,"Glycolysis occurs in cytoplasm. The link reaction, Krebs cycle and oxidative phosphorylation occur in mitochondria.",mapOf(0 to "Glycolysis occurs in the cytoplasm, while the link reaction, Krebs cycle and oxidative phosphorylation occur in mitochondria in typical eukaryotic cells. The nucleus is not the site of all respiratory stages.",2 to "Mitochondria oxidise respiratory substrates; they do not manufacture glucose.",3 to "Ribosomes synthesise proteins; ATP synthesis is associated with ATP synthase in the inner mitochondrial membrane."),1),
    JambDeepCheck("bio-organelle-03","The nucleolus is primarily involved in",listOf("photosynthesis","lipid digestion","ribosomal subunit production","glycolysis"),2,"The nucleolus produces ribosomal RNA and assembles ribosomal subunits.",mapOf(0 to "Photosynthesis takes place in chloroplasts, where chlorophyll captures light energy. The nucleolus is inside the nucleus and is involved in ribosomal RNA production and ribosome assembly.",1 to "The nucleolus is a region of the nucleus where ribosomal RNA is synthesised and ribosomal subunits are assembled. Lipid digestion is carried out by enzymes, not by the nucleolus.",3 to "Glycolysis is the first stage of glucose breakdown and occurs in the cytoplasm. The nucleolus instead produces ribosomal RNA and assembles ribosomal subunits."),0),
    JambDeepCheck("bio-organelle-04","The microtubules of the cytoskeleton are directly involved in",listOf("synthesis of glucose during photosynthesis","formation of the spindle that separates chromosomes during cell division","production of ribosomal RNA in the nucleolus","digestion of food inside lysosomes"),1,"Microtubules form the mitotic spindle, which helps move chromosomes during cell division; they also contribute to cilia and flagella.",mapOf(0 to "Photosynthetic glucose production occurs through chloroplast processes, not microtubules.",2 to "The nucleolus is the site where most ribosomal RNA is transcribed and ribosomal subunits are assembled. Microtubules are cytoskeletal fibres involved in cell shape, intracellular transport and chromosome movement.",3 to "Lysosomal enzymes digest material; microtubules do not perform chemical digestion."),3),   )
  ),
  JambDeepObjective("Compare and contrast the structure of plant and animal cells.",
   listOf(
    JambDeepPoint("Similarities and differences",
     """Both typical plant and animal cells are eukaryotic. They possess a plasma membrane, cytoplasm, nucleus, mitochondria, ribosomes, endoplasmic reticulum and Golgi apparatus. Both carry out respiration, protein synthesis, membrane transport and cell division. Typical plant cells additionally have a cellulose cell wall and a large permanent central vacuole; chloroplasts occur in photosynthetic tissues. Typical animal cells lack a cellulose wall and chloroplasts, and often have smaller temporary vacuoles and lysosomes.

These are typical patterns, not absolute rules for every specialised cell. Root cells commonly lack chloroplasts. Mature mammalian red blood cells lack a nucleus and mitochondria. Some plant conducting cells lose their nucleus at maturity. A correct comparison uses the cell type and context given.""",
     "A palisade cell and a cheek epithelial cell both have a plasma membrane, cytoplasm and nucleus. The palisade cell has a cellulose wall and many chloroplasts; the cheek cell has neither.",
     "For a compare-and-contrast question, state shared structures and then differences. Use 'typical' where exceptions exist."),
    JambDeepPoint("How structural differences support function",
     """The cellulose wall supports plant cells and resists the internal pressure produced when water enters by osmosis. The central vacuole stores cell sap and helps maintain turgor. Chloroplasts enable photosynthesis in exposed green tissues. Animal cells often require flexible shapes for movement, engulfment and specialised tissue functions; the absence of a rigid cellulose wall allows this flexibility.

When plant cells lose water, the vacuole decreases in volume and turgor pressure falls. The cell wall remains but the cell contents pull away from it during severe plasmolysis. The wall does not actively pump water; water movement is governed by water potential and the selectively permeable plasma membrane and tonoplast.""",
     "A wilted leaf is less firm because many cells have lost turgor, not because their cellulose walls have disappeared.",
     "Connect a structural difference to its physiological consequence; avoid unsupported statements such as 'plant cells are stronger'.")
   ),
   listOf("Not every plant cell contains chloroplasts.","Animal cells have mitochondria.","Cell wall is not selectively permeable.","Specialised cells may lack structures found in textbook diagrams."),
   listOf(
    JambDeepCheck("bio-compare-01","Which pair is present in both typical plant and animal cells?",listOf("Cellulose wall and chloroplast","Plasma membrane and mitochondrion","Permanent vacuole and cellulose wall","Chloroplast and centriole in every cell"),1,"Both cell types possess plasma membranes and mitochondria.",mapOf(0 to "The cellulose wall and chloroplast are not both present in typical animal cells.",2 to "A large permanent vacuole and cellulose wall are typical plant-cell features.",3 to "Chloroplasts are absent from animal cells, and centrioles are not universal in all animal cells."),0),
    JambDeepCheck("bio-compare-02","A plant wilts after water loss mainly because of",listOf("increase in chloroplast number","loss of vacuolar water and turgor pressure","formation of cellulose wall","increase in ribosome activity"),1,"Water loss reduces vacuolar volume and turgor pressure, making tissues flaccid.",mapOf(0 to "Wilting occurs when plant cells lose water and their vacuoles shrink, reducing turgor pressure. Chloroplast number does not explain the loss of firmness in leaves and stems.",2 to "The cellulose cell wall usually remains intact during ordinary wilting. The tissue becomes flaccid because water leaves the vacuoles and turgor pressure falls, not because new wall is formed.",3 to "Ribosomes synthesise proteins, but increased ribosome activity does not directly replace water lost from vacuoles. Rehydration restores turgor when water enters the cells."),1)
   )
  ),
  JambDeepObjective("Trace the levels of organization among organisms in their logical sequence.",
   listOf(
    JambDeepPoint("Cell to organism",
     """In multicellular organisms, organisation proceeds from cell to tissue, organ, organ system and organism. A cell is the basic structural and functional unit. A tissue is a group of similar or coordinated cells performing a function. An organ contains different tissues working together. An organ system consists of organs coordinating a major body function. The organism is the complete individual.

The sequence reflects increasing integration: specialised cells cooperate in tissues; several tissues combine to form organs; organs coordinate in systems; systems maintain the whole organism. Not every organism has all levels of complexity.""",
     "Human example: cardiac muscle cell → cardiac muscle tissue → heart → circulatory system → human. Plant example: xylem element → xylem tissue → root or stem → root/shoot system → whole plant.",
     "Be able to arrange examples and identify whether a named structure is a tissue, organ or system."),
    JambDeepPoint("Unicellular organisms and syllabus examples",
     """A unicellular organism consists of one cell that performs all essential life processes. Euglena is a unicellular eukaryote with a flagellum, chloroplasts and an eyespot. Paramecium uses cilia for movement and food collection and contractile vacuoles for osmoregulation. Chlamydomonas is a unicellular green alga with two flagella, a chloroplast and an eyespot. These organisms do not form tissues, organs and organ systems in the same way as multicellular organisms.

Do not confuse a unicellular organism with a cell from a multicellular organism. It is a complete organism in its own right, carrying out nutrition, respiration, excretion, response and reproduction within one cell.""",
     "Paramecium moves using cilia, collects food through an oral region and regulates water using contractile vacuoles, all within one cell.",
     "A unicellular organism is a complete organism, not merely a cell from a larger organism."),
    JambDeepPoint("Tissues and organs in plants and animals",
     """Epithelial tissue covers surfaces and lines cavities; muscle tissue contracts; nervous tissue conducts impulses; connective tissues support, bind and transport. In plants, epidermal tissue protects, mesophyll carries out photosynthesis, and xylem and phloem transport materials. An organ contains several tissues working together. A leaf contains epidermal, mesophyll and vascular tissues; a kidney contains several tissues arranged to filter blood and regulate water and salts.

The onion bulb is a modified underground shoot and is an organ composed of tissues, not a single cell. The digestive, reproductive and excretory systems each consist of several organs coordinating a body function. Hydra is a simple multicellular animal showing tissue-level organisation.""",
     "A leaf is an organ because its epidermis, mesophyll and vascular tissues cooperate in protection, photosynthesis and transport.",
     "Do not call an onion bulb a cell. Do not put organ before tissue in the hierarchy.")
   ),
   listOf("Correct order is cell → tissue → organ → system → organism.","A unicellular organism is a complete organism.","An onion bulb is an organ, not a cell.","Simple multicellular animals may have less complex organisation."),
   listOf(
    JambDeepCheck("bio-levels-01","Which sequence shows increasing organisation in a human?",listOf("Tissue → cell → organ → organism → system","Cell → tissue → organ → system → organism","Cell → organ → tissue → system → organism","Organ → tissue → cell → system → organism"),1,"The logical sequence is cell, tissue, organ, organ system and organism.",mapOf(0 to "Cells are the basic units that combine to form tissues. Tissues then work together to form organs, organs form systems, and systems make up the organism.",2 to "An organ consists of different tissues working together to perform a function. Therefore tissues precede organs in the hierarchy of biological organisation.",3 to "Cells form tissues, and tissues combine to form organs. The sequence organ to tissue to cell reverses the normal direction of increasing biological organisation."),0),
    JambDeepCheck("bio-levels-02","Paramecium is unicellular because",listOf("it has no organised structures","one cell performs all essential life processes","it contains many organs","it cannot respond to stimuli"),1,"Paramecium is one cell, but it contains specialised structures and carries out movement, feeding, osmoregulation and other life processes.",mapOf(0 to "Paramecium has specialised structures, including cilia for movement and feeding and contractile vacuoles for osmoregulation. It is unicellular because one cell performs all essential life functions.",2 to "A unicellular organism is made of one cell and therefore has no collection of multicellular organs. Paramecium has specialised cell structures, but these are organelles or cell specialisations, not organs.",3 to "Paramecium responds to stimuli; unicellularity does not prevent response."),1),
    JambDeepCheck("bio-levels-03","A leaf is classified as an organ because it",listOf("contains several tissues working together to perform functions","is made of only one type of cell","is a complete organ system by itself","contains no specialised cells"),0,"A leaf contains epidermal, mesophyll and vascular tissues that cooperate in protection, photosynthesis and transport.",mapOf(1 to "A leaf contains several specialised cell types, including epidermal cells, guard cells, mesophyll cells and vascular cells. Their coordinated functions make the leaf an organ.",2 to "A leaf is an organ made of several tissues. The shoot system is a larger organisation that includes leaves, stems, buds, flowers and fruits.",3 to "Leaves contain specialised cells such as guard cells, mesophyll cells and vascular elements."),2),   )
  )
 )
 fun forTopic(topicId:String):List<JambDeepObjective> = when(topicId) {
  "bio-cell" -> livingOrganisms
  "bio-classification" -> JambBiologyEvolutionContent.forTopic(topicId)
  "bio-adaptation" -> JambBiologyAdaptationContent.forTopic(topicId)
  "bio-plant-anatomy" -> JambBiologyPlantAnatomyContent.forTopic(topicId)
  "bio-nutrition" -> JambBiologyNutritionContent.forTopic(topicId)
  "bio-transport" -> JambBiologyTransportContent.forTopic(topicId)
  "bio-respiration" -> JambBiologyRespirationContent.forTopic(topicId)
  "bio-excretion" -> JambBiologyExcretionContent.forTopic(topicId)
  "bio-support" -> JambBiologySupportContent.forTopic(topicId)
  "bio-reproduction" -> JambBiologyReproductionContent.forTopic(topicId)
  "bio-growth" -> JambBiologyGrowthContent.forTopic(topicId)
  "bio-coordination" -> JambBiologyCoordinationContent.forTopic(topicId)
  "bio-ecology-factors" -> JambBiologyEcologyFactorsContent.forTopic(topicId)
  "bio-interactions" -> JambBiologyInteractionsContent.forTopic(topicId)
  "bio-habitats" -> JambBiologyHabitatsContent.forTopic(topicId)
  "bio-biomes" -> JambBiologyBiomesContent.forTopic(topicId)
  "bio-populations" -> JambBiologyPopulationContent.forTopic(topicId)
  "bio-soil" -> JambBiologySoilContent.forTopic(topicId)
  "bio-environment" -> JambBiologyEnvironmentContent.forTopic(topicId)
  "bio-variation" -> JambBiologyVariationContent.forTopic(topicId)
  "bio-heredity" -> JambBiologyHeredityContent.forTopic(topicId)
  "bio-evolution-theory" -> JambBiologyEvolutionTheoryContent.forTopic(topicId)
  "bio-evolution-evidence" -> JambBiologyEvolutionEvidenceContent.forTopic(topicId)
  "bio-biotechnology" -> JambBiologyBiotechnologyContent.forTopic(topicId)
  else -> emptyList()
 }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun JambBiologyDeepLessonPanel(topicId:String,completedCheckIds:Set<String>,onCheckCorrect:(String)->Unit) {
 val objectives=JambBiologyDeepContent.forTopic(topicId)
 if(objectives.isEmpty()) return
 var selectedObjective by remember(topicId) { mutableIntStateOf(0) }
 val safeObjective = selectedObjective.coerceIn(0, objectives.lastIndex)
 val objectiveRequester = remember(topicId) { BringIntoViewRequester() }
 val firstIncompleteObjective = objectives.indexOfFirst { objective ->
  !isDeepObjectiveComplete(objective.checks.map { it.id }, completedCheckIds)
 }.let { if (it < 0) objectives.lastIndex else it }
 LaunchedEffect(safeObjective) { objectiveRequester.bringIntoView() }
 Column(verticalArrangement=Arrangement.spacedBy(12.dp)) {
  Card(Modifier.fillMaxWidth()) {
   Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(6.dp)) {
    Text("JAMB SYLLABUS-DEPTH TEACHING",color=MaterialTheme.colorScheme.primary,style=MaterialTheme.typography.labelLarge,fontWeight=FontWeight.Bold)
    Text("Each examinable objective is taught and checked independently.",style=MaterialTheme.typography.bodyMedium)
    Text("Coverage: ${objectives.size} objectives • ${objectives.sumOf { it.checks.size }} concept checks",style=MaterialTheme.typography.labelMedium,color=MaterialTheme.colorScheme.onSurfaceVariant)
   }
  }
  Text("JUMP TO AN OBJECTIVE",style=MaterialTheme.typography.labelMedium,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.Bold)
  Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(8.dp)) {
   objectives.forEachIndexed { index,obj ->
    FilterChip(selected=safeObjective==index,onClick={selectedObjective=index},enabled=index<=firstIncompleteObjective,label={Text((if (isDeepObjectiveComplete(obj.checks.map { it.id }, completedCheckIds)) "✓ " else "") + "Objective " + (index+1))})
   }
  }
  Text("Objective ${safeObjective+1} of ${objectives.size}",style=MaterialTheme.typography.labelMedium,color=MaterialTheme.colorScheme.onSurfaceVariant)
  val obj = objectives[safeObjective]
  val currentObjectiveComplete = isDeepObjectiveComplete(obj.checks.map { it.id }, completedCheckIds)
  Card(Modifier.fillMaxWidth()) {
    Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
     Text("SYLLABUS OBJECTIVE ${safeObjective+1}",Modifier.bringIntoViewRequester(objectiveRequester),style=MaterialTheme.typography.labelSmall,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.Bold)
     Text(obj.objective,style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
     obj.points.forEachIndexed { pointIndex,point ->
      Column(verticalArrangement=Arrangement.spacedBy(6.dp)) {
       Text(point.heading,style=MaterialTheme.typography.titleSmall,fontWeight=FontWeight.Bold)
       Text(point.teaching,style=MaterialTheme.typography.bodyLarge,lineHeight=MaterialTheme.typography.bodyLarge.lineHeight)
       Surface(color=MaterialTheme.colorScheme.secondaryContainer,shape=MaterialTheme.shapes.medium) {
        Column(Modifier.fillMaxWidth().padding(12.dp),verticalArrangement=Arrangement.spacedBy(4.dp)) {
         Text("APPLIED EXAMPLE",style=MaterialTheme.typography.labelSmall,fontWeight=FontWeight.Bold)
         Text(point.example,style=MaterialTheme.typography.bodyLarge,lineHeight=MaterialTheme.typography.bodyLarge.lineHeight)
        }
       }
       Text("Examination focus: ${point.examFocus}",style=MaterialTheme.typography.bodyMedium,color=MaterialTheme.colorScheme.primary)
       obj.checks.filter { it.pointIndex == pointIndex }.forEachIndexed { checkIndex,check ->
        ObjectiveKnowledgeCheck(check,obj.checks.indexOfFirst { it.id == check.id }+1,check.id in completedCheckIds,onCheckCorrect)
       }
      }
     }
     Surface(color=MaterialTheme.colorScheme.errorContainer.copy(alpha=0.4f),shape=MaterialTheme.shapes.medium) {
      Column(Modifier.fillMaxWidth().padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
       Text("COMMON EXAMINATION TRAPS",style=MaterialTheme.typography.labelSmall,fontWeight=FontWeight.Bold)
       obj.traps.forEach { Text("• $it",style=MaterialTheme.typography.bodyMedium) }
      }
     }
     obj.checks.filter { it.pointIndex == null }.forEachIndexed { i,check ->
      ObjectiveKnowledgeCheck(check,obj.checks.indexOfFirst { it.id == check.id }+1,check.id in completedCheckIds,onCheckCorrect)
     }
     if (!currentObjectiveComplete) Text("Complete every concept check correctly to unlock the next objective.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
     else Text("Objective mastered. You can proceed to the next objective.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.SemiBold)
     Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
      OutlinedButton(onClick={selectedObjective=(safeObjective-1).coerceAtLeast(0)},enabled=safeObjective>0,modifier=Modifier.weight(1f).heightIn(min=48.dp)) { Text("Previous objective") }
      Button(onClick={selectedObjective=(safeObjective+1).coerceAtMost(objectives.lastIndex)},enabled=safeObjective<objectives.lastIndex && currentObjectiveComplete,modifier=Modifier.weight(1f).heightIn(min=48.dp)) { Text("Next objective") }
     }
    }
  }
 }
}

@Composable
private fun ObjectiveKnowledgeCheck(check:JambDeepCheck,number:Int,alreadyCompleted:Boolean,onCorrect:(String)->Unit) {
 var selected by remember(check.id) { mutableStateOf<Int?>(null) }
 var submitted by remember(check.id) { mutableStateOf(false) }
 LaunchedEffect(alreadyCompleted) {
  if (alreadyCompleted) {
   selected=check.answer
   submitted=true
  }
 }
 Column(verticalArrangement=Arrangement.spacedBy(5.dp)) {
  Text("CONCEPT CHECK $number",style=MaterialTheme.typography.labelSmall,color=MaterialTheme.colorScheme.tertiary,fontWeight=FontWeight.Bold)
  Text(check.question,style=MaterialTheme.typography.bodyLarge,fontWeight=FontWeight.SemiBold)
  check.options.forEachIndexed { index,option ->
   Row(
    Modifier.fillMaxWidth().heightIn(min=52.dp)
     .then(if (!submitted) Modifier.selectable(selected=selected==index,onClick={selected=index},role=androidx.compose.ui.semantics.Role.RadioButton) else Modifier)
     .padding(horizontal=6.dp,vertical=2.dp),
    horizontalArrangement=Arrangement.spacedBy(5.dp),
    verticalAlignment=androidx.compose.ui.Alignment.CenterVertically
   ) {
    RadioButton(selected=selected==index,onClick={if(!submitted) selected=index},enabled=!submitted)
    Text(option,Modifier.weight(1f),style=MaterialTheme.typography.bodyLarge)
   }
  }
  Button(onClick={
   submitted=true
   if (selected==check.answer) onCorrect(check.id)
  },enabled=selected!=null && !submitted,modifier=Modifier.fillMaxWidth()) { Text("Check understanding") }
  if(submitted && selected!=null) {
   val correct=selected==check.answer
   Surface(color=if(correct) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,shape=MaterialTheme.shapes.medium) {
    Column(Modifier.fillMaxWidth().padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
     Text(if(correct) "Correct" else "Review this idea",fontWeight=FontWeight.Bold)
     Text(check.explanation,style=MaterialTheme.typography.bodyMedium)
      if (check.distractorExplanations.isNotEmpty()) {
       Text("Why the other options are incorrect",style=MaterialTheme.typography.labelLarge,fontWeight=FontWeight.Bold)
       check.distractorExplanations.toSortedMap().forEach { (optionIndex,reason) ->
        Text("${'A' + optionIndex}. ${check.options[optionIndex]}: $reason",style=MaterialTheme.typography.bodyMedium)
       }
      }
    }
   }
   if (!correct) TextButton(onClick={selected=null;submitted=false}) { Text("Try again") }
   else Text("Concept check completed and saved.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.primary,fontWeight=FontWeight.SemiBold)
  }
 }
}
