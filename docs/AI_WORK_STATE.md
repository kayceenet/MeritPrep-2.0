# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `d6fef9bf826389e9769335ce8702bc8419728e07`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-C5-EXACT-HEAD-VERIFICATION-001`
- **Status:** IMPLEMENTED — lesson extension and test corrections are committed; exact-head CI is running.
- **Area:** Biology academic assessment / JAMB syllabus traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-populations` — Ecology of populations and succession.
- **Current topic:** JAMB C5 — Ecology of Populations.
- **Current objective:** Existing Objective 2 — population change and regulation.
- **Completed lesson extension:** Added four stable checks: `bio-pop-27` limiting resources and competition; `bio-pop-28` biotic factors; `bio-pop-29` abiotic factors; `bio-pop-30` integrated population increase, limited resources, intraspecific competition and density-dependent disease. Existing six objectives and 15 teaching points remain unchanged.
- **Current lesson inventory:** 6 objectives; 15 teaching points; 30 concept checks; 90 mapped distractor explanations. Eleven checks were added in the `bio-pop-20`–`bio-pop-30` range.
- **Syllabus mapping:** All ten JAMB C5 requirements have direct concept-check evidence in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`. This is implementation/traceability evidence, not independent academic approval or proof of student mastery.
- **Preserved:** Existing check IDs, activity routes, Examples/Lab/Project/Quiz stages and learner-facing content except the targeted four-check addition.
- **First exact-head CI result:** Run [47986564207](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47986564207) on `a9f275907fc3a1a369a9be3b43f3cc4f9da6b174` compiled production and test sources, then failed 3 of 637 tests. Failures were stale test maintenance: Biomes count expected 30 instead of 26; Population Ecology expected 26 instead of 30; a question-stem assertion looked for resource wording located in the options. APK build/upload were skipped.
- **Corrected tests:** Per-lesson assertions now expect Biomes 26 checks / 78 explanations and Population Ecology 30 / 90. The `bio-pop-27` assertion checks its answer options for "limited" rather than the question stem. Final test correction commit: `c8b7af89a041f0908fdec7de280dd04ff99b37ef`.
- **Documentation reconciliation:** C5 crosswalk records 30/90; lesson registry records eleven added checks, `bio-pop-20`–`bio-pop-30`. Commits: `6f945eaa5cfdcc7267ecd44052d547507cf635df`, `dea4229191f1005041503bf441683ffce0c5d37c`.
- **Current CI:** Run [47989342484](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47989342484) is running on exact code/test commit `c8b7af89a041f0908fdec7de280dd04ff99b37ef`. The run must pass unit tests, debug APK build and artifact upload. Later documentation-only commits are recorded separately; verify the final branch HEAD before closing the task.
- **Files changed in this batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/lesson-registry/biology/bio-populations.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/DEVELOPMENT_SESSION_LOG.md`; `docs/AI_WORK_STATE.md`.
- **Outstanding:** Complete run 47989342484; fix only any reproducible failures it reports; verify tests, debug APK build and upload on the exact final head. Then proceed to JAMB C6.
- **External acceptance still open:** WAEC primary-source confirmation, independent Biology review, practical-method review and physical-device acceptance.
- **Next action:** Inspect the result of Android CI run 47989342484 and verify its unit-test, APK-build and artifact-upload stages.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-C5-ASSESSMENT-GAPS-001` — four targeted checks added; all ten C5 requirements mapped |
| Current task | `BIO-C5-EXACT-HEAD-VERIFICATION-001` — exact-head CI running |
| Subject / lesson | Biology / `bio-populations` |
| Topic / objective | JAMB C5 Ecology of Populations / existing Objective 2 |
| Current totals | 6 objectives; 15 teaching points; 30 checks; 90 distractor explanations |
| Verification | First CI: 637 tests, 3 stale assertion failures. Corrected tests committed; run 47989342484 is in progress on exact code/test SHA |
| Current blockers | Await current CI result; WAEC primary-source confirmation, independent review and device acceptance remain open |
| Next action | Verify run 47989342484; do not proceed to C6 until all required CI stages pass |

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
- `GOV-RECONCILE-001`: reconciled Biology deep-content count to 326, Growth to 39 checks, and Biology question-bank test expectation to 297. See master register and session log.
- `BIO-JAMB-STATEMENT-AUDIT-001`: audited JAMB C5; initial six of ten requirements had direct assessment, four were partial. The detailed crosswalk audit is retained.
- `BIO-C5-ASSESSMENT-GAPS-001`: added `bio-pop-27`–`bio-pop-30`, bringing the lesson to 30 checks / 90 distractor explanations; all ten C5 requirements now have direct concept-check evidence.
- `BIO-C5-EXACT-HEAD-VERIFICATION-001`: first CI exposed stale per-lesson test expectations. Corrected Biomes to 26/78, Population Ecology to 30/90, and the resource-wording assertion. Exact-head run 47989342484 is now in progress.
