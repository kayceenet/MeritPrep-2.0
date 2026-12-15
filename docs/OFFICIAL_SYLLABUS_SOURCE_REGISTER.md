# Official syllabus source register

**Last checked:** 13 December 2026  
**Purpose:** Keep syllabus mapping tied to primary examination-board sources. This register is a source record, not a claim that every statement has already been mapped or taught.

## JAMB UTME

The JAMB Integrated Brochure and Syllabus System (IBASS) is the official syllabus delivery route. The following official IBASS PDF copies were accessible during this review:

| Subject | Official source | Current repository mapping |
|---|---|---|
| Biology | https://ibass.jamb.gov.ng/assets/uploads/Biology.pdf | `BiologyCurriculum`, `LearningCatalog` |
| Chemistry | https://ibass.jamb.gov.ng/static/media/Chemistry.9efd0b98043d56922aaa.pdf | `ChemistryCourse` |
| Physics | https://ibass.jamb.gov.ng/assets/uploads/Physics.pdf | `PhysicsCourse` and the five Physics course-extension files |

The Chemistry PDF was opened and its detailed syllabus headings and objectives were reviewed. It contains 18 numbered syllabus topics, from separation of mixtures through astronomical chemistry. The course currently has 18 corresponding topic entries. This is a topic-count comparison only; it does not establish statement-level completeness.

The Biology PDF begins with the detailed syllabus section on variety of organisms and specifies learning objectives for living organisms, cell structure, levels of organisation and organism diversity. Biology's current repository map has 24 learning units. These units still require an explicit statement-by-statement crosswalk to the current PDF.

A direct-source review on 13 December 2026 checked Section B, Topic 4 (Respiration) against the official IBASS Biology PDF. The section specifies respiratory organs/surfaces, gaseous exchange, aerobic and anaerobic respiration and ten candidate outcomes, including experimental interpretation of gases/heat, stomatal movement, yeast fermentation and the economic importance of yeasts. The current B4 statement-to-teaching-to-assessment record is `docs/lesson-registry/biology/bio-respiration.md`; this confirms the source wording, not independent academic or WAEC review.

A direct-source review on 13 December 2026 also checked Section B, Topic 5 (Excretion), against the official IBASS Biology PDF, printed page 31. The official content lists contractile vacuole, flame cell, nephridium, Malpighian tubule, kidney, stoma and lenticel; excretory mechanisms involving kidneys, lungs and skin; and plant excretory products. Its five candidate outcomes are to define and state the significance of excretion; relate the characteristics of each structure to its function; relate kidney structure to excretory and osmoregulatory functions; identify lung/skin functions and excretory products; and deduce the economic importance of plant excretory products, including carbon(IV) oxide, oxygen, tannins, resins, gums, mucilage and alkaloids. MeritPrep's internal IDs `jamb-bio-b5-o1`–`o5` map one-to-one to these five outcomes; the IDs are not JAMB numbering. See `docs/lesson-registry/biology/bio-excretion.md`. This source check confirms syllabus wording and mapping, not independent academic approval or WAEC coverage.


A further direct-source check on 7 December 2026 confirmed the Biology PDF remains accessible at the official IBASS URL. Section B, Topic 8 (printed page 33) specifies the meaning of growth and seed germination/conditions; its candidate objectives are to apply germination conditions to plant growth and differentiate epigeal and hypogeal germination. The Growth crosswalk now records these statements separately from B6 root/shoot growth-region and tropism objectives, B9 phytohormone objectives and D2 meiosis objectives. See `JAMB_BIOLOGY_STATEMENT_CROSSWALK.md`.

The Physics PDF is the source used by the 39-topic ordered map. The 39 topic entries are currently assembled from the base Physics syllabus list and the five course-extension files. The exact objective statements and their placement in lessons still require a full crosswalk and subject review.

## WAEC WASSCE

Official WAEC Nigeria pages confirm that examination syllabuses are made available to candidates through the Council's website and list Biology, Chemistry and Physics as science subjects:

