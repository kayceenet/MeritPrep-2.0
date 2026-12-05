# MeritPrep 2.0 — Master Project Completion Tracker

**Purpose:** Single live status board for delivery. Update this file after each implementation run. Do not repeat completed work unless a regression is found or new evidence invalidates the status.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `fix/lesson-crash-diagnostics`  
**Last recorded commit:** `b927abfa84b1a48e125c1c6706b73a47de00497d`  
**Status key:** [x] verified complete for the stated scope · [~] partly implemented / evidence incomplete · [ ] not complete · [!] release blocker

## 1. Platform and engineering

- [x] Kotlin + Jetpack Compose application foundation exists.
- [x] Lesson classroom and subject/topic navigation exist.
- [x] Debug build and CI workflow exist.
- [x] Lesson-stage sequence is enforced in code: Concepts → Examples → Context → Virtual Lab → Project → Quiz.
- [x] Regression tests cover sequential stage unlocks and required completion evidence.
- [~] Latest commit CI: unit tests passed; debug APK build and artifact upload were still running at last check. **Recheck run 47555379628 before claiming build success.**
- [!] Physical Android 10/Huawei device verification has not been recorded for the latest changes.
- [~] Confirm persistence/recovery of every lesson-stage completion and concept-check state across app restarts.

## 2. Learning experience and assessment

- [x] Six lesson pillars are represented in the lesson flow.
- [x] Quiz gate requires at least 80% before the next lesson is unlocked.
- [~] Biology cell lesson now has eight section-mapped concept checkpoints with four options and explanatory feedback; this is a first benchmark lesson, not yet a course-wide rollout.
- [~] Project completion evidence is gated; audit the quality and persistence of project checks across all lessons.
- [~] Lesson depth and assessment quality require topic-by-topic academic review.
- [~] Add granular concept checks to the remaining lessons, mapped to individual examinable concepts, with explanations for correct and incorrect options.
- [ ] Verify remediation, fresh reassessment and skill-level mastery across recall, explanation, application and practical/data skills.

## 3. Syllabus and course coverage

- [~] JAMB Biology, Chemistry and Physics topic/statement crosswalk documents exist.
- [~] Biology has 24 mapped learning units and 24 crosswalk rows; statement-level teaching evidence and independent academic sign-off remain incomplete.
- [~] Chemistry has an 18-topic JAMB map; statement-level completeness and academic sign-off remain incomplete.
- [~] Physics has a 39-topic JAMB map; statement-level completeness and academic sign-off remain incomplete.
- [!] WAEC primary-source syllabus verification is incomplete for the current crosswalk set; secondary reproductions remain provisional.
- [ ] Complete official statement-by-statement JAMB and WAEC mapping for every subject offered.
- [ ] Record overlap and board-specific differences, then verify every mapped statement has lesson, teaching and assessment evidence.
- [ ] Obtain and record qualified subject-specialist review before describing content as academically approved.
- [!] Full all-subject JAMB + WAEC coverage is not complete. The roadmap records other subjects as starter content only.

## 4. Biology delivery snapshot

- [x] 24 Biology lesson drafts are mapped to 24 syllabus units.
- [x] 264 original Biology objective-practice items are recorded as original/unverified, not official past questions.
- [x] 15 original WAEC-style structured-response tasks exist; independent review remains pending.
- [x] 198 Biology revision cards exist.
- [x] Biology CBT, mistake notebook and study-planner foundations are implemented.
- [~] Biology practical prototypes and native simulations exist; they are not yet a complete practical examination system.
- [~] Independent academic approval is pending for Biology lessons, questions and marking guidance.
- [ ] Complete Biology concept-level checks and evidence-based lesson review before marking any lesson fully complete.

## 5. Chemistry, Physics and other subjects

- [~] Introductory Chemistry and Physics learning/simulation prototypes exist.
- [~] JAMB Chemistry and Physics mapping documents exist; statement-level validation remains.
- [~] WAEC Chemistry and Physics provisional crosswalks exist; primary-source verification remains.
- [ ] Complete and academically review full Chemistry course.
- [ ] Complete and academically review full Physics course.
- [ ] Build and verify all remaining JAMB/WAEC subjects; no subject may be marked complete from a topic count alone.

