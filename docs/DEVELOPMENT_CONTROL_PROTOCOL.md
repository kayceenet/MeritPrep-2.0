# MeritPrep 2.0 — Development Control Protocol

**Status:** Mandatory repository workflow  
**Applies to:** Every AI assistant, coding agent and human contributor  
**Authority:** This protocol operationalises `AGENTS.md`, `AI_START_HERE.md`, the master completion register and the lesson registry. It does not replace academic or technical acceptance standards.

## 1. Non-negotiable rule

**Inspect, classify, then act. Never restart work from conversation memory.**

The repository is the shared source of truth. Chat history is not a task ledger. A new session must reconstruct the current state from the active branch, commits, source files, registries, tests and CI.

No lesson, feature, question set, activity, visual or documentation item may be recreated until the existing implementation and history have been searched.

## 2. Required session-start audit — staged, not repetitive

**For an existing project continuation, read `docs/AI_WORK_STATE.md` first.** Confirm the actual branch and HEAD, then inspect only the active task and its dependencies. Do not reread every subject crosswalk, every lesson file or the entire documentation pack on every run.

Use the lightweight path when the state file, branch and task records agree:

1. Confirm repository is `kayceenet/MeritPrep-2.0`; never write to `kayceenet/Merit`.
2. Read `AGENTS.md`, `docs/AI_WORK_STATE.md` and the active task entry in the master register.
3. Confirm branch, exact HEAD SHA, relevant recent commits/PRs and CI for the current or target commit.
4. Read only the target lesson/feature's registry entry, relevant syllabus crosswalk statements, source files, tests and directly required standards.
5. Search for equivalent implementation only within the relevant IDs/files/catalogues before creating anything new.
6. If the task changes subject or lesson, load that subject's relevant records before editing; do not preload unrelated subjects.

Use the full onboarding/audit path only for a genuinely new project takeover, major release/completion audit, missing or contradictory state, unexplained HEAD movement, suspected concurrent edits, or when the active task cannot be safely understood from the live state and targeted records. In those cases, read `README.md`, `AI_START_HERE.md`, the full master register, lesson registry, academic standard, release checklist, syllabus source register and applicable product specification, then reconcile the evidence.

If the state file is stale or conflicts with Git history/source, stop relying on it, reconcile the discrepancy, and update it before implementation. If a required source, tool or record is inaccessible, record that as a blocker. Do not guess, recreate from memory or silently treat missing evidence as proof that work does not exist.

## 3. Task classification and permitted action

Every candidate task must receive exactly one classification:

| Classification | Meaning | Permitted action |
|---|---|---|
| ALREADY IMPLEMENTED + VERIFIED | Requirement exists and its required evidence passes. | Freeze it. Do not repeat or rewrite. |
| IMPLEMENTED, VERIFICATION PENDING | Source exists; one or more required checks are missing. | Run the missing checks only. Fix only an evidenced failure. |
| PARTIALLY IMPLEMENTED | Some acceptance criteria pass; specific gaps remain. | Complete only the listed gaps. Preserve passing work. |
| DEFECT | Existing behaviour/content demonstrably violates a requirement. | Make the smallest targeted correction and add regression coverage. |
| NOT IMPLEMENTED | Repository inspection confirms no adequate implementation exists. | Create the missing work using established IDs and architecture. |
| BLOCKED | Work depends on unavailable source, approval, device, access or decision. | Record owner/evidence needed; move to independent work. |
| SUPERSEDED / RETIRED | A documented successor replaces the old item. | Do not revive it; preserve redirects/migration history. |

A task may not be labelled NOT IMPLEMENTED merely because the current assistant has not seen it. It must be established by repository search and source inspection.

## 4. Evidence required before editing

Create a short task record containing:

- Task ID and subject/feature.
- Stable lesson, objective, activity, question or feature IDs.
- Exact syllabus statement or product requirement.
- Current implementation locations and current status.
- What already works and must be preserved.
- Specific gap or defect, with evidence.
- Acceptance criteria and tests that will prove the change.
- Expected files to change and dependencies.
- Duplicate search performed and result.

If the gap cannot be stated precisely, do not start implementation. Improve the audit first.

## 5. Smallest-safe-change rule

- Extend the canonical implementation; do not create parallel versions.
- Never rewrite a whole lesson to correct one missing concept, check, question or route.
- Preserve stable IDs, routes, learner progress, persistence and existing accepted content.
- Do not change unrelated question counts, mappings or UI while addressing a narrow task.
- Before writing, fetch the latest version of each target file and use its current blob SHA. Reconcile changes made since the audit; never overwrite concurrent work.
- Group related changes into one coherent batch. Avoid separate commits for trivial edits that belong together.
- A passing task is frozen unless a new requirement, regression or explicit review finding justifies reopening it.

## 6. One task, one acceptance contract

Before implementation, write measurable acceptance criteria. Examples:

- Every specified syllabus statement maps to a stable lesson/objective and evidence.
- Every teaching point has the required explanation and assessment link.
- Every concept check has valid options, correct-answer feedback and distinct explanations for incorrect options.
- A practical activity contains the method, variables, safety, observations/data, analysis and evaluation required by the academic standard.
- A UI change preserves navigation, saved progress, offline behaviour and responsive layouts.
- Relevant tests fail before the fix where practical and pass after it.

