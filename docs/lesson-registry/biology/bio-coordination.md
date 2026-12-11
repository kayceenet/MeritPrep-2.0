# Biology lesson audit — Coordination, Control and Homeostasis

**Lesson ID:** `bio-coordination`  
**Development status:** IN DEVELOPMENT  
**Subject:** Biology  
**Syllabus scope:** JAMB UTME B9; separately labelled WAEC practical/theory extensions  
**Last audited:** 11 December 2026

## 1. Official syllabus boundary

The JAMB primary source is the official IBASS Biology PDF:

- https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf
- Section B, Topic 9, printed syllabus pages 33–34.

The official topic covers:

1. Nervous coordination: central and peripheral nervous systems, impulse transmission and reflex action.
2. Sense organs: skin, nose, tongue, eye and ear, their functions, and detection/correction of defects.
3. Hormonal control: animal endocrine glands and plant phytohormones.
4. Homeostasis: body-temperature and salt/water regulation, including hormonal regulation of internal conditions.

WAEC practical/theory extensions are kept separate. A current WAEC Nigeria primary Biology syllabus PDF has not been located in the official-source checks recorded in `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`; WAEC-specific scope therefore remains provisional.

## 2. Current lesson inventory

| Component | Current evidence |
|---|---|
| Lesson objectives | 9: eight mapped to JAMB B9 and one separately labelled WAEC practical extension |
| Teaching points | 34 |
| Concept checks | 43 |
| Distractor explanations | 129 |
| JAMB practice bank | 26 original objective questions, including thirteen sense-organ and vision-function items |
| WAEC theory practice | 5 original structured tasks, 41 marks |
| WAEC practical activity | Sense-organ identification and observation activity |
| Interactive examples | Reflex-arc investigation, endocrine-feedback investigation and sense-organ defect model |
| Virtual Lab | Reflex pathway explorer, coordination practical record and WAEC sense-organ practical activity |

The 43 checks include ten WAEC/extension checks. Do not count all 43 as direct JAMB B9 outcomes.

## 3. JAMB objective-to-lesson mapping

| JAMB B9 requirement | Lesson objective | Direct concept checks | JAMB practice items |
|---|---|---|---|
| Central nervous system structure and coordinating functions | Objective 1 | `bio-coord-01` to `-03`, `-28` | `bio-coord-002` |
| Peripheral nervous system and impulse transmission | Objective 2 | `bio-coord-04` to `-06` | `bio-coord-003` |
| Reflex action; reflex, voluntary and conditioned responses | Objective 3 | `bio-coord-07` to `-09` | `bio-coord-004` |
| Sense organs, stimuli, functions and selected defects | Objective 4 | `bio-coord-10` to `-12`, `-25` to `-27`, `-30`, `-31` | `bio-coord-005`, `bio-coord-015` to `-026` |
| Endocrine glands, hormones and functions | Objective 5 | `bio-coord-13` to `-15` | `bio-coord-006` to `-008` |
| Effects of auxins, gibberellins, cytokinins and ethylene | Objective 6 | `bio-coord-16` to `-18`, `-41` to `-43` | `bio-coord-011` to `-014` |
| Hormonal homeostasis, blood glucose and water balance | Objectives 7 and 8 | `bio-coord-19` to `-24` | `bio-coord-001`, `-009`, `-010` |

Stable runtime IDs map directly to the eight JAMB objectives: `jamb-bio-b9-o1` (central nervous system), `o2` (peripheral nervous system and impulse transmission), `o3` (reflex actions), `o4` (sense organs), `o5` (animal endocrine glands), `o6` (plant phytohormones), `o7` (temperature and blood-glucose homeostasis), and `o8` (salt/water balance). The WAEC practical extension is intentionally not assigned a JAMB objective ID.

The 26 question IDs are stored in `BiologyQuestionBank.kt`. Each now carries runtime `syllabusObjectiveIds` using the stable IDs `jamb-bio-b9-o1` through `jamb-bio-b9-o8`, plus a specific explanation for each of its three incorrect options. `AssessmentQuestion` retains backward compatibility through default-empty metadata fields; `AssessmentEngine.present()` preserves objective IDs and remaps distractor feedback when it shuffles answer options. The shared lesson quiz displays all supplied distractor explanations after an answer is checked. `ObjectivePracticePanel.kt` now provides a separate focused-revision session for each mapped B9 objective, using `AssessmentEngine.objectiveIds()` and `forObjective()`. It is explicitly separate from the full-topic mastery quiz; selecting a single objective cannot reduce the question set used for the strict above-80% lesson-unlock gate. The B9 objective-selection helper tests cover filtering, multi-objective questions, distinct/sorted IDs and blank-ID rejection. Other subject banks have not yet been migrated.

## 4. Plant-hormone assessment correction

The original objective 6 contained a semantic mapping defect:

