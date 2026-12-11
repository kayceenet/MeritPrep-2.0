# MeritPrep 2.0 — Live AI Work State

> **Read this file first when continuing an existing task.** This is the fast handover pointer, not a replacement for source code, lesson records, syllabus crosswalks or verification evidence.

**Repository:** kayceenet/MeritPrep-2.0  
**Working branch:** content/jamb-syllabus-depth-phase-1  
**Last successful exact-head CI:** run [48758970623](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48758970623) passed on `70873224ae1bc7907ab6dc25fe78e34a1b4ec515`: 738 unit tests, debug APK build and artifact upload. Artifact `MeritPrep-debug-apk`, ID `16509400637`, 21,047,124 bytes, SHA-256 `54a336aad00df4a1b8f9584dc74cb177a082d580203a9c16378786dcc2bef01d`. Later B8 source and regression-test commits are not covered by that run. Push CI [48775907509](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48775907509) is pending on test commit `70a6ba8188a71a7063f4e75d7a8dbfa7c680aeae`; this documentation refresh will require exact-head CI again. **Current task:** `BIO-B8-GROWTH-STATEMENT-AND-ACADEMIC-REVIEW-001`.

## Current work item

- **Task ID:** BIO-B8-GROWTH-STATEMENT-AND-ACADEMIC-REVIEW-001
- **Status:** Existing lesson inventory and stable IDs preserved. Audited all seven direct B8 checks, five mapped JAMB items and the integrated Context case. Rewrote nine repetitive distractor explanations in `bio-growth-07`–`-09` and added a targeted regression test. A separate stage audit found that the student-visible `LearningCatalog` objective list placed cell division/meiosis before germination, contrary to the canonical deep lesson and B8 crosswalk; reordered the seven catalogue objectives to match the canonical sequence and added a regression test. Examples, Virtual Lab routing and the 26-mark Project were inspected; no duplicate route or additional content gap was found. Exact-head CI is pending.
- **Subject / lesson:** Biology / `bio-growth` (JAMB B8 Growth and Development).
- **Completed in this batch:** `bio-growth-01`, `-04`, `-05`, `-28`, `-07`, `-08`, `-09`; `bio-grow-001`, `-004`, `-006`, `-023`, `-024`; the all-four-objective nursery Context case.
- **Next action:** verify exact-head CI for both B8 corrections and this handover update. If tests/build pass, retain the current implementation and move to independent Biology review; current WAEC primary-syllabus confirmation, rights validation and physical-device acceptance remain external release gates.
- **External blockers:** current WAEC Nigeria primary-syllabus confirmation, independent Biology review, rights validation and physical phone/tablet acceptance remain open for B7 and B8.

## Last completed implementation batch — B7 Reproduction
- **Official syllabus correction:** The official JAMB B7 entry has eleven candidate outcomes. The previous audit incorrectly treated eight combined local teaching blocks as eight official outcomes. Added `JambBiologyReproductionSyllabusMap` with eleven stable official IDs mapped to the eight teaching blocks; the lesson audit and crosswalk now preserve the distinction.
- **Assessment:** The B7 bank contains 41 original questions and 123 option-specific distractor explanations. Immediate concept checks now total 38 with 114 option-specific distractor explanations; new checks `bio-repro-31`–`-33` target human oocyte meiosis II, placental transfer and medicine-exposure reasoning in pregnancy, while `bio-repro-34`–`-38` assess all five placentation patterns and fruit-category distinctions. All eleven official outcomes have at least three mapped questions. Counts: o1=4, o2=3, o3=3, o4=3, o5=3, o6=4, o7=3, o8=5, o9=4, o10=4, o11=5. New items test protandry/dichogamy, ovary cross-section placentation, maternal exposure risk reduction and artificial insemination versus IVF.
- **Context:** Nine selectable cases cover all eleven official outcomes with 18 targeted wrong-option explanations: sexual/asexual distinction; fission/budding; natural vegetative propagation; grafting; flower reproduction; cross-pollination; placentation/fruit formation; mammalian organ structure/function; fertilisation; maternal health; IVF/contraception.
- **Examples:** Added `JambBiologyReproductionExamplesStage()` to surface all 28 worked applications and their examination-focus notes as a dedicated stage. Regression `reproductionExamplesStageProvidesWorkedApplicationAndExamFocusForEveryTeachingPoint` checks the eight teaching blocks and all 28 point-level examples/focus notes.
- **WAEC theory and objective Quiz:** `BiologyTheoryBank` contains 14 B7 structured-theory tasks, including `theory-reproduction-26` on conjugation in Paramecium and Spirogyra. A separate 20-item WAEC Section A reproduction objective drill is implemented in `BiologyWaecObjectiveBank`, with 60 distractor explanations and 5 correct answers in each A–D position. It is routed through the lesson Quiz stage, Quick Study and a dedicated 20-minute CBT topic-drill mode; its internal strand IDs are not official WAEC syllabus codes and it is not a full Paper 1 mock. Items on reproduction conditions in bacteria, viruses, fungi, moss and plants are grounded in the official WAEC 2022 Biology Paper 2 examiner guidance: https://www.waeconline.org.ng/e-learning/Biology/Bio235jq1.html. JAMB objective practice remains a separate 41-item set.
- **Virtual Lab and WAEC practical routing:** The flower-sequence explorer, flower-dissection/pollination practical and fertilisation/development sequence model are routed in the B7 interactive lab. WAEC practical activities separately cover pollen-tube stages, ovary/fruit classification and dispersal, reproductive organs, embryo development and conjugation. The flower explorer is excluded from Examples to avoid cross-stage duplication; the lesson Lab stage remains the single WAEC supplemental dispatcher.
- **Regression tests:** `JambBiologyDeepContentTest.reproductionTeachingBlocksMapToElevenOfficialJambOutcomesAndIndependentConceptChecks`; `TopicScenarioActivitiesTest.reproductionContextCoversAllElevenOfficialJambOutcomesWithSpecificOptionFeedback`; `BiologyQuestionBankTest.reproductionBankMapsAllElevenOfficialB7OutcomesAndExplainsEveryDistractor`; `BiologySupplementalActivityPlacementTest.reproductionFlowerExplorerIsReservedForTheVirtualLab`; `WaecBiologyActivityRoutesTest.reproductionRoutesToWaecFlowerPollenTubeEmbryoAndSpecimenActivities` plus conjugation registration assertion; `BiologyTheoryBankTest.reproductionWaecTheoryTasksAreAvailableThroughTheLessonQuizRoute` and `reproductionTheoryBankIncludesParameciumAndSpirogyraConjugation`; `BiologyWaecObjectiveBankTest` (20-item inventory, 5/5/5/5 answer balance, 60 option-specific distractor explanations, lower-organism life-cycle coverage, answer-shuffle integrity and topic-drill configuration); global JAMB/topic bank total 376 and answer-position balance 94 each in A–D.
- **Changed files:** `JambBiologyReproductionContent.kt`, `JambBiologyDeepContentTest.kt`, `BiologyQuestionBank.kt`, `BiologyQuestionBankTest.kt`, `LearningCatalogTest.kt`, `TopicScenarioActivities.kt`, `TopicScenarioActivitiesTest.kt`, `BiologySupplementalActivities.kt`, `LessonVirtualLabWorkspace.kt`, `LearningCatalog.kt`, `WaecBiologyNigeriaSupplementalActivities.kt`, `WaecBiologyActivityRoutesTest.kt`, `BiologyTheoryScreen.kt`, `BiologyTheoryBank.kt`, `BiologyTheoryBankTest.kt`, `BiologyWaecObjectiveBank.kt`, `BiologyWaecObjectivePractice.kt`, `BiologyWaecObjectiveBankTest.kt`, B7 lesson audit, JAMB Biology crosswalk, lesson registry, master register, this live state and session log; B6/B9 current-state references reconciled to global bank count 376.
- **Key source/test commits:** official 11-outcome map `293c61fb210e62d0f50d9d3d70fb13ffd67c6ee0`; bank cleanup and mapping `4b00cb31a0069318f477bc877dbc5448683d392a`; B7 global-count test `a16a06e674fb3510c8da8f400e91b7166de364f5`; official map regression `6848546861a205f3cbf155c4c0acda97e9f369ec`; B7 question map test `5d41e9141c571821aa41e460e93046ba8a295a8f`; Context remap `221a66ea18e0fed7ca3cc7906021a85d4e0b7e0a`; eleven-outcome Context test `9eccd15670d45671db7c10f8fcd761ee0149f883`; test naming correction `2cc7b5bef2cab8b832bfaa4d5c472b793b4536c4`; exact JAMB wording `ee92cf15738c9aabde81915210c971067c9b06f9`; Examples component `baca9e9490b3da1493d61fddb9de466a7f26a5bf`; Examples dispatch `eb0d36f32cf64846d97db6ea6267037ee000c0af`; Virtual Lab placement `9265189d2fa35b45d00d4ff6bc088c7054f7781e`; duplicate WAEC dispatch removal `8cbb450ea18e368bb1fcc1fd7cf03005305ab8f7`; Examples data test `31d649fe3c6dff63b4cc3fa072ef4b4352f45881`; placement test `6b547f5443c77656b75b5fd7636e3741dae63e93`; WAEC route test `f144c7d8a4cf6bae8e438bab64708041398ceeef`; interactive lab dispatch `af08b163094e6e8de88e85a11a74786bcb53d017`; WAEC theory route helper `ad54f4d1d4d63c8e365bc3f5695c6d760bd69fe9`; automatic Quiz dispatch `279437c227a0006ac0ee9ab3240039555fb65889`; duplicate-route exclusion `69e7746f0db95ac8add36bc53efc832ad44f6fa6`; exclusion regression `13f85124f613c069906af2351a4adfb966866713`; B7 WAEC theory route test `431abd0a2957d5c0d722c0a2ea40ee27f70deb69`; WAEC objective bank `5aef46fb58cc8e2a3992229d643680630099548e`; 16-item WAEC examiner-evidence expansion `f84daa183d97bba7e94c90c232f77dba8a125c45`; 20-item Chlamydomonas/conjugation expansion `5425aa3fb779da468b03254953732bd3a506d410`; 20-item bank test `2a83551b7403cf0b10d0bcf201f2e35c90ebae54`; 20-question/20-minute CBT mode `cf7c585e2db235e1803ee1b8b914524ad37f3e05`. remaining global-bank assertion correction `ff3fdbfb23a2e7ab776adf70964460ab9f0a46a0` (360 → 372); protandry application item `bd8912f7c166ba3d1247bf13c1d26abe7760c65f`; immediate concept check `b386ea6eb2b338b20d8c1fdda55a61ab008b40a1`; placentation/maternal-health/assisted-reproduction items `1d796dc8da850b95523fd8515a9f670398dfbcab`; B7 map/count tests `7a1eeb8158386938cee0f42701fb63d3f89fe4bd`.
- **B7 exact-head verification:** run [48708301516](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48708301516) passed unit tests, debug APK build and artifact upload on `6b06055f9fccc5421933cf262158d55147a00124`. Artifact `MeritPrep-debug-apk` ID `16484987376`, 21,013,492 bytes, SHA-256 `0f3f513bf1a28b664246d0a3a3c5b5c83e3841492e2d222b41f8533bc4d52a5b`.
- **Previous verified work:** B9+B6 CI run [48703453196](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48703453196) on `63844588248993bca21f1a6b441dd2130f3d1315`; it does not verify the subsequent B7 changes.
- **Previous B7 CI:** run [48705189159](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48705189159) was cancelled after later source changes. It does not verify the current B7 source or documentation.
- **Latest CI result:** run [48710828039](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48710828039) compiled app and test sources and executed 737 unit tests but failed five assertions (stale 29/30 and 35/36 counts, `fungus`/`fungi` test wording, and WAEC answer-position balance). The count/content tests and WAEC answer ordering/distractor map were corrected in the latest commits; the failed run did not build/upload an APK.
- **Follow-up CI:** run [48711313503](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48711313503) compiled and ran 737 tests; 736 passed and one assertion still expected 87 distractor explanations instead of the correct 90 (30 checks × 3 wrong-option explanations). Corrected to 90 in `JambBiologyDeepContentTest.kt`; the follow-up job did not package an APK. Exact-head CI is pending.
- **Verified CI:** exact-head run [48711611864](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48711611864) passed unit tests, debug APK build and artifact upload on `9dedb5eebbcab7748c1a6663d7e4ca749e0358db`; artifact ID `16485667814`, 21,037,542 bytes, SHA-256 `d5951d5a305d2231cc4f8a584492d5d14421c35cc7ec81582c9be5b8086188a4`. This run predates the three new checks and their tests.
- **Latest source update:** `bio-repro-34`–`-38` assess all five placentation patterns (axile, parietal, marginal, free-central and basal) and fruit-category distinctions; all map to the existing placentation/fruit teaching point. The immediate inventory is 38 checks / 114 distractor explanations. Source commit `1b624188eb11780272c45f7211bdf4b9a75b319a`; tests `af01217255ef474bedf08a0ffa4ef6857faa1a3e`, `cab10f451140a282a8b11436532db924bdc04b90` and `dbaae33a1adbaf7dcb4e7a6f4f4c216b3518c4ca`.
- **Latest CI failure/correction:** run [48717360179](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48717360179) failed Kotlin compilation because separators were missing after checks `bio-repro-18`, `-35` and `-37`; tests and APK packaging did not run. Corrected the three separators in source commit `17e26c4a7e99f1e2f1ae6fc39c07751502e6286a`.
- **Next action:** run exact-head CI for the latest 38-check B7 source and tests; then continue the o5/o6/o10 statement-to-teaching-to-assessment audit; then audit all 41 JAMB items, the 20-item WAEC Section A drill with 60 distractor explanations and a 20-minute mode, 14 WAEC theory tasks and the conjugation practical against a current WAEC-issued syllabus and independent Biology review. Physical-device acceptance remains open.
- **D2 status:** the statement-level implementation matrix is recorded as audited; the lesson remains IN DEVELOPMENT pending independent academic review, current WAEC primary-source verification, rights review and device acceptance.

