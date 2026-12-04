# JAMB UTME Biology — topic and statement crosswalk

**Primary source:** [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf)  
**Source checked:** 25 November 2026  
**Repository map:** `BiologyCurriculum.units` and `LearningCatalog`.

The official PDF organises Biology into Variety of Organisms, Form and Functions, Ecology, Heredity and Variations, and Evolution. The repository has 24 mapped learning units. The map is checked for unit-to-lesson linkage by `BiologyLearningCatalogTest`; this crosswalk records the main syllabus statements that must be evidenced within each lesson. It is not independent academic sign-off.

| Official syllabus area | Required content statements to evidence | Lesson ID |
|---|---|---|
| A1. Living organisms | Characteristics of life; plant/animal cell structures and functions; levels of organisation from cell through tissue, organ and system to organism; unicellular examples. | `bio-cell` (unit `bio-living`; 5 objectives, 17 teaching points and 19 concept checks) |
| A2. Diversity/evolution among organisms | Monera, Protista, Fungi, Plantae and Animalia; major plant divisions; invertebrate and vertebrate groups; external features, life histories, increasing structural complexity and transition from aquatic to terrestrial life. | `bio-classification` (10 objectives; 30 concept checks; all 90 incorrect-option explanations present and checked by unit test) |
| A3. Adaptations | Structural, functional and behavioural adaptations; adaptive colouration; social behaviour/castes; hibernation and aestivation; feeding, defence, mate attraction, temperature regulation and water conservation. | `bio-adaptation` (5 objectives; 10 teaching points; 16 concept checks; all 48 incorrect-option explanations present; every check linked to a teaching point) |
| B1. Internal structure | Root, stem and leaf transverse sections; supporting tissues and their distribution; mammalian internal organs and their positions/functions. | `bio-plant-anatomy` (5 objectives, 10 teaching points, 15 concept checks; automated feedback/link assertions) |
| B2. Nutrition | Autotrophic/heterotrophic, photosynthetic/chemosynthetic and feeding modes; photosynthesis and conditions; plant mineral requirements/deficiency; food classes, balanced diet and deficiency diseases; food tests; teeth/dental formulae; alimentary canal, digestion, absorption, assimilation and digestive enzymes. | `bio-nutrition` (6 objectives, 12 teaching points, 18 concept checks; automated feedback/link assertions) |
| B3. Transport | Need for transport; materials and media; mammalian circulation and named vessels; plant xylem/phloem; blood and lymph; diffusion, osmosis, plasmolysis, turgidity, transpiration pull, root pressure, active transport and open circulation. | `bio-transport` (7 objectives, 14 teaching points, 21 concept checks; automated feedback/link assertions) |
| B4. Respiration | Respiratory organs/surfaces and gas exchange in organisms; stomatal/lenticel exchange; aerobic and anaerobic respiration; glycolysis/Krebs cycle at the required simplified level; ATP, fermentation, yeast and experimental evidence. | `bio-respiration` (6 objectives, 12 teaching points, 18 concept checks; automated feedback/link assertions) |
| B5. Excretion | Excretory structures in organisms (contractile vacuole, flame cell, nephridium, Malpighian tubule, kidney, stoma/lenticel); kidney, lung and skin functions; osmoregulation; plant excretory products and their economic importance. | `bio-excretion` (5 objectives, 15 teaching points, 15 concept checks; CI-verified feedback and teaching-point links) |
| B6. Support and movement | Need for support/movement; plant supporting tissues; tropic, tactic, nastic and sleep movements; skeleton types and functions; chitin, cartilage, bone and joints; support, protection, locomotion and respiratory functions. | `bio-support` (9 objectives, 27 teaching points, 27 concept checks; CI-verified feedback and teaching-point links) |
| B7. Reproduction | Asexual reproduction (fission, budding); natural/artificial vegetative propagation and agricultural methods; flower structure, pollination, fertilisation, placentation and fruits; mammalian reproductive organs, gametes, development, maternal health, birth control and assisted reproduction. | `bio-reproduction` (8 objectives, 25 teaching points, 25 concept checks; CI-verified feedback and point coverage) |
| B8. Growth | Definition of growth; conditions for seed germination; germination stages and epigeal/hypogeal germination; relationship between germination and plant growth; cell cycle, mitosis and meiosis as relevant to growth and reproduction. | `bio-growth` (7 objectives, 21 teaching points, 31 concept checks; CI run `47367015426` passed tests, debug APK build and artifact upload; distractor feedback still requires academic review) |
| B9. Coordination and control | Central/peripheral nervous systems, impulse transmission, reflex and voluntary/conditioned actions; sense organs and defects; endocrine glands/hormones; plant hormones; temperature and water/salt homeostasis. | `bio-coordination` |
| C1. Factors affecting distribution | Abiotic and biotic factors; temperature, rainfall, humidity, wind, altitude, salinity, turbidity, pH and soil conditions; measurement equipment and human effects. | `bio-ecology-factors` |
| C2. Symbiotic interactions and ecosystem processes | Symbiosis, parasitism, saprophytism, commensalism, mutualism, amensalism, competition, predation and cooperation; food chains/webs, trophic levels, energy flow and carbon, water and nitrogen cycles. | `bio-interactions` |
| C3. Natural habitats | Aquatic, terrestrial and arboreal habitats; organisms and adaptations associated with ponds, streams, lakes, seashores, mangroves, farmland, savanna and tree-top/burrow habitats. | `bio-habitats` |
| C4. Local Nigerian biomes | Tropical rainforest; southern/northern Guinea savanna; Sudan savanna; desert; montane forests and grasslands, including Nigerian locations and distinguishing characteristics. | `bio-biomes` |
| C5. Ecology of populations | Population density and overcrowding; competition and niche differentiation; intra-/inter-specific competition; biotic/abiotic population factors; succession from primary/secondary stages to climax. | `bio-populations` |
| C6. Soil | Sandy/loamy/clayey soil; structure, porosity, capillarity, humus, organisms, air and water; soil fertility loss/renewal; erosion, leaching, compaction and conservation practices. | `bio-soil` |
| C7. Humans and environment | Endemic/transmissible diseases, causative agents/vectors, transmission, symptoms, prevention and vaccination; pollution and control; sanitation/sewage; conservation of natural resources; national parks and game reserves. | `bio-environment` |
| D1. Variation in populations | Continuous/discontinuous, morphological and physiological variation; height, weight, colour, fingerprints, tongue rolling, PTC tasting and blood groups; frequency distributions; applications to transfusion, paternity and identification. | `bio-variation` |
| D2. Heredity | Heritable/non-heritable traits; chromosomes and DNA; transmission of characters; segregation during meiosis and recombination at fertilisation; probability, sex determination and sex-linked traits; cross-breeding and breeding practice; sickle-cell and Rhesus context. | `bio-heredity` |
| D3. Biotechnology | JAMB core: define biotechnology and identify applications in agriculture, medicine, pharmaceuticals and food. WAEC extension: microorganisms in cheese, yoghurt, kenkey, bread, butter, alcoholic drinks and organic acids; pharmaceutical, tanning and mining uses; biological fuel generation (biogas, bioethanol and photobiological hydrogen) is tracked as a separate WAEC extension. GMO, gene therapy, biosafety and recombinant-DNA medical products remain linked to D2 Heredity rather than being silently substituted for the D3 biotechnology objectives. | `bio-biotechnology` |
| E1. Theories of evolution | JAMB content headings: Lamarck's theory, Darwin's theory and “organic theory”. The stated objective defines organic evolution as the sum total of adaptive changes accumulated over a long period, producing diversity in forms, structures and functions. Teach the broad concept, Lamarck's historical use/disuse and acquired-character proposal, Darwin's natural selection, and modern genetic explanation without inventing a separate mechanism for the ambiguous “organic theory” label. | `bio-evolution-theory` |
| E2. Evidence of evolution | Fossil records; comparative anatomy, physiology and embryology; evolutionary trends in plants and animals; genetic evidence and mutation in modern evolutionary explanations. | `bio-evolution-evidence` |

