# Biology B4 — Respiration and gaseous exchange

**Lesson ID:** `bio-respiration`  
**Learner-facing title:** Respiration and gaseous exchange  
**Task ID:** `BIO-B4-RESPIRATION-OBJECTIVE-DEPTH-001`  
**Status:** IN DEVELOPMENT — source implementation expanded; five exact-head test failures were diagnosed and corrected in the latest source/test commits; fresh exact-head CI is required. Independent academic review and WAEC mapping remain open.  
**Primary JAMB source:** [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf), Section B, Topic 4: Respiration. Checked 13 December 2026.  
**Current code branch:** `content/jamb-syllabus-depth-phase-1`

## 1. Scope and syllabus boundary

The current official JAMB IBASS Biology syllabus specifies four content areas for B4: respiratory organs and surfaces; gaseous exchange in plants and animals; aerobic respiration; and anaerobic respiration. It gives ten candidate objectives. The internal IDs below are MeritPrep traceability keys, not numbering printed by JAMB.

| Internal objective ID | Official JAMB candidate outcome, expressed as a traceable requirement | Deep lesson group(s) |
|---|---|---|
| `jamb-bio-b4-o1` | Explain the significance of respiration. | 1 |
| `jamb-bio-b4-o2` | Describe a simplified outline of glycolysis and the Krebs cycle with reference to ATP production. | 2 |
| `jamb-bio-b4-o3` | Interpret experimental evidence for gaseous exchange, respiratory products and heat production. | 8 |
| `jamb-bio-b4-o4` | Describe respiratory organs and surfaces and identify organisms in which they occur: body surface, gill, trachea, lungs, stomata and lenticel. | 4, 5 |
| `jamb-bio-b4-o5` | Explain the mechanism of opening and closing of stomata. | 7 |
| `jamb-bio-b4-o6` | Determine respiratory mechanisms in plants and animals. | 4, 6, 7 |
| `jamb-bio-b4-o7` | Explain the role of oxygen in energy liberation. | 2, 3 |
| `jamb-bio-b4-o8` | Explain the effect of insufficient oxygen supply to muscles. | 3 |
| `jamb-bio-b4-o9` | Demonstrate fermentation using yeast cells and sugar solution. | 9 |
| `jamb-bio-b4-o10` | State the economic importance of yeasts. | 9 |

## 2. Current instructional inventory

- **Nine deep objective groups**, 18 teaching points and 27 independent concept checks. Every point has an example/exam-focus entry; each check has a correct-answer explanation and a separate explanation for every wrong option.
- **Learner-facing catalogue:** nine stated learning outcomes and additional sections on stomatal control, experimental interpretation and yeast fermentation.
- **Question bank:** 19 original MeritPrep practice items, `bio-resp-001`–`bio-resp-019`. All 19 carry one or more of the ten internal B4 objective IDs. All 19 now have three option-specific distractor explanations. The items are not official past questions and are not marked independently verified.
- **Answer-position balance:** eight new items were added with two correct answers at each option index. The complete Biology bank is now expected to contain 388 items with 97 correct answers at each option index; exact-head tests must confirm this.
- **Examples:** deep teaching points include organism-specific examples, experimental interpretation and a Nigerian bakery context for yeast.
- **Context:** six selectable case scenarios now cover all ten internal B4 objective IDs. Cases address yeast fermentation in a Nigerian bakery, seed respirometry, stomatal closure during crop water stress, oxygen limitation during a sprint, ATP production in aerobic respiration and heat release by germinating seeds. Each case has three options, a worked explanation and a specific explanation for each incorrect option.
- **Virtual Lab:** the existing respiration pathway explorer remains an illustrative model with an explicit limitation statement. The measured-data yeast activity is now routed into the Respiration Virtual Lab stage as `YeastFermentationInvestigation()` and excluded from Examples by the placement guard; the separate pathway explorer remains in supplementary Biotechnology. The project brief is routed into the learner-facing Project stage; it accepts measured initial/final gas volumes and elapsed time, calculates gas production and average rate, and does not invent experimental readings.
- **External resources:** the current code lists SciSim and Harvard LabXchange respiration resources. Their present availability, licensing and exact learning-objective fit have not yet been revalidated in this task.
- **Project:** `BiologyProjectBriefLibrary.find("bio-respiration")` now provides a controlled yeast-fermentation investigation with aim, background, materials, variables, method, control, raw data, calculations, graph, analysis, safety, limitations and a 26-mark rubric. `LearningCatalog.kt` routes this brief through `BiologyTopicProjectBrief("bio-respiration")` in the learner-facing Project stage.