## D2 Examples/Context exact-head verification — 11 December 2026\n\n- Run [48606870801](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48606870801) completed successfully on `95688db05f48b4c2bdc748374ee1bf1e18a9bd4b`.\n- All workflow steps passed: Android SDK/toolchain setup, Gradle setup, unit tests, debug APK build and APK upload.\n- This is technical verification only; no independent academic, rights or physical-device acceptance is implied.\n\n## Last completed verification

- **Task ID:** BIO-C7-ASSESSMENT-GAPS-001
- **Status:** IMPLEMENTED / CI VERIFIED; lesson remains IN DEVELOPMENT for independent review and release gates.
- **Subject / lesson:** Biology / `bio-environment`.
- **Inventory:** eight objective blocks (seven JAMB-mapped plus one supplementary), 18 teaching points, 51 checks and 153 mapped distractor explanations.
- **New stable checks:** `bio-environment-41`–`bio-environment-51`; earlier IDs retained.
- **Verification:** exact-head run `48593964338` passed all unit tests, debug APK build and artifact upload on `1774a5999e911ce38c8aab1f72b7334391399a12`.
- **Remaining:** independent Biology/public-health review, WAEC primary-source verification, external-resource rights review and device acceptance.

## Last completed content batch

- **Task ID:** BIO-C6-SOIL-PRACTICAL-AND-CONSERVATION-AUDIT-001
- **Status:** IN DEVELOPMENT; content, practical and regression-test extensions committed; exact-head CI passed on `250d930f1df62461d8b7a8eaa52da786f3700120` (run `48592655268`).
- **Subject / lesson:** Biology / `bio-soil`.
- **Topic:** C6 — Soil.
- **Official syllabus source:** JAMB IBASS Biology PDF, Topic 6, printed page 35.
- **Current inventory:** Six lesson objectives, 16 teaching points, 27 concept checks and 81 option-specific distractor explanations.
- **New stable checks:** `bio-soil-19`–`bio-soil-27`; existing `bio-soil-01`–`-18` retained.
- **Teaching additions:** controlled particle-size and water-retention measurement; experimental methods for soil water, approximate air-filled pore volume, organic-matter estimation and capillary rise; fertility loss under repeated monocropping; fertility renewal; contour ridging, terracing, mulching, poly-cropping, strip-cropping, fertilisers, crop rotation and shifting cultivation.
- **Virtual Lab:** original `SoilWaterMovementLab()` retained for drainage/retention; `SoilExplorer()` now provides a separate soil-composition/capillarity practical with adjustable illustrative values. Guided water-retention investigation and 26-mark field Project retained.
- **Calculation tests:** gravimetric water content, approximate air-filled pore volume and loss-on-ignition organic-matter estimate, including invalid-input boundaries.
- **Changed files:** `JambBiologySoilContent.kt`, `SoilWaterMovementLab.kt`, `BiologySupplementalActivities.kt`, `JambBiologyDeepContentTest.kt`, `SoilWaterMovementAnalysisTest.kt`, C6 crosswalk, soil lesson record, lesson registry and this live state/master log.
- **Academic/verification limits:** loss-on-ignition estimates organic matter, not chemically pure humus; furnace work is supervised-lab-only. Air-filled pore estimate assumes a dry known-volume sample and minimal trapped air. WAEC primary-source mapping, independent Biology review, resource rights and device acceptance remain open.
- **Verification:** run `48592655268` passed all unit tests, debug APK build and artifact upload. Artifact `MeritPrep-debug-apk`, ID `16427695952`, 20,972,484 bytes, archive SHA-256 `a6afb24ff841baad704bdcbc6d61db87c431c610cd39264f3830894b297679c2`.
- **Next action:** reconcile the D2 Heredity queue against current source, tests and exact-head CI; select one concrete unfinished statement/stage requirement and extend only that gap.


