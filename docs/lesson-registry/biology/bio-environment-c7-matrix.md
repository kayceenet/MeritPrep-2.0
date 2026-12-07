# Biology C7 — statement-to-teaching-to-assessment matrix

**Lesson:** `bio-environment` — Humans, Health and the Environment  
**Status:** IN DEVELOPMENT; this matrix is an audit instrument, not a completion certificate.  
**Primary syllabus:** [Official JAMB IBASS Biology PDF, C7, pages 35–36](https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf#page=9)  
**Checked:** 7 December 2026

The table below maps the official JAMB C7 candidate statements to the current lesson. A topic being mentioned in a teaching paragraph does not count as fully assessed unless an appropriate question or practical task checks it.

| Official JAMB C7 candidate statement | Teaching evidence in `JambBiologyEnvironmentContent.kt` | Assessment evidence | Audit status / remaining work |
|---|---|---|---|
| Identify ecological conditions favouring common endemic and potentially epidemic diseases, including malaria, meningitis, dracunculiasis, schistosomiasis, onchocerciasis, typhoid and cholera. | `Hosts, reservoirs and vectors`; `Ecological conditions and control of other endemic diseases`; `Malaria life cycle and vector control`. | `bio-environment-07`–`-09`, `-19`, `-22`–`-25`, `-35`, `-36`. | **PARTIAL** — dracunculiasis, onchocerciasis, malaria, typhoid and related transmission are directly assessed; meningitis and schistosomiasis are taught and appear in distractors but need dedicated assessment items. |
| Relate the biology of each disease vector or agent to disease spread and control. | Disease-specific agent/vector biology: Plasmodium/Anopheles, Onchocerca/Simulium, Schistosoma/freshwater snails, Guinea-worm/copepods, Salmonella Typhi and poliovirus. | `bio-environment-04`, `-07`–`-09`, `-19`, `-23`–`-25`, `-35`, `-36`. | **PARTIAL** — dedicated checks cover several major examples; complete one-to-one assessment for every named disease remains required. |
| Use causative organisms, transmission modes and symptoms of listed diseases to explain prevention, treatment and control. | Disease agents, routes, symptom interpretation, sanitation, vector control, vaccination and responsible treatment. | `bio-environment-04`–`-12`, `-19`, `-22`–`-25`, `-35`, `-36`; transmission-chain virtual lab. | **PARTIAL** — symptoms and transmission are tested, but treatment/control decisions for each named disease need a more explicit item-level audit. |
| Apply principles of inoculation and vaccination to disease prevention. | `Immunisation, medicines and antimicrobial resistance`. | `bio-environment-11`, `-25`; transmission-chain virtual lab. | **COVERED** — concept and applied transmission-prevention assessment are present. |
| Categorise pollution into air, water and soil pollution. | `Air, water and land pollution`. | `bio-environment-13`–`-15`. | **COVERED** — all three categories and representative pollutants are taught and assessed. |
| Relate effects of common pollutants to human health and environmental degradation. | `Air, water and land pollution`; supplementary `Noise, thermal and radioactive pollution; accumulation`. | `bio-environment-13`–`-15`. | **COVERED** for core air/water/soil examples; supplementary pollution types are not counted as required C7 coverage. |
| Determine methods by which each pollutant may be controlled. | `Pollution control and environmental management` covers air-emission controls, wastewater/effluent treatment, runoff prevention, safe hazardous-waste disposal and remediation. | `bio-environment-34`, `-39`. | **PARTIAL** — air and water controls are directly assessed; add a soil-pollution control question and verify that the control methods are appropriately matched to pollutant type. |
| Examine sanitation, solid-waste and sewage disposal, community health and personal hygiene. | `Sanitation, hygiene and safe water`; primary and secondary sewage treatment; community health and outbreak prevention. | `bio-environment-10`, `-20`; community environmental-health project. | **COVERED** — concept checks and the applied project assess safe sanitation and sewage reasoning. |
| Assess roles/functions of WHO, UNICEF, IRCS and the national health/environment ministries. | `Health agencies and coordinated public-health action`. | `bio-environment-29`, `-30`, `-40`. | **PARTIAL** — WHO, UNICEF and Red Cross roles are directly assessed; add an explicit assessment of the Nigerian health/environment ministries. |
| Apply methods of conserving renewable and non-renewable natural resources. | `Biodiversity, conservation and ecosystem services`; `Conservation agencies, desertification and protected-area management`; `Sustainable resource use and environmental action`. | `bio-environment-17`, `-18`, `-32`; 26-mark community environmental-health project. | **PARTIAL** — sustainable practice is taught; add an explicit renewable-versus-non-renewable resource conservation decision item. |
| Outline benefits of conservation and prevention of desertification. | Ecosystem services, vegetation cover, shelterbelts, controlled grazing, soil/water conservation and community land management. | `bio-environment-17`, `-18`, `-32`. | **COVERED** — benefits and desertification-prevention methods have concept-check evidence. |
| Identify national/international conservation bodies (NCF, Federal Ministry of Environment, Nigeria National Parks, WWF, IUCN, UNEP) and assess their activities. | `Conservation agencies, desertification and protected-area management` describes each body's remit. | `bio-environment-31`, `-37`; other bodies appear in distractors. | **PARTIAL** — NCF and IUCN are directly assessed; add specific checks for Nigeria National Park Service, WWF/UNEP and the Federal Ministry of Environment. |
| Identify locations and importance of Nigerian game reserves and national parks. | Named examples and state locations: Yankari, Kainji Lake, Cross River, Gashaka-Gumti, Okomu and Old Oyo. | `bio-environment-21`, `-33`, `-38`. | **PARTIAL** — three locations are directly assessed; expand the question bank to cover the remaining named examples and their conservation importance. |

## Supplementary material — not counted as official C7 coverage

- Drug abuse, addiction, commonly misused substances, effects and prevention (`bio-environment-26`–`-28`) are taught as supplementary health education. The currently verified official IBASS PDF does not list drug abuse under C7.
- Noise, thermal and radioactive pollution are supplementary extensions; the official C7 pollution categories are air, water and soil.
- Non-communicable disease and general health-determinant content provide supporting health context.

## Required closure work

1. Add assessment items for meningitis and schistosomiasis, and complete the named-disease agent/transmission/control audit.
2. Add a soil-pollution control question.
3. Assess Nigerian health/environment ministry roles directly.
4. Add checks for Nigeria National Park Service, WWF/UNEP and Federal Ministry of Environment activities.
5. Add an explicit renewable/non-renewable conservation decision question.
6. Expand national-park/game-reserve location and importance questions beyond the three currently assessed examples.
7. Verify every added item for four distinct options, correct answer, three specific distractor explanations of at least 70 characters, and a valid teaching-point index.
8. Re-run the full unit-test suite, debug APK build and artifact upload after each coherent code batch.

Do not mark C7 complete until every row is COVERED with traceable teaching and assessment evidence, the WAEC source gate is resolved separately, and academic/device release gates pass.
