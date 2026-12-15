# MeritPrep 2.0 — Lesson Development Registry

**Version:** 1.0  
**Purpose:** Lesson-level source of truth for ownership, syllabus traceability, development status, change history and duplicate prevention.  
**Applies to:** Every subject and every individual lesson in MeritPrep 2.0.  
**Relationship:** This registry complements `MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; it does not replace subject crosswalks or the academic/release standards.

> **Critical rule:** Never create, replace, rename or substantially rewrite a lesson until its stable ID, current source files, syllabus mappings, existing content, dependencies and history have been inspected. Existing content is presumed intentional until evidence shows otherwise. Improvements should be additive and targeted; destructive replacement requires an explicit reason, a preserved change history and regression evidence.

## 1. The unit of tracking

### Current Biology lesson records

- `bio-ecology-factors`: `docs/lesson-registry/biology/bio-ecology-factors.md`
- `bio-interactions`: `docs/lesson-registry/biology/bio-interactions.md` (C2 statement mapping, six-stage evidence and acceptance gates)


A lesson is a stable, identifiable learning unit, not merely a screen or a Kotlin file. Each lesson has:

- A permanent `lesson_id` (never recycled).
- One canonical catalogue entry and learner-facing title.
- One or more implementation files, which may be shared with other lessons.
- Exact JAMB/WAEC syllabus statement references.
- Stable objective IDs and teaching-point/concept IDs.
- Stage-level records for Concepts, Examples, Context, Virtual Lab, Project and Quiz.
- Linked visuals, activities, practical tasks, question sets and marking rubrics.
- Prerequisites, dependent lessons and shared resources.
- Current content version, last changed commit and change reason.
- Review, test and release evidence.

A lesson may span several source files. A source file may support several lessons. Therefore, **do not assume file name equals lesson identity**. The canonical ID and catalogue/crosswalk mappings define identity.

## 2. Stable identifiers

Use lowercase, permanent IDs with a subject prefix and meaningful topic slug:

- Biology: `bio-growth`, `bio-cell`, `bio-environment`.
- Chemistry: `chem-atomic-structure` (follow existing repository naming conventions).
- Physics: `phys-measurement` (follow existing repository naming conventions).
- Mathematics: `math-algebra` (follow existing repository naming conventions).

Objective IDs should be stable beneath a lesson, e.g. `bio-growth.obj-01`. Teaching-point IDs should be stable beneath an objective, e.g. `bio-growth.obj-01.tp-03`. Concept checks, activities and questions must carry their own stable IDs and map to the relevant objective/teaching point.

Do not renumber IDs just because content is reordered. Retire an ID with a reason; never silently reuse it. When two lessons are intentionally consolidated, preserve both old IDs as retired/redirected records and document the migration. When one lesson is split, record the source lesson and the new successor IDs.

## 3. Status model

Use the following statuses at the lesson level:

| Status | Meaning |
|---|---|
| NOT INVENTORIED | Lesson identity/source not yet inspected. |
| MAPPED | Syllabus requirements and intended lesson identity are recorded; content audit is pending. |
| DRAFT | A lesson draft exists but does not yet meet the full teaching standard. |
| IN DEVELOPMENT | A specific gap is actively being addressed. |
| IMPLEMENTED | Content/stages exist in source; quality/release evidence may be incomplete. |
| CONTENT AUDITED | Existing content has been checked for scope, depth, duplication and syllabus traceability. |
| ASSESSED | Relevant JAMB/WAEC assessments and feedback are mapped and checked. |
| MASTERY-READY | Instruction, practice, feedback, remediation and learner progression meet the mastery standard. |
| ACADEMIC REVIEW | Submitted for independent subject review; not yet approved. |
| VERIFIED | Official syllabus alignment, academic review, relevant tests and release gates have passed with recorded evidence. |
| BLOCKED | An external source, review, device or unresolved dependency prevents progress. |
| RETIRED | Lesson has intentionally been replaced/merged; successor and migration are recorded. |

Do not collapse these statuses into a single vague “complete” checkbox. A lesson can be IMPLEMENTED but not ASSESSED, or ASSESSED but awaiting independent review.

## 4. Current Biology inventory baseline

This is an initial inventory based on the current JAMB Biology crosswalk, Biology curriculum map and implementation source inspection. The 24 IDs below are the mapped Biology lesson units. The 16 deep-content units are recorded in the master development register/PR #6; the remaining units have authored drafts/mappings but still require depth and quality audits. **These statuses are not academic sign-off.** Exact per-objective counts and activity links must be refreshed from source when each lesson is next audited.

| Lesson ID | Current lesson title / scope | Main implementation source (initial pointer) | Baseline status | Next required audit |
|---|---|---|---|---|
| `bio-cell` | Living organisms and cell organisation | `BiologyCourse.kt`, `LearningCatalog.kt`, `JambBiologyDeepContent.kt` | IMPLEMENTED | Audit each syllabus statement, teaching-point checks, diagrams, microscopy and practical assessment. |
| `bio-classification` | Classification and diversity of organisms | `JambBiologyDeepContent.kt` (dispatcher), `JambBiologyEvolutionContent.kt` (canonical content and `EvolutionClassificationLab`) | IMPLEMENTED | Audit diagnostic features, keys, life histories, taxonomy limits and specimen work; verify the classification activity's actual route. |
| `bio-adaptation` | Structural, functional and behavioural adaptation | `JambBiologyAdaptationContent.kt` | IMPLEMENTED | Audit every adaptation category, habitat example, interactive scenario and exam mapping. |
| `bio-plant-anatomy` | Plant and mammalian internal structure | `JambBiologyPlantAnatomyContent.kt` | IMPLEMENTED | Audit transverse sections, tissues, organ positions/functions, diagrams and specimen stations. |
| `bio-nutrition` | Nutrition | `JambBiologyNutritionContent.kt` | IMPLEMENTED | Audit photosynthesis, mineral nutrition, feeding, digestion, food tests and practical marking. |
| `bio-transport` | Transport | `JambBiologyTransportContent.kt` | IMPLEMENTED | Audit transport media, circulation, plant transport, osmosis/diffusion and data tasks. |
| `bio-respiration` | Respiration | `JambBiologyRespirationContent.kt`; `BiologyQuestionBank.kt`; `TopicScenarioActivities.kt`; `BiologySupplementalActivities.kt`; `BiologyCellProject.kt`; `docs/lesson-registry/biology/bio-respiration.md` | IMPLEMENTED | Nine deep objective groups, 18 teaching points, 27 concept checks, 19 mapped original Quiz questions with option-specific feedback, six Context cases, yeast gas-volume/rate Virtual Lab and 26-mark controlled fermentation Project. Exact-head Android CI [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151) passed on `a3135f65054728fe24869beac5bcf40cbde96d54` (unit tests, debug APK build and artifact upload). Independent Biology review, teacher practical validation, WAEC primary-source mapping, external-resource rights and device acceptance remain open. |
| `bio-excretion` | Excretion and osmoregulation | `JambBiologyExcretionContent.kt`; `BiologyQuestionBank.kt`; `BiologyQuestionBankTest.kt`; `TopicScenarioActivities.kt`; `TopicScenarioActivitiesTest.kt`; `BiologyCellProject.kt`; `BiologyCellProjectTest.kt`; `BiologySupplementalActivities.kt`; `LearningCatalog.kt`; `docs/lesson-registry/biology/bio-excretion.md` | IMPLEMENTED | Five objective groups, 15 teaching points and 15 concept checks retained. The 14-item original Quiz bank maps all five internal B5 IDs and has 42 option-specific distractor explanations; five selectable Context cases cover all five groups; existing nephron-filtration Virtual Lab retained; added non-destructive plant-product survey Project with a 26-mark rubric and five project-verification questions. The five internal IDs map one-to-one to the five official JAMB B5 outcomes, checked against IBASS Biology PDF Section B Topic 5, printed page 31, on 13 December 2026. Global Biology bank: 392 questions, 98 correct answers per option. Exact-head CI pending on corrected implementation commit `92a0e0483fdbaff162438b9fdd4f1999693606b1`; independent Biology review, WAEC primary-source mapping and device acceptance remain open. |
| `bio-support` | Support and movement | `JambBiologySupportContent.kt`; `BiologyQuestionBank.kt`; `BiologyQuestionBankTest.kt`; `docs/lesson-registry/biology/bio-support.md` | IMPLEMENTED | Nine objectives, 27 teaching points and 27 concept checks; 23 original JAMB practice items mapped to all nine B6 objective IDs, with 69 option-specific distractor explanations. Added a hydrostatic-skeleton segment simulation and a data-driven plant-tropism investigation with simulated replicate data, calculated means, a graph and evaluation; routed the lab into Virtual Lab and removed duplicate Examples placement of the supplemental lever explorer. Embedded the existing 10-mark original WAEC-style structured theory task in the B6 Quiz stage and retained the specimen/drawing practical in Virtual Lab. Exact question/objective mapping, distractor completeness, simulation data and placement are tested. Exact-head CI [48703453196](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48703453196) passed unit tests, debug APK build and artifact upload for the combined B9+B6 batch. This is objective traceability and formative practice, not independent academic certification or proof of mastery. WAEC primary-source verification, independent review and device acceptance remain open. |
| `bio-reproduction` | Reproduction | `JambBiologyReproductionContent.kt`; `BiologyQuestionBank.kt`; `BiologyQuestionBankTest.kt`; `TopicScenarioActivities.kt`; `TopicScenarioActivitiesTest.kt`; `BiologySupplementalActivities.kt`; `LessonVirtualLabWorkspace.kt`; `LearningCatalog.kt`; `BiologyTheoryScreen.kt`; `BiologyTheoryBank.kt`; `BiologyTheoryBankTest.kt`; `BiologyWaecObjectiveBank.kt`; `BiologyWaecObjectivePractice.kt`; `BiologyWaecObjectiveBankTest.kt`; `ObjectivePracticePanel.kt`; `CbtScreen.kt`; `CbtModeTest.kt`; `MainActivity.kt`; `WaecBiologyNigeriaSupplementalActivities.kt`; `WaecBiologyActivityRoutesTest.kt` | IMPLEMENTED | Eight local teaching blocks, 11 official JAMB outcomes in `JambBiologyReproductionSyllabusMap`, 28 teaching points, 28 dedicated worked Examples with exam-focus notes and 38 concept checks (114 option-specific distractor explanations). The 41 original JAMB practice items map to all 11 outcomes and have 123 specific distractor explanations. Nine selectable Context cases cover all 11 outcomes with 18 targeted distractor explanations. Virtual Lab routes the flower sequence explorer, flower dissection/pollination practical and fertilisation/development model separately from WAEC pollen-tube/specimen activities; duplicate WAEC supplemental dispatch was removed. The Quiz stage now automatically exposes a separate 20-item WAEC Section A reproduction objective drill and all 14 WAEC structured-theory tasks, including Paramecium/Spirogyra conjugation, separately from the 41-item JAMB objective bank. The 20-question WAEC set has 60 distractor explanations, a 20-minute topic-drill timer and concise `WAEC • Strand` labels; it is not a full Paper 1 mock; WAEC practical routes include a six-stage conjugation observation model using prepared slides/photomicrographs; its internal strand keys still require confirmation against a current WAEC primary syllabus. Outcome representation: o1=4, o2=3, o3=3, o4=3, o5=3, o6=4, o7=3, o8=5, o9=4, o10=4, o11=5. Full syllabus coverage, independent Biology review and WAEC primary-source verification remain open. Previous exact-head CI passed on `6b06055f9fccc5421933cf262158d55147a00124` in run `48708301516` (unit tests, debug APK and artifact upload); artifact ID `16484987376`, 21,013,492 bytes, SHA-256 `0f3f513bf1a28b664246d0a3a3c5b5c83e3841492e2d222b41f8533bc4d52a5b`. Subsequent B7 questions `bio-rep-038`–`041`, concept check `bio-repro-30`, the separate 20-item WAEC Section A bank (including Chlamydomonas and conjugation-mechanism items), 20-minute CBT configuration, Quiz/Quick Study/CBT routes and WAEC theory-bank expansion require exact-head CI. Detailed record: `lesson-registry/biology/bio-reproduction.md`. |
| `bio-growth` | Growth and seed germination | `JambBiologyGrowthContent.kt`; `SeedGerminationInquiryActivity.kt`; `BiologyCellProject.kt`; `BiologyGrowthProjectWorkspace.kt`; `GrowthWaecObjectivePractice.kt`; `GrowthWaecTheoryPractice.kt`; `WaecBiologyNigeriaSupplementalActivities.kt` | IMPLEMENTED | Source audit: 7 objectives, 22 teaching points, 39 concept checks and 117 distractor explanations; 24 original JAMB Growth topic-bank items (five mapped directly to B8); 13 WAEC objective items; 12 WAEC theory tasks/85 marks; controlled germination project with 26-mark rubric and locally saved structured report. WAEC objective bank has now been connected to the Quiz stage. Growth activity routing now keeps the short condition model and cell-division explanation in Examples while placing inquiry/practical activities in Virtual Lab; the route registry/test prevents overlap. The direct JAMB B8 matrix currently identifies seven checks (`bio-growth-01`, `-04`, `-05`, `-28`, `-07`, `-08`, `-09`); root/shoot regions and tropisms map to B6, phytohormone effects to B9 and meiosis to D2. Keep WAEC extensions separate. Detailed record: `lesson-registry/biology/bio-growth.md`. Stage-separation CI `47858581704`, WAEC practical-route CI `47859228821` and Growth question-bank CI `47860019708` all passed unit tests, APK build and artifact upload. The latest question-bank artifact is 20,609,306 bytes (SHA-256 `1abfda201f254c8348a704e5f79c5c92336e39ead2c5aeca3d34b577aa293d39`). All 24 question IDs have source-controlled syllabus mappings in the crosswalk. The runtime `AssessmentQuestion` model supports optional syllabus-objective IDs and per-option distractor explanations. The B9 bank is migrated; five direct B8 Growth questions now carry runtime objective IDs and complete distractor feedback. The other 19 Growth items remain in the full-topic quiz but are intentionally unmapped until their cross-topic objectives or provisional WAEC scope are verified. Focused objective practice displays only mapped items. Full syllabus/independent academic review, WAEC primary-source verification and device acceptance remain open. |
| `bio-coordination` | Coordination, sense organs and homeostasis | `JambBiologyCoordinationContent.kt`; `BiologyQuestionBank.kt`; `CoordinationWaecTheoryPractice.kt`; `CoordinationHomeostasisProject.kt`; `TopicScenarioActivities.kt`; `BiologySupplementalActivities.kt`; `LearningCatalog.kt`; `data/ContentModels.kt`; `data/AssessmentEngine.kt`; `JambBiologyDeepContentTest.kt`; `BiologyQuestionBankTest.kt`; `data/AssessmentEngineTest.kt`; B9 theory/project/context/placement tests | IMPLEMENTED | 9 objectives (8 JAMB-mapped plus WAEC practical extension), 34 teaching points, 43 concept checks and 129 distractor explanations; 26 original JAMB practice items and five WAEC structured-theory tasks (41 marks). Corrected plant-hormone point mapping and added auxin/phototropism, ethylene/abscission and gibberellin/flowering checks plus four named-hormone practice items. Added a 20-mark evaporative-cooling/homeostasis project and a dehydration/ADH Context scenario. The supplemental B9 activity block is now Virtual Lab-only to prevent duplication in Examples. See [B9 statement-to-lesson matrix](JAMB_BIOLOGY_STATEMENT_CROSSWALK.md). CI [47863827456](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47863827456) failed Kotlin compilation on an inaccessible Compose `weight` import; it was removed in `48743945776dbfb882657270133d9db0e455591e`. Follow-up CI [47864723230](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47864723230) failed test compilation because a regression assertion used `prompt` instead of `JambDeepCheck.question`; corrected in `5843f7e0b24e7367b408e341e632a1d21477f087`. Exact-head CI [47865504300](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47865504300) failed one theory-bank coverage assertion because it searched prompts only; commit `4a28e4847fbbd0f2c6f24e626d30ffb84b40b1da` corrects the test to inspect prompts and marking points. The theory-bank test correction is in `4a28e4847fbbd0f2c6f24e626d30ffb84b40b1da`; supplemental placement coverage was strengthened in `6411619525a1620112cb9ee50b03972f61004d71` to assert B9 remains registered for Virtual Lab. The first exact-head run `48701770081` failed two assertions and combined run `48702661368` failed Kotlin compilation on a missing question separator and `Row` import; corrected in `e9f25c1db718a0ccda9d60538ab0befc978e70f6` and `dd9bfe058d57cbaa5d3bd330353c428d9389af7f`. B9+B6 exact-head CI [48703453196](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48703453196) passed unit tests, debug APK build and artifact upload on `63844588248993bca21f1a6b441dd2130f3d1315`; artifact SHA-256 `1f6fda52837efdeaa656c8fdc634d136479c8d34ca555f641aadc88076c33224`. New items `bio-coord-022`–`-026` extend skin thermoreception/nociception, olfactory-epithelium location, taste papillae, semicircular-canal balance and cochlear sound transduction; the full direct o4 practice set contains `bio-coord-005` and `-015`–`-026` (13 items). The shared `AssessmentQuestion` model and presentation engine now support objective IDs and per-option distractor explanations with backward-compatible defaults; all 26 B9 practice items have been migrated and the lesson quiz displays their feedback. Objective-filtered B9 revision is implemented in `ObjectivePracticePanel.kt` and tested through `AssessmentEngineTest`; it does not alter the full-topic mastery quiz or its unlock threshold. Migration of other subject banks remains open. Independent Biology review, WAEC primary-source verification and device acceptance remain open. |
| `bio-ecology-factors` | Ecological factors affecting distribution | `JambBiologyEcologyFactorsContent.kt`; `TopicScenarioActivities.kt`; `LearningCatalog.kt`; `BiologyQuestionBank.kt` | IN DEVELOPMENT | Four instructional objectives / 12 points / 12 checks; three official JAMB C1 objectives mapped to eleven direct Quiz items; estuary survey Context distinguishes association from causation; habitat-distribution and instrument-selection Virtual Lab activities; field-study Project and separately labelled WAEC tolerance-range practical. [Lesson audit record](lesson-registry/biology/bio-ecology-factors.md). Exact-head CI, independent Biology review, WAEC primary-source verification for extension, rights and device acceptance remain open. |
| `bio-interactions` | Symbiosis, ecosystem processes and energy flow | `JambBiologyInteractionsContent.kt` | IMPLEMENTED | Audit interaction types, food webs, trophic levels and nutrient cycles. |
| `bio-habitats` | Natural habitats | `JambBiologyHabitatsContent.kt`; `NaturalHabitatActivities.kt`; `TopicScenarioActivities.kt`; `LearningCatalog.kt`; `BiologyQuestionBank.kt`; `BiologyQuestionBankTest.kt` | IN DEVELOPMENT | 3 local objectives, 9 teaching points, 14 concept checks and 42 distractor explanations. Quadrat Context, simulated five-replicate Virtual Lab and 20-mark field Project retained. Five Quiz items (`bio-hab-011`–`-015`) map to the two official C3 objectives; ten legacy items (`bio-hab-001`–`-010`) remain intentionally unmapped supporting questions with complete option-specific feedback. Exact-head CI [48503811284](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48503811284) passed tests, debug APK build and upload on `c8170292d58964804c46b699edd8c5906ae5e4bf` (artifact `16381218884`). Academic review, WAEC source verification, rights review and device acceptance remain open. Detailed record: `lesson-registry/biology/bio-habitats.md`. |
| `bio-biomes` | Nigerian biomes | `JambBiologyBiomesContent.kt`; `BiologyQuestionBank.kt`; `JambBiologyDeepContentTest.kt`; `BiologyQuestionBankTest.kt` | IN DEVELOPMENT | Six local objectives, 18 teaching points and 26 concept checks. Six-stage route includes a worked Example, dedicated regional-evidence Context, interactive Virtual Lab, assessed Project and mapped JAMB Quiz plus separately labelled WAEC practice. Four Quiz items (`bio-biome-011`–`-014`) added; nine of 14 items map to the two official C4 objectives, while five supporting items remain unmapped. All 14 items have distinct option-specific distractor feedback. Exact-head Android CI [48555043834](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48555043834) passed unit tests, debug APK build and artifact upload on `b46da1d71beae9f1948727badb26de4ef9aacfe7` (artifact `16409168024`). Academic/WAEC/rights/device acceptance remain open. Audit: `lesson-registry/biology/bio-biomes.md`. |
| `bio-populations` | Ecology of populations and succession | `JambBiologyPopulationContent.kt`; `BiologyVisuals.kt`; `BiologyInteractiveLessonActivities.kt`; `PopulationSamplingSimulation.kt`; `PopulationEcologyFieldProject.kt`; `LearningCatalog.kt` | IN DEVELOPMENT | Six objectives, 15 teaching points, 30 concept checks and 90 distractor explanations. EXAMPLES: density/frequency/grid-cover estimator. LAB: random/systematic quadrat simulation, point-intercept percentage-cover practical and succession explorer. PROJECT: locally saved 10+-quadrat field record, raw-data table, proportional bar chart and 30-mark rubric. Latest verified CI in the lesson audit predates the final field-project and route changes; current-head CI and APK verification remain pending. JAMB C5 statement-level audit: six requirements have direct assessment evidence; four remain PARTIAL (competition-producing resources, integrated population-pressure relationship, full biotic factor list, and full abiotic factor list). Next: targeted Objective 2 assessment additions. WAEC crosswalk remains provisional; practical, academic and device audits remain open. [Lesson audit record](lesson-registry/biology/bio-populations.md). |
| `bio-soil` | Soil ecology | `JambBiologySoilContent.kt`; `LearningCatalog.kt`; `BiologySupplementalActivities.kt`; `GuidedInvestigationActivity.kt`; `SoilWaterMovementLab.kt`; `BiologySoilLearningActivities.kt`; `ScienceMediaCatalog.kt` | IN DEVELOPMENT | Six objectives, 16 teaching points, 27 concept checks and 81 option-specific distractor explanations. New C6 assessment checks cover particle-size measurement, soil air/water/organic-matter/capillarity practicals, monocropping-related fertility loss, compaction/leaching/erosion, and named conservation practices. Virtual Lab now presents distinct water-retention and soil-composition/capillarity investigations; guided water-retention task and 26-mark conservation field project retained. Exact-head CI [48592655268](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48592655268) passed on `250d930f1df62461d8b7a8eaa52da786f3700120`; artifact `16427695952`. WAEC primary-source verification, independent academic review, practical-method review, rights and device acceptance remain open. [Lesson audit record](lesson-registry/biology/bio-soil.md). WAEC primary-source verification, independent academic review, rights and device acceptance remain open. |
| `bio-environment` | Humans, health and the environment | `JambBiologyEnvironmentContent.kt`; `LearningCatalog.kt`; `HumanEnvironmentLearningActivities.kt`; `BiologySupplementalActivities.kt`; `GuidedInvestigationActivity.kt`; `ScienceMediaCatalog.kt` | IN DEVELOPMENT | 8 lesson objective blocks (7 JAMB-mapped plus 1 supplementary drug-abuse block), 18 teaching points and 51 checks (153 mapped distractor explanations). C7 content covers named diseases, health agencies, pollution controls, conservation bodies, desertification and Nigerian protected-area locations; includes transmission-chain virtual lab, pollution exploration and 26-mark community environmental-health project. [Lesson audit record](lesson-registry/biology/bio-environment.md); [JAMB C7 statement matrix](lesson-registry/biology/bio-environment-c7-matrix.md). The latest checks `bio-environment-41`–`-51` target prior statement-level assessment gaps. Exact-head CI [48593964338](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48593964338) passed on `1774a5999e911ce38c8aab1f72b7334391399a12`, including unit tests, debug APK build and artifact upload. WAEC primary-source verification, independent academic/public-health review, external-resource rights and device acceptance remain open. |
| `bio-variation` | Variation in populations | `JambBiologyVariationContent.kt`; `VariationLearningActivities.kt`; `LearningCatalog.kt` | IN DEVELOPMENT | Six objectives, 12 teaching points and 18 checks; frequency-distribution lab now calculates class frequencies and displays a frequency-bar chart; 26-mark plant-variation field project and three topic-specific verification checks. [Lesson audit record](lesson-registry/biology/bio-variation.md). JAMB statement review, WAEC primary-source verification, academic review and device acceptance remain open. |
| `bio-heredity` | Heredity and genetics | `JambBiologyHeredityContent.kt`; `HeredityLearningActivities.kt`; `LearningCatalog.kt`; `BiologyQuestionBank.kt` | IN DEVELOPMENT | 10 lesson objectives, 22 teaching points, 36 concept checks and 108 mapped distractor explanations. JAMB D2 bank: 51 mapped questions (o1=3, o2=5, o3=4, o4=4, o5=9, o6=4, o7=4, o8=4, o9=4, o10=4, o11=6); global Biology bank: 334 questions, key distribution A=84, B=84, C=83, D=83. Fourteen-panel inheritance/DNA/meiosis/trait-classification Virtual Lab; 22 worked Examples (one per teaching point); 12 Context cases across all eleven D2 outcome keys, now with option-specific feedback for both distractors; five assessed Project tracks, including breeding with raw offspring records and a 26-mark rubric. Outcomes 6–7 include crop/livestock selection and inbreeding-risk applications; outcome 8 includes four quiz items on GMO biosafety, somatic therapy, therapy-evidence quality and germline ethics (`bio-her-026`, `-027`, `-050`, `-051`). [Lesson audit record](lesson-registry/biology/bio-heredity.md). Exact-head CI for the latest Context-feedback and stage-regression batch is pending; independent Biology review, current WAEC primary-source verification, resource-rights review and device acceptance remain open. |
| `bio-biotechnology` | Biotechnology | `JambBiologyBiotechnologyContent.kt`; `BiotechnologyLearningActivity.kt`; `LearningCatalog.kt` | IN DEVELOPMENT | Six objectives, 12 teaching points and 24 checks (72 mapped distractor explanations); yeast-fermentation rate investigation; industry-design project with a 26-mark rubric and three topic-specific verification checks. Direct JAMB D3 sectors are separated from WAEC microbial/industrial/fuel extensions. [Lesson audit record](lesson-registry/biology/bio-biotechnology.md). Primary-source, academic and device verification remain open. |
| `bio-evolution-theory` | Theories and mechanisms of evolution | `JambBiologyEvolutionTheoryContent.kt`; `EvolutionLearningActivity.kt`; `LearningCatalog.kt` | IN DEVELOPMENT | Six instructional objectives / 12 points / 24 checks (72 distractor explanations); two official E1 statements mapped to objectives 1,5 and 2,3,6; four direct Quiz items; antibiotic-resistance Context; natural-selection Virtual Lab; 26-mark project. Statement-to-check matrix and regression test added. [Lesson audit record](lesson-registry/biology/bio-evolution-theory.md). Independent academic review, WAEC primary-source verification for extensions, CI and device acceptance remain open. |
| `bio-evolution-evidence` | Evidence of evolution | `JambBiologyEvolutionEvidenceContent.kt`; `EvolutionEvidenceLearningActivity.kt`; `LearningCatalog.kt` | IN DEVELOPMENT | Six instructional objectives / 12 points / 28 checks (84 distractor explanations); four official E2 statements mapped to all six teaching objectives; nine direct Quiz items; island-lizard Context; stratigraphy Virtual Lab; five-category 26-mark evidence project; four WAEC theory tasks / 27 marks. Statement-to-check matrix and regression test added. [Lesson audit record](lesson-registry/biology/bio-evolution-evidence.md). Independent academic review, WAEC primary-source verification, CI and device acceptance remain open. |

**Inventory caution:** “IMPLEMENTED” for the first 16 means substantial deep-content implementation is recorded; it does not mean all WAEC requirements, every official statement or every release criterion has been verified. “DRAFT” identifies units needing an explicit depth/content audit; it does not mean no implementation exists. Reconfirm all source pointers against the current tree before editing.

## 5. Per-lesson development checklist

Copy this checklist into a lesson's audit record or linked issue. A checkbox is only PASS when the evidence location is supplied.

### A. Identity and protection
- [ ] Stable lesson ID confirmed in catalogue and crosswalk.
- [ ] No duplicate lesson ID or competing canonical lesson found.
- [ ] Current title, implementation files, tests and routes recorded.
- [ ] Existing authored content reviewed before editing.
- [ ] Shared source files and dependent lessons identified.
- [ ] Existing activities, visuals, questions and practical routes inventoried.
- [ ] Current commit and content version recorded.
- [ ] Scope of proposed edit stated; unrelated sections are out of scope.

### B. Syllabus and objective traceability
- [ ] Current official JAMB source/version verified.
- [ ] Current official WAEC source/version verified, or explicitly marked provisional/blocked.
- [ ] Each exact syllabus statement has a stable reference and source location.
- [ ] Every statement maps to one or more objective IDs in this lesson.
- [ ] Every objective is measurable and has teaching evidence.
- [ ] JAMB-only, WAEC-only and overlapping requirements are distinguished.
- [ ] Prerequisites and cross-lesson dependencies are mapped.
- [ ] No objective is counted twice as separate coverage without justification.

### C. Teaching completeness
For every objective and examinable concept:
- [ ] Concepts: beginner explanation, formal treatment, mechanism/conditions, examples, exceptions and misconceptions.
- [ ] Examples: worked reasoning, examination-style and unfamiliar application.
- [ ] Context: accurate real-life/Nigerian application where appropriate.
- [ ] Visuals: diagram/animation/model when useful, with scientific validation and rights record.
- [ ] Virtual Lab: guided investigation when appropriate, otherwise reasoned N/A.
- [ ] Project: applied task/practical portfolio when appropriate, otherwise reasoned N/A.
- [ ] Quiz: JAMB objective and WAEC theory/practical/data assessment as appropriate.
- [ ] Concept checks map to individual teaching points; all examinable points are assessed.
- [ ] Feedback explains the correct answer and each distractor specifically.
- [ ] Remediation and fresh transfer practice exist for weak concepts.

### D. Practical and assessment coverage
- [ ] Practical skill and apparatus requirements identified.
- [ ] Safety, method, variables, observation, recording and evaluation covered where relevant.
- [ ] Objective question coverage mapped to statements and cognitive demand.
- [ ] Theory questions include expected marking points and acceptable equivalents.
- [ ] Practical/data questions include valid observations, units, calculations and rubrics.
- [ ] Question provenance is recorded; generated questions are not labelled past questions.
- [ ] Duplicate and near-duplicate question scan completed.
- [ ] No question contradicts another lesson's definitions, notation or answer key.

### E. Reuse and redundancy audit
- [ ] Search existing repository for the same concept before creating new content.
- [ ] Search question bank, activities, visual catalogues and practical dispatcher for existing equivalents.
- [ ] Decide explicitly: reuse existing resource, extend it, link to it, or create a genuinely new resource.
- [ ] Shared foundational explanations have a canonical owner; other lessons reference/recall them rather than copy full explanations.
- [ ] Repeated syllabus concepts are taught at the correct depth for each context and cross-linked, not duplicated verbatim.
- [ ] No second lesson, activity or route is introduced for an already-owned ID.
- [ ] No old implementation is deleted until replacement and dependent routes/tests are verified.

### F. Engineering and regression
- [ ] Lesson catalogue entry and routing use the stable ID.
- [ ] Objective, teaching-point, activity, question and media IDs are unique.
- [ ] Mapping is deterministic; no duplicate or unreachable routing branches.
- [ ] Unit tests cover identity, mapping, activity routing and content-quality invariants.
- [ ] Existing learner progress and stored references remain compatible.
- [ ] Phone/tablet layout and offline behaviour checked where affected.
- [ ] Relevant unit tests pass.
- [ ] Android build and CI pass on the exact resulting commit.
- [ ] Physical-device test status recorded honestly.

### G. Review and release
- [ ] Content audit complete.
- [ ] Subject specialist review complete or explicitly pending.
- [ ] All review comments resolved or documented.
- [ ] Lesson release checklist completed.
- [ ] Lesson status updated with evidence.
- [ ] Change log updated with exact commit and summary.
- [ ] Master development register updated if subject/project status changes.

## 6. Duplicate and overwrite prevention rules

1. **One canonical owner per concept.** A concept may appear in several lessons when syllabus contexts differ, but the canonical foundational explanation is identified. Other lessons teach the required application and link back; they do not paste a second full copy.
2. **Search before authoring.** Search stable IDs, exact concept names, synonyms, question stems, activity names and relevant source files before creating a new item.
3. **Stable IDs are immutable.** Do not generate new IDs to make an existing lesson appear new.
4. **No blind file replacement.** Fetch the current file and inspect the target block. Apply a narrow change. Never replace a whole lesson file to fix one explanation or add one objective.
5. **Protect concurrent work.** Re-fetch the target file immediately before writing and use the latest blob SHA. If it changed, inspect and reconcile; do not force an overwrite.
6. **Keep a change log.** Each edit records date, lesson ID, changed IDs/files, reason, prior state, new state, commit and tests.
7. **Preserve learner progress.** Content ID changes require an explicit migration/alias plan; do not silently orphan saved progress or assessment history.
8. **Detect duplicates in CI.** Tests should fail on duplicate lesson IDs, objective IDs, activity IDs and question IDs, and on unresolved crosswalk IDs.
9. **Do not duplicate shared media or activities.** Reuse a canonical resource ID and route it into multiple lessons only where the teaching context warrants it.
10. **Retire rather than erase.** Superseded lessons/questions/activities retain a tombstone or redirect record and rationale.

## 7. Change log template

Append one row for every lesson change. Do not overwrite prior entries.

| Date | Lesson ID | Changed objective / teaching-point / resource IDs | Files | Change type | Reason / gap addressed | Duplicate/reuse decision | Tests / review | Commit |
|---|---|---|---|---|---|---|---|---|
| YYYY-MM-DD | `bio-growth` | `bio-growth.obj-01.tp-03` | `JambBiologyGrowthContent.kt` | Example: targeted correction | State exact defect or syllabus statement | Reused existing activity / no duplicate resource | Test name and result | Full SHA |

Change types: `NEW`, `EXTEND`, `CORRECT`, `REFACTOR`, `REUSE`, `RETIRE`, `MIGRATE`. Do not call a change NEW if it expands an existing lesson.

| 2026-12-07 | `bio-evolution-theory`, `bio-evolution-evidence` | Assessed evolution projects and topic-specific verification | `EvolutionLearningActivity.kt`; `EvolutionEvidenceLearningActivity.kt`; `LearningCatalog.kt`; `EvolutionLearningActivityTest.kt`; `EvolutionEvidenceLearningActivityTest.kt`; `LearningCatalogTest.kt`; two lesson audit records | `EXTEND` | Added a 26-mark rubric and three topic-specific verification checks to the E1 natural-selection investigation; added a 26-mark rubric and three topic-specific checks to the E2 evidence-synthesis project. | Preserved E1's 24 checks and E2's 28 checks, their existing lab/project routes and separate lesson identities. | Commits `20ee4a02e528c34ba2b146bd6cd70c650a73c407`, `4b133064a9679acc0e1b4de6dd1a5f8f77b05c49`, `6e10c080480a6d0c0073e5e14b60b5e3a8de6d53`, `2a08a7a662ef64a97d0d9c4923ed38ec854e85f7`, `efcdb29a8550cb7d6f15f2e4843ebc8deee54369`. Current-head CI pending. |

| 2026-12-07 | `bio-biotechnology` | Assessed industry-design project | `BiotechnologyLearningActivity.kt`; `LearningCatalog.kt`; `BiotechnologyLearningActivityTest.kt`; `LearningCatalogTest.kt`; `docs/lesson-registry/biology/bio-biotechnology.md` | `EXTEND` | Added a visible 26-mark rubric to the existing industry-design project and three topic-specific verification questions covering tissue-culture asepsis, recombinant therapeutic-protein purification and fermentation versus pasteurisation. | Preserved the lesson ID, 24 concept-check IDs, existing fermentation investigation and existing project route; no duplicate lab or project created. | Commits `446972aa26402b0dfce266d2d7aa4d7db4cff4ad`, `8f1a44e55efa6aa86e96563ecbf0552c43a9d6b4`, `84d3ec9d1dc7fc718d43d9d6ba952a4b2d009c88`, `e0433147c2a1c262be8d686265eb6f0f0dd4d8d1`; CI [47731690778](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731690778) passed unit tests, debug APK build and artifact upload. |

| 2026-12-07 | `bio-heredity` | Breeding-project assessment and lesson-level verification | `HeredityLearningActivities.kt`; `LearningCatalog.kt`; `HeredityLearningActivitiesTest.kt`; `JambBiologyDeepContentTest.kt`; `LearningCatalogTest.kt`; `docs/lesson-registry/biology/bio-heredity.md` | `EXTEND` | Added optional expected-versus-observed offspring proportion analysis, a 26-mark breeding-programme rubric, three topic-specific project-verification checks and exact lesson coverage tests. | Preserved `bio-heredity`, all 23 concept-check IDs, the six-panel Virtual Lab and the existing breeding-project route. | Commits `fc7f0f87077fde61d2c626ef432070ec45a13c81`, `fc08cfeeeb9354097a407cbe1bbf0af87b4a0db0`, `aa09e729a089c8a2e85e3c4af36551706dc378b7`, `397a9070bfa8ac6fafce7e9a715015bf58b03ac0`, `5f6e200547a49344de250c6c903ac3d2785c2724`, nullable test correction `845db39c1e73516b749a6e30b4ea0a60cd212f28`. Current CI [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890) in progress. |

| 2026-12-07 | `bio-environment` | Final C7 assessment expansion and mapping | `JambBiologyEnvironmentContent.kt`; `JambBiologyDeepContentTest.kt`; `LearningCatalogTest.kt`; per-lesson audit | `EXTEND` + regression test | Added six further assessment checks for HIV transmission, typhoid transmission, Red Cross responsibilities, IUCN conservation role, Kainji Lake National Park location and water-pollution control. Final inventory is 8 lesson objective blocks (7 JAMB-mapped plus 1 supplementary), 18 teaching points, 40 unique checks and 120 mapped distractor explanations. | Preserved all prior IDs; new IDs `bio-environment-35`–`-40`; all 18 teaching points now have at least one mapped check. Drug-abuse block remains supplementary pending primary-source JAMB confirmation. | Content `3c53bda9ea373adbdb928be609357668a2c7fe6d`; syntax correction `77d2888f016f7f94af97cccc861c52353f4a9ae7`, `bf86a8d8a3eed0e4c30216b8f0783a187a17afc6`; test count `5f5da6b76e372b229e0133a5ac43cd5f9176b525`, catalogue assertion `b4bbe3130ab079571cb0ea561421934a2fd92378`; CI [47730401701](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47730401701) failed Kotlin compilation because a missing comma separated two concept checks in the same list; corrected in `9a87130fddba3dfbdb9db5893e580606826f5277`. Rerun [47730653217](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47730653217) passed unit tests; APK build is in progress and artifact upload is pending. |

| 2026-12-07 | `bio-environment` | JAMB C7 scope expansion | `JambBiologyEnvironmentContent.kt`; `JambBiologyDeepContentTest.kt`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/lesson-registry/biology/bio-environment.md` | `EXTEND` | Added named endemic/transmissible disease teaching and checks (including dracunculiasis, poliomyelitis and STIs/HIV); two-point drug-abuse/addiction objective; WHO/UNICEF/Red Cross/Nigerian ministry roles; pollutant-control methods; conservation agencies, desertification prevention and Nigerian protected-area locations. Expanded lesson to 8 objectives, 18 teaching points, 34 checks and 102 mapped distractor explanations. | Preserved existing IDs `bio-environment-01` through `bio-environment-22`; new checks use IDs `bio-environment-23` through `bio-environment-34`. Added objective-specific teaching-point mapping; exact-count regression test updated. | Content commits `58ee81d631210453e29a079760779755eaafadfc`, `ee236e34289c349b1d578b0dd681594cb895bad0`, `f9ff240cf6f5c3cd8caf5d5ec857f8b7e4d423f1`; test `fad848b0c32ee6c6f3d8ae6c0d486b9aa3d347dd`; crosswalk `612032ce2aa2597c1e55fc05ca445beeb4ade790`; CI pending. |

