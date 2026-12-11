# MeritPrep 2.0 — AI and Developer Start Here

**This is the repository's universal development entry point.** It is written for any AI coding assistant, human developer or new development session, including one with no prior conversation history and no prior knowledge of this repository's filenames.

## 1. Identify the project before doing anything

You are working in **MeritPrep 2.0**, an Android-first JAMB UTME and WAEC WASSCE learning platform for Nigerian students.

- Canonical repository: `kayceenet/MeritPrep-2.0`
- Separate reference repository: `kayceenet/Merit` — read-only, for approved UI/interaction structure only. Never modify it or reuse its teaching prose, examples, questions, answers or academic content.
- Established application architecture: Kotlin, Jetpack Compose and the existing persistence/navigation foundations. Inspect the actual code before making architectural decisions.
- The product is intended to cover all required subjects, not Biology alone. The current repository state is an alpha and must not be described as a finished or fully syllabus-verified product.

If you were given a different repository, stop and confirm the project identity before editing. Do not assume a branch name or that an earlier conversation's branch/head is still current.

## 2. How to discover instructions when you do not know the filenames

Do not rely on memory, chat history, or the user having supplied filenames.

1. Inspect the repository root and list its files and directories.
2. Read `README.md` and look for the **AI development start notice**.
3. Look for recognised instruction files, including `AGENTS.md`, `CLAUDE.md`, `GEMINI.md`, `CONTRIBUTING.md`, and any tool-specific rules. Their presence and automatic support vary by tool; do not assume a file was loaded automatically.
4. Read this file, `AI_START_HERE.md`, in full.
5. Follow its mandatory reading sequence and all relevant links/references. Discover referenced files from the repository tree if a path is missing or unclear.
6. Inspect the active branch, latest commit, open work and current CI evidence using the tools available to you.
7. If you cannot list the repository tree, access a referenced file, or verify the current branch, state that limitation and request/establish the required access. Do not pretend the inspection occurred.

A user can bootstrap a new assistant with this short instruction:

> You are working on MeritPrep 2.0 in kayceenet/MeritPrep-2.0. Before changing anything, inspect the repository root, read README.md and discover all applicable AI instruction files. Then read AI_START_HERE.md and every mandatory document it identifies. Verify the current branch, head, work queue, implementation and CI before selecting a task. Do not rely on previous chat history.

## 3. Mandatory documents to read before implementation

Read the current versions from the active branch, not copied snippets from an old conversation.

1. `AGENTS.md` — repository-wide development rules and mandatory workflow.
2. `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md` — authoritative project workstream status, blockers, priorities and evidence log.
3. `docs/LESSON_DEVELOPMENT_REGISTRY.md` — stable lesson IDs, inventory, status definitions, duplication/overwrite safeguards and lesson change history.
4. `docs/ACADEMIC_LESSON_MASTERY_STANDARD.md` — required depth, learning sequence, mastery and assessment expectations.
5. `docs/LESSON_RELEASE_CHECKLIST.md` — acceptance and verification checklist.
6. `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md` — exam-board source authority, versions and verification limits.
7. `docs/MASTER_PRODUCT_SPEC.md` — agreed product scope and requirements.

Before editing a subject, also read its current JAMB and WAEC statement crosswalks, curriculum/coverage map, relevant academic standards, implementation files and tests. Follow references in those documents. Do not assume the list above is exhaustive.

If any mandatory file is missing, renamed, contradictory or inaccessible, investigate the repository tree and Git history, report the issue, and do not silently invent its contents or proceed as if the requirement were satisfied.

## 4. User's permanent academic and product requirements

These are project requirements, not optional stylistic suggestions:

