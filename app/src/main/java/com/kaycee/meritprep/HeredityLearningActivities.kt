package com.kaycee.meritprep

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal enum class HeredityTraitCategory(val label: String) {
    INHERITED("Mainly inherited"),
    ACQUIRED("Acquired during life"),
    MULTIFACTORIAL("Inherited and environmental")
}

internal data class HeredityTraitCase(
    val id: String,
    val title: String,
    val description: String,
    val correctCategory: HeredityTraitCategory,
    val explanation: String
)

internal val heredityTraitCases = listOf(
    HeredityTraitCase("trait-abo", "ABO blood group", "A person's ABO phenotype is determined by inherited alleles at the ABO gene locus.", HeredityTraitCategory.INHERITED, "ABO blood group is inherited through alleles passed in the gametes; ordinary experience does not change the inherited ABO genotype."),
    HeredityTraitCase("trait-scar", "Scar after an injury", "A person develops a scar after cutting their skin.", HeredityTraitCategory.ACQUIRED, "The scar forms after tissue injury. It is not ordinarily encoded in the DNA of reproductive cells and is not passed to offspring."),
    HeredityTraitCase("trait-height", "Adult height", "Two siblings have different adult heights after growing up with different nutrition and health conditions.", HeredityTraitCategory.MULTIFACTORIAL, "Height is influenced by many inherited genetic variants and environmental conditions such as nutrition, health and living conditions."),
    HeredityTraitCase("trait-language", "Learned language", "A child learns to speak a language used by family and community.", HeredityTraitCategory.ACQUIRED, "Language is learned through experience and social interaction; the specific language spoken is not transmitted as a gene."),
    HeredityTraitCase("trait-pea", "Pea seed shape", "In a simplified Mendelian pea cross, offspring inherit alleles that influence round or wrinkled seed shape.", HeredityTraitCategory.INHERITED, "In this classic teaching example, seed shape is determined by inherited alleles at a gene locus."),
    HeredityTraitCase("trait-muscle", "Muscle size after training", "A person increases muscle size through repeated resistance training.", HeredityTraitCategory.ACQUIRED, "Training changes muscle tissue through use and adaptation; the acquired increase is not itself passed to offspring through gametes.")
)

internal fun evaluateHeredityTraitClassification(
    answers: Map<String, HeredityTraitCategory>
): Int? {
    if (heredityTraitCases.any { it.id !in answers }) return null
    return heredityTraitCases.count { answers[it.id] == it.correctCategory }
}

internal data class BreedingSampleSummary(
    val observed:Int,
    val total:Int,
    val percentage:Double,
    val expectedPercentage:Double? = null
) {
    val differencePercentagePoints:Double? get() = expectedPercentage?.let { percentage - it }
}

internal data class BreedingOffspringRecord(
    val replicate:String,
    val targetTraitPresent:Boolean,
    val environment:String
)

internal data class BreedingReplicateSummary(
    val replicate:String,
    val targetTraitCount:Int,
    val totalOffspring:Int,
    val targetTraitPercentage:Double,
    val environmentConditions:List<String>
)

internal data class BreedingEnvironmentSummary(
    val environment:String,
    val targetTraitCount:Int,
    val totalOffspring:Int,
    val targetTraitPercentage:Double
)

internal data class BreedingRawDataSummary(
    val sample:BreedingSampleSummary,
    val replicateSummaries:List<BreedingReplicateSummary>,
    val environmentSummaries:List<BreedingEnvironmentSummary>
)

internal fun summariseBreedingSample(
    observed:Int,
    total:Int,
    expectedPercentage:Double? = null
):BreedingSampleSummary? {
    if(total<=0 || observed<0 || observed>total ||
        expectedPercentage?.let { !it.isFinite() || it !in 0.0..100.0 } == true
    ) return null
    return BreedingSampleSummary(observed,total,observed.toDouble()/total*100.0,expectedPercentage)
}

/** Summarises individual offspring records while retaining replicate and environment evidence. */
internal fun summariseBreedingRawData(
    records:List<BreedingOffspringRecord>,
    expectedPercentage:Double? = null
):BreedingRawDataSummary? {
    if(records.isEmpty() ||
        records.any { it.replicate.isBlank() || it.environment.isBlank() }
    ) return null
    val total=records.size
    val targetCount=records.count { it.targetTraitPresent }
    val sample=summariseBreedingSample(targetCount,total,expectedPercentage) ?: return null
    val replicates=records.groupBy { it.replicate.trim() }.map { (label,rows) ->
        val target=rows.count { it.targetTraitPresent }
        BreedingReplicateSummary(
            replicate=label,
            targetTraitCount=target,
            totalOffspring=rows.size,
            targetTraitPercentage=target.toDouble()/rows.size*100.0,
            environmentConditions=rows.map { it.environment.trim() }.distinct()
        )
    }
    val environments=records.groupBy { it.environment.trim() }.map { (label,rows) ->
        val target=rows.count { it.targetTraitPresent }
        BreedingEnvironmentSummary(
            environment=label,
            targetTraitCount=target,
            totalOffspring=rows.size,
            targetTraitPercentage=target.toDouble()/rows.size*100.0
        )
    }
    return BreedingRawDataSummary(sample,replicates,environments)
}

internal val heredityBreedingProjectRubric = listOf(
    "Research question, defined heritable target and hypothesis" to 2,
    "Parent-line selection and genetic rationale" to 3,
    "Correct inheritance model/cross and stated assumptions" to 4,
    "Expected genotype and phenotype probabilities" to 4,
    "Sampling plan, raw offspring data and sample size" to 3,
    "Calculations comparing observed and expected proportions" to 4,
    "Evaluation of breeding method, diversity and inbreeding risks" to 4,
    "Environmental influences, ethics, limitations and conclusion" to 2
)

internal data class DihybridCrossResult(val gametes:List<String>,val offspringGrid:List<List<String>>,val phenotypeCounts:Map<String,Int>)

internal fun evaluateDihybridHeterozygoteCross():DihybridCrossResult {
    val gametes=listOf("AB","Ab","aB","ab")
    fun pair(first:Char,second:Char)=if(first.isUpperCase()) "${first}${second}" else "${second}${first}"
    val grid=gametes.map { first -> gametes.map { second -> pair(first[0],second[0])+pair(first[1],second[1]) } }
    val counts=linkedMapOf("Both dominant" to 0,"A dominant, b recessive" to 0,"a recessive, B dominant" to 0,"Both recessive" to 0)
    grid.flatten().forEach { genotype ->
        val hasA=genotype.take(2).any { it=='A' }
        val hasB=genotype.drop(2).any { it=='B' }
        val phenotype=when { hasA && hasB -> "Both dominant"; hasA -> "A dominant, b recessive"; hasB -> "a recessive, B dominant"; else -> "Both recessive" }
        counts[phenotype]=(counts[phenotype] ?: 0)+1
    }
    return DihybridCrossResult(gametes,grid,counts)
}

internal data class MaizeCobCountRecord(val cobLabel:String,val dominantCount:String,val recessiveCount:String)
internal data class MaizeCobReplicateSummary(val cobLabel:String,val dominantCount:Int,val recessiveCount:Int,val total:Int,val dominantPercentage:Double,val observedRatio:String)
internal data class MaizeCobInvestigationSummary(val pooled:MendelianPhenotypeSampleSummary,val replicates:List<MaizeCobReplicateSummary>,val meanReplicateDominantPercentage:Double)

internal fun summariseMaizeCobRecords(records:List<MaizeCobCountRecord>):MaizeCobInvestigationSummary? {
    if(records.isEmpty() || records.any { it.cobLabel.isBlank() }) return null
    val parsed=records.map { record ->
        val dominant=record.dominantCount.toIntOrNull() ?: return null
        val recessive=record.recessiveCount.toIntOrNull() ?: return null
        val summary=summariseMendelianPhenotypeSample(dominant,recessive) ?: return null
        Triple(record.cobLabel.trim(),dominant to recessive,summary)
    }
    val pooledDominant=parsed.sumOf { it.second.first }
    val pooledRecessive=parsed.sumOf { it.second.second }
    val pooled=summariseMendelianPhenotypeSample(pooledDominant,pooledRecessive) ?: return null
    val replicates=parsed.map { (label,counts,summary) ->
        MaizeCobReplicateSummary(label,counts.first,counts.second,summary.total,summary.dominantPercentage,summary.observedRatio)
    }
    return MaizeCobInvestigationSummary(pooled,replicates,replicates.map { it.dominantPercentage }.average())
}

internal data class MendelianPhenotypeSampleSummary(val dominantCount:Int,val recessiveCount:Int,val total:Int,val observedRatio:String,val dominantPercentage:Double,val recessivePercentage:Double,val expectedDominantAtThreeToOne:Double,val expectedRecessiveAtThreeToOne:Double)

