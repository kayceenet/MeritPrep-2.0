# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever development starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest verified baseline:** `65b010b2402848dbb2028c6f26337167025af771`. Exact-head Android CI [48236310547](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48236310547) passed all unit tests, debug APK build and upload. Artifact `MeritPrep-debug-apk`, ID `16251973462` (20,758,099 bytes), is available in the run artifacts. This pass includes the recombinant-products teaching, seventh Virtual Lab panel, four Quiz items, 20-mark Project case study and the two corrected test expectations. The subsequent X-linked teaching/example and focused regression test commits are newer and still require exact-head CI.

## Current work item

- **Task ID:** `BIO-D2-STATEMENT-AUDIT-001`
- **Status:** IN DEVELOPMENT. Objective 9 now has expanded insulin/interferon/enzyme teaching, a seventh recombinant-products Virtual Lab panel, four Quiz-bank items (`bio-her-015`–`-018`) and a separate 20-mark recombinant-product Project case study with three added verification questions. The Biology bank has 301 questions, balanced A/B/C/D = 76/75/75/75. Exact-head CI [48236310547](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48236310547) passed all unit tests, debug APK build and artifact upload on `65b010b2402848dbb2028c6f26337167025af771`. Subsequent X-linked inheritance teaching changes (pedigree interpretation, conditional probabilities and their regression test) are implemented in commits `44336b0b923fbb32e6790bcf4fba95c51e39c59d` and `0998d40ffdc064469edbbf7aae73a99f8c3a49e7`; exact-head CI for these newer changes is pending.
- **Subject / lesson:** Biology / `bio-heredity` — Heredity and Genetics.
- **Syllabus topic:** JAMB D2 — Heredity, with separately labelled WAEC extensions.
- **Current subtopic:** Sex-linked inheritance (Objective 5, teaching point index 1). The example now works through all four outcomes for carrier mother `XᴴXʰ` × unaffected father `XᴴY`, distinguishes 25% affected-child risk from 50% affected-son risk, and explains the relevant conditional probability and pedigree clues. Teaching now explains hemizygosity and the absence of father-to-son transmission. Previous slices addressed Objective 9 recombinant medical products, Objective 8 GMO biosafety, Objective 7 genetic counselling, Objective 6 selective breeding, Objective 4 cross-breeding data analysis and Objective 3 linkage.
- **Reason for correction:** Previous `bio-heredity-36` repeated the random-fertilisation learning outcome already assessed by `bio-heredity-26`. Stable ID `-36` has been retained and retargeted to linked genes tending to be inherited together, with crossing over able to separate them. The teaching point already covers linkage; no extra objective or teaching point was added.
- **Current assessment inventory:** 10 objectives, 22 teaching points, 36 checks and 108 distractor explanations. The wider Biology practice bank now has 301 questions (up from 297), with balanced correct-answer positions A/B/C/D = 76/75/75/75. Checks `-31` and `-32` remain WAEC extensions. Check `-35` and retargeted `-36` map to Objective 3, point 0; `-26` remains Objective 3, point 1 for random fertilisation.
- **Verified recent head:** Exact-head CI [48236310547](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48236310547) passed on `65b010b2402848dbb2028c6f26337167025af771`; job `148072221831` completed setup, unit tests, debug APK build and upload successfully. Artifact ID `16251973462`. This verifies the recombinant-products Project/Quiz batch and corrected tests, but not the subsequent X-linked teaching changes.
- **Files changed in current batch:** `app/src/main/java/com/kaycee/meritprep/JambBiologyHeredityContent.kt`; `app/src/main/java/com/kaycee/meritprep/HeredityLearningActivities.kt`; `app/src/main/java/com/kaycee/meritprep/LearningCatalog.kt`; `app/src/main/java/com/kaycee/meritprep/BiologyQuestionBank.kt`; tests `JambBiologyHeredityContentTest.kt`, `HeredityLearningActivitiesTest.kt`, `LearningCatalogTest.kt`, `BiologyQuestionBankTest.kt`; `docs/AI_WORK_STATE.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/lesson-registry/biology/bio-heredity.md`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/DEVELOPMENT_SESSION_LOG.md`.
- **Outstanding acceptance:** Exact-head CI for the combined batch; detailed review of all 11 D2 outcomes; authoritative WAEC syllabus verification; independent Biology review; practical-method review; external-resource rights validation; physical-device acceptance.
- **Next action:** Verify exact-head Android CI for the X-linked inheritance teaching and regression test. If green, continue the remaining D2 statement-level academic review and reconcile the lesson against the full official syllabus; do not add concept checks merely to increase the count.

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
