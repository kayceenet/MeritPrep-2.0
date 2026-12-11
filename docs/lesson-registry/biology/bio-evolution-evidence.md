# Biology lesson audit — Evidence and Trends in Evolution

**Lesson ID:** `bio-evolution-evidence`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 7 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyEvolutionEvidenceContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-evolution-evidence`, “Evidence and trends in evolution”, in `LearningCatalog.kt`.
- Canonical deep content: `JambBiologyEvolutionEvidenceContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-evolution-evidence")`.
- Virtual Lab stage: `EvolutionEvidenceVirtualLab()` in `EvolutionEvidenceLearningActivity.kt`.
- Applied Project stage: `EvolutionEvidenceSynthesisProject()` in `EvolutionEvidenceLearningActivity.kt`.
- Project rubric: `evolutionEvidenceSynthesisProjectRubric`.
- Project reasoning checks: `evolutionEvidenceProjectVerificationQuestions()` in `LearningCatalog.kt`.
- WAEC theory extension: `EvolutionEvidenceWaecTheoryPractice()`, with four structured questions and a 27-mark marking guide.
- Tests: `JambBiologyDeepContentTest.kt`, `EvolutionEvidenceLearningActivityTest.kt` and `LearningCatalogTest.kt`.

The stable lesson ID and all 28 concept-check IDs are preserved. This unit remains distinct from E1 theories/mechanisms and does not duplicate the E1 natural-selection investigation.

## 2. Syllabus mapping

### JAMB Biology — E2 Evidence of Evolution

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf).

| JAMB E2 requirement | Lesson evidence |
|---|---|
| Fossil records | Fossil types, preservation, geological strata, superposition, extinction and transitional forms |
| Comparative anatomy | Homologous, analogous and vestigial structures; divergent and convergent evolution |
| Comparative physiology | Physiological and biochemical similarities, serum/antigen comparisons and functional adaptation |
| Comparative embryology | Early developmental similarities, limits of recapitulation claims and cautious common-ancestry inference |
| Evolutionary trends | Vascular tissues, seeds, flowers and animal structural trends without a linear “primitive-to-advanced” ladder |
| Genetic evidence | DNA/protein sequence comparisons, mutation, recombination, cytological evidence and molecular inference |

## 3. Teaching and concept-check inventory

Current canonical content:

- 6 objective-level sections.
- 12 teaching points.
- 28 concept checks.
- 84 mapped incorrect-option explanations.
- Four checks in most objectives; the physiology and molecular/trend sections contain additional checks for the wider syllabus scope.
- Every teaching point has mapped checks; each check has four distinct options and three mapped distractor explanations.

| Objective | Check IDs |
|---|---|
| Fossil records and geological evidence | `bio-evolution-evidence-01` to `-04` |
| Homologous, analogous and vestigial structures | `bio-evolution-evidence-05` to `-08` |
| Comparative physiology and functional similarities | `bio-evolution-evidence-09` to `-12`, `-25` |
| Comparative embryology | `bio-evolution-evidence-13` to `-16` |
| Genetic and molecular evidence | `bio-evolution-evidence-17` to `-20`, `-26` |
| Plant/animal trends and integrated evidence | `bio-evolution-evidence-21` to `-24`, `-27`, `-28` |

Important distinctions include relative versus absolute dating, fossil evidence versus direct ancestry, homologous versus analogous structures, vestigial versus functionless, embryological similarity versus recapitulation, sequence similarity versus direct descent, mutation versus recombination, convergent versus divergent evolution, and evolutionary trends versus a linear ladder of progress.

## 4. Learning activities and project assessment

### Virtual Lab — fossil-bearing rock sequence

`EvolutionEvidenceVirtualLab()` models two sedimentary layers and the principle of superposition. It accepts positive numerical ages, flags an age-order conflict in an undisturbed sequence and explains why disturbance prevents superposition alone from establishing order. Numerical values are explicitly labelled illustrative; superposition gives relative order, not an exact numerical age.

### Applied project — evolutionary evidence matrix

`EvolutionEvidenceSynthesisProject()` asks learners to enter an observation, inference and limitation for five categories:

1. Fossil and geological evidence.
2. Comparative anatomy.
3. Embryological evidence.
4. Physiological evidence.
5. DNA or protein evidence.

The readiness check validates that all 15 entries are present and specific. It does not automatically grade scientific accuracy or allow a learner to claim that one fossil identifies a direct ancestor.

The displayed rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Specific observations supported by source or dataset | 4 |
| Correct inference linking evidence to evolutionary change | 4 |
| Comparative anatomy and embryology interpretation | 3 |
| Fossil and geological evidence interpretation | 3 |
| DNA/protein comparison and molecular interpretation | 4 |
| Distinction between homologous, analogous and vestigial structures | 3 |
| Limitations and alternative explanations | 3 |
| Evidence-based synthesis without claiming a direct ancestor | 2 |
| **Total** | **26** |

