# Biology lesson audit — Support and Movement

**Lesson ID:** `bio-support`  
**Subject:** Biology  
**Development status:** IN DEVELOPMENT  
**Audit date:** 8 December 2026  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologySupportContent.kt`

## 1. Syllabus boundary

The JAMB primary source is the official IBASS Biology syllabus PDF:

- https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf
- Section B, Topic 6: Support and Movement.

The B6 crosswalk in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md` records the syllabus statements: need for support and movement; plant supporting tissues and their distribution; plant responses and movement types; root/shoot growth regions and auxin in tropisms; skeleton types; chitin, cartilage and bone; joints; and skeletal roles in support, protection, locomotion and respiration.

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
- Global Biology question-bank total of 297.
- Balanced correct-answer positions: 75, 74, 74 and 74 for indices 0–3.

The shared `AssessmentEngine` already preserves objective IDs and remaps distractor explanations when answer options are shuffled. The existing objective-practice route can therefore display only mapped questions without changing the full-topic quiz or the strict above-80% mastery/unlock gate.

## 5. Six-pillar implementation and route audit

| Pillar | Implemented evidence | Current limitation / acceptance boundary |
|---|---|---|
| Concepts | Nine objectives, 27 teaching points and 27 immediate concept checks. Every teaching point has a linked check, and checks include four options, an answer and option-specific feedback. | Teaching-depth and scientific accuracy still require a complete independent subject review against the current primary syllabus. |
| Examples | The Examples stage provides the worked-example card and a joint-type movement selector. The lever model is reserved for the Virtual Lab stage to avoid showing the same supplemental activity twice. | Worked-example range and progressive difficulty need a full lesson-level audit. |
| Context | The Applications stage presents a bean-seedling case in a dark box and asks students to explain positive root gravitropism and negative shoot gravitropism. | This is one applied scenario; add further contexts where they test a different examinable idea rather than repeating the same tropism fact. |
| Virtual Lab | The Interactive Lab now contains a plant-tropism investigation with a recorded prediction, three treatment groups, three simulated replicates per group, four observation days, a replicate table, calculated means, a comparison graph, interpretation and evaluation. It also includes the muscle-bone lever model. The WAEC-style practical activity asks students to observe or model plant sections, woody stems, arthropod exoskeletons and mammalian skeleton/joints, then make labelled drawings and records. | The tropism readings are explicitly simulated teaching data, not real measurements. External resources are supplementary. Physical specimen work still requires supervised access to specimens or suitable models. |
| Project | The Support and Movement portfolio has five evidence tasks, a 20-mark assessment guide, saved project notes and three topic-specific reasoning checks. | Task completion is checklist-based; the app does not inspect or independently score the student's drawings, observations or report. The 20-mark guide is formative guidance, not an examiner-awarded score. |
| Quiz | The 23-question original JAMB practice bank maps to all nine objectives. The Quiz stage now also embeds the existing 10-mark original WAEC-style structured theory task, with a saved response, marking-point self-check and model answer. | The theory task is not an official past question or WAEC marking scheme. Separate WAEC objective-bank completeness has not been established. The general mastery gate remains above 80%. |

**Routing correction:** PlantSupportTropismInvestigation is placed in LessonVirtualLabWorkspace rather than the Examples gallery. bio-support is now Virtual-Lab-only for the supplemental lever explorer, preventing that same activity from appearing in both Examples and Virtual Lab. SkeletonJointMovementLab remains an Examples-stage visual selector. The WAEC specimen-practical activity is routed through the Virtual Lab workspace.

**Verification added:** PlantTropismSimulationTest checks the three treatment groups, three replicates, four time points, valid angle ranges, mean calculation and expected treatment ordering. BiologySupplementalActivityPlacementTest checks that the B6 supplemental lever activity is not duplicated in Examples. BiologyTheoryBankTest checks that topic filtering returns the B6 structured theory task.

## 6. Remaining acceptance work

- Review the full B6 lesson against each exact current JAMB statement, not just the practice bank.
- Review whether the six pillars provide adequate depth and variety for each of the nine objectives; the route audit above records what exists and what still needs validation.
- Review the full B6 bank for difficulty progression, item independence and syllabus-statement coverage; mapped questions remain formative practice, not an independently validated mastery assessment.
- Verify any WAEC-only requirements against a current WAEC-issued primary syllabus before labelling them official.
- Run exact-head CI and inspect the generated APK for the final code and documentation head.
- Complete physical-device acceptance, including readability, navigation, interaction and saved-progress checks.
- Obtain independent Biology subject review before any MASTERY-READY or VERIFIED status.

**Status decision:** B6 now has 23 mapped original JAMB practice questions, 69 option-specific distractor explanations, a data-driven native tropism investigation, a topic-routed WAEC-style structured theory task and a specimen-practical activity. The lesson remains IN DEVELOPMENT. This is not a claim of complete JAMB/WAEC syllabus coverage, independent academic certification, official WAEC question status or device acceptance.
