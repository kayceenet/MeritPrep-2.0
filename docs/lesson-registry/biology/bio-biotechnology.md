# Biology lesson audit — Biotechnology

**Lesson ID:** `bio-biotechnology`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyBiotechnologyContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-biotechnology`, “Biotechnology (Supplementary)”, in `LearningCatalog.kt`; the catalogue description explicitly states that this is not a separate current JAMB topic.
- Canonical deep lesson content: `JambBiologyBiotechnologyContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-biotechnology")`.
- Virtual Lab stage: `BiotechnologyFermentationInvestigation()` in `BiotechnologyLearningActivity.kt`.
- Applied Project stage: `BiotechnologyIndustryProject()` in `BiotechnologyLearningActivity.kt`.
- Project rubric: `biotechnologyIndustryProjectRubric` in `BiotechnologyLearningActivity.kt`.
- Project reasoning checks: `biotechnologyIndustryProjectVerificationQuestions()` in `LearningCatalog.kt`, dispatched by `TopicMasteryProjectVerification`.
- Tests: `JambBiologyDeepContentTest.kt`, `BiotechnologyLearningActivityTest.kt` and `LearningCatalogTest.kt`.

The stable lesson ID and 24 concept-check IDs are preserved. The existing industry project and fermentation investigation are extended in place; no duplicate Biotechnology lesson or activity route is created.

## 2. Syllabus mapping

### Supplementary biotechnology — not a direct JAMB topic

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf).

**JAMB source finding:** The current official JAMB IBASS Biology PDF (https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf) does not contain a D3 Biotechnology heading or a biotechnology objective. It proceeds from Section D: Heredity and Variations (D1 Variation in Population and D2 Heredity) to Section E: Evolution. Therefore this lesson is retained as supplementary Biology learning; its objectives and questions must not be represented as direct JAMB coverage. The official B4 Respiration section does include using yeast cells and sugar solution to demonstrate fermentation and knowing the economic importance of yeasts. That specific B4 requirement is taught and assessed in the separate `bio-respiration` lesson; this supplementary lesson does not claim a separate D3 mapping.

| Supplementary learning area | Lesson evidence |
|---|---|
| Definition and scope | Purposeful use of organisms, cells, cellular components and biological processes to provide useful products/services |
| Agriculture | Plant tissue culture, micropropagation, Rhizobium biofertiliser and biological pest control |
| Medicine | Vaccines, molecular diagnosis/PCR, recombinant insulin and therapeutic proteins |
| Pharmaceuticals | Host-microorganism production, product recovery, purification, quality testing and safety |
| Food | Yeast fermentation, bread, lactic-acid bacteria, yoghurt, lactase/lactose-reduced milk, fermentation versus pasteurisation |

### WAEC Nigeria extensions

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The lesson separately labels WAEC-focused material on microorganisms in cheese, yoghurt, kenkey, bread, butter and alcoholic drinks; organic-acid production; pharmaceutical applications; tanning; mining/bioleaching; biogas; bioethanol; and photobiological hydrogen generation. These are provisional WAEC-focused/supplementary strands, not verified current WAEC requirements or direct JAMB coverage.

**Source limitation:** The WAEC crosswalk remains provisional because a current WAEC-issued Biology syllabus PDF has not been directly verified. Do not mark WAEC coverage VERIFIED from a third-party reproduction.

## 3. Teaching and concept-check inventory

Current canonical content:

- 6 objective-level sections.
- 12 teaching points.
- 24 concept checks.
- 72 mapped incorrect-option explanations.
- Two teaching points per objective; each teaching point has at least one mapped check.
- Four distinct answer options, one correct answer and three mapped distractor explanations per check.

Objective/check map:

| Objective | Teaching points | Check IDs |
|---|---:|---|
| Define biotechnology and distinguish traditional/modern methods | 2 | `bio-biotech-01` to `-04` |
| Agriculture applications | 2 | `bio-biotech-05` to `-08` |
| Medicine and pharmaceutical applications | 2 | `bio-biotech-09` to `-12` |
| Food-industry applications | 2 | `bio-biotech-13` to `-16` |
| WAEC microorganism applications in food, pharmaceutical, tanning and mining industries | 2 | `bio-biotech-17` to `-20` |
| WAEC biological fuel generation | 2 | `bio-biotech-21` to `-24` |

Important distinctions include traditional versus modern biotechnology, tissue culture versus genetic engineering, organism versus enzyme versus process, fermentation versus pasteurisation, fermentation substrate versus final product, biofertiliser versus chemical fertiliser, biological pest control versus indiscriminate pesticide use, recombinant-DNA production versus therapeutic product purification, and anaerobic methane generation versus aerobic decomposition.

## 4. Learning activities and project assessment

### Virtual Lab — yeast fermentation investigation

`BiotechnologyFermentationInvestigation()` is routed from the Virtual Lab stage.

- Learners enter initial and final carbon-dioxide volumes and elapsed time.
- The model calculates gas produced and average production rate in mL/min.
- It rejects negative/non-finite readings, a final reading below the initial reading and elapsed time of zero or less.
- The interface requires actual measured data; it does not invent experimental results.
- It prompts learners to control yeast amount, sugar concentration, liquid volume, temperature or the selected independent variable, repeat trials and record units.

Safety guidance prohibits tasting experimental mixtures and warns against sealing rigid vessels in a way that allows pressure to build. Work is teacher-supervised and follows local laboratory rules.

### Applied project — design a biotechnology process

`BiotechnologyIndustryProject()` is routed from the Project stage.

