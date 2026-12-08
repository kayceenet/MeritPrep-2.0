# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** It is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `5fe23866cb048d818dca1dbf23c76f237bbff2df`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-C5-EXACT-HEAD-VERIFICATION-001`
- **Status:** IMPLEMENTED — targeted source and test updates are committed; automated verification is pending.
- **Area:** Biology academic assessment / JAMB syllabus traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-populations` — Ecology of populations and succession.
- **Current topic:** JAMB C5 — Ecology of Populations.
- **Current objective:** Existing Objective 2 — population change and regulation.
- **Completed in the implementation batch:** Added four stable checks: `bio-pop-27` limiting resources and competition; `bio-pop-28` biotic factors; `bio-pop-29` abiotic factors; `bio-pop-30` integrated population increase, limited resources, intraspecific competition and density-dependent disease. Updated tests and C5 crosswalk/audit/registry to 30 checks and 90 distractor explanations.
- **Preserved:** All prior concept-check IDs; six lesson objectives; 15 teaching points; existing Examples, Virtual Lab, Project and Quiz routes; existing activity implementations.
- **Work in progress:** Exact-head verification only. No further lesson content changes until tests/build are checked.
- **Outstanding:** Run the population-specific tests, full unit-test suite and Android debug APK build on the exact current branch HEAD. Fix only reproducible failures introduced by this batch. Record the exact run and artifact before proceeding.
- **Static checks performed:** Current source contains 30 `bio-pop` check declarations and 30 unique IDs. The four new checks each have four feedback strings (all 116–174 characters). Test source asserts 30 checks / 90 distractor explanations and point-index mappings for the new checks. These are source inspections, not executed tests.
- **Automated tests:** NOT RUN in this environment.
- **CI:** No exact-head workflow run is currently available for the latest commits. Previous run [47985446437](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47985446437) passed on older head `e28fada221d109fe9e44d17bb72d963a3514a0e5`; it does not verify this implementation.
- **Files changed:** `app/src/main/java/com/kaycee/meritprep/JambBiologyPopulationContent.kt`; `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`; `app/src/test/java/com/kaycee/meritprep/LearningCatalogTest.kt`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/lesson-registry/biology/bio-populations.md`; `docs/LESSON_DEVELOPMENT_REGISTRY.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Key implementation commits:** source `f69651409d959f2c006cc76bf605fd4b971f95eb`; deep-content tests `621239444d0ee7361b81c95b55da67409dfe4ec5`; catalogue test `33119985ff6a7e9bbceb18f19254bfbefcfa4041`; crosswalk `53ba5e1cded8c9948f0625fba00aa1c1fdb0c168`; lesson audit `a7459e11888c86bd0583d0feef309d51961c32af`; registry `8274e92b74556de9c948f6b0a02fc580614b8295`; master register `7807cce916c828d2649752356c3953d9ad5efff5`; session log `5fe23866cb048d818dca1dbf23c76f237bbff2df`.
- **Next action:** Verify the exact current branch HEAD with automated tests and Android build. Do not proceed to the next syllabus area until this batch is verified or the blocker is explicitly recorded.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-C5-ASSESSMENT-GAPS-001` — four targeted checks added and all ten C5 statements mapped to assessment evidence |
| Current task | `BIO-C5-EXACT-HEAD-VERIFICATION-001` — awaiting tests and Android build |
| Subject / lesson | Biology / `bio-populations` |
| Topic / objective | JAMB C5 Ecology of Populations / existing Objective 2 |
| Current totals | 6 objectives; 15 teaching points; 30 checks; 90 distractor explanations |
| Verification | Static source inspection only; tests and build not run; exact-head CI unavailable |
| Current blockers | Need a CI run or local Android build/test environment; WAEC primary-source verification, independent academic review and device acceptance remain open |
| Next action | Run targeted population tests, full unit tests and debug APK build against exact branch HEAD |

## Rules for keeping this state live

1. **Before starting:** confirm branch and HEAD; read this file; inspect the single next task in the master register; read only the task-relevant lesson/feature registry entries, crosswalk sections, source files and tests. Read the full onboarding pack only for a genuinely new project takeover, major release audit or when records conflict.
2. **When entering a lesson/topic:** record subject, stable lesson ID, topic/objective IDs, exact current subtopic and the next subtopic in sequence.
3. **During work:** update the current item and checklist when the work moves to a new objective, stage, file group or implementation milestone. Record partial work explicitly; do not label it complete.
4. **When finishing a coherent batch:** update the lesson registry and relevant crosswalk if lesson content changed; update the master register; append the session log; then update this file with completed work, remaining work, next task, files and commit.
5. **Before handover or stopping:** this file must state the exact next action. If the work is blocked, state what is missing and do not substitute a guess.
6. **No repetition:** items recorded as implemented and verified are frozen. Reopen only for a documented new requirement, reproducible defect, review finding or invalidated verification.
7. **Evidence:** record test names/results and CI run against the exact commit SHA. Never promote a status based on intention or an earlier commit.
8. **Single source of truth:** this file is the live pointer; the master register owns project-wide priorities; the lesson registry owns lesson inventory and stable IDs; crosswalks own syllabus-statement traceability; source/tests/CI own implementation evidence. Do not duplicate full inventories here.

## Current task history

- `GOV-DEV-CONTROL-001`: implemented in the repository governance documentation. Exact final commit: `1a49c5b6fe61002f02149239d51b4177aea80513`. CI for that exact commit was not found in the previous check; do not claim CI verification.
- `GOV-LIVE-STATE-001`: implemented. Added this tracker and staged-reading/live-update requirements to the control protocol, `AGENTS.md`, `AI_START_HERE.md`, master register and session log. Implementation commit sequence culminated in `e28fada221d109fe9e44d17bb72d963a3514a0e5`.
- `GOV-RECONCILE-001`: completed as a documentation/evidence audit. Master register corrected to 326 concept checks (current PR description; 329 was stale); Growth count confirmed at 39; current Biology question-bank test asserts 297. Audit log entry and register updates committed in `987626e268407c60c20b4a9b4335483bd7ad9f29` and `d70c54145177ed932050af06b01980e3bdb86fcf`. Android CI passed on the pre-reconciliation head `e28fada221d109fe9e44d17bb72d963a3514a0e5`; the final documentation head still requires its own exact-head check.
- `BIO-JAMB-STATEMENT-AUDIT-001`: completed the C5 Ecology of Populations statement-level mapping. Six of ten requirements have direct assessment evidence; four remain PARTIAL. Corrected the lesson registry's stale 25/75 count and 26-mark rubric to 26/78 and 30 marks. Commits: crosswalk `b0a105e7b05f7f2bd76d77b52d1d6939f69b0c2d`, lesson audit `e9a3ee96b460e10c3cf957b7ea165fd650413094`, registry `9a89063e0bf0ee77a25e56b705fb04d76f141f3d`, master register `cd8ecb667ad8c2669f7a6b8e1448df7684933c60`, session log `9e5c08419ddbbc6ff9dfebd0ee942744162d1e9f`. No application source changed; current-head CI remains pending.
- `BIO-C5-ASSESSMENT-GAPS-001`: implemented four checks `bio-pop-27`–`bio-pop-30`; updated the test expectations and C5 mapping to 30 checks/90 distractor explanations. Source/test/docs commits are listed in the current task section. Automated tests and exact-head CI remain pending.