| 2026-12-07 | `bio-variation` | Frequency-distribution lab and assessed population-variation project | `VariationLearningActivities.kt`; `LearningCatalog.kt`; `VariationLearningActivitiesTest.kt`; `LearningCatalogTest.kt`; `docs/lesson-registry/biology/bio-variation.md` | `EXTEND` | Extended the existing statistics lab to build class-frequency distributions and display frequency bars; added class-width/input validation, a 26-mark field-project rubric and three topic-specific verification questions. | Preserved `bio-variation` and its 18 concept-check IDs; reused existing Virtual Lab and Project routes; no duplicate lesson or activity route. | Commits `67bafbe847cf0a47c8ed9c9c45e39b182d676b2a`, `e92f49a502a9ae7bbc09af656851c01295ddecbf`, `1a0d07f2fcdd1dbc13ba3498369351bc522ce342`, `a8ffd776f761a2f16c35d363e3cfe966a96c9d10`; CI [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890) passed unit tests, debug APK build and artifact upload. |

| 2026-12-07 | `bio-environment` | Coverage regression test and audit correction | `JambBiologyDeepContentTest.kt`; `docs/lesson-registry/biology/bio-environment.md` | `CORRECT` + regression test | Added a dedicated assertion for six objectives, 12 teaching points, 22 unique concept checks, 66 mapped distractor explanations, valid four-option checks, and point-to-check coverage. Corrected the audit's stale 21-check references and clarified that the existing transect/quadrat guided-investigation profile is an ecology-distribution exercise, not a direct public-health hazard investigation. | Existing lesson/check/activity IDs retained; no duplicate activity created. | Test commit `ece69105b832fe9e2b87e1f20854a824e2df2f95`; audit correction `d056431afb7db8ffc00fa8185ff70950c1dd2b0c`; latest CI for the test commit must be checked. |

