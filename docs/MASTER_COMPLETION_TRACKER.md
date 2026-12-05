# MeritPrep 2.0 — Master Project Completion Tracker

**Purpose:** Single live status board for delivery. Update this file after each implementation run. Do not repeat completed work unless a regression is found or new evidence invalidates the status.

**Repository:** `kayceenet/MeritPrep-2.0`  
**Working branch:** `fix/lesson-crash-diagnostics`  
**Last recorded implementation commit:** `f8f8b1f6ea451ec14ac4e0eb4e507e2fb52d0ecb`  
**Status key:** [x] verified complete for the stated scope · [~] partly implemented / evidence incomplete · [ ] not complete · [!] release blocker

## 1. Platform and engineering

- [x] Kotlin + Jetpack Compose application foundation exists.
- [x] Lesson classroom and subject/topic navigation exist.
- [x] Debug build and CI workflow exist.
- [x] Lesson-stage sequence is enforced in code: Concepts → Examples → Context → Virtual Lab → Project → Quiz.
- [x] Regression tests cover sequential stage unlocks and required completion evidence.
- [x] Exact-commit CI passed for cell/classification checkpoint implementation: run [47572422476](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47572422476) produced a debug APK (19,247,587 bytes; SHA-256 `ac50013d4d4f78823762e7657a2d56c9a0c2174a6b8ff1ed7f20f53265f411c2`; expires 19 December 2026).
- [!] Physical Android 10/Huawei device verification has not been recorded for the latest changes.
- [~] Confirm persistence/recovery of every lesson-stage completion and concept-check state across app restarts.

## 2. Learning experience and assessment

- [x] Six lesson pillars are represented in the lesson flow.
- [x] Quiz gate requires at least 80% before the next lesson is unlocked.
- [x] Biology cell lesson has nine concept checkpoints explicitly mapped in order to all nine teaching sections; UI displays the mapped section heading and feedback. Exact-commit CI passed in run [47572294120](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47572294120).
- [x] Biology classification lesson has nine concept checkpoints explicitly mapped in order to all nine teaching sections; exact-commit CI passed in run [47572422476](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47572422476).
- [~] Project completion evidence is gated; audit the quality and persistence of project checks across all lessons.
- [~] Lesson depth and assessment quality require topic-by-topic academic review.
- [~] Roll out granular concept checks to the remaining lessons, mapped to individual examinable concepts, with explanations for correct and incorrect options; ten Biology lessons now have full section-level checkpoint sets in source; eight (cell, classification, adaptation, plant anatomy, nutrition, transport, respiration and excretion) have passed exact-commit CI. Support and movement and reproduction have been added with section-mapping tests; their exact-commit CI runs are pending.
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
- [~] Seventeen Biology lessons now have section-level concept checks in source; 15 have passed exact-commit CI. Soil ecology and conservation has eight section-mapped checks and Humans, Health and the Environment has nine; both have matching exact-order/validity tests and await exact-commit CI. Independent academic review remains outstanding.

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
- [~] Cell/classification implementation has a successful exact-commit APK artifact. Adaptation and plant anatomy passed exact-commit CI; nutrition, transport, respiration and excretion are under exact-commit CI verification. No artifact for the latest combined source is confirmed.
- [ ] Verify lesson navigation, scrolling, compact header, objective jumps, menus, touch targets, large text and no-overlap behaviour on small screens.
- [ ] Verify persistence, offline use, app restart recovery and data migration.
- [ ] Complete device testing on supported Android versions and record device/build details.
- [ ] Run release build, inspect crash logs, verify APK checksum and publish a tested installable artifact.
- [ ] Complete privacy, accessibility, performance and security review.

## 8. Immediate execution queue (work only from this list)

1. [ ] Recheck CI run [47555379628](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47555379628) and record exact result/artifact.
2. [ ] Inspect lesson progress persistence; fix only if a defect is confirmed.
3. [~] Continue the section-mapped concept-check rollout beyond the 15 CI-verified Biology lessons; Soil Ecology (8 checks) and Humans, Health and the Environment (9 checks) have exact mapping/validity tests, pending CI.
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
undefined

