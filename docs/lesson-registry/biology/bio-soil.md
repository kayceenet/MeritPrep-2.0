# Biology lesson audit — Soil Ecology and Conservation

**Lesson ID:** `bio-soil`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical lesson source:** `app/src/main/java/com/kaycee/meritprep/JambBiologySoilContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-soil`, title “Soil ecology and conservation”, in `BiologyCourse.kt`.
- Canonical deep teaching content: `JambBiologySoilContent.kt`, dispatched by `JambBiologyDeepContent.forTopic("bio-soil")`.
- Existing learning-stage route: `LearningCatalog.kt`.
- Native soil-water lab: `SoilWaterMovementLab.kt`, exposed by `BiologySupplementalLessonActivity("bio-soil")`.
- Guided investigation: `GuidedInvestigationActivity.kt`, profile for `bio-soil`.
- External resource metadata: `ScienceMediaCatalog.kt`, resource ID `bio-soil-labgames`.
- Applied project: `SoilConservationFieldProject()` in `BiologySoilLearningActivities.kt`, already routed from `LessonStage.PROJECT` in `LearningCatalog.kt`.
- Project reasoning verification: `soilConservationProjectVerificationQuestions()` in `LearningCatalog.kt`.
- Tests: `JambBiologyDeepContentTest.kt`, `LearningCatalogTest.kt`, `SoilWaterMovementAnalysisTest.kt`, `BiologySupplementalActivityCoverageTest.kt`.

The stable lesson ID and all existing concept-check IDs are preserved. No duplicate lesson was created.

## 2. Syllabus mapping

### JAMB Biology — C6 Soil

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf). The repository crosswalk maps C6 to this lesson.

The lesson addresses the listed C6 scope:

- Sandy, loamy and clayey soils and their properties.
- Soil texture and structure.
- Porosity, permeability, infiltration, percolation and capillarity.
- Humus and soil organisms.
- Soil air and water.
- Soil fertility, fertility loss and renewal.
- Erosion, leaching, compaction and salinisation.
- Conservation practices matched to the degradation process.

### WAEC Nigeria

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The provisional WAEC map places soil conservation under “Conservation of Natural Resources” and includes soil within “Basic Ecological Concepts”. The soil-water investigation and conservation field project provide practical-style evidence for these areas.

**Source limitation:** The WAEC crosswalk remains provisional because a current WAEC-issued Biology syllabus PDF has not been directly verified. Do not mark WAEC coverage VERIFIED on the basis of the third-party reproduction.

## 3. Teaching and concept-check inventory

Current canonical content:

- 6 objective-level sections.
- 12 teaching points.
- 18 concept checks.
- 54 mapped incorrect-option explanations.
- Every teaching point is linked to at least one concept check.
- Every check has four distinct options, one correct answer and three mapped distractor explanations.

Objective coverage:

1. Main soil components and interactions between living and non-living components.
2. Comparison of sandy, clayey and loamy soils by particle size, water retention, drainage and plant-growth suitability.
3. Texture, porosity, permeability, infiltration and capillarity, including air and water movement.
4. Soil profiles/horizons and humus formation and importance.
5. Soil properties and organisms in plant growth, fertility and ecosystem function.
6. Soil degradation and conservation methods.

Important distinctions taught include:

- Texture (particle-size proportions) versus structure (particle aggregation).
- Porosity (pore-volume proportion) versus permeability (ease of fluid movement through connected pores).
- Infiltration versus percolation, drainage and capillarity.
- Humus versus fresh litter and mineral fertiliser.
- Erosion (particle detachment and transport) versus leaching (downward movement of dissolved substances).
- Nitrogen fixation versus nitrification and denitrification.
- Total water retained versus plant-available water.

## 4. Learning activities and stage separation

### Virtual Lab

The canonical native interactive is `SoilWaterMovementLab()`:

- Compares sand, loam and clay using a clearly labelled illustrative practice dataset.
- Uses equal sample mass, applied water, container, packing and drainage time as controlled conditions.
- Calculates retained water and retention percentage.
- Distinguishes apparent retention from plant-available water.
- Requires students to consider repeats, means, graphing and evaluation for a WAEC-style record.

The separate five-minute coefficient simulation (`soilWaterModel` / `SoilInfiltrationVirtualLab`) was removed because it duplicated the more complete soil-water lab. The remaining soil-water lab is kept in the Virtual Lab workspace and is not repeated in the Examples stage.

### Guided investigation

The `bio-soil` profile in `GuidedInvestigationActivity.kt` asks students to investigate soil water retention using equal soil masses, funnels, filter material, measuring cylinders and a fixed water volume. It identifies the independent variable, dependent variable and controlled conditions, and requires drainage and retained-water measurements.

### External Lab

`ScienceMediaCatalog.kt` includes The Lab Games “Soil science virtual lab”, covering settling jars, soil columns, soil testing and erosion trays.

