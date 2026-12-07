# Biology lesson audit — Theories and Mechanisms of Evolution

**Lesson ID:** `bio-evolution-theory`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyEvolutionTheoryContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-evolution-theory`, “Theories and mechanisms of evolution”, in `LearningCatalog.kt`.
- Canonical deep content: `JambBiologyEvolutionTheoryContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-evolution-theory")`.
- Virtual Lab stage: `NaturalSelectionCard()`.
- Applied Project stage: `EvolutionSelectionProject()` in `EvolutionLearningActivity.kt`. Despite the legacy function name, this project investigates changes in inherited trait frequency under selection pressure; it is not the separate evolutionary-evidence matrix project.
- Project rubric: `evolutionSelectionProjectRubric`.
- Project reasoning checks: `evolutionTheoryProjectVerificationQuestions()` in `LearningCatalog.kt`.
- Tests: `JambBiologyDeepContentTest.kt`, `EvolutionLearningActivityTest.kt` and `LearningCatalogTest.kt`.

The stable lesson ID and all 24 concept-check IDs are preserved. The selection investigation is extended in place; the separate evidence-of-evolution lesson remains a distinct unit.

## 2. Syllabus mapping

### JAMB Biology — E1 Theories of Evolution

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf).

The official E1 headings include Lamarck's theory, Darwin's theory and the syllabus phrase “organic theory”. The official objective defines organic evolution as the accumulation of adaptive changes over a long period, producing diversity in forms, structures and functions.

| JAMB E1 requirement | Lesson evidence |
|---|---|
| Meaning of organic evolution | Inherited population change across generations; change in allele/trait frequencies |
| Lamarck's theory | Historical use/disuse and inheritance-of-acquired-characteristics proposal; limitations in modern genetics |
| Darwin's theory | Heritable variation, overproduction, struggle for existence, differential survival/reproduction and selection |
| Modern explanation | Mutation, recombination, meiosis, gene flow, genetic drift and selection |
| Natural selection examples | Antibiotic resistance, pesticide resistance and changing trait frequencies |
| Misconceptions | Need-based evolution, individuals evolving genetically during their lifetime, progress/perfection and all mutations being beneficial |

The syllabus wording “organic theory” is explained cautiously using the stated objective; it is not turned into an invented independent mechanism. Modern population-genetic explanations are clearly identified as the modern synthesis, not attributed to Lamarck or Darwin in their original historical formulations.

## 3. Teaching and concept-check inventory

Current canonical content:

- 6 objective-level sections.
- 12 teaching points.
- 24 concept checks.
- 72 mapped incorrect-option explanations.
- Four checks per objective; all checks have four distinct options and three mapped distractor explanations.

| Objective | Check IDs |
|---|---|
| Define organic evolution and adaptation | `bio-evolution-theory-01` to `-04` |
| Explain Lamarck's historical theory | `bio-evolution-theory-05` to `-08` |
| Explain Darwin and natural selection | `bio-evolution-theory-09` to `-12` |
| Explain modern population-genetic mechanisms | `bio-evolution-theory-13` to `-16` |
| Interpret examples and distinguish natural/artificial selection and acclimatisation | `bio-evolution-theory-17` to `-20` |
| Compare historical theories and evaluate evolutionary claims | `bio-evolution-theory-21` to `-24` |

Important distinctions include inherited variation versus acquired modification, Lamarck's historical proposal versus modern genetics, natural versus artificial selection, adaptation versus acclimatisation, mutation versus recombination, selection versus genetic drift, and allele-frequency change versus individual lifetime change.

## 4. Learning activities and project assessment

### Virtual Lab — natural selection

`NaturalSelectionCard()` is routed from the Virtual Lab stage. It uses a population/selection example to demonstrate that selection acts on inherited variation and changes the frequency of variants across generations. It must not imply that organisms develop mutations because they need them.

### Applied project — investigate trait-frequency change

`EvolutionEvidenceProject()` is routed from the Project stage. Learners define a population and inherited variation, state a selection pressure, enter initial and later frequencies, provide evidence and record a limitation or alternative explanation.

The numerical review validates frequencies from 0–100 and reports the direction and percentage-point change. It explicitly does not prove that natural selection caused the change or validate a hypothetical dataset. The learner must distinguish real observations from labelled hypothetical data and consider drift, gene flow and other explanations.

The displayed rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Population, inherited trait and focused research question | 2 |
| Source of heritable variation and genotype/phenotype explanation | 3 |
| Selection pressure and mechanism affecting reproductive success | 4 |
| Initial/later frequency data, units and time interval | 4 |
| Interpretation of frequency change across generations | 4 |
| Consideration of drift, gene flow, mutation and environmental alternatives | 4 |
| Limitations, evidence-based conclusion and improvements | 3 |
| Accurate use of real or clearly labelled hypothetical data | 2 |
| **Total** | **26** |

Three project-verification questions assess natural selection, antibiotic resistance and the distinction between genetic drift and selection.

## 5. Regression and verification

Existing content tests verify the six E1 objectives, 12 teaching points, 24 unique checks and point-to-check mapping. The distractor-feedback test checks all 72 wrong-option explanations for specificity and minimum length.

Project tests verify:
- Frequency input validation and direction of change.
- Rejection of incomplete explanations, non-finite values and percentages outside 0–100.
- The 26-mark project rubric.
- Three topic-specific project-verification questions.

Relevant test names:

- `evolutionTheoryCoversCoreSyllabusObjectivesAndEveryTeachingPointHasConceptChecks`
- `evolutionTheoryDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology`
- `projectAcceptsACompleteEvidenceBasedDataset`
- `projectRejectsMissingExplanationsAndInvalidFrequencies`
- `equalFrequenciesAreReportedWithoutInventingAChange`
- `selectionProjectRubricTotalsTwentySixMarks`

The new project rubric and verification checks require current-head CI before they can be considered verified. No APK or physical-device result is claimed for this batch.

## 6. Change-control and duplicate prevention

- Retained `bio-evolution-theory` and all 24 concept-check IDs.
- Extended the existing natural-selection Virtual Lab and trait-frequency Project routes.
- Kept the E1 theory project separate from the E2 evolutionary-evidence synthesis project.
- Added a 26-mark rubric and a single topic-specific project-verification function.
- Did not create a duplicate lesson or new concept-check bank.

Relevant commits:

- Natural-selection project rubric: `20ee4a02e528c34ba2b146bd6cd70c650a73c407`.
- Topic-specific project checks: `6e10c080480a6d0c0073e5e14b60b5e3a8de6d53`.
- Rubric test: `2a08a7a662ef64a97d0d9c4923ed38ec854e85f7`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.**

1. Verify CI on the latest branch head, including unit tests, debug APK build and artifact upload.
2. Complete the E1 statement-to-teaching/check matrix and verify exact official syllabus wording.
3. Obtain independent Biology review of Lamarck, Darwin, natural selection, modern synthesis and examples.
4. Validate the project with real or clearly labelled simulated datasets and ensure no causal overclaim.
5. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.
