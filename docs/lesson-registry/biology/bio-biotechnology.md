# Biology lesson audit — Biotechnology

**Lesson ID:** `bio-biotechnology`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyBiotechnologyContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-biotechnology`, “Biotechnology”, in `LearningCatalog.kt`.
- Canonical deep lesson content: `JambBiologyBiotechnologyContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-biotechnology")`.
- Virtual Lab stage: `BiotechnologyFermentationInvestigation()` in `BiotechnologyLearningActivity.kt`.
- Applied Project stage: `BiotechnologyIndustryProject()` in `BiotechnologyLearningActivity.kt`.
- Project rubric: `biotechnologyIndustryProjectRubric` in `BiotechnologyLearningActivity.kt`.
- Project reasoning checks: `biotechnologyIndustryProjectVerificationQuestions()` in `LearningCatalog.kt`, dispatched by `TopicMasteryProjectVerification`.
- Tests: `JambBiologyDeepContentTest.kt`, `BiotechnologyLearningActivityTest.kt` and `LearningCatalogTest.kt`.

The stable lesson ID and 24 concept-check IDs are preserved. The existing industry project and fermentation investigation are extended in place; no duplicate Biotechnology lesson or activity route is created.

## 2. Syllabus mapping

### JAMB Biology — D3 Biotechnology

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf).

**Direct JAMB D3 scope:** define biotechnology and identify applications in agriculture, medicine, pharmaceuticals and food.

| JAMB D3 application sector | Lesson evidence |
|---|---|
| Definition and scope | Purposeful use of organisms, cells, cellular components and biological processes to provide useful products/services |
| Agriculture | Plant tissue culture, micropropagation, Rhizobium biofertiliser and biological pest control |
| Medicine | Vaccines, molecular diagnosis/PCR, recombinant insulin and therapeutic proteins |
| Pharmaceuticals | Host-microorganism production, product recovery, purification, quality testing and safety |
| Food | Yeast fermentation, bread, lactic-acid bacteria, yoghurt, lactase/lactose-reduced milk, fermentation versus pasteurisation |

### WAEC Nigeria extensions

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The lesson separately labels WAEC-focused material on microorganisms in cheese, yoghurt, kenkey, bread, butter and alcoholic drinks; organic-acid production; pharmaceutical applications; tanning; mining/bioleaching; biogas; bioethanol; and photobiological hydrogen generation. These extensions are not silently counted as direct JAMB D3 requirements.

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

## 5. Direct JAMB D3 objective assessment

The official D3 wording contains two candidate outcomes: define biotechnology; and identify applications in agriculture, medicine, pharmaceuticals and the food industry. The following repository IDs are traceability keys, not JAMB-published numbering.

| Internal objective ID | Direct original practice items | Evidence |
|---|---|---|
| `jamb-bio-d3-o1` | `bio-bio-tech-001` | Definition includes organisms, cells, components/processes and useful products or services. |
| `jamb-bio-d3-o2` | `bio-bio-tech-002`, `-003`, `-005`, `-006`, `-011`, `-012`, `-013`, `-014` | Food fermentation; tissue culture and micropropagation; PCR-based medical diagnosis; pharmaceutical enzyme production, purification and quality testing; lactase use in lactose-reduced milk. |

The four new application questions use distinct contexts: cassava micropropagation (agriculture), PCR diagnosis (medicine), recovery/purification and batch testing of a therapeutic enzyme (pharmaceuticals), and lactase treatment of milk (food). Existing bread/yoghurt and tissue-culture items were mapped to the same application outcome rather than duplicated.

Nine of the fourteen Biotechnology topic-bank items are now mapped directly to D3. The five unmapped items remain supporting or cross-topic material: selective breeding and biosafety questions overlap with D2 heredity outcomes; recombinant-DNA/insulin items are retained as supporting medical-biotechnology depth rather than counted again as D3 evidence. Every directly mapped item has a stable ID, four options, one answer, a correct-answer explanation and three option-specific distractor explanations. These are original MeritPrep practice items, not reproduced official past questions.

After the four additions, the complete Biology bank contains 380 items with correct-answer positions balanced at 95 each in A, B, C and D. This aggregate is source/test evidence, not a claim of full syllabus completion.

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

- `biotechnologyUnitCoversJambDefinitionAndAllFourApplicationSectors`
- `biotechnologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology`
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

**Status remains IN DEVELOPMENT.** The lesson has direct JAMB D3 teaching, separately labelled WAEC applications, a working fermentation calculator and an assessed industry project, but it is not independently reviewed or release-approved.

Remaining gates:

1. Verify CI on the latest branch head, including unit tests, debug APK build and artifact upload.
2. Review each JAMB D3 application statement against the primary syllabus and verify its assessment evidence.
3. Verify the current WAEC-issued Biology syllabus and update the provisional crosswalk only from primary-source evidence.
4. Obtain independent Biology/biotechnology review of microbial processes, recombinant products, biocontrol and biofuel explanations.
5. Validate the fermentation practical with a teacher, including apparatus, gas measurement, pressure control, controls and safe disposal.
6. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