- **2026-12-05 —** Cell and classification checkpoint sets passed exact-commit CI. Run [47572422476](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47572422476) produced APK artifact SHA-256 `ac50013d4d4f78823762e7657a2d56c9a0c2174a6b8ff1ed7f20f53265f411c2`. Added eight section-mapped checkpoints and exact mapping tests to adaptation and plant-anatomy lessons. Latest source/test commit: `35fb6e32d9759db8ef6fd19bf1070062cc1c0b1c`; CI runs [47573261596](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573261596), [47573270832](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573270832) and [47573303445](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573303445) were still running at tracker update; verify latest branch run before claiming success. No APK for the combined latest changes is confirmed.


- **2026-12-05 —** Added eight section-mapped checkpoints to Biology adaptation and plant anatomy, plus eight to nutrition and nine to transport. Exact mapping tests were added for all four. Adaptation test CI passed at [47573270832](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573270832); plant anatomy content build passed at [47573303445](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573303445), but its exact test commit remains pending. Nutrition [47573654314](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573654314), transport [47573674130](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573674130), and the preceding plant anatomy test run [47573316086](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573316086) were still running at this update. Latest source/test commit: `2c5779a436623785766bdfcfeab18bd865e6f1f8`. No APK for these combined changes is confirmed.


- **2026-12-05 —** Added eight section-mapped checkpoints each to Biology nutrition and respiration, nine to transport and nine to excretion. Added exact section-order and answer-quality tests for all four. Earlier exact CI runs now confirm adaptation [47573270832](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573270832) and plant anatomy [47573316086](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573316086). Nutrition [47573654314](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573654314), transport [47573674130](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573674130), respiration [47573740067](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573740067) and excretion [47573780963](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573780963) were still running when recorded. Latest source/test commit: `5751b3339b2797a3a5625f7bac910ea2de0cdbb6`; no APK for this combined batch is confirmed.


