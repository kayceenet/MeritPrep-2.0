# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** It is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `9e5c08419ddbbc6ff9dfebd0ee942744162d1e9f`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-C5-ASSESSMENT-GAPS-001`
- **Status:** READY — statement-level audit completed; implementation not yet started.
- **Area:** Biology academic coverage / JAMB syllabus traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-populations` — Ecology of populations and succession.
- **Current topic:** JAMB C5 — Ecology of Populations.
- **Current objective:** Existing Objective 2 — population change and regulation.
- **Exact next subtopics:** (1) limiting resources that produce competition; (2) biotic factors including food, pests, disease, predation, competition and reproductive ability; (3) abiotic factors including temperature, space, light, rainfall, topography, pressure and pH; (4) integrated population-pressure relationship only if a distinct assessment gap remains.
- **Completed:** Added a ten-row statement-to-teaching-to-assessment matrix in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`. Six requirements have direct assessment evidence; four are PARTIAL. Corrected the lesson registry to 26 checks / 78 distractor explanations and a 30-mark project rubric, matching the detailed lesson record and current source/test history.
- **Work in progress:** None. The next implementation batch has not begun.
- **Outstanding:** Add targeted checks for the four partial C5 requirements without duplicating existing IDs or rewriting the lesson. Preserve the six-objective structure and existing Examples/Lab/Project routes. Update relevant tests, crosswalk, lesson audit and registry.
- **Files changed in the completed audit:** `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`, `docs/lesson-registry/biology/bio-populations.md`, `docs/LESSON_DEVELOPMENT_REGISTRY.md`, `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`, `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Tests:** No automated tests run; the audit changed documentation only. Source and test assertions were inspected.
- **CI:** Exact-head CI passed on pre-audit commit `e28fada221d109fe9e44d17bb72d963a3514a0e5` in [run 47985446437](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47985446437). No run is available for the newer documentation-only head; do not claim current-head CI verification.
- **Academic/device gates:** Independent Biology review, WAEC primary-source confirmation, practical validation and physical-device acceptance remain open.
- **Next action:** Implement the targeted C5 Objective 2 checks described above; keep all existing IDs and activity routes intact.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-JAMB-STATEMENT-AUDIT-001` — C5 statement-level matrix completed; six COVERED and four PARTIAL |
| Current task | `BIO-C5-ASSESSMENT-GAPS-001` — ready to implement |
| Subject / lesson | Biology / `bio-populations` |
| Topic / objective | JAMB C5 Ecology of Populations / existing Objective 2 |
| Current subtopic | Competition-producing resources; biotic factors; abiotic factors; integrated population-pressure scenario if needed |
| Completed work | C5 ten-statement matrix; corrected registry counts 26/78 and project rubric 30 marks; no source IDs changed |
| Outstanding work | Targeted checks for four PARTIAL C5 assessment requirements, plus test and documentation updates |
| Verification | Documentation/source inspection only; no automated tests; exact-head CI for the latest documentation head unavailable |
| Latest audit commits | Crosswalk `b0a105e7b05f7f2bd76d77b52d1d6939f69b0c2d`; lesson audit `e9a3ee96b460e10c3cf957b7ea165fd650413094`; lesson registry `9a89063e0bf0ee77a25e56b705fb04d76f141f3d`; master register `cd8ecb667ad8c2669f7a6b8e1448df7684933c60`; session log `9e5c08419ddbbc6ff9dfebd0ee942744162d1e9f` |
| Known blockers | WAEC primary-source confirmation, independent academic review, practical validation, physical-device acceptance and exact-head CI for documentation changes |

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