Three project-verification questions assess homologous structures, superposition in undisturbed strata and careful interpretation of DNA sequence similarity.

### WAEC theory practice

The lesson includes four structured theory tasks with marking points and model responses, totalling 27 marks. The tasks cover fossil evidence, comparative anatomy, embryological/molecular evidence and evolutionary trends. They are a WAEC-style extension and remain subject to primary WAEC syllabus verification.

## 4A. JAMB E2 statement-to-teaching and assessment matrix

JAMB E2 contains a general evidence objective and three specific evidence objectives. The six lesson objectives below are instructional subdivisions and must not be mistaken for six separately published JAMB objectives.

| JAMB objective | Internal teaching objectives | Mapped concept checks | Direct Quiz-bank items |
|---|---|---|---|
| General: know evidence in support of organic evolution (`jamb-bio-e2-o1`) | All six internal objectives (fossils; anatomy; physiology; embryology; molecular evidence; evolutionary trends) | All 28 checks: `bio-evolution-evidence-01`–`-28` | All nine mapped items `bio-evo-e-001`–`-005`, `-007`–`-010` |
| Specific: evidence from fossil records, comparative anatomy, physiology and embryology (`jamb-bio-e2-o2`) | Objectives 1–4 | `bio-evolution-evidence-01`–`-16`, plus physiology/integration check `-25` | `bio-evo-e-001`–`-004`, `-007`, `-008` |
| Specific: evolutionary trends in plants and animals (`jamb-bio-e2-o3`) | Objective 6 | `bio-evolution-evidence-21`–`-24`, `-27`, `-28` | `bio-evo-e-009`, `bio-evo-e-010` |
| Specific: modern evolutionary theories, including genetic studies and mutation (`jamb-bio-e2-o4`) | Objective 5 | `bio-evolution-evidence-17`–`-20`, `-26` | `bio-evo-e-005` |

**Concept-stage evidence:** six instructional objectives, twelve teaching points, twenty-eight stable checks and eighty-four option-specific distractor explanations. Check distribution by objective is 4, 4, 5, 4, 5 and 6; the two teaching points in every objective are assessed. A new regression test, `evolutionEvidenceObjectivesRetainExplicitStatementToCheckTraceability`, locks this structure and the stable check-ID set.

**Six-stage evidence:** Concepts use the mapped objective/point/check structure; Examples are embedded in each point; Context uses the island/mainland lizard comparison and combines homologous anatomy with DNA similarity without claiming direct ancestry; Virtual Lab uses the stratigraphy evidence workspace; Project uses the 26-mark five-category evidence matrix; Quiz retains ten original questions, nine mapped to E2 statements and the biogeography item as supporting enrichment. Four original WAEC-style written theory tasks total 27 marks and remain separately labelled from the JAMB objective bank. This is implementation traceability, not independent academic approval or proof of syllabus mastery.

## 5. Regression and verification

Existing tests verify six objectives, 12 teaching points and 28 unique checks; point-to-check mapping; required E2 evidence categories; and all 84 mapped wrong-option explanations.

Activity tests verify:
- Superposition in undisturbed strata.
- Detection of age-order conflicts.
- The limitation of superposition in disturbed strata.
- Rejection of missing, non-positive and non-finite ages.
- Completion of all five evidence categories with specific observations, inferences and limitations.
- Four WAEC theory tasks, their marking points and model responses.
- The 26-mark evidence-synthesis rubric and three topic-specific project checks.

Relevant test names:

- `evolutionEvidenceUnitCoversSixObjectivesTwelveTeachingPointsAndTwentyEightChecks`
- `evolutionEvidenceDistractorFeedbackExplainsEveryWrongOptionWithSpecificBiology`
- `stratigraphyAcceptsNumericallyConsistentUndisturbedLayers`
- `stratigraphyFlagsAnAgeOrderConflictInUndisturbedLayers`
- `disturbedSequenceDoesNotClaimSuperpositionEstablishesTheOrder`
- `evidenceMatrixRequiresFiveCategoriesAndSpecificObservationInferenceAndLimitation`
- `waecTheoryTasksHaveDistinctQuestionsAndMarkingGuides`
- `evidenceSynthesisProjectRubricTotalsTwentySixMarks`

The new rubric and verification checks require current-head CI before they can be considered verified. No APK or physical-device result is claimed for this batch.

## 6. Change-control and duplicate prevention

- Retained `bio-evolution-evidence` and all 28 concept-check IDs.
- Extended the existing stratigraphy Virtual Lab and five-category synthesis Project.
- Kept this evidence lesson separate from `bio-evolution-theory` and its selection-frequency investigation.
- Added one 26-mark rubric and one topic-specific project-verification function.
- Preserved the separate WAEC theory practice and its 27-mark marking guide.

Relevant commits:

- Evidence synthesis project rubric: `4b133064a9679acc0e1b4de6dd1a5f8f77b05c49`.
- Topic-specific project checks: `6e10c080480a6d0c0073e5e14b60b5e3a8de6d53`.
- Rubric test: `efcdb29a8550cb7d6f15f2e4843ebc8deee54369`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.**

