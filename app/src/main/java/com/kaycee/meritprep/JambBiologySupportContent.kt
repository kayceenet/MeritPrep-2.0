package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.Canvas
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** JAMB syllabus-aligned support and movement: plant tissues, plant responses and animal skeletons. */
internal object JambBiologySupportContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Explain why living organisms need support and movement.",
            listOf(
                JambDeepPoint("Support maintains form and position",
                    """Support prevents the body or its parts from collapsing under their own weight, helps maintain shape, protects delicate structures and positions organs so they can work effectively. In plants, support keeps leaves exposed to light and holds flowers and fruits in suitable positions. In animals, the skeleton supports soft tissues, provides attachment points for muscles and protects organs such as the brain, spinal cord, heart and lungs.

                    The method of support depends on body design. Herbaceous plants rely heavily on turgid cells, cellulose cell walls and supporting tissues. Woody plants add extensive lignified tissues. Earthworms use a hydrostatic skeleton in which fluid pressure works with body-wall muscles. Arthropods have a chitinous exoskeleton, while vertebrates have an internal skeleton of cartilage and bone.""",
                    "A well-watered herbaceous stem remains firm because cells are turgid; a woody tree trunk is strengthened by lignified secondary tissues.",
                    "Explain support by naming the structure, the force or pressure it resists, and the body part it maintains."),
                JambDeepPoint("Movement supports survival",
                    """Movement allows organisms to obtain resources, avoid danger, find mates, disperse offspring and respond to changing conditions. Animals often move the whole body using muscles acting against a skeleton. Plants are usually fixed in one place, but their organs can change position through growth or changes in cell turgor. A shoot growing towards light can improve photosynthesis; roots growing towards water can improve water uptake.

                    Not every movement is locomotion. Locomotion is movement of an organism from one place to another. A sunflower shoot bending towards light is a movement of a plant part, not locomotion of the whole plant. Some movements are rapid and reversible, while growth movements are generally slower and may be permanent.""",
                    "A fish swims away from a predator; a tendril coils around a support; a root grows towards a moist region.",
                    "Distinguish movement of a body part from locomotion of the whole organism."),
                JambDeepPoint("Support and movement are linked",
                    """In many animals, muscles contract and pull on bones across joints. Bones act as levers, joints provide movable connections and muscles provide the pulling force. Tendons attach muscle to bone; ligaments connect bone to bone and help stabilise joints. In plants, the cell wall resists deformation, turgor pressure supports soft tissues, and differential growth changes organ direction.

                    A structure may serve more than one purpose. The rib cage supports the thoracic wall, protects the heart and lungs, and moves during ventilation. The vertebral column supports the head and trunk, protects the spinal cord and provides attachment for muscles.""",
                    "During breathing, ribs move at joints between the vertebrae and sternum; intercostal muscles alter thoracic volume.",
                    "When describing a movement, identify the force-producing tissue, supporting structure and movable connection.")
            ),
            listOf("Support does not always require a rigid skeleton; turgor and hydrostatic pressure can provide support.", "Movement is broader than locomotion.", "Muscles pull; they do not push bones directly."),
            listOf(
                JambDeepCheck("bio-supp-01","Which is a major function of support in an organism?",listOf("To prevent all metabolism","To maintain body shape and position of organs","To stop response to stimuli","To prevent growth"),1,"Support maintains form, protects structures and positions body parts for effective function.", mapOf(0 to "Metabolism includes the chemical reactions that sustain life; support maintains shape and position rather than preventing metabolism.", 2 to "Responding to stimuli is a function of sensitivity and coordination. Support provides a framework and does not switch responses off.", 3 to "Growth is a normal life process. Support tissues allow organs to maintain form while they grow."), 0),
                JambDeepCheck("bio-supp-02","A shoot bending towards light is best described as",listOf("locomotion of the whole plant","movement of a plant part","egestion","muscular contraction"),1,"The shoot changes direction through growth; the whole plant does not move from place to place.", mapOf(0 to "Locomotion means movement of the whole organism from place to place. In this example only the shoot changes direction as it grows.", 2 to "Egestion is the removal of undigested material from the alimentary canal; it is unrelated to a shoot bending towards light.", 3 to "Plants do not use muscles to bend shoots. Differential growth on opposite sides of the shoot produces the curvature."), 1),
                JambDeepCheck("bio-supp-03","In a typical mammalian limb, the structure that attaches a muscle to a bone is a",listOf("ligament","tendon","cartilage disc","synovial membrane"),1,"Tendons connect muscle to bone; ligaments connect bone to bone.", mapOf(0 to "Ligaments connect bone to bone and stabilise joints. Tendons attach skeletal muscle to bone.", 2 to "A cartilage disc cushions and distributes forces between bones, but it does not attach a muscle to a bone.", 3 to "The synovial membrane lines the joint capsule and secretes synovial fluid; it is not the muscle-to-bone attachment."), 2)
            )
        ),
        JambDeepObjective(
            "Identify collenchyma, sclerenchyma, xylem fibres and phloem fibres as supporting tissues in plants.",
            listOf(
                JambDeepPoint("Collenchyma: flexible support in growing organs",
                    """Collenchyma consists of living, elongated cells with unevenly thickened primary walls, commonly thickened at the corners. The wall contains cellulose and pectin and is not heavily lignified. Because the cells remain living and can stretch, collenchyma provides flexible support to young stems, petioles and leaf midribs while these organs continue to grow.

                    Collenchyma is commonly found beneath the epidermis of young dicot stems and along leaf veins or margins. Its flexible support allows a young shoot to bend in wind without easily snapping. It is not the main strengthening tissue of mature woody stems.""",
                    "Celery strings and strands in young herbaceous stems illustrate the supportive role of collenchyma-rich tissues.",
                    "Living cells, uneven corner thickening, cellulose/pectin walls and flexible support are key identifiers."),
                JambDeepPoint("Sclerenchyma: rigid strengthening",
                    """Sclerenchyma cells generally have thick, lignified secondary walls and are dead at maturity. Lignin makes the walls hard and resistant to compression. Two common forms are fibres, which are long and narrow, and sclereids, which are shorter and irregularly shaped. Fibres occur around vascular bundles and in many mature stems; sclereids contribute to the gritty texture of pear flesh and the hard shell of some seeds and nuts.

                    Sclerenchyma provides strong mechanical support after organs have stopped elongating. Unlike collenchyma, its thick lignified walls make it relatively rigid. Do not identify every thick-walled cell as a vessel: xylem vessels conduct water, while sclerenchyma fibres mainly strengthen tissues.""",
                    "The hard stone cells in a pear are sclereids; fibres in a vascular bundle strengthen the stem.",
                    "Sclerenchyma is usually dead at maturity, with thick lignified walls; distinguish fibres from sclereids."),
                JambDeepPoint("Xylem and phloem fibres",
                    """Xylem tissue contains vessels or tracheids for water and mineral transport, together with fibres and parenchyma. Xylem fibres have thick lignified walls and strengthen the plant while the conducting elements transport water. Phloem transports organic assimilates, especially sucrose, through sieve tube elements assisted by companion cells. Phloem fibres, also called bast fibres, are sclerenchymatous fibres associated with phloem and provide tensile strength.

                    Commercial plant fibres such as flax and jute are obtained from phloem fibres in particular plants. Xylem and phloem are complex vascular tissues, not single cell types. Their fibres are supporting components, but the main transport roles belong to xylem conducting elements and phloem sieve tubes.""",
                    "Jute and flax fibres are obtained from phloem-associated bast fibres; xylem fibres strengthen wood.",
                    "Xylem fibres strengthen water-conducting tissue; phloem fibres strengthen food-conducting tissue.")
            ),
            listOf("Collenchyma is living and flexible; sclerenchyma is generally dead at maturity and rigid.", "Xylem vessels conduct water; xylem fibres mainly strengthen.", "Phloem sieve tubes transport assimilates; phloem fibres provide support."),
            listOf(
                JambDeepCheck("bio-supp-04","Which plant tissue gives flexible support to a young growing stem?",listOf("Collenchyma","Sclerenchyma","Epidermal cuticle","Cork"),0,"Collenchyma cells have unevenly thickened primary walls and can support organs that are still growing.", mapOf(1 to "Sclerenchyma has thick, lignified secondary walls and mainly provides rigid support, especially in mature organs.", 2 to "The cuticle is a waxy protective covering that reduces water loss; it is not an internal tissue for flexible stem support.", 3 to "Cork is protective tissue in the periderm of older stems and roots. It is not the flexible supporting tissue of a growing stem."), 0),
                JambDeepCheck("bio-supp-05","The rigidity of sclerenchyma is mainly due to",listOf("chlorophyll","lignified thick secondary walls","large central vacuoles","thin cellulose walls only"),1,"Lignin strengthens the thick secondary walls of sclerenchyma cells.", mapOf(0 to "Chlorophyll absorbs light for photosynthesis. The rigidity of sclerenchyma comes from lignified cell walls.", 2 to "A large vacuole can maintain turgor in living cells, but it does not create the thick lignified secondary wall of sclerenchyma.", 3 to "Thin cellulose walls alone do not explain sclerenchyma rigidity; sclerenchyma has thick secondary walls strengthened with lignin."), 1),
                JambDeepCheck("bio-supp-06","Jute fibres are associated mainly with",listOf("phloem fibres","root hairs","guard cells","xylem vessels"),0,"Jute is a bast fibre obtained from phloem-associated sclerenchyma fibres.", mapOf(1 to "Root hairs increase surface area for absorption of water and mineral ions; they are not the commercial bast fibres used for jute.", 2 to "Guard cells regulate stomatal opening and closing. Jute fibres are long supporting fibres associated with phloem.", 3 to "Xylem vessels conduct water and mineral ions. Jute is obtained mainly from phloem-associated sclerenchyma fibres."), 2)
            )
        ),
        JambDeepObjective(
            "Describe the distribution of supporting tissues in roots, stems and leaves.",
            listOf(
                JambDeepPoint("Distribution in stems",
                    """In young dicot stems, collenchyma commonly occurs just beneath the epidermis, often in ridges or strands, where it supports the growing stem. Sclerenchyma fibres may occur around vascular bundles or as caps that strengthen the stem. Xylem lies towards the inner side of each vascular bundle and phloem towards the outer side in a typical dicot stem; xylem fibres contribute to support. In woody stems, secondary xylem accumulates as wood and provides major mechanical strength.

                    Monocot stems commonly have vascular bundles scattered through the ground tissue, often with sclerenchyma bundle sheaths. Their support is therefore distributed differently from the ring arrangement typical of many dicot stems. Use the plant type and cross-section before deciding where a tissue lies.""",
                    "A transverse section of a young dicot stem may show subepidermal collenchyma and vascular bundles arranged in a ring.",
                    "Relate position to function: peripheral support resists bending; lignified vascular tissues strengthen the stem."),
                JambDeepPoint("Distribution in roots",
                    """Roots require support against pulling forces and must maintain conducting pathways while growing through soil. In many roots, xylem occupies a central position in the stele, with phloem located between or around the xylem arms. Xylem vessels and associated fibres provide strength as well as water conduction. Collenchyma is generally less prominent in roots than in young aerial stems because roots are not usually exposed to the same bending stresses.

                    The exact arrangement differs between monocot and dicot roots. A typical dicot root often has a central star-shaped xylem with phloem between the arms; a typical monocot root has a central pith with xylem and phloem arranged around it. Root tissues should be identified from a labelled cross-section rather than assuming all vascular bundles look alike.""",
                    "A typical dicot root cross-section shows central star-shaped xylem and phloem between the arms.",
                    "Xylem provides both conduction and support; distinguish the central root stele from the outer cortex."),
                JambDeepPoint("Distribution in leaves",
                    """Leaf support is concentrated along the midrib and veins, which contain vascular bundles. Xylem is generally positioned towards the upper (adaxial) side of a typical leaf vascular bundle, while phloem is towards the lower (abaxial) side. Sclerenchyma fibres or bundle-sheath extensions may strengthen major veins. Collenchyma can support the midrib and petiole in many leaves. The lamina is supported by turgid mesophyll cells and its network of veins.

                    This arrangement keeps the leaf blade spread out for light capture while allowing it to bend without tearing. Leaf anatomy varies among species, so the relative positions of xylem and phloem should be interpreted from the stated cross-section and its orientation.""",
                    "In a typical dorsiventral leaf, the xylem in the midrib vascular bundle faces the upper epidermis and phloem faces the lower side.",
                    "In a leaf vein, xylem is usually uppermost and phloem lower; veins also strengthen the lamina.")
            ),
            listOf("A typical dicot stem has vascular bundles in a ring; a typical monocot stem has scattered bundles.", "Do not apply the dicot root star-shaped xylem pattern to a monocot root.", "In a typical leaf vein, xylem faces the upper side and phloem the lower side."),
            listOf(
                JambDeepCheck("bio-supp-07","In a typical young dicot stem, collenchyma is commonly found",listOf("beneath the epidermis","only in the root cap","inside the pith only","in the seed coat"),0,"Subepidermal collenchyma supports young stems while they continue to elongate.", mapOf(1 to "The root cap protects the root apical meristem as it pushes through soil; it is not the usual location of stem collenchyma.", 2 to "The pith is central ground tissue. Collenchyma commonly occurs near the stem periphery, beneath the epidermis, where it resists bending.", 3 to "The seed coat protects the embryo and stored food. Collenchyma is a supporting tissue found in growing plant organs."), 0),
                JambDeepCheck("bio-supp-08","A typical dicot root has",listOf("a central star-shaped xylem","scattered vascular bundles throughout the cortex","no vascular tissue","xylem only in the epidermis"),0,"Many dicot roots have central star-shaped xylem with phloem between the arms.", mapOf(1 to "Scattered vascular bundles are typical of many monocot stems. A typical dicot root instead has a central stele with central xylem.", 2 to "Roots need vascular tissues to transport water, mineral ions and assimilates; a root without vascular tissue would not have this transport system.", 3 to "Xylem is located in the central stele of a typical dicot root, not in the epidermis. The epidermis may form root hairs."), 1),
                JambDeepCheck("bio-supp-09","In a typical leaf vascular bundle, xylem is positioned towards the",listOf("lower epidermis","upper epidermis","stomatal pore","root cap"),1,"Xylem is generally on the adaxial or upper side of a leaf vascular bundle.", mapOf(0 to "In a typical dorsiventral leaf, phloem is generally towards the lower, abaxial side, while xylem is towards the upper, adaxial side.", 2 to "A stomatal pore is an opening in the epidermis controlled by guard cells; it is not a position within the vascular bundle.", 3 to "The root cap protects the root tip. It is not part of a leaf vascular bundle."), 2)
            )
        ),
        JambDeepObjective(
            "Distinguish tropic, tactic, nastic and sleep movements and explain plant responses to light, water, gravity and touch.",
            listOf(
                JambDeepPoint("Tropic movements are directional growth responses",
                    """A tropism is a directional growth response in which the direction of growth depends on the direction of a stimulus. Positive tropism is growth towards the stimulus; negative tropism is growth away from it. Phototropism is response to light, geotropism (gravitropism) to gravity, hydrotropism to water and thigmotropism to touch. Roots commonly show positive gravitropism and positive hydrotropism; shoots commonly show positive phototropism and negative gravitropism.

                    Tropic responses often involve unequal growth on opposite sides of an organ. The curvature may persist because growth changes the organ's structure. The stimulus direction matters: a root growing downwards in response to gravity is positively geotropic, while a shoot growing upwards against gravity is negatively geotropic.""",
                    "A shoot bends towards a one-sided light source: the shoot shows positive phototropism.",
                    "Tropism is directional growth; use positive for towards and negative for away from the stimulus."),
                JambDeepPoint("Tactic movements are directional locomotion",
                    """Taxis is movement of a whole motile cell or organism towards or away from a stimulus. Phototaxis is movement in response to light; chemotaxis is movement in response to chemicals. The organism moves through its environment, rather than a fixed plant organ simply growing in a new direction. Some algae and motile reproductive cells show tactic responses.

                    A positive taxis response moves towards the stimulus; a negative taxis response moves away. This differs from tropism because taxis involves locomotion of the whole organism or cell and does not depend on unequal growth of a plant organ.""",
                    "A motile Chlamydomonas cell swimming towards light shows positive phototaxis.",
                    "Taxis = directional locomotion; tropism = directional growth."),
                JambDeepPoint("Nastic and sleep movements",
                    """A nastic movement is a plant response whose direction is not determined by the direction of the stimulus. It may depend on stimulus intensity or the structure of the organ. Many nastic movements result from changes in turgor pressure in specialised cells and can be reversible. The rapid folding of Mimosa pudica leaflets after touch is thigmonasty or seismonasty. Opening and closing of some flowers in response to light or temperature are photonastic or thermonastic responses.

                    Sleep movements, or nyctinastic movements, are daily changes in the position of leaves or leaflets, often associated with day-night cycles. They are commonly controlled by changes in turgor in a pulvinus at the base of a leaf or leaflet. Sleep movement is a form of nastic movement; it is not the same as a plant being asleep or stopping respiration.""",
                    "Mimosa leaflets fold after touch; some legume leaflets lower at night and rise during the day.",
                    "Nastic direction is independent of stimulus direction; sleep movement is commonly nyctinastic.")
            ),
            listOf("Tropism is directional growth, whereas taxis is directional locomotion.", "Nastic movement direction does not depend on the direction from which the stimulus comes.", "Sleep movement is a form of nastic movement, often linked to daily rhythms."),
            listOf(
                JambDeepCheck("bio-supp-10","A root growing towards a source of water shows",listOf("positive hydrotropism","negative phototropism","positive phototaxis","nyctinasty"),0,"Hydrotropism is a directional growth response to water; growth towards water is positive hydrotropism.", mapOf(1 to "Negative phototropism is growth away from light. The stimulus described is water, so the response is hydrotropism.", 2 to "Phototaxis is movement of a whole motile cell or organism in response to light; it does not describe root growth towards water.", 3 to "Nyctinasty is a daily or sleep movement of plant organs. It is not directional root growth in response to moisture."), 0),
                JambDeepCheck("bio-supp-11","A motile alga swimming towards light demonstrates",listOf("phototropism","positive phototaxis","thigmonasty","geotropism"),1,"Phototaxis is locomotion in response to light; movement towards it is positive.", mapOf(0 to "Phototropism is directional growth of a plant organ. A motile alga swims as a whole cell, so its directional movement is taxis.", 2 to "Thigmonasty is a non-directional plant movement response to touch; the stimulus here is light and the alga moves towards it.", 3 to "Geotropism is a growth response to gravity. It does not describe a motile alga swimming towards light."), 1),
                JambDeepCheck("bio-supp-12","The folding of Mimosa leaflets after touch is an example of",listOf("positive phototropism","thigmonasty","negative hydrotropism","geotaxis"),1,"Mimosa responds to touch with a nastic movement whose direction is not set by the direction of the stimulus.", mapOf(0 to "Phototropism is directional growth in response to light. Mimosa leaflets fold in response to touch.", 2 to "Hydrotropism is directional growth in response to water; it does not explain a touch-induced folding response.", 3 to "Geotaxis is movement in response to gravity. Mimosa leaflet folding is a nastic response to touch."), 2)
            )
        ),
        JambDeepObjective(
            "Identify root and shoot growth regions and explain the role of auxins in tropic responses.",
            listOf(
                JambDeepPoint("Where roots and shoots grow",
                    """Primary length growth occurs near the tips of roots and shoots. The apical meristem contains actively dividing cells. Behind it, newly formed cells elongate in the zone of elongation; farther from the tip, cells differentiate and specialise in the zone of maturation. In roots, the root cap protects the delicate apical meristem as the root pushes through soil. Root hairs develop in the maturation region and increase the surface area for absorption.

                    In shoots, the shoot apical meristem produces new leaves, nodes and internodes. Intercalary meristems at the bases of leaves or internodes in some plants, especially grasses, allow regrowth after grazing or cutting. Lateral meristems such as vascular cambium contribute to increase in thickness rather than primary length.""",
                    "Grass can regrow after mowing because intercalary meristems remain near the base of leaves and internodes.",
                    "Apical meristems drive primary length growth; lateral meristems drive secondary thickening; elongation occurs behind the root tip."),
                JambDeepPoint("Auxin distribution and phototropism",
                    """Auxins are plant growth regulators, with indole-3-acetic acid (IAA) being a major natural auxin. They are produced in growing shoot tips and young tissues and are transported to other regions. In a shoot receiving light from one side, auxin becomes distributed unevenly, accumulating more on the shaded side. In shoots, a higher auxin concentration generally stimulates cell elongation, so the shaded side grows faster and the shoot bends towards the light.

                    The classic school-level explanation is that light causes auxin to move to the shaded side. Modern plant physiology describes more complex light perception and directional auxin transport, but the uneven growth model explains the bending tested at this level. Do not assume auxin has the same growth effect in every organ: roots are generally more sensitive to auxin, and high concentrations can inhibit root elongation.""",
                    "A shoot illuminated from the left grows more on its shaded right side and curves left towards the light.",
                    "In shoots, auxin promotes elongation on the shaded side, producing positive phototropism."),
                JambDeepPoint("Gravitropism, hydrotropism and touch responses",
                    """Gravity is sensed in specialised cells, including statocytes containing dense starch-rich amyloplasts that settle in response to gravity. This helps redirect auxin transport. In shoots, greater auxin on the lower side promotes elongation, causing the shoot to curve upwards. In roots, greater auxin on the lower side inhibits elongation relative to the upper side, so the root curves downwards. The opposite growth effects in roots and shoots are a common examination point.

                    Hydrotropism allows roots to grow towards regions with greater water availability. Thigmotropism is a directional growth response to contact; tendrils of climbing plants coil around supports after touching them. Distinguish this from rapid thigmonastic movement such as Mimosa leaflet folding: one is growth direction determined by contact, the other is a nastic response.""",
                    "A tendril coils around a stake through thigmotropic growth; a root curves downwards through positive gravitropism.",
                    "Auxin promotes elongation in shoots but can inhibit elongation in roots at concentrations that promote shoot growth.")
            ),
            listOf("Cell division occurs in meristems; elongation occurs behind the root tip.", "Auxin promotes shoot elongation but may inhibit root elongation at comparable concentrations.", "A tendril coiling around a support is thigmotropism; Mimosa folding is thigmonasty."),
            listOf(
                JambDeepCheck("bio-supp-13","The zone chiefly responsible for cell division near a root tip is the",listOf("root hair zone","apical meristem","mature xylem","root cap only"),1,"The apical meristem contains actively dividing cells; the root cap protects it.", mapOf(0 to "The root-hair zone is mainly involved in absorption and differentiation; the actively dividing cells are nearer the root tip.", 2 to "Mature xylem is differentiated conducting tissue and does not form the main cell-division region.", 3 to "The root cap protects the meristem and helps the root move through soil; cell division occurs in the apical meristem behind it."), 0),
                JambDeepCheck("bio-supp-14","In a shoot exposed to one-sided light, auxin accumulation on the shaded side usually causes",listOf("less elongation on the shaded side","greater elongation on the shaded side","immediate cell death","the root cap to form"),1,"Auxin promotes elongation in shoots, so the shaded side grows faster and the shoot bends towards light.", mapOf(0 to "In shoots, auxin generally promotes cell elongation. Greater auxin on the shaded side therefore causes more, not less, elongation.", 2 to "Phototropism is produced by unequal growth on the two sides of the shoot; auxin redistribution does not normally cause immediate cell death.", 3 to "A root cap is a root structure and is not formed by the shaded side of a shoot during phototropism."), 1),
                JambDeepCheck("bio-supp-15","A key difference between root and shoot gravitropism is that",listOf("auxin has no effect in roots","lower-side auxin promotes elongation equally in both","lower-side auxin inhibits root elongation but promotes shoot elongation","roots do not respond to gravity"),2,"Roots are more sensitive to auxin; higher auxin on the lower side inhibits elongation, while in shoots it promotes elongation.", mapOf(0 to "Roots do respond to auxin and are generally more sensitive to it than shoots; auxin can inhibit root-cell elongation at higher concentrations.", 1 to "Roots and shoots do not respond equally to the same auxin concentration. Higher auxin on the lower side inhibits root elongation but promotes shoot elongation.", 3 to "Roots respond to gravity by differential growth. Their response depends partly on auxin redistribution and the greater sensitivity of root tissues."), 2)
            )
        ),
        JambDeepObjective(
            "Relate the locations and properties of chitin, cartilage and bone to their supporting functions.",
            listOf(
                JambDeepPoint("Chitin and the arthropod exoskeleton",
                    """Chitin is a tough nitrogen-containing polysaccharide found in the exoskeleton of arthropods, including insects, spiders and crustaceans. The exoskeleton provides an external framework, protects soft tissues, reduces water loss in terrestrial insects and provides sites for muscle attachment. In crustaceans, the cuticle may be strengthened with calcium salts. The exoskeleton is non-living and cannot expand continuously, so arthropods must moult (ecdysis) to grow.

                    The new cuticle is initially soft and expands before hardening. During this vulnerable period, the animal may be more exposed to predators and water loss. Chitin is not the same as cellulose: both are structural polysaccharides, but chitin contains nitrogen and is characteristic of arthropods and fungal cell walls.""",
                    "A grasshopper's chitinous cuticle protects the body and provides attachment for muscles; growth requires moulting.",
                    "Chitin is in the arthropod exoskeleton; moulting permits growth because the rigid cuticle cannot expand continuously."),
                JambDeepPoint("Cartilage: flexible support and smooth joint surfaces",
                    """Cartilage is a firm but flexible connective tissue. Chondrocytes lie in spaces called lacunae within an extracellular matrix rich in collagen and proteoglycans. Cartilage has no blood vessels, so nutrients diffuse through the matrix. It occurs at the ends of bones in synovial joints, in the nose, external ear, tracheal rings, larynx, intervertebral discs and parts of the respiratory system.

                    Articular cartilage reduces friction and distributes compressive forces at movable joints. Cartilage in the trachea helps keep the airway open while allowing flexibility. Intervertebral discs contain fibrocartilage that resists compression and absorbs shock. Cartilage repairs slowly because it is avascular.""",
                    "Hyaline cartilage covers the ends of bones in a synovial joint; rings of cartilage help prevent the trachea from collapsing.",
                    "Cartilage is flexible, avascular and found at joint surfaces, airways, ear, nose and intervertebral discs."),
                JambDeepPoint("Bone: rigid living connective tissue",
                    """Bone is a hard, living connective tissue with cells embedded in a mineralised matrix. Collagen provides tensile strength and flexibility, while calcium phosphate salts, mainly hydroxyapatite, provide hardness and resistance to compression. Osteocytes occupy lacunae; osteoblasts build bone and osteoclasts resorb it. Compact bone is dense and organised into osteons in many mammalian long bones; spongy bone contains trabeculae and spaces that may contain marrow.

                    Bone supports the body, protects organs, provides levers for muscles, stores calcium and phosphate, and contains marrow where blood cells are formed. It is vascular and continually remodelled. Do not describe bone as an inert mineral; it is living tissue that responds to mechanical loading and hormones.""",
                    "The skull protects the brain; the femur supports body weight and acts as a lever during walking.",
                    "Collagen gives bone tensile strength; mineral salts give hardness; marrow supports blood-cell formation.")
            ),
            listOf("Chitin forms an arthropod exoskeleton and growth requires moulting.", "Cartilage is avascular and repairs slowly; articular cartilage reduces friction.", "Bone is living, vascular tissue containing collagen and mineral salts."),
            listOf(
                JambDeepCheck("bio-supp-16","The main structural material in the arthropod exoskeleton is",listOf("cellulose","chitin","keratin","calcium carbonate only"),1,"Chitin is a tough structural polysaccharide in arthropod cuticle.", mapOf(0 to "Cellulose is the principal structural polysaccharide in plant cell walls, not the main material of the arthropod cuticle.", 2 to "Keratin is a structural protein in vertebrate hair, nails and related epidermal structures; arthropod cuticle contains chitin.", 3 to "Calcium carbonate may reinforce the cuticle of some crustaceans, but chitin is the main structural polysaccharide; the exoskeleton is not calcium carbonate only."), 0),
                JambDeepCheck("bio-supp-17","Cartilage at the ends of bones in a synovial joint mainly",listOf("produces red blood cells","reduces friction and absorbs compression","forms the tendon","secretes bile"),1,"Articular cartilage provides a smooth low-friction surface and distributes compressive loads.", mapOf(0 to "Red blood cells are formed in bone marrow. Articular cartilage covers bone ends and reduces friction at the joint.", 2 to "Tendons connect muscle to bone. Articular cartilage covers the ends of bones in a synovial joint.", 3 to "Bile is produced by the liver. Cartilage provides a smooth surface and helps distribute compressive forces."), 1),
                JambDeepCheck("bio-supp-18","The hardness of bone is mainly due to",listOf("glycogen","mineral salts such as calcium phosphate","haemoglobin","chitin"),1,"Mineral salts, especially calcium phosphate, mineralise the collagen matrix and make bone hard.", mapOf(0 to "Glycogen is a carbohydrate used for energy storage; it does not mineralise the bone matrix.", 2 to "Haemoglobin is an oxygen-transport protein in red blood cells. Bone hardness is mainly due to mineral salts in its matrix.", 3 to "Chitin is found in arthropod cuticle. Bone hardness comes mainly from mineral salts, especially calcium phosphate, deposited in collagen."), 2)
            )
        ),
        JambDeepObjective(
            "Relate the general layout of the mammalian skeleton to support, locomotion and respiration.",
            listOf(
                JambDeepPoint("Axial and appendicular skeleton",
                    """The mammalian skeleton is commonly divided into the axial and appendicular skeleton. The axial skeleton includes the skull, vertebral column, ribs and sternum. It supports the head and trunk and protects the brain, spinal cord, heart and lungs. The appendicular skeleton includes the pectoral and pelvic girdles and the bones of the forelimbs and hindlimbs. It attaches the limbs to the axial skeleton and supports movement.

                    The pectoral girdle consists mainly of scapulae and clavicles and permits a wide range of upper-limb movement. The pelvic girdle is stronger and transfers the weight of the trunk to the hindlimbs. In humans, the pelvis also supports abdominal and pelvic organs and is adapted to bipedal posture.""",
                    "The vertebral column belongs to the axial skeleton; the humerus and femur belong to the appendicular skeleton.",
                    "Axial skeleton supports and protects the central body; appendicular skeleton supports limb attachment and movement."),
                JambDeepPoint("Vertebral column and rib cage",
                    """The vertebral column is made of vertebrae separated by intervertebral discs. It supports the head and trunk, protects the spinal cord, allows controlled bending and provides attachment for muscles and ribs. The cervical, thoracic, lumbar, sacral and coccygeal regions have different structures and functions. The vertebral canal encloses the spinal cord; openings between adjacent vertebrae allow spinal nerves to pass.

                    The rib cage consists of thoracic vertebrae, ribs, costal cartilages and sternum. It protects the heart and lungs. Ribs articulate with thoracic vertebrae and, directly or indirectly, with the sternum. Their movement during ventilation changes thoracic volume. The first seven pairs are true ribs, the next three pairs are false ribs, and the last two pairs are floating ribs in the typical human arrangement.""",
                    "The thoracic cage protects the lungs and heart while moving during inspiration and expiration.",
                    "The vertebral column protects the spinal cord; the rib cage protects thoracic organs and assists ventilation."),
                JambDeepPoint("Limb bones and locomotion",
                    """Long bones such as the humerus, radius, ulna, femur, tibia and fibula act as levers. Skeletal muscles attach to bones by tendons and contract to pull bones across joints. The arrangement of bones, joints and muscles determines the range and direction of movement. The femur is the major weight-bearing bone of the thigh; the tibia bears much of the load in the lower leg, while the fibula provides muscle attachment and lateral stability.

                    The pectoral girdle allows the upper limb considerable mobility for manipulation. The pelvic girdle sacrifices some mobility for stability and weight transfer. Locomotion depends on coordinated action of muscles, bones, joints, nerves and energy supply; the skeleton alone does not generate movement.""",
                    "At the elbow, biceps contraction flexes the forearm while triceps contraction extends it.",
                    "Bones act as levers, joints are movable connections and skeletal muscles generate pulling force.")
            ),
            listOf("Axial skeleton includes skull, vertebral column and thoracic cage.", "The appendicular skeleton includes girdles and limbs.", "The skeleton provides levers but muscles generate the force for movement."),
            listOf(
                JambDeepCheck("bio-supp-19","Which structure belongs to the axial skeleton?",listOf("Femur","Scapula","Vertebral column","Humerus"),2,"The vertebral column is part of the axial skeleton.", mapOf(0 to "The femur is a lower-limb bone and belongs to the appendicular skeleton.", 1 to "The scapula is part of the pectoral girdle and belongs to the appendicular skeleton.", 3 to "The humerus is an upper-limb bone and belongs to the appendicular skeleton."), 0),
                JambDeepCheck("bio-supp-20","The pelvic girdle is especially important for",listOf("attaching the hindlimbs and transferring body weight","forming the skull","producing digestive enzymes","filtering blood"),0,"The pelvic girdle attaches the hindlimbs and transfers trunk weight to them.", mapOf(1 to "Skull bones protect the brain and support the head; the pelvic girdle instead anchors the hindlimbs and transfers trunk weight.", 2 to "Digestive enzymes are secreted by digestive glands and cells; the pelvic girdle supports and anchors the lower limbs.", 3 to "The kidneys filter blood. The pelvic girdle transfers body weight to the hindlimbs and helps protect pelvic organs."), 1),
                JambDeepCheck("bio-supp-21","During locomotion, bones mainly act as",listOf("digestive glands","levers pulled by contracting muscles","sources of nerve impulses","air sacs"),1,"Muscles pull on bones across joints; bones act as levers.", mapOf(0 to "Digestive glands secrete substances for digestion. During locomotion, bones provide lever arms that muscles pull across joints.", 2 to "Neurons generate and conduct nerve impulses. Contracting muscles generate force, while bones act as levers.", 3 to "Air sacs are respiratory structures in birds. Bones provide support and leverage for movement rather than gas exchange."), 2)
            )
        ),
        JambDeepObjective(
            "Differentiate types of joints using appropriate examples.",
            listOf(
                JambDeepPoint("Fibrous and cartilaginous joints",
                    """A joint is a place where two or more bones or skeletal elements meet. Fibrous joints are held together by dense connective tissue and permit little or no movement. Sutures between skull bones are examples; they protect the brain by forming a strong, relatively immovable case. A gomphosis anchors a tooth in its socket.

                    Cartilaginous joints connect bones by cartilage and allow limited movement or absorb compression. The joints between vertebral bodies contain intervertebral discs of fibrocartilage. The pubic symphysis is another cartilaginous joint. These joints provide strength while allowing small movements or deformation under load.""",
                    "Skull sutures are fibrous and essentially immovable; joints between vertebral bodies are cartilaginous and slightly movable.",
                    "Fibrous joints are strongly bound by connective tissue; cartilaginous joints use cartilage and usually permit limited movement."),
                JambDeepPoint("Synovial joints and their features",
                    """Synovial joints are freely movable joints. The ends of articulating bones are covered with smooth articular cartilage and enclosed by a joint capsule. The synovial membrane lines the capsule and secretes synovial fluid, which lubricates the joint and helps nourish articular cartilage. Ligaments strengthen the capsule and limit excessive movement. Some joints contain menisci or bursae that improve load distribution or reduce friction.

                    Synovial joints include hinge, ball-and-socket, pivot, gliding (plane), saddle and condyloid types. Their shapes determine the movements they allow. Do not confuse synovial fluid with cartilage: fluid lubricates the joint cavity, while cartilage covers the bone ends.""",
                    "The knee is a modified hinge synovial joint; the shoulder is a ball-and-socket synovial joint.",
                    "Synovial joints have a cavity containing fluid, articular cartilage and a capsule."),
                JambDeepPoint("Joint types and movement",
                    """A hinge joint mainly permits flexion and extension in one plane, as at the elbow and interphalangeal joints. A ball-and-socket joint permits movement in several planes, including rotation; examples are shoulder and hip. A pivot joint permits rotation around an axis, as between the atlas and axis in the neck. Gliding joints allow relatively small sliding movements between flat surfaces, as in some wrist and ankle bones. A saddle joint, such as the carpometacarpal joint at the base of the thumb, permits movement in two planes and helps opposition. Condyloid joints, such as the wrist (radiocarpal) joint, allow flexion, extension, abduction and adduction but limited rotation.

                    Joint classification is based on structure and the movements permitted. A joint can allow several movements but still have a characteristic type. The shoulder is more mobile but less stable than the hip because of differences in socket depth and surrounding structures.""",
                    "The shoulder is ball-and-socket; the elbow is hinge; the atlas-axis joint is pivot; the wrist is condyloid.",
                    "Match joint shape with permitted movement and a correct anatomical example.")
            ),
            listOf("Sutures are fibrous joints; intervertebral discs form cartilaginous joints.", "Synovial fluid lubricates; articular cartilage covers bone ends.", "The shoulder and hip are ball-and-socket joints; the elbow is hinge; atlas-axis is pivot."),
            listOf(
                JambDeepCheck("bio-supp-22","The joints between most skull bones are",listOf("hinge joints","fibrous sutures","ball-and-socket joints","pivot joints"),1,"Skull sutures are fibrous joints that permit little or no movement.", mapOf(0 to "Hinge joints mainly permit flexion and extension, as at the elbow. Skull sutures are fibrous joints with little or no movement.", 2 to "Ball-and-socket joints allow movement in several planes, as at the shoulder and hip. Skull sutures bind cranial bones firmly.", 3 to "Pivot joints allow rotation around an axis, as between the atlas and axis. Skull sutures are not pivot joints."), 0),
                JambDeepCheck("bio-supp-23","Which joint allows rotation of the head from side to side?",listOf("Hinge","Pivot","Saddle","Gliding"),1,"The atlanto-axial pivot joint permits rotation of the head.", mapOf(0 to "A hinge joint mainly permits flexion and extension; it does not provide the axial rotation used to turn the head.", 2 to "A saddle joint allows movement in two planes, as at the base of the thumb; it is not the joint responsible for head rotation.", 3 to "Gliding joints permit limited sliding between relatively flat surfaces. The atlas-axis joint is a pivot joint."), 1),
                JambDeepCheck("bio-supp-24","The shoulder joint is classified as",listOf("ball-and-socket","fibrous","hinge","cartilaginous"),0,"The shoulder is a synovial ball-and-socket joint that permits movement in several planes.", mapOf(1 to "Fibrous joints bind bones with dense connective tissue and allow little movement. The shoulder is a freely movable synovial joint.", 2 to "A hinge joint mainly permits flexion and extension. The shoulder is ball-and-socket and moves in several planes.", 3 to "Cartilaginous joints unite bones through cartilage and usually permit limited movement. The shoulder has a synovial cavity and capsule."), 2)
            )
        ),
        JambDeepObjective(
            "Apply the protective, supportive, locomotive and respiratory functions of the skeleton to animal wellbeing.",
            listOf(
                JambDeepPoint("Protection and support",
                    """The skull protects the brain and major sense organs. The vertebral column encloses and protects the spinal cord. The rib cage protects the heart and lungs, while the pelvic girdle helps protect pelvic organs. The skeleton also supports soft tissues, maintains posture and provides a framework to which muscles and ligaments attach. Bone marrow within certain bones forms blood cells, while bone stores calcium and phosphate that are needed for normal body function.

                    Protection is achieved by placing vulnerable organs within strong bony structures. The design must balance strength with movement: ribs protect the thoracic organs but are flexible enough to move during breathing. Vertebrae protect the spinal cord while allowing the trunk to bend and rotate within limits.""",
                    "A fractured rib can compromise protection of thoracic organs and make breathing painful.",
                    "Name the protected organ and the skeletal part that surrounds or supports it."),
                JambDeepPoint("Locomotion and leverage",
                    """Skeletal muscles attach to bones through tendons. When a muscle contracts, it pulls on a bone and produces movement around a joint. Antagonistic muscle pairs are needed because muscles can pull but cannot actively push: at the elbow, biceps flexes the forearm while triceps extends it. Joint shape determines the possible range of movement, while ligaments and muscles stabilise the joint.

                    The skeleton also provides attachment for muscles and acts as a system of levers. A first-class lever has the fulcrum between effort and load, a second-class lever has the load between fulcrum and effort, and a third-class lever has the effort between fulcrum and load. Many limb movements are third-class levers, favouring speed and range rather than force multiplication.""",
                    "During elbow flexion, the biceps contracts and the triceps relaxes; during extension, the roles reverse.",
                    "Muscles pull on bones; antagonistic pairs produce opposite movements around joints."),
                JambDeepPoint("Respiration and animal wellbeing",
                    """The rib cage contributes to ventilation by moving with the intercostal muscles. During inspiration, external intercostal muscles contract, lifting the ribs and sternum; the diaphragm contracts and flattens. Thoracic volume increases, pressure falls and air enters the lungs. During quiet expiration, the muscles relax and elastic recoil reduces thoracic volume, pushing air out. The skeletal framework therefore participates in respiratory movement while protecting the lungs.

                    The skeleton supports overall wellbeing through posture, movement, organ protection, mineral storage and blood-cell formation. Injury or disease affecting bones, joints or muscles can reduce mobility, impair ventilation or expose organs to damage. Exercise, adequate nutrition and safe movement help maintain musculoskeletal health.""",
                    "Paralysis of intercostal muscles can impair chest-wall movement and reduce the effectiveness of ventilation.",
                    "Ribs and sternum move during ventilation; the diaphragm is skeletal muscle, not a bone.")
            ),
            listOf("The rib cage both protects the heart and lungs and participates in ventilation.", "The skeleton does not move itself; muscles contract and pull on bones.", "Bone marrow forms blood cells; bone stores minerals."),
            listOf(
                JambDeepCheck("bio-supp-25","The vertebral column protects the",listOf("heart","spinal cord","liver","stomach"),1,"The vertebral canal encloses the spinal cord and protects it from injury.", mapOf(0 to "The heart lies in the thoracic cavity and is protected mainly by the rib cage, not by the vertebral column.", 2 to "The liver lies mainly in the abdominal cavity. The vertebral canal encloses the spinal cord.", 3 to "The stomach is an abdominal digestive organ. The vertebral column protects the spinal cord within its vertebral canal."), 0),
                JambDeepCheck("bio-supp-26","Which pair of muscles produces opposite movements at the elbow?",listOf("Biceps and triceps","Diaphragm and deltoid","Masseter and temporalis","Quadriceps and hamstrings"),0,"Biceps flexes the elbow while triceps extends it; they act as an antagonistic pair.", mapOf(1 to "The diaphragm and deltoid have different functions and do not form the antagonistic pair that flexes and extends the elbow.", 2 to "The masseter and temporalis act on the jaw during chewing; they do not move the forearm at the elbow.", 3 to "Quadriceps and hamstrings act mainly around the knee, producing extension and flexion there; they do not form the antagonistic pair that moves the forearm at the elbow."), 1),
                JambDeepCheck("bio-supp-27","During inspiration, the rib cage",listOf("moves down and in as thoracic volume falls","moves up and out as thoracic volume increases","remains fixed","closes the trachea"),1,"External intercostal contraction lifts the ribs up and out, increasing thoracic volume.", mapOf(0 to "During inspiration, external intercostal muscles lift the ribs up and out. Down-and-in movement is associated with expiration.", 2 to "The rib cage is not fixed during breathing; its movement helps increase thoracic volume during inspiration.", 3 to "The trachea remains open during normal inspiration. Its cartilage supports the airway rather than closing it when the ribs move."), 2)
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-support") objectives else emptyList()
}

internal data class PlantTropismDayReading(
    val day: Int,
    val replicateAnglesDegrees: List<Int>
) {
    init {
        require(day >= 0)
        require(replicateAnglesDegrees.isNotEmpty())
        require(replicateAnglesDegrees.all { it in 0..90 })
    }

    val meanAngleDegrees: Double
        get() = replicateAnglesDegrees.average()
}

internal data class PlantTropismTreatment(
    val id: String,
    val label: String,
    val description: String,
    val readings: List<PlantTropismDayReading>
)

internal object PlantTropismSimulation {
    val treatments = listOf(
        PlantTropismTreatment(
            "one-sided", "Light from one side",
            "A fixed light source illuminates each seedling from the same side.",
            listOf(
                PlantTropismDayReading(0, listOf(0, 0, 0)),
                PlantTropismDayReading(2, listOf(10, 11, 12)),
                PlantTropismDayReading(4, listOf(24, 25, 27)),
                PlantTropismDayReading(6, listOf(39, 40, 42))
            )
        ),
        PlantTropismTreatment(
            "uniform", "Uniform light",
            "Diffuse light reaches the seedlings from several directions, so there is no strong directional light source.",
            listOf(
                PlantTropismDayReading(0, listOf(0, 0, 0)),
                PlantTropismDayReading(2, listOf(0, 1, 0)),
                PlantTropismDayReading(4, listOf(1, 1, 2)),
                PlantTropismDayReading(6, listOf(1, 2, 1))
            )
        ),
        PlantTropismTreatment(
            "dark", "Dark control",
            "Seedlings are kept without directional light. They may elongate, but they have no light direction towards which to bend.",
            listOf(
                PlantTropismDayReading(0, listOf(0, 0, 0)),
                PlantTropismDayReading(2, listOf(0, 0, 0)),
                PlantTropismDayReading(4, listOf(0, 0, 1)),
                PlantTropismDayReading(6, listOf(0, 0, 1))
            )
        )
    )

    fun meanAngleDegrees(replicateAngles: List<Int>): Double {
        require(replicateAngles.isNotEmpty()) { "At least one replicate reading is required." }
        require(replicateAngles.all { it in 0..90 }) { "Curvature angles must be between 0 and 90 degrees." }
        return replicateAngles.average()
    }
}

@Composable
internal fun PlantSupportTropismInvestigation() {
    val treatments = PlantTropismSimulation.treatments
    var prediction by remember { mutableStateOf("one-sided") }
    var predictionRecorded by remember { mutableStateOf(false) }
    var resultsRevealed by remember { mutableStateOf(false) }
    var selectedTreatmentId by remember { mutableStateOf("one-sided") }
    val selectedTreatment = treatments.first { it.id == selectedTreatmentId }
    val predictedTreatment = treatments.first { it.id == prediction }
    val strongestTreatment = treatments.maxByOrNull { it.readings.last().meanAngleDegrees }!!

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("PLANT RESPONSE VIRTUAL INVESTIGATION", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Does the direction of light affect shoot curvature?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Aim: compare shoot curvature in seedlings exposed to one-sided light, uniform light and darkness. The investigation uses three simulated replicates per treatment at four observation days.")
            Text("Apparatus and materials", fontWeight = FontWeight.SemiBold)
            Text("Comparable bean seedlings, identical pots, ruler, protractor, labels, water, a diffuse-light area, a dark ventilated enclosure and a cool fixed LED light source.")
            Text("Safety and care", fontWeight = FontWeight.SemiBold)
            Text("Keep water away from electrical connections. Use a cool lamp, provide ventilation and do not allow seedlings to dry out. Handle seedlings gently; do not expose them to excessive heat.")
            Text("Variables", fontWeight = FontWeight.SemiBold)
            Text("Independent variable: direction/distribution of light. Dependent variable: angle of shoot curvature from the original vertical position. Controls: plant species and age, starting height, pot size, water supply, temperature, observation time and measurement method.")
            Text("Method", fontWeight = FontWeight.SemiBold)
            Text("1. Select seedlings of the same species and similar age and height. 2. Place three seedlings in each treatment group. 3. Give one group light from a fixed side, one group diffuse light from several directions and one group darkness. 4. Keep water, temperature, pot size and duration as similar as possible. 5. Measure each shoot's angle from its starting vertical position on days 0, 2, 4 and 6. 6. Calculate the mean angle for each group and compare the trends.")
            Text("Prediction", fontWeight = FontWeight.SemiBold)
            Text("Which treatment do you predict will produce the greatest directional shoot curvature by day 6?")
            treatments.forEach { treatment ->
                FilterChip(
                    selected = prediction == treatment.id,
                    onClick = {
                        prediction = treatment.id
                        predictionRecorded = false
                        resultsRevealed = false
                    },
                    label = { Text(treatment.label) }
                )
            }
            Button(
                onClick = { predictionRecorded = true },
                enabled = !predictionRecorded,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Record prediction") }
            if (predictionRecorded) {
                Text("Prediction recorded: ${predictedTreatment.label}. Run the model to compare your prediction with the simulated observations.", style = MaterialTheme.typography.bodySmall)
                Button(
                    onClick = { resultsRevealed = true },
                    enabled = !resultsRevealed,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Run simulated investigation") }
            }
            if (resultsRevealed) {
                HorizontalDivider()
                Text("Simulated observations", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("These values are generated teaching data, not measurements from real seedlings. Angles are measured from the original vertical direction.")
                Text("Select a treatment to inspect its replicate readings.")
                treatments.forEach { treatment ->
                    FilterChip(
                        selected = selectedTreatmentId == treatment.id,
                        onClick = { selectedTreatmentId = treatment.id },
                        label = { Text(treatment.label) }
                    )
                }
                Text(selectedTreatment.description, style = MaterialTheme.typography.bodySmall)
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Day", modifier = Modifier.weight(0.7f), fontWeight = FontWeight.Bold)
                        Text("R1", modifier = Modifier.weight(0.55f), fontWeight = FontWeight.Bold)
                        Text("R2", modifier = Modifier.weight(0.55f), fontWeight = FontWeight.Bold)
                        Text("R3", modifier = Modifier.weight(0.55f), fontWeight = FontWeight.Bold)
                        Text("Mean", modifier = Modifier.weight(0.8f), fontWeight = FontWeight.Bold)
                    }
                    HorizontalDivider()
                    selectedTreatment.readings.forEach { reading ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(reading.day.toString(), modifier = Modifier.weight(0.7f))
                            Text(reading.replicateAnglesDegrees[0].toString(), modifier = Modifier.weight(0.55f))
                            Text(reading.replicateAnglesDegrees[1].toString(), modifier = Modifier.weight(0.55f))
                            Text(reading.replicateAnglesDegrees[2].toString(), modifier = Modifier.weight(0.55f))
                            Text(String.format(java.util.Locale.US, "%.1f°", reading.meanAngleDegrees), modifier = Modifier.weight(0.8f))
                        }
                    }
                }
                PlantTropismComparisonGraph(treatments)
                Text(
                    if (prediction == strongestTreatment.id) {
                        "Your prediction matches the simulated pattern. One-sided light produced the greatest mean directional curvature by day 6."
                    } else {
                        "The simulated pattern differs from your prediction. One-sided light produced the greatest mean directional curvature by day 6."
                    },
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text("Interpretation: shoots exposed to one-sided light bend towards the source. In shoots, auxin redistribution promotes greater cell elongation on the shaded side, producing unequal growth. Uniform light provides no strong directional cue; darkness provides no light direction. The angle is observed in the model; auxin redistribution is the physiological explanation, not a quantity measured by this dataset.")
                Text("Evaluation: real seedlings vary. Repeat the investigation with more plants, measure from the same reference line, use a protractor consistently, prevent the lamp from heating one group and record actual environmental conditions. A dark control can show growth without directional light, but it does not test every effect of light on growth.")
                Text("Graph axes: observation day (0, 2, 4 and 6) against mean shoot-curvature angle (0–50°).", style = MaterialTheme.typography.bodySmall)
                OutlinedButton(onClick = {
                    predictionRecorded = false
                    resultsRevealed = false
                    selectedTreatmentId = "one-sided"
                }, modifier = Modifier.fillMaxWidth()) { Text("Reset investigation") }
            }
        }
    }
    BiologyExternalLabLinks(
        heading = "OPTIONAL EXTERNAL PLANT AND SKELETON RESOURCES",
        resources = listOf(
            BiologyLabResource("Visualize Biology: Plant Tropisms", "Free browser simulation of phototropism, gravitropism and auxin distribution, with practical activities and quiz.", "https://visualizebiology.com/tools/plant-tropisms/"),
            BiologyLabResource("AZRS: Phototropism and Gravitropism Lab", "Move the light and rotate a seedling to predict shoot and root growth; free and designed for phones.", "https://tools.quickyla.com/quickfix/simulations/tropism-lab/"),
            BiologyLabResource("ScienceQuest: 3D Skeleton Explorer", "Explore and identify the 203 bones in an interactive browser-based model; no sign-in, about 8.1 MB on first load.", "https://sciencequest.in/tools/full-skeleton-explorer/")
        )
    )
}

@Composable
private fun PlantTropismComparisonGraph(treatments: List<PlantTropismTreatment>) {
    val colors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.secondary
    )
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurface
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("Mean curvature over time", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Canvas(Modifier.fillMaxWidth().height(180.dp)) {
            val left = 14.dp.toPx()
            val right = size.width - 8.dp.toPx()
            val top = 8.dp.toPx()
            val bottom = size.height - 10.dp.toPx()
            val plotWidth = right - left
            val plotHeight = bottom - top
            for (tick in 0..5) {
                val y = bottom - (tick / 5f) * plotHeight
                drawLine(gridColor, Offset(left, y), Offset(right, y), strokeWidth = 1.dp.toPx())
            }
            drawLine(axisColor, Offset(left, top), Offset(left, bottom), strokeWidth = 1.5.dp.toPx())
            drawLine(axisColor, Offset(left, bottom), Offset(right, bottom), strokeWidth = 1.5.dp.toPx())
            treatments.forEachIndexed { index, treatment ->
                val path = Path()
                treatment.readings.forEachIndexed { pointIndex, reading ->
                    val x = left + (pointIndex.toFloat() / (treatment.readings.lastIndex.coerceAtLeast(1))) * plotWidth
                    val y = bottom - (reading.meanAngleDegrees.toFloat() / 50f).coerceIn(0f, 1f) * plotHeight
                    if (pointIndex == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                drawPath(path, colors[index % colors.size], style = Stroke(width = 3.dp.toPx()))
                treatment.readings.forEachIndexed { pointIndex, reading ->
                    val x = left + (pointIndex.toFloat() / (treatment.readings.lastIndex.coerceAtLeast(1))) * plotWidth
                    val y = bottom - (reading.meanAngleDegrees.toFloat() / 50f).coerceIn(0f, 1f) * plotHeight
                    drawCircle(colors[index % colors.size], radius = 4.dp.toPx(), center = Offset(x, y))
                }
            }
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Day 0", style = MaterialTheme.typography.labelSmall)
            Text("Day 2", style = MaterialTheme.typography.labelSmall)
            Text("Day 4", style = MaterialTheme.typography.labelSmall)
            Text("Day 6", style = MaterialTheme.typography.labelSmall)
        }
        treatments.forEachIndexed { index, treatment ->
            Text("${index + 1}. ${treatment.label}", color = colors[index % colors.size], style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
internal fun SkeletonJointMovementLab() {
    var joint by remember { mutableStateOf("Elbow") }
    val details = when (joint) {
        "Elbow" -> "Hinge joint: mainly flexion and extension. Biceps contracts to flex the forearm; triceps contracts to extend it."
        "Shoulder" -> "Ball-and-socket joint: movement in several planes, including flexion, extension, abduction, adduction and rotation. It has a wide range but depends on muscles and ligaments for stability."
        "Neck (atlas-axis)" -> "Pivot joint: the atlas rotates around the dens of the axis, allowing the head to turn from side to side."
        "Wrist" -> "Condyloid joint: flexion, extension, abduction and adduction are possible, but axial rotation is limited."
        else -> "Hip: ball-and-socket joint. Its deep socket and strong ligaments provide stability for weight-bearing while allowing movement in several planes."
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("SKELETAL MOVEMENT LAB", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text("Identify the joint and its movement", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            listOf("Elbow", "Shoulder", "Neck (atlas-axis)", "Wrist", "Hip").forEach { option ->
                FilterChip(selected = joint == option, onClick = { joint = option }, label = { Text(option) })
            }
            Text(details)
            Text("Think like an examiner: state the joint type, name one movement it permits and identify the bones or anatomical region involved.", style = MaterialTheme.typography.bodySmall)
        }
    }
}
