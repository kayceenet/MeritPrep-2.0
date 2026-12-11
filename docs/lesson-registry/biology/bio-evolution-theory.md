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

`EvolutionSelectionProject()` is routed from the Project stage. Learners define a population and inherited variation, state a selection pressure, enter initial and later frequencies, provide evidence and record a limitation or alternative explanation.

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

## 4A. JAMB E1 statement-to-teaching and assessment matrix

JAMB E1 has two official objective statements, represented by the repository traceability keys below. The six teaching objectives are instructional subdivisions; they must not be mistaken for six separate JAMB-published objectives.

| JAMB objective | Lesson teaching objectives | Teaching points | Mapped concept checks | Quiz-bank direct items |
|---|---|---|---|---|
| `jamb-bio-e1-o1` — relate organic evolution to the accumulation of adaptive changes and resulting diversity over long periods | 1. Explain organic evolution as inherited population change; 5. interpret natural-selection examples and distinguish adaptation from acclimatisation/artificial selection | Meaning and scope; variation, inheritance and adaptation; natural selection in observable populations; natural/artificial/sexual selection and acclimatisation | `bio-evolution-theory-01`–`-04`; `-17`–`-20` | `bio-evo-t-001`, `bio-evo-t-010` |
| `jamb-bio-e1-o2` — examine Lamarck's and Darwin's contributions to evolutionary theory | 2. Describe Lamarck's historical theory; 3. explain Darwin's contribution and natural selection; 6. compare the theories and evaluate common claims | Use/disuse and acquired characteristics; why ordinary acquired changes are not generally inherited; Darwin's observations and selection; differential reproduction; theory comparison and misconceptions | `bio-evolution-theory-05`–`-08`; `-09`–`-12`; `-21`–`-24` | `bio-evo-t-002`, `bio-evo-t-003` |
| Supporting depth, not a separately counted E1 objective | 4. Describe modern biological explanations of variation and population change | Mutation and recombination; gene flow; genetic drift; modern synthesis | `bio-evolution-theory-13`–`-16` | Six broader bank items remain supporting depth and are not presented as direct E1 coverage. |

**Concept-stage evidence:** six teaching objectives, twelve teaching points, twenty-four uniquely identified checks (four per objective), and seventy-two option-specific distractor explanations. Each teaching point has substantive teaching text, an applied example and an examination-focus note. The new regression test `evolutionTheoryObjectivesRetainExplicitStatementToCheckTraceability` locks the 24 stable check IDs to their teaching-objective groups and verifies that both teaching points in each objective have mapped checks.

**Six-stage evidence:** Concepts are covered by the objective/point/check structure above; Examples are embedded in each teaching point; Context uses the antibiotic-resistance population scenario; Virtual Lab routes to `NaturalSelectionInquiryActivity()`; Project routes to `EvolutionSelectionProject()` with a 26-mark rubric and three topic-specific reasoning checks; Quiz retains ten original items, with four mapped directly to the two E1 statements and six clearly treated as supporting modern-mechanism depth. These are implementation and test-coverage claims, not independent academic approval or proof of complete syllabus mastery.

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


## 8. Six-stage audit update — 9 December 2026

### Context — antibiotic resistance

The Applications/Context stage now resolves `TopicScenarioActivity("bio-evolution-theory")` instead of falling back to the generic reflection prompt. A bacterial population contains inherited variation before antibiotic exposure. Learners select the explanation for the rise of a resistant variant; feedback distinguishes selection of heritable variants from the false claim that bacteria mutate because they need to. The explanation identifies differential survival and reproduction and population-level frequency change over generations. Regression test: `evolutionTheoryContextExplainsAntibioticResistanceThroughNaturalSelection`.

### Quiz and JAMB objective traceability

The topic has ten original practice-bank items. Four are mapped directly to the two official JAMB E1 objective statements using internal traceability IDs:

| JAMB objective ID | Official objective, paraphrased | Direct items |
|---|---|---|
| `jamb-bio-e1-o1` | Relate organic evolution to accumulated adaptive change and resulting diversity over long periods. | `bio-evo-t-001`, `bio-evo-t-010` |
| `jamb-bio-e1-o2` | Examine Lamarck's and Darwin's contributions to evolutionary theory. | `bio-evo-t-002`, `bio-evo-t-003` |

The remaining six bank items (`bio-evo-t-004`–`-009`) assess modern population-genetic mechanisms and speciation as supporting depth; they are not falsely counted as direct E1 requirements. The 24 concept checks continue to assess all six teaching objectives and all twelve teaching points. The Quiz stage displays the four directly mapped E1 items in its objective-practice panel while retaining the full topic bank for broader practice.

### Six-stage evidence status

- **Concepts:** 6 objective sections, 12 teaching points, 24 mapped checks and 72 option-specific distractor explanations.
- **Examples:** each teaching point has a worked or applied example and an examination-focus note.
- **Context:** the new antibiotic-resistance case is topic-specific and regression-tested.
- **Virtual Lab:** `NaturalSelectionInquiryActivity()` is routed through the interactive Biology lab workspace.
- **Project:** `EvolutionSelectionProject()` uses the 26-mark rubric and three topic-specific reasoning checks; the registry's previous mistaken reference to `EvolutionEvidenceProject()` is corrected.
- **Quiz:** ten original items, four directly mapped to E1 objectives, plus the 24 concept checks.

The lesson remains IN DEVELOPMENT pending current-head CI, independent Biology review, WAEC primary-source verification for separately labelled extensions, and physical-device acceptance.

### Local lesson objectives mapped to official JAMB E1 statements

| Local objective | Official mapping | Treatment |
|---|---|---|
| 1. Organic evolution as inherited population change | `jamb-bio-e1-o1` | Direct coverage of accumulated inherited change, diversity and population-level evolution. |
| 2. Lamarck's historical theory | `jamb-bio-e1-o2` | Direct coverage of use/disuse and inheritance of acquired characteristics, with modern scientific qualification. |
| 3. Darwin and natural selection | `jamb-bio-e1-o2` | Direct coverage of Darwin's contribution and selection. |
| 4. Modern biological processes that change populations | Supporting depth; the mutation/genetic-evidence aspect is cross-referenced to E2 `jamb-bio-e2-o4`. | Mutation, recombination, gene flow and drift are taught for depth; they are not mislabelled as a separate E1 official objective. |
| 5. Natural-selection examples; adaptation versus acclimatisation/artificial selection | `jamb-bio-e1-o1` and `jamb-bio-e1-o2` | Applied interpretation of organic evolution and Darwinian selection. |
| 6. Compare Lamarckian and Darwinian explanations | `jamb-bio-e1-o2` | Direct comparison of the two named historical contributions. |

Concept checks are attached to their local objective and teaching-point IDs in the source. The four directly mapped bank questions provide separate JAMB objective-practice evidence; the other six topic-bank questions remain supporting depth.
