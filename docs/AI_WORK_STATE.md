# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** It is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `d70c54145177ed932050af06b01980e3bdb86fcf`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-JAMB-STATEMENT-AUDIT-001` (next task; not yet started)
- **Status:** READY — governance reconciliation `GOV-RECONCILE-001` completed and recorded. The next development batch is the statement-by-statement JAMB Biology audit.
- **Area:** Biology academic coverage / syllabus traceability.
- **Current topic / lesson / feature:** No lesson is being edited. Begin at the first unresolved or partial row in `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`.
- **Work already completed in this task:** Governance handover and staged-reading rules are implemented. The reconciliation checked the live tracker, master register, current PR #6 description, lesson registry, JAMB Biology crosswalk, Growth lesson tests, Biology question-bank test, README and exact-head CI.
- **Completed in the reconciliation:** Corrected the master register's stale deep-content count from 329 to 326, matching the current PR description (99 objectives across 16 deep units); confirmed `bio-growth` at 39 checks / 117 distractor explanations in the registry, crosswalk and topic test; confirmed the Biology question-bank regression test asserts 297 questions. No lesson or application source was changed.
- **Remaining:** The aggregate 326-check count is not yet protected by one cross-unit regression assertion. The current PR description and topic-level tests are the available evidence. WAEC primary-source verification, independent Biology review and device acceptance remain external gates.
- **Next action:** Inspect the first unresolved/partial JAMB Biology syllabus statement in the crosswalk, confirm its official wording and mapped teaching/assessment evidence, and implement only a demonstrated gap.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `GOV-RECONCILE-001` — stale/conflicting progress records reconciled; master register and session log updated |
| Current task | `BIO-JAMB-STATEMENT-AUDIT-001` — ready to start; first unresolved/partial JAMB Biology crosswalk statement not yet selected |
| Next queued task | Audit the first unresolved/partial row in `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; verify primary-source wording and evidence before editing |
| Lesson currently being edited | None; governance task completed |
| Subject/topic currently being edited | None; next task is repository-wide reconciliation |
| Verification | Android CI [47985446437](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47985446437) passed on exact pre-reconciliation head `e28fada221d109fe9e44d17bb72d963a3514a0e5`. Reconciliation documentation commits are newer and require exact-head CI; no current-head pass claimed yet. |
| Academic review | Not applicable to governance changes |
| Device verification | Not applicable to governance changes |
| Known blockers | Aggregate 326-check total lacks a single cross-unit regression assertion; WAEC primary-source confirmation, independent academic review and device acceptance remain external gates |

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