## 6. Visuals, simulations and practicals

- [x] Science media integration standard and resource catalogue exist.
- [x] Native Biology interactive models and selected Physics/Chemistry prototypes exist.
- [~] Topic-by-topic media audit is incomplete.
- [~] External resource permissions/availability and offline fallbacks require per-resource verification.
- [ ] Ensure every relevant syllabus concept has an appropriate visual, animation, simulation or guided practical activity.
- [ ] Verify each virtual practical against the relevant examination skill, including apparatus, variables, method, readings, tables, graphs, calculations, conclusion, errors and safety where applicable.

## 7. App quality and release

- [x] A previous CI run completed unit tests, debug APK build and artifact upload (historical run 45661633907; not evidence for the latest commit).
- [~] Current progression changes have unit-test success recorded; latest exact-commit build/artifact result is pending recheck.
- [ ] Verify lesson navigation, scrolling, compact header, objective jumps, menus, touch targets, large text and no-overlap behaviour on small screens.
- [ ] Verify persistence, offline use, app restart recovery and data migration.
- [ ] Complete device testing on supported Android versions and record device/build details.
- [ ] Run release build, inspect crash logs, verify APK checksum and publish a tested installable artifact.
- [ ] Complete privacy, accessibility, performance and security review.

## 8. Immediate execution queue (work only from this list)

1. [ ] Recheck CI run [47555379628](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47555379628) and record exact result/artifact.
2. [ ] Inspect lesson progress persistence; fix only if a defect is confirmed.
3. [~] Roll out the new section-mapped concept-check pattern beyond Biology cell; its eight-check coverage test is committed, and exact-commit CI is pending.
4. [ ] Complete and academically review one Biology lesson end-to-end as the quality benchmark, then apply the proven template in batches.
5. [ ] Verify official WAEC syllabus sources and update provisional crosswalk statuses.
6. [ ] Expand subject coverage in priority batches, with syllabus evidence and tests attached to each batch.
7. [ ] Final device and release verification.

## 9. Rules for updating this tracker

- Tick [x] only when the exact scope has implementation evidence and required tests/review have passed.
- Use [~] when implemented but incomplete, unreviewed or not fully verified.
- Use [!] for a release blocker or a claim that cannot safely be made.
- Never tick a task because a document/specification exists when the feature/content itself is not implemented.
- Never repeat a completed item in progress reports unless a regression or new requirement is found.
- Every work session must update this tracker with commit SHA, CI run, artifact status and the next unfinished item.
- The detailed per-lesson acceptance checklist remains `docs/LESSON_RELEASE_CHECKLIST.md`; academic approval remains `docs/ACADEMIC_REVIEW_CHECKLIST.md`; syllabus evidence remains in the subject crosswalks and `docs/OFFICIAL_SYLLABUS_SOURCE_REGISTER.md`.

## 10. Latest work log

- **2026-12-05 —** Sequential lesson-stage gating and regression tests committed through `b927abfa84b1a48e125c1c6706b73a47de00497d`. Exact-commit CI run [47555379628](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47555379628) succeeded and produced the `MeritPrep-debug-apk` artifact (19,242,680 bytes; SHA-256 `2616cfdb3ef3e8ab4cf50bc64a67906f645573e818013d75239da8a18e9f3e93`; expires 19 December 2026).
- **2026-12-05 —** Biology cell lesson upgraded to eight section-mapped concept checkpoints; checkpoint-coverage unit test added. Commits: `60672b68ddd89d7394a86ab12dd67426b0b38bf1`, `261dbbdd9c07d41f8059afd36cc270b7122598f7`, `d1c6046e760c36ab06c01cc9b744ed1a3109361d`. Exact-commit CI run [47568859531](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47568859531) was still in progress at last check; unit-test/build/artifact success is not yet confirmed.