1. Verify CI on the latest branch head, including unit tests, debug APK build and artifact upload.
2. Complete the E2 statement-to-teaching/check matrix and verify each official statement.
3. Obtain independent Biology review of fossil dating, homology, analogy, embryology, molecular evidence and evolutionary trends.
4. Validate the evidence matrix with a Biology teacher and ensure inferences do not overstate direct ancestry.
5. Verify WAEC theory-practice scope against a current WAEC-issued primary syllabus.
6. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.


## 8. Six-stage audit update — 9 December 2026

### Context — island lizard evidence comparison

The Applications/Context stage now resolves `TopicScenarioActivity("bio-evolution-evidence")` rather than using the generic reflection prompt. A conservation team compares an island lizard with a mainland population: body colour differs, while the underlying forelimb bone arrangement and several DNA sequences are similar. Learners interpret the combined evidence. Feedback explains homology, molecular similarity and common ancestry, while explicitly warning that the observations do not establish a direct ancestor or settle every species-boundary question. Regression test: `evolutionEvidenceContextCombinesHomologyAndMolecularEvidenceWithoutClaimingDirectAncestry`.

### Quiz and JAMB objective traceability

The topic has ten original practice-bank items. Nine are mapped directly to the four official JAMB E2 objective statements using internal traceability IDs:

| JAMB objective ID | Official objective, paraphrased | Direct items |
|---|---|---|
| `jamb-bio-e2-o1` | Know evidence in support of organic evolution (the general evidence objective). | All nine mapped items: `bio-evo-e-001`–`-005`, `-007`–`-010`. |
| `jamb-bio-e2-o2` | Provide evidence from fossil records, comparative anatomy, physiology and embryology. | `bio-evo-e-001`–`-004`, `-007`, `-008`. |
| `jamb-bio-e2-o3` | Trace evolutionary trends in plants and animals. | `bio-evo-e-009`, `-010`. |
| `jamb-bio-e2-o4` | Provide evidence for modern evolutionary theories, including genetic studies and mutation. | `bio-evo-e-005`. |

The biogeography question `bio-evo-e-006` remains available as supporting evolutionary evidence but is not presented as a directly named JAMB E2 requirement. The 28 concept checks still cover all six teaching objectives and twelve teaching points, including comparative physiology, serology, embryology, molecular evidence, mutation and evolutionary trends.

### Six-stage evidence status

- **Concepts:** 6 objective sections, 12 teaching points, 28 checks and 84 mapped option-specific distractor explanations.
- **Examples:** each teaching point has an applied example and examination-focus note.
- **Context:** the new island-lizard comparison case is topic-specific and regression-tested.
- **Virtual Lab:** `EvolutionEvidenceVirtualLab()` models fossil-bearing strata, superposition, relative dating and the limits created by geological disturbance.
- **Project:** `EvolutionEvidenceSynthesisProject()` uses a 26-mark evidence matrix covering fossil/geological, anatomical, embryological, physiological and DNA/protein evidence.
- **Quiz:** ten original items, nine directly mapped to E2 objectives, plus 28 concept checks. Four WAEC-style structured theory tasks remain separately labelled, with a 27-mark marking guide.

The lesson remains IN DEVELOPMENT pending current-head CI, independent Biology review, WAEC primary-source verification for separately labelled extensions, and physical-device acceptance.

### Local lesson objectives mapped to official JAMB E2 statements

| Local objective | Official mapping | Treatment |
|---|---|---|
| 1. Fossil records and geological sequence | `jamb-bio-e2-o1`, `jamb-bio-e2-o2` | General evidence objective plus the specific fossil-record requirement. |
| 2. Homologous, analogous and vestigial structures | `jamb-bio-e2-o1`, `jamb-bio-e2-o2` | General evidence objective plus comparative anatomy. |
| 3. Comparative physiology and functional similarities | `jamb-bio-e2-o1`, `jamb-bio-e2-o2` | Covered by teaching points and mapped concept checks; no unsupported claim that the current practice bank has a dedicated physiology item. |
| 4. Comparative embryology | `jamb-bio-e2-o1`, `jamb-bio-e2-o2` | Covered by teaching points and mapped concept checks; examples avoid the false claim that embryos are identical or repeat adult ancestral forms. |
| 5. Genetic/molecular evidence and mutation | `jamb-bio-e2-o1`, `jamb-bio-e2-o4` | Direct DNA-sequence practice item plus mutation/genetic-study concept checks. |
| 6. Evolutionary trends in plants and animals | `jamb-bio-e2-o1`, `jamb-bio-e2-o3` | Direct plant/animal trend item and the broader evidence synthesis. |

The four official E2 statements are therefore represented in the local teaching/check structure. The nine mapped practice items carry the general evidence ID plus the relevant specific ID; the biogeography item remains supporting enrichment.