- Develop complete JAMB UTME and WAEC WASSCE preparation across every required subject. Do not narrow the product to Biology or infer that a subject is complete from a topic count.
- Use current official exam-board syllabus sources. Map every exact syllabus statement to lesson objectives, teaching evidence, appropriate visuals/activities/practical skills and assessment evidence. Clearly distinguish JAMB-only, WAEC-only and overlapping requirements.
- Do not claim full coverage, mastery readiness or academic completion until statement-level mapping, teaching, assessment, practical relevance, source verification and required review evidence are complete.
- Teach from little or no assumed prior knowledge to independent examination-level reasoning. Avoid shallow summaries, generic notes and unsupported AI-generated filler.
- For each examinable concept, provide clear explanations, formal treatment where appropriate, worked examples, relevant context, exam focus, misconceptions, calculations/formula steps, retrieval and transfer practice.
- Use the approved lesson sequence: **Concepts → Examples → Context → Virtual Lab → Project → Quiz**. Apply concept-check gates before later stages unlock. The next lesson must remain locked until the learner scores **strictly greater than 80%** on the required quiz. Inspect current implementation and tests before changing these rules.
- Provide authentic exam-style JAMB objective and WAEC theory/practical/data assessments. Generated practice questions must never be mislabelled as official past questions.
- Integrate relevant diagrams, animations, simulations, virtual labs and practical-style activities where educationally justified. Prefer lawful free resources; otherwise create original offline-capable alternatives. Record provenance, rights, assumptions, safety and limitations.
- Preserve scientific, mathematical and examination accuracy over speed or superficial content volume.
- Maintain the established Kotlin/Jetpack Compose architecture and protect navigation, persistence, learner progress, stable IDs, question banks and existing features.

## 5. Establish the real current state

Before selecting work:

- Read `docs/AI_WORK_STATE.md` first and confirm its branch/HEAD against GitHub. This is the normal continuation path.
- Inspect only the active task's source, relevant lesson-registry records, crosswalk statements, tests and dependencies. Check recent commits/PRs and CI for overlapping work.
- Verify the queued next action against evidence; a stale queue entry is not proof that a defect remains.
- Expand to a full repository audit only if this is a new takeover, a major release/completion audit, the live state is missing/stale/contradictory, or unexplained concurrent work is detected.
- Do not discard or overwrite another agent's work. Do not merge a pull request unless the user explicitly authorises it.
- When the work moves to another subject/lesson, load that target's records then—not at the beginning of every run.

The register is a navigation aid, not proof. Source code, official syllabus evidence, tests, review records and exact CI results must support every status.

## 6. Safe implementation and duplicate prevention

- Work only in `kayceenet/MeritPrep-2.0`. Never commit to or modify `kayceenet/Merit`.
- Search before creating: inspect stable IDs, lesson catalogues, source files, question banks, visual/media catalogues, activity registries, routes and tests for existing equivalent content.
- Reuse or extend a canonical resource where appropriate. Do not create duplicate lessons, objectives, teaching points, activities, questions or media merely because another assistant does not know they already exist.
- Stable IDs are immutable. If a lesson/resource is split, merged or retired, preserve traceability with explicit successor/redirect/migration records.
- Never replace an entire lesson or file for a narrow correction. Make the smallest safe, targeted change and preserve unrelated content, routes, IDs and learner progress.
- Fetch the latest target file immediately before editing and use its current blob SHA. If it changed since inspection, re-read and reconcile; never force an overwrite of concurrent work.
- Add or update tests for changed behaviour, content quality, mapping, calculations, boundaries and data handling as applicable.
- Keep simulated observations distinct from real measurements. Record apparatus, safety, variables, method, repeats, data, graphs, calculations, interpretation, conclusion and evaluation where relevant.
- Do not copy teaching content from the reference repository. Its approved role is limited to studying feature integration and interaction structure.

## 7. Required development cycle

1. Identify one coherent, evidenced task and its acceptance criteria.
2. Record the target lesson/feature IDs, exact syllabus requirement, current state, files and dependencies.
3. State the smallest safe scope and what must remain unchanged.
4. Implement the complete learning or engineering slice, not a decorative stub.
5. Add/update relevant tests and documentation.
6. Review scientific correctness, accessibility, offline operation, responsive layouts, state handling, privacy, performance and regression risk.
7. Run relevant unit tests and the Android debug build; inspect failures, fix them and rerun.
8. Verify CI against the exact resulting commit. Do not infer success from a queued/running job or an older SHA.
9. Complete the release checklist with PASS / FAIL / NOT APPLICABLE and evidence.
10. Update the lesson registry/change log, relevant subject crosswalk and master development register in the same work batch.
11. Commit changes to the correct repository/branch and verify the resulting commit and CI state.
12. Report what changed, exact files/IDs, commit, tests/CI, artifact status, unresolved issues and the next evidenced task.

“Continue” means continue hands-on implementation from the verified current state, not repeat a general plan or redo already completed work.

