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
- 25 original JAMB-style questions in the `bio-reproduction` topic bank.
- All 25 bank questions have one explicit B7 objective ID and three specific distractor explanations each (75 total).
- The existing concept checks and the question bank are separate assessment sets. The 25-item bank is not a substitute for the 29 lesson concept checks or a full B7 examination assessment.
- Context now contains nine selectable cases covering all eight JAMB objective IDs. All nine cases have three distinct options, a correct rationale and two option-specific distractor explanations (18 total).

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
| `bio-rep-018` | Ginger rhizome as a modified stem | `jamb-bio-b7-o3` |
| `bio-rep-019` | Cutting versus simple layering | `jamb-bio-b7-o4` |
| `bio-rep-020` | Genetic variation and reduced inbreeding through cross-pollination | `jamb-bio-b7-o6` |
| `bio-rep-021` | Aggregate fruit formation in strawberry | `jamb-bio-b7-o6` |
| `bio-rep-022` | Yeast budding sequence and mitotic nuclear division | `jamb-bio-b7-o2` |
| `bio-rep-023` | Vas-deferens blockage and sperm transport | `jamb-bio-b7-o7` |
| `bio-rep-024` | Folate timing and early neural-tube development | `jamb-bio-b7-o8` |
| `bio-rep-025` | Selective placental barrier and harmful exposure | `jamb-bio-b7-o8` |

Each question includes a specific explanation for every incorrect option. Automated regression coverage checks the exact 25 IDs, all eight B7 objective IDs, their objective assignments, and complete distractor-feedback keys and minimum explanation length.

**Question-bank objective representation:** The 25 items represent all eight B7 objectives. The latest four additions deepen natural vegetative propagation (ginger rhizome, o3), distinguish cutting from layering (o4), assess genetic variation and reduced inbreeding through cross-pollination (o6), and distinguish aggregate from multiple fruit formation (o6). Current counts are o1=2, o2=2, o3=3, o4=3, o5=4, o6=5, o7=2 and o8=4. New questions strengthen the yeast budding mechanism (o2), vas-deferens transport and male reproductive anatomy (o7), folate timing before pregnancy recognition (o8), and the selective placental barrier and harmful exposures (o8). These additions improve direct application coverage; they do not prove complete syllabus assessment coverage.

## 4. Lesson-stage and practical evidence

The existing implementation already has distinct reproduction learning assets in the classroom flow:

- **Examples / visual learning:** flower structure, pollination, pollen-tube growth and fertilisation/development sequence visuals are provided through the reproduction visualisation route.
- **Virtual Lab:** the WAEC pollen-tube investigation separates pollen deposition, pollen germination, tube growth, ovule entry and double fertilisation. Its progression logic blocks later stages when prerequisite observations are absent. The flower-structure/pollination lab is a separate activity.
- **Project:** `ReproductionProjectBrief` requires five evidence tasks: a labelled flower observation, a controlled cross-pollination plan, comparison of propagation methods, double-fertilisation sequence/ploidy and reproductive-health comparison. The project requires all five tasks and at least 180 characters of saved notes before its verification state can pass.
- **Project reasoning checks:** four further checks assess controlled pollination, double-fertilisation products, vegetative planting materials and contraception/STI prevention.
- **WAEC practical preparation:** the specimen practice includes catfish eggs, domestic fowl egg, uterus/foetus and flowering-plant ovary comparisons, plus specimen classification, egg structures and habitat interpretation. Other tested practical resources cover reproductive organs, bird-egg structures, placenta, flower pollination, pollen germination, embryo development, fruit structure and dispersal.

Existing regression tests assert the 8-objective/28-point/29-check lesson inventory, immediate concept-check linkage for every teaching point, unique check IDs, valid answers and distractor feedback; project checklist and reasoning requirements; pollen-tube lab stage order and prerequisite gating; WAEC reproductive specimen/practical data coverage; and nine Context cases covering all eight objective IDs with 18 targeted distractor explanations.

This confirms that substantial stage-specific assets exist in source and tests. It does not yet establish that every activity has been independently reviewed against the latest official WAEC practical syllabus, that all visuals are clear on target devices, or that students cannot encounter overlapping or incorrectly unlocked stages in every runtime path. Those require further route-level and device acceptance.

## 5. Verification and release boundaries

The source-level question mapping now covers 25 questions, all eight objective IDs and 75 option-specific distractor explanations. Context covers all eight objectives in nine selectable cases with 18 targeted distractor explanations. Exact-head Android CI is running for this source/test batch; no passing result is claimed yet. The full academic review, syllabus statement-by-statement review, WAEC primary-source verification and phone/tablet acceptance remain open.

The 25 questions are original MeritPrep practice items, not reproduced official JAMB past questions. Their mapping does not certify academic correctness or mastery.

## 6. Next work

1. Expand assessment depth across o2, o7 and o8, including more demanding application and comparison questions on yeast/Paramecium, mammalian reproductive anatomy and maternal/embryonic health.
2. Review all 21 questions for scientific precision, distractor plausibility and alignment with the exact official syllabus statements.
3. Audit every teaching point and concept check against the JAMB statement crosswalk; retain any WAEC-only extension separately.
4. Confirm that plant and mammalian reproductive practicals have distinct, purposeful Virtual Lab activities and are not duplicated across lesson stages.
5. Verify the current exact-head CI and install the resulting APK on a phone and tablet before considering technical acceptance.

**Status remains IN DEVELOPMENT.** Neither the question-bank migration nor the current content inventory establishes complete B7 syllabus coverage or release readiness.