- `bio-coord-16` tested ethylene and fruit ripening but was assigned to the auxin teaching point.
- `bio-coord-18` tested cytokinin and cell division but was assigned to the ethylene teaching point.
- The auxin point had no correctly mapped concept check.

The correction:

- Reassigned `bio-coord-16` to point 3 (ethylene).
- Reassigned `bio-coord-18` to point 2 (gibberellins/cytokinins).
- Added `bio-coord-41` for auxin and phototropism.
- Added `bio-coord-42` for ethylene and leaf abscission.
- Added `bio-coord-43` for gibberellin and flowering.

Objective 6 now has six checks with explicit point-index regression assertions. The lesson has 43 checks and 129 distractor explanations.

The JAMB practice bank also has four new plant-hormone items:

- `bio-coord-011`: auxin and phototropism.
- `bio-coord-012`: gibberellin and flowering.
- `bio-coord-013`: cytokinin and cell division/senescence.
- `bio-coord-014`: ethylene and fruit ripening/abscission.

## 5. WAEC structured theory and practical work

Five original WAEC-style theory tasks are now routed into the Quiz stage through `CoordinationWaecTheoryPractice()`. The tasks cover:

1. Spinal reflex pathway and protective response — 6 marks.
2. Sense-organ structures/stimuli, myopia and hypermetropia — 9 marks.
3. Endocrine glands, hormones and functions — 8 marks.
4. Auxins, gibberellins, cytokinins and ethylene — 8 marks.
5. Blood-glucose feedback, thermoregulation and ADH — 10 marks.

**Total: 41 marks.** Each task has a structured marking guide. Responses are saved locally before the marking guide can be revealed. These are original MeritPrep practice tasks, not reproduced WAEC past questions or an official WAEC marking scheme.

The WAEC practical activity `WaecSenseOrgansActivity()` provides a guided comparison of eye, ear, skin, nose and tongue. The Virtual Lab practical record also covers brain/spinal cord, neurone slides and eye/ear specimens.

## 6. Six-stage classroom routing

- **Concepts:** `JambBiologyCoordinationContent.kt` provides the nine objective blocks, teaching points and concept checks.
- **Examples:** `TopicWorkedExampleCard` and the B9 visualisation gallery provide reflex-arc, endocrine-feedback and sense-organ-defect examples.
- **Context:** `TopicScenarioLibrary` now includes a B9 dehydration scenario. It asks students to explain how increased blood osmolarity after sweating triggers ADH release and water reabsorption; `TopicScenarioActivitiesTest` verifies the explanation.
- **Virtual Lab:** `LessonVirtualLabWorkspace` invokes `BiologySupplementalLessonActivity` and `WaecBiologyNigeriaSupplementalActivity`; the former contains `ReflexArcExplorer` and `CoordinationPracticalRecord`, while the latter contains the WAEC sense-organ activity.
- **Project:** `CoordinationHomeostasisProject()` is routed into the Project stage. It investigates evaporative cooling under still-air and airflow conditions as a model for sweating, includes variables, repeatable method, safety, raw-data recording, temperature-drop/cooling-rate calculations, graphing, interpretation and an ADH extension. The 20-mark rubric is visible, and the report is saved locally.
- **Quiz:** The JAMB objective bank has 26 questions; five WAEC structured theory tasks totalling 41 marks are connected to the Quiz stage.

### Duplicate supplemental routing correction

The same `BiologySupplementalLessonActivity("bio-coordination")` block was previously rendered in both Examples and Virtual Lab. It is now excluded from Examples through `BiologySupplementalActivityPlacement` and remains available in Virtual Lab. The B9 gallery's three distinct visual examples remain in Examples. `BiologySupplementalActivityPlacementTest` protects this stage distinction.

## 7. Regression tests

- `JambBiologyDeepContentTest`: nine objectives, 34 teaching points, 43 unique checks, 129 distractor explanations and semantic plant-hormone point mapping.
- `BiologyQuestionBankTest`: 26 unique B9 questions, all mapped to stable JAMB objective IDs, each with complete per-option distractor explanations; direct assessment of all four named plant hormones, expanded sense-organ coverage and the 352-question global Biology bank total.
- `AssessmentEngineTest`: verifies objective IDs survive presentation, distractor explanations remain attached to the correct options after shuffling, and objective selection returns only mapped questions with stable distinct IDs.
- `ObjectivePracticePanel.kt`: focused B9 objective revision; does not replace or weaken the full-topic mastery quiz.
- `CoordinationWaecTheoryPracticeTest`: five theory tasks, 41 total marks and exact marking-point totals.
- `BiologySupplementalActivityPlacementTest`: confirms the B9 supplemental block is excluded from Examples and remains registered for the Virtual Lab dispatcher.
- `TopicScenarioActivitiesTest`: verifies the B9 dehydration/ADH Context scenario.
- `CoordinationHomeostasisProjectTest`: verifies cooling calculations, invalid-input handling and the 20-mark project rubric.