Rights instruction: link to the original activity only. The site’s artwork, text and simulations remain copyrighted; do not copy, embed, download, rehost or redistribute without permission. An offline MeritPrep alternative is available.

### Applied Project

`SoilConservationFieldProject()` is routed in the actual `LessonStage.PROJECT` branch.

The project now includes:

- A focused field question and safe site-selection instructions.
- A 1 m × 1 m quadrat divided into 25 equal cells.
- A consistent vegetation-cover counting rule.
- Three comparable sampling points and repeat observations.
- A raw-data record with units and site descriptors.
- Vegetation-cover calculation: `(vegetated cells ÷ 25) × 100`.
- A worked example: 18 qualifying cells gives 72% estimated vegetation cover.
- A distinction between erosion and leaching.
- Conservation measures matched to the observed risk.
- Limitations, follow-up monitoring and field safety.

The project rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Aim, site description and focused question | 2 |
| Fair method, sampling, controls and repeats | 4 |
| Raw observations, units, sketch and table | 4 |
| Correct cover calculations and results | 3 |
| Evidence-based diagnosis | 4 |
| Justified conservation measure | 4 |
| Conclusion, limitations and follow-up | 3 |
| Permission, safety and responsible handling | 2 |
| **Total** | **26** |

Three topic-specific verification checks assess percentage cover, the distinction between leaching and erosion, and consistent repeat sampling. The project stage still uses the learner’s local project-notes workspace; the rubric is provided for assessment, not represented as automatic teacher grading.

## 5. Regression and verification

Existing tests include:

- Six-objective and 12-teaching-point mapping.
- 18 unique concept checks and 54 mapped distractor explanations.
- A minimum 70-character specific-feedback audit for every wrong option.
- Required soil concepts: porosity, permeability, capillarity, infiltration, humus, soil profile, Rhizobium, nitrogen fixation, erosion forms, salinisation, leaching, compaction and conservation.
- Soil-water calculation boundaries and invalid measurement rejection.
- Supplemental activity and guided-investigation coverage.

New test:

- `soilConservationProjectHasACompleteTwentySixMarkRubricAndSpecificVerification` checks the 26-mark total and all three project verification questions.

The initial project integration CI run [47728346542](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728346542) failed during Kotlin compilation because of misplaced composable annotations. Those compile errors were corrected in commits `80c7e6a8a0300cc1722c282966417cafd22b16e1` and `715a05e16f69512cda1c3e9b465a1e32887dfc43`.

The corrected code run [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) completed successfully: unit tests, debug APK build and artifact upload all passed. GitHub reports the `MeritPrep-debug-apk` artifact (20,469,859 bytes; not expired). This verifies the CI build and artifact upload, not physical-device installation or usability.

The earlier cross-unit Biology distractor-feedback CI run [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647) also passed all three stages.

## 6. Duplicate-prevention and change-control decisions

- Retained the existing `bio-soil` lesson ID and 18 concept-check IDs.
- Retained the existing canonical `SoilWaterMovementLab` rather than maintaining two overlapping soil-water simulations.
- Removed the unused duplicate soil-water model and its obsolete test.
- Removed the duplicate lab call from the main Virtual Lab stage.
- Prevented the soil supplemental water lab from appearing again in the Examples stage.
- Kept the external Lab Games resource separate from the native lab and respected its link-only rights.
- Retained the existing guided investigation and applied project routes.
- Added project-specific assessment without creating a second soil lesson or new activity ID.

Relevant commits:

- Field-project rubric and method: `8d05587268aa1a4ce3171d893418da29800b7bb2`.
- Project-specific verification checks: `9b9d10d4b28084d4a2a8fe8d784fe0db193e21e1`.
- Project rubric regression test: `74f2705894609f69c9f6b1dedf1d59a7a58fd6c1`.
- Composable annotation correction: `80c7e6a8a0300cc1722c282966417cafd22b16e1`, `715a05e16f69512cda1c3e9b465a1e32887dfc43`.
- Duplicate soil simulation removal and stage correction: `2ea6f5ecdfbd5b0a3bcead4d8953223a15d7943b`, `053f3be3827f930d58ef35029e7d231bfcc56f8e`.
- Obsolete model-test removal: `4db1aa8ed4721a1cb6f749e6be731074561c70b7`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson has substantial JAMB-aligned teaching and activity coverage, but is not fully verified or approved for release.

Remaining gates:

1. Verify CI run 47728552100 on the latest branch head, including unit tests, APK build and artifact upload.
2. Review the lesson against every current JAMB C6 statement and record any remaining assessment gaps.
3. Obtain and verify the current WAEC-issued Biology syllabus before upgrading WAEC mapping status.
4. Obtain independent Biology subject-specialist review of the lesson and field project.
5. Confirm actual field-project usability and practical safety in a school setting.
6. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
