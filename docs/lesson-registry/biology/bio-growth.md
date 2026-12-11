# Biology lesson audit — Growth and Development

**Lesson ID:** `bio-growth`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 11 December 2026  
**Current continuation task:** `BIO-B8-GROWTH-STATEMENT-AND-ACADEMIC-REVIEW-001` (11 December 2026)  
**Canonical deep-content source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyGrowthContent.kt`

## 1. Identity and implementation ownership

- Catalogue identity: `bio-growth`, “Growth and development”, in `BiologyCourse.kt`.
- Syllabus-unit pointer: `BiologyCourse.kt` / `BiologyCurriculum`.
- Deep teaching content: `JambBiologyGrowthContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-growth")`.
- Lesson-stage routing: `LearningCatalog.kt`.
- Seed and cell-division learning activities: `SeedGerminationInquiryActivity.kt`, including `SeedGerminationInvestigationLab()`, `GerminationTypeComparisonLab()`, and the cell-division teaching/check components.
- WAEC Nigeria supplemental practical: `WaecBiologyNigeriaSupplementalActivities.kt`, routed by `WaecBiologyActivityRoutes` to `WaecSeedGerminationActivity()`.
- Applied project brief and checklist: `BiologyCellProject.kt`, through `BiologyProjectBriefLibrary.find("bio-growth")` and `BiologyTopicProjectBrief("bio-growth")`.
- Structured project report and percentage calculator: `BiologyGrowthProjectWorkspace.kt`, included in the Growth project brief and saved locally through `MeritDatabase`.
- WAEC objective practice: `GrowthWaecObjectivePractice.kt`.
- WAEC structured theory practice: `GrowthWaecTheoryPractice.kt`.
- Main tests: `JambBiologyDeepContentTest.kt`, `BiologyGrowthProjectTest.kt`, `BiologyGrowthProjectRecordTest.kt`, `GrowthWaecObjectivePracticeTest.kt`, `GrowthWaecTheoryPracticeTest.kt`, `SeedGerminationModelTest.kt`, `WaecBiologyActivityRoutesTest.kt` and `LearningCatalogTest.kt`. The 11 December B8 audit added `growthEpigealAndHypogealChecksExplainEachDistractorSpecifically` to enforce separate, concept-specific feedback for all incorrect options in checks `bio-growth-07`–`-09`, and `growthCatalogueObjectivesFollowCanonicalDeepLessonAndB8Sequence` to keep the visible objective order aligned with the canonical deep lesson.

The stable lesson ID `bio-growth` and existing concept-check IDs are retained. On 11 December, the seven student-visible catalogue objectives were reordered to match the canonical deep lesson sequence: growth definition; germination conditions; epigeal/hypogeal germination; cell cycle/mitosis; meiosis; growth regions/measurement; plant regulators/tropisms. This resolves the previous mismatch in which the catalogue listed cell division before the two direct B8 germination objectives. Regression test `growthCatalogueObjectivesFollowCanonicalDeepLessonAndB8Sequence` protects the order. The project uses the existing project-stage route; no second Growth lesson or duplicate project route is introduced.

## 2. Syllabus source and scope boundaries

### JAMB Biology — B8 Growth

Primary source: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf). The repository's JAMB statement crosswalk identifies B8 as a narrow scope:

- Meaning of growth.
- Germination of seeds and the conditions necessary for germination.
- Apply knowledge of germination conditions to plant growth.
- Differentiate epigeal and hypogeal germination.

Germination stages and mechanisms provide the necessary teaching depth for those outcomes.

**Critical scope boundary:** Do not count all seven lesson objectives or all 39 checks as direct JAMB B8 coverage. The current statement-level crosswalk identifies seven direct B8 concept checks: `bio-growth-01`, `bio-growth-04`, `bio-growth-05`, `bio-growth-28`, `bio-growth-07`, `bio-growth-08` and `bio-growth-09`. Supporting checks `bio-growth-02`, `bio-growth-39`, `bio-growth-03`, `bio-growth-06`, `bio-growth-seed-dormancy-01`, `bio-growth-36` and `bio-growth-37` deepen the teaching but are not additional literal B8 outcomes. Cell-cycle/mitosis, detailed growth measurement and primary/secondary growth are not direct B8 requirements. Meiosis maps to JAMB D2 Heredity (Growth checks `bio-growth-15` to `bio-growth-19` and `bio-growth-30`); root/shoot growth regions (`bio-growth-20`, `-21`, `-31`) and tropic responses (`bio-growth-25`, `-26`, `-27`) map to B6 Support and Movement, whose dedicated `bio-support` lesson also checks hydrotropism, phototaxis, thigmonasty, root apical meristem, auxin/phototropism and root-versus-shoot gravitropism (`bio-supp-10` to `bio-supp-15`); broader phytohormone effects (`bio-growth-24`, `-25`, `-34`) map to B9 Coordination and Control. Keep cell-cycle/mitosis, detailed growth measurement and primary/secondary growth provisional WAEC extensions until a current WAEC-issued primary syllabus is verified. See `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md` for the statement-to-check matrix.

