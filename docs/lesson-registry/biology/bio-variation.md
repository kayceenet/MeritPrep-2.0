# Biology lesson audit — Variation in Populations

**Lesson ID:** `bio-variation`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 8 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyVariationContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-variation`, “Variation in populations”, in `LearningCatalog.kt`.
- Canonical deep lesson content: `JambBiologyVariationContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-variation")`.
- Virtual Lab stage: `VariationFrequencyVirtualLab()` in `VariationLearningActivities.kt`.
- Applied Project stage: `VariationPopulationProject()` in `VariationLearningActivities.kt`.
- Project rubric: `variationPopulationProjectRubric` in `VariationLearningActivities.kt`.
- Project reasoning checks: `variationPopulationProjectVerificationQuestions()` in `LearningCatalog.kt`, dispatched by `TopicMasteryProjectVerification`.
- Calculation and frequency-distribution tests: `VariationLearningActivitiesTest.kt`.
- Teaching and check tests: `JambBiologyDeepContentTest.kt`.
- Project verification tests: `LearningCatalogTest.kt`.

The stable lesson ID and all 20 pre-existing concept-check IDs are retained; six new checks extend the same six objective sections without changing the lesson route. The frequency-distribution activity and project assessment extend existing lesson routes; no second Variation lesson is created.

## 2. Syllabus mapping

### JAMB Biology — D1 Variation in Populations

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf). The current crosswalk maps D1 to this lesson.

| JAMB D1 requirement | Lesson evidence |
|---|---|
| Meaning and importance of variation | Variation within a species/population and its role in natural selection, medicine, agriculture and identification |
| Continuous and discontinuous variation | Human height/body mass and other measurable ranges; ABO groups and distinct categories |
| Morphological variation | Height, body mass, leaf shape, seed size, flower colour, pigmentation, fingerprints and other structural traits |
| Physiological variation | Blood groups, enzyme activity, metabolic response and PTC taste perception |
| Causes of variation | Mutation, crossing over, independent assortment, random fertilisation, environmental influences and gene–environment interaction |
| Frequency distributions | Sampling, class intervals, frequency tables, histograms and distribution shape |
| Statistical summaries | Mean, median, mode and range, with units and worked calculations |
| Blood-group applications | ABO antigens/genotypes, codominance, Rh status, transfusion compatibility and pregnancy relevance |
| Identification and practical applications | Fingerprint patterns, PTC tasting, blood-group evidence and limits of paternity inference |

The lesson contains six objective sections, with two teaching points per objective.

### WAEC Nigeria

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The provisional WAEC map includes “Variation in Population” and “Application of Variations”, including morphological/physiological variation, fingerprints, tongue rolling, PTC tasting, ABO blood groups, crime detection, transfusion and paternity. The current virtual activity and project support the measurement and frequency-distribution skills needed to interpret variation data.

**Source limitation:** The WAEC crosswalk remains provisional because a current WAEC-issued Biology syllabus PDF has not been directly verified. Do not mark WAEC coverage VERIFIED from a third-party reproduction.

## 3. Teaching and concept-check inventory

Current canonical content:

- 6 objective-level sections.
- 12 teaching points.
- 26 concept checks.
- 78 mapped incorrect-option explanations.
- Every teaching point has at least one associated check.
- Four distinct answer options, one correct answer and three mapped distractor explanations per check.

Objective/check map:

| Objective | Teaching points | Check IDs |
|---|---|---|
| Explain variation and distinguish continuous/discontinuous variation | Meaning and biological importance; continuous and discontinuous variation | `bio-variation-01` to `-03` |
| Distinguish morphological and physiological variation | Morphological form/structure; physiological function/internal processes | `bio-variation-04` to `-06`, `-21` and `-22` |
| Explain genetic, environmental and interacting causes | Mutation, meiosis and fertilisation; environmental and gene–environment effects | `bio-variation-07` to `-09`, `-26` |
| Interpret frequency distributions and statistical summaries | Collecting/tabulating/summarising; frequency tables, histograms and distribution shape | `bio-variation-10` to `-12`, `-19`, `-20` |
| Explain human blood-group variation and medical relevance | ABO antigens, antibodies and inheritance; Rh factor and transfusion compatibility | `bio-variation-13` to `-15`, `-23` |
| Relate variation to identification and applications | Fingerprints, PTC tasting and identification; blood groups, paternity and population inference | `bio-variation-16` to `-18`, `-24` and `-25` |

Important scientific distinctions include:

- Continuous measurement versus a categorical trait.
- Morphological structure versus physiological function.
- Mutation creating a new allele versus meiosis/recombination reshuffling existing alleles.
- Genetic influence versus environmental influence and gene–environment interaction.
- Mean, median, mode and range.
- Histogram for continuous grouped measurements versus bar chart for separate categories.
- ABO codominance and recessive `i` allele.
- ABO compatibility versus Rh compatibility.
- Blood groups may exclude some impossible parentage combinations but cannot prove paternity.
- PTC tasting is a limited physiological example, not an intelligence, ancestry or diagnostic test.