## 3. Code and test locations

| Purpose | File |
|---|---|
| Deep teaching content, examples, misconceptions and checks | `app/src/main/java/com/kaycee/meritprep/JambBiologyRespirationContent.kt` |
| Learner-facing objectives and summary sections | `app/src/main/java/com/kaycee/meritprep/LearningCatalog.kt` |
| B4 objective-mapped practice bank | `app/src/main/java/com/kaycee/meritprep/BiologyQuestionBank.kt` |
| Yeast gas-volume/rate activity | `app/src/main/java/com/kaycee/meritprep/BiotechnologyLearningActivity.kt` (`YeastFermentationInvestigation`) |
| Respiration Virtual Lab stage routing | `app/src/main/java/com/kaycee/meritprep/BiologySupplementalActivities.kt` |
| Controlled yeast investigation project brief | `app/src/main/java/com/kaycee/meritprep/BiologyCellProject.kt` |
| Deep-content regression tests | `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt` |
| Question-bank mapping and feedback tests | `app/src/test/java/com/kaycee/meritprep/BiologyQuestionBankTest.kt` |
| Project brief tests | `app/src/test/java/com/kaycee/meritprep/BiologyCellProjectTest.kt` |
| Interactive coverage tests | `app/src/test/java/com/kaycee/meritprep/BiologySupplementalActivityCoverageTest.kt` |

## 4. Fermentation activity reuse and separation

The yeast gas-volume calculator previously appeared under the supplementary Biotechnology Examples route. It has been moved to the B4 Respiration Virtual Lab route because the direct JAMB requirement to demonstrate fermentation with yeast and sugar solution belongs here. The separate `FermentationExplorer()` remains in supplementary Biotechnology as a conceptual pathway model; it is not a second gas-measurement practical.

The practical activity requires learners to use real measured values. It includes a fair-test reminder and cautions against blocked outlets or pressure accumulation in rigid sealed vessels. It does not claim that gas volume directly measures ATP yield or ethanol concentration.

## 5. Outstanding quality gates

1. Run exact-head Android CI and verify all unit tests, debug APK build and artifact upload. Do not report success until all three steps pass on the resulting commit.
2. Independently review all nine teaching groups for Biology accuracy, syllabus depth, terminology and examination relevance.
3. Review the yeast apparatus and gas collection method with a Biology teacher before presenting it as a classroom-ready practical.
4. Independently review the six Context cases for scientific accuracy, interpretation quality and local relevance; their automated mapping test is not an academic sign-off.
5. Verify the current WAEC-issued Biology syllabus before assigning WAEC objective IDs or claiming WAEC practical/theory coverage. WAEC mapping remains provisional.
6. Revalidate external links and licensing, then complete phone/tablet, offline and physical-device acceptance.
7. Do not mark the lesson complete until every B4 statement is verified through source-to-teaching-to-assessment traceability and the release checklist.

## 6. Latest CI triage and next development step

Run `49086056716` on `ef939350532ce552e4bb6d4d2c6d6f0d2f8175b3` executed 745 unit tests and failed five assertions. Those causes were repaired: a stale Biotechnology provenance assertion; stale Nutrition expected check count; missing `pointIndex` link for `bio-resp-27`; short soda-lime distractor feedback; and missing explicit bread wording. A later run `49087767145` on `98eb04be9d5f0717400a33b1236235f1be9d20bb` compiled Kotlin and executed 745 tests, with two further failures: the Biotechnology provenance assertion still rejected the supplementary source label, and the yeast-economics Context assertion required explicit brewing evidence. The assertion now accepts the two correctly labelled original-practice classes, and the bakery explanation now explicitly states yeast fermentation is used in brewing to produce ethanol and carbon dioxide. Repair commits: `a4142b872fe7719480b0929d69232aa0cb0a8da7` and `5a63b5c3a7cbbf7e2882aeb4ec8dac2b6c66e6db`. A fresh exact-head CI run is required; do not claim APK or test success until it passes.

After exact-head CI passes, independently review the full B4 crosswalk, six Context cases, virtual activities, Project and Quiz feedback. Preserve the nine objective groups, 27 concept checks, 19 mapped quiz items, six Context cases, respiration explorer and fermentation practical. Do not duplicate the Biotechnology fermentation-rate activity or invent WAEC requirements.