internal fun summariseMendelianPhenotypeSample(dominantCount:Int,recessiveCount:Int):MendelianPhenotypeSampleSummary? {
    if(dominantCount<0 || recessiveCount<0 || dominantCount+recessiveCount<=0) return null
    val total=dominantCount+recessiveCount
    fun gcd(a:Int,b:Int):Int = if(b==0) a else gcd(b,a%b)
    val divisor=when { dominantCount==0 -> recessiveCount; recessiveCount==0 -> dominantCount; else -> gcd(dominantCount,recessiveCount) }
    return MendelianPhenotypeSampleSummary(dominantCount,recessiveCount,total,"${dominantCount/divisor}:${recessiveCount/divisor}",dominantCount.toDouble()/total*100.0,recessiveCount.toDouble()/total*100.0,total*0.75,total*0.25)
}
internal data class RootTipMitoticIndex(
    val interphase:Int,
    val prophase:Int,
    val metaphase:Int,
    val anaphase:Int,
    val telophase:Int
) {
    val totalCells:Int get() = interphase + prophase + metaphase + anaphase + telophase
    val dividingCells:Int get() = prophase + metaphase + anaphase + telophase
    val mitoticIndexPercentage:Double get() = dividingCells.toDouble() / totalCells * 100.0
}

/** Returns a mitotic-index summary from non-negative stage counts; blank or zero-total data is rejected. */
internal fun summariseRootTipMitoticIndex(
    interphase:String,
    prophase:String,
    metaphase:String,
    anaphase:String,
    telophase:String
):RootTipMitoticIndex? {
    val values=listOf(interphase,prophase,metaphase,anaphase,telophase).map { it.trim().toIntOrNull() ?: return null }
    if(values.any { it < 0 } || values.sum() <= 0) return null
    return RootTipMitoticIndex(values[0],values[1],values[2],values[3],values[4])
}

internal fun complementaryDnaStrand(sequence:String):String? {
    val bases=sequence.filterNot { it.isWhitespace() }.uppercase()
    if(bases.isEmpty() || bases.any { it !in "ATGC" }) return null
    return bases.map { base -> when(base) { 'A' -> 'T'; 'T' -> 'A'; 'G' -> 'C'; else -> 'G' } }.joinToString("")
}

internal enum class RecombinantMedicalProduct(val label:String) {
    INSULIN("Insulin"),
    INTERFERON("Interferon"),
    ENZYME("Therapeutic enzyme")
}

internal data class RecombinantProductLearningProfile(
    val productRole:String,
    val application:String,
    val hostConsideration:String,
    val qualityChecks:String
)

internal fun recombinantProductLearningProfile(product:RecombinantMedicalProduct):RecombinantProductLearningProfile = when(product) {
    RecombinantMedicalProduct.INSULIN -> RecombinantProductLearningProfile(
        productRole="A protein hormone that helps regulate blood glucose.",
        application="Purified recombinant human insulin is used as a medicine for people who need insulin treatment.",
        hostConsideration="A suitable bacterial or yeast expression system can produce insulin or its precursor. The construct and process must support correct expression and processing.",
        qualityChecks="Confirm identity, biological potency, purity, sterility and other required batch-quality attributes."
    )
    RecombinantMedicalProduct.INTERFERON -> RecombinantProductLearningProfile(
        productRole="A group of cell-signalling proteins involved in immune responses.",
        application="Selected recombinant interferons have medical uses; the particular interferon and indication determine the product requirements.",
        hostConsideration="Choose an expression host and process appropriate to the specific interferon. Do not assume that a host suitable for one protein is suitable for every interferon.",
        qualityChecks="Confirm identity, biological activity, purity and safety, using tests appropriate to the specific interferon."
    )
    RecombinantMedicalProduct.ENZYME -> RecombinantProductLearningProfile(
        productRole="A protein catalyst that speeds a specific biochemical reaction.",
        application="Some therapeutic enzymes replace or supplement deficient enzyme activity; other recombinant enzymes are used as diagnostic reagents.",
        hostConsideration="The host and processing method must produce a correctly folded, active enzyme and any protein features needed for its intended use.",
        qualityChecks="Confirm identity, enzyme activity, purity and safety; diagnostic reagents also require performance checks for their intended assay."
    )
}

// This is a teaching sequence; host choice and quality checks remain specific to each protein.
internal fun recombinantProductionStages(product:RecombinantMedicalProduct):List<Pair<String,String>> {
    val profile=recombinantProductLearningProfile(product)
    return listOf(
        "Identify the gene" to "Identify or prepare the DNA sequence that encodes the required protein. The sequence must correspond to the intended product.",
        "Build the expression construct" to "Join the gene to a suitable vector with regulatory sequences that the selected host can recognise.",
        "Introduce and select the host" to "Transfer the construct into suitable host cells, then identify cells carrying the intended construct and confirm expression.",
        "Culture and recover" to "Grow the selected cells under controlled conditions. Recover the protein from the cells or culture medium, as appropriate.",
        "Process, purify and test" to "Process the protein into the required form and remove host-cell material and impurities. " + profile.qualityChecks
    )
}

@Composable
private fun InbreedingOutbreedingLabPanel() {
    val genotypes=MendelianGenotype.values()
    var first by remember { mutableIntStateOf(1) }
    var second by remember { mutableIntStateOf(1) }
    val result=remember(first,second) {
        MendelianInheritanceSimulation.evaluate(genotypes[first],genotypes[second])
    }
    Text("Inbreeding and outbreeding: investigate a specified genetic cross",fontWeight=FontWeight.Bold)
    Text("Choose the known genotype of each parent. This single-gene model assumes complete dominance, equal gamete probabilities and no mutation or selection.")
    Text("Parent 1 genotype")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value ->
            FilterChip(selected=first==index,onClick={first=index},label={Text(value.notation)})
        }
    }
    Text("Parent 2 genotype")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value ->
            FilterChip(selected=second==index,onClick={second=index},label={Text(value.notation)})
        }
    }
    Text("Cross: ${result.parentOne} × ${result.parentTwo}",fontWeight=FontWeight.SemiBold)
    Text("Possible gamete combinations: " + result.fourPossibleCombinations.joinToString("  |  "))
    Text("Expected offspring genotypes",fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { outcome ->
        Text("${outcome.genotype}: ${outcome.countOutOfFour}/4 (${outcome.percentage}%)")
    }
    Text("Expected recessive-homozygote proportion: ${result.recessivePhenotypePercentage}%")
    Text(result.explanation)
    Text("How this relates to breeding strategy: repeated mating among close relatives can make it more likely that both parents carry the same allele inherited from a shared ancestor. If both are known carriers (Aa × Aa), this model gives 25% aa offspring. A less-related mating with a partner known to be AA (Aa × AA) gives no aa offspring in this cross. The second result follows from the stated AA genotype, not from unrelatedness by itself.")
    Text("Interpretation: inbreeding tends to increase homozygosity and can expose harmful recessive alleles already present. Outbreeding often increases heterozygosity, but cannot guarantee that a harmful allele is absent or that hybrid vigour will occur. It may also disrupt useful locally adapted gene combinations.")
    Text("Model limits: kinship cannot be calculated from one gene or from these two crosses. Real populations contain many loci, and the genotype of an unrelated partner is not automatically AA. This is an illustrative probability investigation, not a prediction about a real family or breeding population.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}
@Composable
private fun RecombinantMedicalProductsLabPanel() {
    var selectedProduct by remember { mutableStateOf(RecombinantMedicalProduct.INSULIN) }
    var selectedStage by remember { mutableIntStateOf(0) }
    val profile=recombinantProductLearningProfile(selectedProduct)
    val stages=recombinantProductionStages(selectedProduct)
    Text("Recombinant medical-product production model",fontWeight=FontWeight.Bold)
    Text("Select a product, then move through the production stages. This is a conceptual process model, not a sterile manufacturing protocol.")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        RecombinantMedicalProduct.entries.forEach { product ->
            FilterChip(selected=selectedProduct==product,onClick={selectedProduct=product;selectedStage=0},label={Text(product.label)})
        }
    }
    Text(profile.productRole,fontWeight=FontWeight.SemiBold)
    Text("Application: " + profile.application)
    Text("Host-system consideration: " + profile.hostConsideration)
    Text("Production sequence",fontWeight=FontWeight.SemiBold)
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        stages.forEachIndexed { index,stage ->
            FilterChip(selected=selectedStage==index,onClick={selectedStage=index},label={Text("${index+1}. ${stage.first}")})
        }
    }
    Text(stages[selectedStage].second)
    Text("Stage ${selectedStage+1} of ${stages.size}",style=MaterialTheme.typography.labelSmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
    Text("Quality is product-specific: a protein must be shown to have the correct identity and activity, with purity and safety appropriate to its intended use.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
internal fun HeredityInheritanceLab() {
    var tab by remember { mutableIntStateOf(0) }
    val labels=listOf("One gene","Two genes","Sex-linked","ABO groups","DNA model","Maize data","Breeding risk","Recombinant products","Hb genotypes","Rh(D) model","GMO biosafety","Gene therapy","Meiosis & fertilisation","Trait classification")
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Heredity and inheritance laboratory",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Change parental genotypes and inspect the possible offspring. These are probability models with stated assumptions, not predictions for a particular family.")
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                labels.forEachIndexed { index,label -> FilterChip(selected=tab==index,onClick={tab=index},label={Text(label)}) }
            }
            when(tab) {
                0 -> MendelianCrossLabPanel()
                1 -> DihybridCrossLabPanel()
                2 -> XLinkedCrossLabPanel()
                3 -> ABOCrossLabPanel()
                4 -> DNAReplicationModelPanel()
                5 -> MaizeCobDataPanel()
                6 -> InbreedingOutbreedingLabPanel()
                7 -> RecombinantMedicalProductsLabPanel()
                8 -> HaemoglobinInheritanceLabPanel()
                9 -> RhDInheritanceLabPanel()
                10 -> GmoBiosafetyLabPanel()
                11 -> GeneTherapyEvidenceLabPanel()
                12 -> MeiosisFertilisationLabPanel()
                else -> HeredityTraitClassificationLabPanel()
            }
        }
    }
}