## Rules for keeping this state live

1. Confirm branch and HEAD; read this file; inspect the single next task in the master register; read only task-relevant lesson/feature registry entries, crosswalk sections, source files and tests.
2. Record exact lesson, objective IDs and current subtopic when entering a lesson.
3. Update the checklist when moving to a new objective, stage, file group or milestone.
4. After each coherent batch, update the lesson registry, relevant crosswalk, master register, session log and this file.
5. Before handover, state one exact next action.
6. Freeze implemented and verified items. Reopen only for a documented requirement, defect, review finding or invalidated verification.
7. Record test names/results and CI against the exact commit SHA. Never promote status based on intention or an earlier commit.
8. This file is the live pointer; master register owns priorities; lesson registry owns lesson inventory; crosswalks own syllabus traceability; source/tests/CI own implementation evidence.

## 2026-12-09 — X-linked regression assertion correction

- Run 48238193502 on 05cc9e7a710ea839334356a23775ce42cda94943 ran 650 tests; 649 passed and one failed because the test expected “no father-to-son transmission” in the teaching string, while the accurate source wording is “absence of father-to-son transmission”. Production and test Kotlin compiled; APK build/upload were skipped.
- Corrected only the brittle test phrase to “absence of father-to-son transmission”; no production content, stable ID or inventory changed. Commit: c1af5eaa4a2b2d7f965dd21e92c90024200dd16e.
- Exact-head CI for this correction is pending. No APK artifact or device verification is claimed.
- Next action: verify CI for c1af5eaa4a2b2d7f965dd21e.

## Current task history

- `GOV-DEV-CONTROL-001`: governance protocol implemented; exact final commit `1a49c5b6fe61002f02149239d51b4177aea80513`.
- `GOV-LIVE-STATE-001`: live tracker and staged-reading rules implemented; initial completion commit `e28fada221d109fe9e44d17bb72d963a3514a0e5`.
- `GOV-RECONCILE-001`: reconciled Biology deep-content count to 326, Growth to 39 checks, and Biology question-bank test expectation to 297.
- `BIO-C5-ASSESSMENT-GAPS-001`: added `bio-pop-27`–`bio-pop-30`; all ten C5 requirements mapped to direct checks.
- `BIO-C5-EXACT-HEAD-VERIFICATION-001`: corrected stale per-lesson feedback assertions; exact-head run 47989483535 passed unit tests, debug APK build and artifact upload.
- `BIO-C7-ASSESSMENT-GAPS-001`: added `bio-environment-41`–`bio-environment-51`; updated lesson regression tests, statement matrix, lesson registry, JAMB crosswalk and master queue. Awaiting exact-head CI.


## 2026-12-09 — Objective 6 breeding-risk Virtual Lab investigation

- Added a dedicated “Breeding risk” tab to the existing Heredity Virtual Lab. It uses the existing Mendelian inheritance simulation, with selectable genotypes for both parents and expected offspring outcomes.
- The investigation compares Aa × Aa with Aa × AA and explicitly warns that relatedness alone does not determine a specific offspring ratio: parental genotypes must be known. It explains homozygosity, recessive allele expression, heterozygosity, hybrid-vigour uncertainty and model limitations.
- Preserved existing Objective 6 teaching, checks, maize data investigation and 26-mark breeding project. No new stable check or question-bank item.
- Added regression test `breedingRiskInvestigationDistinguishesSpecifiedCarrierCrossFromAaByAaCross`.
- Implementation commits: source `b78bed6a7dc841b39426af23c9ed4999be1cf7fe`; test `2e47b0fd71c35d2793187e0777a159f9265c7aaa`.
- Exact-head CI for the question-bank expansion is pending final inspection. Documentation commit is the current handover update; verify its exact-head CI before continuing.


## 2026-12-09 — D2 quiz-stage question-bank expansion (implementation pending CI)

- Audit found the existing 18-item Heredity bank did not directly cover all eleven JAMB D2 outcomes and lacked objective-level mapping/distractor explanations on its legacy items.
- Added 12 original items, bio-her-019–bio-her-030, spanning all eleven D2 outcome IDs. Each new item has one syllabus objective mapping, a worked correct-answer explanation and three distinct option-specific distractor explanations.
- Preserved the original 18 items and all existing IDs. No deep concept-check ID or lesson objective was changed.
- The Biology bank grows from 301 to 313 items; answer-key distribution remains balanced at A/B/C/D = 79/78/78/78.
- Regression tests update aggregate counts and verify all eleven outcome mappings, stable IDs and distractor coverage.
- Files: BiologyQuestionBank.kt; BiologyQuestionBankTest.kt; Heredity registry; JAMB Biology crosswalk; master register; this state file; session log.
- Implementation status: source and tests edited; commit and exact-head CI pending. Academic review, current WAEC source confirmation and device acceptance remain open.


## 2026-12-09 — D2 question-bank final source corrections

- Correct-answer ordering was reviewed for the new cross-data and HbAS × HbAS questions; answer positions remain balanced at three new answers per option A–D.
- Refined the Tt × tt observed-data distractor explanation so it directly addresses why observed counts do not prove a parental genotype.
- Final source/test head before this handover-document commit: a351832bb7d189f4f82103a243173ec35f6fa483.
- Earlier push CI run 48252460615 was cancelled when the next source correction arrived; it is not accepted as verification. Verify a fresh run against the exact documentation head after this commit.


## 2026-12-09 — D2 objective mapping reconciliation

- Exact-head CI for the prior handover commit failed at Kotlin compilation because the final X-linked question's constructor call lacked a closing parenthesis. This was corrected in source commit 92c1599897b4a36d0382a7b412f5a2f579ae00b2; a separate cross-data distractor was rewritten to avoid contradicting the stated Tt × tt cross.
- Review of the D2 crosswalk identified that the new 12-item set covers ten outcomes, not all eleven: the recombinant medical-products outcome (o10) is already assessed by legacy questions bio-her-015–bio-her-018. Those four questions now carry explicit o10 mappings.
- The regression test now verifies all eleven objective IDs across the complete 30-item Heredity bank and explicitly checks the four legacy recombinant-product mappings.
- Crosswalk now defines the eleven repository objective IDs as traceability keys, not JAMB-published numbering.
- New source/test/documentation commit pending; exact-head CI must be verified before reporting technical acceptance.


## 2026-12-09 — Current D2 bank repair and mapping handover

- Branch source/test head: `9fd0a007d93e478f4435bd2a37aa9ecb287af316`.
- CI run `48252909722` on the earlier documentation head `2bcf9cb645dc0f8ed58ce439ef1224318ddad961` failed at Kotlin compilation. The last `bio-her-030` AssessmentQuestion call lacked one closing parenthesis; this was repaired in `92c1599897b4a36d0382a7b412f5a2f579ae00b2`. The same correction rewrote the `bio-her-023` distractor so it does not contradict the stated Tt × tt cross.
- The 12 new questions cover ten direct D2 outcomes. The existing recombinant medical-product questions `bio-her-015`–`bio-her-018` were explicitly mapped to outcome o10. The complete Heredity bank now has direct mappings across all eleven repository D2 outcome IDs.
- The crosswalk defines those IDs as local traceability keys corresponding to the eleven official candidate outcomes; they are not official JAMB numbering.
- Latest exact-head CI is pending. Do not claim technical verification or APK output until run completion on the exact current head.


## 2026-12-09 — Legacy Heredity question feedback and mapping audit

