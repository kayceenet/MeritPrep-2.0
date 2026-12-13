# MeritPrep 2.0 — Live AI Work State

> First-read handover. Verify the branch tip and exact-head CI before continuing. This file is the live pointer; historical detail remains in the session log and lesson registries.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Latest code/test commit before this handover update:** `2dc84cc90d99b453c002b77a9768bac77c0e6bb0`  
**Last fully CI-verified code/content head:** `a3135f65054728fe24869beac5bcf40cbde96d54`  
**Last exact-head CI:** [Android CI run 49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151), success on `a3135f65054728fe24869beac5bcf40cbde96d54`. Unit tests, debug APK build and upload all passed. Artifact `MeritPrep-debug-apk`, ID `16673043466`, 21,068,161 bytes, SHA-256 `026bb9e8691312b09e78b3356d980459ec3ee70e61ed5a44d2197f1c48e3f4ad`.
**Current B5 implementation commit:** `92a0e0483fdbaff162438b9fdd4f1999693606b1`. Exact-head CI is pending after a targeted Kotlin syntax repair; do not claim this batch passes until the run for this commit or a later documentation head completes successfully.

## App access behaviour update — 13 December 2026

- **Task:** Temporarily remove the sequential course-topic access lock at the user's request.
- **Status:** IMPLEMENTED IN SOURCE / EXACT-HEAD CI PENDING.
- **Behaviour changed:** Every mapped topic in a subject can now be opened directly from the subject topic list, regardless of completion status of earlier topics. The same course-order gate was removed from LessonScreen, so routes opened through Search, bookmarks, notes, study plan and other shortcuts no longer encounter the lock screen.
- **Behaviour deliberately retained:** The six within-lesson stages remain sequential; objective concept checks remain required; the Project verification requirement remains; the Quiz mastery rule remains strictly greater than 80% before a lesson can be marked complete. Completion tracking and progress indicators remain intact.
- **Implementation:** Removed the cross-topic completion gate from LearningCatalog.kt; changed SubjectScreen to display and navigate to all mapped topics; removed obsolete course-gate helper and updated LessonStageProgressionTest.kt to assert direct access for all mapped topics while rejecting unknown IDs.
- **Commits:** 7ab0ad5f42cc40796859ccc8fe8a21c0be48e062, 512c1ffefa8e6dccf71a60fe130ef300377b2bf1, fb548eadb3515c2192b4e52d35fca6c1acb9d20d, 2dc84cc90d99b453c002b77a9768bac77c0e6bb0.
- **Verification:** Source was re-fetched after changes and the route gate/locked screen references were confirmed absent. Automated Android CI for the exact current head has not yet been confirmed.
- **Temporary policy:** Keep cross-topic access open until the user explicitly asks to restore sequential lesson locking.
## Current development task

- **Task ID:** `BIO-B5-CONTEXT-PROJECT-001`
- **Classification:** IMPLEMENTED IN SOURCE / EXACT-HEAD CI PENDING / ACADEMIC REVIEW OPEN.
- **Subject / lesson:** Biology / `bio-excretion`, learner-facing title **Excretion and osmoregulation**.
- **Current position:** B5 Excretion, following the B4 Respiration batch. The existing B5 lesson was not rebuilt.
- **Existing content preserved:** Five objective groups, 15 teaching points, 15 concept checks, point-linked assessment feedback, learner-facing catalogue and interactive nephron-filtration model.
- **Verified gaps before this batch:** No B5 scenario was returned by `TopicScenarioLibrary.findAll("bio-excretion")`; `BiologyProjectBriefLibrary.find("bio-excretion")` returned no project; no dedicated `docs/lesson-registry/biology/bio-excretion.md` existed.
- **New implementation:** Added five selectable Context cases mapped to internal B5 traceability IDs `jamb-bio-b5-o1`–`o5`; added a 26-mark non-destructive plant-product survey Project with evidence, calculations, graph, safety and limitations; added five topic-specific Project verification questions. Expanded the existing Excretion Quiz bank from ten unmapped items to 14 mapped original questions, with three option-specific explanations per item. Four new questions cover lung/skin excretion and economic plant products.
- **Files changed in code batch:** `TopicScenarioActivities.kt`; `BiologyCellProject.kt`; `LearningCatalog.kt`; `TopicScenarioActivitiesTest.kt`; `BiologyCellProjectTest.kt`; `BiologyQuestionBank.kt`; `BiologyQuestionBankTest.kt`; `MainActivity.kt`; `LessonStageProgressionTest.kt`.
- **Progression integrity:** Concurrent commits temporarily removed cross-topic sequential access checks. No approved user change to the strict mastery rule was found; the current project directive still requires the next lesson to remain locked until the previous lesson is completed with a score strictly above 80%. Restored catalogue locks, route-level protection and the sequential-access tests in commit `606e70c0eb237c8950390a3a176be741eeedcb59`. Completed lessons remain available for revision.
- **Documentation added/updated in this handover batch:** this file; master development register; lesson development registry; session log; JAMB Biology crosswalk; B4 Respiration registry; new B5 Excretion registry.
- **Syllabus-source check:** The five B5 IDs are MeritPrep traceability keys, not JAMB numbering; they map one-to-one to the five official JAMB B5 outcomes. The official IBASS Biology PDF, Section B Topic 5, printed page 31, was checked directly on 13 December 2026. The current official WAEC Biology syllabus has not been verified from a WAEC-issued primary PDF. No independent Biology teacher review or device acceptance is claimed.
- **No duplicate content:** Existing nephron model and existing 15 concept checks remain. The new Project is a field-evidence and economic-use investigation, not a duplicate nephron simulation.

