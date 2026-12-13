# MeritPrep 2.0 — Live AI Work State

> First-read handover pointer. Verify the branch tip and CI on GitHub before continuing. This file does not replace the source, official syllabuses, tests or lesson registry.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test head before this handover update:** `ad4c7eb7622682eacb45f414b8fcf5e7c4f60782`  
**Last CI result:** Android CI run [49086056716](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49086056716) failed on parent code commit `ef939350532ce552e4bb6d4d2c6d6f0d2f8175b3`: 745 tests ran, five assertions failed, and APK build/upload were skipped. Five demonstrated causes have been repaired in code/tests through `ad4c7eb7622682eacb45f414b8fcf5e7c4f60782`. The documentation commits that follow this state update should trigger a fresh CI run; verify the exact final head before claiming success.

**Previously verified application/content baseline:** B8 Growth feedback and objective-order corrections passed exact-head Android CI [48776267670](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48776267670) on `e74ce8daf58b36709dc1cfeb9a63c3ff977d5f7f`: unit tests, debug APK build and artifact upload. Artifact ID `16518042689`, 21,049,289 bytes, SHA-256 `a50bbd98b7dadc489938123799fa8c0dc09cd4d14e97a2e379db22f24901b8de`. This does not verify later Biotechnology or Respiration changes.

## Current active work item

- **Task ID:** `BIO-B4-RESPIRATION-OBJECTIVE-DEPTH-001`
- **Classification:** IMPLEMENTED IN SOURCE / EXACT-HEAD CI PENDING / ACADEMIC REVIEW OPEN.
- **Subject / lesson:** Biology / `bio-respiration`, learner-facing title **Respiration and gaseous exchange**.
- **Official source:** Current JAMB IBASS Biology PDF, Section B, Topic 4: Respiration. Directly checked 13 December 2026. The source defines ten candidate outcomes; see `docs/lesson-registry/biology/bio-respiration.md`.
- **Deep lesson inventory:** Nine objective groups, 18 teaching points and 27 concept checks. Each point has a worked example/exam-focus entry; each check has a correct-answer explanation and a separate explanation for every wrong option.
- **Syllabus traceability:** Ten internal statement IDs, `jamb-bio-b4-o1` through `jamb-bio-b4-o10`, map the official requirements for respiration significance; glycolysis/Krebs and ATP; experimental deduction of gas exchange/products/heat; respiratory organs/surfaces; stomatal opening/closing; plant/animal respiratory mechanisms; oxygen role; insufficient oxygen to muscle; yeast fermentation demonstration; and economic importance of yeasts.
- **Context:** Six selectable case scenarios cover all ten B4 statement IDs. Cases address a Nigerian bakery's yeast fermentation, seed respirometry, stomatal closure during crop water stress, oxygen limitation during a sprint, ATP production in aerobic respiration and heat release by germinating seeds. Each case has three options, a worked explanation and specific wrong-option feedback.
- **Virtual Lab:** Existing respiration pathway explorer retained with its illustrative-model limitation. The measured-data yeast gas-volume/rate calculator is routed to the Respiration Virtual Lab stage as `YeastFermentationInvestigation()`. The placement guard keeps it out of Examples, avoiding duplicate rendering. The separate Biotechnology `FermentationExplorer()` remains a conceptual supplementary model.
- **Project:** Added a controlled yeast-fermentation investigation with aim, rationale, materials, variables, control, method, safe gas collection, raw data, calculations, graph, analysis, evaluation and a 26-mark rubric. `LearningCatalog.kt` routes `BiologyTopicProjectBrief("bio-respiration")` into the learner-facing Project stage.
- **Quiz:** 19 original Respiration bank questions, all mapped to one or more of the ten B4 statement IDs. All 19 now have three option-specific distractor explanations. The eight new questions add two correct answers at each answer index.
- **Global Biology question bank:** 388 items, expected correct-answer distribution A/B/C/D = 97 each. Exact-head tests enforce the count and balance.
- **Previous CI failure and repair:** Run [49083670008](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49083670008) failed four tests: old source-provenance assumptions, PCR evidence search omitting answer options, and outdated question-bank counts. Those assertions were corrected. Subsequent runs were cancelled by rapid pushes; run [49085818613](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49085818613) is the current verification gate for the combined code/test batch.
- **Biotechnology boundary preserved:** `bio-biotechnology` is explicitly supplementary, not a direct JAMB D3 topic. Its 14 original questions have no JAMB objective IDs. The B4 yeast demonstration is owned by `bio-respiration`; the supplementary Biotechnology pathway explorer remains separate.
- **Files changed for B4:** `JambBiologyRespirationContent.kt`; `LearningCatalog.kt`; `BiologyQuestionBank.kt`; `BiotechnologyLearningActivity.kt`; `BiologySupplementalActivities.kt`; `BiologyInteractiveLessonActivities.kt`; `BiologyCellProject.kt`; `TopicScenarioActivities.kt`; tests `JambBiologyDeepContentTest.kt`, `BiologyQuestionBankTest.kt`, `LearningCatalogTest.kt`, `BiologyCellProjectTest.kt`, `TopicScenarioActivitiesTest.kt`, `BiologySupplementalActivityPlacementTest.kt`.
- **Documentation changed:** `docs/lesson-registry/biology/bio-respiration.md`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`; `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Key implementation commits:** deep teaching `92f60c5ca112f9eca6a6d7c58e0be925207fc317`; Project `be9c993695f0a2ace2df3940d094a4dc16bcd17e`; mapped Quiz additions `389f3db1cf8eca7c8124d28fa00e0d8dce509272`; complete Quiz feedback `9a75303949dd8883e702332fb4be7243164d0538`; Context cases `85f3731399c955d827db813cce3f532e7c122d65`, heat case `659467670068709c1d2e331e5179da84ccac0375`; Context regression `63174f05ca60d703a54598526f9c73d955b42b15`; Project stage route `3670948c618e4a52ff0203aa15ce3a68b7a2ef3c`. Activity routing and stage separation commits are recorded in the session log.

## Remaining release gates

1. Confirm run [49085818613](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49085818613) completes all unit tests, debug APK build and artifact upload. If it fails, inspect the actual failure and repair only the demonstrated defect.
2. Independent Biology review of all ten B4 statements, nine deep objective groups, 27 checks, 19 Quiz items, six Context cases, Virtual Lab and Project.
3. Teacher validation of the yeast practical apparatus, temperature range, control, gas measurement, pressure relief and safe disposal.
4. Revalidate SciSim and Harvard LabXchange resource availability, suitability, licensing and attribution.
5. Verify the current WAEC-issued Biology syllabus before assigning WAEC IDs or claiming WAEC practical/theory completeness. WAEC mapping remains provisional.
6. Complete responsive phone/tablet, offline and physical-device acceptance.

## Governing records

- Master queue: `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`.
- Respiration registry: `docs/lesson-registry/biology/bio-respiration.md`.
- Biotechnology registry: `docs/lesson-registry/biology/bio-biotechnology.md`.
- Biology crosswalk: `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`.
- Official syllabus source register: `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`.
- Session history: `docs/DEVELOPMENT_SESSION_LOG.md`.