- Completed the feedback/mapping pass on legacy questions bio-her-001–bio-her-018.
- All 18 now have explicit D2 objective traceability and three separate explanations for incorrect options.
- All 30 Heredity questions now have a non-empty objective mapping, a substantive correct-answer explanation and a distinct rationale for every incorrect option.
- Extended heredityJambD2QuestionSetMapsAllElevenOutcomesAndExplainsEveryDistractor to validate the entire 30-item bank.
- Stable IDs and totals unchanged: 30 Heredity items, 313 Biology items; answer-key distribution remains A=79, B=78, C=78, D=78.
- Status: implementation committed; exact-head CI pending. Academic review and WAEC primary-source verification remain outstanding.


## 2026-12-09 — D2 academic wording and traceability regression refinement

- Reviewed the official JAMB D2 outcomes against the lesson and the full 30-item Heredity bank. The 12 new items `bio-her-019`–`bio-her-030` map one-to-one to the relevant local D2 outcome keys, with two items each for outcomes o8 and o9; the other outcomes in this set have one item each.
- Strengthened `heredityJambD2QuestionSetMapsAllElevenOutcomesAndExplainsEveryDistractor` to assert each new question's exact outcome mapping, not merely the union of all outcome IDs.
- Removed an unsupported categorical statement from the Objective 4 teaching that WAEC does not require formal genetic-probability computation. The available WAEC syllabus evidence is provisional, while WAEC's own published examination archive includes hybrid/dihybrid-cross tasks. The revised teaching focuses on expected ratios/counts and cautious interpretation without making an unverified syllabus restriction.
- Added a regression assertion preventing the unsupported WAEC claim from returning.
- No lesson IDs, objective counts, teaching-point counts, concept-check IDs, question IDs or answer positions changed.
- Current status: source/tests/docs updated; exact-head CI pending. Academic review of the full bank and current WAEC syllabus confirmation remain open.


## 2026-12-09 — Biology question-bank aggregate test correction

- Exact-head CI run 48265849442 on commit 4cf62b1372a3bebcfd20b15a50062dc9298bbd19 compiled production and test Kotlin and executed 652 unit tests; 651 passed and one failed.
- The sole failure was LearningCatalogTest.originalBiologyQuestionsCoverEverySyllabusUnit, whose expected aggregate Biology question count remained 301 after the Heredity bank expansion increased the total to 313.
- Corrected the stale expected count to 313. No production source, question content, IDs, objective mappings or answer positions changed.
- The subsequent academic-audit batch is commit 77ec051d3e88ff5d8b5e2c20955e317673039eae; its exact-head CI was superseded by this test correction. Verify the latest commit's full unit-test, APK-build and artifact-upload run before technical acceptance.


## 2026-12-09 — Exact-head CI regression triage and repair

