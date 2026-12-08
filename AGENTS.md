# Universal AI onboarding requirement

This repository may be continued by ChatGPT, Claude, Gemini, other AI coding agents or human developers. Do not assume prior conversation history or prior knowledge of repository filenames. At the start of every new development session, inspect the repository root, read `README.md` and `AI_START_HERE.md`, then follow the complete discovery and mandatory reading procedure in `AI_START_HERE.md`. This requirement applies even if your tool automatically loads `AGENTS.md`.

The universal entry point defines the cross-agent handover, project scope, user requirements, academic standards, safe editing procedure, verification rules and reporting requirements. Tool-specific files must not create competing sources of truth.

# Mandatory MeritPrep 2.0 instructions

At the start of every continuation, read this file and `docs/AI_WORK_STATE.md` first. Confirm the actual branch/HEAD and read the active task in `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`. Then load only the relevant lesson-registry entry, syllabus crosswalk statements, source files, tests and standards for that task. Do NOT reread every subject's files on every run. Use the full onboarding pack (`AI_START_HERE.md`, complete master register, lesson registry, academic standard, release checklist, syllabus source register and product specification) for a new project takeover, major audit, or when the live state is missing, stale or contradictory. Follow `docs/DEVELOPMENT_CONTROL_PROTOCOL.md`.

The master development and completion register is the central progress index. Check the current branch/head against its last recorded baseline, verify evidence before relying on a status, and update the register after every implementation or verification batch. Do not leave it stale when work is committed.

## Scope
- Work only in `kayceenet/MeritPrep-2.0`; never modify the separate original `kayceenet/Merit` repository.
- Preserve the Kotlin/Jetpack Compose architecture, existing navigation, database, progress, assessments, question banks and wider subject scope.
- Inspect actual source, topic IDs, APIs and tests before editing. Never guess mappings or claim unverified coverage.
- Before modifying a lesson, follow `docs/LESSON_DEVELOPMENT_REGISTRY.md`: confirm its stable lesson ID, current source/version, syllabus/objective mapping, existing resources, dependencies and change history. Search for duplicates before creating content.
- Never replace an entire lesson/file to make a narrow correction. Make the smallest safe targeted edit; preserve existing content, routes, IDs and learner progress. Re-fetch the latest file and use its current SHA before each update; reconcile concurrent changes instead of overwriting them.
- Record every lesson-level change in the lesson registry/change log, update the relevant crosswalk and tests, and preserve retired IDs with redirects/migration notes.
- “Continue” means continue hands-on implementation, not provide only a plan.

## Academic requirements
- Map every current official JAMB and WAEC syllabus statement individually to teaching, visualisation, activity, practical competence where relevant, and assessment evidence. A secondary WAEC syllabus mirror is a provisional working source only; verify against a direct WAEC source before academic sign-off.
- Teach from zero assumed knowledge to independent examination-level application: prerequisites, plain explanation, formal scientific treatment, worked examples, diagrams/animations, misconception correction, retrieval, transfer and exam practice.
- Integrate relevant activities inside the correct lessons. Links are supplementary, never substitutes for original learning experiences.
- Build original offline-capable animations, simulations, diagrams and virtual labs where appropriate free/licensed resources are unavailable. Respect copyright and licence terms.
- Virtual labs must include briefing, apparatus, safety, variables, method, prediction, experiment, observations/readings, repeats where relevant, data tables, graphs, calculations, interpretation, evidence-based conclusion, evaluation and assessment.
- Clearly label simulated data and illustrative indices. Never represent simulation outputs as real measurements. Document equations, units, assumptions, boundaries and limitations.
- Provide JAMB objective and WAEC theory/practical assessment appropriate to each syllabus statement, with explanations, marking logic and remediation.
- Scientific, mathematical, pedagogical and examination accuracy take priority over speed or superficial quantity.

## Mandatory procedure each run
1. Read the academic standard and release checklist.
2. Inspect repository state, current commit, relevant implementation, official syllabus mapping, tests and real topic IDs.
3. Identify specific syllabus gaps; avoid duplicate activities and incorrect routing.
4. Implement a coherent learning slice, not a decorative control or isolated content stub.
5. Add/update tests for calculations, boundary cases, topic mappings and data handling.
6. Review accessibility, offline operation, state correctness, scientific limitations, performance and regressions.
7. Run relevant tests and Android build. Inspect logs, fix failures and rerun.
8. Complete checklist with PASS/FAIL/NOT APPLICABLE and evidence. Do not hide unresolved failures.
9. Update `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md` with the batch outcome, exact commit/CI/artifact evidence and remaining gaps.
10. Commit to this repository and verify the exact commit and CI result. Report APK artifacts only when verified.
11. Report what was actually completed, what remains, and the next target. Never claim 100% syllabus coverage prematurely.

Do not claim physical-device testing unless performed. Do not invent sources, syllabus requirements, data, paths or artifact links. If an operation times out, inspect repository state before retrying to avoid duplicate commits. Every run must consult the standard and checklist, even for apparently small changes.

## Reference-repository boundary

`kayceenet/Merit` is a read-only reference for user-interface structure and interaction architecture only. You may study and reproduce structural patterns such as lesson pillars, navigation, animation placement, illustration cards, practical-lab workspaces, activity flows, feedback patterns and visual hierarchy. **Never copy, import, paraphrase or adapt its course-content write-ups, explanations, worked examples, question wording, answers, scenarios, experiment instructions, marking points or other teaching prose.** All MeritPrep 2.0 academic content must be independently authored, scientifically checked and mapped to its own JAMB/WAEC syllabus evidence. Do not modify the reference repository.


## Development-control enforcement (mandatory)

Before any edit, follow `docs/DEVELOPMENT_CONTROL_PROTOCOL.md`. It requires a repository/branch/HEAD audit, duplicate search, explicit task classification, a written acceptance contract, smallest-safe-change implementation, same-batch register updates and exact-commit verification. A task already implemented and verified is frozen unless a documented new requirement, regression or review finding justifies reopening it. A task must not be called NOT IMPLEMENTED merely because the current assistant has not seen it. Append every coherent batch to `docs/DEVELOPMENT_SESSION_LOG.md`. The master register owns the single active work queue; do not create a competing queue.


## Live work-state requirement
- Treat `docs/AI_WORK_STATE.md` as the first-read handover pointer on every continuation.
- Update it whenever a task starts, advances to another topic/objective/lesson, reaches a coherent milestone, becomes blocked, completes or is handed over.
- Record exact subject, stable lesson/topic/objective IDs, current subtopic, completed work, unfinished work, next action, files changed, commit SHA, tests and CI status.
- For lesson work, update the canonical lesson registry and relevant syllabus crosswalk in the same batch. The live state points to these records; it does not replace them.
- Never redo completed/verified work without a documented reopening trigger. Leave one exact next action for the next AI.
