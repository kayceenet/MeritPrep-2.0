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
- 17 original JAMB-style questions in the `bio-reproduction` topic bank.
- All 17 bank questions now have one explicit B7 objective ID and three specific distractor explanations each (51 total).
- The existing concept checks and the question bank are separate assessment sets. The 17-item bank is not a substitute for the 29 lesson concept checks or a full B7 examination assessment.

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
| `bio-rep-011` | Natural vegetative propagation by strawberry runners | `jamb-bio-b7-o3` |
| `bio-rep-012` | Artificial vegetative propagation by grafting | `jamb-bio-b7-o4` |
| `bio-rep-013` | Definition and outcome of cross-pollination | `jamb-bio-b7-o6` |
| `bio-rep-014` | Potato tuber eyes as axillary buds | `jamb-bio-b7-o3` |
| `bio-rep-015` | Air layering | `jamb-bio-b7-o4` |
| `bio-rep-016` | Axile placentation | `jamb-bio-b7-o6` |
| `bio-rep-017` | Multiple fruit formation in pineapple | `jamb-bio-b7-o6` |

Each question includes a specific explanation for every incorrect option. Automated regression coverage checks the exact 17 IDs, all eight B7 objective IDs, their objective assignments, and complete distractor-feedback keys and minimum explanation length.

**Question-bank objective representation:** The 13 items now represent all eight B7 objectives. The three added questions address natural vegetative propagation by runners (o3), grafting and scion/rootstock roles (o4), and cross-pollination (o6). Objective representation is now complete at the ID level, but breadth and difficulty remain limited: the bank has only one item each for o3, o4 and o6, and the o6 item does not independently assess placentation or fruit classifications. Do not treat objective-ID representation as proof of full syllabus assessment coverage.

## 4. Verification and release boundaries

The source-level question mapping and regression test have been expanded to all eight objective IDs. Exact-head Android CI for the current branch must pass before this migration is considered technically verified. The full academic review, syllabus statement-by-statement review, WAEC primary-source verification and phone/tablet acceptance remain open.

The ten questions are original MeritPrep practice items, not reproduced official JAMB past questions. Their mapping does not certify academic correctness or mastery.

## 5. Next work

1. Expand assessment depth across all B7 objectives, including more demanding application and comparison questions on vegetative methods, pollination, placentation and fruit types.
2. Review the existing ten questions for scientific precision and alignment with the exact official syllabus statements.
3. Audit every teaching point and concept check against the JAMB statement crosswalk; retain any WAEC-only extension separately.
4. Confirm that plant and mammalian reproductive practicals have distinct, purposeful Virtual Lab activities and are not duplicated across lesson stages.
5. Verify the current exact-head CI and install the resulting APK on a phone and tablet before considering technical acceptance.

**Status remains IN DEVELOPMENT.** Neither the question-bank migration nor the current content inventory establishes complete B7 syllabus coverage or release readiness.