### WAEC Nigeria — provisional working scope

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The inspected third-party reproduction of the WAEC Biology syllabus (printed pages 5–6) describes growth through mitosis, enlargement and differentiation; measurement by dry mass, size/length and cell number; regions of fastest plant growth; auxins and other growth hormones; tropisms; root/shoot-tip observation and microscopy; and primary/secondary growth.

**Source limitation:** The current copy is hosted outside WAEC. The direct current WAEC-issued Biology syllabus has not been verified. Treat this as provisional working evidence only; it cannot support WAEC VERIFIED status or a claim of official 2026/2027 issuance.

## 3. Teaching and concept-check inventory

Current canonical source inspection and regression tests establish:

- 7 objective-level lesson sections.
- 22 teaching points.
- 39 unique concept checks.
- 117 mapped incorrect-option explanations (three per check). The 11 December audit found that checks `bio-growth-07`, `-08` and `-09` used repetitive feedback that did not diagnose each selected misconception; all nine explanations were rewritten individually, with stable IDs and answer keys preserved. Regression test `growthEpigealAndHypogealChecksExplainEachDistractorSpecifically` now checks option-specific concepts, uniqueness and minimum explanation length.
- Every teaching point has at least one linked check.
- Each check has four distinct options, one valid answer index, a correct-answer explanation and explanations for all three distractors.
- The Growth-specific feedback test requires each distractor explanation to be at least 70 characters and rejects generic/repeated feedback.

| Objective | Teaching points | Checks |
|---|---:|---:|
| Define growth and distinguish it from development | 3 | 4 |
| Explain conditions necessary for seed germination | 3 | 6 |
| Differentiate epigeal and hypogeal germination | 3 | 4 |
| Explain the cell cycle and stages/significance of mitosis | 3 | 6 |
| Explain meiosis, pairing, crossing over and chromosome reduction | 3 | 6 |
| Describe root/shoot growth regions and growth measurement | 3 | 7 |
| Explain plant growth regulators and tropic responses | 4 | 6 |
| **Total** | **22** | **39** |

The checks have stable IDs. Later additions include the dry-mass distinction (`bio-growth-39`), seed-reserve/protein distinction (`bio-growth-36`), hypocotyl-hook mechanism (`bio-growth-37`), secondary-growth tissue distinctions (`bio-growth-32` and `bio-growth-33`), and auxin/apical-dominance and agricultural-use checks (`bio-growth-34` and `bio-growth-35`). Do not renumber these IDs to make their sequence appear contiguous.

Important distinctions taught include growth versus development; fresh mass versus dry mass; germination versus later seedling growth; dormancy versus loss of viability; water uptake/imbibition versus respiration; epigeal versus hypogeal germination; mitosis versus meiosis; hypocotyl versus epicotyl; primary versus secondary growth; vascular cambium versus cork cambium; and phototropism, gravitropism, hydrotropism and thigmotropism.

## 4. Learning activities and project evidence

### Concepts, Examples and Context

The deep lesson contains beginner-oriented explanations, worked examples, topic-specific exam focus and misconception traps. Its test suite checks a minimum teaching depth, required biological distinctions, objective-to-point/check mapping and answer-feedback structure. The full 39-check inventory is not evidence that every check is a direct JAMB B8 item; see the scope boundaries above.

### Context

`TopicScenarioLibrary.findAll("bio-growth")` now provides one integrated nursery investigation mapped to all four direct JAMB B8 objective IDs. Students interpret germination counts (34/40 = 85% in moist, aerated soil; 6/40 = 15% in waterlogged soil), explain oxygen limitation, distinguish bean epigeal from maize hypogeal germination using the elongating axis, and separate a temporary fresh-mass increase caused by water uptake from evidence of accumulated dry matter. The case includes specific explanations for both incorrect interpretations. Regression test: `growthContextIntegratesAllFourDirectJambB8ObjectivesWithDataAndSpecificFeedback`.

