# Biology lesson audit — Humans, Health and the Environment

**Lesson ID:** `bio-environment`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical lesson source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyEnvironmentContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-environment` in `BiologyCourse.kt`.
- Canonical deep teaching content: `JambBiologyEnvironmentContent.kt`, dispatched by `JambBiologyDeepContent.forTopic("bio-environment")`.
- Lesson stage routing: `LearningCatalog.kt`.
- Native transmission-chain virtual lab: `HumanHealthTransmissionVirtualLab()` in `HumanEnvironmentLearningActivities.kt`.
- Native interactive environmental exploration: `PollutionExplorer()` in `BiologySupplementalActivities.kt`.
- Guided investigation: `GuidedInvestigationActivity.kt`, `bio-environment` profile.
- Applied project: `CommunityEnvironmentalHealthProject()` in `HumanEnvironmentLearningActivities.kt`, routed in the Project stage.
- External resource metadata: `ScienceMediaCatalog.kt`.
- Project verification questions: `environmentHealthProjectVerificationQuestions()` in `LearningCatalog.kt`.
- Tests: `LearningCatalogTest.kt`, `JambBiologyDeepContentTest.kt`, `BiologySupplementalActivityCoverageTest.kt`.

## 2. Syllabus mapping

### JAMB Biology — C7 Humans and Environment

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf). The current crosswalk maps C7 to this lesson.

The eight objectives address:

1. Communicable and non-communicable diseases and determinants of health.
2. Pathogen groups and routes of infectious disease transmission.
3. Hosts, reservoirs, vectors, malaria and other endemic-disease transmission and symptom interpretation.
4. Prevention through sanitation, hygiene, vaccination and responsible medicine use.
5. Air, water, land, noise, thermal and radioactive pollution, effects and control methods.
6. Conservation, sustainable practices, biodiversity and human health.
7. Drug abuse, addiction, health effects and prevention.
8. Roles of national and international health agencies.

Specific C7 evidence now includes the named disease groups and examples in the JAMB syllabus: malaria, meningitis, dracunculiasis, schistosomiasis, onchocerciasis, typhoid fever, cholera, poliomyelitis, tuberculosis and sexually transmitted infections including gonorrhoea, syphilis and HIV/AIDS. The teaching distinguishes vector-borne, water-borne, faecal–oral, respiratory and sexual/blood/perinatal transmission and matches prevention to the route. It also covers inoculation/vaccination, drug abuse and addiction, air/water/soil pollution and control, sanitation and sewage, health-agency roles, conservation of renewable and non-renewable resources, desertification prevention, conservation organisations and named Nigerian parks/reserves with locations.

### WAEC Nigeria

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

Relevant provisional scope includes microorganisms, disease and public health, food hygiene, pollution, conservation of natural resources and Nigerian national content. The crosswalk remains provisional pending direct verification of a current WAEC-issued Biology syllabus PDF.

## 3. Teaching and concept-check inventory

Current canonical content:

- 8 objective-level sections.
- 18 teaching points.
- 34 concept checks.
- 102 mapped incorrect-option explanations.
- Each teaching point has an associated check.
- Existing check IDs are preserved; the lesson includes later additions `bio-environment-19`, `bio-environment-20`, `bio-environment-21` and the new symptom-interpretation check `bio-environment-22`.

Key distinctions include:

- Communicable versus non-communicable disease.
- Pathogen versus vector, host and reservoir.
- Definitive versus intermediate host.
- Faecal–oral, respiratory, contact, blood-borne, vertical and vector-borne transmission.
- Bacterial, viral, protozoan, fungal and helminth infections and appropriate treatment classes.
- Vaccination and immune memory; antibiotic use and antimicrobial resistance.
- Primary versus secondary sewage treatment.
- Pollution sources, exposure routes and biological effects.
- Bioaccumulation versus biomagnification.
- In-situ versus ex-situ conservation; national parks versus game reserves.

The content now explicitly compares common malaria symptoms (fever, chills and headache), cholera symptoms (profuse watery diarrhoea and dehydration) and pulmonary tuberculosis symptoms (persistent cough, weight loss, fever and night sweats). It warns that these patterns are not diagnostic and require appropriate clinical assessment/testing. Environmental observations do not prove that a particular disease is present.

## 4. Activities and assessment

### Native virtual lab

`HumanHealthTransmissionVirtualLab()` is routed from the lesson's Virtual Lab stage. It lets learners select faecal–oral, respiratory or vector-borne transmission and test whether a proposed intervention interrupts the selected route.

The model is qualitative, not a numerical prediction of infection risk. It explains why safe water/handwashing, respiratory hygiene and mosquito control are not interchangeable interventions.

### Supplemental interactive and guided investigation

- `PollutionExplorer()` traces cause-and-effect pathways for selected pollution sources.
- The existing `bio-environment` guided-investigation profile models an environmental gradient and organism distribution using transects and quadrats. This is an ecology investigation, not a direct human-health hazard investigation; it must not be presented as evidence for disease transmission or public-health risk. The community project above is the dedicated C7 field task.
- WAEC Nigeria supplemental activities are routed through the lesson lab workspace.

### External labs

`ScienceMediaCatalog.kt` currently maps:

- HHMI BioInteractive “BiomeViewer: environmental patterns and biodiversity”.
- The Lab Games “Water quality and ecosystem health lab”.

The external-resource metadata preserves source attribution and rights restrictions. For The Lab Games, link to the original activity only; do not copy, embed, download, rehost or redistribute its copyrighted simulations, artwork or text without permission. For HHMI, follow the resource-specific terms and attribution instructions.

### Applied project

`CommunityEnvironmentalHealthProject()` is routed in `LessonStage.PROJECT`.

The project now requires:

- A focused environmental-health question and approved safe site.
- Observation of a real, visible hazard without handling hazardous material.
- A plausible source → exposure pathway → exposed organism/population explanation.
- Dated baseline evidence such as counts, safe measurements, sketches or permitted photographs.
- An intervention matched to the hazard and exposure route.
- A measurable follow-up indicator and review date.
- A report with evidence, limitations and responsible persons.
- Explicit privacy and safety safeguards: no personal diagnoses, identifiable health data, sewage handling or unsafe sampling.

The existing project rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Aim, site description and focused question | 2 |
| Permission, safe observation method and dated site record | 3 |
| Hazard identification and justified likely exposure route | 4 |
| Raw observations, counts or measurements with units | 4 |
| Scientific interpretation of health and ecological effects | 4 |
| Intervention matched to the hazard and responsible persons | 4 |
| Measurable baseline/follow-up indicator and review date | 3 |
| Conclusion, limitations, ethics and safety | 2 |
| **Total** | **26** |

The existing three project-specific verification questions assess vector-control response, ethical evidence collection and a repeatable follow-up indicator; this extension preserves that canonical set. They are separate from the lesson's 34 concept checks.

## 5. Regression and verification

Existing tests verify:

- Six objectives, 12 teaching points and 22 unique checks.
- Every teaching point has mapped concept-check coverage.
- Four distinct options, a valid answer and complete distractor mappings.
- Required syllabus terms including endemic disease, malaria vectors, onchocerciasis, schistosomiasis, sewage treatment, pollution, national parks, Yankari, Okomu, in-situ/ex-situ conservation and sustainability.
- Cross-unit wrong-option feedback length and specificity.

New test:

- `environmentalHealthProjectHasACompleteRubricAndSpecificVerification` verifies the displayed 26-mark rubric and all three project-specific questions.
- `malariaSymptomsAreTaughtAsSuggestiveButNotDiagnostic` checks the disease-symptom teaching and `bio-environment-22`.
- `environmentUnitMapsAllEightObjectivesAndThirtyFourChecksToTeachingPoints` checks objective, point and concept-check totals; unique IDs; valid answer/options; complete distractor mappings; minimum feedback length; and point-to-check coverage.

The prior cross-unit Biology feedback audit passed in [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647). The Soil Ecology code batch passed in [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100), including unit tests, debug APK build and artifact upload. The first environmental-health project run [47729142415](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729142415) failed Kotlin compilation because a composable annotation was attached to a non-composable helper after inserting the new verification function. The annotation placement was corrected in commit `8ca7056c24dc0601ca46a7c69f339707cfd0c7da`; rerun [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed unit tests, debug APK build and artifact upload. The exact-count regression test was expanded to eight objectives, 18 teaching points and 34 checks in `fad848b0c32ee6c6f3d8ae6c0d486b9aa3d347dd`; the C7 content and mapping expansion is in `58ee81d631210453e29a079760779755eaafadfc`, `ee236e34289c349b1d578b0dd681594cb895bad0` and `f9ff240cf6f5c3cd8caf5d5ec857f8b7e4d423f1`. Verify the latest CI run before treating the expanded assertions as passing.

## 6. Change-control and duplicate prevention

- Retained the existing `bio-environment` lesson ID and all 21 pre-existing concept-check IDs.
- Added one check only: `bio-environment-22`, assessing malaria symptom interpretation without treating symptoms as a diagnosis.
- Reused the existing `environmentHealthProjectVerificationQuestions()` function and existing Project-stage route; no second verification helper or project route remains.
- Added the 26-mark rubric display to the existing community project workspace rather than creating another project.
- Preserved the existing transmission-chain lab, pollution explorer and guided-investigation routes.

Relevant commits: symptom teaching/check `6459331739c2b4ab23021886d54e710923f27ded`; rubric display `c282ba5cbb96d13fa7af66d675e6bc07f3183e63`; symptom regression test `2c7a632aea69aa44d7f861136a2ca636c06acfe0`; project test de-duplication `098c86313e989846803431d643f216c4e502bee9`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson has substantial JAMB-aligned teaching and activity coverage, but is not independently verified or release-approved.

Remaining gates:

1. Complete a statement-by-statement C7 evidence matrix, including a separate assessment item for each named disease, pollution-control method, health agency and conservation body; confirm every statement is taught and assessed.
2. Verify the current WAEC-issued Biology syllabus PDF and update the provisional crosswalk only from primary-source evidence.
3. Review the new project method and 26-mark rubric with a Biology/public-health educator.
4. Verify external resource availability and rights metadata before release.
5. Complete phone/tablet, offline and physical-device testing.

Do not mark this lesson VERIFIED or MASTERY-READY until these gates have evidence.
