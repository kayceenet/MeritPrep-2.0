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

## 5. Remaining acceptance work

- Review the full B6 lesson against each exact current JAMB statement, not just the practice bank.
- Ensure each of the nine objectives has adequate examples, context, virtual lab/visual activity, project or practical evidence, assessment and remediation.
- Review the full B6 bank for difficulty progression, item independence and syllabus-statement coverage; mapped questions remain formative practice, not an independently validated mastery assessment.
- Verify any WAEC-only requirements against a current WAEC-issued primary syllabus before labelling them official.
- Run exact-head CI and inspect the generated APK.
- Complete physical-device acceptance, including readability, navigation, interaction and saved-progress checks.
- Obtain independent Biology subject review before any MASTERY-READY or VERIFIED status.

**Status decision:** The B6 practice bank is expanded to 23 mapped original questions with 69 option-specific distractor explanations and automated coverage assertions. The lesson remains IN DEVELOPMENT; syllabus completeness, independent academic review, WAEC primary-source verification and device acceptance are not established.
