# Biology lesson audit — Support and Movement

**Lesson ID:** `bio-support`  
**Subject:** Biology  
**Development status:** IN DEVELOPMENT  
**Audit date:** 11 December 2026  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologySupportContent.kt`

## 1. Syllabus boundary

The JAMB primary source is the official IBASS Biology syllabus PDF:

- https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf
- Section B, Topic 6: Support and Movement.

The detailed statement-to-teaching-to-assessment matrix is recorded in Section 7 below. The official PDF presents nine examinable statements under Section B, Topic 6: need for support and movement; plant supporting tissues and their distribution; plant responses and movement types; root/shoot growth regions and auxin in tropisms; skeleton types; chitin, cartilage and bone; joints; and skeletal roles in support, protection, locomotion and respiration.

WAEC-specific extensions must remain separately labelled. The current WAEC Nigeria primary Biology syllabus has not been verified in the source register, so third-party reproductions cannot support a WAEC VERIFIED claim.

## 2. Teaching inventory

The canonical source contains nine objectives, 27 teaching points and 27 concept checks. The nine objectives are:

1. Explain why living organisms need support and movement.
2. Identify collenchyma, sclerenchyma, xylem fibres and phloem fibres as supporting tissues in plants.
3. Describe the distribution of supporting tissues in roots, stems and leaves.
4. Distinguish tropic, tactic, nastic and sleep movements and explain plant responses to light, water, gravity and touch.
5. Identify root and shoot growth regions and explain the role of auxins in tropic responses.
6. Relate the locations and properties of chitin, cartilage and bone to their supporting functions.
7. Relate the general layout of the mammalian skeleton to support, locomotion and respiration.
8. Differentiate types of joints using appropriate examples.
9. Apply the protective, supportive, locomotive and respiratory functions of the skeleton to animal wellbeing.

Each objective has three linked concept checks. The concept-check inventory is not interchangeable with direct JAMB practice-bank coverage.

## 3. JAMB practice-bank traceability

The Support bank now contains 23 original MeritPrep questions. All carry one explicit B6 objective ID and three option-specific explanations for the incorrect choices, for 69 mapped distractor explanations in total.

| Objective ID | Question IDs | Assessment focus |
|---|---|---|
| `jamb-bio-b6-o1` | `bio-sup-004`, `bio-sup-006`, `bio-sup-007` | Hydrostatic support; ligament and tendon roles in support/movement |
| `jamb-bio-b6-o2` | `bio-sup-001`, `bio-sup-016` | Flexible support by collenchyma; lignified xylem fibres and their strengthening role |
| `jamb-bio-b6-o3` | `bio-sup-011`–`bio-sup-013` | Supporting-tissue distribution in stems, roots and leaves |
| `jamb-bio-b6-o4` | `bio-sup-002`, `bio-sup-003`, `bio-sup-017`, `bio-sup-018` | Tropism and positive phototropism; touch-triggered thigmonasty; positive hydrotropism |
| `jamb-bio-b6-o5` | `bio-sup-014`, `bio-sup-015`, `bio-sup-019` | Root apical cell division; shoot phototropism; differential auxin effects in root gravitropism |
| `jamb-bio-b6-o6` | `bio-sup-005`, `bio-sup-020` | Chitinous insect exoskeleton; structural differences between cartilage and compact bone |
| `jamb-bio-b6-o7` | `bio-sup-010`, `bio-sup-021` | Axial versus appendicular skeleton; limb bones and girdles |
| `jamb-bio-b6-o8` | `bio-sup-009`, `bio-sup-022` | Articular cartilage and synovial-joint function; atlas-axis pivot joint |
| `jamb-bio-b6-o9` | `bio-sup-008`, `bio-sup-023` | Triceps action in elbow extension; rib-cage movement during inspiration |

The expanded bank now represents every B6 objective with two to four questions. The eight new items add distinct assessment of xylem-fibre support, thigmonasty, hydrotropism, root gravitropism, cartilage-versus-bone structure, the appendicular skeleton, pivot joints and rib-cage movement in inspiration. The earlier 15 question IDs and mappings were retained unchanged. This is broader objective representation, not proof of mastery or a complete examination paper.

## 4. Automated quality controls

`BiologyQuestionBankTest` now checks:

- 23 unique Support question IDs and the exact objective mapping.
- Content-specific regression assertions for all eight newly added assessment concepts.
- Presence of all nine stable B6 objective IDs.
- Three distractor explanations for every question, attached only to incorrect option indices.
- Minimum feedback length of 70 characters to reject empty or generic placeholders.
- Global Biology question-bank total of 368 (92 correct answers in each option position).
- Balanced correct-answer positions: 88, 88, 88 and 88 for indices 0–3.

The shared `AssessmentEngine` already preserves objective IDs and remaps distractor explanations when answer options are shuffled. The existing objective-practice route can therefore display only mapped questions without changing the full-topic quiz or the strict above-80% mastery/unlock gate.

## 5. Six-pillar implementation and route audit

| Pillar | Implemented evidence | Current limitation / acceptance boundary |
|---|---|---|
| Concepts | Nine objectives, 27 teaching points and 27 immediate concept checks. Every teaching point has a linked check, and checks include four options, an answer and option-specific feedback. | Teaching-depth and scientific accuracy still require a complete independent subject review against the current primary syllabus. |
| Examples | The Examples stage provides the worked-example card and a joint-type movement selector. The lever model is reserved for the Virtual Lab stage to avoid showing the same supplemental activity twice. | Worked-example range and progressive difficulty need a full lesson-level audit. |
| Context | The Applications stage now presents nine objective-linked cases: earthworm hydrostatic support; flexible plant support; tissue distribution in stem/root/leaf; root/shoot gravitropism; tendril thigmotropism versus Mimosa thigmonasty; chitin/cartilage/bone; axial and appendicular skeleton; joint classification; and rib-cage mechanics in inspiration. Each case has three options, a correct rationale and targeted explanations for both incorrect choices. Students select cases through horizontally scrollable chips; changing case resets the answer state. | The cases are original applied scenarios, not official past questions. They test the mapped principles but do not replace supervised practical work. |
| Virtual Lab | The Interactive Lab now includes a hydrostatic-skeleton simulation (circular versus longitudinal muscle contraction and segment shape), the plant-tropism investigation with recorded prediction, three treatment groups, three simulated replicates per group, four observation days, a replicate table, calculated means, comparison graph, interpretation and evaluation, and the muscle-bone lever model. The WAEC-style specimen-practical activity covers plant sections, woody stems, arthropod exoskeletons and mammalian skeleton/joints with labelled drawings and observation records. | The tropism readings are explicitly simulated teaching data, not real measurements. External resources are supplementary. Physical specimen work still requires supervised access to specimens or suitable models. |
| Project | The Support and Movement portfolio has five evidence tasks, a 20-mark assessment guide, saved project notes and three topic-specific reasoning checks. | Task completion is checklist-based; the app does not inspect or independently score the student's drawings, observations or report. The 20-mark guide is formative guidance, not an examiner-awarded score. |
| Quiz | The 23-question original JAMB practice bank maps to all nine objectives. The Quiz stage now also embeds the existing 10-mark original WAEC-style structured theory task, with a saved response, marking-point self-check and model answer. | The theory task is not an official past question or WAEC marking scheme. Separate WAEC objective-bank completeness has not been established. The general mastery gate remains above 80%. |

**Routing correction:** PlantSupportTropismInvestigation is placed in LessonVirtualLabWorkspace rather than the Examples gallery. bio-support is now Virtual-Lab-only for the supplemental hydrostatic-skeleton and lever explorers, preventing those activities from appearing in both Examples and Virtual Lab. SkeletonJointMovementLab remains an Examples-stage visual selector. The WAEC specimen-practical activity is routed through the Virtual Lab workspace.

**Verification added:** PlantTropismSimulationTest checks the three treatment groups, three replicates, four time points, valid angle ranges, mean calculation and expected treatment ordering. BiologySupplementalActivityPlacementTest checks that the B6 supplemental lever activity is not duplicated in Examples. `SupportMovementProjectTest.hydrostaticSkeletonModelDistinguishesCircularAndLongitudinalContraction` checks the two segment responses and the role of coelomic fluid/setae. `TopicScenarioActivitiesTest.supportContextCoversAllNineJambObjectivesWithSpecificOptionFeedback` checks all nine objective mappings, case uniqueness, answer keys and targeted distractor explanations. BiologyTheoryBankTest checks that topic filtering returns the B6 structured theory task.

## 6. Remaining acceptance work

- Independent-review the statement-to-teaching-to-assessment matrix in Section 7 against the official PDF and confirm that the local lesson objectives preserve the exact syllabus scope.
- Independently review the six-pillar evidence mapped to each objective; the Context stage now has a case for every B6 statement, while external practical access and the limits of the simplified models must remain explicit.
- Review the full B6 bank for difficulty progression, item independence and syllabus-statement coverage; mapped questions remain formative practice, not an independently validated mastery assessment.
- Verify any WAEC-only requirements against a current WAEC-issued primary syllabus before labelling them official.
- Run exact-head CI and inspect the generated APK for the final code and documentation head.
- Complete physical-device acceptance, including readability, navigation, interaction and saved-progress checks.
- Obtain independent Biology subject review before any MASTERY-READY or VERIFIED status.

**Status decision:** B6 now has nine official-statement mappings, 27 immediate concept checks, 23 mapped original JAMB practice questions, 69 question-bank distractor explanations, nine objective-linked Context cases with 18 targeted wrong-option explanations, a hydrostatic-skeleton simulation, a data-driven native tropism investigation, a muscle-bone lever model, a five-task evidence portfolio, a WAEC-style structured theory task and a specimen-practical activity. The lesson remains IN DEVELOPMENT. This is not a claim of complete JAMB/WAEC syllabus coverage, independent academic certification, official WAEC question status or device acceptance.


## 7. Official JAMB statement-to-teaching-to-assessment matrix

**Primary source checked:** Joint Admissions and Matriculation Board (JAMB), Integrated Brochure and Syllabus System (IBASS), *Biology* PDF, Section B: Form and Functions, Topic 6: Support and Movement, printed page 32 (official URL: https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf; checked 11 December 2026). The nine statements below preserve the candidate-objective wording from the official PDF; local lesson objective IDs are stable implementation keys, not JAMB-issued identifiers.

| Official JAMB candidate statement | Local objective | Teaching points and immediate concept checks | Original JAMB practice items | Objective-linked Context case |
|---|---|---|---|---|
| Determine the need for support and movement in organisms. | `jamb-bio-b6-o1` | Objective 1, points 1–3; `bio-supp-01`–`-03` | `bio-sup-004`, `-006`, `-007` | Hydrostatic support in an earthworm |
| Identify supporting tissues in plants (collenchyma, sclerenchyma, xylem and phloem fibres). | `jamb-bio-b6-o2` | Objective 2, points 1–3; `bio-supp-04`–`-06` | `bio-sup-001`, `-016` | Flexible support in young plants |
| Describe the distribution of supporting tissues in roots, stem and leaf. | `jamb-bio-b6-o3` | Objective 3, points 1–3; `bio-supp-07`–`-09` | `bio-sup-011`–`-013` | Where supporting tissues occur |
| Relate the response of plants to the stimuli of light, water, gravity and touch. | `jamb-bio-b6-o4` | Objective 4, points 1–3; `bio-supp-10`–`-12` | `bio-sup-002`, `-003`, `-017`, `-018` | Root/shoot gravitropism; plant responses to touch |
| Identify the regions of growth in roots and shoots and the roles of auxins in tropism. | `jamb-bio-b6-o5` | Objective 5, points 1–3; `bio-supp-13`–`-15` | `bio-sup-014`, `-015`, `-019` | Root/shoot gravitropism with auxin redistribution and differential elongation |
| Relate the location of chitin, cartilage and bone to their supporting function. | `jamb-bio-b6-o6` | Objective 6, points 1–3; `bio-supp-16`–`-18` | `bio-sup-005`, `-020` | Chitin, cartilage and bone |
| Relate the structure and the general layout of the mammalian skeleton to their supportive, locomotive and respiratory function. | `jamb-bio-b6-o7` | Objective 7, points 1–3; `bio-supp-19`–`-21` | `bio-sup-010`, `-021` | Mammalian skeleton layout |
| Differentiate types of joints using appropriate examples. | `jamb-bio-b6-o8` | Objective 8, points 1–3; `bio-supp-22`–`-24` | `bio-sup-009`, `-022` | Joint types and movement |
| Apply the protective, supportive, locomotive and respiratory functions of the skeleton to the well being of the animal. | `jamb-bio-b6-o9` | Objective 9, points 1–3; `bio-supp-25`–`-27` | `bio-sup-008`, `-023` | Skeleton and breathing |

**Six-pillar evidence and limitations:** Concepts are represented by nine objectives, 27 teaching points and 27 checks, with every teaching point linked to at least one check. Examples exist for all 27 teaching points and carry exam-focus notes. Context now has nine selectable cases covering all nine JAMB objective IDs, with two option-specific distractor explanations per case. Virtual Lab evidence comprises the hydrostatic segment model (o1), plant-tropism investigation (o4–o5), muscle-bone lever model (o7–o9) and WAEC-style specimen-practical record (plant tissues, exoskeleton and mammalian skeleton/joints). The five-task Project covers plant sections and supporting tissues, plant support mechanisms, controlled tropism investigation, hydrostatic/exoskeleton/endoskeleton comparison, and joint mechanics. Quiz evidence comprises 23 original JAMB-style objective items mapped to all nine objectives plus a separately labelled original WAEC-style 10-mark structured theory task. The current WAEC primary syllabus is not yet verified, and the original practice questions are not represented as official past questions.

**Audit conclusion:** All nine statements in the official JAMB B6 objective column now have a traceable local objective, teaching points, immediate concept checks, mapped objective-bank questions and a Context case. This is statement-level implementation traceability, not proof of mastery, independent academic certification, WAEC completion or physical-device acceptance. The combined B9+B6 exact-head CI [48703453196](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48703453196) passed unit tests, debug APK build and artifact upload on commit `63844588248993bca21f1a6b441dd2130f3d1315`. The artifact SHA-256 is `1f6fda52837efdeaa656c8fdc634d136479c8d34ca555f641aadc88076c33224`.
