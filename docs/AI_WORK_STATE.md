# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence. Update it whenever work starts, advances, completes, is blocked or is handed over.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Last confirmed repository HEAD:** `cf2ca6002ae8436c69389e504f00fccfcbf7245a`  
**Related PR:** [#6](https://github.com/kayceenet/MeritPrep-2.0/pull/6)  
**State record:** Current snapshot; confirm actual branch HEAD before relying on it.

## Current work item

- **Task ID:** `BIO-D1-PRACTICAL-COVERAGE-002`
- **Status:** IMPLEMENTED; exact-head technical CI VERIFIED — the current D1 extension adds same-age pupil height/weight datasets and frequency graphs, structured colour-pattern recording, schematic fingerprint classification and six new direct concept checks, including habitat/genetic-constitution investigation. Exact-head Android CI [48132556436](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48132556436) passed on `cf2ca6002ae8436c69389e504f00fccfcbf7245a`: unit tests, debug APK build and artifact upload all succeeded. Artifact `MeritPrep-debug-apk`, ID `16200666349`, 20,732,758 bytes; uploaded archive SHA-256 `96c5eae90acdd5a0bb8db99a16770ff1a489c7307710be2e65daecd512fea25c`.
- **Area:** Biology academic assessment / JAMB D1 statement traceability.
- **Current subject:** Biology.
- **Current lesson:** `bio-variation` — Variation in Populations.
- **Current topic:** JAMB D1 — Variation in Populations.
- **Current objectives:** D1 practical skills: continuous measurement and frequency distributions; morphological colour-pattern observation; fingerprint classification; physiological variation and applications.
- **Completed lesson extension:** Added eleven stable checks, `bio-environment-41`–`bio-environment-51`, for meningitis, schistosomiasis, used-oil/soil pollution control, Nigerian health/environment ministry mandates, Federal Ministry of Environment, Nigeria National Park Service, WWF/UNEP, renewable/non-renewable resource conservation decisions, and Cross River, Gashaka-Gumti and Old Oyo protected-area locations/importance.
- **Completed C7 inventory:** 8 objective blocks (7 JAMB-mapped and 1 supplementary); 18 teaching points; 51 concept checks; 153 mapped distractor explanations. Exact-head CI [48098365243](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48098365243) passed on `e6fe2bcc7fda5818aef41aed9cc82de1324b3892`; APK artifact `16184607390` uploaded.
- **D1 verified predecessor:** Mode/median checks `bio-variation-19` and `-20`, mode calculations (including tied/no-mode cases) and adjacent-bar histogram passed exact-head CI [48102459536](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48102459536) on `cead0cbd7bf4fa95cfb2794f97a0aa42a5666ba3`.
- **Current D1 source inventory before practical extension:** 6 objectives; 12 teaching points; 20 checks; 60 distractor explanations. Practical extension adds `bio-variation-21`–`-25`; this follow-up adds `bio-variation-26` for habitat/genetic-constitution investigation. Current target: 6 objectives, 12 teaching points, 26 checks and 78 explanations. It extends the existing lab with synthetic same-age pupil height and weight datasets, colour-pattern records and schematic fingerprint classification. The complete 26-check batch is CI-verified on exact head `cf2ca6002ae8436c69389e504f00fccfcbf7245a`.
- **Syllabus mapping:** The C7 statement matrix now marks all audited rows COVERED with direct assessment IDs. This is implementation/traceability evidence, not independent academic approval or proof of student mastery.
- **Preserved:** Existing lesson ID, prior stable check IDs, transmission-chain virtual lab, Pollution Explorer, guided investigation, community environmental-health project and 26-mark rubric.
- **Regression tests updated:** `JambBiologyDeepContentTest.environmentUnitMapsAllEightObjectivesAndFiftyOneChecksToTeachingPoints` expects 51/153 and validates the new stable ID range, unique IDs, four distinct options, valid answers, complete distractor mappings, minimum feedback length and teaching-point indices. `LearningCatalogTest.humansHealthEnvironmentDeepLessonCoversEightObjectivesAndAssessesEveryTeachingPoint` now expects 51 checks.
- **C5 verification completed:** Android CI run [47989483535](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47989483535) passed unit tests, debug APK build and artifact upload on exact baseline `811194cfa437a654427d93e5508656abcf771bab`. This run predates the C7 extension.
- **C7 CI status:** Exact-head run [48098365243](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48098365243) passed on `e6fe2bcc7fda5818aef41aed9cc82de1324b3892`; APK artifact uploaded (ID `16184607390`, SHA-256 `5a5d13d5e6283f114b1026018d27b3d4864beccbcaa64abbf6cb32303e752c3e`).
- **Files changed in the current D1 batch:** `VariationLearningActivities.kt`; `JambBiologyVariationContent.kt`; `VariationLearningActivitiesTest.kt`; `JambBiologyDeepContentTest.kt`; `bio-variation.md`; `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`; `MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`; `AI_WORK_STATE.md`; `DEVELOPMENT_SESSION_LOG.md`.
- **Current D1 change:** Extend practical and applied coverage in the existing lesson; run exact-head CI on the complete source/test/documentation batch. Keep independent academic review, WAEC primary-source verification, practical-method review, resource-rights validation and physical-device acceptance open.
- **External acceptance still open:** WAEC primary-source confirmation, independent Biology/public-health review, practical-method review, external-resource rights validation and physical-device acceptance.
- **Next action:** Begin the next Biology syllabus audit at D2 Heredity: inspect the official JAMB statements, current lesson source/tests and crosswalk; identify one concrete teaching/assessment gap before editing. Keep WAEC primary-source confirmation, independent Biology review, practical-method review, resource-rights validation and physical-device acceptance open.

## Handover snapshot

| Field | Current value |
|---|---|
| Last completed task | `BIO-D1-ASSESSMENT-AUDIT-001` — exact-head CI passed on `cead0cbd7bf4fa95cfb2794f97a0aa42a5666ba3` |
| Current task | `BIO-D1-PRACTICAL-COVERAGE-002` — extend D1 practicals for measurement, colour observations and fingerprints |
| Subject / lesson | Biology / `bio-variation` |
| Topic / objectives | JAMB D1 Variation in Populations; height/weight measurement, colour-pattern observation, fingerprint classification and applied variation |
| Current totals | Existing verified predecessor: 6 objectives; 12 teaching points; 20 checks; 60 distractor explanations. Practical extension target: 25 checks / 75 explanations. |
| Verification | Exact-head Android CI [48132556436](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48132556436) passed on `cf2ca6002ae8436c69389e504f00fccfcbf7245a`; unit tests, debug APK build and artifact upload succeeded. Artifact ID `16200666349`, 20,732,758 bytes, archive SHA-256 `96c5eae90acdd5a0bb8db99a16770ff1a489c7307710be2e65daecd512fea25c`. |
| Current blockers | Current D1 practical extension exact-head CI; WAEC primary-source confirmation, independent Biology review, practical-method review and device acceptance |
| Next action | Audit D2 Heredity against the official JAMB statements and current lesson implementation; record a concrete teaching/assessment gap before changing source |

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
