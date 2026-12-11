# Biology lesson audit — Ecology of Populations

**Lesson ID:** `bio-populations`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical lesson source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyPopulationContent.kt`

## 1. Identity and implementation

- Catalogue entry: `BiologyCourse.kt`, lesson ID `bio-populations`.
- Objective content: `JambBiologyPopulationContent.kt`, exposed through `JambBiologyDeepContent.forTopic("bio-populations")`.
- Activity routes: `BiologyInteractiveLessonActivities.kt` places `BiologyPopulationSamplingCard()` in the EXAMPLES stage. `LearningCatalog.kt` places `PopulationSamplingSimulationCard()`, `PercentageCoverPointInterceptLab()`, `MarkReleaseRecaptureSimulationCard()` and `EcologicalSuccessionCard()` in the LAB stage.
- Related reusable ecology sampling implementation: `EcologyQuadratSamplingLab.kt`, with `QuadratSamplingAnalysis.summarise(...)` and tests in `QuadratSamplingAnalysisTest.kt`. Its exact connection to the lesson's active Virtual Lab route still needs verification; do not count it as integrated until that route is confirmed.
- Tests: `JambBiologyDeepContentTest.kt`, `LearningCatalogTest.kt`, `QuadratSamplingAnalysisTest.kt`.
- Stable lesson ID and existing check IDs were preserved. Seven new check IDs are now present: `bio-pop-20` through `bio-pop-26`.

## 2. Syllabus sources and scope

### JAMB

Primary source: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf), Section C / Ecology of Populations (printed PDF page 35 in the accessible copy).

The C5 requirements include:

1. Reasons for rapid human population change and consequences of overcrowding.
2. Calculation of population density as organisms per unit area.
3. Factors that bring about competition.
4. Relationship between population increase, disease, food shortage and limited space, and intra-/inter-specific competition.
5. Niche differentiation and competition.
6. Relationship between competition and succession.
7. Biotic factors affecting population size: food, pests, disease, predation, competition and reproductive ability.
8. Abiotic factors affecting population size: temperature, space, light, rainfall, topography, pressure and pH.
9. Interactions between biotic and abiotic factors, including drought/water scarcity leading to food shortage, reduced space and increased disease rates.
10. Primary and secondary succession, tracing community change towards a climax stage of relative stability in plant populations.

**Source wording note:** The accessible IBASS PDF appears to print “intra-specific completion” in the niche-differentiation objective. The surrounding competition context indicates a wording/typographical issue. The lesson distinguishes intra-specific competition (within one species), inter-specific competition (between species) and niche differentiation/resource partitioning. The source wording is retained in the crosswalk note rather than silently changed.

### WAEC Nigeria

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The provisional Nigerian Section C ecology map includes population size, dominance and density, alongside other basic ecological concepts. The lesson now explains dominance by an explicitly stated measure such as percentage cover.

**Source limitation:** The current WAEC crosswalk remains provisional pending direct verification of the current WAEC-issued Biology syllabus PDF. Do not mark WAEC coverage VERIFIED from the secondary copy.

## 3. Current teaching and assessment inventory

**Current implementation snapshot:**

- 6 objective-level lesson sections.
- 15 teaching points.
- 30 concept checks.
- 90 mapped incorrect-option explanations.
- Every teaching point is mapped to at least one concept check.
- Existing check IDs are retained; eleven new checks are `bio-pop-20`–`bio-pop-30`.

The objectives cover:

1. Population definition and boundaries; size, density, dispersion and ecological dominance.
2. Births, deaths, immigration and emigration; regulating factors; human population change and overcrowding; competition and niche differentiation; biotic/abiotic interactions.
3. Population abundance estimation, quadrat sampling and mark–release–recapture.
4. Exponential/logistic growth, growth curves, limiting resources and carrying capacity.
5. Pioneer species, seral stages, primary/secondary succession and climax stability.
6. Population/succession data interpretation, disturbance and management.

The 11 added checks (`bio-pop-20`–`bio-pop-30`) assess:

- `bio-pop-20`: human population growth and overcrowding.
- `bio-pop-21`: niche differentiation and inter-specific competition.
- `bio-pop-22`: drought-related interaction between abiotic conditions, food availability, crowding and biotic effects.
- `bio-pop-23`: succession towards a comparatively stable climax plant community.
- `bio-pop-24`: ecological dominance measured by percentage cover.
- `bio-pop-25`: percentage-cover calculation from occupied grid cells.
- `bio-pop-26`: repeatable grid-cell scoring for percentage-cover estimates.
- `bio-pop-27`: limiting resources that intensify competition.
- `bio-pop-28`: biotic factors affecting population size, including food, pests, disease, predation and reproductive ability.
- `bio-pop-29`: abiotic factors affecting population size, including temperature, light, rainfall, topography, pressure and pH.
- `bio-pop-30`: integrated population increase, food/space limitation, intraspecific competition and density-dependent disease.

## 4. Activities and practical evidence

### Existing lesson activity route

The population lesson now has stage-specific activity routes:

- **EXAMPLES:** `BiologyInteractiveLessonActivities.kt` renders `BiologyPopulationSamplingCard()`, the editable estimator for population density, occupied-quadrat frequency and gridded-quadrat percentage cover.
- **LAB:** `LearningCatalog.kt` uses `populationSamplingVirtualLabTopicIds` and `populationEcologyInteractiveActivityIds` to render `PopulationSamplingSimulationCard()` (random/systematic sampling, uniform/clumped distributions, sample-size comparison and sampling error), `PercentageCoverPointInterceptLab()` (25-point hit/miss practical) and `EcologicalSuccessionCard()` (interactive succession-stage explorer).
- **PROJECT:** `PopulationEcologyFieldProject()` collects real quadrat counts, calculates density/estimated population, records a quadrat table and proportional bar chart, and applies a 30-mark rubric.

The succession explorer was moved from EXAMPLES to LAB to avoid showing the same simulation in two stages. The older `EcologyQuadratSamplingLab.kt` is not separately routed; its tested analysis model is reused by the active estimator. The field project remains distinct from model-generated Virtual Lab data.

### Related quadrat sampling model

`EcologyQuadratSamplingLab.kt` contains:

- A validated quadrat-sampling calculation model.
- Simulated counts across five quadrats, each 0.25 m².
- Density and frequency calculations.
- A worked frequency concept check.
- A field-project brief using random coordinates or a systematic transect.
- Explicit labelling that the starting counts are simulated, not real observations.

Its calculation tests cover normal input, zero counts, empty samples, negative counts and invalid quadrat area. Confirm that this lab is actually linked from the lesson before treating it as lesson-level completion evidence.

### Route and reuse inspection — 7 December 2026

- Confirmed stage separation: BiologyInteractiveLessonActivities.kt renders BiologyPopulationSamplingCard() in EXAMPLES. LearningCatalog.kt renders PopulationSamplingSimulationCard(), PercentageCoverPointInterceptLab() and EcologicalSuccessionCard() in LAB. The random/systematic sampling simulation and point-intercept lab were already connected to LAB; the recent correction moves succession out of EXAMPLES and into LAB so it is not duplicated.
- The active population calculator now uses the shared estimatePopulationFromQuadrats(...) engine for density and estimated population, and QuadratSamplingAnalysis.summarise(...) for occupied-quadrat frequency.
- The calculator displays the frequency percentage and explains why frequency and density are different measures. Zero-count quadrats remain in the sampled-area total and frequency denominator.
- EcologyQuadratSamplingLab.kt is a separate older interactive sample-count lab and is not called by the current dispatcher. Do not count it as a second integrated lab or route it unchanged, since it would duplicate the active population calculator. Its tested analysis model is reused by the active calculator.
- The separate PopulationEcologyFieldProject is the PROJECT-stage field investigation; the Virtual Lab remains a simulated calculation activity. They have different purposes and should stay distinct.

### Practical audit still required

Verify the active lesson activity against the applicable requirements:

- A focused investigation question is now captured as a required field; the form gives a distance-from-footpath example.
- Apparatus and materials are captured as a required field, with a quadrat, tape, field guide and recording materials as examples.
- Safe field-site selection, permission and precautions are explained in the field-method instructions.
- Independent/sampling-gradient, dependent and controlled variables are captured as required fields. Descriptive surveys are explicitly allowed to state that no variable is manipulated.
- Random or systematic sampling is selected explicitly, and a rationale is required. The example test record uses a systematic transect for a distance gradient.
- Adequate number of repeats and treatment of zero counts.
- Raw-data recording with units.
- A readable quadrat-by-quadrat results table is now generated from the recorded field counts, retaining zero-count quadrats and their identifiers.
- Density, frequency and percentage cover are now taught as distinct measures: the EXAMPLES estimator calculates density, occupied-quadrat frequency and gridded cover; the LAB point-intercept activity records hits/misses and calculates cover. The PROJECT now records one location/distance, organism count and percentage-cover grid-cell count for every quadrat. It validates matching sample counts and locations, applies a consistent grid size/scoring rule, and calculates density, estimated population and mean cover.
- A proportional bar chart is generated from raw counts and includes zero-count quadrats. The project also instructs learners to draw their own labelled graph using recorded transect distances or sampling positions; the in-app bars are explicitly not a substitute for a correctly labelled graph. Student graph assessment and accessibility on narrow screens still need review.
- Interpretation, sampling bias, detectability and limitations.
- Evidence-based conclusion and evaluation/improvements.
- Clear distinction between simulated values and real field observations.

Do not create another quadrat lab or succession activity until the current route and reusable resources have been inspected.

- Added check `bio-pop-26`: reproducible grid-cell scoring using a stated cell-centre rule and consistent grid size.
- Expanded the field project to require at least ten cover-cell counts matching the organism-count quadrats; added validation and mean-cover calculation.
- The PROJECT rubric now totals 30 marks: it assesses the question, apparatus/safety, sampling design and variables, raw data and labelled graph, density/population calculations, percentage-cover method, interpretation, conclusion and limitations.
- Added regression coverage for field cover parsing, quadrat-location/count matching, invalid values, mean cover, JSON save/restore and the 30-mark rubric.

## 5. Regression and verification

Added/updated tests:

- `populationEcologyCoversPopulationObjectivesAndAssessesEveryTeachingPoint` checks the 6 objectives, 15 teaching points, 30 checks, point-index mapping and C5 syllabus concepts.
- `populationEcologyDistractorFeedbackExplainsEveryWrongOptionWithSpecificEcology` now expects 30 checks and 90 mapped distractor explanations.
- `populationEcologyDeepLessonCoversAllSixSyllabusObjectives` in `LearningCatalogTest.kt` now validates the expanded point count and each objective's own point-index range.
- `QuadratSamplingAnalysisTest.kt` checks density/frequency arithmetic and invalid inputs.

CI history:

- Run [47725723140](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725723140) failed with three stale assertions after the lesson expansion: a cell feedback count was accidentally changed, and two population tests still expected 19 checks/two points.
- Population tests were updated for 24 checks, 72 distractor explanations, variable point counts and objective-relative point indices.
- Run [47725945540](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725945540) then failed only on the remaining cell test sum (expected 72, actual 57). The cell baseline is now restored to 19 checks / 57 explanations in commit `eb4eb09df21fdf2c1dcdea4cbdf9aa6092368259`.
- A later run [47769918933](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769918933) passed its unit-test step on commit `222471c3cd3c97e263cdd3331b3539aa6c025915`, but predates the field-data chart and percentage-cover lesson expansion. Run [47770445688](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770445688) failed at the unit-test stage (592 tests, one failure): a broad test-count edit had changed the unrelated evolution-theory baseline from 24/72 to 25/75. The unrelated test baseline was restored in commit `516e09fca4b24360a33b4f24798a3f191a8c0235`; population ecology was later expanded to 26 checks / 78 distractor explanations. Run [47770774422](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770774422) passed all unit tests, debug APK build and artifact upload on commit `516e09fca4b24360a33b4f24798a3f191a8c0235`. Artifact `MeritPrep-debug-apk` (20,584,085 bytes) is available until 21 December 2026. This build includes the population field table/chart and percentage-cover calculator, but predates the final EXAMPLES/LAB stage correction. The stage-correction run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440) passed unit tests and was building the debug APK at last inspection. Run [47771436493](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771436493) checks the added mark–release–recapture lab and its tests. The older APK is not the latest complete build.

- Run [47775082758](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47775082758) exposed a Kotlin syntax error after adding `bio-pop-26`: a missing comma between two concept-check entries. The separator has been corrected in commit `4081ca362e5a030241d755d0646a25ae2b572b21`. A new run must verify the corrected content and expanded field-project rubric tests; no current-head pass is claimed.

- The compile issue was corrected in `4081ca362e5a030241d755d0646a25ae2b572b21`; a subsequent project audit caught and corrected a stale UI label that still displayed “26 marks” after the rubric increased to 30 (`bae913f6dd04291198f6e06ca0047f7d607eeee3`). The field-project regression test now asserts the rubric totals 30 and allocates four marks to cover methodology (`9838ab1e8eb70c111efc307f1c5594f9ba7ca8bb`). Run [47776458319](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47776458319) failed because its test merge did not include the subsequent `repeatable` wording correction. Run [47776509181](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47776509181) passed unit tests on commit `db8f86d9c35db393a4c4dfd598785d750fe942c2`; debug APK build was in progress and artifact upload had not started at last inspection. That passing head includes the 30-mark rubric correction and cell-centre repeatability teaching, but predates the new per-quadrat location field and student graph-construction instructions. The exact current head is being checked by run [47776659314](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47776659314); unit tests were still in progress at last inspection. No current-head pass is claimed.

No APK build/artifact or physical-device validation is claimed until the latest CI completes and the exact artifact is installed and tested.

## 6. Duplicate and change-control decisions

- Extended the existing `bio-populations` lesson; did not create a second population-ecology lesson.
- Reused the existing check bank and preserved previous check IDs.
- Added seven new check IDs (`bio-pop-20`–`bio-pop-26`).
- Existing quadrat sampling and point-intercept LAB routes were retained; the succession explorer was moved from EXAMPLES to LAB to avoid duplicate display. The population estimator remains in EXAMPLES.
- No learner-progress identifiers were renamed or removed.

Relevant commits:

- Initial population content/check extension: `4e226c842077b7f53e3590b856d4f97358cbe042`.
- Added the three explicit teaching points: `fcf745fdcfcee372907184a56c39c269467b7c8d`.
- Population regression-test corrections: `9e36e6935838eed73fb0717a4bc8584688ca7862`, `e925ce543e96ad283c40e27bc7d1f3e30c31f7b0`; restored cell feedback assertion `eb4eb09df21fdf2c1dcdea4cbdf9aa6092368259`.
- JAMB crosswalk update: `15be2a5a895e68218aa481858cdfa5a049a32acc`.
- WAEC provisional crosswalk update: `55d289e29e36fce1bbc7903ff4fff6c1d2403e16`.

## 7. Assessed population field project — implementation update

**Implementation status:** Integrated in the existing PROJECT stage; lesson remains IN DEVELOPMENT.

- Added PopulationEcologyFieldProject.kt and routed it from the existing bio-populations project stage without creating a new lesson ID.
- The learner records the site, target organism, sampling rationale, habitat/quadrat area, at least ten raw quadrat counts (including zeros), prediction, interpretation, conclusion and limitation.
- Supports random or systematic sampling; the brief distinguishes random placement from systematic transects and requires permission and field safety.
- Uses the existing estimatePopulationFromQuadrats(...) calculation engine. Displays total count, sampled area, density and estimated habitat population; invalid values and sampled area exceeding habitat area are rejected by the shared engine.
- Adds a 30-mark assessment rubric and three topic-specific project-verification questions on sampling bias, density calculation and suitable quadrat populations.
- The verification questions now provide option-sensitive explanations for correct and incorrect choices.
- The project record is saved through the existing local notes store under lesson-project-bio-populations; the field-record completeness check is explicitly not presented as proof that observations are genuine or unbiased.

### Regression coverage added

- PopulationEcologyFieldProjectTest.kt: valid ten-quadrat record and expected arithmetic; rejects too few, malformed and negative counts; rejects missing rationale, unsupported method and impossible sampled-area inputs.
- LearningCatalogTest.kt: asserts the 30-mark rubric, three four-option verification questions and the topic-specific feedback explanations.

### Latest verification status

- Earlier run [47768759480](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47768759480) failed at Kotlin compilation because of an invalid import of Compose's internal weight symbol. The import was removed.
- Run [47768945585](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47768945585) on code head 05e9d87ee79e5e6ff174f44b624cfbd99fbfcbdc subsequently passed unit tests, debug APK build and artifact upload. This validates the initial field-project integration and record-validation tests, but predates the later project-feedback and interactive-succession changes.
- Latest run [47769029111](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769029111), on code head 3639da958c3f2ef5eea6f1bc167f9652e64a05ad, is in progress at the time of this update. No test pass, APK build or artifact is claimed for this new project yet.

## 8. Interactive succession simulation — implementation update

- Replaced the static primary/secondary succession comparison with an interactive stage-by-stage model in BiologyVisuals.kt.
- Learners can switch between primary and secondary succession, advance and move back through six stages in each model, and restart the selected sequence.
- Each stage describes the community and the ecological changes taking place. The model distinguishes bare substrate and pioneer colonisation from secondary succession where soil, nutrients, seeds, roots or soil organisms may remain.
- The activity explicitly avoids a universal fixed timeline or a claim that every habitat must reach a permanent forest climax.
- Added EcologicalSuccessionSimulationTest.kt to check the two ordered stage sequences, key ecological distinctions and qualified treatment of climax communities.

The population field project protocol was also expanded to explain grid-based random coordinates, systematic transects, fixed intervals and a consistent quadrat boundary rule.

**Latest app-code verification:** Run [47769391051](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769391051) was queued on code head ffadab486b330ca47117dd4d787cabee64eb0a0b after correcting a test assertion to check the stage name rather than its description. Do not claim test/build success until this run completes.

## 9. Quadrat frequency integration and route audit

- Confirmed the current population Virtual Lab dispatcher routes BiologyPopulationSamplingCard() and EcologicalSuccessionCard().
- Extended the active population calculator to display occupied-quadrat frequency alongside density and estimated population, using the existing tested QuadratSamplingAnalysis model. The explanatory text distinguishes frequency from density and explains how zero-count quadrats are treated.
- Confirmed the standalone EcologyQuadratSamplingLab.kt is not separately routed. Its calculation model is reused by the active calculator; routing the old card as an additional screen would duplicate the same task.
- The field PROJECT stage remains separate and requires actual student-collected observations.
- Latest branch source change: `fe0bd1541dea784c5949200146382408e198588c`.
- CI run [47769918933](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769918933) was still running unit tests on code head `222471c3cd3c97e263cdd3331b3539aa6c025915); run [47770018402](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770018402) was also in progress on head `711ce003fc8154464526f8c895485c5315537de4). The current branch head `fe0bd1541dea784c5949200146382408e198588c` is newer than those inspected runs, so neither run proves the latest frequency display has passed.
- No APK or device acceptance is claimed for the current branch head.

### Field-data presentation update

- Added a readable quadrat-by-quadrat raw-results table to the PROJECT stage, with the quadrat identifier and number of organisms counted.
- Added a proportional horizontal bar chart for the recorded counts. The chart preserves zero-count quadrats and scales each bar against the largest observed count.
- Added graph interpretation guidance: compare the highest and lowest counts, describe variation, and do not claim an environmental cause unless it was measured and alternative explanations were considered.
- Added unit tests for graph scaling, including zero, negative and above-maximum inputs. The field project still distinguishes record completeness from authentic field evidence and teacher verification.

**Remaining practical gaps:** the point-intercept percentage-cover method is now taught and assessed in LAB, and the grid-cell method is available in EXAMPLES. The PROJECT does not yet collect actual field percentage-cover records; confirm from the official WAEC practical requirements whether that should be added to the field project. Complete the full practical-method review and independent verification of sampling quality, species identification, raw observations and conclusions. The lesson remains IN DEVELOPMENT.

### Mark–release–recapture investigation
**Latest route CI evidence:** Run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440) passed unit tests on the stage-corrected route before mark–release–recapture was added; its APK build was still in progress at last inspection. Run [47771436493](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771436493) covers the new mark–release–recapture code and tests and remains in progress. The earlier successful APK artifact from run 47770774422 predates the stage correction and the mark–release–recapture lab; it is not the latest complete build.
Run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440) has now passed unit tests, debug APK build and artifact upload on stage-corrected commit `3b70b67fd273a115bf5f8289af89bbfa095df04c`. Artifact `MeritPrep-debug-apk` is 20,583,306 bytes, SHA-256 `180449038cd0d75cbbedc5066dbb85e856a8c43015a7509253c59738ea715623`, and expires 21 December 2026. This is a verified build of the EXAMPLES/LAB stage correction, but it predates the mark–release–recapture activity.
Run [47771436493](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771436493) has passed all unit tests, including the mark–release–recapture calculation/validation tests and population activity registry assertion; its debug APK build is in progress. Artifact upload has not yet completed.


- Added MarkReleaseRecaptureSimulationCard() to the LAB stage. Students vary the first marked sample (M), second total sample (C) and marked recaptures (R), then see the Lincoln–Petersen estimate (N = MC/R).
- The model rejects zero/negative inputs and impossible recapture counts (R greater than M or C). It explains the closed-population, mark-retention, harmless-marking, mixing and equal-capture-probability assumptions.
- Added MarkReleaseRecaptureSimulationTest.kt for the worked 40 × 50 ÷ 10 = 200 estimate, inverse response to recapture count, and invalid/impossible inputs.
- Added the activity ID to the population lesson activity registry and its route test.

### Field percentage-cover practical extension

- Extended the PROJECT record to capture occupied grid-cell counts for each quadrat, alongside organism counts.
- Requires the same grid size and operational scoring rule across quadrats: count a cell when the vertical projection of the target species covers the cell centre.
- Requires at least ten cover observations and exactly one cover count for each organism-count quadrat; every count must be between zero and the stated grid-cell total.
- Calculates per-quadrat cover and the mean percentage cover across equal-sized quadrats. Zero-cover quadrats remain in the mean.
- Updated the project rubric from 26 to 30 marks, allocating four marks to consistent percentage-cover scoring and calculation.
- Added unit tests for parsing, bounds, matching sample counts, mean calculation and invalid grid sizes.
- This captures field measurement evidence rather than relying solely on the separate simulated cover calculator. It still cannot authenticate that the student actually collected the observations; teacher review remains necessary.

### Field-project planning and persistence extension
- Added a required semicolon-separated location/distance entry for each quadrat; validation enforces exactly one nonblank location per organism-count record. The generated raw table now pairs Q-number, recorded location, organism count and occupied cover cells.
- The graph guidance requires students to construct a correctly labelled graph from their observations, using distance/position as the horizontal axis for a transect and organism count or percentage cover as the response. The in-app bar display is identified as a quick comparison only.

 — 7 December 2026

- Added required investigation-question, apparatus/materials, independent or sampling-gradient, dependent-variable and controlled-factor fields.
- The form explicitly distinguishes descriptive surveys from experiments; learners may state that no variable is manipulated rather than inventing an independent variable.
- The worked test fixture now models a systematic transect away from a footpath, with matching 0.5 m × 0.5 m quadrat area and 100-cell cover grid.
- Added JSON save/restore round-trip coverage for the field record, including percentage-cover observations, quadrat locations and investigation-planning fields. The unit-test environment initially exposed Android's unmocked org.json stub; a JVM JSON implementation was added to the test classpath so the codec can be exercised without weakening the test.
- Rubric is 30 marks: aim/question (3), apparatus/site permission/safety (3), sampling design/variables/rationale (4), raw data (4), density/population calculation (4), percentage-cover method (4), interpretation (3), conclusion (3), limitations/improvements (2).

### Activity-stage audit and correction

- The random/systematic sampling simulation and point-intercept percentage-cover practical were already connected to the LAB stage in LearningCatalog.kt; they were not newly added by the latest route edit.
- The population estimator is an interactive worked-calculation activity in EXAMPLES, not a virtual-lab investigation.
- EcologicalSuccessionCard() had been placed in EXAMPLES. It is now moved to LAB, alongside the sampling and point-intercept investigations, to match its simulation purpose and avoid showing the same activity in two stages.
- The activity registry and LearningCatalogTest assert the five stable activity identifiers. The stage-specific dispatcher is responsible for rendering the estimator in EXAMPLES and the four investigations in LAB.
- Simulated sampling counts and point-intercept demonstrations are model-based. They are not real field observations and must not be copied into the assessed field project.

### Interactive percentage-cover calculator

- Added occupied-grid-cell and total-grid-cell inputs to the active BiologyPopulationSamplingCard().
- The calculator now validates the grid counts and calculates percentage cover as (occupied cells ÷ total cells) × 100.
- It explains the consistent cell-centre scoring rule and reports invalid inputs rather than producing a misleading percentage.
- Added BiologyPopulationSamplingTest coverage for 28%, 0%, 100%, negative counts, occupied counts above the total and zero/negative grid sizes.

## 10. Percentage-cover teaching and assessment update

- Expanded the ecological-dominance teaching point with the definition of percentage cover, gridded-quadrat and point-intercept estimation methods, a worked 28/100 example, and a distinction between cover and frequency.
- Added concept check `bio-pop-25`, assessing percentage-cover calculation with four plausible options and individual explanations for all incorrect options.
- Updated the deep-content and lesson tests to require 26 checks and 78 distractor explanations, and to assert the new calculation is mapped to the existing ecological-dominance teaching point.
- This is a WAEC-relevant extension in the provisional crosswalk; it does not change the six JAMB objective count or add a new objective.

### Verification update — 7 December 2026

- Latest branch head checked: `a47c1304e9dcd11166cc369a639e856388b8c77a`.
- Android CI run [47772071110](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47772071110) completed successfully on that exact head.
- Confirmed successful steps: unit tests, debug APK build and APK artifact upload.
- Artifact: `MeritPrep-debug-apk` (20,593,974 bytes; not expired at inspection).
- This confirms the automated build and tests on GitHub. It does not establish that the APK has been installed or accepted on a physical phone, or that all visual layouts work with narrow screens and large font settings.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The new syllabus teaching and assessment content is implemented, but this is not a full lesson verification or academic sign-off.

### JAMB C5 statement-level audit — 8 December 2026

The ten C5 requirements have now been mapped in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md` to the existing objectives, teaching-point headings and stable concept-check IDs. The audit confirms teaching coverage across all ten requirements. Direct assessment is **PARTIAL** for four requirements:

