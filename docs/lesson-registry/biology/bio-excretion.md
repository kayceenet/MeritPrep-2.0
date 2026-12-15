# Biology B5 — Excretion and osmoregulation

**Lesson ID:** `bio-excretion`  
**Learner-facing title:** Excretion and osmoregulation  
**Task ID:** `BIO-B5-CONTEXT-PROJECT-001`  
**Status:** IMPLEMENTED IN SOURCE / EXACT-HEAD CI PENDING / ACADEMIC REVIEW OPEN  
**Working branch:** `content/jamb-syllabus-depth-phase-1`  
**Primary syllabus reference:** Official JAMB IBASS Biology syllabus PDF, Section B, Topic 5: Excretion, printed page 31. Direct source checked 13 December 2026. The five MeritPrep internal IDs map one-to-one to the five published candidate outcomes; they are internal traceability keys, not numbering printed by JAMB. This confirms source wording and mapping, not independent academic review.

## 1. Existing lesson preserved

The canonical lesson was inspected before this extension. It already contained:

- Five objective groups.
- Fifteen teaching points.
- Fifteen unique concept checks.
- A correct-answer explanation and option-specific explanations for the incorrect answers.
- A learner-facing catalogue with five stated learning outcomes.
- An interactive nephron-filtration model.

No existing objective, point, check, ID, catalogue content or nephron model was replaced.

## 2. Statement-group traceability

| Internal ID | Requirement group | Existing teaching coverage |
|---|---|---|
| `jamb-bio-b5-o1` | Official outcome i: define excretion and state its significance. | Objective group 1: definition, homeostasis and significance. Distinguishing egestion/secretion and nitrogenous waste forms are supporting teaching extensions, not separate JAMB outcome numbers. |
| `jamb-bio-b5-o2` | Official outcome ii: relate the characteristics of each listed excretory structure to its function. | Objective group 2: contractile vacuoles, flame cells, nephridia, Malpighian tubules, kidneys, stomata and lenticels, including structure-function relationships. |
| `jamb-bio-b5-o3` | Official outcome iii: relate kidney structure to excretory and osmoregulatory functions. | Objective group 3: kidney, nephron, filtration, reabsorption and hormonal regulation. |
| `jamb-bio-b5-o4` | Official outcome iv: identify the functions and excretory products of the lungs and skin. | Objective group 4: carbon dioxide, water vapour, sweat, water and salts. |
| `jamb-bio-b5-o5` | Official outcome v: deduce the economic importance of plant excretory products, including carbon(IV) oxide, oxygen, tannins, resins, gums, mucilage and alkaloids. | Objective group 5: gaseous products, storage/handling, tannins, resins, gums, mucilage, alkaloids and useful compounds. |

These are MeritPrep's five grouped learning outcomes. They are not asserted to be a one-to-one reproduction of JAMB's printed objective numbering.

## 3. Six-stage learning sequence

### Concepts

Five existing objective groups, 15 teaching points and 15 linked concept checks. Teaching covers metabolic wastes and homeostasis; excretion versus egestion/secretion; nitrogenous wastes; invertebrate excretory structures; plant stomata/lenticels; kidney and nephron structure; ultrafiltration; selective reabsorption; hormonal water regulation; lung/skin excretion; and plant products.

### Examples

Each of the 15 existing teaching points contains an example and examination-focus note. The examples remain attached to their canonical teaching points.

### Context

Five selectable scenarios are now returned by `TopicScenarioLibrary.findAll("bio-excretion")`:

1. Urea excretion compared with egestion of undigested fibre and secretion of digestive enzymes.
2. Malpighian tubules in insects compared with flame cells and contractile vacuoles.
3. Glucose filtration and selective reabsorption in the proximal convoluted tubule.
4. Carbon dioxide/water-vapour excretion by lungs and water/salts/small urea losses in sweat.
5. Economic uses of latex, tannins and resins.

Each scenario has three distinct options, a worked scientific explanation and a separate explanation for each incorrect option. Their five internal B5 IDs collectively cover the five local requirement groups.

### Virtual Lab

The existing `NephronExplorer()` remains the B5 interactive model. Students vary an illustrative filtration-driving pressure and select small solute, plasma protein or blood cell to explore what can enter the filtrate. The model states that its pressure scale is illustrative and that real glomerular filtration depends on hydrostatic/oncotic pressures, renal blood flow and filtration-barrier integrity. It is not a calibrated physiological simulator and does not replace a full model of tubular transport.

### Project

**Title:** Survey local plant excretory products and evaluate their economic uses.

The project uses non-destructive field observation and verified reference material. Students identify selected plants, classify observed or documented products (for example latex, tannins, resins, gums, mucilage or selected alkaloids), verify economic uses, record evidence and sources, calculate category frequencies/percentages, graph the sample and discuss limitations.

