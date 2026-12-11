package com.kaycee.meritprep

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiologyTheoryBankTest {
    @Test
    fun mitosisAndMeiosisTheoryTaskHasEightDistinctMarkingPoints() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-growth-16" }
        assertEquals(8, task.marks)
        assertEquals(8, task.markingPoints.size)
        assertTrue(task.title.contains("mitosis", ignoreCase = true))
        assertTrue(task.title.contains("meiosis", ignoreCase = true))
        assertTrue(task.modelAnswer.contains("crossing over", ignoreCase = true))
        assertTrue(task.modelAnswer.contains("three chromosomes", ignoreCase = true))
        assertTrue(task.modelAnswer.contains("somatic (body) cells", ignoreCase = true))
        assertTrue(task.modelAnswer.contains("germ-line cells", ignoreCase = true))
    }

    @Test
    fun coordinationTheoryTasksCoverJambAndWaecWrittenRequirements() {
        val tasks = BiologyTheoryBank.all.filter { it.topicId == "bio-coordination" }
        assertEquals(5, tasks.size)
        assertTrue(tasks.all { it.marks == it.markingPoints.size && it.modelAnswer.isNotBlank() })
        val content = tasks.joinToString(" ") { it.title + " " + it.instruction + " " + it.modelAnswer }.lowercase()
        listOf(
            "reflex arc", "dorsal root", "ventral root", "growth hormone",
            "pituitary dwarfism", "gigantism", "thyroxine", "tadpole",
            "homeostasis", "adh", "ammonia", "urea", "optic nerve",
            "organ of corti", "myopia", "hypermetropia", "presbyopia",
            "neurone slide", "mammalian skin", "non-harmful stimulus"
        ).forEach { term ->
            assertTrue("Coordination theory bank is missing: $term", content.contains(term))
        }
    }

    @Test
    fun topicFilteredTheoryPracticeReturnsOnlyTheMappedSupportTask() {
        val tasks = BiologyTheoryBank.forTopic("bio-support")
        assertEquals(listOf("theory-support-22"), tasks.map { it.id })
        assertTrue(BiologyTheoryBank.forTopic("unknown-topic").isEmpty())
    }

    @Test
    fun supportAndMovementTheoryTaskCoversPlantAndAnimalSupportMaterials() {
        val task = BiologyTheoryBank.all.single { it.topicId == "bio-support" }
        assertEquals(10, task.marks)
        assertEquals(10, task.markingPoints.size)
        val content = (task.title + " " + task.instruction + " " + task.modelAnswer).lowercase()
        listOf(
            "collenchyma", "sclerenchyma", "turgid parenchyma", "xylem",
            "chitin", "moulting", "cartilage", "bone", "calcium-phosphate",
            "muscle attachment", "levers",
            "vertebral column", "pectoral girdle", "pelvic girdle", "humerus", "femur", "respiratory movement"
        ).forEach { term ->
            assertTrue("Support and movement theory task is missing: $term", content.contains(term))
        }
    }

    @Test
    fun reproductionTheoryTaskMatchesWaecDefinitionComparisonAndFlowerStructureRequirements() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-reproduction-24" }
        assertEquals(20, task.marks)
        assertEquals(20, task.markingPoints.size)
        val content = (task.instruction + " " + task.markingPoints.joinToString(" ") + " " + task.modelAnswer).lowercase()
        listOf(
            "define reproduction", "six differences", "three advantages", "gynoecium",
            "stigma", "style", "ovary", "ovule", "micropyle", "double fertilisation",
            "water", "oxygen", "suitable temperature", "natural selection"
        ).forEach { term ->
            assertTrue("Reproduction theory task is missing: $term", content.contains(term))
        }
        assertTrue(task.markingPoints.all { it.isNotBlank() })
    }

    @Test
    fun toadAndBirdEggComparisonAddressesWaec2023ChiefExaminerGap() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-reproduction-25" }
        assertEquals(8, task.marks)
        assertEquals(8, task.markingPoints.size)
        val content = (task.instruction + " " + task.markingPoints.joinToString(" ") + " " + task.modelAnswer).lowercase()
        listOf(
            "jelly", "calcareous shell", "external", "internal", "tadpole",
            "yolk", "albumen", "chalazae", "air space"
        ).forEach { term ->
            assertTrue("Toad and bird egg comparison is missing: $term", content.contains(term))
        }
        assertTrue(task.modelAnswer.contains("patterns; amphibian reproductive strategies vary"))
    }

    @Test
    fun classificationTheoryTaskCoversTaxonomyAndScientificNaming() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-classification-09" }
        assertEquals(8, task.marks)
        assertEquals(8, task.markingPoints.size)
        val content = (task.instruction + " " + task.markingPoints.joinToString(" ") + " " + task.modelAnswer).lowercase()
        listOf("kingdom", "phylum", "class", "order", "family", "genus", "species", "binomial nomenclature", "italicised", "dichotomous key").forEach { term ->
            assertTrue("Classification theory task is missing: $term", content.contains(term))
        }
    }

    @Test
    fun dihybridCrossAndChromosomeNumberTaskAddressesWaec2023ExaminerGaps() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-genetics-26" }
        assertEquals(16, task.marks)
        assertEquals(16, task.markingPoints.size)
        assertTrue(task.markingPoints[0].contains("BBtt × bbTT"))
        assertTrue(task.instruction.contains("(BBtt)"))
        assertTrue(task.instruction.contains("(bbTT)"))
        assertTrue(task.markingPoints[1].contains("Bt gametes"))
        assertTrue(task.markingPoints[1].contains("bT gametes"))
        assertTrue(task.markingPoints[3].contains("BbTt"))
        assertTrue(task.markingPoints[4].contains("9:3:3:1 ratio does not apply"))
        assertTrue(task.markingPoints[5].contains("0 of 16"))
        assertTrue(task.markingPoints[6].contains("0 of 16"))
        assertTrue(task.markingPoints[7].contains("16 of 16"))
        assertTrue(task.markingPoints[8].contains("0 of 16"))
        assertTrue(task.markingPoints[9].contains("pollen grain is haploid (n = 10)"))
        assertTrue(task.markingPoints[10].contains("guard cell is diploid (2n = 20)"))
        assertTrue(task.markingPoints[11].contains("egg cell inside the embryo sac") && task.markingPoints[11].contains("n = 10"))
        assertTrue(task.markingPoints[12].contains("root cell is diploid (2n = 20)"))
        assertTrue(task.markingPoints[11].contains("ovule itself is a structure"))
        assertTrue(task.modelAnswer.contains("integuments and nucellus"))
    }

    @Test
    fun theoryTasksHaveUniqueIdsAndValidMarkingGuides() {
        val tasks = BiologyTheoryBank.all
        assertEquals(36, tasks.size)
        assertEquals(tasks.size, tasks.map { it.id }.toSet().size)
        tasks.forEach { task ->
            assertTrue(task.title.isNotBlank())
            assertTrue(task.instruction.isNotBlank())
            assertTrue(task.marks > 0)
            assertEquals(task.marks, task.markingPoints.size)
            assertTrue(task.modelAnswer.isNotBlank())
            assertFalse(task.topicId.isBlank())
            assertTrue(BiologyCurriculum.units.any { it.lessonId == task.topicId })
        }
    }
    @Test
    fun reproductionWaecTheoryTasksAreAvailableThroughTheLessonQuizRoute() {
        val tasks = BiologyTheoryBank.forTopic("bio-reproduction")

        assertEquals(14, tasks.size)
        assertTrue(hasBiologyTheoryPractice("bio-reproduction"))
        assertTrue(hasBiologyTheoryPractice("bio-support"))
        assertFalse(hasBiologyTheoryPractice("bio-growth"))
        assertFalse(hasBiologyTheoryPractice("bio-heredity"))
        assertFalse(hasBiologyTheoryPractice("bio-coordination"))
        assertFalse(hasBiologyTheoryPractice("bio-interactions"))
        assertFalse(hasBiologyTheoryPractice("bio-evolution-evidence"))
        assertFalse(hasBiologyTheoryPractice("bio-biomes"))
        assertFalse(hasBiologyTheoryPractice("unknown-topic"))
        assertTrue(tasks.all { it.marks > 0 && it.markingPoints.isNotEmpty() })
    }

    @Test
    fun reproductionTheoryBankIncludesParameciumAndSpirogyraConjugation() {
        val task = BiologyTheoryBank.all.single { it.id == "theory-reproduction-26" }

        assertEquals("bio-reproduction", task.topicId)
        assertEquals(10, task.marks)
        assertEquals(task.marks, task.markingPoints.size)
        val content = (task.title + " " + task.instruction + " " +
            task.markingPoints.joinToString(" ") + " " + task.modelAnswer).lowercase()
        listOf(
            "paramecium", "spirogyra", "micronucleus", "pronuclei",
            "conjugation tube", "protoplast", "zygospore", "meiosis",
            "does not immediately increase"
        ).forEach { term -> assertTrue("Missing conjugation evidence: $term", content.contains(term)) }
    }

    @Test
    fun reproductionTheoryBankCoversMammalianAnatomyPollinationGerminationAndWaecNigeriaContent() {
        val tasks = BiologyTheoryBank.all.filter { it.topicId == "bio-reproduction" }
        assertEquals(14, tasks.size)
        val insectTask = tasks.single { it.id == "theory-reproduction-17" }
        assertEquals(10, insectTask.marks)
        assertTrue(insectTask.modelAnswer.contains("ootheca"))
        assertTrue(insectTask.modelAnswer.contains("no pupal stage"))
        assertTrue(tasks.all { it.marks == it.markingPoints.size && it.modelAnswer.isNotBlank() })
        val content = tasks.joinToString(" ") { it.title + " " + it.instruction + " " + it.markingPoints.joinToString(" ") + " " + it.modelAnswer }.lowercase()
        listOf(
            "seminiferous tubules", "epididymis", "ampulla", "acrosome", "flagellum",
            "emasculation", "receptive", "double fertilisation", "triploid",
            "imbibition", "radicle", "plumule", "epigeal", "hypogeal",
            "territoriality", "seasonal migration", "housefly", "maggot", "pupa", "butterfly", "cockroach", "ootheca", "nymph",
            "yolk", "placenta", "tadpole", "leathery-shelled", "monotremes",
            "hesperidium", "caryopsis", "aggregate", "multiple fruit",
            "feathery stigmas", "axile", "marginal", "parietal",
            "spermatogenesis", "oogenesis", "lh surge", "corpus luteum", "menstruation",
            "morula", "blastocyst", "endometrium", "oxytocin", "positive-feedback", "prostaglandins", "cervical mucus", "abstinence", "withdrawal", "vasectomy", "tubal ligation", "diaphragm", "spermicides", "safe-period", "secondary sexual characteristics", "antenatal care", "oxytocin", "prolactin", "cervical dilation", "afterbirth"
        ).forEach { term ->
            assertTrue("Reproduction theory bank is missing: $term", content.contains(term))
        }
    }

    @Test
    fun humanOogenesisDistinguishesOvulatedSecondaryOocyteFromOvum() {
        val gametogenesis = BiologyTheoryBank.all.single { it.id == "theory-reproduction-21" }
        val mammalian = BiologyTheoryBank.all.single { it.id == "theory-reproduction-14" }
        val oogenesisGuide = (gametogenesis.markingPoints.joinToString(" ") + " " + gametogenesis.modelAnswer).lowercase()
        val mammalianGuide = mammalian.markingPoints.joinToString(" ").lowercase()

        assertTrue(oogenesisGuide.contains("primary oocyte"))
        assertTrue(oogenesisGuide.contains("meiosis i"))
        assertTrue(oogenesisGuide.contains("secondary oocyte"))
        assertTrue(oogenesisGuide.contains("metaphase ii"))
        assertTrue(oogenesisGuide.contains("sperm entry"))
        assertTrue(oogenesisGuide.contains("second polar body"))
        assertTrue(mammalianGuide.contains("ovulated cell in humans is normally a secondary oocyte"))
        assertTrue(mammalian.modelAnswer.contains("developing oocytes"))
        assertTrue(mammalian.modelAnswer.contains("secondary oocyte is released"))
        assertFalse(mammalian.modelAnswer.contains("ovaries produce ova"))
        assertFalse(gametogenesis.markingPoints[1].contains("meiosis produces a large ovum/ootid"))
    }

}