Do not invent arbitrary counts. Derive counts from the actual canonical source and make tests assert the intended invariants, not stale hard-coded totals that must be manually edited whenever content legitimately grows. Where a total is a deliberate requirement, document its source and update it in the same batch.

## 7. Verification and completion states

Track implementation and verification separately.

- **IMPLEMENTED:** source exists.
- **TESTED:** relevant local automated checks pass.
- **CI VERIFIED:** GitHub Actions passes on the exact recorded commit SHA.
- **ACADEMICALLY REVIEWED:** qualified reviewer and review evidence are recorded.
- **DEVICE VERIFIED:** actual supported device test is recorded.
- **COMPLETE:** all acceptance gates applicable to that task are satisfied.

A CI pass on an earlier commit does not verify a later head. A successful compile does not prove academic completeness. Never upgrade status without evidence.

## 8. Required end-of-batch transaction

Every coherent implementation batch must finish with all of the following:

1. Review the diff for unintended changes and duplicate content.
2. Run relevant unit tests, quality checks and Android build.
3. Resolve failures caused by the batch; do not hide or weaken valid tests to get a green run.
4. Update the lesson registry and subject crosswalk for lesson-level work.
5. Update the master register with the exact result, remaining gap and next task.
6. Append a dated entry to the development session log.
7. Commit to the correct branch.
8. Inspect CI for the exact resulting commit; record run URL, conclusion and artifact details only when confirmed.
9. If CI is pending, mark it pending and do not claim verified.
10. Report completed work, preserved existing work, files/IDs changed, commit, tests, CI, blockers and the single next task.

Documentation updates are part of the same batch, not deferred housekeeping.

## 9. Single active work queue

The master completion register owns the priority queue. At any time it must identify:

- **Next task:** one clearly defined task to start.
- **In progress:** task ID, owner/agent and branch.
- **Awaiting verification:** exact missing gate.
- **Blocked:** reason and evidence/decision needed.
- **Recently completed:** commit and evidence.
- **Frozen/verified:** tasks not to be repeated absent a new trigger.

Do not start a second overlapping task on the same lesson or files. If another agent is working there, inspect its branch/PR and coordinate rather than duplicating it.

## 10. Reopening a completed task

A completed or verified task may be reopened only when one of these is recorded:

- a new syllabus version or newly verified syllabus statement;
- a reproducible regression;
- a specific academic-review finding;
- a new product requirement approved by the user;
- a failed or invalidated verification result.

The reopening record must state the trigger, affected IDs, evidence, scope of rework and why existing evidence is no longer sufficient. Do not reopen merely to improve wording, recount items or reformat documentation without a demonstrated need.

## 11. Development session log template

Append one entry per coherent batch to `docs/DEVELOPMENT_SESSION_LOG.md`:

```markdown
## YYYY-MM-DD — [short task title]

- Agent/contributor:
- Repository / branch:
- Starting HEAD:
- Task ID:
- Classification:
- Target lesson/feature IDs:
- Syllabus/product requirement:
- Audit evidence inspected:
- Existing work preserved:
- Exact gap addressed:
- Files changed:
- Tests/checks run:
- CI run and exact commit:
- Artifact / academic review / device status:
- Result: IMPLEMENTED / TESTED / CI VERIFIED / COMPLETE / BLOCKED
- Remaining gaps:
- Next task:
```

Never delete or silently rewrite old entries. Correct historical errors with a dated correction entry and explain the evidence.

## 12. Session handover rule

At the end of every session, leave the repository in a state where another assistant can continue without the chat:

- registers reflect the current state;
- the session log records the work;
- the active queue names the next task;
- commits and CI evidence are linked;
- unfinished work and blockers are explicit.

The next assistant must independently verify the recorded HEAD and queue before continuing.

**Enforcement principle:** If the contributor cannot show what is already present, what is missing and how the change will be verified, the contributor is not ready to edit.


## 13. Live work-state update — mandatory for every task

`docs/AI_WORK_STATE.md` is the first-read handover pointer for every continuation. It must be maintained throughout the work, not merely at the end of a long session.

- At task start, set the task ID, subject/feature, stable lesson/topic/objective IDs, exact current subtopic, status and next action.
- When moving to another lesson, topic, objective, stage or coherent implementation milestone, update the current-work fields and completed/in-progress checklist.
- At each coherent batch end, record exact files changed, commit SHA, tests, CI state, blockers and the next item in sequence.
- Before stopping, handing over or switching to another subject, update the live state so the next AI can continue at the precise unfinished point.
- For lesson work, update the canonical lesson registry and relevant crosswalk as well; the live state is not a substitute for those records.
- Never erase completed items to make a task appear new. Mark them completed/frozen and point to their evidence. Reopen only under the triggers in Section 10.
- Keep exactly one active next action. If several independent tasks exist, leave them in the master register's prioritised queue and identify only the next one here.
- A new assistant must not repeat completed/verified work. It verifies the recorded commit and opens only the source/tests necessary for the next action.

A task is not handed over until the live state, master register, applicable lesson registry/crosswalk and append-only session log agree.