### Examples

`TopicVisualisationGallery("bio-growth")` keeps the concise seed-condition model (`SeedGerminationInvestigationLab()`) and the explanatory cell-division lesson/knowledge check. The seed-condition model is a qualitative illustration of the role of water, oxygen, viability and suitable temperature; it does not generate experimental measurements.

The Examples stage no longer renders the full `BiologyInteractiveLessonActivity("bio-growth")` dispatcher. This prevents the same practical activities from appearing again when the learner opens Virtual Lab.

### Virtual Lab

The Growth Virtual Lab is routed through `LessonVirtualLabWorkspace.kt` in INTERACTIVE mode. It includes:

- `GrowthRegionsMicroscopyLab()`: root and shoot growth regions, microscope observations, measurements and saved records.
- `CellDivisionInquiryActivity()`: cell-division inquiry.
- `SeedGerminationInquiryActivity()`: adjustable seed-condition model with prediction, feedback and stated assumptions.
- `GerminationTypeComparisonLab()`: classification from cotyledon position and the elongating embryonic axis.
- `CastorSeedReservePracticalActivity()`: seed structure and stored-food investigation.
- `PlantTropismInquiryActivity()`: plant responses to directional stimuli.
- `SecondaryGrowthTissueInquiry()`: vascular and cork cambium products.

The seed-condition inquiry lets learners vary water and oxygen availability and temperature, then predict/inspect the model outcome. Its interface explicitly states that its 0–100 water/oxygen controls and 15–35 °C suitable range are teaching assumptions, not measured concentrations or universal biological thresholds. The model does not claim to predict real germination percentage or time.

The WAEC supplemental activity is also routed from the Virtual Lab workspace through `WaecBiologyNigeriaSupplementalActivity("bio-growth")`. Its `WaecSeedGerminationActivity()` provides a separate practical briefing: external conditions, germination sequence, seed structure, epigeal/hypogeal comparison and a four-group fair-test plan. It labels expected results as predictions until observations are actually recorded.

### Stage separation correction

The initial route audit found that the Growth interactive dispatcher and germination-type comparison appeared in Examples as well as Virtual Lab. The correction retains the short seed-condition illustration and cell-division explanation in Examples, while keeping inquiry/practical activities in Virtual Lab. An explicit route registry now records distinct Examples and Virtual Lab activity IDs; `GrowthLessonActivityPlacementTest` verifies the lists do not overlap and that the Growth interactive dispatcher is not rendered again in Examples.

The stage-separation changes are in commits `25ac505152fff2f3b7a65c40fed9372ee43494d6`, `03761d79c3e105c732ebc112e3d916e35264cb24`, `48b3089f5bf1baf18fe8d2642f9832db37a330fe` and `0cc571064864c5a1e2b635c107236f96f3b21607`. Current-head CI is required before this correction can be treated as verified.

### Applied project — controlled seed-germination investigation

The existing project brief in `BiologyCellProject.kt` is routed from the Growth PROJECT stage. It asks learners to investigate how water, oxygen/aeration or temperature affects germination in one named seed species. The project requires separate fair tests for each selected factor, equal seed numbers, a control and treatment groups, replicates where possible, and consistent observation times.

The eight-step method includes:

1. A testable research question.
2. Independent, dependent and controlled variables.
3. A control and treatment groups that differ only in the selected factor.
4. Equal seed numbers and labelled replicates.
5. Daily observations, counting germination only after radicle emergence.
6. Percentage-germination calculation using (number germinated ÷ total seeds tested) × 100.
7. A graph of percentage germination against time or a treatment comparison.
8. Reporting of unexpected results, contamination, mould, damaged seeds and method deviations.

The seven deliverables include a biological rationale/hypothesis, apparatus diagram, reproducible method, variables table, dated raw-results table, worked calculation, correctly labelled graph, trend description, evidence-based conclusion and evaluation.

The rubric totals **26 marks**:

| Criterion | Marks |
|---|---:|
| Question, hypothesis and biological rationale | 4 |
| Fair-test design, variables and controls | 5 |
| Accurate method, observations and raw data | 5 |
| Percentage calculation, table and graph | 5 |
| Conclusion, biological explanation and evaluation | 5 |
| Scientific communication and safe practice | 2 |
| **Total** | **26** |

Safety instructions prohibit eating experimental seeds, require handwashing and safe disposal of mouldy material, warn against hot water/electrical heating and sealed containers, and require water to be kept away from electrical equipment. Scientific limitations distinguish seed viability from suitability of conditions, germination from later growth, and restricted aeration from a direct measurement of oxygen concentration.

