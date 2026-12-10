# Biology lesson audit — Local Nigerian biomes (C4)

**Lesson ID:** `bio-biomes`  
**Subject:** Biology  
**Status:** IN DEVELOPMENT  
**Audit date:** 10 December 2026  
**Canonical lesson source:** `app/src/main/java/com/kaycee/meritprep/JambBiologyBiomesContent.kt`  
**Question bank:** `app/src/main/java/com/kaycee/meritprep/BiologyQuestionBank.kt`

## 1. Official JAMB scope

Primary source: [JAMB IBASS Biology syllabus](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf#page=8), Ecology, Topic 4: Local (Nigerian) Biomes.

Listed content:
- Tropical rainforest.
- Guinea savanna (southern and northern).
- Sudan savanna.
- Desert.
- Highlands of montane forests and grasslands of the Obudu, Jos and Mambilla Plateaus.

Official objectives:
1. Locate biomes in regions.
2. Apply knowledge of the features of the listed local biomes to determine the characteristics of different regions of Nigeria.

Repository keys `jamb-bio-c4-o1` and `jamb-bio-c4-o2` are internal traceability labels, not official JAMB numbering.

## 2. Existing lesson preserved

The canonical lesson was inspected before changes. It contains six local instructional objectives, 18 teaching points and 26 inline concept checks. Tests assert the six-objective structure, point-to-check coverage, teaching depth, four-option question structure and option-specific feedback. Existing lesson and check IDs were retained.

The six local teaching blocks cover:
1. Nigeria's ecological gradient, rainfall seasonality and climograph interpretation.
2. Tropical rainforest structure, organisms and derived savanna.
3. Freshwater swamp, mangrove and rainforest comparison.
4. Southern/northern Guinea savanna, Sudan savanna and the semi-arid Sahel transition.
5. Nigerian highlands, montane vegetation and altitude-related conditions.
6. Regional mapping, named locations and ecological transition interpretation.

Some material is supporting or cross-topic rather than a separate official C4 requirement: freshwater swamp/mangrove are C3 habitat material; derived savanna and human pressures are useful contextual extensions; Sahel is treated as a semi-arid transition and not simplistically equated with the core Sahara desert.

## 3. Six-stage lesson route audit

- **Concepts:** Existing six local objectives, 18 teaching points and 26 concept checks are retained; tests verify that every teaching point is assessed.
- **Examples:** Existing `NigerianBiomesWorkedExample()` remains in the Examples stage.
- **Context:** Added a dedicated `bio-biomes` case to `TopicScenarioLibrary`. It asks learners to interpret a northward field transect and distinguish the wetter Guinea savanna, drier Sudan savanna and semi-arid Sahel using wet-season length, grass height and woody cover. Feedback cautions that these are broad transitions and that soil, fire, grazing and land use also affect vegetation. This is a decision-making case, not a duplicate of the calculation lab.
- **Virtual Lab:** Existing `NigerianBiomeInvestigationLab()` remains routed to the Lab stage.
- **Project:** Existing `NigerianBiomesProjectBrief()` remains routed to the Project stage.
- **Quiz:** Existing objective-mapped JAMB practice is supplemented by the existing data-interpretation assessment and separately labelled WAEC theory and field-practical tasks. JAMB and WAEC scope must remain distinguished.

## 4. Quiz-stage audit and implementation

The existing ten-item `nigerianBiomes` bank was retained. The audit found that its items lacked runtime JAMB objective IDs and option-specific distractor explanations. Four original questions were added:
- `bio-biome-011`: northward rainforest–Guinea–Sudan regional sequence.
- `bio-biome-012`: correct state locations of Jos, Mambilla and Obudu highlands.
- `bio-biome-013`: the JAMB-listed desert features and the distinction between a true desert and Nigeria's semi-arid Sahel transition.
- `bio-biome-014`: southern-versus-northern Guinea savanna rainfall and vegetation comparison.

Nine of the 14 questions are directly mapped:
- `bio-biome-001` → `o1`, `o2`.
- `bio-biome-004` → `o2`.
- `bio-biome-005` → `o2`.
- `bio-biome-007` → `o2`.
- `bio-biome-008` → `o1`, `o2`.
- `bio-biome-011` → `o1`.
- `bio-biome-012` → `o1`.
- `bio-biome-013` → `o1`, `o2`.
- `bio-biome-014` → `o1`, `o2`.

The five items `bio-biome-002`, `-003`, `-006`, `-009` and `-010` remain deliberately unmapped. They assess C3 mangrove habitat/adaptation, Sahel transition enrichment, general biome-boundary reasoning and human land-degradation support material rather than direct C4 syllabus evidence. All 14 items now contain three distinct, option-specific distractor explanations. No existing IDs were changed.

## 5. Verification tests

Added `nigerianBiomesContextInterpretsRegionalEvidenceAcrossGuineaSudanAndSahel` for the new Context case. Added `nigerianBiomesPracticeMapsOnlyDirectC4ObjectivesAndExplainsEveryDistractor`, which asserts:
- 14 unique C4 bank items.
- Exact direct-mapping membership and objective IDs.
- Five supporting items remain unmapped.
- Both official objective keys are represented.
- Every question has exactly three distinct distractor explanations, one for each incorrect option, each at least 70 characters.

Updated aggregate Biology bank expectations from 343 to 347 and correct-answer position counts from A=86/B=86/C=85/D=86 to A=87/B=87/C=86/D=87. The four added questions use correct answer positions A, B, C and D respectively.

**Implementation commits:** Context scenario `d4b3567c4f74be013a25bc27a4a7cc329af1c868` and regression test `136b68280fe9c22d7687d2d645677c22db6a952e`; initial bank expansion `88e44bca17188b145b07183c9b346cb45d62f5ae`; initial focused mapping test `aac8d933758dfd3dca5ccda9dd02f0871c9bcebf`; aggregate count/balance update `26f6cfb1bb63e7860fbdc7e179145a08545de996`; refined `bio-biome-013` to test the official desert content while distinguishing Nigeria's Sahel transition in source commit `7209bf244113e726615e7ff91591d3548aec7bd0`; added explicit desert/Sahel regression assertions in `93ec2a38d64a13f12b6acbbbe778b389a30ba994`. Exact-head CI remains pending; do not claim tests/build/APK verification until the workflow completes on the final documentation head.

## 6. Outstanding review and release gates

- Independently review Nigerian regional boundaries, biome examples and ecological descriptions.
- Verify the current WAEC-issued Biology syllabus and distinguish WAEC-only extensions from JAMB C4 scope.
- Review the accuracy of regional climate comparisons and montane-location examples.
- Complete rights review for external maps/media and verify offline fallbacks.
- Test the lesson and new Quiz items on supported phone/tablet layouts and a physical Android device.

C4 remains **IN DEVELOPMENT**. The implementation and mapping work must not be described as academically certified or fully complete.


## 6A. C4 exact-head CI repair (10 December 2026)

The first C4 exact-head CI run (48510003952, commit `1c425a42011a09b214106bee5ee4bda8b80e6b4a`) executed 721 tests; 719 passed and two failed. The first failure was a 69-character legacy distractor explanation against the explicit 70-character regression threshold. The second was a phrase mismatch between the Context assertion (“shorter wet season”) and the scenario's accurate wording (“shorter rainy season”). Both were repaired without changing lesson objectives, question IDs, answer keys or Context teaching. Source/test commits: `a0246b2e0710875c1944706ca013cc1ef9eafbd8`, `4dc86e62ce88e37a07e12aaff217875f01f2dc93`. Fresh exact-head CI remains mandatory.


### Exact-head CI verification — 10 December 2026

Android CI run [48555043834](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48555043834) passed on exact branch commit `b46da1d71beae9f1948727badb26de4ef9aacfe7`. Unit tests, debug APK build and artifact upload succeeded. Artifact `MeritPrep-debug-apk`, ID `16409168024`, 20,962,841 bytes, SHA-256 `da55ba90331eeb027833bf55da2503c630e9ff44feb6326ece080a431ee8aac6`.

This clears the automated technical verification gate for that exact C4 commit. It does not constitute independent academic approval, current WAEC syllabus verification, rights clearance or physical-device acceptance. C4 remains IN DEVELOPMENT pending those gates.
