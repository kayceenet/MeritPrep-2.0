# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test batch:** source `1284aeeff00517fb83377b7009ef11490b4884ee`; focused test `ffffc80d94dc6d86e8a8ef05a6082311f118a4bb`; deep test `cfd6da2d10344b1c52c3f7990be82b99d6ee6fa4` (adds WAEC checks `bio-heredity-31` for onion root-tip chromosome observation and `-32` for the dihybrid 9:3:3:1 phenotype ratio; inventory now 32 checks / 96 distractor explanations).  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT. Baseline `affa184900e35741df95b1914317948638860afa` passed Android CI [48140051442](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48140051442). Code/test commit `3cb6258c109ae6c4da2511a55c70c5959f8eddd1` failed CI [48141457512](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48141457512): 639 tests ran and one failed because the Heredity distractor-feedback test still expected 24 checks rather than 25. Exact-head CI [48144017474](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48144017474) failed on `146fa3dcd88969f563265451eab064908e1f3a5c`: Kotlin compilation succeeded, but 1 of 639 tests failed because the teaching text did not contain the exact phrase `non-target effects`; the APK build and upload were skipped. The obsolete 27-check run [48143504760](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48143504760) is superseded. Latest source/test fixes are commits `2424cfbdf1f6f73ecafc1920e21b77f0e00faaa3`, `0bd7dbad363745942dd3d8d0cab3c2c6fc189e84`, `092520e2cb4ea82192933d074bdac2d40c3f94ce` and `b74f0d75e08ec55a5085b3d351526fbd2f498198`; a new exact-head CI run is required.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity.
- **Current subtask:** Correct the explicit GMO biosafety teaching traceability failure and add direct cross-breeding data interpretation assessment.
- **Implemented content:** Stable check `bio-heredity-25` assesses haemophilia A and red-green colour-vision deficiency as standard X-linked recessive examples and common pattern baldness as usually sex-influenced and often polygenic. Check `bio-heredity-26` directly assesses random union of genetically varied gametes at fertilisation (Objective 3, point index 1). New check `bio-heredity-27` compares inbreeding/outbreeding trade-offs (Objective 6, point index 2). Check `bio-heredity-28` directly assesses case-specific GMO biosafety (Objective 8, point index 1). Check `bio-heredity-29` distinguishes ABO/Rh typing from haemoglobin-genotype testing in pre-marital genetic counselling (Objective 7, point index 0). New check `bio-heredity-30` interprets a 48:52 outcome from a Tt × tt cross and correctly treats the observed result as consistent with, but not proof of, the expected 1:1 model (Objective 4, point index 1). All earlier IDs are preserved.
- **Lesson inventory:** 10 objective sections, 22 teaching points, 32 concept checks and 96 distractor explanations.
- **CI failure diagnosis:** Run 48141457512 failed one test: `heredityDistractorFeedbackExplainsEveryWrongOptionWithSpecificGenetics` expected 24 checks but found 25. The test was corrected to expect 26/78 after check 26, and the separate Evolution Theory and Biotechnology 24/72 baselines were restored. The latest assessment adds check 27 and updates Heredity-only totals to 27/81.
- **Outstanding acceptance:** Exact-head CI for the corrected 30-check batch; statement-by-statement D2 review; WAEC primary-source confirmation; independent Biology review; project/practical-method review; external-resource rights validation; physical-device acceptance.
- **Files in correction batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`, `app/src/test/java/com/kaycee/meritprep/JambBiologyHeredityContentTest.kt`, `docs/lesson-registry/biology/bio-heredity.md`, `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`, `docs/AI_WORK_STATE.md`, `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Next action:** Verify changed counts and mappings, commit this batch, then run exact-head Android CI.

## Handover snapshot

| Field | Current value |
|---|---|
| Last verified lesson batch | D1 Variation: 6 objectives, 12 teaching points, 26 checks, 78 distractor explanations; exact-head CI [48132556436](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48132556436) passed on `cf2ca6002ae8436c69389e504f00fccfcbf7245a`. |
| Current task | `BIO-D2-STATEMENT-AUDIT-001` — continue JAMB D2 statement-level teaching/assessment audit after CI rerun. |
| Current totals | `bio-heredity`: 10 objectives, 22 teaching points, 26 checks, 78 distractor explanations. |
| Latest CI evidence | Run [48144017474](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48144017474) failed on `146fa3dcd88969f563265451eab064908e1f3a5c` because the GMO teaching omitted the exact phrase `non-target effects`; superseded. Run [48215941355](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48215941355) on 30-check head `4d31fe1a71df35cd83ae42c905106a610998bf86` passed all unit tests, but its debug APK build was cancelled after later commits superseded the run and artifact upload was skipped. The corrected 32-check source/test batch adds WAEC checks `bio-heredity-31` and `-32`; fresh exact-head CI is required. |
| Blockers | Corrected-head CI; WAEC primary source; independent academic review; project/practical review; device acceptance. |
| Next action | 32-check batch is committed with WAEC-only root-tip chromosome-observation and dihybrid-cross assessments plus updated registry/crosswalk/register. Trigger and inspect exact-head CI; require all unit tests, debug APK build and artifact upload. Continue the 11-outcome D2 review and verify WAEC heredity against a direct WAEC primary syllabus source. Do not count WAEC extensions as additional JAMB D2 outcomes. |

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
