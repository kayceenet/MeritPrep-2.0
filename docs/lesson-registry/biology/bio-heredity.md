# Biology lesson audit — Heredity and Genetics

**Lesson ID:** `bio-heredity`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 9 December 2026  
**Canonical teaching source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyHeredityContent.kt`

## 1. Identity and source ownership

- Catalogue identity: `bio-heredity`, “Heredity and genetics”, in `LearningCatalog.kt`.
- Canonical deep lesson content: `JambBiologyHeredityContent.kt`, dispatched through `JambBiologyDeepContent.forTopic("bio-heredity")`.
- Virtual Lab stage: `HeredityInheritanceLab()` in `HeredityLearningActivities.kt`.
- Applied Project stage: `HeredityBreedingProject()`, `RecombinantMedicalProductCaseStudyProject()`, `GmoBiosafetyCaseStudyProject()`, `GeneTherapyCaseStudyProject()` and `GeneticCounsellingCaseStudyProject()` in `HeredityLearningActivities.kt`.
- Project rubrics: `heredityBreedingProjectRubric`, `gmoBiosafetyCaseStudyRubric`, `geneTherapyCaseStudyRubric` and `geneticCounsellingCaseStudyRubric` in `HeredityLearningActivities.kt`.
- Project reasoning checks: `heredityBreedingProjectVerificationQuestions()` in `LearningCatalog.kt`, dispatched by `TopicMasteryProjectVerification`.
- Tests: `JambBiologyDeepContentTest.kt`, `HeredityLearningActivitiesTest.kt` and `LearningCatalogTest.kt`.

The stable lesson ID and all existing concept-check IDs are preserved. Checks `bio-heredity-31` and `-32` remain separately labelled WAEC extensions; `bio-heredity-33` to `-36` deepen JAMB D2 chromosome structure, meiosis I reduction division, independent-assortment calculation and linkage assessment. Check `-26` remains the direct random-fertilisation item; `-36` was retargeted from a duplicate sibling-variation question to linked-gene inheritance. The project workspace is extended in place; no duplicate heredity lesson or second project route is created.

## 2. Syllabus mapping

### JAMB Biology — D2 Heredity

Primary source: [JAMB IBASS Biology syllabus PDF](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf). The repository crosswalk maps D2 to this lesson.

| JAMB D2 requirement | Lesson evidence |
|---|---|
| Heritable and non-heritable characters | Acquired versus inherited traits; genotype, phenotype and environmental influence |
| DNA, genes, alleles and chromosomes | DNA nucleotide structure, complementary base pairing, gene/locus/allele terminology, homologous chromosomes and chromatids |
| Transmission and segregation | Meiosis I/II, allele segregation, gamete formation and fertilisation |
| Recombination and inherited variation | Crossing over between non-sister chromatids, independent assortment and random fertilisation |
| Genetic probability and crosses | Monohybrid and dihybrid crosses, test crosses, back crosses, genotype/phenotype ratios and probability assumptions |
| Sex determination and sex linkage | Human XX/XY model, inheritance of X-linked traits and sex-linked cross interpretation |
| Breeding practice | Inbreeding, outbreeding, cross-breeding, selection, genetic diversity and evaluation of offspring data |
| Sickle-cell and Rhesus context | HbA/HbS inheritance probability; Rh sensitisation and pregnancy context. Teaching distinguishes the simplified HbA/HbS AS × AS model from the wider clinical disease-genotype spectrum, including HbSS, HbSC and HbS/β-thalassaemia. |

The lesson also includes carefully separated advanced/WAEC teaching on linkage, Mendel's experiments, DNA replication, genetic engineering, recombinant DNA, gene therapy, GMOs and selected medical products. Check `bio-heredity-24` directly assesses the three named recombinant-DNA medical-product examples: insulin, interferons and therapeutic enzymes. Objective 9, point 0 now includes a worked recombinant-insulin manufacturing example that follows construct design, host-cell expression, controlled bioreactor culture, harvest, precursor processing, purification, batch quality tests and regulatory release; it distinguishes the purified medicine from the living production strain. Check `bio-heredity-25` directly distinguishes standard X-linked recessive examples (haemophilia A and red-green colour-vision deficiency) from common pattern baldness as a sex-influenced, often polygenic trait. Check `bio-heredity-26` assesses random union of genetically varied gametes at fertilisation. Check `bio-heredity-27` compares the genetic effects, benefits and risks of inbreeding and outbreeding. Check `bio-heredity-28` assesses case-specific GMO biosafety, including gene flow, non-target effects, resistance development and monitoring. Objective 8, point 1 now includes a hypothetical insect-resistant maize case that walks learners through trait and exposure definition, receiving-environment review, gene-flow pathways, non-target organisms, resistance selection, proportionate controls (including refuge arrangements where locally supported), seed-movement controls where needed and post-release monitoring. It explicitly treats risk as specific to the crop, trait, exposure and environment, not as a universal claim about all GMOs. Check `bio-heredity-29` distinguishes ABO/Rh blood-group typing from haemoglobin-genotype testing in pre-marital genetic counselling. Objective 7, point 0 now includes an integrated counselling example for two confirmed HbAS prospective parents: it works through AA/AS/AS/SS and the 25% SS probability per conception, clarifies that this probability resets independently for each pregnancy, separates ABO/Rh typing from haemoglobin-genotype testing, and explains the Rh-negative mother/Rh-positive fetus sensitisation issue with referral to qualified antenatal care. It explicitly avoids coercive marriage advice or treating a classroom model as diagnosis. Check `bio-heredity-30` directly interprets observed cross-breeding data from a Tt × tt cross, distinguishing a result consistent with an expected 1:1 model from proof of that model. Objective 4, point 1 now includes a worked comparison of two offspring datasets: 44:16 against expected 45:15 for Aa × Aa, and 31:29 against expected 30:30 for Aa × aa. The example requires predicted ratios, expected counts, observed counts and cautious model interpretation; it adds depth without creating a duplicate concept check. Objective 6, point 0 now has a generational selective-breeding worked example: define heritable targets, select and label parent lines, controlled crossing, assess F1, produce and select variable F2 offspring where appropriate, repeat selection, and use replicated multi-location or multi-season trials to separate inherited performance from environmental effects. It also explains why saved F1-hybrid seed may not breed true because alleles segregate. This deepens the agricultural application without adding a duplicate check. Check `bio-heredity-31` assesses why onion root-tip meristem is selected for prepared chromosome-observation slides: frequent mitosis makes condensed chromosomes visible in dividing cells. Check `bio-heredity-32` directly assesses the expected 9:3:3:1 F2 phenotype ratio from an AaBb × AaBb cross under independent assortment and complete dominance, distinguishing it from monohybrid and test-cross ratios. These topics must remain mapped to the correct JAMB/WAEC statements in the crosswalk and must not be used to claim that D2 or D3 is complete without statement-level evidence.

### WAEC Nigeria

Working crosswalk: `docs/WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`.

The WAEC strand includes Mendel's experiments, monohybrid/dihybrid inheritance, test crosses, back crosses, linkage, chromosome observation and DNA replication. The lesson marks these as WAEC-focused or advanced extensions where appropriate. Practical interpretation of maize kernel/offspring data supports ratio analysis and the comparison of observed with expected results.

**Source limitation:** The WAEC crosswalk remains provisional because a current WAEC-issued Biology syllabus PDF has not been directly verified. Do not mark WAEC coverage VERIFIED from a third-party reproduction.

## 3. Teaching and concept-check inventory

Current canonical content:

- 10 objective-level sections.
- 22 teaching points.
- 36 concept checks.
- 108 mapped incorrect-option explanations.
- Every teaching point has at least one associated concept check.
- Each check has four distinct answer options, one correct answer and three mapped distractor explanations.

Objective/check map:

| Objective | Teaching points | Check IDs |
|---|---:|---|
| Heritable/non-heritable characters and molecular basis | 2 | `bio-heredity-01`, `-02`, `-22` |
| Chromosome transmission from parents to offspring | 2 | `bio-heredity-33`, `-03`, `-34`, `-04` (homologues versus sister chromatids; reduction division in meiosis I) |
| Random fertilisation, recombination and inherited variation | 2 | `bio-heredity-35`, `-05`, `-06`, `-26`, `-36` (`-35` calculates independent-assortment combinations; `-26` assesses random union of genetically varied gametes at fertilisation; `-36` assesses linkage and the effect of crossing over) |
| Genetic probability, monohybrid and dihybrid crosses | 2 | `bio-heredity-07`, `-08` |
| Sex determination and sex-linked inheritance | 3 | `bio-heredity-09`, `-10`, `-25` (`-25` assesses X-linked examples and the sex-influenced baldness distinction) |
| Agricultural inheritance and breeding strategies | 3 | `bio-heredity-11`, `-12`, `-23`, `-27` (`-27` compares inbreeding/outbreeding effects and trade-offs) |
| Sickle-cell inheritance and Rhesus incompatibility | 2 | `bio-heredity-13`, `-14`, `-29` (`-29` distinguishes ABO/Rh typing from haemoglobin-genotype testing in counselling) |
| Genetic engineering, GMOs, gene therapy and biosafety | 2 | `bio-heredity-15`, `-16`, `-28` (`-28` assesses case-specific GMO biosafety) |
| Recombinant DNA and medical applications | 2 | `bio-heredity-17`, `-24` (named insulin/interferon/therapeutic-enzyme examples); `-18` assesses the separate blood-group parentage limitation |
| Mendel, dihybrid inheritance, linkage and chromosome evidence (WAEC strand) | 3 | `bio-heredity-19`, `-20`, `-21`, `-31` (root-tip meristem practical), `-32` (dihybrid F2 ratio) |

Important distinctions include:

- DNA, gene, allele, locus, chromosome and chromatid.
- Homologous chromosomes versus sister chromatids.
- Meiosis I segregation versus meiosis II chromatid separation.
- Crossing over versus independent assortment.
- Genotype ratio versus phenotype ratio.
- Test cross versus back cross.
- Sex determination versus sex-linked inheritance.
- Inbreeding, outbreeding and cross-breeding.
- HbAA, HbAS and HbSS probability versus certainty for an individual conception.
- Rh sensitisation versus ABO incompatibility.
- Somatic gene therapy versus germline modification.
- Blood-group evidence can exclude some parentage possibilities but cannot prove paternity.

## 4. Learning activities and project assessment

### Examples and Context stages

- `JambBiologyHeredityExamplesStage()` presents the 22 worked applications attached to the 22 teaching points across all ten lesson objectives. Each application is paired with its examination-focus note.
- `HeredityContextCaseStage()` presents twelve applied cases mapped to all eleven local D2 outcome keys; outcome o8 is deliberately represented by separate GMO biosafety and somatic/germline gene-therapy cases.
- Each Context case has three distinct answer options, a checked answer and an overall explanation. A selected incorrect option now receives its own option-specific explanation before the correct answer is revealed. Learners can retry each case.
- These Context cases are instructional applications, not a substitute for the separate JAMB Quiz bank.


### Virtual Lab — inheritance models

`HeredityInheritanceLab()` is routed from the Virtual Lab stage and now contains fourteen panels:

1. Monohybrid inheritance with selectable parental genotypes and offspring probabilities.
2. Dihybrid inheritance with a 4×4 gamete grid and the assumptions behind the 9:3:3:1 ratio.
3. X-linked inheritance.
4. ABO blood-group inheritance.
5. DNA complementary-strand/replication model.
6. Maize kernel data analysis.
7. Recombinant medical-product process model for insulin, interferon and therapeutic enzymes.
8. Breeding-risk investigation comparing specified parental genotypes and explaining inbreeding/outbreeding limits.
9. HbA/HbS inheritance with selectable HbAA, HbAS and HbSS parental genotypes.\n10. Rh(D) inheritance with selectable DD, Dd and dd parental genotypes; the panel separates antigen inheritance from maternal anti-D sensitisation.\n11. GMO biosafety evidence review with selectable trait and gene-flow pathway plus receiving-environment, gene-flow, non-target, food/feed, resistance-management and monitoring evidence checks.
12. Gene-therapy evidence review with somatic/germline target selection, broad intervention approaches and seven evidence domains; it reports recorded evidence and open questions without clinical scoring or treatment advice.
13. Meiosis and fertilisation model for unlinked AaBb, independent assortment, selectable gametes and zygote formation; crossing-over positions and linked-gene recombination frequencies are not simulated.
14. Trait classification exercise for inherited, acquired and multifactorial characteristics, with six explained cases and scored feedback.

The models state their assumptions and limits. Expected ratios are probabilities, not guaranteed counts for a small family or offspring sample. The ABO panel is an educational inheritance model, not a clinical transfusion compatibility tool.

### Applied project — breeding programme

`HeredityBreedingProject()` is routed from the Project stage.

The existing workspace asks learners to choose a crop/livestock example, define a heritable target, select parent lines, choose a breeding method and analyse observed offspring counts. The calculation now supports an optional expected target-trait percentage derived from the learner's cross; it reports the observed-minus-expected difference in percentage points. Invalid expected values outside 0–100 or non-finite inputs are rejected.

The project report requires a research question, hypothesis, inherited trait, parent-selection rationale, expected cross, sample size/raw data, observed-versus-expected comparison, environmental influences, genetic-diversity risks, conclusion and limitations. It uses simulated or approved public data and prohibits collecting private family genetic information.

The displayed rubric totals 26 marks:

| Criterion | Marks |
|---|---:|
| Research question, defined heritable target and hypothesis | 2 |
| Parent-line selection and genetic rationale | 3 |
| Correct inheritance model/cross and stated assumptions | 4 |
| Expected genotype and phenotype probabilities | 4 |
| Sampling plan, raw offspring data and sample size | 3 |
| Calculations comparing observed and expected proportions | 4 |
| Evaluation of breeding method, diversity and inbreeding risks | 4 |
| Environmental influences, ethics, limitations and conclusion | 2 |
| **Total** | **26** |

Three topic-specific project verification checks assess recessive-risk implications of inbreeding, realistic outcomes of cross-breeding, and interpretation of observed-versus-expected ratios in a finite sample.

## 5. Regression and verification

Tests now verify:

- Ten objective sections, 22 teaching points and 36 unique checks.
- Every teaching point has a linked check and every check maps to a valid point.
- Four distinct options and complete distractor mappings for every check.
- All 108 mapped distractor explanations are specific, distinct and at least 70 characters long.
- Monohybrid and dihybrid cross outcomes, expected ratios, sex-linked inheritance, ABO model behaviour and DNA complementary-strand validation.
- Breeding sample percentage calculations, optional expected-versus-observed comparison and invalid expected-percentage rejection.
- The 26-mark breeding-project rubric and all three topic-specific project verification questions.
- Sickle-cell teaching distinguishes the simplified HbA/HbS AS × AS probability model from the broader clinical disease-genotype spectrum, including HbSS, HbSC and HbS/β-thalassaemia; the worked example explicitly states a 25% probability of an HbSS conception per pregnancy under that model, and the focused regression test guards this distinction.
- `recombinantInsulinExampleExplainsProductionAndQualityControlStages` checks the applied manufacturing sequence and product-quality controls in the worked insulin example.
- `heredityContextCasesCoverEveryD2OutcomeWithValidReasoningOptions` checks all twelve cases, all eleven D2 outcome keys, unique three-option sets, valid answer indices and distinct, sufficiently detailed explanations for both incorrect options.
- `heredityExamplesStageProvidesWorkedApplicationAndExamFocusForEveryTeachingPoint` checks all ten objectives and all 22 teaching points for a non-empty worked application and examination-focus note.

Relevant test names:

- `heredityUnitCoversTenObjectivesAndEveryTeachingPointIsAssessed`
- `heredityDistractorFeedbackExplainsEveryWrongOptionWithSpecificGenetics`
- `breedingSampleComparesObservedAndExpectedPercentagesWhenProvided`
- `breedingSampleRejectsInvalidExpectedPercentages`
- `heredityBreedingProjectHasAssessedRubricAndSpecificVerification`

Exact-head Android CI [48217086386](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48217086386) passed on commit `c9a3d80ed27db703644cf601359bda941d6927f3`: unit tests, debug APK build and artifact upload all succeeded. The uploaded `MeritPrep-debug-apk` artifact is ID `16243324547`, 20,738,706 bytes, SHA-256 `acc54daaf4b6254dc6b7d4b02c2a529de7ebba59b0c25b1efa2f7b687ecc1c89`; it expires 23 December 2026. This verifies the exact 36-check source/test batch and documentation correction through that commit, but does not establish physical-device acceptance or independent academic review.

## 6. Change-control and duplicate prevention

- Retained `bio-heredity` and all earlier concept-check IDs; added `bio-heredity-33` to `-36` without renumbering earlier checks.
- Extended the existing `HeredityBreedingProject()` route; no second breeding project was created.
- Added an optional expected-percentage comparison without changing existing two-argument calls to `summariseBreedingSample`.
- Added one 26-mark rubric and one topic-specific verification function.
- Preserved all fourteen Virtual Lab panels and their scientific assumptions.
- Extended the existing twelve Context cases in place with two option-specific distractor explanations per case; stable case IDs, outcomes, correct answers and overall rationales are unchanged.
- No private family genetic data, human sample collection or medical decision-making is required.

Relevant commits:

- Expected-versus-observed calculation and 26-mark rubric: `fc7f0f87077fde61d2c626ef432070ec45a13c81`.
- Topic-specific project verification: `fc08cfeeeb9354097a407cbe1bbf0af87b4a0db0`.
- Breeding comparison tests: `aa09e729a089c8a2e85e3c4af36551706dc378b7`.
- Exact lesson-coverage test: `397a9070bfa8ac6fafce7e9a715015bf58b03ac0`.
- Project rubric/verification test: `5f6e200547a49344de250c6c903ac3d2785c2724`; nullable test correction: `845db39c1e73516b749a6e30b4ea0a60cd212f28`.

## 7. Outstanding work and release decision

**Status remains IN DEVELOPMENT.** The lesson has substantial JAMB D2 and WAEC-strand teaching, but it is not independently reviewed or release-approved.

Remaining gates:

1. Verify exact-head CI for the latest Examples/Context feedback and documentation batch, including unit tests, debug APK build and artifact upload.
2. Review every JAMB D2 statement against the primary syllabus and confirm the exact teaching/check evidence.
3. Verify the current WAEC-issued Biology syllabus and update the provisional crosswalk only from primary-source evidence.
4. Obtain independent Biology review of Mendelian assumptions, linkage, sex-linked inheritance, sickle-cell probability, Rh sensitisation, genetic engineering and gene therapy.
5. Validate the breeding project with a Biology teacher using realistic crop/livestock data and ensure the expected-percentage comparison is not mistaken for a statistical significance test.
6. Complete responsive phone/tablet, offline and physical-device verification.

Do not change this lesson to VERIFIED or MASTERY-READY until these gates have evidence.


### JAMB D2 random fertilisation assessment update — 8 December 2026

The teaching point “Fertilisation and inherited combinations” already explains that which viable sperm fertilises an ovum is effectively random. A statement-level audit found that the existing check `bio-heredity-06` assessed restoration of diploidy but did not directly assess this randomness. Added `bio-heredity-26` to the same teaching point (point index 1). The new check distinguishes random union at fertilisation from independent assortment and crossing over during meiosis. Existing IDs `bio-heredity-01` through `-25` remain unchanged.

Updated inventory: 10 objectives, 22 teaching points, 36 checks and 108 distractor explanations. Checks `bio-heredity-33` to `-36` map respectively to Objective 2 point 0, Objective 2 point 1, Objective 3 point 0 and Objective 3 point 0. Check `bio-heredity-26` remains mapped to Objective 3 point 1 for random fertilisation. Check `bio-heredity-03` maps to Objective 2 point 1. Check `bio-heredity-30` maps to Objective 4, teaching point index 1 (probability rules and interpreting breeding data). `bio-heredity-31` maps to Objective 10, teaching point index 2 (linkage, chromosome observation and DNA replication). `bio-heredity-32` maps to Objective 10, teaching point index 1 (dihybrid crosses, test crosses and back crosses). The GMO biosafety teaching now explicitly uses the term `non-target effects`, matching the syllabus traceability assertion. Exact-head CI must pass before this addition is technically certified.


### Recombinant medical products — teaching-depth update (9 December 2026)

Objective 9, point 0 (“Insulin, interferons and therapeutic enzymes”) has been expanded to make all three named product classes teachable rather than simply naming interferons and enzymes in a paragraph. The insulin example traces expression construct design, host-cell selection and expression, controlled bioreactor culture, harvest, precursor processing, purification, identity/potency/purity/sterility testing and regulatory release. Teaching now explains interferons as immune-signalling proteins with selected medical uses, therapeutic enzymes as products that can replace or supplement deficient enzyme activity, and recombinant enzymes as diagnostic reagents. It also states that host choice and production conditions must suit the target protein; insulin production conditions should not be assumed suitable for every protein.

The counselling worked example now says “25% probability of an HbSS conception” under the simplified HbA/HbS AS × AS model, so the probability is explicit and correctly scoped to each conception.

Regression tests:
- `sickleCellTeachingDistinguishesTheSimplePunnettModelFromClinicalDiseaseGenotypes` checks the explicit probability wording and clinical-genotype distinction.
- `recombinantInsulinExampleExplainsProductionAndQualityControlStages` now also checks interferon and enzyme applications.

No new objective, teaching point or concept-check ID was added. Inventory remains 10 objectives, 22 teaching points, 36 checks and 108 mapped distractor explanations. CI [48232349652](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48232349652) failed at the former probability phrase assertion (645/646 tests passed); this correction and the expanded application regression require exact-head CI. The lesson remains IN DEVELOPMENT, not independently approved.


### Recombinant medical-products Virtual Lab (9 December 2026)

The existing Heredity Virtual Lab has a seventh selectable panel, “Recombinant products”. It is part of the existing `HeredityInheritanceLab()` route in the Virtual Lab stage; no new lesson route or duplicate activity was created. The learner selects insulin, interferon or therapeutic enzyme and navigates five stages: identify the gene; build the expression construct; introduce/select the host; culture/recover the protein; process, purify and test the product. Product profiles state each class's biological role, application, host-system consideration and quality checks. The panel explicitly describes itself as a conceptual process model, not a sterile manufacturing protocol.

The pure model helpers `recombinantProductLearningProfile` and `recombinantProductionStages` are tested by `recombinantMedicalProductLabDistinguishesThreeProductClassesAndTheirQualityNeeds`. The test checks the different product roles and applications, protein-specific host considerations, five ordered process stages and product-specific quality testing.

The Virtual Lab complements rather than duplicates the 26-mark applied breeding Project: the lab focuses on recombinant medical-product manufacture, while the project plans and evaluates conventional crop/livestock breeding. The Quiz stage still draws on the lesson's mapped question bank; a separate topic-specific WAEC theory/practical assessment for recombinant production has not been added. Do not imply that this model is a physical wet lab or that all recombinant proteins use the same host or production process.


### Recombinant medical-products Quiz coverage (9 December 2026)

Added four original objective-practice items to the existing `BiologyQuestionBank.heredity` for D2 Objective 9:
- `bio-her-015`: sequence of recombinant insulin production, from expression construct through host culture and protein recovery/purification.
- `bio-her-016`: why purified insulin requires product identity, potency, purity and safety checks before release.
- `bio-her-017`: interferons as immune-signalling proteins with selected medical uses.
- `bio-her-018`: therapeutic enzyme replacement/supplementation and the separate use of recombinant enzymes as diagnostic reagents.

The existing Quiz-stage route automatically includes these topic-matched bank questions through the standard objective-practice panel. Regression `heredityQuizAssessesRecombinantInsulinInterferonAndEnzymeApplications` checks the four item IDs, answer keys, explanations and source labels. Global Biology bank count is now 301 (previously 297); answer positions remain balanced at A/B/C/D = 76/75/75/75. No deep lesson concept-check ID was added; the 36-check inventory is unchanged.


### Recombinant medical-products Project-stage case study (9 December 2026)

The Project stage now contains a second assessed task alongside the existing 26-mark conventional breeding programme: `RecombinantMedicalProductCaseStudyProject()`. The learner chooses insulin, interferon or therapeutic enzyme and prepares a referenced case study covering biological role/intended use, gene and expression construct, host-selection rationale, culture and protein recovery, product-specific processing/purification, identity/activity or potency/purity/safety checks, and biosafety/ethical/regulatory limitations. The task has a separate 20-mark rubric. It is explicitly a research/process-design exercise, not a proposal to manufacture or administer a medicine.

The shared `heredityBreedingProjectVerificationQuestions()` now contains six checks: the original three breeding checks plus three recombinant-product checks on host suitability, product quality checks and the purified insulin product. The verification UI now reports the actual number of checks instead of hard-coding “three”. `LearningCatalogTest.heredityBreedingProjectHasAssessedRubricAndSpecificVerification` verifies all six.

The existing breeding project and rubric remain unchanged. No additional lesson objective, teaching point or deep concept-check ID was created.


### Project/Quiz regression repair note — 9 December 2026

Exact-head CI [48235874769](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48235874769) compiled the Kotlin source and tests, then ran 649 unit tests. Two assertions failed: the new 20-mark project test looked for “quality” in a rubric criterion that explicitly says “purity”, and `LearningCatalogTest.originalBiologyQuestionsCoverEverySyllabusUnit` retained the old 297-item bank total. The rubric test now checks “purity”, and the global topic-bank test now expects 301. No production source defect was indicated by these two failures. The workflow skipped debug APK build and upload; the corrected test expectations require exact-head CI.


### X-linked inheritance — pedigree interpretation and conditional probability (9 December 2026)

Objective 5, teaching point 1 has been expanded beyond a single cross outcome. The teaching now explains hemizygosity in the introductory X-linked recessive model, transmission of a father's X chromosome to daughters and Y chromosome to sons, and the absence of direct father-to-son transmission of an X-linked allele. It describes pedigree clues (affected males connected through carrier mothers and affected fathers passing the allele to daughters) while cautioning that clues alone do not prove a pattern.

The worked example uses a carrier mother (`XᴴXʰ`) and unaffected father (`XᴴY`). It lists the four equally likely outcomes, calculates the 25% probability of an affected child overall, and distinguishes this from the 50% probability among sons when the child's sex is already specified. It states that each pregnancy has the same model probabilities and avoids treating a small family pedigree as deterministic evidence.

Regression test: `xLinkedWorkedExampleDistinguishesOverallAndConditionalRiskAndPedigreeClues`. No new objective, teaching point or concept-check ID was added. Existing check `bio-heredity-25` continues to distinguish standard X-linked recessive examples from common pattern baldness as a sex-influenced, often polygenic trait. Independent academic review remains outstanding.


### Verification correction — X-linked inheritance regression (9 December 2026)

The first exact-head CI run 48238193502 ran 650 tests, with 649 passing and the new X-linked test failing only because it searched for “no father-to-son transmission” while the lesson states “absence of father-to-son transmission”. Corrected the assertion to match the existing accurate wording. No lesson content or stable IDs changed. Test correction commit: c1af5eaa4a2b2d7f965dd21e92c90024200dd16e. Await exact-head CI; the failed run skipped APK build/upload.


### JAMB D2 Objective 6 — distinct breeding-risk Virtual Lab investigation (9 December 2026)

The existing lesson already teaches selective breeding, cross-fertilisation, inbreeding and outbreeding (Objective 6, points 0–2), includes direct checks `bio-heredity-11`, `-12`, `-23`, `-27`, and has a 26-mark breeding-programme project. The existing maize-kernel activity analyses observed phenotype counts against an expected Mendelian ratio. Audit found no dedicated Virtual Lab panel for the genetic-risk comparison, so an eighth panel, “Breeding risk”, was added without replacing those resources.

Learners select known parent genotypes and inspect expected offspring outcomes using the existing Mendelian cross engine. The panel compares Aa × Aa (25% AA, 50% Aa, 25% aa) with Aa × AA (50% AA, 50% Aa, 0% aa). It explicitly states that the outcomes arise from the specified genotypes, not from relatedness alone; unrelated parents are not assumed to have AA genotypes. It explains that inbreeding can increase homozygosity and expose existing harmful recessive alleles, while outbreeding can increase heterozygosity but may disrupt locally useful combinations and does not guarantee hybrid vigour.

Regression test: `breedingRiskInvestigationDistinguishesSpecifiedCarrierCrossFromAaByAaCross`. The existing 10-objective, 22-point, 36-check, 108-distractor inventory and 301-item Biology question bank are unchanged. This is implemented and awaiting exact-head CI and academic review; it does not complete D2 or the lesson.


### D2 objective-ID reconciliation — 9 December 2026

The eleven `jamb-bio-d2-o1`–`o11` identifiers are repository traceability keys for the eleven candidate outcomes printed under the official JAMB D2 section; they are not JAMB-published numbering. The crosswalk now defines each key against a faithful summary of its corresponding outcome. The 12 new quiz items directly map to ten outcomes; the existing recombinant medical-product items `bio-her-015`–`bio-her-018` now map to o10. The complete 30-item Heredity bank is regression-tested for coverage of all eleven outcomes.


### D2 quiz-bank mapping reconciliation — 9 December 2026

The twelve newly added quiz items `bio-her-019`–`bio-her-030` map to ten D2 outcomes. The recombinant medical-product outcome (o10) is assessed by existing items `bio-her-015`–`bio-her-018`, now explicitly mapped to o10. Regression coverage checks all eleven objective IDs across the complete 30-item Heredity bank. The crosswalk records the local objective-ID convention and the official syllabus outcome summaries. This is mapping/implementation evidence, not independent academic approval.


## 7. JAMB D2 quiz-bank traceability and feedback audit

The 30-item Heredity practice bank (bio-her-001–bio-her-030) now has explicit mapping to all eleven repository traceability keys jamb-bio-d2-o1–jamb-bio-d2-o11. The keys are internal audit identifiers, not JAMB-published objective numbering. The four recombinant-product items bio-her-015–bio-her-018 map to o10. All 30 items include a correct-answer explanation and three separate distractor rationales; the automated bank test enforces mapping presence and exact incorrect-option coverage. This demonstrates bank-level traceability, not proof that every syllabus statement is taught and mastered or that the questions have received independent academic approval.


### Academic wording correction — probability and cross-breeding data

Objective 4, point 1 no longer states that WAEC does not require formal genetic-probability computation. The current WAEC-issued syllabus has not been directly verified in this project; WAEC's own e-learning archive provides examples of hybrid/dihybrid-cross questions and expected answers. The lesson therefore teaches expected ratios/counts and cautious interpretation of observed breeding data without asserting a syllabus restriction. The JAMB-specific probability requirements remain explicit. This is a source-qualification correction, not a change to the objective or concept-check inventory.


### Breeding investigation — environment-group analysis (9 December 2026)

The breeding project captures one row per offspring with a replicate label, target-trait presence/absence and environmental-condition label. Its analysis now reports combined sample totals, replicate-level counts/percentages and environment-level counts/percentages. Students must interpret differences cautiously: the grouped observations show association only and do not establish causation. Parent genotype, sample size, controls, repeatability and other variables belong in the evaluation. Regression assertions cover the environment summaries. No objective, stable check, question or rubric mark allocation changed.


### DNA replication Virtual Lab refinement (9 December 2026)

The DNA panel retains interactive complementary-strand entry and the two semi-conservative daughter-molecule display. A guided five-stage selector now explains: (1) helicase-mediated strand separation, (2) RNA primer formation by primase, (3) DNA polymerase extension in the 5′→3′ direction while reading the template 3′→5′, (4) continuous leading-strand synthesis and discontinuous lagging-strand synthesis through Okazaki fragments joined by DNA ligase, and (5) semi-conservative daughter molecules plus proofreading/repair. Regression test: `dnaReplicationLabExplainsTheFiveCoreStagesAndStrandDirection`. The panel is a teaching model; it is not a wet-lab experiment or a full molecular animation. Exact-head CI for the new stage selector is pending.


### D2 maize practical — replicated cob data analysis (9 December 2026)

The maize-kernel activity has been extended from a single aggregate count into a replicated data investigation. Learners can enter separately labelled cobs, record dominant- and recessive-phenotype kernel counts for each, and analyse each cob as a replicate. The result reports each cob's sample size, observed ratio and dominant percentage, plus pooled counts/percentage and the unweighted mean of cob-level percentages. The interface explicitly explains why the pooled percentage and unweighted mean can differ when cob sample sizes differ.

The activity now includes a question, prediction context, materials/method, phenotype-definition and repeat-count guidance, variable identification, basic specimen hygiene, a simulated-data label, a report checklist and scientific limitations. It does not claim that a 3:1 ratio diagnoses actual parental genotypes, and it does not treat multiple cobs as genetically identical unless the exercise supplies that information.

Regression tests: `maizeCobInvestigationRetainsReplicatesAndDistinguishesPooledFromMeanPercentages`, `maizeCobInvestigationRejectsMissingLabelsAndInvalidOrEmptyCounts`, and `heredityBreedingProjectRubricTotalsTwentySixMarks`. No lesson objective, teaching point, concept-check ID or question-bank item was added. Source commit `ed6791c164a102f86188e6e8817dbfdf5bc3cecf`; test commit `025a62f7ea6d474353b5ae52c7ebc76b78f78192`. Exact-head CI for the complete documentation head is required before technical verification. The activity remains a data-analysis simulation/workspace, not a substitute for handling real specimens or a complete practical assessment.


### Root-tip chromosome observation — mitotic-index investigation (9 December 2026)

The DNA/chromosome Virtual Lab panel now includes a structured practical data task alongside its DNA base-pairing model and prepared-slide method. Learners record counts for interphase, prophase, metaphase, anaphase and telophase; the calculator reports total cells, cells in mitosis and mitotic index as a percentage. Interphase is included in the denominator and excluded from the mitotic numerator. Starting counts are labelled simulated practice data. The report prompt requires specimen, magnification, number of fields, stage counts, calculation and limitations. The interpretation cautions that a higher mitotic index in a sample does not alone prove faster tissue growth. Regression tests: `rootTipMitoticIndexUsesDividingCellsOverAllCells` and `rootTipMitoticIndexRejectsInvalidOrZeroTotalCounts`. This is a WAEC-style practical extension; it does not expand or redefine JAMB D2. Source `8c2a983f9a514f179f175063d5e8a6d287d41219`; tests `bb8da4525988981c639e6969bd41db31f309e1b3`. Exact-head CI pending.


### ABO and X-linked inheritance panel audit — 9 December 2026

The ABO panel now explicitly distinguishes phenotype from genotype: A may be IᴬIᴬ or Iᴬi; B may be IᴮIᴮ or Iᴮi; AB is IᴬIᴮ; O is ii. A tested helper maps each observed phenotype to its compatible genotypes. The model remains separate from Rh(D), transfusion compatibility and clinical decisions. The X-linked panel was reviewed against its model and regression tests; its current coverage already distinguishes overall risk from conditional risk among sons, carrier daughters, affected sons, paternal X-to-daughter/Y-to-son transmission and the absence of father-to-son X-linked transmission. No duplicate X-linked explanation was added.

Exact-head CI [48286200707](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48286200707) passed on `0906e8e61ad5c44478c5438d0eae3bd61f1ae9de`; unit tests, debug APK build and upload succeeded. Artifact ID `16275145498`; SHA-256 `860ec51d8112dcc6acc4bdbaf2107e15dfa825ac67855fa7c797ac6d2cc3be48`. Subsequent documentation updates require their own exact-head CI. Root-tip mitotic-index activity is now present in the DNA/chromosome panel and must remain described as a WAEC-style practical extension, not an additional JAMB D2 outcome.


### JAMB D2 question-bank depth audit — 9 December 2026

A distribution audit of the 30-item mapped Heredity bank found that outcomes o1, o6 and o7 each had only one direct objective-practice item, despite having lesson teaching and concept checks. Added three original questions without changing existing IDs:

- `bio-her-031` (o1): genotype–environment interaction in seedling growth; requires controlled comparison rather than attributing phenotype to genotype alone.
- `bio-her-032` (o6): selection after crop cross-breeding, segregation in later generations and replicated trials for stability across environments.
- `bio-her-033` (o7): balanced inbreeding/outbreeding trade-offs, including homozygosity, recessive-allele exposure, heterozygosity and possible disruption of local adaptation.

The mapped D2 practice bank now contains 51 items. Direct item counts by outcome are o1=3, o2=5, o3=4, o4=4, o5=9, o6=4, o7=4, o8=4, o9=4, o10=4 and o11=6. Every item retains a single explicit D2 mapping, a correct-answer explanation and three option-specific distractor rationales. The complete Biology bank contains 334 items with key distribution A=84, B=84, C=83 and D=83. Exact-head CI [48305974574](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48305974574) passed on `c291ce697f0a4f77d179206177a8878358af7218`: 673 tests, debug APK build and artifact upload succeeded; artifact ID `16286036093`, SHA-256 `59de9742eb770d9dc4c2166e7526bae9c1cd61233a69edeab118cdc03b42d7c6`.

Tests now assert 33 Heredity items, all eleven D2 objective mappings, exact mappings for the three new items, complete distractor coverage and the 316-item whole-bank total. These are implementation and automated traceability checks, not independent academic approval. Exact-head CI is required.


CI correction: run 48290320762 exposed stale whole-bank test expectations (313 instead of 316; answer-key distribution 79/78/78/78 instead of 79 each). Updated the assertions in BiologyQuestionBankTest and LearningCatalogTest. New exact-head CI pending.

CI follow-up — 9 December 2026: exact-head run 48291913746 on `89b0c93e534e43e6c303073c1b5a832a5d3af183` failed one remaining unit assertion in `BiologyQuestionBankTest.completeBankHasNoDuplicatePromptsOrRepeatedOptionsWithinAnItem`: that test still expected 313 items although the bank contains 316. The log showed 660 tests passing and this single assertion failing; compilation succeeded, and APK build/upload were skipped because the test task failed. Corrected the remaining assertion to 316 in commit `4b5269276f1d678ccdd18d578a5c71edecb7d862`. This clarifies the earlier correction note: the prior test repair had updated the LearningCatalog total and answer-key distribution but had missed this separate duplicate-prompt test. A new exact-head CI run is required; no pass is claimed yet.


### WAEC-strand probability wording correction — 9 December 2026

A final text audit found that the dihybrid-cross teaching point still contained an unsupported sentence stating that WAEC does not require formal probability computation, despite the earlier documentation correction. The sentence has been removed. Learners are now instructed to follow the question wording, calculate expected ratios or probabilities when requested, compare expected with observed results and explain sampling variation. A regression assertion in `JambBiologyDeepContentTest.heredityUnitCoversTenObjectivesAndEveryTeachingPointIsAssessed` prevents the unsupported exclusion from returning. Source `0fa4500f40550ba0dcc5e007244aa67b88081833`; test `1925b6ca97fbc9f9f8df9a5dc4aabdac28082af0`. Exact-head CI pending; WAEC primary-syllabus verification remains open.


### Dedicated HbA/HbS inheritance Virtual Lab — 9 December 2026

The Heredity and Inheritance Laboratory now includes a ninth panel, `Hb genotypes`. Students can choose HbAA, HbAS or HbSS for each parent and inspect the four equally likely allele combinations, offspring genotype counts and expected percentages. The default HbAS × HbAS cross produces HbAA 25%, HbAS 50% and HbSS 25% per conception. The panel distinguishes HbAS trait from HbSS disease and explicitly limits the model to HbA/HbS; it does not model HbC, beta-thalassaemia or other variants. It is an educational probability model, not a diagnostic or clinical risk tool. It keeps ABO and Rh(D) blood grouping separate and refers real decisions to reliable laboratory results and qualified, non-directive counselling. Model tests cover all parent-genotype combinations and probability totals. Commits: `b34de4b`, `1e1c534`, `32a0db3`; exact-head CI pending.


### Rh(D) inheritance panel — CI verified 9 December 2026

The tenth Virtual Lab panel uses a simplified single-locus D-antigen model. It enumerates DD, Dd and dd parental crosses, displays four gamete combinations and expected offspring genotype/phenotype proportions, and explains that an Rh(D)-positive phenotype may be DD or Dd. It explicitly distinguishes inheritance from maternal anti-D sensitisation and excludes clinical pregnancy-risk calculation, transfusion compatibility and the full Rh system. Tests cover Dd × dd, dd × dd and all parental genotype combinations. The initial CI run exposed a test-only ordering expectation error; the model's Dd, Dd, dd, dd enumeration was correct. The test was corrected. Exact-head CI [48300244840](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48300244840) **PASSED** on `c8b3debfc2c270c3151384960d3f7bab3c0a363c`: 667 unit tests passed, debug APK build succeeded, and artifact upload succeeded. Artifact ID `16283515896`, size 20,816,477 bytes, SHA-256 `481631c7700341583aaa6525ae5b558fef6058a68ee4eec920314841f6d7a2bc`. This is CI/build evidence, not physical-device acceptance or academic sign-off.

**Remaining D2 audit gap:** the GMO/gene-therapy/biosafety outcome has lesson and quiz evidence, but there is no dedicated interactive biosafety risk-assessment panel yet. This is the next targeted content-development task; do not call D2 complete until its evidence matrix and all learning stages have been reviewed.


### GMO/biosafety Virtual Lab and assessed case study — implementation added 9 December 2026

The eleventh Virtual Lab panel is a qualitative, case-based evidence review. Learners select insect resistance or herbicide tolerance, identify a potential pollen/seed gene-flow route, and record whether evidence exists for the receiving environment, gene flow, non-target effects, food/feed safety where relevant, trait-specific resistance management and post-release monitoring. The model returns recorded evidence and unresolved questions; it deliberately does not calculate a numerical risk score or declare a crop safe/unsafe. It distinguishes a lack of identified pathway from an evidence-backed conclusion that no plausible route exists.

The Project stage now includes `GmoBiosafetyCaseStudyProject()`, a separate 20-mark evidence-based case study, routed alongside the breeding programme and recombinant medical-product case study. The rubric assesses crop/trait/use, receiving environment/exposure, gene flow, non-target and food/feed questions, resistance management, monitoring/mitigation and uncertainty/ethics/source quality. It is a classroom review, not a release proposal or regulatory assessment.

Model regression tests cover unassessed evidence, the requirement to document a claimed absence of gene flow, trait-specific resistance-management questions and the distinction between checklist completion and proof of safety. A project rubric test checks the 20-mark total and required evidence domains. Exact-head CI for this new batch is pending; do not claim technical verification until the workflow passes.


### D2 quiz semantic audit — 9 December 2026

The statement-level audit found that the earlier outcome mapping for `bio-her-010` (a general mutation-definition question) was too broad for the random-fertilisation outcome. The item has been rewritten to ask which DNA change could produce a heritable variation when it occurs in a cell lineage contributing to gametes, and is now mapped to outcome o1 (heritable/non-heritable characters). Outcome o4 is now supported by direct independent-assortment and random-fertilisation items `bio-her-008` and `bio-her-022`.

Added four original questions: `bio-her-034` and `-035` directly assess DNA nucleotide and double-helix structure (o2); `bio-her-036` assesses ABO genotype/phenotype (o9); `bio-her-037` assesses Rh(D) sensitisation and antenatal-care context (o9). The bank now contains 37 Heredity questions; the complete Biology bank contains 320 questions, with correct-answer positions balanced at 80 per option. Tests assert the new D2 mappings and total/balance. Exact-head CI is pending.


### Gene-therapy Project-stage case study — 9 December 2026

A focused stage audit found that the lesson explained somatic and germline gene therapy and `bio-heredity-16` directly checks the distinction, but the existing Project stage's case work covered recombinant medical products and GMO biosafety only. Added `GeneTherapyCaseStudyProject()` as a separate case study, routed within the existing `bio-heredity` Project stage. Its 20-mark rubric assesses the condition/genetic target, target-cell class, delivery/editing approach, evidence and treatment limits, immune/unintended effects, consent/privacy/access/equity and source quality/uncertainty. The activity explicitly prohibits treating it as medical advice or a treatment recommendation.

Regression test: `geneTherapyCaseStudyHasCompleteTwentyMarkEthicsAndEvidenceRubric`. Implementation commits: `b0c79f6c841a40cbba6b2ce5dd131445e1341d7c` (case-study UI/rubric), `e85ca18315159470921d97127cc1f6784381db57` (Project-stage route), `ea0c93c46980cd1e1c2c735136508f897bfbaebe` (rubric test). Exact-head CI is pending; academic review, WAEC primary-source verification and device acceptance remain open.


### Project-stage verification coverage — 9 December 2026

The Heredity Project stage routes five case-study tracks: conventional breeding (26-mark rubric), recombinant medical products (20 marks), GMO biosafety (20 marks), gene therapy (20 marks) and genetic counselling (20 marks). The shared topic-mastery verification set now contains nine four-option questions: three on breeding decisions/data, three on recombinant host selection/product quality and two new questions on GMO monitoring evidence and somatic-versus-germline gene therapy. The latter explicitly checks heritability and intergenerational safety/consent. Regression test: `LearningCatalogTest.heredityBreedingProjectHasAssessedRubricAndSpecificVerification`. Source `4afebecc6a445190d3dcc025f0d6a182e6e32183`; test `555a1371871c55f6eb1dc24e09a9797bb67764fb`. Exact-head CI pending; academic review and device acceptance remain open.


### Dedicated gene-therapy Virtual Lab — 9 December 2026

A statement-to-stage audit of D2 outcome 8 found that GMO biosafety had its own Virtual Lab panel but gene therapy did not. Added the twelfth Heredity lab panel, `GeneTherapyEvidenceLabPanel()`, routed after the GMO biosafety panel. It is an interactive evidence-review simulation: select somatic or germline target, choose gene addition/editing/silencing as a broad approach, and mark seven evidence domains (target-cell identity/specificity, delivery, intended gene effect, immune/adverse effects, unintended/off-target changes, durability/long-term follow-up, and consent/oversight/ethical governance). It returns recorded evidence and open questions without numerical scoring, treatment ranking, clinical risk calculation or gene-editing instructions. The explanatory model distinguishes intended non-inherited somatic intervention from potentially heritable germline intervention.

Regression tests: `geneTherapyEvidenceReviewDistinguishesSomaticAndGermlineInheritance` and `geneTherapyEvidenceReviewTracksMissingAndRecordedEvidenceWithoutSafetyScoring`. Source `bd2a4756dd6ca9dd8bf2708b3daaa4036d706a6b`; test `829cfbe3797f08d7e7b76d8dc6f5dc3af20c5eae`; interpolation correction `60a293ac6dcb439e4f8d1ed1d0bd7d2054f9a734`. Exact-head CI pending; academic review and physical-device acceptance remain open.


## 8. Examples and Context stage audit — 9 December 2026

The lesson's 22 JambDeepPoint.example worked applications were already present in the Concepts panel, but the separate Examples stage did not display them. Added JambBiologyHeredityExamplesStage() to surface all 22 examples with their associated teaching-point headings and examination-focus notes, grouped under the ten existing lesson objectives. No example text, objective, teaching point or concept-check ID was duplicated or renumbered.

The prior Context route exposed only one generic Tt × Tt scenario. Added HeredityContextCaseStage() with twelve interactive cases mapped across all eleven local D2 outcome keys: o1 genotype/environment; o2 DNA base pairing; o3 meiotic segregation; o4 random fertilisation; o5 offspring-data interpretation; o6 crop cross-breeding; o7 inbreeding/outbreeding; o8 GMO biosafety and, separately, somatic/germline gene therapy; o9 haemoglobin-genotype counselling boundaries; o10 recombinant medical products; o11 X-linked inheritance. Each case includes a setting, decision question, three options, answer and explanatory feedback. The old generic Heredity scenario is suppressed in this stage to avoid duplicate Tt × Tt treatment.

Regression tests: examplesStageExposesEveryExistingHeredityTeachingPointExample, contextStageMapsRealWorldCasesAcrossAllElevenD2Outcomes and contextStageKeepsGmoAndGeneTherapyAsSeparateApplicationsOfOutcomeEight. Source HeredityStageActivities.kt commit 1649e51095e23d3967c3b537944dcdf68804d4e3; route commits 83434e9aec7ea37f64513221e1f0f61fdc45ded5 and 37f244fd6f2dd6e63b9d6e60b325bfbb63051288; tests ad4c3bd1124a3d66a4baaddc12b75d70b6ebe275. Exact-head CI [48329984368](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48329984368) passed on `013e13e1dac0da872cf117ad2ad469426ccb77cf`: unit tests, debug APK build and artifact upload succeeded; artifact ID `16299320745`, size 20,867,319 bytes. This is stage implementation and traceability evidence, not independent academic sign-off. The verification-record refresh itself still requires exact-head CI.


## Genetic-counselling Project-stage case study — 9 December 2026

The D2 statement audit found that outcome o9 (marriage counselling, sickle-cell anaemia, blood groups and Rhesus factors) had direct concept checks, worked teaching, Context application and separate HbA/HbS, ABO and Rh(D) Virtual Lab models, but no assessed Project-stage case study integrating the strands. Added `GeneticCounsellingCaseStudyProject()` with a 20-mark rubric covering a labelled HbA/HbS cross and probabilities, ABO genotype limits, Rh(D) inheritance versus sensitisation, non-directive communication, consent/privacy, evidence and referral boundaries. The case is explicitly fictional/educational and must not recommend or judge relationships or substitute for laboratory testing and qualified counselling. Added a ninth Project verification question distinguishing ABO typing from haemoglobin-genotype testing. Regression tests check the rubric and verification item. This closes a Project-stage application gap for o9; it does not certify the full D2 syllabus or clinical counselling competence.

## Classroom progression-gate audit — 9 December 2026

The existing shared classroom progression helpers were audited against the Heredity route. `conceptsComplete` requires every mapped concept-check ID across all ten deep objectives (36 checks total); `isLessonStageUnlocked` requires every preceding stage to be complete; `hasPassedLessonMastery` uses a strict greater-than-80% threshold. Added three regression tests in `HeredityStageActivitiesTest.kt`: every objective remains incomplete when its final check is missing, all six stages remain sequential, and 80% fails while 81% passes. Test commit `eb93a8ff7424ba282a2d1e29a64591b2441959df`. Exact-head CI pending. This validates the shared gate logic, not device-level interaction or academic mastery.


### D2 Virtual Lab panels 13 and 14 — meiosis and trait classification (9 December 2026)

The D2 stage audit identified two opportunities for more direct interaction in the Virtual Lab.

- **Panel 13 — Meiosis & fertilisation:** a two-gene unlinked AaBb model explains DNA replication, homologous pairing, independent orientation at metaphase I, homologous separation in meiosis I, sister-chromatid separation in meiosis II, and formation of AB, Ab, aB and ab gametes. Learners select an ovum and sperm and inspect the resulting zygote genotype. The model explicitly does not animate chromosome movement or calculate linked-gene recombination frequencies/crossing-over positions.
- **Panel 14 — Trait classification:** six interactive cases ask learners to classify ABO blood group and pea seed shape as inherited, scars and learned language as acquired, adult height as multifactorial, and training-related muscle change as acquired. Each response receives an explanation; the learner must classify all six cases before checking the score.
- Pure helpers: combineDihybridGametes() and evaluateHeredityTraitClassification().
- Regression tests: gamete combination/invalid notation; complete and incomplete trait responses; correct and incorrect classification scoring; panel registration.
- Source commits: 89d629f02d82f5e32a5e5af94796a4efc0d54d6f, 0b79345c893b3dc150b59eb731e77dffc82578a1. Test commits: 4dc2682216f8442ad7b879f4353857e0c273113e, 151ffc3857e9dbc840ffd09dd22d9ebd0b2609e4.
- Exact-head CI run [48344186642](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48344186642) is being retried on documentation head `49a669538baec2e9a2d8cd9bd1c6b9166bd68979` after Maven Central returned HTTP 429 during test-dependency resolution. The retry has not yet completed; no APK artifact is claimed. D2 remains IN DEVELOPMENT pending the completed statement-level audit, independent Biology review, current WAEC primary-syllabus verification, rights validation and physical-device acceptance.


## D2 statement-to-stage reconciliation — 9 December 2026

The crosswalk's eleven outcome rows have been refreshed to include the current activity inventory. Outcome 1 now records Virtual Lab panel 14 (inherited, acquired and multifactorial trait classification). Outcomes 3–4 record panel 13 (meiosis, gamete formation and random fertilisation), with the limitation that this simplified unlinked AaBb model does not animate chromosome movement or calculate linked-gene recombination frequency. Outcome 8 records the two distinct evidence-review panels and the GMO/gene-therapy Project tracks.

Current D2 stage inventory:
- **Concepts:** ten lesson objectives, 22 teaching points, 36 unique concept checks and 108 option-specific distractor explanations. Every teaching point has at least one explicitly indexed check; all checks are required for Concepts completion.
- **Examples:** all 22 existing worked examples are surfaced in the separate Examples stage with examination-focus notes.
- **Context:** twelve interactive cases cover all eleven local D2 outcome keys; GMO and gene therapy are separate cases under outcome 8.
- **Virtual Lab:** fourteen panels, including panel 13 (meiosis/fertilisation) and panel 14 (trait classification).
- **Project:** five assessed tracks — breeding programme, recombinant medical products, GMO biosafety, gene therapy and genetic counselling. Rubrics and verification checks are tracked separately; a project is not claimed for every outcome where a distinct assessed project is not pedagogically necessary.
- **Quiz:** 45 original JAMB practice items map to all eleven outcome keys. Outcomes 3 and 4 now include four additional direct items on meiotic allele segregation, crossing over, independent-assortment gamete types and zygote formation; outcome 5 retains its four additional direct data-analysis items. Mapping counts are not equivalent to full examination-depth coverage or independent academic sign-off.

The crosswalk and registry now reflect the current 14-panel/five-project inventory. Exact-head CI retry is pending after a transient Maven Central HTTP 429; no new technical verification or APK artifact is claimed until that run succeeds. D2 remains IN DEVELOPMENT.

## D2 outcome 5 — cross-breeding data-analysis assessment extension

The statement audit found that the earlier five items mapped to outcome 5 were weighted toward genotype/phenotype ratios; only one presented observed offspring data for interpretation. Four original questions have been added to the existing Heredity quiz bank:
- bio-her-038: compare observed F2 counts with a 3:1 expectation and interpret sampling variation cautiously.
- bio-her-039: calculate expected dominant and recessive counts from a stated 3:1 ratio and sample size.
- bio-her-040: compare two labelled replicate cobs and pooled offspring counts without treating a model ratio as universal proof.
- bio-her-041: identify the need for common growing conditions, randomisation, replication and traceable parentage to reduce environmental confounding.

All four items map directly to JAMB D2 outcome 5 and contain a correct-answer explanation plus a distinct explanation for each distractor. The outcome 5 bank now has nine items: four supporting cross/genotype-ratio questions and five direct data-analysis questions when the earlier direct item bio-her-023 is included. The total Heredity bank is 41; the complete Biology bank is 324 with 81 correct answers at each option position.

The new data items were committed in BiologyQuestionBank.kt (d8dbfae14ff3712e34f96a0dbb744e69561122f2) and mapping/balance regression assertions in BiologyQuestionBankTest.kt (1f80d989cad5ce3500f99326b013c3dabe3d9273). A separate failing assertion in the new trait-classification test had expected three inherited/two acquired cases, but the six defined cases actually contain two inherited, three acquired and one multifactorial case; the regression assertion was corrected without changing the educational case data (4be72639881fa8826591bad61f48868ee2466f55). Exact-head CI is pending.

## D2 outcomes 3–4 — meiosis, segregation and fertilisation assessment extension

The statement-level audit found that the previous outcome 3/4 assessment contained only two direct questions per outcome. The four-item extension adds:
- bio-her-042 (o3): one allele from an allelic pair enters each normal haploid gamete.
- bio-her-043 (o3): crossing over occurs between non-sister chromatids of homologous chromosomes during prophase I; it is not fertilisation.
- bio-her-044 (o4): identify AB, Ab, aB and ab as the four expected gamete types from an unlinked AaBb parent under the stated equal-viability assumptions.
- bio-her-045 (o4): combine Ab and aB gametes locus by locus to derive the AaBb zygote.

The panel 13 simulation remains a simplified independent-assortment/random-union model; it does not simulate chromosome movement or linked-gene recombination frequencies. The new questions extend assessment without claiming those limits have been modelled.

Question-bank totals are now 45 Heredity items and 328 Biology items. Outcome counts: o1=3, o2=5, o3=4, o4=4, o5=9, o6=2, o7=2, o8=2, o9=4, o10=4, o11=6. The complete Biology bank's correct-answer positions remain balanced at A=82, B=82, C=82 and D=82. Exact-head CI is pending.


## D2 outcomes 6–7 — crop/livestock improvement and inbreeding/outbreeding assessment extension

The outcome-by-outcome quiz audit found that outcomes 6 and 7 each had only two directly mapped practice items, with the o6 questions both centred on multi-generation selection and the o7 questions both providing broad comparison statements. Four original questions extend the distinct application contexts:

- `bio-her-046` (o6): combines heat tolerance and milk yield through documented livestock cross-breeding, offspring records and comparable local trials.
- `bio-her-047` (o6): evaluates parent animals using replicated offspring growth/health evidence, parentage and environmental records rather than appearance alone.
- `bio-her-048` (o7): responds to increased recessive disorders and reduced fertility in a closed herd through carefully planned, evaluated outcrossing rather than assuming unrelatedness guarantees health.
- `bio-her-049` (o7): explains how repeated self-pollination can increase homozygosity and help establish uniform plant lines while exposing harmful recessive alleles.

The existing breeding Project remains the extended independent application: it captures individual offspring observations, replicate labels and environmental conditions, calculates pooled/replicate/environment summaries, compares observed and expected proportions, and uses the 26-mark rubric. The existing Breeding risk Virtual Lab remains a specified-genotype model and explicitly avoids treating unrelatedness as proof of an AA genotype. No duplicate Project or Lab was created.

The Heredity bank now contains 51 mapped items; o6, o7 and o8 each have four direct questions. Outcome 8 items now assess GMO biosafety, somatic gene therapy, evidence quality for a therapy trial and germline/intergenerational ethics. The whole Biology bank contains 334 questions, with A=84, B=84, C=83 and D=83. Exact-head CI for the current source/test/documentation head is pending; no new APK or device acceptance is claimed. Status remains IN DEVELOPMENT.


### D2 outcome 8 — gene-therapy evidence and germline ethics assessment extension (9 December 2026)

The outcome 8 stage audit confirmed that the lesson already had distinct teaching on genetic engineering/GMOs and gene therapy, three concept checks, separate GMO biosafety and gene-therapy evidence-review Virtual Lab panels, separate 20-mark GMO and gene-therapy Project case studies, and separate Context cases. No additional lab or Project was needed. The remaining assessment gap was quiz depth: only two directly mapped items covered the broad outcome.

- `bio-her-050`: asks learners to evaluate a short-term increase in a target protein using evidence on target-cell delivery/specificity, intended effect, immune and off-target effects, durability and follow-up. It explicitly rejects treating an early biomarker change as proof of a permanent cure.
- `bio-her-051`: distinguishes heritable germline modification from somatic therapy and assesses intergenerational safety, consent and oversight.
- Both items map only to `jamb-bio-d2-o8`, include a worked correct-answer explanation and three option-specific distractor explanations, and are covered by `heredityOutcomeEightAssessesGmoBiosafetyGeneTherapyEvidenceAndGermlineEthics`.
- Outcome 8 now has four direct quiz items: `bio-her-026`, `-027`, `-050`, `-051`. D2 bank totals 51; outcome counts o1=3, o2=5, o3=4, o4=4, o5=9, o6=4, o7=4, o8=4, o9=4, o10=4, o11=6. Whole Biology bank 334; answer-key positions A=84, B=84, C=83, D=83.
- Source `e276b52b4b0a32c233323c040f064a5654649516`; focused test `bb88f8a8d47b197a05b191bb63bf0c45e489763c`; aggregate count `f9e36cdab53c591df48d00012e2fe4139134ee3a`. Exact-head CI is pending.


### D2 outcomes 9–10 stage-evidence audit — 9 December 2026

- **Outcome 9 (medical genetics and counselling):** Existing teaching distinguishes HbAS trait from HbSS disease and states the limits of the simplified HbA/HbS model; the ABO model teaches codominance and compatible genotypes; the Rh(D) model distinguishes inheritance from maternal sensitisation and antenatal care. Three interactive models (HbA/HbS, ABO and Rh(D)) have dedicated tests for parental crosses, possible outcomes and probability totals. Four mapped Quiz items cover HbSS probability, the limits of ABO/Rh(D) results for inferring haemoglobin genotype, ABO group-B genotypes and Rh(D) sensitisation. The 20-mark genetic-counselling Project includes a labelled cross, per-conception probabilities, ABO interpretation, Rh(D) inheritance versus sensitisation, non-directive communication, privacy/consent and source/referral limitations; a separate project-verification question checks ABO typing versus haemoglobin testing. No additional Lab or Project was justified by this audit.
- **Outcome 10 (recombinant medical products):** Existing teaching explains insulin expression, recovery, processing, purification and batch quality control, plus the roles of interferons and therapeutic enzymes. The Virtual Lab has product-specific profiles and five production stages for insulin, interferon and enzyme products; tests check product roles, host considerations, quality attributes and production stages. The 20-mark case-study Project requires host selection, expression, recovery, processing/purification, identity/activity/potency/purity/safety checks and evidence limitations. Four mapped Quiz items cover insulin production, insulin batch quality, interferons and therapeutic enzymes. No duplicate activity was created.
- These are repository evidence audits, not independent academic sign-off. Outcome 11 remains the next active syllabus audit.


## 2026-12-09 — WAEC Heredity supplemental activity route

- Added `bio-heredity` to `WaecBiologyActivityRoutes.supportedTopicIds` and routed it to `WaecHereditySupplementalActivity()` through the existing Biology Virtual Lab supplemental hook in `LearningCatalog.kt`.
- The new WAEC-focused card has three distinct exercises:
  - **Mendelian crosses:** monohybrid F2, dihybrid F2, test cross and back cross, with assumptions, answer structure and an 8-mark marking guide.
  - **Linkage:** enter combined parental and recombinant offspring counts; calculate recombination frequency and interpret linkage, near-50% results and invalid data.
  - **Root-tip practical:** record interphase/prophase/metaphase/anaphase/telophase counts; reuse the existing mitotic-index calculation; provide microscope procedure, observation/drawing guidance, safety and a 6-mark marking guide.
- Pure calculation helpers `summariseLinkageFrequency()` and `summariseRootTipMitoticIndex()` are covered for valid and invalid inputs. Linkage tests cover a 16% example, a near-50% result and a >50% data-quality warning. Root-tip tests verify a 60% mitotic index from 100 observed cells and reject negative, empty and zero-total inputs. The WAEC route exact-set regression includes `bio-heredity`.
- These are original WAEC-style exercises, not reproduced past-paper questions. They are a learning aid for the provisional WAEC crosswalk and do not change the eleven JAMB D2 outcomes or the 51-item JAMB question-bank count.
- Source: `869c38cd8b1873078b58161fb2bd40b90837c4b5`; route: `c5178a33648b1116e49527aedfca091d90e2a6d7`; route test: `e794203f184eeb7625f1504dfe2e9435f657cd3a`; calculation tests: `6c478339b5ad6f328d2768be1a7e3262668e9acb`. Exact-head CI remains pending.

### WAEC practical calculation detail — 9 December 2026

- Linkage model: `recombination frequency = (recombinant offspring / total offspring) × 100`. The interactive example uses 84 parental and 16 recombinant offspring to give 16%. A result above 50% is flagged for review of phenotype classification/data because this simple two-locus recombination-frequency model is not interpreted above 50%; it is not silently capped.
- Root-tip practical: mitotic index is calculated as `(prophase + metaphase + anaphase + telophase cells) / total cells observed × 100`. The default simulated count (40 interphase, 25 prophase, 15 metaphase, 10 anaphase, 10 telophase) gives 60/100 = 60%. The student is asked to identify the meristem, observe a prepared stained slide, classify visible chromosome stages, record counts, draw a representative cell and report the denominator.
- WAEC extension only. It does not add JAMB D2 outcomes or questions and remains provisional pending verification against the current WAEC-issued Biology syllabus and practical requirements.

### Outcome 11 and WAEC source-scope audit — 9 December 2026

- JAMB D2 outcome 11 is already covered by six mapped assessment items: `bio-her-009`, `-011`, `-012`, `-013`, `-014` and `-030`. These assess XX/XY sex determination, hemizygosity, paternal X-to-daughter/Y-to-son transmission, carrier-mother inheritance, conditional versus overall affected-child probability, and an affected father's transmission pattern.
- The canonical teaching content distinguishes X-linked recessive inheritance from sex-influenced expression; it names haemophilia A and red-green colour-vision deficiency as standard X-linked examples and treats common pattern baldness as usually sex-influenced and often polygenic, rather than a simple X-linked recessive trait.
- `XLinkedInheritanceSimulation` models all three maternal genotypes against both paternal genotypes. Tests check all six crosses, four combinations and 100% totals, plus the carrier-mother/ unaffected-father, affected-mother/unaffected-father and unaffected-mother/affected-father cases.
- WAEC source check: the official WAEC Nigeria 2026 timetable confirms Biology Paper 3 practical examination, but the official WAEC website did not yield a current Biology syllabus PDF during this audit. The accessible detailed harmonised syllabus is an older third-party mirror, not an official current source. It lists prepared chromosome slides including onion/lily root tips, Mendel monohybrid/dihybrid work, linkage/sex determination/sex-linked characters and cross-breeding data; it explicitly says computation of genetic probability is not required. Accordingly, the new recombination-frequency and mitotic-index calculators are now labelled optional enrichment, not confirmed WAEC requirements. Do not certify the WAEC strand until a current WAEC-issued syllabus is checked.

### Duplicate-prevention correction — 9 December 2026

A source audit confirmed that the onion/lily root-tip observation, stage-count input and mitotic-index helper already existed in the canonical Heredity Virtual Lab in `HeredityLearningActivities.kt`. The new WAEC supplemental card therefore does not create a second root-tip practical; it points learners to the existing activity. The only new WAEC supplemental interactive content is Mendelian cross interpretation and the optional linkage-data calculator. The existing mitotic-index calculation is explicitly labelled enrichment, not a confirmed WAEC requirement. This correction preserves one owner for the practical and calculation.


### WAEC structured theory practice — 9 December 2026

- Added `HeredityWaecTheoryPractice()` to the Heredity Quiz stage, alongside the existing JAMB `ObjectivePracticePanel` and main lesson assessment. The six original structured tasks cover Mendel's monohybrid experiment, dihybrid crosses, test crosses, linkage/crossing over, X-linked characters and prepared root-tip chromosome observation.
- Every task has a declared mark total and point-by-point marking guide. Students write and save their response locally before revealing the guide. The guide is explicitly a MeritPrep learning aid, not an official WAEC mark scheme.
- The tasks avoid claiming formal genetic-probability calculation as a WAEC requirement. The separate recombination-frequency calculator remains optional enrichment pending primary-syllabus verification. The existing root-tip slide/drawing/counting practical is reused, not duplicated.
- Source commit: `d7547a103c70b6b1bb8dc69775d6a96d7f662627`; Quiz-stage route: `e3148dcc31413e1ec049202e1bf317fe9b2f75b8`; assessment tests: `d04d0af0e375c46eb46725fc63daf4f9cea448a5`. Exact-head CI pending after the latest documentation commit.
