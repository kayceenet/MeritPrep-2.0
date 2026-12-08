# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `e97c171670141d7735f3280c17f5b987536aa52d`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-C5-EXACT-HEAD-VERIFICATION-001`
- **Status:** IMPLEMENTED — source and targeted test corrections are committed; exact-head automated verification remains pending.
- **Area:** Biology academic assessment / JAMB syllabus traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-populations` — Ecology of populations and succession.
- **Current topic:** JAMB C5 — Ecology of Populations.
- **Current objective:** Existing Objective 2 — population change and regulation.
- **Completed implementation:** Added four stable checks: `bio-pop-27` limiting resources and competition; `bio-pop-28` biotic factors; `bio-pop-29` abiotic factors; `bio-pop-30` integrated population increase, limited resources, intraspecific competition and density-dependent disease. Existing six objectives and 15 teaching points remain unchanged.
- **Current lesson inventory:** 6 objectives; 15 teaching points; 30 concept checks; 90 mapped distractor explanations. Eleven checks were added in the `bio-pop-20`–`bio-pop-30` range.
- **Syllabus mapping:** All ten JAMB C5 requirements have direct concept-check evidence in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`. This is implementation/traceability evidence, not independent academic approval or proof of student mastery.
- **Preserved:** Existing check IDs, activity routes, Examples/Lab/Project/Quiz stages and learner-facing content except the targeted four-check addition.
- **Work in progress:** Verify corrected tests and debug APK build on the exact final branch HEAD.
- **CI evidence:** Run [47986564207](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47986564207) ran on exact code head `a9f275907fc3a1a369a9be3b43f3cc4f9da6b174`. Kotlin compilation succeeded; 637 tests ran, 3 failed. The failures were test maintenance errors: Nigerian Biomes expected 30/90 instead of 26/78; Population Ecology expected 26/78 instead of 30/90; and a population assertion searched the question stem for wording present in its options. APK build/upload were skipped.
- **Targeted corrections committed:** Test expectation fixes: `6509a6557d0a35fa2cf2c418893e869b3c30fcbf`, `cdfea0f5f1806d6d42ee5144ffda96c4dea4b036`, `e6224923ed2b23d1c9caa58c77460c63926929a0`. C5 crosswalk and registry corrections: `6f945eaa5cfdcc7267ecd44052d547507cf635df`, `dea4229191f1005041503bf441683ffce0c5d37c`. Master register: `883d8cb9d03dc7036ab914229ee3890c611cfe7a`. Session log: `e97c171670141d7735f3280c17f5b987536aa52d`.
- **Latest exact-head CI:** No workflow run is currently available for the corrected commits. The available GitHub connection can inspect/rerun existing runs but does not expose a workflow-dispatch operation. A new run must be triggered through repository Actions or a normal push.
- **Automated tests:** Corrected assertions have not yet been executed. Do not claim pass.
- **APK:** No APK was built for the failed run or corrected head.
- **Files changed in this batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/lesson-registry/biology/bio-populations.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/DEVELOPMENT_SESSION_LOG.md`; `docs/AI_WORK_STATE.md`.
- **Outstanding:** Trigger exact-head CI; resolve any remaining genuine failures; require unit tests, debug APK build and artifact upload to pass. Then update exact verification evidence and proceed to JAMB C6.
- **External acceptance still open:** WAEC primary-source confirmation, independent Biology review, practical-method review and physical-device acceptance.
- **Next action:** Trigger Android CI on the latest branch HEAD and verify all unit tests, debug APK build and artifact upload before moving to C6.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-C5-ASSESSMENT-GAPS-001` — four targeted checks added; all ten C5 requirements mapped |
| Current task | `BIO-C5-EXACT-HEAD-VERIFICATION-001` — corrected tests awaiting exact-head CI |
| Subject / lesson | Biology / `bio-populations` |
| Topic / objective | JAMB C5 Ecology of Populations / existing Objective 2 |
| Current totals | 6 objectives; 15 teaching points; 30 checks; 90 distractor explanations |
| Verification | First exact-head run failed 3 of 637 tests; targeted test fixes committed; no rerun yet |
| Current blockers | Need new exact-head CI trigger; WAEC primary-source confirmation, independent review and device acceptance remain open |
| Next action | Trigger Android CI on the latest branch HEAD; do not proceed to C6 until tests and APK build pass |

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
- `GOV-RECONCILE-001`: reconciled Biology deep-content count to 326, Growth to 39 checks, and Biology question bank test expectation to 297. See master register and session log.
- `BIO-JAMB-STATEMENT-AUDIT-001`: audited JAMB C5; initial six of ten requirements had direct assessment, four were partial. The detailed crosswalk audit is retained.
- `BIO-C5-ASSESSMENT-GAPS-001`: added `bio-pop-27`–`bio-pop-30`, bringing the lesson to 30 checks / 90 distractor explanations; all ten C5 requirements now have direct concept-check evidence.
- `BIO-C5-EXACT-HEAD-VERIFICATION-001`: first CI run found three stale test assertions; corrected those assertions and stale lesson inventory documentation. Exact-head rerun is pending.
