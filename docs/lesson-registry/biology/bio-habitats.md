# Biology C3 — Natural habitats

**Lesson ID:** `bio-habitats`  
**JAMB area:** C — Ecology, Topic 3  
**Status:** IN DEVELOPMENT

## Official JAMB requirements

Source: [JAMB IBASS Biology syllabus, printed page 34](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf#page=7). The two candidate objectives are reproduced below; local objective keys are traceability labels, not JAMB-published numbering.

| Key | Official requirement | Evidence in current lesson |
|---|---|---|
| `jamb-bio-c3-o1` | Associate plants and animals with aquatic, terrestrial and arboreal habitats. | Local Objective 2; checks `bio-habitats-05`–`-08` assess stream, mangrove, epiphyte and burrow associations. Quiz item `bio-hab-011` directly assesses mayfly/stream association. The introductory habitat-classification checks `-01`–`-04` are supporting knowledge. |
| `jamb-bio-c3-o2` | Relate adaptive features to the habitats in which organisms live. | Local Objective 2 includes pneumatophores and epiphyte adaptations (`-06`, `-07`); Objective 3 includes burrowing/nocturnal behaviour (`-08`, `-10`). Quiz items `bio-hab-012`–`-014` assess mangrove pneumatophores, epiphytic resource acquisition and burrowing/nocturnal behaviour; they map to the relevant `o1`/`o2` keys. |

## Existing lesson inventory

The existing lesson is retained, not recreated: **3 instructional objectives, 9 teaching points, 13 concept checks and 39 option-specific distractor explanations**. Automated tests assert objective/check counts, point-to-check links, four-option structure, all distractor keys, feedback length and feedback specificity.

- **Local Objective 1 — habitat classification:** habitat, microhabitat and niche; aquatic; terrestrial and arboreal. Four checks (`bio-habitats-01`–`-04`) establish vocabulary and distinctions. This is useful foundation, not a third official C3 objective.
- **Local Objective 2 — organism associations:** pond/lake/stream communities; seashores, estuaries and mangroves; terrestrial and arboreal organisms. Four checks (`-05`–`-08`) cover mayfly/flowing-water association, mangrove pneumatophores, epiphytes and burrowing.
- **Local Objective 3 — adaptations, habitat change and evidence:** tolerance/resource availability; human influence; field observation. Six checks (`-09`–`-14`) cover limiting factors, nocturnal burrowing, quadrat use, association-versus-causation, wetland conversion and marine-fish osmoregulation. These include useful C1/practical cross-topic material; do not count every item as direct C3 evidence.

## Six-stage evidence and new additions

- **Concepts:** Existing three-objective teaching remains. The official syllabus has two C3 candidate objectives; the first local objective is prerequisite classification, while the third combines direct adaptation teaching with supplementary habitat-change and field-evidence material.
- **Examples:** Existing habitat examples cover freshwater, flowing water, seashore, mangrove, savanna/grassland, tree-top, epiphyte and burrow settings.
- **Context:** Added a school-field quadrat comparison. Five random 0.25 m² quadrats contain 12, 9, 15, 8 and 11 target plants; the worked mean is 11 plants per quadrat and estimated density is 44 plants m⁻². Feedback explains random placement, equal area, replication and placement bias.
- **Virtual Lab:** Added an interactive quadrat-sampling model with simulated grassland, forest-floor and pond-margin datasets. Learners collect five replicates, inspect the raw counts and calculate mean density using the quadrat area. These are explicitly simulated data and a supplementary ecology-practical skill, not a claim that quadrat sampling is a separate official C3 objective.
- **Project:** Added a 20-mark field investigation: compare plant distribution across habitat zones, use random/systematic quadrats or a transect, record raw replicates, calculate density or percentage cover, graph results, interpret cautiously and evaluate limitations. Four project-verification questions assess sampling design, calculation, raw-data retention and cautious inference.
- **Quiz:** The lesson has 15 original bank items. Five items (`bio-hab-011`–`-015`) map to the two official C3 objectives and each has three option-specific distractor explanations. The ten legacy items (`bio-hab-001`–`-010`) remain intentionally unmapped because they assess prerequisite vocabulary, supporting concepts or field methods rather than either official C3 objective. They now also have three specific distractor explanations each. All 15 items provide option-specific feedback; only `bio-hab-011`–`-015` count as mapped C3 objective evidence.

## Outstanding work and verification boundary

1. Audit every official C3 statement against teaching points and checks, distinguishing direct evidence from prerequisite and cross-topic enrichment.
2. Legacy Quiz feedback audit completed: all ten supporting items remain unmapped to avoid overstating syllabus coverage, and each now has three distinct, option-specific explanations. Reopen only if a later syllabus review demonstrates a direct C3 mapping.
3. Review biological accuracy and Nigerian habitat examples independently.
4. Verify any WAEC extension against a current WAEC-issued syllabus; review external-resource rights and test on a physical device.
5. Run Android CI against the exact current branch head and confirm the debug APK artifact.

The new Context, Virtual Lab, Project and verification questions are implemented in source. Exact-head Android CI [48503811284](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48503811284) passed on `c8170292d58964804c46b699edd8c5906ae5e4bf`: unit tests, debug APK build and artifact upload succeeded (artifact `16381218884`, 20,956,054 bytes, SHA-256 `4ad4b7279a5b71121706d731c5eec8d144903e3c37078800f560aadee0d92c9a`). C3 remains **IN DEVELOPMENT** pending independent Biology review, WAEC primary-source verification for extensions, rights review and device acceptance.


## Physiological adaptation coverage update — 9 December 2026
- Expanded Local Objective 3's teaching to explain osmoregulation in many marine bony fish: seawater intake, intestinal water absorption, active ion excretion through specialised gill cells and relatively low urine volume for water conservation. The teaching distinguishes this internal physiological process from structural and behavioural adaptations and contrasts the different osmotic challenge faced by freshwater bony fish.
- Added concept check `bio-habitats-14` under the adaptation/tolerance teaching point, with three specific distractor explanations.
- Added Quiz item `bio-hab-015`, mapped to `jamb-bio-c3-o2`, with three option-specific distractor explanations. It tests salt excretion through gill ion-transport cells using a separate scenario from the concept check.
- Current C3 inventory: 3 local objectives, 9 teaching points, 14 concept checks, 42 check distractor explanations, Context, quadrat Virtual Lab, assessed field Project, and 15 Quiz items (5 direct mapped; 10 supporting/unmapped).
- Technical CI for this batch is not yet complete. C3 remains **IN DEVELOPMENT** pending exact-head CI/APK, independent academic review, current WAEC primary-source verification and device acceptance.


**CI regression correction — 9 December 2026:** The first exact-head run after the physiological-adaptation extension (48405257448) compiled production and tests, then failed four stale count assertions expecting 13 checks / 39 explanations. Updated the regression suite to expect 14 checks / 42 explanations and objective distribution [4, 4, 6]. This is a test-maintenance correction for the intentionally added fourteenth check; it does not reduce or remove lesson content. Fresh exact-head CI/APK verification is pending.


## Exact-head technical verification — 10 December 2026
- CI [48503811284](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/48503811284) passed on `c8170292d58964804c46b699edd8c5906ae5e4bf`.
- Unit tests, debug APK build and artifact upload succeeded. Artifact `16381218884`; 20,956,054 bytes; SHA-256 `4ad4b7279a5b71121706d731c5eec8d144903e3c37078800f560aadee0d92c9a`.
- Physiological adaptation is directly assessed by `bio-hab-015`, mapped to `jamb-bio-c3-o2`. Five items are mapped; ten supporting items remain unmapped.
- Independent academic review, WAEC source verification for extensions, rights review and physical-device acceptance remain outstanding.
