# Biology B4 — Respiration and gaseous exchange

**Lesson ID:** `bio-respiration`  
**Learner-facing title:** Respiration and gaseous exchange  
**Task ID:** `BIO-B4-RESPIRATION-OBJECTIVE-DEPTH-001`  
**Status:** IMPLEMENTED / EXACT-HEAD CI VERIFIED on `a3135f65054728fe24869beac5bcf40cbde96d54` (Android CI run [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151)); independent Biology review, teacher practical validation, WAEC primary-source mapping and device acceptance remain open.  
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
- **Answer-position balance:** eight new items were added with two correct answers at each option index. The complete Biology bank contains 388 items with 97 correct answers at each option index; exact-head CI run [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151) passed on the stated SHA.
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

1. Exact-head Android CI run [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151) passed on `a3135f65054728fe24869beac5bcf40cbde96d54`, including unit tests, debug APK build and artifact upload. This closes the technical verification gate for the current B4 source/test batch, not the academic or release gates.
2. Independently review all nine teaching groups for Biology accuracy, syllabus depth, terminology and examination relevance.
3. Review the yeast apparatus and gas collection method with a Biology teacher before presenting it as a classroom-ready practical.
4. Independently review the six Context cases for scientific accuracy, interpretation quality and local relevance; their automated mapping test is not an academic sign-off.
5. Verify the current WAEC-issued Biology syllabus before assigning WAEC objective IDs or claiming WAEC practical/theory coverage. WAEC mapping remains provisional.
6. Revalidate external links and licensing, then complete phone/tablet, offline and physical-device acceptance.
7. Do not mark the lesson complete until every B4 statement is verified through source-to-teaching-to-assessment traceability and the release checklist.

## 6. Exact-head CI result and next development step

The earlier failures on runs `49086056716` and `49087767145` were repaired with targeted changes: stale Biology question-bank provenance assertions, a stale Nutrition check count, the missing `pointIndex` link for `bio-resp-27`, short soda-lime distractor feedback, and the bakery Context wording. Exact-head Android CI [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151) subsequently passed on `a3135f65054728fe24869beac5bcf40cbde96d54`. The job completed unit tests, debug APK build and artifact upload; artifact ID `16673043466`, 21,068,161 bytes, SHA-256 `026bb9e8691312b09e78b3356d980459ec3ee70e61ed5a44d2197f1c48e3f4ad`.

Next work has moved to B5 Excretion. The existing five-objective, 15-point, 15-check lesson and nephron model are preserved. The current B5 batch adds five Context cases and a 26-mark plant-product survey Project. See `docs/lesson-registry/biology/bio-excretion.md`; exact-head CI for the B5 extension is pending. Do not reopen or rewrite B4 unless independent review identifies a specific defect.