| 2026-12-07 | `bio-environment` | Symptom coverage, project assessment presentation and lesson audit | `JambBiologyEnvironmentContent.kt`; `HumanEnvironmentLearningActivities.kt`; `LearningCatalogTest.kt`; `JambBiologyDeepContentTest.kt`; `docs/lesson-registry/biology/bio-environment.md` | `EXTEND` | Added a disease-symptom teaching comparison and `bio-environment-22`; made the existing 26-mark community-project rubric visible in the existing Project stage; added symptom regression coverage and updated the lesson audit. | Preserved lesson ID and 21 previous check IDs; reused the canonical environment project verification helper; no duplicate lesson, check set or project route. | Code commits `6459331739c2b4ab23021886d54e710923f27ded`, `c282ba5cbb96d13fa7af66d675e6bc07f3183e63`, `2c7a632aea69aa44d7f861136a2ca636c06acfe0`, `098c86313e989846803431d643f216c4e502bee9`; CI [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed unit tests, debug APK build and artifact upload. |

| 2026-12-07 | `bio-environment` | Correct project-verification composable annotation | `LearningCatalog.kt` | `CORRECT` | First CI run reported that `TopicMasteryProjectVerification` had lost its `@Composable` annotation when the environment helper was inserted. Removed the annotation from the pure helper and restored it to the composable function. | No project questions, rubric marks, lesson IDs or activity routes changed. | Fix commit `8ca7056c24dc0601ca46a7c69f339707cfd0c7da`; rerun `47729313503` pending. |

| 2026-12-07 | `bio-environment` | Community environmental-health project and verification | `HumanEnvironmentLearningActivities.kt`; `LearningCatalog.kt`; `LearningCatalogTest.kt` | `EXTEND` | Strengthened the existing Project-stage activity with a safe field method, source-to-exposure-pathway analysis, baseline/follow-up evidence, privacy and safety safeguards; added three topic-specific verification checks and regression tests. The existing 26-mark rubric was retained and its total is now tested. | Existing lesson, activity route, rubric and concept-check IDs retained; no duplicate project or lesson created. | Project commit `7e80bfacdd962cea5bf20a1a506a9d72da679219`; verification commit `3056441f63cac5fe7dbd32d418ffc360e5f22249`; test commit `f3842b8959787d86155ab2e735aedf4067f65826`; audit `ce8466117ce046944800f49646022206b5adddc4`; Initial CI [47729142415](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729142415) failed due to a misplaced composable annotation; corrected in `8ca7056c24dc0601ca46a7c69f339707cfd0c7da`. Rerun [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed all three stages. |

| 2026-12-07 | `bio-soil` | CI verification and complete source pointer list | `docs/lesson-registry/biology/bio-soil.md`; registry row | `CORRECT` | Updated the detailed lesson audit with successful CI run 47728552100 and recorded all canonical lesson, stage, activity, guided-investigation and media source files in the inventory. | Documentation only; no lesson content or IDs changed. | Audit update commit `954e5501d542ff47a44b23050ccef476cd5888d1`; registry pointer commit `d1c834e1c5603c30542a67dbf0a3fc10b142f7f5`. |

| 2026-12-07 | `bio-soil` | Field project, topic-specific verification, lab deduplication and stage routing | `BiologySoilLearningActivities.kt`; `LearningCatalog.kt`; `LearningCatalogTest.kt` | `EXTEND` / `REFACTOR` | Strengthened the existing Project-stage conservation task with repeatable quadrat sampling, vegetation-cover calculation, safety, limitations and a 26-mark rubric; added three topic-specific project checks. Consolidated overlapping soil-water models and removed repeated presentation of the same supplemental lab in Examples. | Existing lesson ID, 18 check IDs, canonical soil-water lab, guided investigation, external resource and project route retained. No duplicate lesson or new duplicate lab created. | Audit record `docs/lesson-registry/biology/bio-soil.md`; project commits `8d05587268aa1a4ce3171d893418da29800b7bb2`, `9b9d10d4b28084d4a2a8fe8d784fe0db193e21e1`, `74f2705894609f69c9f6b1dedf1d59a7a58fd6c1`; consolidation commits `2ea6f5ecdfbd5b0a3bcead4d8953223a15d7943b`, `053f3be3827f930d58ef35029e7d231bfcc56f8e`, `4db1aa8ed4721a1cb6f749e6be731074561c70b7`; CI run [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) passed unit tests, debug APK build and artifact upload; artifact `MeritPrep-debug-apk` is available. |

| 2026-12-07 | `bio-classification`, `bio-evolution-theory` | Canonical source pointers | `JambBiologyDeepContent.kt`; `JambBiologyEvolutionContent.kt`; `JambBiologyEvolutionTheoryContent.kt` | `CORRECT` | Repository dispatch inspection showed that `JambBiologyDeepContent.forTopic("bio-classification")` delegates to `JambBiologyEvolutionContent.forTopic`, whose canonical content is the classification lesson. Removed that file from the evolution-theory pointer, which is served by `JambBiologyEvolutionTheoryContent.kt`. | Documentation-only pointer correction; no source content or IDs changed. | Re-fetched dispatcher and source file; static feedback scan included `JambBiologyEvolutionContent.kt` (30 checks, no short mapped wrong-option explanations). |

| 2026-12-07 | `bio-populations` | Lesson audit record | `docs/lesson-registry/biology/bio-populations.md` | `EXTEND` | Created a non-empty lesson-level record capturing source scope, implementation inventory, test evidence, practical audit requirements, reuse decisions and outstanding gates. Status remains IN DEVELOPMENT. | Reuses existing lesson and activity IDs; creates no duplicate lesson or learning activity. | Audit record commit `585cfe36c4af28d8c395f7bbbf0c396bd6c188a5`; CI run `47725945540` still requires verification. |

| 2026-12-07 | `bio-populations` | `bio-pop-20`–`bio-pop-24`; population count/point-index assertions | `JambBiologyDeepContentTest.kt`; `LearningCatalogTest.kt` | `CORRECT` | The first expanded-lesson CI run exposed stale test expectations: the cell feedback count had been changed accidentally, while two population tests still expected 19 checks and two teaching points. Restored the cell count to 19 and updated population tests to 24 checks, variable point counts and objective-relative point-index validation. | No lesson content or stable check IDs changed in this test-only correction. | Test commits `9e36e6935838eed73fb0717a4bc8584688ca7862` and `e925ce543e96ad283c40e27bc7d1f3e30c31f7b0`; rerun CI pending. |

| 2026-12-07 | `bio-environment` | Existing `bio-environment-*` distractor feedback; 48 short wrong-option explanations corrected | `JambBiologyEnvironmentContent.kt` | `CORRECT` | The cross-unit audit exposed additional explanations below the 70-character minimum. Expanded each with the relevant disease, transmission, pollution, sewage-treatment or conservation distinction; a source scan now finds zero mapped wrong-option explanations below 70 characters in this lesson. | Reused existing question IDs and feedback slots; no new lesson, check or activity. | Full cross-unit CI pending; prior run [47725342130](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725342130) exposed the next short explanation. | `cd800bfc39d3562bca386f4cbe523411515c3c2c` |
| 2026-12-07 | `bio-populations` | `bio-pop-20`–`bio-pop-24`; objective 1/2/5 teaching extensions | `JambBiologyPopulationContent.kt`; `JambBiologyDeepContentTest.kt`; `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md` | `EXTEND` | Added beginner-level teaching and assessment for human population growth/overcrowding, intra-/inter-specific competition, niche differentiation, biotic–abiotic interactions and drought effects, competition's role in succession and climax-stage stability, and WAEC ecological dominance. Expanded the C5 statement crosswalk. | Extended the existing `bio-populations` lesson and existing check bank; retained existing IDs and sampling/succession activities; no duplicate lesson or activity. | Added coverage/point-mapping test; 24 checks, 15 teaching points; source scan found no short distractor feedback in this lesson. CI run [47725723140](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725723140) was pending at last inspection; latest code run must be rechecked. | Population source `fcf745fdcfcee372907184a56c39c269467b7c8d`; test `9a9eedc8ec2cd1f345278948a207ff42ba0dcfaf`; crosswalk `15be2a5a895e68218aa481858cdfa5a049a32acc` |

| 2026-12-07 | `bio-environment` | `bio-environment-02` option 2 | `JambBiologyEnvironmentContent.kt`; `JambBiologyDeepContentTest.kt` | `CORRECT` + regression test | Explain that measles virus spreads person-to-person through respiratory particles, so it is communicable; address the cross-unit feedback quality failure. | Reused the existing check and feedback slot; no new lesson, question ID or activity created. | `measlesDistractorExplainsWhyItIsCommunicable`; full `everyDeepBiologyUnitProvidesSpecificFeedbackForEveryIncorrectOption` and CI pending. | Source `2df831ef7d6be15564e2029fab4869aa2886cb15`; test `36c599e5fbb5e62f691f2363e0b7e1187184e081` |

## 8. Active lesson work queue

The queue is a work-selection aid; check current source and CI before starting. Do not assume a row remains outstanding after a later commit.

| Priority | Lesson ID | Task | Acceptance evidence |
|---|---|---|---|
| P0 | `bio-environment` | Fix the known failing distractor explanation for concept/check `bio-environment-02`, option 2; rerun the full feedback quality test. | Specific scientifically correct feedback meets the asserted standard; test and CI pass. |
| P1 | `bio-populations` | Audit the complete lesson against the C5 JAMB statements and WAEC extensions; record objective/teaching-point gaps. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-soil` | Audit C6 statements, calculations, soil investigations and conservation assessment. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-environment` | Complete C7 disease/environment statement coverage and practical/data assessment after P0 test correction. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-variation` | Audit D1 concepts, frequency distributions, blood-group applications and data questions. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-heredity` | Audit D2 genetics, probability, sex linkage, meiosis and WAEC theory/practical extensions. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-biotechnology` | Audit D3 JAMB scope separately from WAEC industrial applications. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-evolution-theory` | Audit E1 wording and explanations for scientific/historical accuracy. | Completed lesson checklist and updated crosswalk. |
| P1 | `bio-evolution-evidence` | Audit E2 evidence types, trends and data interpretation. | Completed lesson checklist and updated crosswalk. |
| P2 | All Biology lessons | Complete consistent stage, objective, teaching-point and assessment traceability audit across all 24 units. | All lesson records have evidence and no untracked objectives. |
| P2 | Chemistry / Physics / Mathematics | Build inventories from actual catalogues and syllabus crosswalks using this schema; do not copy Biology IDs or assume identical stage applicability. | Subject registries linked from this document and IDs checked against source. |

## 9. Lesson audit record template

Create one record per lesson under `docs/lesson-registry/<subject>/<lesson-id>.md` when a lesson receives a full audit. Do not create empty records for every topic merely to inflate the file count.

```yaml
lesson_id: bio-growth
title: Growth and seed germination
subject: Biology
status: IMPLEMENTED
content_version: 1
canonical_catalogue_entry: LearningCatalog.kt
implementation_files:
  - JambBiologyGrowthContent.kt
test_files:
  - JambBiologyDeepContentTest.kt
syllabus:
  jamb:
    source_id: JAMB-BIOLOGY-CURRENT
    statements: []
  waec:
    source_id: WAEC-BIOLOGY-PROVISIONAL
    statements: []
objectives: []
teaching_points: []
activities: []
assessments: []
prerequisites: []
dependents: []
canonical_shared_resources: []
duplicate_audit:
  searched_on: YYYY-MM-DD
  search_terms: []
  reuse_decisions: []
review:
  content_audited_by: null
  academic_reviewer: null
  reviewed_on: null
verification:
  tests: []
  ci_run: null
  commit: null
change_log:
  - date: YYYY-MM-DD
    type: CORRECT
    summary: Describe exact change
    commit: FULL_SHA
next_actions: []
```

For large-scale automation, this YAML schema can later be migrated to a machine-readable JSON/YAML manifest. Do not add a second source of truth until a parser and CI validation are implemented.

## 10. Rules for every future development session

Before changing a lesson, state internally and record in the run evidence:

- Which lesson ID is being worked on?
- What is its current status and content version?
- Which exact syllabus statement/objective is the target?
- Which existing files and resources already cover it?
- What is the smallest safe change?
- What must remain untouched?
- Which IDs, routes, tests and learner progress could be affected?
- How will duplication/overwriting be ruled out?

After the change:

- Update the lesson checklist/status and change log.
- Record the exact commit and tests.
- Update the subject crosswalk if coverage changed.
- Update the master development register if priorities or subject status changed.
- Leave unrelated lessons unchanged.

**Definition of done for a lesson-development batch:** the target lesson and statement IDs are explicit; no duplicate owner/resource was created; changes are narrowly scoped; old content and routes remain intact; tests pass; and the registry records what changed and what remains.


## 2026-12-09 — Biology Heredity WAEC extension

The `bio-heredity` lesson now has an explicit WAEC supplemental activity route in the shared Biology Virtual Lab stage. The new activity adds original exercises for Mendelian crosses, linkage/recombination-frequency analysis and onion root-tip chromosome observation with mitotic-index calculation. The route, calculation helper and test coverage are recorded in `docs/lesson-registry/biology/bio-heredity.md`. This is a WAEC-oriented extension, not a new JAMB D2 outcome. The WAEC syllabus crosswalk remains provisional pending direct verification of a current WAEC-issued primary document.

## 2026-12-09 — Heredity WAEC practical implementation and regression repair

The `bio-heredity` topic is now included in the existing `WaecBiologyNigeriaSupplementalActivity` dispatch, which is called inside the Biology Virtual Lab workspace. The new WAEC-only activity separates three exercises: (1) monohybrid/dihybrid F2, test-cross and back-cross reasoning; (2) recombination-frequency calculation with parental/recombinant class totals and an explicit data-review warning when the observed value exceeds 50%; and (3) onion root-tip chromosome observation, stage counts, mitotic-index calculation, microscope method, drawing guidance, safety and a six-mark marking guide. Tests cover the route, valid/invalid linkage counts, 16% and 50% interpretations, >50% data warning, and valid/invalid root-tip counts. The initial exact-set route regression was corrected to include `bio-heredity`. The latest exact-head CI must pass before the batch is called technically verified. WAEC statement alignment remains provisional until the current WAEC-issued primary syllabus is checked.

## 2026-12-09 — JAMB D2 outcome 11 audit and WAEC exam-scope qualification

Outcome 11 is already adequately represented by six mapped quiz items, a worked pedigree/probability example and the X-linked simulator with tests for all six maternal/paternal genotype pairings. No duplicate JAMB material was added. A source-scope check found that the available detailed WAEC syllabus is an older third-party mirror, not a current WAEC-issued primary document. Its notes state that genetic probability computation is not required and specify chromosome observation using prepared slides, including onion/lily root tips. The WAEC activity now labels recombination-frequency and mitotic-index calculations as optional enrichment, while preserving the practical observation and chromosome-stage interpretation. WAEC coverage remains provisional pending a current official syllabus.

## 2026-12-09 — Duplicate audit correction for Heredity root-tip practical

A follow-up source inspection found that the prepared onion/lily root-tip slide observation, stage-count investigation and mitotic-index helper were already implemented in the canonical Heredity Virtual Lab. The new WAEC supplemental card now refers students to that existing lab instead of duplicating it. The WAEC-only new work is limited to Mendelian cross interpretation and the optional linkage-data calculator. The existing mitotic-index calculator is labelled enrichment, not a confirmed WAEC requirement. The route still exposes the WAEC supplemental card through the shared Biology Virtual Lab dispatcher.


## 2026-12-09 — Heredity WAEC structured theory assessment

The Heredity Quiz stage now includes six original WAEC-style structured-response tasks with point-by-point marking guides and local answer saving. The tasks cover Mendelian mono-/dihybrid crosses, test crosses, linkage/crossing over, X-linked characters and root-tip chromosome observation. They complement the JAMB objective bank; they are not reproduced past-paper items or an official mark scheme. The current WAEC-issued syllabus remains unverified, and optional recombination-frequency calculations are not represented as required WAEC content.


## 2026-12-09 — Evolution E1/E2 Context and objective-practice mapping

- **E1 Theories of Evolution:** added a topic-specific antibiotic-resistance Context case. The learner must identify pre-existing heritable variation, differential survival/reproduction and population-level frequency change, while rejecting need-directed mutation. The scenario is regression-tested.
- **E2 Evidence of Evolution:** added a topic-specific island-lizard comparison Context case combining homologous limb anatomy and DNA similarity. Feedback supports common ancestry without claiming a present-day population is a direct ancestor. The scenario is regression-tested.
- **Direct JAMB practice traceability:** created internal objective IDs from the official JAMB E1 and E2 objectives. Four of ten E1 questions map directly to E1-o1/o2; the remaining six are retained as supporting modern-mechanism depth. Nine of ten E2 questions map to E2-o1/o2/o3; the biogeography question remains unlabelled as direct because it is not named in the JAMB E2 objective list. Tests assert exact mappings and unmapped boundaries.
- **Inventories preserved:** E1 remains 6 objective sections / 12 teaching points / 24 concept checks / 72 distractor explanations / 10 topic practice questions. E2 remains 6 objective sections / 12 teaching points / 28 concept checks / 84 distractor explanations / 10 topic practice questions. No question IDs or aggregate bank counts were added or changed.
- **Existing stage structure retained:** E1 natural-selection inquiry lab and 26-mark selection-frequency project; E2 stratigraphy lab, 26-mark evidence-synthesis project and four WAEC-style structured theory tasks / 27 marks. The Context stage is now topic-specific for both lessons rather than relying on a generic reflection card.
- Source commits: scenario content `50edae5450cd7c7e49c6b0ada3fe75b8ea3d6b19`; scenario tests `7e7d8d87511623748ee1d0153a18c1824d2331e3`; practice mapping `2d367ec12260a2e2c36090850d6b5394e107881b`; mapping tests `e65c0ca9286e4ab20ab118d72d6fe7c41572ff3d`; mapping syntax correction `87d0efedbd4dc0e8426ed9f93486840d159cf5ee`. Crosswalk and both lesson registries updated. Exact-head CI pending; both Evolution lessons remain IN DEVELOPMENT.


### E2 objective-count reconciliation — 9 December 2026

Re-read the JAMB IBASS Biology PDF page 38 as a table, not as a flattened text extract. The Evidence of Evolution objective list includes the general requirement to know evidence in support of organic evolution, followed by the specific requirements for fossil/comparative evidence, evolutionary trends, and genetic/mutation evidence. The crosswalk therefore uses four internal E2 IDs: `jamb-bio-e2-o1` (general evidence), `-o2` (fossil/anatomical/physiological/embryological evidence), `-o3` (plant and animal trends), and `-o4` (genetic studies/mutation). Nine of ten topic-bank items map to the relevant general and specific objectives; biogeography remains supporting enrichment. Regression test `evolutionEvidencePracticeMapsAllFourJambE2ObjectivesWithoutOverclaimingBiogeography` checks all four IDs.


## 2026-12-10 — C4 CI feedback repair

The exact-head CI attempt on `1c425a42011a09b214106bee5ee4bda8b80e6b4a` ran 721 tests and exposed two test failures (719 passed): one existing distractor explanation was one character below the lesson's 70-character minimum, and the Context regression expected “shorter wet season” although the explanation correctly used “shorter rainy season”. The distractor explanation was extended and the Context assertion aligned to the wording. No question IDs, correct answers, objective mappings, concept checks or Context content changed. Repair commits: `a0246b2e0710875c1944706ca013cc1ef9eafbd8` and `4dc86e62ce88e37a07e12aaff217875f01f2dc93`. Exact-head CI remains required.