@Composable
private fun HeredityTraitClassificationLabPanel() {
    val answers = remember { mutableStateMapOf<String, HeredityTraitCategory>() }
    var submitted by remember { mutableStateOf(false) }
    Text("Inherited, acquired or influenced by both?", fontWeight = FontWeight.Bold)
    Text("Classify each example. Some characteristics are strongly inherited, some are acquired through experience, and some reflect an interaction between genes and environment.")
    heredityTraitCases.forEach { traitCase ->
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(traitCase.title, fontWeight = FontWeight.SemiBold)
            Text(traitCase.description)
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                HeredityTraitCategory.values().forEach { category ->
                    FilterChip(
                        selected = answers[traitCase.id] == category,
                        onClick = { answers[traitCase.id] = category; submitted = false },
                        label = { Text(category.label) }
                    )
                }
            }
            if (submitted) {
                val correct = answers[traitCase.id] == traitCase.correctCategory
                Text(
                    (if (correct) "Correct. " else "Review: ${traitCase.correctCategory.label}. ") + traitCase.explanation,
                    color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
    Button(onClick = { submitted = true }, enabled = answers.size == heredityTraitCases.size) {
        Text("Check classifications")
    }
    if (submitted) {
        val score = evaluateHeredityTraitClassification(answers.toMap()) ?: 0
        Text("Score: $score/${heredityTraitCases.size}", fontWeight = FontWeight.Bold)
    } else {
        Text("Complete all six classifications before checking your answers.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Text("Important distinction: a characteristic can have inherited and environmental components. Do not infer that a visible feature is wholly genetic, and do not assume an acquired change in body tissue alters the alleles passed through gametes.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

internal fun combineDihybridGametes(firstGamete: String, secondGamete: String): String? {
    val validGametes = setOf("AB", "Ab", "aB", "ab")
    if (firstGamete !in validGametes || secondGamete !in validGametes) return null
    fun pair(first: Char, second: Char): String = when {
        first.isUpperCase() -> "$first$second"
        second.isUpperCase() -> "$second$first"
        else -> "$first$second"
    }
    return pair(firstGamete[0], secondGamete[0]) + pair(firstGamete[1], secondGamete[1])
}

@Composable
private fun MeiosisFertilisationLabPanel() {
    val gametes = listOf("AB", "Ab", "aB", "ab")
    var ovum by remember { mutableStateOf("AB") }
    var sperm by remember { mutableStateOf("ab") }
    val zygote = remember(ovum, sperm) { combineDihybridGametes(ovum, sperm) }
    Text("From meiosis to fertilisation", fontWeight = FontWeight.Bold)
    Text("Starting model: AaBb × AaBb, with the two genes on different chromosome pairs (unlinked).")
    Text("1. Before meiosis, DNA replicates. Homologous chromosomes pair during prophase I.")
    Text("2. At metaphase I, each homologous pair can orient in either direction independently of the other pair.")
    Text("3. Homologues separate in meiosis I; sister chromatids separate in meiosis II. Each gamete receives one allele for each gene.")
    Text("Possible gametes from each AaBb parent under independent assortment:")
    Text(gametes.joinToString("     "), fontWeight = FontWeight.SemiBold)
    Text("Select one ovum and one sperm to model random fertilisation.")
    Text("Ovum")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        gametes.forEach { value ->
            FilterChip(selected = ovum == value, onClick = { ovum = value }, label = { Text(value) })
        }
    }
    Text("Sperm")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        gametes.forEach { value ->
            FilterChip(selected = sperm == value, onClick = { sperm = value }, label = { Text(value) })
        }
    }
    if (zygote != null) {
        Text("Fertilisation: $ovum + $sperm → $zygote", fontWeight = FontWeight.Bold)
        Text("The zygote receives one allele for each gene from each gamete. The selected pairing is one possible outcome, not a prediction of a particular conception.")
    }
    Text("Why the result varies: a different viable sperm may fertilise the ovum, so random union combines different gamete allele sets. For this unlinked two-gene model, four gamete types per parent give 16 equally likely combinations if gametes are equally likely.")
    Text("Model limits: this panel illustrates independent assortment and random fertilisation. It does not simulate chromosome movement, crossing-over positions or linked-gene recombination. Linked genes can be inherited together more often; crossing over may separate them.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun MendelianCrossLabPanel() {
    val genotypes=MendelianGenotype.values()
    var first by remember { mutableIntStateOf(1) }
    var second by remember { mutableIntStateOf(1) }
    val result=remember(first,second){MendelianInheritanceSimulation.evaluate(genotypes[first],genotypes[second])}
    Text("Complete-dominance monohybrid cross",fontWeight=FontWeight.Bold)
    Text("Choose each parent's genotype. A is dominant and a is recessive.")
    Text("Parent 1")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value -> FilterChip(selected=first==index,onClick={first=index},label={Text(value.notation)}) }
    }
    Text("Parent 2")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value -> FilterChip(selected=second==index,onClick={second=index},label={Text(value.notation)}) }
    }
    Text("Gamete combinations: "+result.fourPossibleCombinations.joinToString("  |  "),fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { Text("${it.genotype}: ${it.countOutOfFour}/4 (${it.percentage}%)") }
    Text("Dominant phenotype: ${result.dominantPhenotypePercentage}%")
    Text("Recessive phenotype: ${result.recessivePhenotypePercentage}%")
    Text(result.explanation)
    Text("Model limits: one gene, complete dominance, equal gamete probabilities and no selection or mutation. Expected ratios are not guaranteed family counts.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun DihybridCrossLabPanel() {
    val result=remember { evaluateDihybridHeterozygoteCross() }
    Text("Dihybrid cross: AaBb × AaBb",fontWeight=FontWeight.Bold)
    Text("Assume complete dominance at each gene and independent assortment. Each parent can form four gametes: AB, Ab, aB and ab.")
    Text("Punnett square (offspring genotypes)",fontWeight=FontWeight.SemiBold)
    result.offspringGrid.forEachIndexed { index,row -> Text(result.gametes[index]+" × "+row.joinToString("     "),fontWeight=FontWeight.Medium) }
    Text("Phenotype classes in the 16 equally likely combinations",fontWeight=FontWeight.SemiBold)
    result.phenotypeCounts.forEach { (phenotype,count) -> Text("$phenotype: $count/16") }
    Text("Expected phenotype ratio: 9 : 3 : 3 : 1",fontWeight=FontWeight.Bold)
    Text("Nine show both dominant traits; three show dominant A with recessive b; three show recessive a with dominant B; one shows both recessive traits.")
    Text("Linked genes may not assort independently. Incomplete dominance, epistasis, lethal alleles, differential survival or unequal gamete production can change the expected ratio. A real sample need not contain exactly 9:3:3:1.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun XLinkedCrossLabPanel() {
    val mothers=XLinkedMotherGenotype.values()
    val fathers=XLinkedFatherGenotype.values()
    var mother by remember { mutableIntStateOf(1) }
    var father by remember { mutableIntStateOf(0) }
    val result=remember(mother,father){XLinkedInheritanceSimulation.evaluate(mothers[mother],fathers[father])}
    Text("X-linked recessive inheritance",fontWeight=FontWeight.Bold)
    Text("H represents the usual allele and h the recessive allele in this teaching model.")
    Text("Mother")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        mothers.forEachIndexed { index,value -> FilterChip(selected=mother==index,onClick={mother=index},label={Text(value.notation)}) }
    }
    Text("Father")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        fathers.forEachIndexed { index,value -> FilterChip(selected=father==index,onClick={father=index},label={Text(value.notation)}) }
    }
    Text("Possible combinations: "+result.fourPossibleCombinations.joinToString("  |  "),fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { Text("${it.genotype}: ${it.phenotype} — ${it.percentage}%") }
    Text(result.explanation)
    Text("Model limit: simplified X-linked recessive inheritance. It does not represent every sex-development pattern or every condition listed as sex-associated.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun ABOCrossLabPanel() {
    val genotypes=ABOGenotype.values()
    var first by remember { mutableIntStateOf(ABOGenotype.A_HETEROZYGOUS.ordinal) }
    var second by remember { mutableIntStateOf(ABOGenotype.B_HETEROZYGOUS.ordinal) }
    val result=remember(first,second){ABOInheritanceSimulation.evaluate(genotypes[first],genotypes[second])}
    Text("ABO multiple-allele inheritance",fontWeight=FontWeight.Bold)
    Text("Select the parental genotypes. Iᴬ and Iᴮ are codominant; each is dominant over i.")
    Text("Parent 1")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value -> FilterChip(selected=first==index,onClick={first=index},label={Text(value.notation)}) }
    }
    Text("Parent 2")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index,value -> FilterChip(selected=second==index,onClick={second=index},label={Text(value.notation)}) }
    }
    Text("Possible combinations: "+result.fourPossibleCombinations.joinToString("  |  "),fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { Text("Group ${it.phenotype} (${it.genotype}): ${it.percentage}%") }
    Text(result.explanation)
    Text("Phenotype does not always reveal the exact genotype: group A may be IᴬIᴬ or Iᴬi; group B may be IᴮIᴮ or Iᴮi. Group AB is IᴬIᴮ, while group O is ii. This is why a parent’s blood-group label alone may not be enough to calculate offspring probabilities; the genotype must be known or the possible genotypes considered.")
    Text("ABO is separate from Rh(D). This model teaches inheritance only; it is not a transfusion-compatibility or clinical decision tool.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}


internal enum class GeneTherapyTarget(val label:String) {
    SOMATIC("Somatic body cells"),
    GERMLINE("Germline / reproductive lineage")
}

internal enum class GeneTherapyApproach(val label:String) {
    GENE_ADDITION("Add or replace gene function"),
    GENE_EDITING("Edit a DNA sequence"),
    GENE_SILENCING("Reduce or switch off gene expression")
}

internal val geneTherapyEvidenceDomains = listOf(
    "Target-cell identity and specificity",
    "Delivery to the intended cells",
    "Evidence of the intended gene effect",
    "Immune response and other adverse effects",
    "Unintended or off-target changes",
    "Durability and long-term follow-up",
    "Consent, oversight and ethical governance"
)

internal data class GeneTherapyEvidenceSummary(
    val inheritanceImplication:String,
    val recordedEvidence:List<String>,
    val openQuestions:List<String>
)

internal fun evaluateGeneTherapyEvidenceReview(
    target:GeneTherapyTarget,
    approach:GeneTherapyApproach,
    recordedEvidence:Set<String>
):GeneTherapyEvidenceSummary {
    val inheritance = when(target) {
        GeneTherapyTarget.SOMATIC ->
            "Somatic intervention is intended to affect the treated person's non-reproductive cells; the change is not intended to be passed to descendants."
        GeneTherapyTarget.GERMLINE ->
            "Germline intervention may affect reproductive cells or an early embryo and could be inherited by descendants. Intergenerational safety, consent and governance concerns therefore require particular scrutiny."
    }
    val recorded = geneTherapyEvidenceDomains.filter { it in recordedEvidence }
    val missing = geneTherapyEvidenceDomains.filterNot { it in recordedEvidence }
    val approachNote = when(approach) {
        GeneTherapyApproach.GENE_ADDITION -> "The proposed approach adds a functional gene copy or gene product; delivery, expression and duration still require evidence."
        GeneTherapyApproach.GENE_EDITING -> "The proposed approach changes a DNA sequence; target specificity and unintended edits require evidence."
        GeneTherapyApproach.GENE_SILENCING -> "The proposed approach reduces gene expression; degree, tissue specificity and duration require evidence."
    }
    return GeneTherapyEvidenceSummary(
        inheritanceImplication = "${inheritance} ${approachNote}",
        recordedEvidence = recorded,
        openQuestions = missing
    )
}

@Composable
internal fun GeneTherapyEvidenceLabPanel() {
    var target by remember { mutableStateOf(GeneTherapyTarget.SOMATIC) }
    var approach by remember { mutableStateOf(GeneTherapyApproach.GENE_ADDITION) }
    val recorded = remember { mutableStateListOf<String>() }
    val review = remember(target,approach,recorded.toList()) {
        evaluateGeneTherapyEvidenceReview(target,approach,recorded.toSet())
    }
    Text("Gene-therapy evidence review simulation",fontWeight=FontWeight.Bold)
    Text("Scenario: review a hypothetical gene-therapy proposal. Select the intended cell target and broad approach, then record which evidence domains have actually been assessed. This is an evidence-literacy exercise, not a treatment design or clinical recommendation.")
    Text("Intended target",fontWeight=FontWeight.SemiBold)
    GeneTherapyTarget.values().forEach { option ->
        FilterChip(selected=target==option,onClick={target=option},label={Text(option.label)})
    }
    Text("Broad approach",fontWeight=FontWeight.SemiBold)
    GeneTherapyApproach.values().forEach { option ->
        FilterChip(selected=approach==option,onClick={approach=option},label={Text(option.label)})
    }
    Text("Evidence checklist",fontWeight=FontWeight.SemiBold)
    geneTherapyEvidenceDomains.forEach { domain ->
        val selected=domain in recorded
        FilterChip(
            selected=selected,
            onClick={if(selected) recorded.remove(domain) else recorded.add(domain)},
            label={Text((if(selected) "Recorded: " else "Not yet recorded: ")+domain)}
        )
    }
    Text("Interpretation",fontWeight=FontWeight.SemiBold)
    Text(review.inheritanceImplication)
    Text("Evidence still required",fontWeight=FontWeight.SemiBold)
    if(review.openQuestions.isEmpty()) {
        Text("Every checklist domain has been marked as reviewed. A completed checklist does not prove that an intervention is safe, effective or appropriate; the quality of the underlying evidence still matters.")
    } else {
        review.openQuestions.forEach { Text("• $it") }
    }
    Text("Evidence recorded: " + review.recordedEvidence.size.toString() + " of " + geneTherapyEvidenceDomains.size)
    Text("Scope: the simulation does not rank treatments, calculate clinical risk, or provide instructions for gene editing. Somatic and germline interventions have different inheritance implications; real clinical and ethical decisions require qualified scientific, medical and regulatory review.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun GmoBiosafetyLabPanel() {
    var trait by remember { mutableStateOf(GmoTrait.INSECT_RESISTANCE) }
    var route by remember { mutableStateOf(GmoGeneFlowRoute.NOT_ASSESSED) }
    var environment by remember { mutableStateOf(false) }
    var geneFlowEvidence by remember { mutableStateOf(false) }
    var nonTarget by remember { mutableStateOf(false) }
    var foodFeed by remember { mutableStateOf(false) }
    var resistance by remember { mutableStateOf(false) }
    var monitoring by remember { mutableStateOf(false) }
    val review = remember(trait,route,environment,geneFlowEvidence,nonTarget,foodFeed,resistance,monitoring) {
        GmoBiosafetyAssessment.evaluate(GmoBiosafetyReviewInput(
            trait=trait,geneFlowRoute=route,
            receivingEnvironmentCharacterised=environment,
            geneFlowEvidenceDocumented=geneFlowEvidence,
            nonTargetEffectsAssessed=nonTarget,
            foodFeedSafetyAssessed=foodFeed,
            resistanceManagementPlan=resistance,
            postReleaseMonitoringPlan=monitoring
        ))
    }
    Text("Case-based GMO biosafety evidence review",fontWeight=FontWeight.Bold)
    Text("Scenario: a proposed genetically modified crop is being considered for cultivation. Select the trait and record what evidence has been reviewed. This checklist identifies questions requiring evidence; it does not calculate a numerical risk score or decide whether a crop is safe.")
    Text("Proposed trait")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        GmoTrait.values().forEach { option ->
            FilterChip(selected=trait==option,onClick={trait=option},label={Text(option.label)})
        }
    }
    Text("Potential gene-flow route in the receiving environment")
    Column(verticalArrangement=Arrangement.spacedBy(4.dp)) {
        GmoGeneFlowRoute.values().forEach { option ->
            FilterChip(selected=route==option,onClick={route=option},label={Text(option.label)})
        }
    }
    Text("Evidence checklist",fontWeight=FontWeight.SemiBold)
    listOf(
        "Receiving environment characterised" to environment,
        "Gene-flow pathway evidence documented" to geneFlowEvidence,
        "Non-target effects assessed" to nonTarget,
        "Food/feed safety evidence assessed where relevant" to foodFeed,
        "Trait-specific resistance-management plan assessed" to resistance,
        "Post-release monitoring and response plan assessed" to monitoring
    ).forEachIndexed { index,item ->
        val selected=item.second
        FilterChip(selected=selected,onClick={
            when(index) {
                0 -> environment=!environment
                1 -> geneFlowEvidence=!geneFlowEvidence
                2 -> nonTarget=!nonTarget
                3 -> foodFeed=!foodFeed
                4 -> resistance=!resistance
                5 -> monitoring=!monitoring
            }
        },label={Text((if(selected) "Recorded: " else "Not yet recorded: ")+item.first)})
    }
    Text("Evidence still required",fontWeight=FontWeight.SemiBold)
    if(review.openQuestions.isEmpty()) {
        Text("All checklist fields have been recorded. This does not establish safety or replace independent scientific and regulatory assessment.")
    } else review.openQuestions.forEach { Text("• $it") }
    Text("Evidence recorded",fontWeight=FontWeight.SemiBold)
    if(review.recordedEvidence.isEmpty()) Text("No checklist evidence has been recorded yet.")
    else review.recordedEvidence.forEach { Text("• $it") }
    Text("Interpretation: assess the specific crop, inserted trait, exposure route and receiving environment. Consider potential effects on non-target organisms, food/feed safety where relevant, selection for resistant pests or weeds, and monitoring. An unresolved issue does not prove harm; a completed checklist does not prove safety.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun RhDInheritanceLabPanel() {
    val genotypes = RhDGenotype.values()
    var first by remember { mutableIntStateOf(RhDGenotype.HETEROZYGOUS.ordinal) }
    var second by remember { mutableIntStateOf(RhDGenotype.NEGATIVE.ordinal) }
    val result = remember(first, second) {
        RhDInheritanceSimulation.evaluate(genotypes[first], genotypes[second])
    }
    Text("Rh(D) antigen inheritance model",fontWeight=FontWeight.Bold)
    Text("For this introductory model, D is treated as dominant: DD and Dd are Rh(D)-positive; dd is Rh(D)-negative. Choose the assumed genotype of each parent.")
    Text("Parent 1 genotype")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index, genotype ->
            FilterChip(selected=first==index,onClick={first=index},label={Text(genotype.notation)})
        }
    }
    Text("Parent 2 genotype")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index, genotype ->
            FilterChip(selected=second==index,onClick={second=index},label={Text(genotype.notation)})
        }
    }
    Text("Possible offspring combinations: "+result.combinations.joinToString("  |  "),fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { outcome ->
        Text("${outcome.genotype}: ${outcome.countOutOfFour}/4 (${outcome.percentage}%) — ${outcome.phenotype}")
    }
    Text("The Rh(D) phenotype does not reveal the complete genotype: a positive person may be DD or Dd. A negative phenotype is dd in this simplified model.")
    Text("Keep inheritance separate from sensitisation: an Rh(D)-negative pregnant person may become sensitised if exposed to Rh(D)-positive fetal red cells. Anti-D antibodies can then affect a later Rh(D)-positive pregnancy. This immune process is not calculated by this Punnett-square model; real pregnancy assessment and prevention require qualified antenatal care.")
    Text("Scope: this is a single-locus teaching approximation of the D antigen, not a complete model of the Rh blood-group system, transfusion compatibility or an individual pregnancy. ABO and haemoglobin genotypes are separate systems.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun HaemoglobinInheritanceLabPanel() {
    val genotypes = HaemoglobinGenotype.values()
    var first by remember { mutableIntStateOf(HaemoglobinGenotype.AS.ordinal) }
    var second by remember { mutableIntStateOf(HaemoglobinGenotype.AS.ordinal) }
    val result = remember(first, second) {
        HaemoglobinInheritanceSimulation.evaluate(genotypes[first], genotypes[second])
    }
    Text("HbA/HbS inheritance model",fontWeight=FontWeight.Bold)
    Text("Select each parent's confirmed teaching-model genotype. Each parent contributes one beta-globin allele.")
    Text("Parent 1")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index, value ->
            FilterChip(selected=first==index,onClick={first=index},label={Text(value.notation)})
        }
    }
    Text("Parent 2")
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        genotypes.forEachIndexed { index, value ->
            FilterChip(selected=second==index,onClick={second=index},label={Text(value.notation)})
        }
    }
    Text("Possible combinations: "+result.fourPossibleCombinations.joinToString("  |  "),fontWeight=FontWeight.SemiBold)
    result.outcomes.forEach { outcome ->
        Text("${outcome.genotype}: ${outcome.countOutOfFour}/4 (${outcome.percentage}%) — ${outcome.interpretation}")
    }
    Text("For HbAS × HbAS, the expected outcomes per conception are 25% HbAA, 50% HbAS and 25% HbSS. The same probabilities apply to each conception; they do not guarantee the exact composition of a small family.")
    Text("Scope and safety: this is a simplified HbA/HbS teaching model. It does not represent HbC, beta-thalassaemia or other haemoglobin variants, and it cannot assess an individual's clinical risk. Real results require reliable laboratory testing and qualified, non-directive genetic counselling. ABO and Rh(D) blood groups are separate systems.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}

internal val gmoBiosafetyCaseStudyRubric = listOf(
    "Define the crop, introduced trait and intended use" to 2,
    "Characterise the receiving environment and exposure pathways" to 3,
    "Assess pollen/seed gene flow and document evidence" to 3,
    "Evaluate relevant non-target and food/feed questions" to 3,
    "Explain trait-specific resistance-management measures" to 3,
    "Propose monitoring, mitigation and response actions" to 3,
    "Discuss uncertainty, ethics, limitations and source quality" to 3
)

@Composable
internal fun GmoBiosafetyCaseStudyProject() {
    var crop by remember { mutableStateOf("Insect-resistant maize") }
    var trait by remember { mutableStateOf("Insect resistance") }
    var environment by remember { mutableStateOf("") }
    var geneFlow by remember { mutableStateOf("") }
    var nonTarget by remember { mutableStateOf("") }
    var resistance by remember { mutableStateOf("") }
    var monitoring by remember { mutableStateOf("") }
    var ethics by remember { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text("GMO biosafety case study",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Scenario: prepare an evidence-based review of a proposed genetically modified crop for a defined receiving environment. Use a hypothetical case or approved public evidence; do not propose an actual release or treat this worksheet as regulatory approval.")
            OutlinedTextField(value=crop,onValueChange={crop=it},modifier=Modifier.fillMaxWidth(),label={Text("Crop and proposed use")})
            OutlinedTextField(value=trait,onValueChange={trait=it},modifier=Modifier.fillMaxWidth(),label={Text("Introduced trait and intended benefit")})
            OutlinedTextField(value=environment,onValueChange={environment=it},modifier=Modifier.fillMaxWidth(),label={Text("Receiving environment, compatible relatives and exposure")},minLines=3)
            OutlinedTextField(value=geneFlow,onValueChange={geneFlow=it},modifier=Modifier.fillMaxWidth(),label={Text("Pollen/seed gene-flow pathways and supporting evidence")},minLines=3)
            OutlinedTextField(value=nonTarget,onValueChange={nonTarget=it},modifier=Modifier.fillMaxWidth(),label={Text("Non-target organisms and food/feed safety questions")},minLines=3)
            OutlinedTextField(value=resistance,onValueChange={resistance=it},modifier=Modifier.fillMaxWidth(),label={Text("Resistance selection and management measures")},minLines=3)
            OutlinedTextField(value=monitoring,onValueChange={monitoring=it},modifier=Modifier.fillMaxWidth(),label={Text("Monitoring indicators, duration and response plan")},minLines=3)
            OutlinedTextField(value=ethics,onValueChange={ethics=it},modifier=Modifier.fillMaxWidth(),label={Text("Ethical, social, economic and evidence limitations")},minLines=3)
            Text("Assessment rubric — 20 marks",fontWeight=FontWeight.SemiBold)
            gmoBiosafetyCaseStudyRubric.forEach { (criterion,marks) -> Text("$criterion — $marks marks") }
            Text("Total: ${gmoBiosafetyCaseStudyRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
            Text("Submission standard: state the evidence source for each major claim, separate evidence from assumptions, identify uncertainty and avoid blanket claims that all GMOs are safe or unsafe. This classroom exercise is not a substitute for a formal biosafety assessment.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}


internal val geneTherapyCaseStudyRubric = listOf(
    "Describe the condition and the genetic target" to 2,
    "Explain the target cells and distinguish somatic from germline intervention" to 3,
    "Describe the delivery or editing approach at an introductory level" to 3,
    "Evaluate expected benefit, evidence and treatment limitations" to 3,
    "Analyse safety questions including immune response and unintended effects" to 3,
    "Discuss consent, privacy, access, equity and ethical/regulatory concerns" to 3,
    "Use reliable sources and distinguish established evidence from uncertainty" to 3
)

@Composable
internal fun GeneTherapyCaseStudyProject() {
    var condition by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("") }
    var approach by remember { mutableStateOf("") }
    var benefit by remember { mutableStateOf("") }
    var limitations by remember { mutableStateOf("") }
    var safety by remember { mutableStateOf("") }
    var ethics by remember { mutableStateOf("") }
    var evidence by remember { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text("Gene therapy: evidence and ethics case study",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Choose a documented or clearly hypothetical genetic condition and prepare an introductory evidence review. Do not recommend a treatment for a real person or present this worksheet as medical advice.")
            OutlinedTextField(value=condition,onValueChange={condition=it},modifier=Modifier.fillMaxWidth(),label={Text("Condition and genetic basis")},minLines=2)
            OutlinedTextField(value=target,onValueChange={target=it},modifier=Modifier.fillMaxWidth(),label={Text("Target tissue/cells: somatic or germline? Explain.")},minLines=2)
            OutlinedTextField(value=approach,onValueChange={approach=it},modifier=Modifier.fillMaxWidth(),label={Text("Introductory delivery or editing approach (e.g. vector)")},minLines=2)
            OutlinedTextField(value=benefit,onValueChange={benefit=it},modifier=Modifier.fillMaxWidth(),label={Text("Intended benefit and evidence of effectiveness")},minLines=2)
            OutlinedTextField(value=limitations,onValueChange={limitations=it},modifier=Modifier.fillMaxWidth(),label={Text("Limitations: target-cell access, durability and eligibility")},minLines=2)
            OutlinedTextField(value=safety,onValueChange={safety=it},modifier=Modifier.fillMaxWidth(),label={Text("Safety: immune response, off-target or unintended effects")},minLines=2)
            OutlinedTextField(value=ethics,onValueChange={ethics=it},modifier=Modifier.fillMaxWidth(),label={Text("Consent, privacy, equity, access and ethical/regulatory issues")},minLines=2)
            OutlinedTextField(value=evidence,onValueChange={evidence=it},modifier=Modifier.fillMaxWidth(),label={Text("Reliable sources and remaining uncertainties")},minLines=2)
            Text("Assessment rubric — 20 marks",fontWeight=FontWeight.SemiBold)
            geneTherapyCaseStudyRubric.forEach { (criterion,marks) -> Text("$criterion — $marks marks") }
            Text("Total: " + geneTherapyCaseStudyRubric.sumOf { it.second } + " marks",fontWeight=FontWeight.Bold)
            Text("Scope: distinguish somatic therapy, which is not intended to be inherited, from germline modification, which may affect descendants and raises additional ethical and regulatory concerns. Explain benefits and uncertainties without assuming every gene therapy is effective, safe or appropriate.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

internal val geneticCounsellingCaseStudyRubric = listOf(
    "State the inheritance question and distinguish haemoglobin genotype from ABO/Rh(D) blood-group typing" to 3,
    "Show a correctly labelled HbA/HbS cross and calculate expected genotype probabilities" to 4,
    "Interpret ABO alleles, codominance and possible genotypes without overclaiming" to 3,
    "Explain Rh(D) inheritance separately from maternal sensitisation and antenatal care" to 3,
    "Communicate findings in non-directive, respectful language with consent and privacy safeguards" to 3,
    "Use reliable evidence, state model limitations and identify when qualified testing/counselling is needed" to 4
)

@Composable
internal fun GeneticCounsellingCaseStudyProject() {
    var caseQuestion by remember { mutableStateOf("Explain what can and cannot be inferred from the stated family results.") }
    var parentalHb by remember { mutableStateOf("Parent 1: HbAS; Parent 2: HbAS") }
    var cross by remember { mutableStateOf("") }
    var probability by remember { mutableStateOf("") }
    var abo by remember { mutableStateOf("") }
    var rhesus by remember { mutableStateOf("") }
    var communication by remember { mutableStateOf("") }
    var sources by remember { mutableStateOf("") }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text("Genetic counselling: inheritance and evidence case study",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Scenario: prepare an educational case review for a fictional couple who have requested an explanation of inherited blood characteristics. Use only the supplied hypothetical results or clearly cited public evidence. The task is to explain inheritance and evidence limits, not to make a personal reproductive decision.")
            OutlinedTextField(value=caseQuestion,onValueChange={caseQuestion=it},modifier=Modifier.fillMaxWidth(),label={Text("Case question and information provided")},minLines=2)
            OutlinedTextField(value=parentalHb,onValueChange={parentalHb=it},modifier=Modifier.fillMaxWidth(),label={Text("Stated parental haemoglobin genotypes (if known)")},minLines=2)
            OutlinedTextField(value=cross,onValueChange={cross=it},modifier=Modifier.fillMaxWidth(),label={Text("Show and label the HbA/HbS gametes and genetic cross")},minLines=3)
            OutlinedTextField(value=probability,onValueChange={probability=it},modifier=Modifier.fillMaxWidth(),label={Text("Calculate and explain expected genotype probabilities per conception")},minLines=3)
            OutlinedTextField(value=abo,onValueChange={abo=it},modifier=Modifier.fillMaxWidth(),label={Text("Explain what ABO blood-group phenotypes can and cannot establish")},minLines=3)
            OutlinedTextField(value=rhesus,onValueChange={rhesus=it},modifier=Modifier.fillMaxWidth(),label={Text("Explain Rh(D) inheritance versus maternal anti-D sensitisation")},minLines=3)
            OutlinedTextField(value=communication,onValueChange={communication=it},modifier=Modifier.fillMaxWidth(),label={Text("Write a respectful, non-directive explanation that protects consent and privacy")},minLines=3)
            OutlinedTextField(value=sources,onValueChange={sources=it},modifier=Modifier.fillMaxWidth(),label={Text("Reliable sources, model limitations and referral boundaries")},minLines=3)
            Text("Assessment rubric — 20 marks",fontWeight=FontWeight.SemiBold)
            geneticCounsellingCaseStudyRubric.forEach { (criterion,marks) -> Text("$criterion — $marks marks") }
            Text("Total: ${geneticCounsellingCaseStudyRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
            Text("Scope and safety: HbAA/HbAS/HbSS is a simplified HbA/HbS teaching model; it does not cover every haemoglobin variant or predict an individual's clinical outcome. ABO typing does not determine haemoglobin genotype. Rh(D) inheritance is distinct from sensitisation and pregnancy management. Do not recommend or judge a relationship, infer a person's status from appearance, or replace laboratory testing and qualified, non-directive counselling.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
internal fun HeredityBreedingProject() {
    var organism by remember { mutableStateOf("Maize") }
    var goal by remember { mutableStateOf("Improve drought tolerance while retaining acceptable yield") }
    var parentA by remember { mutableStateOf("Locally adapted line") }
    var parentB by remember { mutableStateOf("High-yielding line") }
    var expected by remember { mutableStateOf("") }
    var method by remember { mutableStateOf("Cross-breeding") }
    val offspringRecords=remember { mutableStateListOf<BreedingOffspringRecord>() }
    var result by remember { mutableStateOf<BreedingRawDataSummary?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text("Applied genetics project: plan and evaluate a breeding programme",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Choose a crop or livestock example. Define a heritable target, select parent lines, and enter one record for each offspring assessed. Keep replicate labels and environmental conditions so results can be compared without losing the original observations. Use simulated or approved public data; do not collect private family genetic information.")
            OutlinedTextField(value=organism,onValueChange={organism=it},modifier=Modifier.fillMaxWidth(),label={Text("Crop or livestock")})
            OutlinedTextField(value=goal,onValueChange={goal=it},modifier=Modifier.fillMaxWidth(),label={Text("Breeding objective")},minLines=2)
            OutlinedTextField(value=parentA,onValueChange={parentA=it},modifier=Modifier.fillMaxWidth(),label={Text("Parent line A and its trait")})
            OutlinedTextField(value=parentB,onValueChange={parentB=it},modifier=Modifier.fillMaxWidth(),label={Text("Parent line B and its trait")})
            Text("Breeding approach")
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
                listOf("Cross-breeding","Inbreeding","Outbreeding").forEach { option -> FilterChip(selected=method==option,onClick={method=option},label={Text(option)}) }
            }
            OutlinedTextField(value=expected,onValueChange={expected=it;result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Expected target-trait proportion from your cross (%) — optional")})
            Text("Raw offspring observations",fontWeight=FontWeight.SemiBold)
            Text("Enter each offspring once. Use the same replicate label for offspring from the same trial; record the condition under which that replicate was assessed.")
            offspringRecords.forEachIndexed { index,record ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(10.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                        Text("Offspring ${index+1}",fontWeight=FontWeight.SemiBold)
                        OutlinedTextField(
                            value=record.replicate,
                            onValueChange={value -> offspringRecords[index]=record.copy(replicate=value);result=null;error=null},
                            modifier=Modifier.fillMaxWidth(),
                            label={Text("Replicate / trial label")}
                        )
                        OutlinedTextField(
                            value=record.environment,
                            onValueChange={value -> offspringRecords[index]=record.copy(environment=value);result=null;error=null},
                            modifier=Modifier.fillMaxWidth(),
                            label={Text("Environmental condition")}
                        )
                        Text("Target heritable trait observed?")
                        Row(horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                            FilterChip(selected=record.targetTraitPresent,onClick={offspringRecords[index]=record.copy(targetTraitPresent=true);result=null;error=null},label={Text("Present")})
                            FilterChip(selected=!record.targetTraitPresent,onClick={offspringRecords[index]=record.copy(targetTraitPresent=false);result=null;error=null},label={Text("Absent")})
                            Button(onClick={offspringRecords.removeAt(index);result=null;error=null}) { Text("Remove") }
                        }
                    }
                }
            }
            Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                Button(onClick={offspringRecords.add(BreedingOffspringRecord("R1",false,"Field condition A"));result=null;error=null},modifier=Modifier.weight(1f)) { Text("Add offspring record") }
                Button(onClick={offspringRecords.clear();result=null;error=null},modifier=Modifier.weight(1f)) { Text("Clear records") }
            }
            Button(onClick={
                val expectedValue=if(expected.isBlank()) null else expected.trim().toDoubleOrNull()
                val expectedInvalid=expected.isNotBlank() && (expectedValue==null || !expectedValue.isFinite() || expectedValue !in 0.0..100.0)
                val summary=if(!expectedInvalid) summariseBreedingRawData(offspringRecords.toList(),expectedValue) else null
                result=summary
                error=when {
                    expectedInvalid -> "Expected percentage must be a number from 0 to 100, or leave it blank."
                    offspringRecords.isEmpty() -> "Add at least one individual offspring record."
                    offspringRecords.any { it.replicate.isBlank() || it.environment.isBlank() } -> "Every offspring record needs a replicate label and environmental condition."
                    summary==null -> "The raw data could not be summarised. Check each observation and the expected percentage."
                    else -> null
                }
            },modifier=Modifier.fillMaxWidth()) { Text("Analyse raw offspring data") }
            error?.let { Text(it,color=MaterialTheme.colorScheme.error) }
            result?.let { summary ->
                Text("Combined sample: ${summary.sample.observed}/${summary.sample.total} offspring show the target trait (${"%.1f".format(summary.sample.percentage)}%).",fontWeight=FontWeight.SemiBold)
                summary.sample.expectedPercentage?.let { expectedValue ->
                    Text("Expected: ${"%.1f".format(expectedValue)}%; observed difference: ${"%+.1f".format(summary.sample.differencePercentagePoints)} percentage points.")
                }
                Text("Replicate comparison",fontWeight=FontWeight.SemiBold)
                summary.replicateSummaries.forEach { replicate ->
                    Text("${replicate.replicate}: ${replicate.targetTraitCount}/${replicate.totalOffspring} (${"%.1f".format(replicate.targetTraitPercentage)}%); conditions: ${replicate.environmentConditions.joinToString()}")
                }
                Text("Environmental-condition comparison",fontWeight=FontWeight.SemiBold)
                summary.environmentSummaries.forEach { environment ->
                    Text("${environment.environment}: ${environment.targetTraitCount}/${environment.totalOffspring} offspring (${"%.1f".format(environment.targetTraitPercentage)}%)")
                }
                Text("Compare these groups cautiously: environmental conditions may be associated with observed differences, but this record alone does not establish that the environment caused them. Consider parent genotype, sample size, trial design and other variables.")
            }
            Text("Project report must include: research question; hypothesis; definition of the inherited trait; parent selection rationale; expected cross or breeding strategy; complete raw offspring records; replicate-level and combined results; sample size; observed versus expected result; advantages and disadvantages; environmental influences; genetic-diversity risks; conclusion and limitations.")
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks",fontWeight=FontWeight.Bold)
                    heredityBreedingProjectRubric.forEach { (criterion,marks) ->
                        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${heredityBreedingProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
            Text("Do not infer genotype from phenotype unless the inheritance model supports it. Replicates under different conditions should be compared before pooling; environmental effects can influence phenotype expression. A single small offspring sample cannot prove that a breeding strategy will work in every environment.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

internal val recombinantMedicalProductProjectRubric = listOf(
    "Explain the product's biological role and intended medical or diagnostic use" to 3,
    "Describe the gene of interest, expression construct and host-selection rationale" to 4,
    "Explain the production sequence from host expression to product recovery" to 4,
    "Describe product-specific processing and purification needs" to 3,
    "Select relevant identity, activity/potency, purity and safety checks" to 3,
    "Evaluate biosafety, ethics, limitations and source reliability" to 3
)

// Assessed research task that applies the product-specific recombinant process model.
@Composable
internal fun RecombinantMedicalProductCaseStudyProject() {
    var selectedProduct by remember { mutableStateOf(RecombinantMedicalProduct.INSULIN) }
    val profile=recombinantProductLearningProfile(selectedProduct)
    val stages=recombinantProductionStages(selectedProduct)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text("Applied biotechnology project: recombinant medical-product case study",style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            Text("Choose one product and prepare a referenced case study explaining how recombinant DNA can support its production. This is a research and process-design exercise, not a proposal to manufacture or administer a medicine.")
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
                RecombinantMedicalProduct.entries.forEach { product ->
                    FilterChip(selected=selectedProduct==product,onClick={selectedProduct=product},label={Text(product.label)})
                }
            }
            Text(profile.productRole,fontWeight=FontWeight.SemiBold)
            Text("Intended application: " + profile.application)
            Text("Host-selection consideration: " + profile.hostConsideration)
            Text("Your report must explain:",fontWeight=FontWeight.SemiBold)
            listOf(
                "The product's function and the problem it is intended to address.",
                "The gene of interest, expression vector and reason for selecting a suitable host.",
                "How the host is selected, cultured and used to express the required protein.",
                "How the product is recovered, processed and purified.",
                "Which identity, activity or potency, purity and safety tests are appropriate.",
                "Possible biosafety, ethical, access and regulatory considerations, with limitations of the evidence."
            ).forEachIndexed { index,item -> Text("${index+1}. $item") }
            Text("Process framework",fontWeight=FontWeight.SemiBold)
            stages.forEachIndexed { index,stage ->
                Text("${index+1}. ${stage.first}: ${stage.second}",style=MaterialTheme.typography.bodySmall)
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Case-study assessment rubric — 20 marks",fontWeight=FontWeight.Bold)
                    recombinantMedicalProductProjectRubric.forEach { (criterion,marks) ->
                        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${recombinantMedicalProductProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
            Text("Use reliable educational or scientific sources and cite them. Do not treat this simplified framework as a validated manufacturing protocol, clinical recommendation or evidence that every host can produce every protein.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun MaizeCobDataPanel() {
    val cobRecords=remember { mutableStateListOf(MaizeCobCountRecord("Cob 1","30","10")) }
    var result by remember { mutableStateOf<MaizeCobInvestigationSummary?>(null) }
    var error by remember { mutableStateOf<String?>(null) }
    Text("WAEC practical-style investigation: maize kernel colour",fontWeight=FontWeight.Bold)
    Text("Question: do the pooled kernel counts from the supplied or simulated cobs approximate the 3:1 phenotype expectation of a heterozygote × heterozygote cross under complete dominance?")
    Text("Materials and method: use labelled maize cobs or clearly identified simulated datasets, a tally sheet and a calculator. Define the two visible phenotypes before counting; count every kernel once on each cob; keep cob labels separate; repeat the count independently where possible and resolve disagreements before pooling.")
    Text("Variables: the phenotype class is the recorded outcome; cob/sample identity is the replicate. Keep phenotype definitions and counting rules constant. Do not treat different cobs as genetically identical unless the exercise states that they came from the same cross.")
    Text("Safety: handle real plant material hygienically, wash hands after handling and do not eat laboratory specimens. The example values are simulated unless the teacher supplies real specimens.")
    Text("Record each cob separately",fontWeight=FontWeight.SemiBold)
    cobRecords.forEachIndexed { index,record ->
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(10.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                OutlinedTextField(value=record.cobLabel,onValueChange={value -> cobRecords[index]=record.copy(cobLabel=value);result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Cob / replicate label")})
                OutlinedTextField(value=record.dominantCount,onValueChange={value -> cobRecords[index]=record.copy(dominantCount=value);result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Dominant-phenotype kernels")})
                OutlinedTextField(value=record.recessiveCount,onValueChange={value -> cobRecords[index]=record.copy(recessiveCount=value);result=null;error=null},modifier=Modifier.fillMaxWidth(),label={Text("Recessive-phenotype kernels")})
                Button(onClick={cobRecords.removeAt(index);result=null;error=null},enabled=cobRecords.size>1) { Text("Remove cob") }
            }
        }
    }
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
        Button(onClick={cobRecords.add(MaizeCobCountRecord("Cob ${cobRecords.size+1}","",""));result=null;error=null},modifier=Modifier.weight(1f)) { Text("Add cob") }
        Button(onClick={cobRecords.clear();result=null;error=null},modifier=Modifier.weight(1f)) { Text("Clear data") }
    }
    Button(onClick={
        val summary=summariseMaizeCobRecords(cobRecords.toList())
        result=summary
        error=if(summary==null) "Give every cob a label and enter non-negative whole-number counts with at least one kernel counted per cob." else null
    },modifier=Modifier.fillMaxWidth()) { Text("Analyse replicated counts") }
    error?.let { Text(it,color=MaterialTheme.colorScheme.error) }
    result?.let { investigation ->
        val sample=investigation.pooled
        Text("Pooled observed ratio (dominant : recessive): ${sample.observedRatio}",fontWeight=FontWeight.Bold)
        Text("Pooled total: ${sample.total} kernels; dominant ${sample.dominantCount}; recessive ${sample.recessiveCount}.")
        Text("Pooled percentages: dominant ${"%.1f".format(sample.dominantPercentage)}%; recessive ${"%.1f".format(sample.recessivePercentage)}%.")
        Text("Expected counts for a 3:1 model at this pooled sample size: ${"%.1f".format(sample.expectedDominantAtThreeToOne)} dominant and ${"%.1f".format(sample.expectedRecessiveAtThreeToOne)} recessive.")
        Text("Mean of the cob-level dominant percentages: ${"%.1f".format(investigation.meanReplicateDominantPercentage)}%. This is an unweighted mean across cobs; it may differ from the pooled percentage when cob sample sizes differ.")
        Text("Replicate results",fontWeight=FontWeight.SemiBold)
        investigation.replicates.forEach { cob -> Text("${cob.cobLabel}: ${cob.dominantCount}:${cob.recessiveCount} (${cob.observedRatio}); n=${cob.total}; dominant=${"%.1f".format(cob.dominantPercentage)}%.") }
        Text("Interpretation: compare the pooled observation with 3:1 and examine whether individual cobs vary. Sampling variation can explain some differences; selection, viability, mixed parentage, linkage or an unsuitable single-gene model may also matter. The data do not prove a genotype by themselves.")
    }
    Text("Report: state the question and prediction; define the phenotypes; describe the counting method and repeats; retain each cob's raw counts; calculate totals, ratios and percentages; compare observed and expected counts; give an evidence-based conclusion and at least two limitations or improvements.")
    Text("Scientific limitation: kernel colour inheritance depends on the maize varieties and genes involved. Use a simple dominant/recessive model only when the exercise or supplied genetic information establishes that model. This is a simulated/data-analysis activity, not a diagnosis of an actual crop.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
}
internal val dnaReplicationStages = listOf(
    "1. Unwind" to "Helicase separates the two parental DNA strands by disrupting the hydrogen bonds between complementary bases. Each exposed strand can act as a template.",
    "2. Prime" to "Primase makes short RNA primers. DNA polymerase needs an existing free 3′ hydroxyl end; it cannot begin a new DNA strand from nothing.",
    "3. Extend" to "DNA polymerase adds complementary DNA nucleotides to the 3′ end of the growing strand. New DNA is synthesised in the 5′ to 3′ direction while the template is read in the 3′ to 5′ direction.",
    "4. Join" to "The leading strand is made continuously towards the replication fork. The lagging strand is made in short Okazaki fragments; RNA primers are replaced with DNA and DNA ligase joins the fragments.",
    "5. Check the result" to "Replication is semi-conservative: each daughter DNA molecule contains one parental strand and one newly synthesised strand. Base pairing helps preserve sequence information, while proofreading and repair reduce but do not eliminate errors."
)

@Composable
private fun DNAReplicationModelPanel() {
    var selectedStage by remember { mutableIntStateOf(0) }
    Text("Replication process",fontWeight=FontWeight.SemiBold)
    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(5.dp)) {
        dnaReplicationStages.forEachIndexed { index,stage ->
            FilterChip(selected=selectedStage==index,onClick={selectedStage=index},label={Text(stage.first)})
        }
    }
    Text(dnaReplicationStages[selectedStage].second)
    var template by remember { mutableStateOf("ATGC") }
    val normalised=template.filterNot { it.isWhitespace() }.uppercase()
    val complement=complementaryDnaStrand(template)
    Text("DNA complementary-strand and replication model",fontWeight=FontWeight.Bold)
    Text("Enter one DNA strand in the 5′ to 3′ direction. The model applies complementary base pairing.")
    OutlinedTextField(value=template,onValueChange={template=it},modifier=Modifier.fillMaxWidth(),label={Text("Template DNA strand (5′ → 3′)")})
    if(complement==null) {
        Text("Use at least one valid DNA base: A, T, G or C.",color=MaterialTheme.colorScheme.error)
    } else {
        Text("Original strand 1: 5′-$normalised-3′",fontWeight=FontWeight.SemiBold)
        Text("Complementary strand 2: 3′-$complement-5′",fontWeight=FontWeight.SemiBold)
        Text("Daughter DNA molecule A",fontWeight=FontWeight.Bold)
        Text("Old strand 1: 5′-$normalised-3′")
        Text("New strand 2: 3′-$complement-5′")
        Text("Daughter DNA molecule B",fontWeight=FontWeight.Bold)
        Text("New strand 1: 5′-$normalised-3′")
        Text("Old strand 2: 3′-$complement-5′")
        Text("Each daughter molecule contains one original strand and one newly synthesised strand. This is semi-conservative replication. A pairs with T; G pairs with C.")
    }
    androidx.compose.material3.HorizontalDivider()
    Text("Chromosome-observation practical — shared JAMB/WAEC coverage",fontWeight=FontWeight.Bold)
    Text("Use a permanently prepared slide of a dividing cell or an onion/lily root tip. Begin with low power to locate the meristematic region, then use higher power to examine cells. Identify a cell with visible condensed chromosomes, make a clear biological drawing, label only structures you can see and record the magnification. Compare cells at different stages of mitosis; do not assume every cell in the field is at the same stage.")
    Text("Safety and method: handle slides carefully, follow the teacher's microscope instructions and use prepared material. The model above demonstrates base pairing; it is not a physical image of a chromosome or a measured laboratory result.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
    Text("WAEC scope: the available older harmonised syllabus copy explicitly asks for chromosome observation on prepared cell and onion/lily root-tip slides. It does not require a mitotic-index calculation; the count-and-index workspace below is an optional data-analysis extension. A current WAEC-issued syllabus must be checked before this is treated as a definitive exam specification.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)

    var interphase by remember { mutableStateOf("30") }
    var prophase by remember { mutableStateOf("12") }
    var metaphase by remember { mutableStateOf("4") }
    var anaphase by remember { mutableStateOf("2") }
    var telophase by remember { mutableStateOf("2") }
    var indexResult by remember { mutableStateOf<RootTipMitoticIndex?>(null) }
    var indexError by remember { mutableStateOf<String?>(null) }
    Text("Root-tip cell-count investigation",fontWeight=FontWeight.Bold)
    Text("Enter the number of cells observed in each stage from one microscope field or a defined set of fields. These starting values are simulated practice data; replace them with your own counts when using a prepared slide.")
    listOf(
        "Interphase" to interphase,
        "Prophase" to prophase,
        "Metaphase" to metaphase,
        "Anaphase" to anaphase,
        "Telophase" to telophase
    ).forEach { (stage,value) ->
        OutlinedTextField(
            value=value,
            onValueChange={next ->
                when(stage) {
                    "Interphase" -> interphase=next
                    "Prophase" -> prophase=next
                    "Metaphase" -> metaphase=next
                    "Anaphase" -> anaphase=next
                    "Telophase" -> telophase=next
                }
                indexResult=null
                indexError=null
            },
            modifier=Modifier.fillMaxWidth(),
            label={Text("$stage cells")}
        )
    }
    Button(onClick={
        indexResult=summariseRootTipMitoticIndex(interphase,prophase,metaphase,anaphase,telophase)
        indexError=if(indexResult==null) "Enter non-negative whole-number counts with at least one cell in total." else null
    },modifier=Modifier.fillMaxWidth()) { Text("Calculate mitotic index") }
    indexError?.let { Text(it,color=MaterialTheme.colorScheme.error) }
    indexResult?.let { counts ->
        Text("Total cells counted: ${counts.totalCells}; cells in mitosis: ${counts.dividingCells}.",fontWeight=FontWeight.SemiBold)
        Text("Mitotic index = (cells in mitosis ÷ total cells) × 100 = ${"%.1f".format(counts.mitoticIndexPercentage)}%.")
        Text("Interpretation: a higher mitotic index means a larger proportion of the counted cells were visibly in mitosis in this sample. It does not, by itself, establish a faster growth rate; sampling location, time, tissue condition and scoring accuracy matter.")
        Text("Report the specimen, magnification, number of fields, stage counts, calculation and at least two limitations. Count interphase in the total, but not in the mitotic numerator.")
    }
}
