# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest verified head:** `6afc6fbcf255c676c60e93f8f113b5868995cb5e`. Exact-head Android CI [48222415164](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48222415164) passed unit tests, debug APK build and upload. Artifact: `MeritPrep-debug-apk`, ID `16245827618`, SHA-256 `41d7d725bd96502a7ad67809c265369f28f10f25955365f448c26b76d459797b`, expires 23 Dec 2026.  
**Latest unverified batch:** Linkage assessment correction source commit `7655b1adaeb1a428f7d468555b08513b28e704ae`; regression-test commit `e5f417a0fdc58f562aaaff7fcffde8a3851d0ad3`. Exact-head CI for these changes is pending.

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT; 36-check lesson now has a targeted correction to remove a near-duplicate random-fertilisation question.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity; separately labelled WAEC extensions.
- **Current subtopic:** Linkage and its effect on independent assortment (Objective 3, teaching point index 0).
- **Reason for correction:** Previous `bio-heredity-36` repeated the same learning outcome as existing `bio-heredity-26` (separate random unions of genetically varied gametes). Stable ID `-36` has been retained and its question now tests linked genes tending to be inherited together, with crossing over able to separate them. The teaching point already explains linkage, so no extra objective or teaching point is added.
- **Current assessment inventory:** 10 objectives, 22 teaching points, 36 checks and 108 distractor explanations. Checks `-31` and `-32` remain WAEC extensions. Check `-36` now maps to Objective 3, point 0; `-35` remains Objective 3, point 0 as an independent-assortment calculation; `-26` retains random fertilisation.
- **Verified baseline:** Exact-head CI [48222415164](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48222415164) passed unit tests, debug APK build and artifact upload for `6afc6fbcf255c676c60e93f8f113b5868995cb5e`. It predates the linkage correction.
- **Files in current batch:** `JambBiologyHeredityContent.kt`; `JambBiologyHeredityContentTest.kt`; Heredity lesson audit; lesson registry; JAMB D2 crosswalk; master register; this state record; session log.
- **Outstanding acceptance:** Exact-head CI for linkage correction; continue detailed review of all 11 D2 outcomes; authoritative WAEC syllabus verification; independent Biology review; practical-method review; rights validation for external learning resources; physical-device acceptance.
- **Next action:** Verify exact-head CI for the linkage correction. If green, continue the next unresolved D2 assessment-quality gap without creating duplicate checks.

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
