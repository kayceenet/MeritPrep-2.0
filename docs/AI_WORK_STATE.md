# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest verified baseline:** `6afc6fbcf255c676c60e93f8f113b5868995cb5e`. Exact-head Android CI [48222415164](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48222415164) passed unit tests, debug APK build and upload. Artifact `MeritPrep-debug-apk`, ID `16245827618`, SHA-256 `41d7d725bd96502a7ad67809c265369f28f10f25955365f448c26b76d459797b`, expires 23 Dec 2026.  
**Recent verified batches:** Comparative cross-breeding data analysis passed exact-head CI [48225885590](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48225885590) on `74f5f490fe6d71655ef247cf15bc7974484c3b21`. Generational selective-breeding instruction passed exact-head CI [48227826991](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48227826991) on `fa05dd184b8eaf26b2880957f7aa09ce662d76c2`, including unit tests, debug APK build and artifact upload. Subsequent genetic-counselling and GMO biosafety edits are present on the branch but have not yet passed exact-head CI; cancelled/superseded workflows are not counted as verification.

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT. Objective 9 now has expanded insulin/interferon/enzyme teaching, a seventh recombinant-products Virtual Lab panel, four Quiz-bank items (`bio-her-015`–`-018`) and a separate 20-mark recombinant-product Project case study with three added verification questions. The Biology bank has 301 questions, balanced A/B/C/D = 76/75/75/75. Latest exact-head CI [48235874769](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48235874769) on `bb7ff4d0a2220bb05ace42139f681c8d9e49c167` ran 649 tests and failed two assertions: the project rubric test expected the word “quality” where the criterion says “purity”, and `LearningCatalogTest.originalBiologyQuestionsCoverEverySyllabusUnit` still expected 297 questions. Both test expectations have been corrected; no APK build or artifact was produced. Exact-head CI must be rerun.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity, with separately labelled WAEC extensions.
- **Current subtopic:** Recombinant medical products (Objective 9, teaching point index 0). Virtual Lab: seventh “Recombinant products” panel with five production stages. Project: separate referenced case-study task for insulin, interferon or therapeutic enzyme, with a 20-mark rubric and three additional verification questions; conventional breeding project retained. Quiz: four original bank questions `bio-her-015`–`-018`. Previous slices addressed Objective 8 GMO biosafety, Objective 7 genetic counselling, Objective 6 selective breeding, Objective 4 cross-breeding data analysis and Objective 3 linkage.
- **Reason for correction:** Previous `bio-heredity-36` repeated the random-fertilisation learning outcome already assessed by `bio-heredity-26`. Stable ID `-36` has been retained and retargeted to linked genes tending to be inherited together, with crossing over able to separate them. The teaching point already covers linkage; no extra objective or teaching point was added.
- **Current assessment inventory:** 10 objectives, 22 teaching points, 36 checks and 108 distractor explanations. The wider Biology practice bank now has 301 questions (up from 297), with balanced correct-answer positions A/B/C/D = 76/75/75/75. Checks `-31` and `-32` remain WAEC extensions. Check `-35` and retargeted `-36` map to Objective 3, point 0; `-26` remains Objective 3, point 1 for random fertilisation.
- **Verified recent head:** Exact-head CI [48227826991](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48227826991) passed unit tests, debug APK build and artifact upload for `fa05dd184b8eaf26b2880957f7aa09ce662d76c2`. This verifies the selective-breeding batch only; later genetic-counselling and biosafety edits are not covered.
- **Files changed in current batch:** `app/src/main/java/com/kaycee/meritprep/JambBiologyHeredityContent.kt`; `app/src/main/java/com/kaycee/meritprep/HeredityLearningActivities.kt`; `app/src/main/java/com/kaycee/meritprep/LearningCatalog.kt`; `app/src/main/java/com/kaycee/meritprep/BiologyQuestionBank.kt`; tests `JambBiologyHeredityContentTest.kt`, `HeredityLearningActivitiesTest.kt`, `LearningCatalogTest.kt`, `BiologyQuestionBankTest.kt`; `docs/AI_WORK_STATE.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/lesson-registry/biology/bio-heredity.md`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Outstanding acceptance:** Exact-head CI for the combined batch; detailed review of all 11 D2 outcomes; authoritative WAEC syllabus verification; independent Biology review; practical-method review; external-resource rights validation; physical-device acceptance.
- **Next action:** Verify exact-head CI after the two test-expectation corrections. If green, continue the remaining D2 statement-level audit and independent review; do not add concept checks merely to increase the count.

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