- **2026-12-05 —** Nutrition, transport, respiration and excretion section-mapped concept-check sets and exact section-order tests passed exact-commit CI: nutrition [47573654314](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573654314), transport [47573674130](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573674130), combined test [47573685575](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573685575), respiration [47573740067](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573740067), excretion [47573780963](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573780963), latest combined test [47573796911](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47573796911). All completed successfully.
- **2026-12-05 —** Added eight section-mapped concept checks to Support and Movement and a test asserting one valid checkpoint per teaching section in exact order. Source commit [0e3d5b6](https://github.com/kayceenet/MeritPrep-2.0/commit/0e3d5b6e342a611d97321877577e92b2fa6d8181); test commit [c0b89f9](https://github.com/kayceenet/MeritPrep-2.0/commit/c0b89f9aacd158db91b74c4cbfb5d51efb8bb6d9). Exact-commit CI run [47574889134](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47574889134) is still in progress at tracker update.
- **2026-12-05 —** Added nine section-mapped concept checks to Reproduction and an exact section-order/validity test. Source commit [32e4cad](https://github.com/kayceenet/MeritPrep-2.0/commit/32e4cad7457a1df4a44894c0932caa62bbab1bbc); test commit [7942f36](https://github.com/kayceenet/MeritPrep-2.0/commit/7942f36c1bc731c2865cfa41c3661e444e6c24f1). Exact-commit CI is queued; no pass or APK is claimed for these latest changes.

- **2026-12-05 —** Support and movement and reproduction passed exact-commit CI, including the new per-section concept-check mapping tests: Support and movement [47574889134](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47574889134), Reproduction [47574964075](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47574964075), tracker [47575006226](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575006226). This raises the verified Biology checkpoint rollout to ten lessons.
- **2026-12-05 —** Added ten section-mapped checks to Growth and Development with exact-order and validity tests. Source [47eb1f8](https://github.com/kayceenet/MeritPrep-2.0/commit/47eb1f8cdda356e41543505b0db51365da201973); tests [d8f55ff](https://github.com/kayceenet/MeritPrep-2.0/commit/d8f55ff2bffb825090a205b061a997952eb04141). CI [47575629723](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575629723) was still running when recorded.
- **2026-12-05 —** Added nine section-mapped checks to Coordination, Control and Homeostasis with exact-order and validity tests. Source [4d2cf76](https://github.com/kayceenet/MeritPrep-2.0/commit/4d2cf7669ed568568840a5b9ea9d02c3e3398c8c); tests [5d82a73](https://github.com/kayceenet/MeritPrep-2.0/commit/5d82a739b6e50572672d32a34afed105bddea29d). Exact-commit CI pending; no pass is claimed.

- **2026-12-05 —** Added eight section-mapped concept checks to Factors Affecting the Distribution of Organisms, with exact section-order and checkpoint validity tests. Source [abf050e](https://github.com/kayceenet/MeritPrep-2.0/commit/abf050e697a4d86776fd124fd977dc9bd1747744); tests [6724250](https://github.com/kayceenet/MeritPrep-2.0/commit/672425034e011121739079f9f806fe9cce0df640). Exact-commit CI pending; no pass is claimed.

- **2026-12-05 —** Added nine section-mapped concept checks to Ecological Relationships and Energy Flow, with exact section-order and checkpoint validity tests. Source [18f6cad](https://github.com/kayceenet/MeritPrep-2.0/commit/18f6cad33956124cb9c6c43308e09dc387aac2ee); tests [067b6cd](https://github.com/kayceenet/MeritPrep-2.0/commit/067b6cd2fb5074cb13b344dd14003f17ab4ee915). Exact-commit CI pending; no pass is claimed.

- **2026-12-05 —** Growth and Development and Coordination, Control and Homeostasis passed exact-commit CI, including per-section checkpoint order and validity tests: Growth test run [47575629723](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575629723), Coordination source run [47575783427](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575783427), Coordination test run [47575663754](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575663754), tracker [47575815031](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47575815031). Twelve Biology lessons now have exact-commit CI verification.
- **2026-12-05 —** Added eight section-mapped concept checks to Habitats and Ecological Niches with exact-order and validity tests. Source [4cd2c05](https://github.com/kayceenet/MeritPrep-2.0/commit/4cd2c05b04538d8c95a39444d81d8978f1556426); tests [b8f5356](https://github.com/kayceenet/MeritPrep-2.0/commit/b8f5356d203ae177cd47ef5a4752b1541a0eb978). Exact-commit CI is pending; no pass is claimed.

- **2026-12-05 —** Added eight section-mapped concept checks to Habitats and Ecological Niches and nine to Nigerian Biomes, each with an automated exact section-order and question-validity test. Habitats source [4cd2c05](https://github.com/kayceenet/MeritPrep-2.0/commit/4cd2c05b04538d8c95a39444d81d8978f1556426), tests [b8f5356](https://github.com/kayceenet/MeritPrep-2.0/commit/b8f5356d203ae177cd47ef5a4752b1541a0eb978); Nigerian biomes source [cf28505](https://github.com/kayceenet/MeritPrep-2.0/commit/cf285056b44c8bc8582a38783d3182a7610d26fd), tests [95b6c7c](https://github.com/kayceenet/MeritPrep-2.0/commit/95b6c7c5c721781f9e19192eb55aadcef2db52cb). CI pending at this tracker update.

- **2026-12-05 —** Added eight section-mapped concept checks to Population Ecology and Succession with exact section-order and validity tests. Source [2237683](https://github.com/kayceenet/MeritPrep-2.0/commit/2237683059743dcb631f078ef94da172a1713c0b); tests [937caee](https://github.com/kayceenet/MeritPrep-2.0/commit/937caee3b44dfb6bc5f0586757df541a31d0dc5a). CI pending; no pass is claimed.

- **2026-12-05 —** Reconciled the three previously pending ecology checkpoint batches: Habitats [47576546495](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47576546495), Nigerian Biomes [47576605418](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47576605418) and Population Ecology [47576654574](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47576654574) all passed exact-commit Android CI. A subsequent branch-head CI run [47576670157](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/47576670157) also passed. Added eight section-mapped checks to Soil Ecology and Conservation (source commit [515729e](https://github.com/kayceenet/MeritPrep-2.0/commit/515729ea723737b09b8e0f32f757d5e891cdf8a6)) and an exact-order/validity test (test commit [47eb31d](https://github.com/kayceenet/MeritPrep-2.0/commit/47eb31dcedeb5acf3dfaaf1748856355ccb4745b)). Soil CI is pending; no APK artifact is claimed for this newest change.

- **2026-12-05 —** Continued the Biology rollout: Soil Ecology and Conservation has eight section-mapped checks (source `515729ea723737b09b8e0f32f757d5e891cdf8a6`; test `47eb31dcedeb5acf3dfaaf1748856355ccb4745b`). Humans, Health and the Environment has nine section-mapped checks (source `014a38541b33485ebb34fc2ebd84fb79ba8710df`; test `f8f8b1f6ea451ec14ac4e0eb4e507e2fb52d0ecb`). Exact-commit CI for these two units is pending; neither is marked verified.