The 26-mark rubric covers survey question and plant identification (3), safe/non-destructive method (4), scientific classification (4), evidence and references (4), economic-use reasoning (4), calculations and graph (4), and conclusion/limitations/communication (3).

Safety rules prohibit tasting, chewing, burning, closely inhaling, skin application, cutting bark or deliberately collecting unknown sap/latex/resin. Irritating, toxic or uncertain examples must be represented with photographs or teacher-prepared materials. The project explicitly warns that economic use does not establish safety and that a small local survey cannot establish national abundance or market value.

Five Project verification questions test evidence quality, plant-product safety, percentage calculation, safe observation and sampling limitations. All five must be answered correctly for the Project reasoning gate.

### Quiz

The existing 15 concept checks remain in the Concepts mastery sequence. The separate B5 Quiz bank contains 14 original MeritPrep questions, `bio-exc-001`–`bio-exc-014`, mapped across all five internal B5 IDs. The ten existing items were retained and mapped; four new questions cover lung/skin excretion and economic plant products. All 14 have three option-specific distractor explanations (42 total). These are original MeritPrep questions, not official past questions. The 15 concept checks remain formative concept-level checks, distinct from the Quiz bank.

## 4. Code and test locations

| Purpose | File |
|---|---|
| Canonical deep teaching and 15 concept checks | `app/src/main/java/com/kaycee/meritprep/JambBiologyExcretionContent.kt` |
| Learner-facing objectives and summary | `app/src/main/java/com/kaycee/meritprep/LearningCatalog.kt` |
| Nephron filtration model and stage routing | `app/src/main/java/com/kaycee/meritprep/BiologySupplementalActivities.kt`; `LearningCatalog.kt` |
| Context scenarios | `app/src/main/java/com/kaycee/meritprep/TopicScenarioActivities.kt` |
| Applied Project brief | `app/src/main/java/com/kaycee/meritprep/BiologyCellProject.kt` |
| Project reasoning checks | `app/src/main/java/com/kaycee/meritprep/LearningCatalog.kt` (`excretionProjectVerificationQuestions`) |
| Objective-mapped Quiz bank (14 items) | `app/src/main/java/com/kaycee/meritprep/BiologyQuestionBank.kt` (`BiologyQuestionBank.excretion`) |
| Quiz bank mapping/feedback tests | `app/src/test/java/com/kaycee/meritprep/BiologyQuestionBankTest.kt` |
| Deep-content tests | `app/src/test/java/com/kaycee/meritprep/JambBiologyDeepContentTest.kt` |
| Context tests | `app/src/test/java/com/kaycee/meritprep/TopicScenarioActivitiesTest.kt` |
| Project tests | `app/src/test/java/com/kaycee/meritprep/BiologyCellProjectTest.kt` |

## 5. Verification and outstanding gates

**Automated tests added in this batch** assert five unique Context cases, coverage of all five internal IDs, three distinct options, valid answer indices, complete two-option distractor feedback, evidence terms for each group, a complete Project brief, 26-mark rubric, non-destructive method, percentage calculation, traceable references, safety limitations and five valid Project reasoning questions. Question-bank tests assert 14 unique B5 Quiz items, exact mapping of each item to one of the five internal IDs, coverage of all five IDs, all three distractor explanations per item (42 total), and the new lung/skin and plant-product coverage. Aggregate tests assert 392 total Biology questions with a balanced distribution of 98 correct answers at each option index.

**Exact-head CI:** Run [49110211748](https://github.com/kayceenet/MeritPrep-2.0/actions/runs/49110211748) failed at Kotlin compilation due to a missing closing parenthesis after `bio-exc-010`; the targeted correction is committed as `92a0e0483fdbaff162438b9fdd4f1999693606b1`. CI for this corrected commit and final documentation head is pending. Do not claim tests/build/upload passed until the exact final head is confirmed.

Remaining work:

1. Verify the current exact-head Android CI; repair only demonstrated failures.
2. The official JAMB wording and five-outcome mapping were directly checked against the IBASS PDF, Section B Topic 5, printed page 31, on 13 December 2026. Independent subject review of the mapped teaching remains outstanding.
3. Audit the 15 existing concept checks for scientific accuracy and statement-level assessment coverage.
4. Review the 14 mapped B5 Quiz questions and 42 distractor explanations for scientific accuracy, option quality and coverage of all five requirement groups.
5. Obtain independent Biology teacher review of kidney physiology, excretory structures and plant-product classification.
6. Verify current WAEC-issued Biology syllabus before assigning WAEC IDs or claiming WAEC practical/theory coverage.
7. Revalidate external resources and licensing; complete responsive phone/tablet, offline and physical-device acceptance.

Do not mark B5 VERIFIED, MASTERY-READY or COMPLETE until the applicable academic and release gates have evidence.
