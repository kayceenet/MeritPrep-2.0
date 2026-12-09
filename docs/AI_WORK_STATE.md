# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test batch:** source `c51e191b6e8c64c95974620ab69a6b314aba9428`; focused test `a3a45e4f9536355ae04515420ebb63e1882eccb6`; latest exact-head CI success before this batch `c9a3d80ed27db703644cf601359bda941d6927f3` (clarifies HbSS/HbSC/HbS/β-thalassaemia versus the simplified HbA/HbS Punnett model and removes duplicated Rh sensitisation wording; no new checks added). Inventory remains 32 checks / 96 distractor explanations.  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT. Latest exact-head run [48216649740](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48216649740) on `03fa2558847522b61a88fa0a6f80810de73b6a71` failed during unit tests: 639 tests ran and one failed because `heredityDistractorFeedbackExplainsEveryWrongOptionWithSpecificGenetics` still expected 30 checks / 90 distractor explanations but the lesson correctly contained 32 / 96. Kotlin compilation succeeded; debug APK build and upload were skipped. The failing assertion is corrected in `8135a22ad31c3c74b5c966daa0ef9e235df5d18a`; registry correction is `463d0e7e5a85a4a16b252a22c2ef07bee9af14de`. A new exact-head CI run is required.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity, with explicitly separated WAEC extensions.
- **Current subtask:** Academic precision review of D2 medical-genetics teaching. Clarified the clinical sickle-cell genotype spectrum without changing the introductory AS × AS probability model; focused regression coverage guards the distinction. Rh sensitisation feedback was also de-duplicated.
- **Implemented content:** Stable check `bio-heredity-25` assesses X-linked examples and sex-influenced baldness; `-26` assesses random union of genetically varied gametes at fertilisation; `-27` compares inbreeding/outbreeding trade-offs; `-28` assesses GMO biosafety; `-29` distinguishes blood-group typing from haemoglobin-genotype testing; `-30` interprets cross-breeding data; WAEC-only `-31` assesses onion root-tip meristem selection for chromosome observation; WAEC-only `-32` assesses the `9:3:3:1` F2 phenotype ratio under stated assumptions. All earlier IDs are preserved.
- **Lesson inventory:** 10 objective sections, 22 teaching points, 32 concept checks and 96 distractor explanations.
- **CI failure diagnosis:** Test assertion was stale, not a Kotlin compilation failure or content failure. The test expected 30/90 after two later WAEC checks had increased the inventory to 32/96. Corrected in commit `8135a22ad31c3c74b5c966daa0ef9e235df5d18a`.
- **Outstanding acceptance:** Continue statement-by-statement D2 review; exact-head CI for any subsequent code/docs head;  WAEC primary-source confirmation; independent Biology review; project/practical-method review; external-resource rights validation; physical-device acceptance.
- **Files in correction batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`, `docs/lesson-registry/biology/bio-heredity.md`, `docs/AI_WORK_STATE.md`, master register and session log.
- **Next action:** Run exact-head CI for the clinical-genotype wording/test change. If green, continue the statement-by-statement D2 academic audit; do not increase the check count unless a real outcome or misconception gap is evidenced.
## Rules for keeping this state live

1. **Before starting:** confirm branch and HEAD; read this file; inspect the single next task in the master register; read only task-relevant lesson/feature registry entries, crosswalk sections, source files and tests. Read the full onboarding pack only for a new takeover, major release audit or unresolved contradiction.
2. **When entering a lesson/topic:** record subject, stable lesson ID, topic/objective IDs, exact current subtopic and next subtopic in sequence.
3. **During work:** update the current item and checklist when work moves to a new objective, stage, file group or implementation milestone. Record partial work explicitly.
4. **When finishing a coherent batch:** update the lesson registry and relevant crosswalk if lesson content changed; update the master register; append the session log; then update this file with completed work, remaining work, next task, files and commit.
5. **Before handover:** state one exact next action. If blocked, state what is missing and do not substitute a guess.
6. **No repetition:** implemented and verified items are frozen. Reopen only for a documented new requirement, reproducible defect, review finding or invalidated verification.
7. **Evidence:** record test names/results and CI run against the exact commit SHA. Never promote status based on intention or an earlier commit.
8. **Single source of truth:** this file is the live pointer; the master register owns project-wide priorities; the lesson registry owns lesson inventory and stable IDs; crosswalks own syllabus traceability; source/tests/CI own implementation evidence.

## Current task history

- `GOV-DEV-CONTROL-001`: governance protocol implemented; exact final commit `1a49c5b6fe61002f02149239d51b4177aea80513`.
- `GOV-LIVE-STATE-001`: live tracker and staged-reading rules implemented; initial completion commit `e28fada221d109fe9e44d17bb72d963a3514a0e5`.
- `GOV-RECONCILE-001`: reconciled Biology deep-content count to 326, Growth to 39 checks, and Biology question-bank test expectation to 297.
- `BIO-C5-ASSESSMENT-GAPS-001`: added `bio-pop-27`–`bio-pop-30`; all ten C5 requirements mapped to direct checks.
- `BIO-C5-EXACT-HEAD-VERIFICATION-001`: corrected stale per-lesson feedback assertions; exact-head run 47989483535 passed unit tests, debug APK build and artifact upload.
- `BIO-C7-ASSESSMENT-GAPS-001`: added `bio-environment-41`–`bio-environment-51`; updated lesson regression tests, statement matrix, lesson registry, JAMB crosswalk and master queue. Awaiting exact-head CI.