The dedicated report workspace records germinated and tested seed counts, research question, hypothesis, variables, method, raw observations, calculation, graph description, conclusion and evaluation. It validates impossible counts, calculates percentage germination and saves the learner's report locally. Tests cover multiline save/restore, malformed records and calculation boundaries. The app explicitly tells learners to enter measured observations rather than invented results.

### Quiz and examination assessment

- JAMB original topic-specific practice bank: 24 Growth questions. Five are mapped directly to B8: `bio-grow-001` (growth meaning), `bio-grow-004` (general germination conditions), `bio-grow-006` (epigeal germination), `bio-grow-023` (direct epigeal/hypogeal comparison) and `bio-grow-024` (waterlogged-soil/oxygen application). The remaining 19 Growth questions cover supporting germination mechanisms, JAMB B6/B9/D2/B7 cross-topic material or WAEC extensions; they must not be presented as 19 additional B8 items. The complete Biology question bank now contains 270 original items across 24 mapped units; four later B9 plant-hormone practice questions increased the total after the Growth audit. All 24 Growth question IDs have a source-controlled question-to-syllabus entry in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`. Five direct B8 items now carry runtime objective IDs (`jamb-bio-b8-o1` to `jamb-bio-b8-o4`) and three specific distractor explanations each. The remaining 19 items are intentionally unmapped in the runtime because they cover supporting depth, other JAMB topics or provisional WAEC extensions; they remain in the full-topic Quiz and must not be counted as direct B8 assessment. The focused objective-practice panel displays only explicitly mapped items. These are original MeritPrep practice questions, not reproduced official past questions.
- WAEC objective bank: 13 original MeritPrep questions, each with four options, one answer, a correct-answer explanation and three distractor explanations. They are explicitly labelled as original practice, not reproduced WAEC past questions.
- WAEC structured theory: 12 original tasks totalling 85 marks, with per-task marking points and locally saved learner responses. The marking guide is a self-check aid, not automatic teacher grading or an official WAEC marking scheme.
- The WAEC objective bank previously existed but was not called by the Growth Quiz-stage dispatcher. The route contract and Quiz-stage call were added in commits `f47d4a9ac42da8d4a49872069592470ca42b8431`, `deddb94274ed79fbfb2d3c7bd3b4fd5a74e92a32` (test), and `fafd002c3db420c6812d03a6ddf58d5f249e3d44` (lesson route). CI run [47857479563](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47857479563) passed unit tests, APK build and artifact upload on that route commit. The separate WAEC seed-germination practical is also now guarded by the Growth Virtual Lab activity-placement registry.

## 5. Regression and verification evidence

Growth-specific tests currently require:

- Seven objectives, 22 teaching points and 39 unique mapped checks.
- 117 distractor explanations, each at least 70 characters.
- Every point assessed by at least one check and every check linked to a valid point.
- Four distinct options, a valid correct-answer index and complete distractor mappings.
- Required concepts such as dry mass, seed germination, mitosis/meiosis, root/shoot growth regions, cambium, auxin and tropisms.
- The 26-mark controlled germination project, reproducible method, raw-results table, graph, radicle-based germination criterion, safety and scientific limitations.
- Project report save/restore and percentage-germination boundary validation.
- 24 unique Growth topic-bank items, with a regression test for the five direct JAMB B8 question IDs and the global 289-item Biology bank total.
- Five direct B8 items carry their exact objective IDs and explanations for every incorrect option; the other 19 cross-topic/supporting/provisional items remain unmapped in the runtime. Regression test: `growthBankMapsOnlyDirectJambB8QuestionsAndExplainsEveryDistractor`. The five direct items were manually checked for scientific accuracy and application; no question text, key, mapping or inventory change was needed.
- One integrated Context case mapped to all four direct JAMB B8 objectives, with data interpretation and specific wrong-option feedback.
- 13 unique WAEC objective questions with complete feedback.
- WAEC theory-task structure and marking-point totals.
- Growth inclusion in the WAEC supplemental activity route.
- `GrowthLessonActivityPlacementTest` verifies distinct Examples/Virtual Lab activity IDs and the Growth-only exclusion from the Examples interactive dispatcher.

Earlier exact-head CI run [47776905287](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47776905287) passed unit tests, debug APK build and artifact upload on commit `09a826eb1938756f685ed8db9aeb5b05a58a683f`. Its APK artifact was `MeritPrep-debug-apk` (20,606,028 bytes; SHA-256 `dd20b5c349a64870f4a3888b5ac437768785485be1a28fee60e044a885f0efba`; expires 21 December 2026).

The WAEC objective-practice route then passed exact-head CI [47857479563](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47857479563) on commit `fafd002c3db420c6812d03a6ddf58d5f249e3d44`: unit tests, debug APK build and artifact upload all succeeded. Its artifact was `MeritPrep-debug-apk` (20,606,614 bytes; SHA-256 `dc22e287d6986ffc4ba21e49b3afe80e1ef2be789104d7b4d035ce4610f35801`; expires 21 December 2026).

The later stage-separation run [47858581704](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47858581704) passed unit tests, debug APK build and artifact upload on code head `4b1b2327551f7051d334c8665c3ed6e414987ba3`. Its artifact was `MeritPrep-debug-apk` (20,607,692 bytes; SHA-256 `47b77459f3ab81399afec73ace5de6b0490c64384c57ac1c67cd7cd87acfe080`; expires 21 December 2026). That run includes the Examples/Virtual Lab stage-separation correction and its regression test.

The follow-up route run [47859228821](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47859228821) passed unit tests, debug APK build and artifact upload on commit `3f3b3ff1b956bbe535aeeca08cb01249078a66a1`, which also guards the WAEC seed-germination practical through the Virtual Lab activity registry. Its artifact was `MeritPrep-debug-apk` (20,606,891 bytes; SHA-256 `b3a5658f3630d4fb678552254922b29fd9b09cdf073bc4551b8e83cb9ea9f70e`; expires 21 December 2026).

The latest JAMB question-bank changes (two new questions, Growth bank count 24, total Biology bank count 266, answer-position balancing and updated tests) passed CI run [47860019708](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47860019708) on code head `3108fc68bd9d616f5bf0fa1097a03a05d13aa6ed`. Unit tests, debug APK build and artifact upload all succeeded. The artifact was `MeritPrep-debug-apk` (20,609,306 bytes; SHA-256 `1abfda201f254c8348a704e5f79c5c92336e39ead2c5aeca3d34b577aa293d39`; expires 21 December 2026). This run includes the stage-separation correction, WAEC supplemental route guard, new JAMB Growth questions and updated question-bank tests.

## 6. Duplicate prevention and change control

- Retain the canonical `bio-growth` lesson ID and all existing concept-check IDs.
- Retain the existing Growth project brief and its single PROJECT-stage route.
- Keep the generic project report hidden for `bio-growth` because the dedicated structured report workspace is used instead; do not add a second free-text report.
- Keep the seed-condition Virtual Lab, germination-type comparison, WAEC practical briefing, assessed project and WAEC quiz banks distinct by purpose.
- Keep model assumptions visible and simulated outcomes separate from actual student observations.
- Do not count WAEC extensions as direct JAMB B8 coverage.
- Do not upgrade WAEC mapping while primary-source verification is pending.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson has substantial teaching, activity, project and assessment content, but it is not syllabus-verified, independently reviewed or release-approved.

1. Obtain independent Biology review of the JAMB B8 statement matrix, seven direct concept-check IDs, five direct question-bank IDs and the new four-objective Context case. The five direct B8 questions already carry runtime objective IDs and per-option distractor feedback; retain the other 19 Growth topic-bank questions as supporting, JAMB cross-topic or provisional WAEC material rather than migrating them as direct B8 items.
2. Complete the statement-level WAEC Growth mapping using a current WAEC-issued primary syllabus; retain the third-party syllabus copy as provisional only.
3. Audit the full WAEC practical scope: root/shoot-tip microscopy, observation of division/elongation/differentiation/maturation regions, castor-seed structure and food-reserve tests, tropism investigations, and primary/secondary growth evidence.
4. Confirm every related Growth activity is routed in the correct six-stage lesson section and does not duplicate another stage.
5. Obtain independent Biology subject-specialist review of the growth definition/dry-mass treatment, germination conditions, dormancy/viability distinction, cell division, meristems, hormone effects and tropism mechanisms.
6. Test project save/restore, objective practice, theory response saving and Virtual Lab interactions on a phone and tablet, including narrow width and large text.
7. Verify CI and an APK artifact for the current route head, then install and test that exact APK on the target Huawei Android 10 device.

Do not change this lesson to MASTERY-READY or VERIFIED until the applicable syllabus, academic and technical gates have evidence.