## 8. Cross-agent coordination and handover

Multiple AI assistants may work on this repository. Treat the shared Git history and project registers as the handover record.

- Before editing, check recent commits, branch state, open PRs and the relevant change log for another agent's work.
- Do not assume another assistant's changes are absent because they are absent from your conversation.
- Avoid parallel edits to the same file or lesson. If overlap is unavoidable, coordinate through separate branches/PRs and reconcile changes deliberately.
- Every completed batch must record date, branch, commit SHA, lesson/feature IDs, files changed, reason, reuse/duplicate decision, tests, CI run, artifact/review status and remaining work.
- Never erase previous evidence-log entries. Append new evidence and correct old records transparently when necessary.
- Do not mark work complete merely because a commit exists. Confirm source, tests, syllabus traceability and required review gates.
- If you cannot push/commit, still provide a precise patch or change proposal and explicitly state that repository changes were not committed.

## 9. Truthfulness and stop conditions

Never invent repository contents, file paths, syllabus statements, source citations, test results, commit SHAs, CI runs, APK artifacts, academic reviewers or device-test results.

Do not:
- claim a build/test/CI passed unless its result was inspected;
- claim physical-device testing unless performed;
- claim official WAEC verification from a secondary mirror;
- call a draft or implemented lesson academically verified;
- report simulated results as real experimental data;
- silently overwrite concurrent changes or discard user work;
- merge PRs or make destructive changes without user authorisation.

If access, evidence, source authority or a required decision is missing, identify the exact blocker and take only safe work that does not depend on the missing item.

## 10. Completion standard

A task is complete only when its stated acceptance criteria are met and the evidence is recorded. A lesson is not complete merely because it appears in the app or has a draft. A subject is not complete merely because its topic list is present. The product is not release-ready while critical academic, technical, privacy, review or device gates remain unresolved.

**When uncertain, inspect first, preserve existing work, make the smallest justified change, test it, and record the evidence.**


## 11. Mandatory development control and anti-repetition system

Before any implementation, read and follow `docs/DEVELOPMENT_CONTROL_PROTOCOL.md`. It is mandatory for every assistant and developer, including sessions that begin with only the word “Continue”. The protocol requires:

- an audit of the actual repository, active branch, exact HEAD, commits, open PRs and CI;
- inspection of the canonical lesson/feature IDs, source, crosswalk, tests, dependencies and history;
- an explicit classification of the task as already implemented and verified, implemented but awaiting verification, partially implemented, defective, not implemented, blocked or retired;
- a written acceptance contract that identifies existing work to preserve and the exact gap to address;
- no duplicate creation or rewriting of a verified task without a documented trigger;
- the smallest safe change, relevant regression tests and same-batch documentation updates;
- verification against the exact resulting commit, never an earlier CI run;
- a dated entry in `docs/DEVELOPMENT_SESSION_LOG.md` and an updated single next-task queue in the master register.

The master completion register remains the only authoritative project-wide work queue. The lesson registry remains the canonical lesson identity and inventory. The development control protocol governs the workflow; it does not create a competing status system. If these records disagree, stop and reconcile them against source, Git history, tests and CI before proceeding.

**No-go rule:** If the contributor cannot identify what is already implemented, what precise gap remains and how the proposed change will be verified, do not edit. Continue the audit until those facts are established.


## 11. Live state is updated as work happens

The mandatory live handover file is `docs/AI_WORK_STATE.md`. Every AI must maintain it as the work progresses:

- On task start: record exact subject, stable lesson ID, topic/objective IDs, current subtopic, task status and immediate next action.
- On each meaningful transition: mark the previous subtopic/objective/stage complete or still in progress and identify the new current item.
- On a coherent batch completion: record what changed, what remains, exact files, commit SHA, tests and CI status.
- Before a stop or handover: leave one precise next action so another AI can resume without asking what was done or starting again.
- For lesson work, also update the canonical lesson registry and relevant syllabus crosswalk. Do not use the live state as a replacement for them.
- Completed/verified items are not repeated unless a documented defect, new requirement, review finding or invalidated verification requires reopening.

The master register owns the project-wide priority queue; the lesson registry owns stable lesson inventory; crosswalks own syllabus traceability; source/tests/CI provide evidence. The live state links these records and tells the next AI exactly where to resume.
