# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test batch:** `b74f0d75e08ec55a5085b3d351526fbd2f498198` (adds explicit GMO non-target-effects wording and cross-breeding data interpretation check `bio-heredity-30`; updates regression counts).  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT. Baseline `affa184900e35741df95b1914317948638860afa` passed Android CI [48140051442](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48140051442). Code/test commit `3cb6258c109ae6c4da2511a55c70c5959f8eddd1` failed CI [48141457512](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48141457512): 639 tests ran and one failed because the Heredity distractor-feedback test still expected 24 checks rather than 25. The corrected 27-check batch CI [48143504760](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48143504760) is running on `fd3e8b7b35306d4cbcb6313d9114b72a265cb72a`; it does not include checks 28–29. Latest code/test commit is `1525be5c6fe9a1c721c92ab65de28622dd9e6025`; exact-head CI for the 29-check batch is required.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity.
- **Current subtask:** Complete direct JAMB D2 assessments for GMO biosafety and pre-marital genetic counselling.
- **Implemented content:** Stable check `bio-heredity-25` assesses haemophilia A and red-green colour-vision deficiency as standard X-linked recessive examples and common pattern baldness as usually sex-influenced and often polygenic. Check `bio-heredity-26` directly assesses random union of genetically varied gametes at fertilisation (Objective 3, point index 1). New check `bio-heredity-27` compares inbreeding/outbreeding trade-offs (Objective 6, point index 2). Check `bio-heredity-28` directly assesses case-specific GMO biosafety (Objective 8, point index 1). Check `bio-heredity-29` distinguishes ABO/Rh typing from haemoglobin-genotype testing in pre-marital genetic counselling (Objective 7, point index 0). All earlier IDs are preserved.
- **Lesson inventory:** 10 objective sections, 22 teaching points, 29 concept checks and 87 distractor explanations.
- **CI failure diagnosis:** Run 48141457512 failed one test: `heredityDistractorFeedbackExplainsEveryWrongOptionWithSpecificGenetics` expected 24 checks but found 25. The test was corrected to expect 26/78 after check 26, and the separate Evolution Theory and Biotechnology 24/72 baselines were restored. The latest assessment adds check 27 and updates Heredity-only totals to 27/81.
- **Outstanding acceptance:** Exact-head CI for checks 28–29; statement-by-statement D2 review; WAEC primary-source confirmation; independent Biology review; project/practical-method review; external-resource rights validation; physical-device acceptance.
- **Files in correction batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`, `app/src/test/java/com/kaycee/meritprep/JambBiologyHeredityContentTest.kt`, `docs/lesson-registry/biology/bio-heredity.md`, `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`, `docs/AI_WORK_STATE.md`, `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Next action:** Verify changed counts and mappings, commit this batch, then run exact-head Android CI.

## Handover snapshot

| Field | Current value |
|---|---|
| Last verified lesson batch | D1 Variation: 6 objectives, 12 teaching points, 26 checks, 78 distractor explanations; exact-head CI [48132556436](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48132556436) passed on `cf2ca6002ae8436c69389e504f00fccfcbf7245a`. |
| Current task | `BIO-D2-STATEMENT-AUDIT-001` — continue JAMB D2 statement-level teaching/assessment audit after CI rerun. |
| Current totals | `bio-heredity`: 10 objectives, 22 teaching points, 26 checks, 78 distractor explanations. |
| Latest CI evidence | Run [48143504760](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48143504760) is running on preceding 27-check SHA `fd3e8b7b35306d4cbcb6313d9114b72a265cb72a`; it does not include checks 28–29. Latest code/test SHA is `1525be5c6fe9a1c721c92ab65de28622dd9e6025`; exact-head CI pending. |
| Blockers | Corrected-head CI; WAEC primary source; independent academic review; project/practical review; device acceptance. |
| Next action | Trigger exact-head Android CI for the 29-check batch. Require unit tests, debug APK build and artifact upload. Then review the 11 D2 outcomes against the primary syllabus and verify the WAEC strand against a current primary syllabus. |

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
