# MeritPrep 2.0 — Master Development and Completion Register

**Register version:** 1.0  
**Baseline reviewed:** 7 December 2026  
**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Baseline branch head:** `5ed0c05fec6f250bb6ed21ef99151e1343660893`  
**Related pull request:** [PR #6 — Expand JAMB lessons to objective-by-objective syllabus depth](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**Register status:** Initial baseline; must be updated after every implementation or verification batch.

> This is the central progress index, not a replacement for the academic standards, official syllabuses, subject crosswalks, source code, tests or per-run release checklist. A status is only as strong as its linked evidence. An existing lesson, topic count, question count or passing unit test does not by itself prove syllabus mastery.

## 1. How to use this register

At the beginning of every development run:

1. Read `AGENTS.md`, this register, `LESSON_DEVELOPMENT_REGISTRY.md`, `ACADEMIC_LESSON_MASTERY_STANDARD.md`, `LESSON_RELEASE_CHECKLIST.md` and `OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`.
2. Confirm the active branch and exact head commit. Do not assume the baseline above is still current.
3. Read the relevant subject's JAMB and WAEC crosswalks, curriculum map, implementation and tests before editing.
4. Select the highest-priority evidenced gap below. Check that it has not already been resolved by a later commit.
5. Implement a coherent learning slice and add/update automated tests.
6. Complete the release checklist for the work touched, including evidence and unresolved failures.
7. Update this register in the same development batch. Record commit, CI run, artifact and review evidence only after verifying them.
8. Never mark a requirement complete based only on planned work, an authored heading, a lesson catalogue entry or an unverified test run.

### Status vocabulary

| Status | Meaning |
|---|---|
| NOT AUDITED | No adequate inspection/evidence yet. |
| GAP | Inspected; a requirement is missing or materially deficient. |
| IN DEVELOPMENT | Work has started but acceptance evidence is incomplete. |
| IMPLEMENTED | Content or functionality exists in source; academic/release verification may still be pending. |
| ASSESSED | Relevant assessment evidence exists and has been checked against the requirement; this does not imply independent academic approval. |
| MASTERY-READY | Teaching, practice, assessment and remediation meet the documented standard for the mapped requirement. |
| VERIFIED | Evidence has been checked against the current authoritative syllabus and all required technical/academic gates; reviewer and date are recorded. |
| BLOCKED | Progress depends on an external source, decision, device, reviewer or other unavailable prerequisite. |
| N/A | Not relevant, with a written reason. |

Use one status per requirement. Where a requirement has several syllabus statements, track each statement separately in its subject crosswalk. This register summarises; it must not hide statement-level gaps.

## 2. Governing documents and evidence hierarchy

| Document / evidence | Role | Rule |
|---|---|---|
| `AGENTS.md` | Mandatory repository and workflow instructions | Governs every run. |

| `AI_START_HERE.md` | Universal onboarding and repository-discovery entry point for any AI assistant or developer, including new sessions without prior context | Mandatory first-session bootstrap; follow its discovery sequence and all referenced documents. |
| `CLAUDE.md` / `GEMINI.md` | Tool-specific pointers to the universal project instructions | Convenience entry points only; `AI_START_HERE.md` remains canonical. |
| `docs/LESSON_DEVELOPMENT_REGISTRY.md` | Stable lesson IDs, lesson-by-lesson inventory, status model, duplicate/overwrite safeguards and change history | Mandatory before modifying any lesson; update after every lesson-level change. |
| `docs/MASTER_PRODUCT_SPEC.md` | Product requirements baseline | Defines agreed product scope. |
| `docs/ACADEMIC_LESSON_MASTERY_STANDARD.md` | Teaching, practical, assessment and mastery acceptance standard | Mandatory academic acceptance criteria. |
| `docs/LESSON_RELEASE_CHECKLIST.md` | Per-run/per-lesson release evidence | Complete for every touched batch. |
| `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md` | Exam-board source authority, versions and verification limits | Official current syllabus is the source of truth. |
| Subject JAMB/WAEC crosswalks | Statement-to-lesson traceability | Inspect before editing; keep statement-level statuses current. |
| Subject curriculum/coverage maps | Course organisation and topic inventory | Supporting map; not a substitute for official statement-level traceability. |
| `docs/ACADEMIC_CONTENT_STANDARD.md` and `docs/ACADEMIC_REVIEW_CHECKLIST.md` | Provenance, review and approval | Required before academic sign-off. |
| Source code and automated tests | Implementation and regression evidence | Tests prove only what they actually assert. |
| GitHub Actions run and artifact | CI/build evidence | Record exact commit and successful run; never infer pass from in-progress. |
| Physical-device test record | Real-device usability evidence | Do not claim device testing without an actual test record. |

### Core academic acceptance

For every official syllabus statement, the subject crosswalk must identify: exact wording/source/version; topic and unique internal lesson ID; prerequisites and measurable outcomes; explanation and worked examples; diagram/animation/model; activity or justified N/A; practical skill and safety where relevant; JAMB objective and WAEC theory/practical assessment; misconceptions/remediation/retrieval; evidence, reviewer, status and last review date.

A requirement cannot be called complete until it has the evidence required by the mastery standard. WAEC secondary-hosted copies remain provisional until checked against a direct current WAEC source.

## 3. Project-wide status

| Workstream | Current baseline | Status | Remaining acceptance work |
|---|---|---|---|
| Product scope and architecture | Master product specification and app interaction documents exist; Kotlin/Jetpack Compose architecture is established. | IMPLEMENTED | Continue regression checks; preserve existing navigation, persistence and subject scope. |
| Android foundation and CI | Debug build and CI workflows exist; previous baseline CI pass is documented in PR history. | IMPLEMENTED | Verify CI for each new head; inspect latest run before claiming current pass. |
| JAMB syllabus sources | Official IBASS Biology, Chemistry and Physics source PDFs are recorded in source register. | IN DEVELOPMENT | Verify current versions and map every statement, not only topic titles/counts. |
| WAEC syllabus sources | Official WAEC information pages are recorded; current direct subject PDFs were not located in the source-register review. | BLOCKED | Obtain/verify current direct WAEC syllabus documents for each subject; until then mark derived crosswalks provisional. |
| Biology course | Significant deep-content work exists; details in Section 4. | IN DEVELOPMENT | Complete statement-level mapping, remaining content/assessment gaps, practical audit, independent review and device verification. |
| Chemistry course | JAMB topic map and provisional WAEC mapping exist; starter course implementation exists. | IN DEVELOPMENT | Verify every official statement, deepen lessons, practical work, assessments and media; resolve WAEC source blocker. |
| Physics course | JAMB topic map and provisional WAEC mapping exist; starter course implementation and practical specification exist. | IN DEVELOPMENT | Verify every official statement, deepen lessons, practical work, assessments and media; resolve WAEC source blocker. |
| Mathematics | `MATHEMATICS_CURRICULUM_AND_COVERAGE_MAP.md` exists. | NOT AUDITED | Confirm official JAMB/WAEC source documents, statement-level crosswalks, implementation depth and assessments. |
| Other JAMB/WAEC subjects | No complete inventory/crosswalk evidence established in this baseline. | NOT AUDITED | Inventory all required subjects from current official examination requirements; create source register entries and crosswalks before claiming scope coverage. |
| Science media and virtual labs | Media standard and guided investigation standard exist; selected resources and prototypes are documented in roadmap. | IN DEVELOPMENT | Topic-by-topic media audit, model validation, licence review, offline fallback and practical competency checks. |
| Examination assessment | Biology objective/theory/practical-style resources and CBT prototypes exist. | IN DEVELOPMENT | Trace assessments to every syllabus statement; validate question quality, marking logic, provenance and skill coverage. |
| Academic approval | Review standards/checklists exist; independent subject review is pending. | BLOCKED | Obtain qualified independent review and record reviewer, date, findings and resolution. |
| Release/device acceptance | Automated checks and debug build workflows exist. | IN DEVELOPMENT | Verify latest CI, install exact artifact, test supported phone/tablet layouts and record defects/results. |
| Governance, privacy and persistence | Governance policy, database and privacy documents exist; roadmap notes some governance integration is incomplete. | IN DEVELOPMENT | Audit publishing/storage integration, migrations, data handling, offline behaviour, backup/sync and privacy controls. |

## 4. Biology detailed baseline

### 4.1 Deep-content units recorded in PR #6

The current PR description records 16 substantially developed JAMB Biology units:

1. Living Organisms and Cell Organisation
2. Evolution and Classification
3. Structural, Functional and Behavioural Adaptation
4. Plant and Mammalian Internal Structure
5. Nutrition
6. Transport
7. Respiration
8. Excretion and Osmoregulation
9. Support and Movement
10. Reproduction
11. Growth and Seed Germination
12. Coordination, Sense Organs and Homeostasis
13. Ecological Factors Affecting Organism Distribution
14. Symbiotic Interactions, Energy Flow and Nutrient Cycling
15. Natural Habitats
16. Nigerian Biomes

The PR records **99 objective blocks and 326 concept checks** for this deep-content batch. These are source-level counts, not proof of complete syllabus coverage. Some mapped Biology topic IDs (including populations, soil, environment, variation, heredity, biotechnology and evolution subareas) are included in broader cross-unit quality audits or other lesson structures; do not assume they are absent or complete without inspecting the actual crosswalk and source.

### 4.2 Biology status by audit area

| Audit area | Baseline status | Evidence / next action |
|---|---|---|
| JAMB source | IMPLEMENTED | Official IBASS Biology PDF is recorded in source register. Reconfirm current source/version during next full syllabus audit. |
| JAMB statement crosswalk | IN DEVELOPMENT | Read `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; verify each statement against the current PDF and implementation. |
| WAEC source | BLOCKED | Current direct WAEC PDF not verified in source register. Third-party copy is provisional only. |
| WAEC Nigerian crosswalk | IN DEVELOPMENT | `WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md`; retain provisional status pending direct-source verification. |
| Deep lessons | IMPLEMENTED | 16 deep units, 99 objective blocks and 326 checks are recorded in PR #6. Audit all objective teaching-point mappings and remaining topic coverage. |
| Concept-check delivery | IN DEVELOPMENT | Inline checks are mapped in selected units; PR description says other units still use objective-end checks. Complete teaching-point mapping and feedback quality across all applicable units. |
| Interactive activities | IMPLEMENTED | Several labs, projects and interactive investigations exist. Verify scientific completeness and avoid counting prototypes as full practical competence. |
| WAEC practical competence | IN DEVELOPMENT | Audit microscopy, biological drawings, food tests, specimen handling/identification, growth/reproduction experiments, ecology sampling, data tables, graphs, calculations, evaluation and safety. |
| Objective/theory assessment | IN DEVELOPMENT | Validate statement-level coverage, question provenance, answer rationales, distractors and theory marking points. The `bio-environment` lesson's 48 short mapped wrong-option explanations were expanded; the cross-unit feedback suite passed in [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647). Current-head verification is required after subsequent lesson changes. |
| Academic review | BLOCKED | Independent subject-specialist review pending. |
| Device acceptance | BLOCKED | Physical-device layout/interaction testing remains outstanding. |

### 4.3 Biology topic-level audit priorities

These are **audit priorities**, not assertions that no lesson exists:

- Ecology of Populations — active content extension against JAMB C5: 15 teaching points and 24 checks now cover human population change/overcrowding, competition/niche differentiation, biotic–abiotic interactions, succession/climax and WAEC dominance; full practical, syllabus and academic audit remains open.
- Soil Ecology — six objectives, 12 teaching points and 18 checks; native soil-water lab and guided investigation mapped; 26-mark conservation field project and topic-specific verification added; duplicate lab presentation removed. Detailed record: `docs/lesson-registry/biology/bio-soil.md`. CI [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) passed unit tests, debug APK build and artifact upload. WAEC primary-source verification, academic review and device acceptance remain open.
- Humans and the Environment — eight lesson objective blocks (seven mapped to verified JAMB C7 statements plus one supplementary drug-abuse block), 18 teaching points and 40 checks (120 mapped distractor explanations). Official C7 teaching now covers named endemic/transmissible diseases, health-agency roles, pollution controls, conservation bodies, desertification and Nigerian protected-area locations. Drug abuse remains supplementary because it is absent from the currently verified official IBASS PDF. Transmission-chain virtual lab, pollution explorer and 26-mark community environmental-health project are retained. Detailed record: `docs/lesson-registry/biology/bio-environment.md`; statement-level matrix: `docs/lesson-registry/biology/bio-environment-c7-matrix.md` (several specific assessment gaps remain). Earlier project/symptom CI [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed all stages; latest 40-check/120-explanation CI [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890) passed unit tests, debug APK build and artifact upload. Statement-to-assessment evidence review, WAEC primary-source verification, academic review and device acceptance remain open.
- Variation in Populations — six objectives, 12 teaching points and 18 checks; the frequency lab now builds class-frequency distributions and displays frequency bars; the plant-variation field project has a 26-mark rubric and three topic-specific checks. Detailed record: `docs/lesson-registry/biology/bio-variation.md`. The Variation code batch passed all CI stages in [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890); D1 statement review, WAEC primary-source verification, academic review and device acceptance remain open.
- Heredity and Genetics — 10 lesson objectives across JAMB D2 plus separately labelled WAEC/advanced strands, 22 teaching points and 23 checks (69 mapped distractor explanations); six-panel inheritance/DNA/maize lab; breeding project with expected-versus-observed percentage analysis, 26-mark rubric and three topic-specific checks. Detailed record: `docs/lesson-registry/biology/bio-heredity.md`. JAMB D2 statement review, WAEC primary-source verification, academic review and device acceptance remain open.
- Biotechnology — six objectives, 12 teaching points and 24 checks (72 mapped distractor explanations); yeast-fermentation rate Virtual Lab and 26-mark industry-design project with topic-specific verification. Direct JAMB D3 applications are separated from WAEC industrial/fuel extensions. Detailed record: `docs/lesson-registry/biology/bio-biotechnology.md`. JAMB statement review, WAEC primary-source verification, academic review and device acceptance remain open.
- Evolutionary Theories
- Evidence of Evolution

For each, inspect the exact official statement, internal topic/lesson IDs, lesson depth, teaching-point checks, activity, JAMB/WAEC assessments and practical relevance. Update the crosswalk with evidence before changing status.

### 4.4 Biology progression and classroom experience

The current lesson progression implementation includes the ordered learning pillars:

**Concepts → Examples → Context → Virtual Lab → Project → Quiz**

The PR records objective completion gates, sequential pillar unlocks, a quiz threshold strictly greater than 80%, next-lesson locking until completion, objective navigation scrolling, a compacting header and removal of duplicated external-media content. Automated tests cover several of these behaviours.

Status: IMPLEMENTED in source with automated coverage recorded. Physical-device usability and regression verification remain outstanding.

## 5. Chemistry, Physics and Mathematics

### Chemistry
- JAMB crosswalk: `JAMB_CHEMISTRY_STATEMENT_CROSSWALK.md`.
- WAEC mapping: `WAEC_CHEMISTRY_PROVISIONAL_CROSSWALK.md` and `WAEC_CHEMISTRY_COVERAGE_MAP.md`.
- JAMB source register records an official IBASS Chemistry PDF and 18 numbered syllabus topics; the 18-to-18 topic count is explicitly not statement-level completeness.
- Roadmap records starter content and introductory concentration simulation, but not a complete course.
- Next: verify current source; audit each statement; develop particle-symbolic-macroscopic explanations, worked mole/calculation examples, safe qualitative analysis, titration and other syllabus practicals; map objective/theory/practical assessment; test and review.

**Current status: IN DEVELOPMENT.** WAEC primary-source verification and independent academic approval remain blockers.

### Physics
- JAMB crosswalk: `JAMB_PHYSICS_STATEMENT_CROSSWALK.md`.
- WAEC mapping: `WAEC_PHYSICS_PROVISIONAL_CROSSWALK.md`.
- Additional documents: `PHYSICS_CURRICULUM_AND_COVERAGE_MAP.md`, `WAEC_PHYSICS_PRACTICAL_SPEC.md`.
- JAMB source register records an official IBASS Physics PDF and a 39-topic ordered map assembled from the base syllabus and five course-extension files. Topic count is not statement-level completeness.
- Roadmap records introductory Ohm's law simulation; a complete Physics practical and teaching suite is not established by that prototype.
- Next: verify each statement and topic placement; build stepwise mathematical foundations, diagrams, worked calculations, graphs and practical investigations; assess units, measurement, uncertainty, apparatus, gradients and evaluation.

**Current status: IN DEVELOPMENT.** WAEC primary-source verification and independent academic approval remain blockers.

### Mathematics
- Existing map: `MATHEMATICS_CURRICULUM_AND_COVERAGE_MAP.md`.
- No verified statement-level JAMB/WAEC crosswalk or full implementation inventory is established in this baseline.
- Next: confirm current official sources and required scope; build separate JAMB/WAEC statement-level mappings; audit lessons, worked solutions, practice and remediation.

**Current status: NOT AUDITED.**

## 6. Cross-subject media, practical and assessment gates

These requirements apply to every subject where relevant:

- Every syllabus topic is audited for purposeful diagrams, animations, GIF sequences, interactive models, simulations and practical activities.
- Every asset has source, creator, licence/terms, attribution, allowed use, review status, size and offline availability recorded.
- External links are supplementary; core learning has an offline explanation and approved fallback.
- Each virtual lab follows the relevant parts of the guided investigation standard: briefing, apparatus, safety, variables, method, prediction, execution, observations, repeats, data tables, graphs, calculations, interpretation, evidence-based conclusion, evaluation and assessment.
- Simulated data and model limitations are labelled. Outputs are not represented as physical measurements.
- Each syllabus statement has the appropriate JAMB objective and WAEC theory/practical assessment evidence, with feedback, marking logic and remediation.
- A prototype, interactive control or external link is not sufficient evidence of practical mastery.

Current project status: IN DEVELOPMENT. The roadmap records selected Biology, Chemistry and Physics prototypes and a curated external resource collection; it does not establish complete topic-by-topic coverage.

## 7. Technical and product acceptance gates

Track these independently from academic coverage:

- Kotlin/Jetpack Compose architecture preserved.
- Existing navigation, database schema and migrations remain compatible.
- Learner progress, assessment sessions and offline functionality persist correctly.
- Lesson progression and mastery gates behave as specified.
- Responsive phone/tablet layouts remain usable; accessibility and readable scientific notation are checked.
- Calculations and simulation engines have tests for normal, boundary, invalid and non-finite inputs.
- No crash, regression, data loss, broken navigation or incorrect assessment routing.
- Android unit tests and debug APK build pass on the exact commit under review.
- CI artifact exists for that exact run before an APK link is reported.
- Physical-device installation and interaction results are recorded separately.
- Privacy, security, data retention, permissions and content governance are reviewed.

Known historical device context: a Huawei JNY-LX1 running Android 10 reported a scientific-notation regex crash in an earlier alpha build. The PR history records a regex correction; do not assume that historical defect is still present or fully resolved without current regression evidence and device testing.

## 8. Current working queue

Re-evaluate this queue against the latest branch before starting. The first item is not automatically the next task if newer evidence has changed the state.

| Priority | Task | Completion evidence |
|---|---|---|
| COMPLETE | Cross-unit Biology distractor-feedback audit verified on the current code batch. | Corrected the original `bio-environment-02` and `bio-environment-03` explanations and expanded 48 additional short wrong-option explanations in `bio-environment`. The cross-unit feedback suite passed in [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647). The subsequent Soil Ecology batch also passed all unit tests, debug APK build and artifact upload in [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100), on code commit `715a05e16f69512cda1c3e9b465a1e32887dfc43`. The `MeritPrep-debug-apk` artifact was uploaded. Reopen only if a later code change breaks this test gate. |
| P0 | Establish a complete statement-level Biology JAMB audit. | Each current official statement has a mapped lesson, outcomes, teaching/visual/activity/assessment evidence and status. |
| P0 | Resolve WAEC primary-source verification. | Current direct WAEC subject PDFs, versions, access dates and statement extraction recorded. |
| P1 | Complete Biology topic and practical audits. | Crosswalk gaps resolved or explicitly recorded; practical skills and assessment evidence mapped. |
| P1 | Extend statement-level audits to Chemistry and Physics. | Every current JAMB statement mapped; WAEC mappings updated once authoritative sources verified. |
| P1 | Establish Mathematics and remaining subject inventories. | Official sources, complete subject list, crosswalks and implementation status. |
| P1 | Complete media and virtual-practical audit across subjects. | Topic-level asset/activity map, rights evidence, scientific model validation and offline fallback. |
| P1 | Independent academic review. | Named qualified reviewers, dated findings, resolved corrections and approval records. |
| P1 | Device and release validation. | Exact APK installed and tested on target phone; responsive layout and interaction record; release checklist complete. |
| P2 | Complete governance/publishing integration and operational controls. | Provenance/approval checks enforced in publishing/storage workflows; privacy and persistence tests. |

## 9. Per-batch evidence log

Append a new entry after each coherent implementation or audit batch. Do not overwrite prior history.

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / evolution project commits `20ee4a02e528c34ba2b146bd6cd70c650a73c407`, `4b133064a9679acc0e1b4de6dd1a5f8f77b05c49`, `6e10c080480a6d0c0073e5e14b60b5e3a8de6d53`, tests `2a08a7a662ef64a97d0d9c4923ed38ec854e85f7`, `efcdb29a8550cb7d6f15f2e4843ebc8deee54369`; audits `0321d97bd5499f45688ea28e872075a45a657888`, `4898e8ab79038179cbd2754a72145d9dcf737c9c` | Added assessment rubrics and topic-specific project-verification checks to the E1 natural-selection investigation and E2 evidence-synthesis project. Existing E1 (24) and E2 (28) concept checks and separate lesson routes were preserved. | Current-head CI pending; branch also contains the Biotechnology project extension. | No current-head APK claim. | Independent Biology review, WAEC primary-source verification and physical-device acceptance remain open. | Verify CI and continue the remaining Biology lesson audits. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / Biotechnology project commits `446972aa26402b0dfce266d2d7aa4d7db4cff4ad`, `8f1a44e55efa6aa86e96563ecbf0552c43a9d6b4`, `84d3ec9d1dc7fc718d43d9d6ba952a4b2d009c88`, `e0433147c2a1c262be8d686265eb6f0f0dd4d8d1`; audit `01ddbca356c363602735382ce242d3eeb2a6bc61` | Added a visible 26-mark rubric and three topic-specific verification questions to the existing biotechnology industry-design project. The existing yeast fermentation-rate Virtual Lab is retained. The six objectives/12 points/24 checks remain unchanged; WAEC industrial and fuel content stays separately labelled from direct JAMB D3 coverage. | CI [47731690778](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731690778) passed unit tests, debug APK build and artifact upload. Subsequent Evolution project changes require their own current-head run. | No current-head APK claim. | WAEC primary-source verification, independent subject review and physical-device acceptance remain open. | Verify CI and continue the Biology syllabus audit. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / Heredity extension commits `fc7f0f87077fde61d2c626ef432070ec45a13c81`, `fc08cfeeeb9354097a407cbe1bbf0af87b4a0db0`, `aa09e729a089c8a2e85e3c4af36551706dc378b7`, `397a9070bfa8ac6fafce7e9a715015bf58b03ac0`, `5f6e200547a49344de250c6c903ac3d2785c2724`, nullable test correction `845db39c1e73516b749a6e30b4ea0a60cd212f28`; audit `c445410cd0f5a673810dc0bf386f2f108b2b340f` | Added observed-versus-expected breeding sample analysis, 26-mark rubric, three topic-specific project checks and exact lesson-coverage tests to the existing `bio-heredity` lesson. Existing 10 objectives, 22 teaching points and 23 checks remain; no new concept-check IDs. | CI [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890) passed unit tests, debug APK build and artifact upload for the Environment 40-check and Heredity changes. Subsequent Biotechnology changes require a new current-head run. | No current-head APK claim. | WAEC primary-source verification, independent Biology review and physical-device acceptance remain open. | Verify CI; complete D2 statement-to-assessment audit. |
| 2026-12-07 | `docs/lesson-registry/biology/bio-environment-c7-matrix.md` / `b1de30e991e199c4743503f649427d3aae2d44b0` | Created a statement-by-statement matrix for the official JAMB C7 objectives, mapping each to teaching points and assessment IDs, with explicit COVERED/PARTIAL status and closure work. Linked it from the lesson audit and registry. | Matrix review identified remaining direct-assessment gaps: meningitis/schistosomiasis, soil-pollution control, national health/environment ministry roles, some conservation-body activities, renewable/non-renewable conservation decisions and broader Nigerian protected-area coverage. | Documentation-only; no APK claim. | WAEC primary-source verification, subject-specialist review and device acceptance remain open. | Close matrix PARTIAL rows with targeted assessment additions, then rerun CI. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / C7 expansion `58ee81d631210453e29a079760779755eaafadfc`, further checks `3c53bda9ea373adbdb928be609357668a2c7fe6d`, syntax corrections `77d2888f016f7f94af97cccc861c52353f4a9ae7`, `bf86a8d8a3eed0e4c30216b8f0783a187a17afc6`, regression tests `5f5da6b76e372b229e0133a5ac43cd5f9176b525`, `b4bbe3130ab079571cb0ea561421934a2fd92378` | Expanded Humans and Environment to eight lesson objective blocks, 18 teaching points and 40 checks. Added named disease and transmission assessments, HIV transmission, health-agency responsibilities, pollution controls, conservation bodies, desertification and Nigerian protected-area locations. Drug abuse remains a separate supplementary block because it is absent from the currently verified official IBASS C7 PDF. Updated the JAMB crosswalk and per-lesson audit. | Static source audit: 8 objective blocks, 18 points, 40 unique check IDs, 120 mapped distractor explanations, all 18 point indices covered, and no mapped wrong-option feedback below 70 characters. CI [47730401701](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47730401701) failed Kotlin compilation because of a missing comma between checks in the disease objective; corrected in `9a87130fddba3dfbdb9db5893e580606826f5277`. Rerun [47730653217](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47730653217) has passed unit tests; debug APK build is in progress and artifact upload is pending. Do not treat static checks as a substitute for full CI. | No APK claim for expanded batch. | Independent Biology/public-health review, WAEC primary-source verification, phone/tablet/offline and physical-device checks remain open. | Verify CI, then build a C7 statement-to-teaching-to-assessment matrix and continue to the next Biology lesson. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / Variation implementation `67bafbe847cf0a47c8ed9c9c45e39b182d676b2a`, tests `e92f49a502a9ae7bbc09af656851c01295ddecbf`, `21e79b22a37607f598b782be0d4f22e99c359b64`, duplicate-test correction `a8ffd776f761a2f16c35d363e3cfe966a96c9d10`; audit `835314109e9e610bf61d999adc57005b481158ea`; crosswalks `756acc1dc0a9abd8620a4b0ddbcfafb103af1e2c`, `983ee0509485b49c547f7ad94d0d1629132c61b0` | Extended `bio-variation` with validated class-frequency distribution and visual frequency bars; added a 26-mark plant-variation project rubric and three topic-specific verification checks; created the lesson audit and updated JAMB D1/WAEC provisional crosswalks. Existing 18 lesson checks and IDs are unchanged. | Variation CI [47731174890](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47731174890) passed after duplicate-test cleanup; subsequent Biotechnology changes require a new current-head run. Environment-specific correction run [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed all stages. | No current Variation APK claim. | No independent academic review or physical-device evidence. WAEC source remains provisional. | Verify latest Variation CI; complete D1 statement review and classroom validation. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `ece69105b832fe9e2b87e1f20854a824e2df2f95`; audit correction `d056431afb7db8ffc00fa8185ff70950c1dd2b0c` | Added explicit environment lesson regression coverage for six objectives, 12 teaching points, 22 unique checks, 66 distractor explanations and complete point/check mapping. Corrected the lesson audit's stale 21-check count. Clarified that the current transect/quadrat guided-investigation profile assesses ecological distribution, not a human-health hazard investigation. | Prior environment project/symptom batch [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) passed unit tests, debug APK build and artifact upload. New regression-test commit requires a fresh CI result. | No APK claim for the new test commit. | JAMB statement-by-statement academic review, WAEC primary-source verification, independent review and device acceptance remain open. | Verify CI; then finish the C7 mapping and decide whether a dedicated public-health guided investigation is warranted rather than reusing the ecology transect. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / environment inventory correction `4f1b06cc3089af52fbfba2c0d2dceff365853e18`; crosswalk/registry/master count corrections `2693f915565d9f96537709568fa2d4a731042db1`, `e627c51a6023a6d05344d482cf48c1f378a3bc57`, `faa0cdad547a654c2d770b15fa7ea52ad37e4c83` | Reconciled the Humans and Environment source inventory: six objectives, 12 teaching points, 22 checks and 66 distractor explanations. Updated the lesson audit, registry, JAMB C7 crosswalk and master work queue to the source-verified count. | The current rerun [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) has passed unit tests; debug APK build is in progress and artifact upload is pending. | No new environment APK artifact yet. | No independent Biology/public-health review or physical-device evidence. | Verify the build and artifact upload; retain IN DEVELOPMENT status pending source, academic and device gates. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / environment extension commits `6459331739c2b4ab23021886d54e710923f27ded`, `c282ba5cbb96d13fa7af66d675e6bc07f3183e63`, `2c7a632aea69aa44d7f861136a2ca636c06acfe0`, `098c86313e989846803431d643f216c4e502bee9` | Expanded C7 disease-symptom teaching (malaria, cholera and pulmonary TB examples), added `bio-environment-22`, displayed the 26-mark rubric in the existing community-health project, and added a symptom regression test. Reused the canonical project-verification helper; duplicate helper/test attempts were removed before finalizing. | Previous Soil batch [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) passed all stages. Current environment extension CI [47729282798](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729282798) is in progress. | No current-head APK claim. | No independent academic review or physical-device evidence. WAEC source remains provisional. | Verify current CI; complete statement-level C7 review and external source verification. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / annotation correction `8ca7056c24dc0601ca46a7c69f339707cfd0c7da`; audit `0efd218d645f96cc15c35749c5e2854fbbee21ad`; registry `c9f9db4a1dc23f92ba291d2e44ae9bfdd2a8c021` | Recorded and corrected the first CI compile failure for the new environmental-health project verification. The pure question helper no longer carries `@Composable`; the UI verification function retains it. | First run [47729142415](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729142415) failed Kotlin compilation; corrected code is under rerun [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503), currently in progress. | No environment APK claimed. | No independent subject review or physical-device evidence. | Verify rerun before closing this implementation batch. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / project `7e80bfacdd962cea5bf20a1a506a9d72da679219`; verification `3056441f63cac5fe7dbd32d418ffc360e5f22249`; tests `f3842b8959787d86155ab2e735aedf4067f65826`; audit `ce8466117ce046944800f49646022206b5adddc4`; registry `f555ddc031ba55cfc8528f7af8daa794f1a6f30b`; crosswalks `d86eaab585231c0ac134640f2a101646b2db369c`, `70af3e0263740620569231ab293bccea28b42ccf` | Strengthened the existing Humans and Environment community project with a safe field method, hazard-to-exposure pathway analysis, baseline/follow-up indicators, privacy safeguards and project-specific verification. Added a detailed per-lesson audit record and updated JAMB C7 and provisional WAEC mapping. | CI [47729142415](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729142415) failed Kotlin compilation because the composable annotation was misplaced on a pure helper. Corrected in `8ca7056c24dc0601ca46a7c69f339707cfd0c7da`; rerun [47729313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47729313503) is in progress. Previous Soil Ecology CI [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) passed unit tests, APK build and artifact upload. | No new environment APK verified yet. | No independent Biology/public-health review or physical-device evidence; WAEC remains provisional. | Verify current CI, then complete C7 statement-level audit and primary-source WAEC verification. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / latest Soil Ecology code `715a05e16f69512cda1c3e9b465a1e32887dfc43`; detailed audit `954e5501d542ff47a44b23050ccef476cd5888d1`; registry `8e6bafd5b709f63c8c65ce9807c90368f4410063` | Soil Ecology project assessment and lab deduplication completed; six objectives, 12 teaching points, 18 concept checks; project rubric 26 marks with three topic-specific checks. Updated JAMB C6/WAEC provisional crosswalk and per-lesson audit. | CI [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) completed successfully: unit tests, debug APK build and artifact upload. Artifact: `MeritPrep-debug-apk` (20,469,859 bytes). Previous cross-unit feedback CI [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647) also passed. | Debug APK uploaded by CI; physical-device install/test not performed. | Independent Biology review pending; WAEC syllabus remains provisional; no device evidence. | Complete JAMB C6 statement-level review, verify WAEC primary source, arrange academic review and test on target phone/tablet. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / Soil Ecology project commits `8d05587268aa1a4ce3171d893418da29800b7bb2`, `9b9d10d4b28084d4a2a8fe8d784fe0db193e21e1`, `74f2705894609f69c9f6b1dedf1d59a7a58fd6c1`; lab consolidation `2ea6f5ecdfbd5b0a3bcead4d8953223a15d7943b`, `053f3be3827f930d58ef35029e7d231bfcc56f8e`, `4db1aa8ed4721a1cb6f749e6be731074561c70b7`; compile correction `715a05e16f69512cda1c3e9b465a1e32887dfc43`; audit `222cc1aac6e551b422c3cc8369d5edba740e737a`; registry `482589666eceed0055cf058b646cbbdc2e5e5e4f`; crosswalks `7c824169b871630f00e35be57c2b71eb9e9f7f98`, `cc58898e54984f214019cf5264d4ca8dd1d82165` | Completed Soil Ecology project assessment and activity audit. Added repeatable quadrat method, vegetation-cover formula/example, 26-mark rubric and three soil-specific project checks. Removed the overlapping five-minute soil-water model and prevented the remaining supplemental soil lab from repeating in Examples. Updated JAMB C6, provisional WAEC conservation mapping, lesson registry and detailed audit record. | Run [47728346542](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728346542) failed due to misplaced composable annotations; corrected in `715a05e16f69512cda1c3e9b465a1e32887dfc43`. Latest run [47728552100](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47728552100) queued at this entry. Previous cross-unit feedback run [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647) passed unit tests, debug APK build and artifact upload. | Latest Soil changes have no verified APK artifact yet. | No independent Biology review or physical-device evidence. WAEC primary syllabus remains provisional. | Verify run 47728552100; complete JAMB C6 statement review, WAEC primary-source verification, academic review and phone/tablet acceptance. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / registry pointer correction `2f3c3499837e0cf2dfdcd797df2884bb0b0e878f` | Re-inspected the lesson dispatcher and corrected registry ownership: `bio-classification` content is served by `JambBiologyEvolutionContent.kt`; `bio-evolution-theory` is served by `JambBiologyEvolutionTheoryContent.kt`. Also performed a source-level wrong-option feedback scan across the 24 canonical Biology lesson source files. | Parsed `JambDeepCheck`, `check` and `c` declarations; found zero mapped wrong-option explanations below 70 characters in the 24 scanned files. This does not replace the automated cross-unit test. Latest CI [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647) still in progress. | No APK claim. | Source files re-fetched from current branch; no academic or physical-device sign-off. | Verify CI and build; complete independent content review and lesson-level practical audits. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `eb4eb09df21fdf2c1dcdea4cbdf9aa6092368259` | Restored the unrelated `bio-cell` feedback test baseline to 19 checks / 57 distractor explanations after the expanded population assertions had accidentally altered its expected sum. Verified population test still expects 24 checks / 72 explanations. | Run [47725945540](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725945540) failed only on the stale cell sum assertion; corrected it. Latest rerun [47726189647](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47726189647) is in progress. A source-level scan across the 24 Biology lesson content files found no mapped wrong-option feedback below 70 characters; full automated test remains the release gate. | No APK; previous unit-test failure skipped build/upload. | No physical-device or independent academic review. | Verify rerun, then build and upload APK; continue practical audit for `bio-populations`. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / lesson audit record `585cfe36c4af28d8c395f7bbbf0c396bd6c188a5`, registry link `146d8f5c771818e55f36370f26970e00fc94b64e` | Added `docs/lesson-registry/biology/bio-populations.md` as a substantive IN DEVELOPMENT record, linked from the lesson registry. It records JAMB C5 scope, provisional WAEC scope, 6 objectives, 15 teaching points, 24 checks, activity references, practical-audit requirements and remaining verification gates. | Documentation-only change; latest app-code CI [47725945540](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725945540) remains in progress at this entry. | No APK claim. | Independent review and physical-device verification remain outstanding. | Inspect the two dispatched activity implementations and complete practical/project audit; do not promote lesson status prematurely. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / test corrections `9e36e6935838eed73fb0717a4bc8584688ca7862`, `e925ce543e96ad283c40e27bc7d1f3e30c31f7b0`, registry `bd4238aa88a41c8ad55b895701199c6d2219b6ad` | Corrected stale Biology regression-test expectations after expanding `bio-populations`: restored the `bio-cell` count to 19; updated population feedback count to 24/72; updated catalogue coverage to accept 5-point objective and validate point indices against each objective. | Run [47725723140](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725723140) failed with 555 tests/3 assertion failures. Fixes committed; new CI not yet visible at this entry. No pass claimed. | No APK; unit-test failure skipped build/upload. | No physical-device or academic-review evidence. | Verify all updated tests on the latest head; investigate any further cross-unit feedback failures. |

| Date | Branch / commit | Scope | Tests and CI | APK artifact | Review / device evidence | Remaining issues |
|---|---|---|---|---|---|---|
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / population source `fcf745fdcfcee372907184a56c39c269467b7c8d`, test `9a9eedc8ec2cd1f345278948a207ff42ba0dcfaf`, crosswalk `15be2a5a895e68218aa481858cdfa5a049a32acc`, registry `eecf1e9d606a1af1a526b9c656f4bdd3f40e8789` | Expanded `bio-populations` to cover JAMB C5 human population growth/overcrowding, intra-/inter-specific competition, niche differentiation, biotic–abiotic interactions, succession to climax and WAEC ecological dominance. Five stable checks added; total 24 checks across 15 teaching points. | Added `populationEcologyCoversPopulationObjectivesAndAssessesEveryTeachingPoint`; updated feedback-count assertions to 24 checks / 72 distractor explanations. Source scan found no short wrong-option feedback in the population lesson. CI [47725723140](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725723140) was in progress at last inspection; no pass claimed. | Pending CI. | No independent academic or physical-device review. WAEC source remains provisional. | Complete practical/WAEC audit; verify latest CI and APK; retain lesson as IN DEVELOPMENT. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / environment feedback `cd800bfc39d3562bca386f4cbe523411515c3c2c`; targeted check `2df831ef7d6be15564e2029fab4869aa2886cb15`; semantic test `36c599e5fbb5e62f691f2363e0b7e1187184e081` | Corrected the measles distractor and expanded 48 additional short wrong-option explanations in `bio-environment`; added a semantic test for measles transmission. | Run [47725001916](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725001916) failed on the original measles explanation. Run [47725342130](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47725342130) then exposed a second short explanation. Source scan now finds zero short mapped wrong-option explanations in this lesson; full cross-unit CI remains pending. | No APK claimed. | No independent academic or physical-device review. | Recheck cross-unit CI; other Biology units may still contain short feedback. Full C7 audit remains open. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / pending commit verification | Added universal AI/developer onboarding entry point and Claude/Gemini instruction pointers; updated README and AGENTS bootstrap requirements. | Documentation-only change; no Android test result claimed. | N/A. | Files were fetched from GitHub; no Android verification claimed. | Confirm onboarding files remain discoverable and maintain one canonical instruction source. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `5ed0c05fec6f250bb6ed21ef99151e1343660893` | Baseline for this register; PR #6 Biology deep-content batch. | [Run 47720638585](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47720638585) failed: 553 tests completed, 1 failed in `everyDeepBiologyUnitProvidesSpecificFeedbackForEveryIncorrectOption`; `bio-environment-02`, option 2 feedback was 38 characters, below the 70-character assertion. | APK build and upload were skipped after unit-test failure. | Independent academic and physical-device review pending. | Correct feedback and rerun cross-unit audit. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `abc6197e4991ffa666415914e354e11a4acd1757` | Created master development register and made it mandatory in `AGENTS.md`. | Documentation-only change; no Android test result claimed. | N/A. | Files re-fetched from GitHub. | Initial project-level register established. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `cd622c523925e0724b24b6a5e346cc669c626378` | Created `LESSON_DEVELOPMENT_REGISTRY.md` with 24 Biology lesson IDs, per-lesson status baseline, audit checklist, stable-ID policy, duplicate/overwrite safeguards, change log and audit-record template. | Documentation-only change; no Android test result claimed. | N/A. | Registry fetched from GitHub after creation; full source-level lesson audit remains pending. | Expand inventory to other subjects and create detailed records as each lesson is audited. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `65e364c86392ec895de85b47a5b3941d0b5cfd19` | Updated `AGENTS.md` to require lesson registry consultation and narrow edits, latest-SHA safeguards and change logging. | Documentation-only change; no Android test result claimed. | N/A. | Pending final verification fetch. | Apply safeguards to every subsequent lesson edit. |
| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / `c648f6b6b85642e3947500d9309c10d03561f215` | Linked the lesson registry from this master register and made it part of the mandatory session read sequence. | Documentation-only change; no Android test result claimed. | N/A. | Master register, lesson registry and AGENTS instructions re-fetched from GitHub. | Detailed per-lesson audits and expansion beyond Biology remain to be done. |

| 2026-12-07 | content/jamb-syllabus-depth-phase-1 / population project eeb0791579680c174b44dbdc91fb2f15a535a6d0; integration 4370124923e59b7a96159837304b8524e74069c0; tests 99f3caab9f7c5ce66a31ba5172214487d3cc9710, 3639da958c3f2ef5eea6f1bc167f9652e64a05ad | Added and integrated an assessed population-ecology field project in the existing bio-populations PROJECT stage. It records real quadrat observations, validates at least ten counts and areas, calculates density/population through the shared ecology engine, provides a 26-mark rubric and three topic-specific verification checks with option-sensitive feedback. Local note persistence is wired to the existing database. | Added record-validation, arithmetic, rubric, question-structure and explanatory-feedback tests. CI [47769029111](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769029111) is in progress on head 3639da958c3f2ef5eea6f1bc167f9652e64a05ad; earlier compile failure [47768759480](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47768759480) exposed an invalid Compose import, now removed. | No APK/artifact claim for the population project until the latest run passes unit tests, build and upload. | Field record completeness is not proof of genuine observations. Independent Biology review, WAEC primary-source verification and phone/tablet acceptance remain outstanding. | Verify CI on the latest head; inspect any test failures; review mobile layout and accessibility; keep lesson IN DEVELOPMENT. |

| 2026-12-07 | content/jamb-syllabus-depth-phase-1 / succession simulation 4c00297dcdcefa067fbc96c77149dce6413973ea; tests 7c5df692736fad620fb48698835aea8d43c47bbf; field-method clarification 0834cc6a44ceae6dcd12c012f0241a440b328aa9 | Replaced the static succession card with an interactive primary/secondary stage explorer, added regression tests for stage order and ecological distinctions, and clarified random-grid, systematic-transect and quadrat-edge field procedures in the population project. | Population field-project tests passed on earlier code head 3639da958c3f2ef5eea6f1bc167f9652e64a05ad in run [47769029111](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769029111); its APK build was still running at last inspection. Latest code run [47769391051](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769391051) is queued after correcting a succession test assertion; no pass claimed for the latest source yet. | No APK/artifact claim for the latest source until run 47769285381 passes unit tests, APK build and upload. | No physical-device test or independent academic sign-off. WAEC source verification remains provisional. | Verify latest CI; inspect phone layout, accessibility and simulation behaviour; keep bio-populations IN DEVELOPMENT. |

| 2026-12-07 | `content/jamb-syllabus-depth-phase-1` / CI evidence for population project baseline | CI run [47768945585](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47768945585) on commit 05e9d87ee79e5e6ff174f44b624cfbd99fbfcbdc passed unit tests, debug APK build and upload; artifact MeritPrep-debug-apk (20,534,897 bytes) was produced and expires 21 December 2026. | Full job steps 7–9 passed. This run validates the initial field-project integration and project-record tests, but predates the later topic-feedback and interactive-succession changes. Latest full source head remains subject to newer CI [47769422442](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769422442). | APK artifact exists for baseline commit only; do not treat it as the latest build. | No physical-device acceptance or independent Biology sign-off. | Verify latest head through tests, APK build and upload; keep lesson IN DEVELOPMENT. |

| 2026-12-07 | `fe0bd1541dea784c5949200146382408e198588c` | Audited the existing population virtual-lab route; confirmed active calculator + succession simulation. Extended active quadrat calculator to show frequency alongside density and population estimate using the existing tested QuadratSamplingAnalysis model. Kept the field project separate and avoided routing a duplicate standalone lab. | Tests for QuadratSamplingAnalysis already cover density, frequency, zero-count quadrats and invalid inputs. Runs [47769918933](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769918933) and [47770018402](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770018402) were still in progress on older heads when checked; latest branch commit has no verified CI result yet. | No latest-head APK artifact or physical-device result claimed. | Practical gap remains: formatted student data table, graphing/data interpretation, percentage-cover assessment and independent Biology review. | Verify CI on exact latest branch head; implement and test practical data presentation; retain IN DEVELOPMENT status. |

| 2026-12-07 | `863be47684ab80f32afd5a33a4d3d4b1c3ae2044` | Added a quadrat-by-quadrat results table and proportional bar chart to the population field project, including graph interpretation guidance and bounded scaling for zero counts. Added unit tests for bar scaling. | CI run [47770235470](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770235470) was queued/in progress on the exact latest branch head at last check; no pass is claimed. | No latest-head APK artifact or physical-device acceptance claimed. | Percentage-cover assessment and independent field-method/species-identification review remain open. | Verify exact-head CI; inspect phone layout and graph readability; then address percentage cover. |

| 2026-12-07 | `f3c90e7e31b502280634af2973dc99c990a8d1ef` | Expanded population ecology teaching on percentage vegetation cover: gridded-quadrat and point-intercept methods, formula, worked example and distinction from frequency. Added concept check `bio-pop-25` with option-specific distractor explanations; updated expected totals to 25 checks / 75 distractor explanations. | Newest observed run [47770414613](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770414613) was running on earlier test head `dfb49e33184d9cfd62a3cbf6f84c97d6d0ea8434`; exact latest head has no completed CI evidence yet. Earlier run [47769918933](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47769918933) passed unit tests before the field graph and percentage-cover changes. | No latest-head APK build or artifact claimed. | WAEC crosswalk remains provisional; independent Biology review and phone/tablet acceptance remain open. | Confirm latest test run includes both content and test updates; inspect any failure; keep lesson IN DEVELOPMENT. |

| 2026-12-07 | `fe7a0ed44f22f701f2b3e9f4957991222ce11d6e` | Refined the gridded-quadrat percentage-cover method to require a consistent operational rule: count a cell when the species' vertical projection covers its centre. Added a regression assertion for this reproducibility requirement. | CI run [47770445688](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770445688) was still running unit tests on earlier content/test head `f3c90e7e31b502280634af2973dc99c990a8d1ef`; latest source commit requires a new CI result. | No latest-head APK artifact or device acceptance claimed. | WAEC source crosswalk provisional; independent review and phone/tablet acceptance remain outstanding. | Verify new CI and review percentage-cover method before closing the objective. |

| 2026-12-07 | `7b1074899175d8cb0e8fb132d3c80bc3eb8c68f7` / docs `dca85e398e41ec71e16606f591ed5a1008721a54` | Completed the percentage-cover regression assertion for the reproducible grid-cell centre rule and reconciled the lesson registry to 25 checks / 75 distractor explanations, including the new stable check ID `bio-pop-25`. Corrected outstanding-work and CI status wording. | CI run [47770563166](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770563166) includes the current source and tests on head `2ea63900b925070e3b00e16a0cfadc6d0065b759`; at last check SDK/build-tools setup was still running and unit tests had not started. | No APK build/artifact or device acceptance claimed for the current changes. | Practical cover-measurement method, WAEC source verification, independent review and device acceptance remain open. | Follow run 47770563166 through unit tests, APK build and upload; repair genuine failures only. |

| 2026-12-07 | `516e09fca4b24360a33b4f24798a3f191a8c0235` | Corrected a regression-test maintenance error: restored the unrelated evolution-theory feedback baseline to 24 checks / 72 distractor explanations while retaining population ecology's 25 / 75 assertions. | Run [47770445688](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770445688) exposed the single failed test; this was an assertion accidentally changed by a broad text replacement, not a production-code defect. Run [47770729722](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770729722) predates the correction; latest test-fix commit needs CI. | APK build skipped on the failed run. | No academic/device gate closed by this test correction. | Verify the next CI run on the corrected test head. |

| 2026-12-07 | `a99c774bd86b58ea4741aa03105c8b8432f04eb7` | Added an interactive gridded-quadrat percentage-cover calculator to the population estimator in EXAMPLES and unit tests for valid and invalid grid counts. The separate point-intercept percentage-cover practical is routed in LAB. | Run [47770705699](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770705699) was in progress on the calculator model commit; no pass claimed. | No latest-head APK artifact claimed. | Practical percentage-cover field method and independent Biology review remain open. | Verify CI on the subsequent test-correction head; test phone layout. |

| 2026-12-07 | `01c0f14c0c9dea69a17ce743034cd61e63dee6b2` | Connected the existing random/systematic quadrat sampling simulation and point-intercept percentage-cover practical to the active population Virtual Lab, alongside the estimator and succession explorer. Added a registry of activity IDs and a regression assertion for all four. | Latest inspected run [47770814316](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770814316) predates this dispatcher/test commit; a new CI result for the latest head is still required. | No latest-head APK build or artifact claimed. | Mobile vertical-flow/readability and physical-device acceptance remain unverified. | Verify latest CI; inspect narrow-phone layout and interactions for all four activities. |

| 2026-12-07 | `516e09fca4b24360a33b4f24798a3f191a8c0235` | CI verification update: the corrected population content, field-data table/chart, percentage-cover calculator and associated unit tests passed all unit tests in run [47770774422](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770774422). | Unit-test step passed; debug APK build was still in progress at last inspection. New dispatcher integration is being checked separately in run [47770901627](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770901627). | No artifact upload or physical-device acceptance yet. | Four-activity route integration not covered by the passed run; independent Biology review and device testing remain open. | Verify debug APK build/upload for run 47770774422 and full CI for 47770901627. |

| 2026-12-07 | `6cc331e9940073599715ef2c0ea208cae70dc2a9`, `dead42dfb4216d6922d2d9e4bf6d336ba434ae0b`, `74a2324ad5373e9b1f638e445939945951fa171b` | Corrected the learning-stage placement of population ecology activities: the population estimator remains in EXAMPLES; the quadrat sampling simulation and point-intercept lab remain in LAB; the succession explorer was moved from EXAMPLES into LAB. This avoids duplicate simulations and aligns activity purpose with the six-pillar sequence. | Run [47771133286](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771133286) on route-correction commit `74a2324ad5373e9b1f638e445939945951fa171b`: unit tests passed; debug APK build is in progress and artifact upload is pending. No latest-route APK artifact claimed yet. | No latest-route APK artifact claimed. | Stage rendering, vertical flow and accessibility need device acceptance. | Verify latest route CI; test EXAMPLES and LAB stages separately on phone and tablet. |

| 2026-12-07 | `516e09fca4b24360a33b4f24798a3f191a8c0235` | Full CI success for the population field table/chart and percentage-cover calculator baseline. | Run [47770774422](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47770774422): unit tests passed, debug APK build passed, artifact upload passed. Artifact `MeritPrep-debug-apk`, 20,584,085 bytes, SHA-256 `b29f10c43649cec995b195afbbfbd8c2bb98faf517d18038a4d41a330757f454`, expires 21 December 2026. | Artifact validates commit 516e09f, not the later stage-corrected dispatcher. | No physical-device install/acceptance. | Retain artifact as a verified baseline; await CI for the later EXAMPLES/LAB route correction. |

| 2026-12-07 | `125d5288d451e0e94e8a8c63d2543a52d5d553a7` | Added a mark–release–recapture virtual investigation to the population LAB stage, with validated Lincoln–Petersen calculations, explicit assumptions and regression tests. Registered the fifth activity ID and updated the lesson route assertion. | CI for this new code/test head has not yet completed; previous run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440) predates this activity. | No APK artifact for mark–release–recapture integration yet. | No device-level interaction test. | Verify model tests, route, APK build and field-facing assumptions; keep lesson IN DEVELOPMENT. |

| 2026-12-07 | `40f67ba99d8fb7d81c1feb024c8866bc5dc6f17c` | Updated population ecology activity inventory to five IDs and reconciled CI evidence: the stage-corrected route passed unit tests before the new mark–release–recapture lab; the newer lab run is still pending. | Route run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440) passed tests; APK build status was still in progress. New activity run [47771436493](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771436493) remains in progress. | Older verified APK artifact predates the route correction and new lab. | No device acceptance or independent Biology sign-off. | Verify current mark–release–recapture CI and obtain an APK artifact from the final route head. |

| 2026-12-07 | `125d5288d451e0e94e8a8c63d2543a52d5d553a7` | Mark–release–recapture integration passed the complete unit-test step, including the Lincoln–Petersen calculation, inverse recapture-count relationship, invalid-input handling and activity registry. | Run [47771436493](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771436493): unit tests passed; debug APK build in progress, artifact upload pending. | No artifact for this newest code until upload succeeds. | No physical-device test or independent academic review. | Verify APK build and upload, then inspect five activities on narrow phone/tablet layouts. |

| 2026-12-07 | `3b70b67fd273a115bf5f8289af89bbfa095df04c` | Full CI success for the corrected EXAMPLES/LAB population activity placement. | Run [47771202440](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47771202440): unit tests, debug APK build and upload all passed. Artifact `MeritPrep-debug-apk`, 20,583,306 bytes, SHA-256 `180449038cd0d75cbbedc5066dbb85e856a8c43015a7509253c59738ea715623`, expires 21 December 2026. | Artifact predates mark–release–recapture addition. | No physical-device install or accessibility acceptance. | Use as the verified route-corrected baseline; wait for latest mark–release–recapture run before calling the current source build verified. |

## 10. Change-control rules

- Update this register whenever a syllabus mapping, lesson, assessment, practical, test, release gate or source-verification status changes.
- Record exact commit SHA and evidence URL for material status changes.
- Keep old statuses in the evidence log; do not silently rewrite history.
- A failed or pending test remains visible until rerun and verified.
- If official syllabus wording or version changes, re-audit affected crosswalk rows and record the new source/version.
- Keep provisional WAEC evidence visibly provisional.
- Do not mark a whole subject VERIFIED until every required statement and relevant assessment/practical requirement is verified and independently reviewed.
- Do not mark the product release-ready while critical technical, privacy, academic or device gates remain open.

## 11. Related documents

- [Master product specification](MASTER_PRODUCT_SPEC.md)
- [Academic lesson mastery standard](ACADEMIC_LESSON_MASTERY_STANDARD.md)
- [Per-run lesson release checklist](LESSON_RELEASE_CHECKLIST.md)
- [Official syllabus source register](OFFICIAL_SYLLABUS_SOURCE_REGISTER.md)
- [Academic content standard](ACADEMIC_CONTENT_STANDARD.md)
- [Academic review checklist](ACADEMIC_REVIEW_CHECKLIST.md)
- [Biology curriculum and teaching standard](BIOLOGY_CURRICULUM_AND_TEACHING_STANDARD.md)
- [Science media integration standard](SCIENCE_MEDIA_INTEGRATION_STANDARD.md)
- [Guided virtual investigations](GUIDED_VIRTUAL_INVESTIGATIONS.md)
- [Product roadmap](PRODUCT_ROADMAP.md)
- [JAMB Biology statement crosswalk](JAMB_BIOLOGY_STATEMENT_CROSSWALK.md)
- [Provisional WAEC Biology Nigeria crosswalk](WAEC_BIOLOGY_NIGERIA_PROVISIONAL_CROSSWALK.md)
