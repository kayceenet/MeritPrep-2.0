# Biology lesson audit — Reproduction

**Lesson ID:** `bio-reproduction`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 8 December 2026  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyReproductionContent.kt`

## 1. Current implementation inventory

The repository crosswalk and source currently identify:

- 8 lesson objectives.
- 28 teaching points.
- 29 concept checks.
- 10 original JAMB-style questions in the `bio-reproduction` topic bank.
- All 10 existing bank questions now have one explicit B7 objective ID and three specific distractor explanations each (30 total).
- The existing concept checks and the question bank are separate assessment sets. The ten-item bank is not a substitute for the 29 lesson concept checks or a full B7 examination assessment.

The lesson source and runtime routing remain in the existing `bio-reproduction` lesson. No duplicate lesson ID or route was introduced.

## 2. JAMB syllabus boundary

Primary syllabus reference: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf), Reproduction entry on printed page 32.

The crosswalk identifies B7 coverage across:
- Asexual reproduction methods, including fission and budding.
- Natural and artificial vegetative propagation and their agricultural uses.
- Flower structure, pollination, fertilisation, placentation and fruit formation.
- Mammalian reproductive organs and gametes.
- Embryonic development, maternal health and influences on pregnancy.
- Birth control and assisted reproduction, including IVF.
- Relevant reproductive health and harmful drug-use outcomes stated in the syllabus.

Keep the following distinctions explicit in teaching and assessment: sexual reproduction is defined by gamete fusion rather than the number of parents; pollination is not fertilisation; an ovule develops into a seed while the ovary commonly develops into a fruit; and mammalian fertilisation normally occurs in the oviduct, not the uterus.

## 3. Existing question-bank mapping

| Question ID | Assessed concept | Runtime objective ID |
|---|---|---|
| `bio-rep-001` | Asexual versus sexual reproduction | `jamb-bio-b7-o1` |
| `bio-rep-002` | Budding in yeast | `jamb-bio-b7-o2` |
| `bio-rep-003` | Nature of gametes | `jamb-bio-b7-o1` |
| `bio-rep-004` | Anther and stamen | `jamb-bio-b7-o5` |
| `bio-rep-005` | Pollination | `jamb-bio-b7-o5` |
| `bio-rep-006` | Ovule and seed development | `jamb-bio-b7-o5` |
| `bio-rep-007` | Double fertilisation | `jamb-bio-b7-o5` |
| `bio-rep-008` | Usual site of human fertilisation | `jamb-bio-b7-o7` |
| `bio-rep-009` | Luteinising hormone and ovulation | `jamb-bio-b7-o8` |
| `bio-rep-010` | Placenta and maternal–foetal exchange | `jamb-bio-b7-o8` |

Each question includes a specific explanation for every incorrect option. Automated regression coverage checks the exact ten IDs, their objective assignments, and complete distractor-feedback keys and minimum explanation length.

**Coverage limitation:** The ten existing bank questions represent only five of the eight B7 objectives: o1, o2, o5, o7 and o8. Objectives o3 (natural vegetative propagation), o4 (artificial vegetative propagation) and o6 (cross-pollination, placentation and fruit formation) do not yet have a corresponding item in this bank. Do not describe the bank as complete B7 coverage. The full lesson's concept checks may cover these areas, but question-bank representation remains incomplete.

## 4. Verification and release boundaries

The source-level question mapping and regression test have been added. Exact-head Android CI for the current branch must pass before this migration is considered technically verified. The full academic review, syllabus statement-by-statement review, WAEC primary-source verification and phone/tablet acceptance remain open.

The ten questions are original MeritPrep practice items, not reproduced official JAMB past questions. Their mapping does not certify academic correctness or mastery.

## 5. Next work

1. Add original assessment items for B7 objectives o3, o4 and o6, with authentic agricultural and plant-reproduction applications.
2. Review the existing ten questions for scientific precision and alignment with the exact official syllabus statements.
3. Audit every teaching point and concept check against the JAMB statement crosswalk; retain any WAEC-only extension separately.
4. Confirm that plant and mammalian reproductive practicals have distinct, purposeful Virtual Lab activities and are not duplicated across lesson stages.
5. Verify the current exact-head CI and install the resulting APK on a phone and tablet before considering technical acceptance.

**Status remains IN DEVELOPMENT.** Neither the question-bank migration nor the current content inventory establishes complete B7 syllabus coverage or release readiness.