## Verified lesson implementation snapshot — 4 December 2026

The following figures describe the current deep-content implementation on the course-development branch. They are implementation evidence, not a claim that the complete syllabus area has been signed off:

- **A1 Living organisms/cell biology:** 5 objectives, 17 teaching points and 19 concept checks. Automated tests require four options, correct-answer feedback, three separate incorrect-option explanations per check, valid teaching-point links and coverage of every teaching point. Tests also assert explicit teaching of cell theory and prokaryotic organisation.
- **A2 Diversity/classification:** 10 objectives and 30 concept checks. Automated tests require four options per check, a correct-answer explanation, a separate explanation for each of the three incorrect options, and a valid teaching-point link. The tests also require every teaching point to be assessed.
- **A3 Adaptations:** 5 objectives, 10 teaching points and 16 concept checks. Automated tests enforce the same answer-feedback and teaching-point-link requirements. The unit includes a four-scenario interactive adaptation lab.
- **B1 Internal structure:** 5 objectives, 10 teaching points and 15 concept checks. Automated tests require separate feedback for each incorrect option, valid teaching-point links and assessment coverage of every teaching point.
- **B2 Nutrition:** 6 objectives, 12 teaching points and 18 concept checks. Automated tests enforce the same answer-feedback and teaching-point-link requirements.
- **B3 Transport:** 7 objectives, 14 teaching points and 21 concept checks. Automated tests enforce the same answer-feedback and teaching-point-link requirements.
- **B4 Respiration:** 6 objectives, 12 teaching points and 18 concept checks. Automated tests enforce the same answer-feedback and teaching-point-link requirements.
- **B5 Excretion:** 5 objectives, 15 teaching points and 15 concept checks. Automated tests require separate feedback for every incorrect option, valid teaching-point links and assessment coverage of each teaching point. CI run `47287181591` passed unit tests, debug APK build and artifact upload.
- **B6 Support and movement:** 9 objectives, 27 teaching points and 27 concept checks. Automated tests require separate feedback for every incorrect option, valid teaching-point links and assessment coverage of each teaching point. CI run `47319930056` passed unit tests, debug APK build and artifact upload.
- **B7 Reproduction:** 8 objectives, 25 teaching points and 25 concept checks. A previously unassessed IVF/birth-control teaching point now has its own concept check. Automated tests require separate feedback for every incorrect option, valid teaching-point links and assessment coverage of every teaching point. CI run `47320798836` passed unit tests, debug APK build and artifact upload.
- **Verification boundary:** CI confirms these structural/content assertions and compiles the Android app. It does not establish that every official syllabus statement has been taught to sufficient depth, that WAEC requirements are fully covered, or that the lessons have been validated on a physical device.

## Critical audit findings to preserve

- The official Biology syllabus includes many named examples and practical skills. A general paragraph on a topic is not enough; the listed organisms, structures, processes and applications must be taught and assessed.
- Ecology includes named Nigerian biomes, endemic diseases, sanitation, conservation organisations and Nigerian national parks/game reserves. These must not be omitted from a generic ecology overview.
- Variation includes actual measurement and frequency-distribution graph work, plus blood groups, fingerprints and physiological variation.
- Heredity includes meiosis/segregation, recombination, probability, sex determination, sex linkage and cross-breeding, not only a Punnett square.
- Biotechnology and evolution evidence are distinct examinable areas and must retain separate learning outcomes and assessments.
- A unit-to-lesson link test proves navigation coverage only. It does not prove that every official statement is taught, assessed, mastered or reviewed.

## Release decision

- Unit-level mapping: present and regression-tested.
- Statement-level teaching/assessment evidence: requires lesson-by-lesson review against the official PDF.
- WAEC Biology Section C crosswalk: must be separately verified against the current WAEC document.
- Academic subject-matter sign-off: pending.

Do not mark Biology 100% syllabus-complete until each listed statement has linked lesson and assessment evidence and has passed academic review.