### D1 teaching-to-assessment traceability audit

| D1 requirement | Teaching points | Direct assessment |
|---|---|---|
| Meaning and importance; continuous/discontinuous variation | Meaning and biological importance; continuous and discontinuous variation | `bio-variation-01`–`-03` |
| Morphological and physiological examples | Morphological form/structure; physiological function/internal processes | `bio-variation-04`–`-06`, `-21`, `-22` |
| Genetic, environmental and interacting causes | Mutation/meiosis/fertilisation; environmental and gene–environment effects | `bio-variation-07`–`-09` |
| Frequency distributions and graph selection | Collecting/tabulating; frequency tables, histograms and distribution shape | `bio-variation-03`, `-12`; the virtual lab plots pupil height and weight samples |
| Mean, median, mode and range calculations | Collecting, tabulating and summarising measurements | `bio-variation-10`, `-11`, `-19`, `-20` |
| Measure same-age pupil heights and weights; plot frequency distributions | Morphological measurement and statistical summary points; Virtual Lab synthetic height/weight datasets and editable anonymised values | `bio-variation-03` plus interactive lab task |
| Observe and record plant/animal colour patterns | Morphological form/structure point; structured specimen/part/colour/context record | `bio-variation-21` |
| Apply fingerprint classification to identity detection | Fingerprint ridge-flow explanation and schematic Loop/Whorl/Arch/Compound activity | `bio-variation-16`, `-24` |
| Categorise physiological variation, including tongue rolling | Physiological variation point, PTC and ABO examples | `bio-variation-05`, `-18`, `-22` |
| Apply discontinuous variation to transfusion, paternity and crime detection | ABO/Rh compatibility; limits of blood-group inference and categorical crime-scene evidence | `bio-variation-17`, `-23`, `-25` |
| ABO/Rh variation and medical relevance | ABO antigens/antibodies/inheritance; Rhesus factor and transfusion compatibility | `bio-variation-13`–`-15`, `-23` |
| Fingerprints, PTC, identification and paternity limitations | Fingerprints/PTC; blood groups, paternity and population inference | `bio-variation-16`–`-18`, `-24`, `-25` |

The 20 pre-existing check IDs remain unchanged. Checks `bio-variation-19` and `-20` directly assess mode and median. Checks `-21` to `-25` assess colour-pattern recording, tongue-rolling classification, transfusion compatibility, applied fingerprint classification and the limits of categorical evidence in crime detection. Check `-26` assesses common-garden investigation of habitat and genetic-constitution effects. Each check has four options and three option-specific distractor explanations. This table records source-level traceability, not independent academic approval.

## 4. Learning activities and project assessment

### Virtual Lab — frequency distribution and measurement

`VariationFrequencyVirtualLab()` is routed from the lesson's Virtual Lab stage.

The activity now supports:

- Mean, median, mode (including tied modes and no repeated value), range, minimum and maximum.
- A comma-separated sample of leaf lengths in millimetres.
- Synthetic same-age pupil height (cm) and weight (kg) datasets, with support for approved anonymised classroom values.
- Synthetic same-age pupil height (cm) and weight (kg) datasets, with support for approved anonymised classroom values.
- User-selected positive finite class width.
- Sample size, mean, median, minimum, maximum and range.
- Frequency classes with lower-inclusive boundaries and a final upper-inclusive boundary.
- A frequency table and a true histogram-style display with adjacent bars, labelled measurement intervals and frequency heights.
- Validation of empty, negative, non-finite and excessively wide distributions; the activity limits the generated distribution to 50 classes.

The default samples are illustrative synthetic datasets, not claims about a real population or health targets. Human measurement guidance requires school approval and appropriate consent/assent, coded records without identifiers, no public ranking or shaming, and no medical interpretation of height or weight.
- A colour-observation record captures specimen, body part, colour/pattern and habitat/context for plants and animals.
- A schematic fingerprint classification activity distinguishes loops, whorls, arches and the compound extension. It does not collect or store real biometric prints; broad classes alone do not establish identity or guilt.

### Applied project — population variation field investigation

`VariationPopulationProject()` is routed from the Project stage.

Learners investigate a non-sensitive plant characteristic such as leaf length or seed mass. The project asks for:

- Species/sample identity and site/date.
- Sampling method, sample size and units.
- Raw observations and a frequency table or summary statistics.
- Interpretation of possible genetic and environmental causes.
- Aim, hypothesis, defined variable, graph/calculation, conclusion and limitations.