Learners select agriculture, medicine, pharmaceuticals or food and describe:

- Industry and practical need.
- Organism, cell, enzyme or biological agent.
- Raw material/substrate.
- Biological process and key conditions.
- Useful product and application.
- Quality, safety and environmental controls.

The readiness check only confirms that all six fields contain specific entries. It is not a safety approval, scientific validation or teacher grade. The project must still be reviewed by a teacher or subject expert.

The displayed rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Industry sector, practical need and defined product target | 2 |
| Biological agent and scientific rationale | 3 |
| Raw material/substrate and preparation | 3 |
| Process flow, conditions and biological mechanism | 4 |
| Useful product, application and quality specification | 3 |
| Contamination control, safety and environmental management | 4 |
| Monitoring, data collection and product-quality testing | 4 |
| Ethical, economic, sustainability limits and conclusion | 3 |
| **Total** | **26** |

Three topic-specific verification questions assess aseptic technique in plant tissue culture, purification and quality testing of recombinant therapeutic proteins, and the difference between microbial fermentation and heat-based pasteurisation.

## 5. JAMB source boundary and supplementary question set

The current official JAMB IBASS Biology PDF has no D3 Biotechnology topic and no general biotechnology definition/application objective. Its Section D contains Variation in Population and Heredity, followed by Section E: Evolution. The B4 Respiration objective does explicitly include a yeast-and-sugar fermentation demonstration and the economic importance of yeasts. The direct B4 fermentation teaching and practical remain owned by `bio-respiration`; the wider biotechnology lesson must not be used to inflate JAMB coverage.

The Biotechnology question bank contains fourteen original MeritPrep items. None carries a JAMB syllabus objective ID. Nine items (`bio-bio-tech-001`, `-002`, `-003`, `-005`, `-006`, `-011`–`-014`) have a correct-answer explanation and three option-specific distractor explanations. The four new supplementary application questions address cassava micropropagation, PCR diagnosis, therapeutic-enzyme recovery/purification and quality testing, and lactase-treated milk. The other five legacy items remain supplementary or D2 cross-topic material.

All fourteen items remain labelled as original MeritPrep supplementary practice, not official JAMB or WAEC past questions. No `jamb-bio-d3-*` objective IDs are used. The complete Biology question bank contains 380 items with correct-answer positions balanced at 95 each in A, B, C and D. This is an aggregate source/test count, not evidence of JAMB syllabus completeness.

## 6. Regression and verification

Tests verify:

- Six objectives, 12 teaching points and 24 unique checks.
- All four JAMB application sectors: agriculture, medicine, pharmaceuticals and food.
- WAEC examples including kenkey, tanning, bioleaching, methanogens, biogas, bioethanol and photobiological hydrogen.
- Every teaching point has a linked check and all checks map to valid points.
- Four distinct options and complete distractor explanations.
- All 72 wrong-option explanations are specific and at least 70 characters long.
- Fermentation rate calculation and rejection of invalid/non-finite readings.
- Project field-completeness behaviour, 26-mark rubric and all three project-verification questions.

Relevant test names:

- `biotechnologyUnitCoversSupplementaryDefinitionAndAllFourApplicationSectors`
- `biotechnologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology, biotechnologyQuestionsRemainSupplementaryAndDoNotClaimAnAbsentJambD3Topic`
- `fermentationRateUsesChangeInGasVolumeOverElapsedTime`
- `fermentationRateRejectsInvalidReadingsAndTime`
- `biotechnologyProjectRequiresSpecificEntriesForEveryProjectComponent`
- `biotechnologyIndustryProjectRubricTotalsTwentySixMarks`
- `biotechnologyIndustryProjectHasTopicSpecificVerification`

The rubric and verification extension passed unit tests, debug APK build and artifact upload in [47731690778](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731690778). No physical-device or independent subject-review result is claimed for this batch.

## 7. Change-control and duplicate prevention

- Retained `bio-biotechnology` and all 24 concept-check IDs.
- Reused the existing `BiotechnologyIndustryProject()` route and added its rubric to that workspace.
- Reused the existing `BiotechnologyFermentationInvestigation()` Virtual Lab; no second fermentation lab was created.
- Added one project-verification helper and routed it through the existing project mastery screen.
- Preserved the distinction between direct JAMB D3 content and WAEC industrial/fuel extensions.

Relevant commits:

- Project rubric: `446972aa26402b0dfce266d2d7aa4d7db4cff4ad`.
- Topic-specific verification: `8f1a44e55efa6aa86e96563ecbf0552c43a9d6b4`.
- Rubric test: `84d3ec9d1dc7fc718d43d9d6ba952a4b2d009c88`.
- Verification test: `e0433147c2a1c262be8d686265eb6f0f0dd4d8d1`.

## 8. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson contains supplementary biotechnology teaching, separately labelled WAEC-focused applications, a working fermentation calculator and an assessed industry project. It is not a direct JAMB topic, its WAEC scope remains provisional, and it is not independently reviewed or release-approved.

Remaining gates:

1. Verify exact-head CI for the supplementary question-bank additions and regression correction, including unit tests, debug APK build and artifact upload.
2. Independently review the supplementary biotechnology teaching and practical content; do not assign direct JAMB mappings unless an exact official statement supports them.
3. Verify the current WAEC-issued Biology syllabus and update the provisional crosswalk only from primary-source evidence.
4. Obtain independent Biology/biotechnology review of microbial processes, recombinant products, biocontrol and biofuel explanations.
5. Validate the fermentation practical with a teacher, including apparatus, gas measurement, pressure control, controls and safe disposal.
6. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