- WAEC FAQ / examination information: https://www.waecnigeria.org/index.php/node/9
- WASSCE entry regulations: https://www.waecnigeria.org/node/102

**Primary-source limitation:** WAEC Nigeria's official FAQ confirms that subject syllabuses are made available on the Council's website, but the direct current PDFs were not located on the official WAEC domain during this review.

A fresh check on 7 December 2026 again did not locate a current WAEC Biology syllabus PDF on the official WAEC Nigeria site or its current news index. The official pages continue to establish that Biology is an examinable science subject and refer candidates to Council syllabuses, but they do not provide the current Biology syllabus document in the accessible material. The third-party copy therefore remains provisional. Official WAEC e-learning examiner materials remain useful primary evidence for the demands of specific past practical and theory questions (for example, the 2022 Biology Paper 3 castor-seed practical), but an examiner report or past paper is not a substitute for the current syllabus. The WAEC Biology crosswalk therefore remains provisional.

A third-party-hosted copy was also inspected directly: [WAEC_Biology_Syllabus.pdf on schoolingng.com](https://schoolingng.com/wp-content/uploads/2026/10/WAEC_Biology_Syllabus.pdf). Its extracted printed pages 5–6 include the Growth requirements (mitosis, enlargement, differentiation, dry-mass/size/length/cell-number measures, plant growth regions, auxins, tropisms, root/shoot-tip microscopy, and primary/secondary growth) and the examination scheme. The host is not a WAEC domain, and the PDF's upload path/date does not prove that the document is a newly issued 2026/2027 syllabus. It is recorded as a corroborating working copy only, not as primary-source verification.

**Provisional secondary copies located:** The independent website [waecsyllabus.com](https://waecsyllabus.com/) publishes 2026/2027 syllabus pages and links to PDFs it describes as official. These are useful working copies, not primary WAEC sources. Their pages report:
- [Biology 2026/2027](https://waecsyllabus.com/biology/) — 13 sections and 69 topics.
- [Chemistry 2026/2027](https://waecsyllabus.com/chemistry/) — 4 sections and 30 topics, including Section C for Nigeria, Sierra Leone, Liberia and The Gambia.
- [Physics 2026/2027](https://waecsyllabus.com/physics/) — 6 sections and 42 topics, including harmonised topics for short structured questions.

The Chemistry page provides detailed topic and practical-skill text, including quantitative analysis, qualitative analysis, redox titrations, cation/anion tests, halogen displacement, gas tests and organic functional-group tests. It also describes the Nigerian Section C scope. The Physics page includes harmonised short-structured-question topics beyond the main syllabus sections. These differences must be retained in the course mapping.

**Required next verification:** Obtain the exact 2026/2027 PDFs from WAEC or confirm their contents with the official WAEC e-learning/registration syllabus documents. Until that primary-source check is complete, any crosswalk derived from waecsyllabus.com must be marked provisional and must not be represented as officially verified.

## Required syllabus-audit workflow

1. Retrieve the current official PDF for each subject and examination (JAMB and WAEC separately).
2. Record its exact title, version/year, URL, access date and page count.
3. Extract every numbered topic, subtopic, content note and candidate objective.
4. Give every syllabus statement a stable internal identifier.
5. Map each statement to lesson sections, worked examples, diagrams/animations, simulations, virtual practicals and assessment items.
6. Record omissions, overlaps, differences between JAMB and WAEC, and any content beyond the stated examination scope.
7. Have a qualified subject reviewer verify the mapping and scientific accuracy.
8. Recheck the source each examination cycle; never infer that a prior year's PDF remains current.

## Release status

- JAMB topic-level mapping: present for Biology, Chemistry and Physics.
- JAMB statement-level mapping: **not yet complete or independently verified**.
- WAEC source retrieval and version verification: **pending**.
- WAEC statement-level mapping: **not yet complete or independently verified**.
- Subject-matter academic sign-off: **pending**.

Do not label any subject 100% syllabus-complete until all of the above evidence exists.