- Competition-producing limiting resources are taught but not directly checked as a distinct concept.
- The combined relationship among population increase, disease, food shortage, limited space and intra-/inter-specific competition is represented across separate checks but lacks a distinct integrated assessment.
- The biotic factor list is taught, but pests, predation and reproductive ability lack direct concept-check assessment.
- The abiotic factor list is taught, but temperature, light, topography, pressure and pH are not directly sampled by a concept check.

The other six requirements have direct assessment evidence recorded in the crosswalk. Existing lesson IDs, all 26 concept-check IDs and the six-objective structure are unchanged by this audit. This is a traceability review, not academic sign-off.

**Next targeted change:** add a small number of new checks to the existing second objective for the four partial requirements, without duplicating existing checks or changing the current Virtual Lab/Project routes. Reuse the existing quadrat and succession activities; do not create parallel activities.

Next actions:

1. The exact latest branch head `a47c1304e9dcd11166cc369a639e856388b8c77a` passed Android CI run [47772071110](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47772071110): unit tests, debug APK build and artifact upload all succeeded. Artifact `MeritPrep-debug-apk` is available from that run. This is CI verification, not physical-device acceptance.
2. Complete the remaining practical-method audit: verify field safety, repeats, species identification, sampling bias, graph construction/accessibility and evaluation against the official WAEC practical requirements. Question, apparatus, variable plan and actual per-quadrat cover records are now implemented but still need academic/device review.
3. C5 statement-level mapping is now recorded in `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; all ten requirements have direct concept-check evidence after adding `bio-pop-27`–`bio-pop-30`. Independent Biology review remains outstanding.
4. Confirm the WAEC Nigeria source and complete the relevant Section C mapping; the current crosswalk is provisional.
5. Obtain independent Biology review.
6. Complete narrow-phone, large-font, tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
