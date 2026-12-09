# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test batch:** Heredity meiosis assessment source commit `295dd923343defcf15cb669fd9fd0f7335c1b750`; test commit `cda6bca4de8ebb1d8b8fb299abdd7aa3bc16453b`; latest branch commit before this repair `e12f112e6ce3d2090b7e7e3d1cd2b6a7f29b8c6b`. Exact-head CI [48220772700](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48220772700) failed one focused assertion after 641 tests completed: the test expected uppercase “Homologous chromosomes” while the correctly sentence-cased question begins “What is the key difference between homologous chromosomes…”. Production source compiled; APK build/upload were skipped. Test-only correction commit: `89c8b3fff01ffbce27459a60f3141269a77f117a`; exact-head CI for this repair is pending.  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT; latest issue is a test-only case-sensitivity defect in the regression assertion, not a teaching-content or Kotlin production-compilation defect. Fix committed as `89c8b3fff01ffbce27459a60f3141269a77f117a`; exact-head CI pending.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity, with separately labelled WAEC extensions.
- **Current subtask:** Assessment-depth review of chromosome structure, meiosis, allele segregation, independent assortment and random fertilisation. Four checks `bio-heredity-33`–`-36` were added without renumbering earlier IDs. The failing assertion now compares the lowercase scientific phrase without case sensitivity.
- **Implemented content:** Checks `-33`–`-36` respectively assess homologous chromosomes versus sister chromatids, reduction division in meiosis I, the `2^n` independent-assortment calculation for three chromosome pairs, and separate random unions of genetically varied gametes. Check `-03` is mapped to Objective 2, point 1 (meiosis/segregation); `-33` is Objective 2, point 0 (chromosome structure); `-34` Objective 2, point 1; `-35` Objective 3, point 0; `-36` Objective 3, point 1.
- **Lesson inventory:** 10 objectives, 22 teaching points, 36 concept checks and 108 distractor explanations. WAEC extensions `-31` and `-32` remain separately identified and are not counted as additional JAMB D2 outcomes.
- **Completed verification:** Earlier exact-head CI [48219744175](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48219744175) passed unit tests, debug APK build and upload for commit `9fc7d270b6e5b42bd586e292256dd1dca8f4db74`; it predates the 36-check assessment batch.
- **Latest failure and repair:** Run [48220772700](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48220772700) executed 641 tests and failed only `meiosisAndIndependentAssortmentChecksAssessTheCorrectTeachingPoints` at line 61 because a correctly lowercase question stem was compared with an uppercase literal. Changed the test to use `ignoreCase = true`; no production content changed. Repair commit `89c8b3fff01ffbce27459a60f3141269a77f117a` awaits exact-head CI.
- **Outstanding acceptance:** Exact-head CI for repair; continue statement-by-statement audit of all 11 JAMB D2 outcomes; verify WAEC primary syllabus; independent Biology review; practical/project-method review; external-resource rights review; physical-device acceptance.
- **Files in repair batch:** `app/src/test/java/com/kaycee/meritprep/JambBiologyHeredityContentTest.kt`; this work-state record; master register; lesson registry; Heredity lesson audit; JAMB Biology crosswalk; session log.
- **Next action:** Verify exact-head Android CI for `89c8b3fff01ffbce27459a60f3141269a77f117a`. If green, resume the next unverified JAMB D2 statement rather than adding checks without an evidenced gap.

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