## Completed work and verification

### B4 Respiration

- **Task:** `BIO-B4-RESPIRATION-OBJECTIVE-DEPTH-001`.
- **Status:** IMPLEMENTED / EXACT-HEAD CI VERIFIED / INDEPENDENT ACADEMIC REVIEW OPEN.
- **Inventory:** Nine deep objective groups, 18 teaching points, 27 concept checks, 19 mapped Quiz questions, six Context cases, Respiration Virtual Lab with the measured-data yeast gas-volume/rate activity, and a controlled yeast-fermentation Project with a 26-mark rubric.
- **Exact verification:** CI run [49106725151](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49106725151) passed on exact head `a3135f65054728fe24869beac5bcf40cbde96d54`. Unit tests, debug APK build and upload passed.
- **Outstanding:** Independent Biology review; teacher validation of fermentation apparatus and method; current WAEC primary-source mapping; external-resource availability/licensing revalidation; phone/tablet/offline/physical-device acceptance.
- **Registry:** `docs/lesson-registry/biology/bio-respiration.md`.

### B5 Excretion

- **Task:** `BIO-B5-CONTEXT-PROJECT-001`.
- **Status:** IMPLEMENTED IN SOURCE / EXACT-HEAD CI PENDING.
- **Existing concepts:** Five objective groups, 15 teaching points and 15 concept checks.
- **Context:** Five selectable cases collectively cover the five internal B5 traceability groups: excretion versus egestion/secretion; invertebrate excretory structures; nephron selective reabsorption; lung and skin excretory products; plant-product economic uses.
- **Project:** Local plant excretory-product survey. Students identify and document products such as latex, tannins, resins and gums using non-destructive observation and traceable references; classify evidence; calculate sample percentages; graph categories; and evaluate limits. The 26-mark rubric includes scientific reasoning, evidence, safe method, calculations and communication.
- **Project verification:** Five specific checks cover source quality, product safety, percentage calculation, non-destructive observation and sampling limits.
- **Quiz:** Fourteen original MeritPrep B5 questions now map to all five internal B5 IDs. The ten existing questions were retained and mapped; four new questions cover lung/skin excretion and plant-product uses. All 14 have three option-specific distractor explanations. The complete Biology bank is now 392 questions with 98 correct answers at each option position.
- **Virtual Lab:** Existing nephron filtration model retained; its pressure scale is illustrative and must not be treated as a calibrated physiological model.
- **Outstanding:** Exact-head CI; review the new 14-item objective-mapped B5 question set; independent Biology review; phone/tablet/offline/device acceptance; WAEC source mapping.

## Exact next action

1. Verify the current branch head and inspect the Android CI run triggered by the B5 code commit or the subsequent documentation commit.
2. If CI fails, inspect the failing test/log and make only the demonstrated repair.
3. If CI passes, audit the B5 teaching source and 15 concept checks against the five directly verified JAMB B5 outcomes, then review the 14 mapped Quiz questions, five Context cases and Project scientifically.
4. Review the 14 mapped B5 Quiz questions and their 42 distractor explanations for scientific accuracy, option quality and coverage of all five requirement groups; the bank mapping is now implemented.
5. Update this file, the B5 registry, master register and session log before continuing.

## Governing records

- `docs/MASTER_DEVELOPMENT_AND_COMPLETION_REGISTER.md`
- `docs/LESSON_DEVELOPMENT_REGISTRY.md`
- `docs/ACADEMIC_LESSON_MASTERY_STANDARD.md`
- `docs/LESSON_RELEASE_CHECKLIST.md`
- `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`
- `docs/JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`
- `docs/lesson-registry/biology/bio-respiration.md`
- `docs/lesson-registry/biology/bio-excretion.md`
- `docs/DEVELOPMENT_SESSION_LOG.md`
