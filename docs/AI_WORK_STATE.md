# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** It is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this final state refresh:** `590439fb026f2cc0e0cbf48ddc4f0f7830947717`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `GOV-LIVE-STATE-001`
- **Status:** IMPLEMENTED — live tracker and staged-read rules committed; exact-head CI verification remains pending.
- **Area:** Development governance / cross-agent handover.
- **Current topic / lesson / feature:** Not a course lesson. This task establishes live tracking for every course lesson, topic, objective, app feature and technical task.
- **Work already completed in this task:** User requirement clarified: every AI must record its exact current work, completed work, unfinished work, next sequence item, verification and affected files/commit; no completed work should be repeated.
- **Completed in this task:** Created this live state file; updated `AGENTS.md`, `AI_START_HERE.md`, `docs/DEVELOPMENT_CONTROL_PROTOCOL.md`, the master register and append-only session log. Routine continuation now uses staged reading rather than rereading all subject documentation.
- **Remaining in this task:** Check CI against the final commit SHA; no CI result is claimed yet.
- **Next action after this task:** `GOV-RECONCILE-001` — reconcile conflicting project counts/statuses against source, registries and CI. Do not rewrite lesson content during that audit.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `GOV-DEV-CONTROL-001` — development control protocol and append-only session log created |
| Current task | None; `GOV-LIVE-STATE-001` implemented, awaiting exact-head CI check |
| Next queued task | `GOV-RECONCILE-001` — evidence-based reconciliation of stale/conflicting project records |
| Lesson currently being edited | None; governance task completed |
| Subject/topic currently being edited | None; next task is repository-wide reconciliation |
| Verification | Documentation changes committed; exact final-head CI check pending |
| Academic review | Not applicable to governance changes |
| Device verification | Not applicable to governance changes |
| Known blockers | Conflicting content counts and historical baselines still need repository-level reconciliation; WAEC primary-source confirmation, independent academic review and device acceptance remain external gates |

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
- `GOV-LIVE-STATE-001`: implemented. Added this tracker and staged-reading/live-update requirements to the control protocol, `AGENTS.md`, `AI_START_HERE.md`, master register and session log. Implementation commit sequence culminated in `590439fb026f2cc0e0cbf48ddc4f0f7830947717`; this state refresh is the final handover snapshot. CI still needs checking against the resulting final commit.
