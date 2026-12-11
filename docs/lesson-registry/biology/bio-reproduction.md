# Biology lesson audit — Reproduction

**Lesson ID:** `bio-reproduction`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 11 December 2026  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyReproductionContent.kt`

## 1. Current implementation inventory

The lesson has **eight local teaching blocks**, not eight official JAMB syllabus outcomes. The official JAMB reproduction entry contains **eleven candidate outcomes**. `JambBiologyReproductionSyllabusMap` preserves each outcome as its own stable ID and maps it to the local teaching block(s).

- 8 local teaching blocks.
- 28 teaching points.
- 28 worked Examples, each surfaced in the dedicated Examples pillar with an examination-focus note.
- 38 immediate concept checks.
- 11 separately identified official JAMB candidate outcomes.
- 41 original JAMB-style questions, with 123 option-specific distractor explanations.
- 20 separate original WAEC Section A reproduction objective items, with four options and three option-specific distractor explanations each (60 explanations total), balanced at five correct answers per A–D position; this is a focused 20-minute topic drill, not a full Paper 1 mock.
- 14 separate WAEC structured-theory tasks, with saved responses and marking-point guidance, now routed into the B7 Quiz stage.
- 9 selectable Context cases mapped across all 11 official outcomes, with 18 targeted wrong-option explanations.
- Existing five-task Project retained. The Examples pillar now presents all 28 worked applications separately from Concepts. The Virtual Lab has distinct flower-reproduction sequence, flower-dissection/pollination, fertilisation/development and WAEC pollen-tube/specimen practical activities.

The JAMB objective bank, WAEC Section A objective drill, WAEC structured-theory bank and immediate concept checks are separate assessment sets. The 41-item JAMB bank does not replace the 38 immediate concept checks, the separate 20-item WAEC Section A topic drill or the 14 WAEC structured-theory tasks. None alone constitutes a complete B7 examination assessment.

## 2. Official JAMB statement-to-lesson crosswalk

Primary syllabus reference: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf), Reproduction entry on printed page 32. The eleven official outcome IDs are declared in `JambBiologyReproductionSyllabusMap`; the eight local teaching blocks remain intact.

| Official outcome ID | Official candidate outcome | Local teaching block(s) | Concept checks | Original JAMB practice items | Context evidence |
|---|---|---|---|---|---|
| `jamb-bio-b7-o1` | Differentiate between asexual and sexual reproduction. | 1–2: modes; fission and budding | `bio-repro-01`–`06` | `bio-rep-001`–`003`, `-022` | Tissue culture/clonal propagation; Paramecium and yeast |
| `jamb-bio-b7-o2` | Apply natural vegetative propagation in crop production and multiplication. | 3: natural vegetative propagation | `bio-repro-07`–`09` | `bio-rep-011`, `-014`, `-018` | Potato tuber eyes |
| `jamb-bio-b7-o3` | Apply grafting, budding and layering in agricultural practices. | 4: artificial vegetative propagation | `bio-repro-10`–`12` | `bio-rep-012`, `-015`, `-019` | Citrus scion/rootstock graft |
| `jamb-bio-b7-o4` | Relate parts of a flower to their functions and reproductive process. | 5: flower structure, pollination and fertilisation | `bio-repro-13`–`15` | `bio-rep-004`–`006` | Controlled pollination; pollen-tube sequence |
| `jamb-bio-b7-o5` | Deduce the advantages of cross-pollination. | 6: cross-pollination advantages | `bio-repro-16`, `bio-repro-30` | `bio-rep-013`, `-020`, `-038` | Cross-pollination definition, genetic advantage, and protandry/dichogamy |
| `jamb-bio-b7-o6` | Deduce the different types of placentation that develop into simple, aggregate, multiple and succulent fruits. | 6: placentation and fruit classification | `bio-repro-17`, `-18`, `-34`–`-38` | `bio-rep-016`, `-017`, `-021`, `-039` | Tomato ovary/axile placentation and fruit development |
| `jamb-bio-b7-o7` | Differentiate between male and female reproductive organs. | 7: male and female mammalian systems | `bio-repro-19`–`21` | `bio-rep-026`, `-030`, `-031` | Mammalian reproductive-organ model |
| `jamb-bio-b7-o8` | Relate their structure and function to the production of offspring. | 7: reproductive ducts, gonads and hormonal control | `bio-repro-19`–`21` | `bio-rep-009`, `-023`, `-027`, `-032`, `-033` | Mammalian organ-function and transport case |
| `jamb-bio-b7-o9` | Describe the fusion of gametes as a process of fertilisation. | 5 and 8: flower fertilisation; mammalian fertilisation | `bio-repro-15`, `-22`, `-31` | `bio-rep-007`, `-008`, `-034`, `-035` | Pollen-tube growth, double-fertilisation products and restoration of diploidy in humans |
| `jamb-bio-b7-o10` | Relate the effects of mother's health, nutrition and indiscriminate use of drugs on developmental stages of the embryo up to birth. | 8: embryonic/fetal development, maternal health and antenatal care | `bio-repro-23`, `-27`–`-29`, `-32`, `-33` | `bio-rep-010`, `-024`, `-025`, `-040` | Maternal nutrition, harmful exposures and fetal development |
| `jamb-bio-b7-o11` | Explain modern methods of regulating reproduction, e.g. IVF and birth control. | 8: IVF and birth-control methods | `bio-repro-24`, `-25` | `bio-rep-028`, `-029`, `-036`, `-037`, `-041` | IVF application to tubal obstruction; contraceptive mechanisms and STI protection |

This corrects the previous register error: eight combined teaching blocks must not be reported as eight official JAMB outcomes. Several official outcomes share a teaching block, but each now has its own ID and separate assessment mapping.

Keep these distinctions explicit: sexual reproduction is defined by gamete fusion rather than the number of parents; pollination is not fertilisation; an ovule develops into a seed while the ovary commonly develops into a fruit; and mammalian fertilisation normally occurs in the oviduct, not the uterus.

## 3. Question-bank mapping and assessment depth

The 41 questions are original MeritPrep JAMB-style practice items, not reproduced official JAMB past questions. Each item has one official JAMB outcome ID and three explanations for its incorrect options. Regression tests assert the exact IDs, all eleven outcome IDs, item-to-outcome assignments and complete distractor-feedback keys.

| Question IDs | Assessed concept | Official outcome ID |
|---|---|---|
| `bio-rep-001`–`003`, `-022` | Asexual/sexual distinction, gametes and yeast budding | o1 |
| `bio-rep-011`, `-014`, `-018` | Runners, potato eyes and ginger rhizomes | o2 |
| `bio-rep-012`, `-015`, `-019` | Grafting, air layering and cutting versus layering | o3 |
| `bio-rep-004`–`006` | Flower parts, pollination and ovule/seed development | o4 |
| `bio-rep-013`, `-020`, `-038` | Cross-pollination definition, genetic variation and protandry/dichogamy | o5 |
| `bio-rep-016`, `-017`, `-021`, `-039` | Axile and parietal placentation; multiple and aggregate fruits | o6 |
| `bio-rep-026`, `-030`, `-031` | Ovarian/testicular function, gonad comparison and sperm-duct pathway | o7 |
| `bio-rep-009`, `-023`, `-027`, `-032`, `-033` | Hormonal control, reproductive-tract function, tubal obstruction and implantation | o8 |
| `bio-rep-007`, `-008`, `-034`, `-035` | Double fertilisation, ploidy products and human pronuclear fusion | o9 |
| `bio-rep-010`, `-024`, `-025`, `-040` | Placental exchange, folate timing, harmful exposures and antenatal risk reduction | o10 |
| `bio-rep-028`, `-029`, `-036`, `-037`, `-041` | IVF, artificial insemination, contraception mechanisms and STI prevention | o11 |

Current question counts by official outcome: o1=4, o2=3, o3=3, o4=3, o5=3, o6=4, o7=3, o8=5, o9=4, o10=4, o11=5. Every official outcome now has at least two direct practice items. Mapping still does not establish full syllabus depth or independent academic approval.
### Separate WAEC Section A objective topic drill

`BiologyWaecObjectiveBank` holds 20 additional original WAEC-style objective items (`waec-bio-rep-001`–`020`). They cover Paramecium binary fission and conjugation, yeast budding, Spirogyra conjugation, sexual reproduction, gametogenesis, meiosis I/II, flowering-plant fertilisation, conditions/methods of reproduction in bacteria, viruses, fungi, mosses and plants, Chlamydomonas zoospore formation and zygospore formation, and the difference between pronucleus exchange in Paramecium and protoplast transfer in Spirogyra. The items have four options, a correct-answer explanation and three option-specific distractor explanations (60 total across the bank), with five correct answers in each option position. Their `waec-bio-a-reproduction-*` values are internal content-strand keys, not official WAEC syllabus codes. This is a focused reproduction drill, not a full WAEC Paper 1 mock; WAEC syllabus crosswalk and independent review remain open. The bank is separate from the 41-item JAMB bank and is not counted in the 376-item global JAMB/topic-bank total.

The 20-item drill is reachable from the B7 Quiz stage and the Quick Study launcher (`WAEC Biology Section A`). The dedicated CBT route uses a 20-minute topic-drill timer and a separate session ID; it does not replace the JAMB CBT or alter the lesson's >80% mastery-unlock rule.

## 4. Lesson-stage and practical evidence

The existing implementation already has distinct reproduction learning assets in the classroom flow:

- **Examples:** `JambBiologyReproductionExamplesStage()` now displays every one of the 28 teaching-point applications with its exam-focus note. This is separate from the Concepts panel; the flower sequence explorer is reserved for the Virtual Lab rather than repeated in Examples.
- **Virtual Lab:** the interactive route contains a five-stage flower-reproduction sequence explorer, a flower-dissection/pollination practical, and a six-stage fertilisation-to-fetal-development sequence model. The WAEC pollen-tube investigation separately gates pollen deposition, germination, tube growth, ovule entry and double fertilisation. The WAEC specimen/practical set is dispatched once by the lesson's Lab stage; its duplicate invocation inside `LessonVirtualLabWorkspace` has been removed.
- **Project:** `ReproductionProjectBrief` requires five evidence tasks: a labelled flower observation, a controlled cross-pollination plan, comparison of propagation methods, double-fertilisation sequence/ploidy and reproductive-health comparison. The project requires all five tasks and at least 180 characters of saved notes before its verification state can pass.
- **Project reasoning checks:** four further checks assess controlled pollination, double-fertilisation products, vegetative planting materials and contraception/STI prevention.
- **WAEC practical preparation:** specimen practice includes catfish eggs, domestic fowl egg, uterus/foetus and flowering-plant ovary comparisons, specimen classification, egg structures and habitat interpretation. Other practical resources cover reproductive organs, bird-egg structures, placenta, flower pollination, pollen germination, embryo development, fruit structure and dispersal. `WaecConjugationObservationActivity()` adds one six-stage prepared-slide/photomicrograph model for Paramecium and Spirogyra, distinguishing pronucleus exchange from conjugation-tube/protoplast transfer and zygospore formation, with observation prompts and microscope/specimen-safety guidance.
- **WAEC syllabus/source reconciliation:** a third-party-hosted legacy WAEC syllabus copy appears to describe Chlamydomonas reproduction as “budding”. Standard botany sources instead describe asexual reproduction by zoospores (with aplanospores/palmella stages under some conditions) and sexual gamete fusion/zygospore formation. The app teaches zoospore formation, not budding, and records the discrepancy for confirmation against a current WAEC Nigeria-issued syllabus. See [Uttarakhand Open University’s phycology module](https://www.uou.ac.in/sites/default/files/slm/BSCBO-102.pdf) and [NOUN BIO208 seedless-plants material](https://studyres.com/doc/12888355/bio208---national-open-university-of-nigeria?page=109).

- **WAEC examination evidence:** The WAEC-hosted [2022 WASSCE Private Candidates Biology Paper 2, Question 1](https://www.waeconline.org.ng/e-learning/Biology/Bio235jq1.html) asks candidates to state conditions and methods of reproduction for bacterium, virus, fungus, moss and plant. Its marking guidance identifies suitable temperature/nutrients for bacteria, a living host for viruses, moisture/substrate conditions for fungi, water for moss reproduction, and sunlight/water/nutrients plus vegetative reproduction for plants. Original WAEC-style items `waec-bio-rep-013`–`016` convert these content points into four-option practice; they are not copied past questions. Items `waec-bio-rep-017`–`020` cover Chlamydomonas asexual/sexual cycles and distinguish yeast budding, zoospore formation and the two conjugation mechanisms. The WAEC-hosted [2023 WASSCE School Candidates Biology Paper 3, Question 1](https://waeconline.org.ng/e-Learning/Biology/Bio340mq1.html) supplied mature catfish eggs, a fresh domestic fowl egg, a uterus/foetus model or chart and a longitudinal section of a Pride of Barbados ovary. Its tasks include observable egg comparison, internal/external fertilisation and oviparity/viviparity classification, phylum/class identification, egg-feature functions and specific habitats. The app's `WaecBiologySpecimenAssessment` tasks mirror those skill demands with original practice prompts; they are not represented as the actual past paper. Regression checks now assert observable contrast examples (cluster/number, shell, size, texture), egg-function explanations, classification and ovule-to-seed/ovary-to-fruit relationships.
- **Quiz:** three assessment paths remain distinct: the 41-item JAMB objective bank, the 20-item WAEC Section A reproduction drill, and 14 WAEC structured-theory tasks in `BiologyTheoryBank`. The WAEC objective drill is available in the B7 Quiz stage, from Quick Study, and as a separate CBT topic drill; the theory stage calls `BiologyTheoryTopicPractice(topicId)` only where a dedicated topic-specific theory panel does not already exist. The exclusion set prevents duplicate panels for Growth, Heredity, Coordination, Interactions, Evolution Evidence and Biomes.

Regression tests assert the eight teaching-block / 28-point / 28-Example / 38-check inventory, the eleven-outcome official syllabus map, immediate concept-check linkage for every teaching point, unique check IDs, valid answers and distractor feedback; project checklist and reasoning requirements; pollen-tube lab stage order and prerequisite gating; WAEC reproductive specimen/practical data coverage; and nine Context cases covering all eleven official outcomes with 18 targeted distractor explanations; the 28 worked Examples and exam-focus notes; the Virtual Lab-only placement of the flower explorer; the single WAEC supplemental dispatch from the lesson Lab stage; and the availability of the 14 B7 WAEC theory tasks through the Quiz route without duplicating dedicated WAEC theory panels in other lessons; the separate WAEC objective-bank inventory, 5/5/5/5 answer balance and 60 option-specific distractor tests; the 10-mark conjugation theory task; and the conjugation-observation route registration.

## 5. Verification and release boundaries

The B7 JAMB bank contains 41 questions and 123 option-specific distractor explanations. Immediate assessment now contains 38 concept checks and 114 option-specific distractor explanations. New stable checks `bio-repro-31`–`-38` directly assess completion of oocyte meiosis II after sperm entry, the placenta as a selective but non-absolute barrier, safe reasoning about medicine exposure during pregnancy, and all five placentation patterns (axile, parietal, marginal, free-central and basal) plus the distinction among aggregate, multiple and succulent fruits. They map to the human fertilisation, fetal-development and maternal-health teaching points respectively. A separate 20-question WAEC Section A reproduction topic drill is implemented in `BiologyWaecObjectiveBank` with 60 option-specific distractor explanations and five correct answers in each A–D position; its `waec-bio-a-reproduction-*` IDs are internal content-strand keys, not official WAEC syllabus codes. Nine Context cases cover all eleven official JAMB outcomes and contain 18 targeted distractor explanations. The global Biology bank contains 376 JAMB/topic-bank questions with 94 correct answers in each option position; the separate WAEC Section A bank is not counted in that total. The previous source head `6b06055f9fccc5421933cf262158d55147a00124` passed [CI run 48708301516](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48708301516), including unit tests, debug APK build and artifact upload. The subsequent `bio-rep-038`–`041` questions, `bio-repro-30` concept check, separate 20-item WAEC Section A bank, Quiz/Quick Study/CBT routes, 14th theory task on conjugation, separate conjugation-observation practical and strengthened WAEC practical assertions are newer than that verified head; exact-head CI is pending. Artifact `MeritPrep-debug-apk` ID `16484987376`, size 21,013,492 bytes, SHA-256 `0f3f513bf1a28b664246d0a3a3c5b5c83e3841492e2d222b41f8533bc4d52a5b`. This verifies the tested source head only; device acceptance remains open.

Exact-head CI [48710828039](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48710828039) compiled app/test sources and ran 737 unit tests but failed five stale assertions: two 29-versus-30 concept-check counts, a 35-versus-36 theory-task count, a singular/plural `fungus`/`fungi` evidence assertion, and a WAEC answer-position balance assertion. The assertions were corrected and the double-fertilisation item options/distractor map were reordered without changing the correct scientific answer; the source recount is now 20 questions with five correct answers per option position. APK packaging did not run in the failed job. Follow-up CI [48711313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48711313503) then ran 737 tests with one remaining stale assertion: the 30-check reproduction inventory correctly has 90 distractor explanations, not 87. Updated the expected total to 90 in `JambBiologyDeepContentTest.kt`; 736 other tests passed. That run did not package an APK. The 38-check exact-head run [48717360179](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48717360179) failed Kotlin compilation before tests because commas were missing between the newly inserted checks `bio-repro-18`, `-35` and `-37`. Added the three separators in source commit `17e26c4a7e99f1e2f1ae6fc39c07751502e6286a`; no unit-test result or APK artifact came from the failed run. A new exact-head CI is required. The earlier source/documentation head `9dedb5eebbcab7748c1a6663d7e4ca749e0358db` passed exact-head CI [48711611864](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48711611864), including unit tests, debug APK build and upload. Artifact ID `16485667814`, 21,037,542 bytes, SHA-256 `d5951d5a305d2231cc4f8a584492d5d14421c35cc7ec81582c9be5b8086188a4`. That run predates the subsequent five-check expansion (`bio-repro-31`–`-35`); latest source-head CI is pending.

This is implementation traceability, not a claim that every syllabus requirement has been independently certified. Full academic review, WAEC primary-source verification, resource-rights review and phone/tablet acceptance remain open. The question bank is not a mastery or syllabus-completion claim.

## 6. Next work

1. Continue the outcome-by-outcome audit by checking the o5/o6 statement rows against every relevant teaching point, Context case, Virtual Lab activity and JAMB item. The new checks directly assess all five syllabus-relevant placentation patterns and fruit-category distinctions; independent review of botanical terminology and example accuracy remains open.
2. Audit every teaching point and concept check against the eleven official statement rows above; keep WAEC-only extensions separate.
3. Review all 41 questions for scientific precision, distractor plausibility and authentic JAMB difficulty.
4. Confirm the plant and mammalian Virtual Lab activities remain distinct, purposeful and gated; check that no WAEC supplemental block is dispatched twice.
5. Verify exact-head CI and install the resulting APK on a phone and tablet before considering technical acceptance.

**Status remains IN DEVELOPMENT.** Neither the question-bank migration nor the current content inventory establishes complete B7 syllabus coverage or release readiness.