The previous CI run `47372667400` covered the earlier 40-check implementation only. CI run [47863827456](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47863827456) failed Kotlin compilation because the project rubric imported an inaccessible Compose `weight` property; the import was removed in commit `48743945776dbfb882657270133d9db0e455591e`. The follow-up run [47864723230](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47864723230) reached test compilation but failed because the new regression test used `prompt` instead of the actual `JambDeepCheck.question` property. Corrected in commit `5843f7e0b24e7367b408e341e632a1d21477f087`. Exact-head CI [47865504300](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47865504300) reached unit tests but failed one theory-bank coverage assertion because the test inspected only question prompts, not marking-guide content. The assertion now checks both prompts and marking points in commit `4a28e4847fbbd0f2c6f24e626d30ffb84b40b1da`. The placement regression test was also strengthened in `6411619525a1620112cb9ee50b03972f61004d71` to assert that the B9 supplemental activity remains registered for Virtual Lab routing while being excluded from Examples. No exact-head CI run/status for these corrections is visible yet; no pass or APK artifact is claimed.

## 8. Outstanding release work

1. Complete current-head unit tests and APK build after the B9 assessment, Context, Project and stage-routing changes.
2. Review the expanded sense-organ question set for academic accuracy and balance during independent Biology review; the bank now contains direct items for skin thermoreception, olfactory structure, taste papillae, hearing, vestibular balance, visual defects and accommodation.
3. Extend the objective-practice UI to other subjects only after their question banks have complete, audited objective IDs; migrate the remaining subject banks to objective IDs and per-option distractor feedback.
4. Obtain and verify the current WAEC Nigeria Biology primary syllabus before certifying WAEC coverage.
5. Obtain independent Biology subject-matter review.
6. Test the complete lesson on phone and tablet, including physical-device installation, saved responses, stage unlocking and navigation.

**Release decision:** IN DEVELOPMENT. The lesson is not certified syllabus-complete or release-approved.

## 9. CI follow-up — 7 December 2026

The exact-head run [47903587890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47903587890) compiled the app but failed three unit tests before the APK build: full-bank answer-position balance, the stale global Biology bank count and the WAEC sense-organ coverage wording.

Corrective changes on the active branch:

- Reordered the options in existing Evolution Evidence items `bio-evo-e-006` and `bio-evo-e-007`, preserving each correct answer and its explanation while balancing the 277-item bank. The current source parse confirms A/B/C/D counts of **70/69/69/69**.
- Updated the global question-bank count assertion from 270 to 277.
- Clarified the WAEC theory prompt to name the five sense organs explicitly; the assessed content already included their receptor structures and stimuli.

No lesson/check/question IDs were added, removed or renamed. The Coordination lesson remains **IN DEVELOPMENT**. The corrected exact-head CI, APK artifact, independent academic review, primary WAEC syllabus verification and physical-device checks are still pending.


## 10. Sense-organ objective-practice expansion — 11 December 2026

The JAMB B9 bank previously had limited depth for the five named sense organs. Five original items were added without changing the eight JAMB objective IDs: `bio-coord-022` assesses free-nerve-ending thermoreceptors and nociceptors in skin; `-023` assesses the location and role of the olfactory epithelium; `-024` assesses taste buds in lingual papillae and distinguishes filiform papillae; `-025` assesses semicircular canals, endolymph displacement and dynamic balance; `-026` assesses cochlear sound transduction through the organ of Corti, basilar membrane, hair cells and auditory nerve. All five map to `jamb-bio-b9-o4` and have three option-specific distractor explanations. Existing items `-015`–`-021` remain unchanged. The B9 bank now contains 26 items, with thirteen directly focused on the sense-organ objective (`bio-coord-005` and `-015`–`-026`).

Regression coverage updates `coordinationBankHasUniqueIdsAndValidKeys`, `coordinationBankCoversSkinNoseTongueEarAndVisionDefects` and `coordinationBankMapsEachQuestionToJambObjectivesAndExplainsEveryDistractor`. The global Biology question bank increases from 347 to 352; the five new correct answers occupy positions A, B, C, D and C, bringing the full bank to an exactly balanced 88 correct answers per position. The first exact-head run [48701770081](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48701770081) failed two assertions: a test expected the wrong thermoreceptor wording and the answer-position expectation was off by one. Added `bio-coord-026` at answer position C and corrected the assertion, restoring exact 88/88/88/88 balance. Combined run [48702661368](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48702661368) then failed Kotlin compilation because the new question lacked a separating comma and the Context selector lacked a `Row` import; corrected in `e9f25c1db718a0ccda9d60538ab0befc978e70f6` and `dd9bfe058d57cbaa5d3bd330353c428d9389af7f`. A fresh exact-head CI is pending; the lesson remains IN DEVELOPMENT pending independent Biology review, WAEC primary-source verification, resource-rights review and physical-device acceptance.
