# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD before this state refresh:** `12f482e313b41889fa73256351fc3ffcb7aedb07`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-C7-EXACT-HEAD-VERIFICATION-001`
- **Status:** IMPLEMENTED — targeted C7 assessment extension and regression tests committed; first exact-head CI failed Kotlin compilation on a missing comma after `bio-environment-30`. Corrected in `12f482e313b41889fa73256351fc3ffcb7aedb07`; fresh exact-head CI pending.
- **Area:** Biology academic assessment / JAMB C7 statement traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-environment` — Humans, Health and the Environment.
- **Current topic:** JAMB C7 — Humans and Environment.
- **Current objectives:** Disease ecology/transmission; pollution control; conservation/resource management; public-health and environmental agency roles.
- **Completed lesson extension:** Added eleven stable checks, `bio-environment-41`–`bio-environment-51`, for meningitis, schistosomiasis, used-oil/soil pollution control, Nigerian health/environment ministry mandates, Federal Ministry of Environment, Nigeria National Park Service, WWF/UNEP, renewable/non-renewable resource conservation decisions, and Cross River, Gashaka-Gumti and Old Oyo protected-area locations/importance.
- **Current lesson inventory:** 8 objective blocks (7 JAMB-mapped and 1 supplementary); 18 teaching points; 51 concept checks; 153 mapped distractor explanations. The eleven new checks use existing teaching points and do not add duplicate objectives or project routes.
- **Syllabus mapping:** The C7 statement matrix now marks all audited rows COVERED with direct assessment IDs. This is implementation/traceability evidence, not independent academic approval or proof of student mastery.
- **Preserved:** Existing lesson ID, prior stable check IDs, transmission-chain virtual lab, Pollution Explorer, guided investigation, community environmental-health project and 26-mark rubric.
- **Regression tests updated:** `JambBiologyDeepContentTest.environmentUnitMapsAllEightObjectivesAndFiftyOneChecksToTeachingPoints` expects 51/153 and validates the new stable ID range, unique IDs, four distinct options, valid answers, complete distractor mappings, minimum feedback length and teaching-point indices. `LearningCatalogTest.humansHealthEnvironmentDeepLessonCoversEightObjectivesAndAssessesEveryTeachingPoint` now expects 51 checks.
- **C5 verification completed:** Android CI run [47989483535](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47989483535) passed unit tests, debug APK build and artifact upload on exact baseline `811194cfa437a654427d93e5508656abcf771bab`. This run predates the C7 extension.
- **C7 CI status:** Run [47990258185](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47990258185) failed unit-test compilation on head `5de8615b03819bdeb0e244d17feaf05254283b11`; Kotlin reported `Expecting member declaration` at line 118 because the preceding `bio-environment-30` check lacked a trailing comma. Fixed the separator in `12f482e313b41889fa73256351fc3ffcb7aedb07`. Fresh CI for the correction commit is pending; do not advance to another lesson until unit tests, APK build and upload pass.
- **Files changed in this batch:** `app/src/main/java/com/kaycee/meritprep/JambBiologyEnvironmentContent.kt`; `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt`; `app/src/test/java/com/kaycee/meritprep/LearningCatalogTest.kt`; `docs/lesson-registry/biology/bio-environment-c7-matrix.md`; `docs/lesson-registry/biology/bio-environment.md`; `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `docs/DEVELOPMENT_SESSION_LOG.md`; `docs/AI_WORK_STATE.md`.
- **Outstanding:** Verify all 637+ unit tests, debug APK build and artifact upload on exact head `12f482e313b41889fa73256351fc3ffcb7aedb07`. The prior exact-head run failed at Kotlin compilation; the identified separator correction is now committed.
- **External acceptance still open:** WAEC primary-source confirmation, independent Biology/public-health review, practical-method review, external-resource rights validation and physical-device acceptance.
- **Next action:** Inspect Android CI for the exact current branch HEAD; once all stages pass, proceed to the next unfinished Biology syllabus requirement in the master register.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-C5-EXACT-HEAD-VERIFICATION-001` — CI passed all stages |
| Current task | `BIO-C7-EXACT-HEAD-VERIFICATION-001` — C7 extension implemented; exact-head CI pending |
| Subject / lesson | Biology / `bio-environment` |
| Topic / objectives | JAMB C7 Humans and Environment; disease ecology, pollution control, conservation, agency roles |
| Current totals | 8 objective blocks; 18 teaching points; 51 checks; 153 distractor explanations |
| Verification | C5 CI run 47989483535 passed all stages on its exact SHA. C7 run 47990258185 failed Kotlin compilation on the earlier head; separator correction `12f482e313b41889fa73256351fc3ffcb7aedb07` committed; fresh CI pending. No C7 test or APK claim yet. |
| Current blockers | C7 exact-head CI; WAEC primary-source confirmation, independent review, practical-method review, rights validation and device acceptance |
| Next action | Verify latest exact-head Android CI; do not start another lesson until the C7 source/test batch passes |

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