Safety controls require permission and non-destructive sampling. Students must not collect identifiable human biological data or claim a genetic cause without evidence that separates genotype from environmental effects.

The displayed project rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Aim, defined characteristic, population and focused question | 2 |
| Sampling frame and representative sampling method | 4 |
| Consistent measurement method, instrument, units and repeats | 4 |
| Raw observations and correctly constructed frequency table | 4 |
| Correct summary statistics and suitable graph | 4 |
| Interpretation of genetic, environmental and interacting causes | 4 |
| Conclusion, limitations and sources of variation | 2 |
| Permission, non-destructive sampling and ethical practice | 2 |
| **Total** | **26** |

Three topic-specific verification checks assess comparable sampling, histogram selection for continuous class intervals, and the danger of attributing a difference to genes when environmental conditions are confounded.

## 5. Regression and verification

Existing teaching tests verify:

- Six objectives, 12 teaching points and 26 unique checks.
- Every teaching point has an associated concept check.
- Required D1 concepts including continuous/discontinuous, morphological/physiological, same-age height/weight measurement, frequency-distribution graphs, plant/animal colour patterns, tongue-rolling, mutation, crossing over, independent assortment, environmental variation, mean/median/mode/range, codominance, Rh, transfusion, fingerprint classification, PTC, crime detection, paternity and DNA.
- All 78 mapped wrong-option explanations are distinct, specific and at least 70 characters long.

Activity tests now cover:

- Odd/even sample summaries, correct median calculations, single/multiple modes and explicit no-mode cases.
- Rejection of empty, negative and non-finite measurements.
- Protection against overflow in large finite means/medians.
- Expected frequency counts for the illustrative sample.
- Mode detection for repeated, tied and all-unique measurements.
- Class-boundary handling.
- Invalid class widths and excessive interval counts.

Project tests verify the 26-mark rubric and all three topic-specific verification questions.

Relevant test names:

- `variationUnitCoversSixObjectivesAndEveryTeachingPointIsChecked`
- `variationDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology`
- `buildsFrequencyDistributionForContinuousMeasurements`
- `frequencyDistributionPlacesBoundaryValuesInTheNextClass`
- `frequencyDistributionRejectsInvalidWidthMeasurementsAndExcessiveClasses`
- `variationPopulationProjectHasAssessedRubricAndSpecificVerification`

The earlier Variation implementation passed unit tests, debug APK build and artifact upload in [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890). The mode/histogram extension passed exact-head CI on `cead0cbd7bf4fa95cfb2794f97a0aa42a5666ba3` (run [48102459536](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48102459536)). Exact-head Android CI [48132556436](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48132556436) passed on `cf2ca6002ae8436c69389e504f00fccfcbf7245a`: unit tests, debug APK build and artifact upload all succeeded. Artifact `MeritPrep-debug-apk`, ID `16200666349`, 20,732,758 bytes; uploaded archive SHA-256 `96c5eae90acdd5a0bb8db99a16770ff1a489c7307710be2e65daecd512fea25c`. No physical-device or independent academic-review result is claimed.

## 6. Change-control and duplicate prevention

- Retained the existing `bio-variation` lesson ID and all 18 concept-check IDs.
- Reused the existing Virtual Lab and Project routes; extended the existing frequency-analysis activity rather than creating another variation lab.
- Added frequency-distribution calculation and visual frequency bars; the current D1 audit extension adds mode/median assessment and a continuous-data histogram display. The lesson now has 26 concept checks, including a direct habitat/genetic-constitution investigation check.
- Added a project rubric and three topic-specific project checks to the existing project route.
- Kept human biological data out of the field investigation and preserved existing safety warnings.
- No duplicate project verification helper or duplicate test remains.

Relevant commits:

- Frequency-distribution lab and project rubric: `67bafbe847cf0a47c8ed9c9c45e39b182d676b2a`.
- Frequency-distribution tests: `e92f49a502a9ae7bbc09af656851c01295ddecbf`.
- Topic-specific project verification: `1a0d07f2fcdd1dbc13ba3498369351bc522ce342`.
- Project rubric/verification test: `21e79b22a37607f598b782be0d4f22e99c359b64`.
- Duplicate test removal: `a8ffd776f761a2f16c35d363e3cfe966a96c9d10`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson has substantive JAMB D1 teaching, assessment and interactive practice, but it is not independently reviewed or release-approved.

Remaining gates:

1. Review every JAMB D1 statement against the primary syllabus and confirm exact assessment evidence.
2. Verify the current WAEC-issued Biology syllabus and update the provisional crosswalk only from primary-source evidence.
3. Obtain independent Biology review of blood-group/transfusion explanations, Rh pregnancy relevance, paternity limitations and PTC safety.
4. Validate the frequency table/histogram and field project with a Biology teacher using real classroom sample data.
5. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
