package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class JambBiologyHeredityContentTest {
    @Test
    fun heredityUnitCoversTenObjectivesAndEveryTeachingPointHasAnInlineCheck() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        assertEquals(10, objectives.size)
        assertEquals(22, objectives.sumOf { it.points.size })
        assertEquals(36, objectives.sumOf { it.checks.size })
        assertTrue(objectives.flatMap { it.points }.any { it.teaching.contains("non-target effects", ignoreCase = true) })
        assertTrue(objectives.all { it.traps.isNotEmpty() })
        assertTrue(objectives.flatMap { it.points }.all {
            it.heading.isNotBlank() && it.teaching.length >= 250 &&
                it.example.isNotBlank() && it.examFocus.isNotBlank()
        })
        assertTrue(objectives.all { objective ->
            objective.points.indices.all { point ->
                objective.checks.any { it.pointIndex == point }
            }
        })
        assertTrue(objectives.flatMap { it.checks }.all {
            it.options.size == 4 && it.answer in it.options.indices &&
                it.explanation.isNotBlank() &&
                it.pointIndex != null && it.pointIndex in 0..2 &&
                it.distractorExplanations.keys == it.options.indices.filter { option -> option != it.answer }.toSet() &&
                it.distractorExplanations.values.all(String::isNotBlank)
        })
    }

    @Test
    fun heredityTeachingCoversJambSyllabusStatements() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val text = objectives.joinToString(" ") { objective ->
            objective.objective + " " + objective.points.joinToString(" ") { it.heading + " " + it.teaching }
        }.lowercase()
        listOf(
            "heritable", "non-heritable", "dna", "double helix", "chromosome", "secondary oocyte", "metaphase ii", "second polar body", "hbsc", "hbss", "β-thalassaemia",
            "meiosis", "segregation", "fertilisation", "probability", "cross-breeding",
            "inbreeding", "outbreeding", "sickle-cell", "rhesus", "haemophilia",
            "colour-vision", "baldness", "sex-influenced", "red-green", "genetically modified", "gene therapy", "biosafety",
            "recombinant dna", "insulin", "interferons", "enzymes", "gene flow", "non-target effects", "monitoring", "pre-marital", "haemoglobin-genotype testing", "mendel", "dihybrid", "linkage", "back cross", "gene replication", "root tips", "meristematic", "mitosis", "semi-conservative", "9:3:3:1", "waec", "homozygous", "heterozygous", "genotype", "phenotype", "cross-fertilisation"
        ).forEach { term -> assertTrue("Missing syllabus concept: $term", text.contains(term)) }
    }

    @Test
    fun crossBreedingExampleComparesObservedAndExpectedDataAcrossTwoCrosses() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val example = objectives[3].points[1].example
        assertTrue(example.contains("44 dominant and 16 recessive"))
        assertTrue(example.contains("45 dominant and 15 recessive"))
        assertTrue(example.contains("31 dominant and 29 recessive"))
        assertTrue(example.contains("30 of each"))
        assertTrue(example.contains("neither proves its genetic model"))
    }

    @Test
    fun geneticCounsellingExampleSeparatesHaemoglobinAndBloodGroupInheritance() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val example = objectives[6].points[0].example.lowercase()

        listOf(
            "two prospective parents",
            "confirmed hbas",
            "aa, as, as and ss",
            "25% aa, 50% as and 25% ss",
            "each pregnancy",
            "abo type and rh(d) status",
            "does not determine haemoglobin genotype",
            "rh-negative",
            "anti-d prophylaxis",
            "without telling a couple whom to marry"
        ).forEach { term -> assertTrue("Missing counselling distinction: $term", example.contains(term)) }
    }

    @Test
    fun xLinkedWorkedExampleDistinguishesOverallAndConditionalRiskAndPedigreeClues() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val point = objectives[4].points[1]
        val example = point.example.lowercase()
        val teaching = point.teaching.lowercase()

        listOf(
            "xᴴxʰ",
            "xᴴy",
            "four equally likely",
            "25% carrier daughter",
            "25% affected son",
            "50% of sons",
            "conditional probability",
            "each pregnancy"
        ).forEach { term ->
            assertTrue("Missing X-linked inheritance detail: $term", example.contains(term))
        }
        listOf(
            "hemizygous",
            "every daughter",
            "every son",
            "absence of father-to-son transmission",
            "pedigree"
        ).forEach { term ->
            assertTrue("Missing pedigree interpretation principle: $term", teaching.contains(term))
        }
    }

    @Test
    fun recombinantInsulinExampleExplainsProductionAndQualityControlStages() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val example = objectives[8].points[0].example.lowercase()

        listOf(
            "insulin-coding dna sequence",
            "expression vector",
            "production strain",
            "selected",
            "bioreactor",
            "harvested",
            "insulin precursor",
            "purification",
            "identity, potency, purity, sterility",
            "purified insulin product, not the living production strain"
        ).forEach { term -> assertTrue("Missing recombinant-production stage: $term", example.contains(term)) }

        val teaching = objectives[8].points[0].teaching.lowercase()
        listOf(
            "interferon products",
            "therapeutic enzymes",
            "replace or supplement an enzyme",
            "diagnostic reagents"
        ).forEach { term -> assertTrue("Missing recombinant product application: $term", teaching.contains(term)) }
        assertTrue(example.contains("recombinant interferon"))
        assertTrue(example.contains("therapeutic enzyme"))
    }

    @Test
    fun biosafetyExampleAppliesRiskAssessmentToASpecificHypotheticalCrop() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val example = objectives[7].points[1].example.lowercase()

        listOf(
            "hypothetical",
            "insect-resistant maize",
            "target pest",
            "receiving environment",
            "gene flow",
            "non-target organisms",
            "resistant target-pest populations",
            "resistance-management plan",
            "refuge arrangements",
            "post-release monitoring",
            "specific crop, trait, exposure and environment"
        ).forEach { term -> assertTrue("Missing applied biosafety element: $term", example.contains(term)) }
    }

    @Test
    fun selectiveBreedingExampleTeachesGenerationalSelectionAndEnvironmentalEvaluation() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val example = objectives[5].points[0].example.lowercase()

        listOf(
            "drought tolerance",
            "high yield",
            "controlled conditions",
            "f1",
            "f2 generation",
            "repeats selection",
            "replicated trials",
            "more than one location or season",
            "alleles segregate"
        ).forEach { term -> assertTrue("Missing applied breeding step: $term", example.contains(term)) }
    }

    @Test
    fun meiosisAndIndependentAssortmentChecksAssessTheCorrectTeachingPoints() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val chromosomeTransmission = objectives[1]
        val inheritedVariation = objectives[2]
        val checks = (chromosomeTransmission.checks + inheritedVariation.checks).associateBy { it.id }

        assertEquals(0, checks.getValue("bio-heredity-33").pointIndex)
        assertEquals(1, checks.getValue("bio-heredity-03").pointIndex)
        assertEquals(1, checks.getValue("bio-heredity-34").pointIndex)
        assertEquals(0, checks.getValue("bio-heredity-35").pointIndex)
        assertEquals(0, checks.getValue("bio-heredity-36").pointIndex)
        assertTrue(checks.getValue("bio-heredity-33").question.contains("homologous chromosomes", ignoreCase = true))
        assertTrue(checks.getValue("bio-heredity-34").question.contains("reduces the chromosome number"))
        assertTrue(checks.getValue("bio-heredity-35").question.contains("independent assortment"))
        assertTrue(checks.getValue("bio-heredity-36").question.contains("genes are close together"))
    }

    @Test
    fun sickleCellTeachingDistinguishesTheSimplePunnettModelFromClinicalDiseaseGenotypes() {
        val objectives = JambBiologyDeepContent.forTopic("bio-heredity")
        val teaching = objectives.flatMap { it.points }.joinToString(" ") { it.teaching }.lowercase()
        val example = objectives.flatMap { it.points }.joinToString(" ") { it.example }.lowercase()
        assertTrue(teaching.contains("hbss"))
        assertTrue(teaching.contains("hbsc"))
        assertTrue(teaching.contains("hbS/β-thalassaemia".lowercase()))
        assertTrue(teaching.contains("introductory hba/hbs model"))
        assertTrue(example.contains("25% probability"))
    }

    @Test
    fun heredityRouteDoesNotLeakIntoUnrelatedTopics() {
        assertTrue(JambBiologyHeredityContent.forTopic("bio-variation").isEmpty())
        assertTrue(JambBiologyHeredityContent.forTopic("chem-organic").isEmpty())
        assertEquals(10, JambBiologyHeredityContent.forTopic("bio-heredity").size)
    }

    @Test
    fun allHeredityConceptChecksHaveUniqueIds() {
        val checks = JambBiologyHeredityContent.forTopic("bio-heredity").flatMap { it.checks }
        assertEquals(checks.size, checks.map { it.id }.toSet().size)
    }
}
