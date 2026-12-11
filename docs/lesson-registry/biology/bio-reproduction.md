# Biology lesson audit — Reproduction

**Lesson ID:** `bio-reproduction`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 11 December 2026  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyReproductionContent.kt`

## 1. Current implementation inventory

The lesson contains **eight local teaching blocks**, not eight official JAMB syllabus outcomes. The official JAMB reproduction entry contains **eleven candidate outcomes**. The new `JambBiologyReproductionSyllabusMap` preserves each official outcome as its own stable ID and maps it to the local teaching block(s).

Current lesson inventory:
- 8 local teaching blocks.
- 28 teaching points.
- 29 immediate concept checks.
- 11 individually represented official JAMB candidate outcomes.
- 29 original JAMB-style questions in the `bio-reproduction` bank, with 87 option-specific distractor explanations.
- 9 selectable Context cases mapped across all 11 official outcomes, with 18 targeted wrong-option explanations.
- Existing five-task Project, flower/pollination investigation, gated pollen-tube Virtual Lab, fertilisation/development sequence activity and WAEC specimen/practical preparation retained.

The question bank and concept checks are separate assessment sets. The 29-item bank does not replace the 29 immediate concept checks or constitute a complete B7 examination assessment.

## 2. Official JAMB statement-to-lesson crosswalk

Primary syllabus reference: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf), Reproduction entry on printed page 32. The 11 official outcome IDs are declared in `JambBiologyReproductionSyllabusMap`; the eight local teaching blocks remain intact.

| Official outcome ID | Official candidate outcome | Local teaching block(s) | Immediate concept checks | Original JAMB practice items | Context evidence |
|---|---|---|---|---|---|
| `jamb-bio-b7-o1` | Differentiate between asexual and sexual reproduction. | 1–2: modes of reproduction; fission and budding | `bio-repro-01`–`06` | `bio-rep-001`–`003`, `bio-rep-022` | Tissue-culture/clonal propagation; Paramecium and yeast |
| `jamb-bio-b7-o2` | Apply natural vegetative propagation in crop production and multiplication. | 3: natural vegetative propagation | `bio-repro-07`–`09` | `bio-rep-011`, `-014`, `-018` | Potato tuber eyes |
| `jamb-bio-b7-o3` | Apply grafting, budding and layering in agricultural practices. | 4: artificial vegetative propagation | `bio-repro-10`–`12` | `bio-rep-012`, `-015`, `-019` | Citrus scion/rootstock graft |
| `jamb-bio-b7-o4` | Relate parts of a flower to their functions and reproductive process. | 5: flower structure, pollination and fertilisation | `bio-repro-13`–`15` | `bio-rep-004`–`006` | Controlled pollination; pollen-tube sequence |
| `jamb-bio-b7-o5` | Deduce the advantages of cross-pollination. | 6: cross-pollination advantages | `bio-repro-16` | `bio-rep-013`, `-020` | Controlled cross-pollination and genetic variation |
| `jamb-bio-b7-o6` | Deduce the types of placentation associated with simple, aggregate, multiple and succulent fruits. | 6: placentation and fruit classification | `bio-repro-17`–`18` | `bio-rep-016`, `-017`, `-021` | Tomato ovary/axile placentation and fruit development |
| `jamb-bio-b7-o7` | Differentiate between male and female reproductive organs. | 7: male and female mammalian reproductive systems | `bio-repro-19`–`21` | `bio-rep-026` | Mammalian reproductive-organ model |
| `jamb-bio-b7-o8` | Relate reproductive-organ structure and function to the production of offspring. | 7: reproductive ducts, gonads and hormonal control | `bio-repro-19`–`21` | `bio-rep-009`, `-023`, `-027` | Mammalian organ-function and transport case |
| `jamb-bio-b7-o9` | Describe fusion of gametes as the process of fertilisation. | 5 and 8: flower fertilisation; mammalian fertilisation and early development | `bio-repro-15`, `bio-repro-22` | `bio-rep-007`, `-008` | Pollen-tube growth and double fertilisation |
| `jamb-bio-b7-o10` | Relate maternal health, nutrition and indiscriminate drug use to embryonic development up to birth. | 8: embryonic/fetal development, maternal health and antenatal care | `bio-repro-23`, `-27`–`-29` | `bio-rep-010`, `-024`, `-025` | Maternal nutrition, harmful exposures and fetal development |
| `jamb-bio-b7-o11` | Explain modern methods of regulating reproduction, including IVF and birth control. | 8: IVF and birth-control methods | `bio-repro-24`, `-25` | `bio-rep-028`, `-029` | IVF, contraception and condom/STI distinction |

This crosswalk corrects the previous register error: eight combined teaching blocks must not be reported as eight official JAMB candidate outcomes. Some official outcomes share a teaching block, but each now has a distinct ID and separate bank/Context mapping.

Keep these scientific distinctions explicit: sexual reproduction is defined by gamete fusion rather than the number of parents; pollination is not fertilisation; an ovule develops into a seed while the ovary commonly develops into a fruit; and mammalian fertilisation normally occurs in the oviduct, not the uterus.

## 3. Question-bank mapping and assessment depth

The 29 questions are original MeritPrep practice items, not reproduced official JAMB past questions. Each item has one official outcome ID and three explanations for its incorrect options. The regression test asserts the exact IDs, all eleven outcome IDs, each item-to-outcome assignment, and complete distractor-feedback keys.

| Question ID | Assessed concept | Official outcome ID |
|---|---|---|
| `bio-rep-001` | Asexual versus sexual reproduction | `jamb-bio-b7-o1` |
| `bio-rep-002` | Budding in yeast | `jamb-bio-b7-o1` |
| `bio-rep-003` | Nature of gametes | `jamb-bio-b7-o1` |
| `bio-rep-004`–`006` | Flower parts, pollination and ovule/seed development | `jamb-bio-b7-o4` |
| `bio-rep-007`–`008` | Double fertilisation and human fertilisation | `jamb-bio-b7-o9` |
| `bio-rep-009` | LH and ovulation | `jamb-bio-b7-o8` |
| `bio-rep-010` | Placental exchange and maternal–fetal interface | `jamb-bio-b7-o10` |
| `bio-rep-011`, `-014`, `-018` | Strawberry runners, potato eyes and ginger rhizomes | `jamb-bio-b7-o2` |
| `bio-rep-012`, `-015`, `-019` | Grafting, air layering and cutting versus layering | `jamb-bio-b7-o3` |
| `bio-rep-013`, `-020` | Cross-pollination and genetic variation | `jamb-bio-b7-o5` |
| `bio-rep-016`, `-017`, `-021` | Axile placentation; multiple and aggregate fruits | `jamb-bio-b7-o6` |
| `bio-rep-022` | Yeast budding sequence and mitotic nuclear division | `jamb-bio-b7-o1` |
| `bio-rep-023`, `-027` | Sperm transport and female reproductive-organ function | `jamb-bio-b7-o8` |
| `bio-rep-024`, `-025` | Folate timing and the placenta as a selective barrier | `jamb-bio-b7-o10` |
| `bio-rep-026` | Ovarian function and female gonad | `jamb-bio-b7-o7` |
| `bio-rep-028`, `-029` | IVF and contraception/STI prevention | `jamb-bio-b7-o11` |

Current item counts by official outcome: o1=4, o2=3, o3=3, o4=3, o5=2, o6=3, o7=1, o8=3, o9=2, o10=3, o11=2. Outcomes o7, o9 and o11 still need further question depth; objective-ID representation is not evidence of complete assessment coverage.

## 4. Lesson-stage and practical evidence

The existing implementation already has distinct reproduction learning assets in the classroom flow:

- **Examples / visual learning:** flower structure, pollination, pollen-tube growth and fertilisation/development sequence visuals are provided through the reproduction visualisation route.
- **Virtual Lab:** the WAEC pollen-tube investigation separates pollen deposition, pollen germination, tube growth, ovule entry and double fertilisation. Its progression logic blocks later stages when prerequisite observations are absent. The flower-structure/pollination lab is a separate activity.
- **Project:** `ReproductionProjectBrief` requires five evidence tasks: a labelled flower observation, a controlled cross-pollination plan, comparison of propagation methods, double-fertilisation sequence/ploidy and reproductive-health comparison. The project requires all five tasks and at least 180 characters of saved notes before its verification state can pass.
- **Project reasoning checks:** four further checks assess controlled pollination, double-fertilisation products, vegetative planting materials and contraception/STI prevention.
- **WAEC practical preparation:** the specimen practice includes catfish eggs, domestic fowl egg, uterus/foetus and flowering-plant ovary comparisons, plus specimen classification, egg structures and habitat interpretation. Other tested practical resources cover reproductive organs, bird-egg structures, placenta, flower pollination, pollen germination, embryo development, fruit structure and dispersal.

Regression tests assert the eight teaching-block / 28-point / 29-check inventory, the eleven-outcome official syllabus map, immediate concept-check linkage for every teaching point, unique check IDs, valid answers and distractor feedback; project checklist and reasoning requirements; pollen-tube lab stage order and prerequisite gating; WAEC reproductive specimen/practical data coverage; and nine Context cases covering all eleven official outcomes with 18 targeted distractor explanations.

## 5. Verification and release boundaries

The B7 bank currently contains 29 questions and 87 option-specific distractor explanations. The nine Context cases cover all eleven official JAMB outcomes and contain 18 targeted distractor explanations. The global Biology bank contains 364 questions with 91 correct answers in each option position. The exact-head Android CI for the corrected B7 source/test batch is pending; do not claim that batch passed until unit tests, debug APK build and artifact upload succeed.

This is implementation traceability, not a claim that every official syllabus requirement has been independently certified. The full academic review, WAEC primary-source verification, rights review and phone/tablet acceptance remain open. The question bank is not a mastery or syllabus-completion claim.

## 6. Next work

1. Add more demanding assessment items for o7 (male/female reproductive anatomy), o9 (gamete fusion and fertilisation) and o11 (IVF and birth-control methods).
2. Audit every teaching point and concept check against the eleven official statement rows above; retain any WAEC-only extension separately.
3. Review the full set of 29 bank questions for scientific precision, distractor plausibility and authentic JAMB difficulty.
4. Confirm that plant and mammalian reproductive practicals have distinct, purposeful Virtual Lab activities and are not duplicated across lesson stages.
5. Verify the current exact-head CI and install the resulting APK on a phone and tablet before considering technical acceptance.

**Status remains IN DEVELOPMENT.** Neither the question-bank migration nor the current content inventory establishes complete B7 syllabus coverage or release readiness.