- Exact-head Android CI run [48266422228](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48266422228) on `3bb479693272a909b58618fefea90dc520798d66` compiled production and test Kotlin and executed 652 unit tests; 651 passed and one failed.
- The failure was in `JambBiologyDeepContentTest.cellLessonCoversFiveObjectivesAndEveryTeachingPointIsAssessed`: a Heredity Objective 4 breeding-data wording assertion had been placed inside a Cell Biology test and was reading an unrelated Cell Biology teaching point. The assertion was not valid evidence for either lesson and was removed from this test. The Heredity-specific wording regression remains owned by the Heredity test suite.
- No production lesson, stable ID, activity, assessment item or syllabus mapping was changed. This is a test-isolation correction only.
- The CI run stopped before debug APK build and artifact upload; no APK is claimed for this head. A fresh exact-head CI run is required after this repair.
- Practical/project audit findings: the Heredity breeding workspace asks for a research question, hypothesis, parent rationale, expected cross, sample size, observed-versus-expected comparison, environmental influences and limitations, but the interactive inputs capture aggregate target-trait and total-offspring counts rather than a row-level raw dataset or explicit replicate/environment records. The maize-kernel panel supplies a separate count-and-ratio investigation. This distinction must be reflected in assessment instructions; do not claim the interactive project itself captures raw offspring records.
- WAEC official e-learning evidence includes practical tasks requiring specimen observation, tabulated observable differences, experimental observation/result reporting and labelled biological drawings. This is useful assessment-style evidence, not a substitute for a current WAEC-issued syllabus. Sources checked: [WAEC Biology archive](https://www.waeconline.org.ng/e-learning/Biology/Biomain.html), [2022 Paper 3](https://www.waeconline.org.ng/e-learning/Biology/Bio355mq1.html), [2022 practical weaknesses/remedies](https://www.waeconline.org.ng/e-learning/Biology/Bio355mw.html), and [2023 Paper 3](https://waeconline.org.ng/e-Learning/Biology/Bio340mq1.html).
- Next action: verify the repair with exact-head CI, then decide whether the Heredity project should gain a structured raw-data/replication record or retain a clearly labelled research-report requirement with an attached dataset. Keep WAEC scope provisional pending a current official syllabus.

- Verification boundary: run 48270259971 was created for commit `98954c19434ca3414beae56c56d9de9fc60f0691`; the follow-up rubric display correction is commit `94eb63fcc3c324759fbc788360d4f65544d0087d`. Do not treat the earlier run as exact-head verification of the corrected commit.

- Latest source head includes the raw-offspring entry model, replicate/environment summaries, input validation and the corrected 26-mark rubric display. Exact-head automated verification is still required; the cancelled prior run is not accepted.


## 2026-12-09 — Breeding investigation environmental-group analysis

- Practical audit finding: individual offspring records already retained replicate labels and environmental-condition labels, but the result view only summarised replicates. That made environmental conditions visible as labels without directly comparing trait frequencies by condition.
- Added BreedingEnvironmentSummary and grouped calculations for target-trait count, total offspring and percentage within each recorded environmental condition. The project result now displays replicate-level and environment-level comparisons, followed by a caution that association does not establish environmental causation; parent genotype, sample size, trial design and other variables must be considered.
- Added regression assertions to breedingRawDataRetainsIndividualObservationsAndSummarisesReplicates for irrigated and rain-fed group totals and percentages. Existing raw-row, replicate, combined sample and 26-mark rubric behavior is preserved.
- Source commit: 23fa42b98b48ba652d7d428b1898b56ee1dad037; test commit: 8c71100f76c727a4a7d184b36119f79ef0bc3a88.
- The prior exact-head run 48270544709 is for de279373b2835a2f5f3ff8af0098de3625d4032c; it passed unit tests but was still building the debug APK when checked. It cannot verify these later changes. Trigger and verify a new exact-head CI after documentation updates.
- Academic limitation: environment grouping is descriptive. It does not adjust for confounders or prove causation. A sound report must discuss controls, sample size and repeatability.
- Next: complete exact-head CI/artifact verification, then review the complete D2 teaching and practical assessment against each official outcome. WAEC primary syllabus confirmation and physical-device acceptance remain open.


## 2026-12-09 — D2 lab audit: guided DNA replication stages

- Exact-head CI run 48271237433 passed on commit 0dbd32763d58d7b263654b27448dd32a9fbbed1c: all unit tests, debug APK build and APK artifact upload succeeded. Artifact: MeritPrep-debug-apk; SHA-256 878cb6a14eeae4714ca8a9ad27bdf684e237061c291246016843b094295dc235. This verifies the raw-offspring environmental-group analysis and documentation at that head only.
- Academic inspection found that the DNA lab generated complementary strands and displayed semi-conservative daughter molecules, but did not explain the main replication stages or polymerase strand direction. Added a guided five-stage sequence: helicase unwinding, RNA priming, 5′→3′ DNA synthesis, leading/lagging strand processing with Okazaki fragments and ligase, and semi-conservative outcome with proofreading/repair.
- Added regression test dnaReplicationLabExplainsTheFiveCoreStagesAndStrandDirection. Source commit ba52babd0caf995f7c45dfd239c218ac2096ab8f; test commit eeab96a3f7fdbf43cc225d326eaa554df1c98990.
- The model remains an explanatory simulation, not a measured wet-lab experiment or a full molecular animation. The complementary-strand entry remains the interactive component; the stage selector guides the replication explanation.
- Current exact-head CI for eeab96a3f7fdbf43cc225d326eaa554df1c98990 is pending. Do not reuse run 48271237433 as verification for this new lab change.
- Next: exact-head CI and APK artifact check; then continue D2 statement-by-statement review, with WAEC syllabus confirmation, independent Biology review and device acceptance still open.


## 2026-12-09 — Root-tip chromosome observation: mitotic-index practical

- Audited the DNA/chromosome Virtual Lab panel. It already explained chromosome observation from prepared root-tip slides but only gave a narrative method; learners could not record stage counts or calculate a practical result.
- Added a structured cell-count investigation for interphase, prophase, metaphase, anaphase and telophase. Learners enter counts, calculate total cells and mitotic cells, and obtain mitotic index = (cells in mitosis / all cells counted) × 100.
- The model explicitly includes interphase in the denominator but excludes it from the mitotic numerator. It labels starting values as simulated practice data and asks learners to report specimen, magnification, fields, counts, calculation and limitations.
- Interpretation warns that a higher sample mitotic index alone does not establish faster growth; sampling location, time, tissue condition and scoring accuracy matter.
- Added tests: `rootTipMitoticIndexUsesDividingCellsOverAllCells` and `rootTipMitoticIndexRejectsInvalidOrZeroTotalCounts`.
- Source commit: `8c2a983f9a514f179f175063d5e8a6d287d41219`; test commit: `bb8da4525988981c639e6969bd41db31f309e1b3`.
- Status: implemented; exact-head CI pending. This is a WAEC-style practical extension and not a newly claimed JAMB D2 outcome. Current WAEC syllabus confirmation, independent Biology review and physical-device acceptance remain open.


## 2026-12-09 — Root-tip CI compile repair

- Exact-head run `48284124285` on `7099ce6b835d641e41efab7db95756d06d15cf61` reached Kotlin unit-test compilation and failed because the test accessed a nullable `RootTipMitoticIndex?` after `assertNotNull`, which did not smart-cast that local variable.
- Production source compiled. Corrected the test only by assigning the checked value with an explicit non-null assertion before checking its fields; no production logic or activity content changed.
- Repair commit: `2fb22b8373718d27e7d0583c4dfe589ff686530a`.
- New exact-head CI is required; no APK or technical acceptance is claimed for the root-tip activity yet.


## 2026-12-09 — ABO phenotype/genotype distinction

- Audited the ABO inheritance Virtual Lab and found that the cross simulator correctly used six parental genotypes, but the learner panel did not explicitly explain that phenotype A can arise from IᴬIᴬ or Iᴬi and phenotype B from IᴮIᴮ or Iᴮi. This distinction matters because a blood-group label alone may not establish the parental genotype needed for a cross calculation.
- Added a phenotype-to-compatible-genotype mapping for A, B, AB and O, displayed the distinction in the existing ABO panel, and added a regression test including unsupported phenotype input.
- Source commits: c258a3384282f0496778c208c757ef8451d0b263 (mapping), cf08241487c63f399f7321d8618b2255fc1d4df1 (learner panel); test commit: c01cd3042707904b54a36dca53b082c510eea0ce.
- ABO remains a simplified inheritance model, separate from Rh(D), transfusion compatibility and clinical decisions. Exact-head CI is required; this addition is not yet verified by CI or device testing.
- X-linked panel audit: current simulation and tests already distinguish maternal X transmission, paternal X-to-daughter/Y-to-son transmission, carrier females and affected males/females under the stated recessive model. No duplicate content was added. Next: exact-head CI, then review the remaining D2 lesson and practical evidence against the official syllabus crosswalk.


## 2026-12-09 — ABO exact-head CI verification

- Exact-head Android CI run 48286200707 passed on branch head 0906e8e61ad5c44478c5438d0eae3bd61f1ae9de. All unit tests, debug APK build and APK artifact upload succeeded.
- Artifact: MeritPrep-debug-apk, ID 16275145498, 20,800,035 bytes; SHA-256 860ec51d8112dcc6acc4bdbaf2107e15dfa825ac67855fa7c797ac6d2cc3be48.
- This verifies the ABO phenotype/genotype clarification and regression test on that exact head. It does not certify the whole Heredity lesson, independent academic review or physical-device acceptance.
- Next: continue the D2 statement-level audit and close the stale lesson/crosswalk records for the eight-panel lab and root-tip activity; then verify the exact documentation head.


## Latest continuation — 9 December 2026

- Latest previously documented head `672a267f673eec183d7c7dcc6876b2568970096c` passed exact-head CI run [48288292722](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48288292722): unit tests, debug APK build and artifact upload succeeded. Artifact `MeritPrep-debug-apk`, ID `16275677687`, 20,800,043 bytes, SHA-256 `cc56fd97d84812b28b0d3ede0ad35001b82cf3b4a6084864bc85f48134d3cad0`.
- Subsequent audit found o1, o6 and o7 each had only one direct objective-practice question. Added `bio-her-031`–`bio-her-033` for genotype–environment interaction, crop selection across generations and inbreeding/outbreeding trade-offs. The mapped Heredity bank now has 33 items and all eleven D2 outcomes have at least two direct bank items.
- Tests updated for 33 Heredity items and 316 total Biology bank items; answer positions remain balanced A=79, B=79, C=79, D=79.
- Source commit: `2dbe305f62b35ef634ebc00437b9e64e7e1b0722`. Test commit: `58a17dea7620d167b0cd075d5a3a24585e1017b4`.
- Documentation updates are being recorded; exact-head CI for the new source/test batch is pending. Heredity remains IN DEVELOPMENT. WAEC syllabus verification, independent Biology review and physical-device acceptance remain open.


CI correction note: run 48290320762 reached unit tests and exposed three stale whole-bank assertions left behind by the 316-question expansion (two expected 313; one expected the previous 79/78/78/78 key distribution). The test fixtures have now been corrected to 316 questions and 79 answers per option. No production-code failure was reported in that run. A fresh exact-head CI run is required before verification.

CI follow-up — 9 December 2026: exact-head run 48291913746 on `89b0c93e534e43e6c303073c1b5a832a5d3af183` failed one remaining unit assertion in `BiologyQuestionBankTest.completeBankHasNoDuplicatePromptsOrRepeatedOptionsWithinAnItem`: that test still expected 313 items although the bank contains 316. The log showed 660 tests passing and this single assertion failing; compilation succeeded, and APK build/upload were skipped because the test task failed. Corrected the remaining assertion to 316 in commit `4b5269276f1d678ccdd18d578a5c71edecb7d862`. This clarifies the earlier correction note: the prior test repair had updated the LearningCatalog total and answer-key distribution but had missed this separate duplicate-prompt test. A new exact-head CI run is required; no pass is claimed yet.


## 2026-12-09 — WAEC genetic-probability wording correction

- The statement-level audit found one stale sentence in the WAEC-strand dihybrid teaching point claiming that formal probability computation is not required. This contradicted the earlier source-qualification correction in the crosswalk.
- Replaced it with question-led guidance: learners should calculate ratios or probabilities when the question requests them, compare expected and observed results, and avoid treating probabilities as guaranteed outcomes in small samples. The lesson no longer asserts an unverified WAEC syllabus exclusion.
- Added a regression assertion in `JambBiologyDeepContentTest.heredityUnitCoversTenObjectivesAndEveryTeachingPointIsAssessed` to enforce the corrected wording and reject the old claim.
- Source commit: `0fa4500f40550ba0dcc5e007244aa67b88081833`; test commit: `1925b6ca97fbc9f9f8df9a5dc4aabdac28082af0`.
- Run `48294672078` on prior head `e5dbdf943deff4088b4c57bd8f930fa877afacab` initially failed before test execution because Maven Central returned HTTP 429 while resolving `org.json:json:20240303`; it is an external dependency-rate-limit failure, not a Kotlin/test assertion. The failed job was rerun, but that rerun does not verify the new source/test commits. Exact-head CI is required.
- Heredity remains IN DEVELOPMENT. WAEC primary-syllabus verification, independent academic review and physical-device acceptance remain open.


## 2026-12-09 — dedicated HbA/HbS inheritance laboratory

- Added a ninth interactive panel, `Hb genotypes`, to the Heredity and Inheritance Laboratory. Learners select HbAA, HbAS or HbSS for each parent and inspect all four equally likely allele combinations, genotype counts and percentages.
- Added `HaemoglobinInheritanceSimulation` and unit tests for HbAS × HbAS (25% HbAA, 50% HbAS, 25% HbSS), probability totals across all parental combinations, and HbSS × HbSS.
- The panel explicitly limits itself to the simplified HbA/HbS model; it excludes HbC, beta-thalassaemia and other variants and is not a clinical risk calculator. It separates haemoglobin inheritance from ABO and Rh(D) typing and directs real decisions to verified testing and qualified non-directive counselling.
- Source commits: `b34de4b` (model), `1e1c534` (tests), `32a0db3` (Compose panel).
- Exact-head CI pending. No physical-device verification. Heredity remains IN DEVELOPMENT.


CI trigger note: the complete HbA/HbS laboratory batch is recorded through verification commit `abf2c80`; the final content tree is unchanged by that verification-only commit. A subsequent documentation commit will trigger the required exact-head workflow run.


## 2026-12-09 — D2 question-bank semantic reconciliation and gene-therapy Project

- Current task: `BIO-D2-STATEMENT-AUDIT-001`, Biology / `bio-heredity`; branch `content/jamb-syllabus-depth-phase-1`.
- Reconciled current question bank: 37 Heredity items and 320 Biology items. Direct D2 item counts are o1=3, o2=5, o3=2, o4=2, o5=5, o6=2, o7=2, o8=2, o9=4, o10=4 and o11=6. Outcome o4 is directly represented by independent assortment (`bio-her-008`) and random fertilisation (`bio-her-022`); `bio-her-010` now tests heritable mutation in a gamete-contributing cell lineage and maps to o1.
- CI for code head `0cab12c135a32fd8c0f0ba8bc4ec76a4194f55ac` (320-item bank assertions) was cancelled during rapid follow-on commits; it did not run tests or build the APK. A fresh exact-head workflow is required.
- Audit finding: D2 outcome 8 already had teaching, concept checks and GMO Virtual Lab/Project evidence, but its Project-stage application of gene therapy was not independently represented. Added `GeneTherapyCaseStudyProject()` with a 20-mark evidence-and-ethics rubric and routed it in the existing Heredity Project stage. It distinguishes somatic from germline intervention and covers target cells, delivery/editing, benefit, limitations, safety, consent, privacy, access, equity and evidence quality.
- Commits: UI/rubric `b0c79f6c841a40cbba6b2ce5dd131445e1341d7c`; route `e85ca18315159470921d97127cc1f6784381db57`; test `ea0c93c46980cd1e1c2c735136508f897bfbaebe`. Documentation commits follow in the crosswalk, lesson registry, state, master register and session log.
- Outstanding: exact-head CI, statement-level D2 review, direct current WAEC syllabus verification, independent Biology review, media/licence review and device acceptance.


**Documentation-head verification:** Documentation-head CI [48306970278](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48306970278) **PASSED** on `a8c7b447ffa6ebb0fa0f3c2310d76de09a9d668a`: 673 unit tests passed, debug APK build succeeded, and artifact upload succeeded. Artifact ID `16287105696`, size 20,845,154 bytes, SHA-256 `2bdf7e6f7c880c4d19f099f20da3fe383bda19c6ae5d6acb0265f07c1ecd1672`. This run verifies the current documentation head as well as the previously verified code/test head `c291ce697f0a4f77d179206177a8878358af7218`. Academic sign-off and physical-device acceptance remain open.


## 2026-12-09 — Heredity Project verification coverage extension

- Stage audit finding: the Project stage already displayed four assessed case-study tracks (breeding, recombinant medical products, GMO biosafety and gene therapy), but the shared topic-mastery verification set contained only three breeding questions and three recombinant-product questions. The GMO and gene-therapy projects had rubrics but no corresponding verification questions.
- Added two four-option verification questions to `heredityBreedingProjectVerificationQuestions()`: one tests the correct conclusion when post-release GMO monitoring evidence is missing; the other distinguishes germline editing from somatic gene therapy by heritability and intergenerational safety/consent concerns.
- Updated `LearningCatalogTest.heredityBreedingProjectHasAssessedRubricAndSpecificVerification` to require eight unique-option questions and assert both new answer rationales. Existing project rubrics and question-bank items are unchanged; Heredity remains 37 JAMB practice items and Biology remains 320.
- Source commit `4afebecc6a445190d3dcc025f0d6a182e6e32183`; test commit `555a1371871c55f6eb1dc24e09a9797bb67764fb`.
- Exact-head CI pending. D2 remains IN DEVELOPMENT; academic review, current WAEC primary-syllabus verification and device acceptance remain open.


## 2026-12-09 — Dedicated gene-therapy Virtual Lab panel

- A targeted audit of D2 outcome 8 found that GMO biosafety had a dedicated interactive evidence-review panel, while gene therapy had lesson teaching, a concept check, a Project case study and Project verification but no separate Virtual Lab.
- Added panel twelve, `Gene therapy`, to `HeredityInheritanceLab()`. Students select somatic versus germline target, choose a broad approach (gene addition, editing or silencing), and mark seven evidence domains: target-cell specificity, delivery, intended gene effect, immune/adverse effects, off-target changes, durability/follow-up, and consent/oversight/governance.
- The model lists recorded evidence and outstanding questions without numerical scoring, treatment ranking, clinical risk calculation or gene-editing instructions. It explicitly distinguishes intended non-inherited somatic intervention from potentially heritable germline intervention.
- Added pure-model regression tests for inheritance distinctions, all-seven-domain completeness and evidence partitioning. Source `bd2a4756dd6ca9dd8bf2708b3daaa4036d706a6b`; tests `829cfbe3797f08d7e7b76d8dc6f5dc3af20c5eae`; string-interpolation correction `60a293ac6dcb439e4f8d1ed1d0bd7d2054f9a734`.
- Previous Project verification exact-head CI [48315877628](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48315877628) passed with unit tests, debug APK and artifact upload. Exact-head CI for this Virtual Lab is pending. D2 remains IN DEVELOPMENT.


## 2026-12-09 — D2 meiosis and fertilisation Virtual Lab extension

- Audit finding: the D2 lesson taught meiosis, segregation, independent assortment and random fertilisation, and existing cross panels showed expected offspring ratios, but the Virtual Lab had no dedicated interaction that connected gamete formation to the random union of an ovum and sperm.
- Implementation: added the thirteenth Heredity Virtual Lab panel, “Meiosis & fertilisation”. It walks through DNA replication, homologous pairing, independent orientation at metaphase I, homologous separation in meiosis I, sister-chromatid separation in meiosis II, and one-allele-per-gene gametes. Learners select an ovum and sperm from the four expected AaBb gamete types and see the resulting zygote genotype.
- Model boundary: unlinked two-gene AaBb model; does not animate chromosome movement or simulate linked-gene crossing-over/recombination frequencies. The panel states these limitations explicitly.
- Pure helper: `combineDihybridGametes`; regression tests cover genotype ordering, valid/invalid gametes and panel registration.
- Source commit: `89d629f02d82f5e32a5e5af94796a4efc0d54d6f`; test commit: `4dc2682216f8442ad7b879f4353857e0c273113e`.
- The initial code/test workflow [48342608330](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48342608330) was cancelled after follow-on commits. The current code/test-head workflow [48343191262](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48343191262) is queued as attempt 2 on `151ffc3857e9dbc840ffd09dd22d9ebd0b2609e4`; documentation head has since advanced; the latest head is recorded in the master register and still needs exact-head verification. D2 remains IN DEVELOPMENT.

## 2026-12-09 — D2 Virtual Lab extension: meiosis and trait classification

- Added two targeted Virtual Lab activities after the six-stage audit identified that meiosis/gamete formation was not directly interactive and that o1 lacked a dedicated inherited-versus-acquired classification activity.
- Panel 13, Meiosis & fertilisation: models an unlinked AaBb parent, four possible gamete types, selectable ovum/sperm and resulting zygote genotype. It explains DNA replication, homologous pairing, independent orientation, meiosis I/II and random fertilisation. Linked-gene recombination frequencies and crossing-over positions are explicitly out of scope.
- Panel 14, Trait classification: six interactive examples (ABO group, scar, adult height, learned language, pea seed shape and training-related muscle change) are classified as inherited, acquired or multifactorial, with answer-specific explanations and a score.
- Tests cover gamete genotype combinations and invalid inputs, full/incomplete trait responses, score calculation and panel routing.
- Source commits: 89d629f02d82f5e32a5e5af94796a4efc0d54d6f, 0b79345c893b3dc150b59eb731e77dffc82578a1; test commits: 4dc2682216f8442ad7b879f4353857e0c273113e, 151ffc3857e9dbc840ffd09dd22d9ebd0b2609e4.
- Exact-head CI for 151ffc3857e9dbc840ffd09dd22d9ebd0b2609e4 is pending; the later documentation commits also require exact-head CI. D2 remains IN DEVELOPMENT.


CI handover correction — 9 December 2026: run 48343191262 attempt 1 was cancelled when subsequent documentation commits superseded it. Its cancelled job was explicitly re-queued as attempt 2 against the same source/test SHA 151ffc3857e9dbc840ffd09dd22d9ebd0b2609e4. The current documentation HEAD is 9263dda040dfbf05dff92b9977287d890e625ddb; no exact-head run for that documentation HEAD is currently visible. Do not claim verification until the rerun completes and the final documentation head is verified.

Final CI status correction — 9 December 2026: the rerun of 48343191262 (attempt 2) was cancelled during Android SDK setup before unit tests, APK build or artifact upload. It does not verify the new Virtual Lab panels. The branch has since advanced through further verification-record updates; inspect the current branch HEAD before requesting CI. No exact-head CI run is currently available for the latest documentation head. Do not describe the new panels as CI-verified.


## 2026-12-09 — D2 outcome 6 and 7 assessment extension and CI repair

- Exact-head CI run 48350889685 on `5f1cc096e9de4cd4eabe7451643e19beef40028d` ran 691 tests; 690 passed and one failed because `BiologyQuestionBankTest.completeBankHasNoDuplicatePromptsOrRepeatedOptionsWithinAnItem` still expected 324 questions while the bank contained 328. Production and test Kotlin compiled; APK build/upload were skipped.
- Corrected the stale assertion to 328 in `fcd7b4e79da37b4f8df1b2a2067c07d6b7d1bc34`.
- Continued the recorded next task by auditing outcomes 6 and 7. Added `bio-her-046` and `bio-her-047` for livestock cross-breeding and selection evidence (o6); added `bio-her-048` and `bio-her-049` for managing inbreeding depression and developing uniform plant lines (o7).
- Added exact outcome mapping and distractor-feedback regression coverage. Updated the global bank expectation to 332 and balanced answer positions to 83 per A/B/C/D in `BiologyQuestionBankTest.kt` and `LearningCatalogTest.kt`.
- Source commit: `dec1bf36410ba527ee497f86a3eadee073d1e05a`; outcome tests: `8ffabe1fce1e2f422d3ebaa2a83da831242fe97b`; catalog count correction: `5106d61c9adf329ca150ff331e248bc1fd42ae74`.
- Current D2 counts: o1=3, o2=5, o3=4, o4=4, o5=9, o6=4, o7=4, o8=2, o9=4, o10=4, o11=6. Heredity 49 items; whole Biology 332 items; answer positions A/B/C/D=83 each.
- Exact-head CI for the current documentation head is pending. No APK artifact or device verification is claimed. Heredity remains IN DEVELOPMENT.
- Next: verify current exact-head CI, then audit outcome 8 statement coverage and stage-level assessment sufficiency.


## 2026-12-09 — D2 outcome 8 assessment-depth extension and CI assertion repair

- Exact-head CI run 48354885936 on `89daaff9dc0767349617df9b79da412c3c3e32e4` compiled production and test Kotlin but failed one assertion in `BiologyQuestionBankTest.completeBankHasNoDuplicatePromptsOrRepeatedOptionsWithinAnItem`: expected 328, actual 332. Corrected the remaining stale assertion to 332 in commit `41e6355c17e2f0e6ee562813d0a2b347afe76b3e`. The follow-on CI run 48356389135 was cancelled when the next content commits superseded its head.
- Outcome 8 stage audit confirmed the existing two dedicated Virtual Lab panels (GMO biosafety and gene-therapy evidence review), separate 20-mark GMO and gene-therapy Project case studies, and distinct teaching/context cases. The direct Quiz set was only two items, so added `bio-her-050` on gene-therapy evidence quality and long-term follow-up, and `bio-her-051` on germline heritability, intergenerational ethics and consent.
- New assessment source commit: `e276b52b4b0a32c233323c040f064a5654649516`; focused mapping/feedback and aggregate tests: `bb88f8a8d47b197a05b191bb63bf0c45e489763c`; LearningCatalog aggregate count: `f9e36cdab53c591df48d00012e2fe4139134ee3a`.
- Outcome 8 now has four direct quiz items. Heredity total: 51; D2 counts: o1=3, o2=5, o3=4, o4=4, o5=9, o6=4, o7=4, o8=4, o9=4, o10=4, o11=6. Whole Biology bank: 334 items; answer positions A=84, B=84, C=83, D=83. Existing 36 concept checks, 14 Virtual Lab panels, 22 Examples, 12 Context cases and five Project tracks are unchanged.
- CI runs triggered by the source and test commits were cancelled as later commits arrived. Run 48356905429 is queued on `f9e36cdab53c591df48d00012e2fe4139134ee3a`; no pass, APK artifact or device acceptance is claimed yet.
- Next: verify exact-head Android CI on the final documentation head, then continue the statement-level audit at D2 outcome 9. Keep D2 IN DEVELOPMENT pending academic review, WAEC primary-source verification, resource-rights review and device acceptance.

- **E2 objective reconciliation:** The official JAMB IBASS table contains a general evidence objective plus three specific evidence objectives. E2 now uses four internal IDs (general evidence; fossil/comparative evidence; plant/animal trends; genetic studies/mutation). Nine mapped items carry the general ID and the relevant specific ID; biogeography remains enrichment. Mapping commit `0cb5d1b7d91b12ff8af9380c3d54c851c4729c74`; test `a2969e71caedd0fa5cfd053168353e393dc6836b`.


## 2026-12-09 — C2 implementation handover

- C1 exact-head run 48367439832 passed on `2e05141c547964a21c0ad1fb230ed5405f092a35`; artifact ID 16315493166, SHA-256 `5b4f07f9e4a70471f995fa5017d65e42b68b1a9bf15f25e4ff65bbc9d40ed664`.
- C2 code/test batch commit: `4be13fc20c095eb72311870c0ae0f9c3767acb92`. Added checks `bio-interactions-21`–`-24`, Quiz item `bio-eco-i-011`, six local objective mappings, a runoff/nitrate Context and interactive carbon/oxygen, water and nitrogen cycle pathway lab. Existing energy-transfer lab and 20-mark Project retained.
- C2 inventory: 4 instructional objectives, 12 teaching points, 24 checks, 72 distractor explanations and 11 mapped Quiz items. Biology bank: 338 items; answer positions A=84, B=85, C=84, D=85.
- Exact-head CI pending; no new APK or device verification claimed. Next: verify CI, then audit C3 Natural Habitats.


## 2026-12-09 — C3 Natural Habitats audit and activity additions

- Read the existing `JambBiologyHabitatsContent.kt`, lesson registry and JAMB crosswalk before editing. The existing 3 local objectives, 9 teaching points and 13 checks were retained; no lesson or check IDs were recreated.
- Reconciled local objectives with the two official C3 candidate objectives on printed page 34 of the JAMB IBASS Biology syllabus. Objective 1 is prerequisite habitat classification; Objective 2 covers organism associations; Objective 3 combines direct adaptation content with supporting limiting-factor, human-impact and field-evidence material.
- Added an interactive quadrat lab with three clearly labelled simulated habitat datasets and five replicates per dataset. The mean-density helper validates non-empty, non-negative counts and positive quadrat area.
- Added a field-sampling Context with a worked result: mean count 11 per 0.25 m² quadrat; estimated density 44 plants m⁻². Added a 20-mark field investigation Project and four verification questions.
- Added regression coverage for Context reasoning, density calculations, invalid inputs, simulated dataset consistency and Project verification.
- Implementation/test commits are recorded under `BIO-C3-NATURAL-HABITATS-AUDIT-001`. Exact-head Android CI run `48402947673` is in progress on `64879368bcf09899c66a944d4b87ac1d6d8f53d9`.
- Remaining: map legacy Quiz items `bio-hab-001`–`-010` to the two official C3 objectives, check habitat-example completeness, complete exact-head CI/APK verification, then proceed to the next registered lesson only after this audit checkpoint.


## 2026-12-09 — C3 mapped Quiz assessment expansion

- Added four original C3 bank items `bio-hab-011`–`-014`: mayfly/stream association, mangrove pneumatophore adaptation, epiphytic orchid resource acquisition and savanna burrowing/nocturnal behaviour.
- Mapped `bio-hab-011` to `jamb-bio-c3-o1`; mapped `-012`–`-014` to the relevant association/adaptation keys `o1` and `o2`. Each new item has three option-specific distractor explanations.
- Updated global Biology bank count from 338 to 342 and answer-position counts from A=84, B=85, C=84, D=85 to A=85, B=86, C=85, D=86. Stable legacy question IDs were preserved.
- Added regression assertions for the four mappings and all 12 distractor explanations; updated aggregate count tests.
- Source commit `ede198bb863f9d7599ee38f61a0fe712354f957c`; focused test commit `e7e930d406d416319e800a65f93d9597afe8b77e`; aggregate-count test commit `4a50d06e645527c677c51f1754eee5ec8cb84e05`.
- Exact-head CI is pending for the final current branch head. Ten older C3 bank items remain unmapped and need an audit before claiming full Quiz traceability.


## Current active work — C3 physiological adaptation and CI repair (9 December 2026)
- Reconciled the failed exact-head run `48404116059` on `afef2456953cbc201cb7c64414a56cc8d8814fd7`: Kotlin compilation succeeded, but 718 unit tests included two failures in bank-wide correct-answer balance. The observed distribution was A=85, B=87, C=84, D=86; the test expected A=85, B=86, C=85, D=86. APK build/upload were skipped. This is a test failure, not a compile failure.
- Reordered the distractors in `bio-hab-008` while preserving its correct transect concept and option-specific feedback, moving its correct answer from B to C.
- Added marine bony fish osmoregulation teaching, check `bio-habitats-14`, and mapped Quiz item `bio-hab-015` (`jamb-bio-c3-o2`). Added regression assertions for the physiological mechanism and mapping. Global Biology bank count is now 343; expected correct-answer distribution is A=86, B=86, C=85, D=86.
- Updated C3 lesson registry and JAMB statement crosswalk. C3 inventory: 3 local objectives, 9 teaching points, 14 checks, 42 distractor explanations, 15 Quiz items (5 mapped, 10 supporting/unmapped), quadrat Virtual Lab, Context and field Project.
- **Next action:** run exact-head Android CI after final documentation updates. Inspect any failing test logs before further content work. Do not claim APK build, academic sign-off or device acceptance until separately verified. C3 remains IN DEVELOPMENT.


## C3 CI correction — 9 December 2026
- Exact-head run 48405257448 compiled production and test Kotlin and executed 719 unit tests. Four failures were stale C3 concept-check count assertions in JambBiologyDeepContentTest.kt: expected 13 checks / 39 distractor explanations, actual 14 / 42. The new check is intentional and already present in the lesson source; APK build/upload were skipped.
- Corrected the C3 regression expectations to 14 checks, objective distribution [4, 4, 6], and 42 distractor explanations. No production content was removed to satisfy stale tests.
- The next action is a fresh exact-head Android CI run after the test and documentation corrections. Do not claim APK verification until build and upload succeed. C3 remains IN DEVELOPMENT.


## 2026-12-10 — C3 exact-head verification and C4 assessment traceability

- C3 final exact-head Android CI [48503811284](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48503811284) passed on `c8170292d58964804c46b699edd8c5906ae5e4bf`: unit tests, debug APK build and artifact upload. Artifact `16381218884`, 20,956,054 bytes, SHA-256 `4ad4b7279a5b71121706d731c5eec8d144903e3c37078800f560aadee0d92c9a`. C3 has 14 concept checks and 15 Quiz items; five items map directly to C3 and ten remain intentionally unmapped.
- Started `BIO-C4-BIOME-TRACEABILITY-001`. Official JAMB C4 has two objectives: locate the listed biomes in regions and apply their features to identify regional characteristics. Existing six-objective/18-point/26-check teaching was preserved.
- Audited ten existing C4 bank questions. Added `bio-biome-011`–`-014` for regional sequence, named highland locations, northern semi-arid conditions and Guinea savanna comparison. Nine of 14 questions map to the two official C4 objective keys; five supporting items remain unmapped. All 14 now have three distinct option-specific distractor explanations.
- Biology bank total is 347; expected answer positions A=87, B=87, C=86, D=87. Focused mapping/feedback regression and aggregate count tests were updated. Exact-head CI for final documentation head remains pending.


## 2026-12-10 — C4 exact-head CI failure triage and repair

- Android CI run [48510003952](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48510003952) on `1c425a42011a09b214106bee5ee4bda8b80e6b4a` compiled production and test Kotlin and executed 721 tests; 719 passed and two failed. The APK build and upload were skipped.
- `BiologyQuestionBankTest.nigerianBiomesPracticeMapsOnlyDirectC4ObjectivesAndExplainsEveryDistractor` found one legacy Sudan-savanna distractor explanation at 69 characters, below the documented 70-character minimum. Expanded the explanation without changing the question, answer or ID.
- `TopicScenarioActivitiesTest.nigerianBiomesContextInterpretsRegionalEvidenceAcrossGuineaSudanAndSahel` expected the literal phrase “shorter wet season”, while the accurate Context explanation says “shorter rainy season”. Aligned the regression assertion to the teaching wording; no production Context content changed.
- Repair commits: bank explanation `a0246b2e0710875c1944706ca013cc1ef9eafbd8`; Context test assertion `4dc86e62ce88e37a07e12aaff217875f01f2dc93`. Fresh exact-head CI is required. Do not claim APK build, academic sign-off or device acceptance until separately verified.

## 2026-12-11 — B7 outcome audit, Project expansion and CI repair

- Corrected the final missing comma after `bio-repro-33` in `JambBiologyReproductionContent.kt` (source commit `d72559c75d3b690bb337e6ebc8ba5accc3e33637`). Run [48757660178](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48757660178) compiled production and test Kotlin and executed 737 tests, but four stale assertions failed.
- Reconciled the assertions without reducing coverage: classification is 30 checks/90 explanations; reproduction is 38 checks/114 explanations; `bio-repro-38` maps to local point index 2; and the placenta check is asserted against its actual explanation ('selective exchange organ' and 'can cross it'). Test commits: `cba6e663f86eeca7945a44022eb6f04ce91f5492` and `03da23d225b82f4e8cf45143f4a71edc73be5acc`.
- Re-audited JAMB outcomes o5, o6, o9 and o10. Their teaching points, immediate checks, original JAMB questions, Context cases, Virtual Lab activities and Project tasks are traceable. Outcome o6 keeps the scientific distinction between placentation (ovule attachment) and fruit type (origin/structure); succulence is texture and can overlap with a simple fruit.
- Strengthened the five-task Project without changing task IDs: Task 1 now includes ovary section, all five placentation patterns and fruit categories; Task 5 includes folate, maternal nutrition, antenatal monitoring and medicine safety. The 20-mark rubric is rebalanced. Project verification expanded from four to six questions, with specific feedback for every answer option. Commits: `7bacf31f6b405906be9c6afc47a7934cdb01921e`, `c701f471364b78df15454320c9953e42f839f169`, `28ecfc8cc497537aa1730a422cd4fbfdbfb1ee77`.
- Exact-head CI [48758472256](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48758472256) was started on source/test head `28ecfc8cc497537aa1730a422cd4fbfdbfb1ee77`. The documentation refresh changes the branch head; a new exact-head CI run is required. Do not claim an APK or technical acceptance unless a run on the final head completes tests, debug APK build and artifact upload.
- Remaining work: audit all 41 JAMB questions and 123 distractor explanations for exam quality; verify lesson-stage gating and single-dispatch behavior; resolve current WAEC primary-syllabus confirmation; obtain independent academic review, rights validation and phone/tablet acceptance. B7 remains IN DEVELOPMENT.
## 2026-12-11 — B7 internal audit and exact-head verification

- Completed the internal implementation audit for B7 outcomes o5, o6, o9 and o10 across Concepts, Examples, Context, Virtual Lab, Project and Quiz. Reviewed all 41 JAMB question stems, options, answer keys, correct-answer explanations and 123 option-specific distractor explanations; no substantive scientific error requiring withdrawal was identified.
- Verified the six-pillar traceability matrix, all five placentation patterns, fruit-origin versus texture distinction, six Project reasoning checks with option-specific feedback, pollen-tube prerequisites, fruit/embryo practical coverage, single WAEC Lab dispatch and global lesson-stage/mastery gating tests.
- Exact-head CI [48758970623](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48758970623) passed on `70873224ae1bc7907ab6dc25fe78e34a1b4ec515`: 738 unit tests, debug APK build and artifact upload. Artifact `16509400637`, 21,047,124 bytes, SHA-256 `54a336aad00df4a1b8f9584dc74cb177a082d580203a9c16378786dcc2bef01d`.
- B7 remains IN DEVELOPMENT for release purposes because independent Biology/public-health review, current WAEC primary-syllabus confirmation, external-resource rights review and physical-device acceptance are still open. Internal content work may progress to B8 without claiming B7 release approval.