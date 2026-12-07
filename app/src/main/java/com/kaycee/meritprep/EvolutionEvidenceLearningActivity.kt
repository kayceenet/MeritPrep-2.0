package com.kaycee.meritprep

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class StratigraphyReview(val lowerLayerAge:Double,val upperLayerAge:Double,val consistent:Boolean,val interpretation:String)

internal fun reviewStratigraphy(lowerAgeText:String,upperAgeText:String,undisturbed:Boolean):StratigraphyReview? {
    val lower=lowerAgeText.trim().toDoubleOrNull() ?: return null
    val upper=upperAgeText.trim().toDoubleOrNull() ?: return null
    if(!lower.isFinite() || !upper.isFinite() || lower<=0.0 || upper<=0.0) return null
    if(undisturbed && lower<upper) return StratigraphyReview(lower,upper,false,"The numerical ages conflict with the expected superposition order. Recheck the measurements or investigate whether the sequence was disturbed.")
    return StratigraphyReview(lower,upper,true,if(undisturbed) "The ages agree with superposition: the lower layer is older. These values are illustrative inputs, not actual geological measurements." else "Because the sequence is marked disturbed, superposition alone cannot establish the order. Structural evidence is needed.")
}

internal fun isEvolutionEvidenceProjectReady(observations:List<String>,inferences:List<String>,limitations:List<String>):Boolean =
    observations.size==5 && inferences.size==5 && limitations.size==5 &&
        (observations+inferences+limitations).all { it.trim().length>=8 }

internal val evolutionEvidenceSynthesisProjectRubric = listOf(
    "Specific observations supported by source or dataset" to 4,
    "Correct inference linking evidence to evolutionary change" to 4,
    "Comparative anatomy and embryology interpretation" to 3,
    "Fossil and geological evidence interpretation" to 3,
    "DNA/protein comparison and molecular interpretation" to 4,
    "Distinction between homologous, analogous and vestigial structures" to 3,
    "Limitations and alternative explanations" to 3,
    "Evidence-based synthesis without claiming a direct ancestor" to 2
)

@Composable
internal fun EvolutionEvidenceVirtualLab() {
    var lower by remember { mutableStateOf("120") }
    var upper by remember { mutableStateOf("80") }
    var undisturbed by remember { mutableStateOf(true) }
    var result by remember { mutableStateOf<StratigraphyReview?>(null) }
    var submitted by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Virtual investigation: read a fossil-bearing rock sequence",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("Model two sedimentary layers. Layer L is below layer U. Enter illustrative numerical ages in millions of years before present. In an undisturbed sequence, the lower layer should generally be older.")
            OutlinedTextField(value=lower,onValueChange={lower=it;result=null},modifier=Modifier.fillMaxWidth(),label={Text("Age of lower layer L (million years)")})
            OutlinedTextField(value=upper,onValueChange={upper=it;result=null},modifier=Modifier.fillMaxWidth(),label={Text("Age of upper layer U (million years)")})
            Row(verticalAlignment=androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked=undisturbed,onCheckedChange={undisturbed=it;result=null})
                Text("Assume the strata are undisturbed")
            }
            Button(onClick={result=reviewStratigraphy(lower,upper,undisturbed);submitted=true},modifier=Modifier.fillMaxWidth()) { Text("Interpret rock sequence") }
            if(submitted && result==null) Text("Enter two finite positive numerical ages.",color=MaterialTheme.colorScheme.error)
            result?.let {
                Text(if(it.consistent) "Interpretation available" else "Age-order conflict",fontWeight=FontWeight.Bold,color=if(it.consistent) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                Text(it.interpretation)
                Text("Remember: superposition gives relative order, not an exact age. Numerical ages require suitable dating evidence, and folding, faulting or overturning can disrupt the sequence.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
internal fun EvolutionEvidenceSynthesisProject() {
    val labels=listOf("Fossil and geological evidence","Comparative anatomy","Embryological evidence","Physiological evidence","DNA or protein evidence")
    var observations by remember { mutableStateOf(List(5){""}) }
    var inferences by remember { mutableStateOf(List(5){""}) }
    var limitations by remember { mutableStateOf(List(5){""}) }
    var ready by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp),verticalArrangement=Arrangement.spacedBy(9.dp)) {
            Text("Evidence synthesis project: build an evolutionary evidence matrix",style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
            Text("For each evidence category, record a specific observation, the evolutionary inference it supports, and one limitation or alternative explanation. Use examples from the lesson. Do not claim that one observation identifies a direct ancestor.")
            labels.forEachIndexed { index,label ->
                Text(label,fontWeight=FontWeight.Bold)
                OutlinedTextField(value=observations[index],onValueChange={v->observations=observations.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("Observation")})
                OutlinedTextField(value=inferences[index],onValueChange={v->inferences=inferences.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("What it supports")})
                OutlinedTextField(value=limitations[index],onValueChange={v->limitations=limitations.toMutableList().also{it[index]=v};ready=false},modifier=Modifier.fillMaxWidth(),label={Text("Limitation or alternative")})
            }
            Button(onClick={ready=isEvolutionEvidenceProjectReady(observations,inferences,limitations);submitted=true},modifier=Modifier.fillMaxWidth()) { Text("Review evidence matrix") }
            if(submitted && !ready) Text("Complete all 15 entries with specific explanations before submitting.",color=MaterialTheme.colorScheme.error)
            if(ready) {
                Text("Evidence matrix is complete and ready for subject-expert review.",fontWeight=FontWeight.SemiBold,color=MaterialTheme.colorScheme.primary)
                Text("Check that each inference follows from the observation, that the evidence categories are independent where possible, and that limitations are scientifically reasonable.")
                Text("This checks completeness, not the scientific accuracy of every claim. Your teacher or subject expert should review the interpretations.",style=MaterialTheme.typography.bodySmall,color=MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(5.dp)) {
                    Text("Project assessment rubric — 26 marks",fontWeight=FontWeight.Bold)
                    evolutionEvidenceSynthesisProjectRubric.forEach { (criterion,marks) ->
                        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(criterion,modifier=Modifier.weight(1f),style=MaterialTheme.typography.bodySmall)
                            Text("$marks",fontWeight=FontWeight.SemiBold)
                        }
                    }
                    Text("Total: ${evolutionEvidenceSynthesisProjectRubric.sumOf { it.second }} marks",fontWeight=FontWeight.Bold)
                }
            }
        }
    }
}


internal data class EvolutionWaecTheoryTask(
    val heading: String,
    val prompt: String,
    val marks: Int,
    val markingPoints: List<String>,
    val modelResponse: String
)

internal val evolutionWaecTheoryTasks = listOf(
    EvolutionWaecTheoryTask(
        heading = "Question 1 — Fossil evidence",
        prompt = "A sequence of sedimentary rock layers contains fossils of different organisms. (a) Explain how the fossil record provides evidence that life has changed through geological time. (4 marks) (b) State two reasons why the fossil record is incomplete. (2 marks)",
        marks = 6,
        markingPoints = listOf(
            "Fossils are preserved remains, impressions or traces of past organisms.",
            "Different rock strata contain fossils from different geological periods.",
            "The succession of fossil forms records appearance, change and extinction through time.",
            "Some fossils show combinations of ancestral and later-group characteristics.",
            "Fossilisation is uncommon and requires particular conditions.",
            "Many organisms decay, lack hard parts, or their fossils are destroyed, altered or undiscovered."
        ),
        modelResponse = "Fossils are preserved remains, impressions or traces of organisms that lived in the past. Fossils found in sedimentary strata of different ages show that the kinds of organisms present have changed through geological time; some groups appear, diversify and become extinct. Transitional fossils may preserve combinations of features associated with different groups. The record is incomplete because fossilisation requires unusual conditions, many organisms decay without being preserved, and geological processes can destroy or alter fossils. Some fossils also remain undiscovered."
    ),
    EvolutionWaecTheoryTask(
        heading = "Question 2 — Comparative anatomy",
        prompt = "The forelimbs of a human, a bat and a whale contain corresponding bones but perform different functions. (a) Name this type of structure and explain its evolutionary significance. (3 marks) (b) Distinguish it from analogous structures, using one suitable example. (3 marks) (c) What is a vestigial structure? (2 marks)",
        marks = 8,
        markingPoints = listOf(
            "The corresponding forelimbs are homologous structures.",
            "They share an underlying structural pattern inherited from a common ancestor.",
            "Different functions illustrate divergent evolution and modification in different lineages.",
            "Analogous structures perform similar functions but have different evolutionary origins and structural plans.",
            "Bird and insect wings are an example of analogous organs for flight.",
            "A vestigial structure is a reduced remnant inherited from ancestors in which it had a more developed function.",
            "A vestigial structure may retain a minor or modified function; it should not automatically be called completely useless."
        ),
        modelResponse = "The forelimbs are homologous structures. Their corresponding bones have a similar basic arrangement because they were inherited from a common ancestor, although they have become modified for grasping, flying or swimming. This is evidence of divergent evolution. Analogous structures perform similar functions but have different evolutionary origins; for example, the wings of birds and insects both enable flight but differ in their structural plan and evolutionary origin. A vestigial structure is a reduced inherited feature that was more developed or had a different function in ancestors. Vestigial does not necessarily mean entirely functionless."
    ),
    EvolutionWaecTheoryTask(
        heading = "Question 3 — Embryological and molecular evidence",
        prompt = "(a) Explain how similarities in early vertebrate development can support an evolutionary relationship. (3 marks) (b) Explain how DNA or protein comparisons can be used to investigate relationships between organisms. (3 marks) (c) State two precautions when interpreting these forms of evidence. (2 marks)",
        marks = 8,
        markingPoints = listOf(
            "Related vertebrates may share developmental features because of inherited developmental pathways.",
            "Similarities in early development can support, but do not alone prove, common ancestry.",
            "Embryos do not pass through the adult stages of their ancestors.",
            "DNA or protein sequences can be aligned and compared for similarities and differences.",
            "Closely related organisms generally show greater sequence similarity, interpreted with other evidence.",
            "Mutation creates sequence variation; shared derived changes can help infer relationships.",
            "Similarities may also arise through convergence or functional constraint.",
            "Sampling, gene choice, evolutionary rate and interpretation affect conclusions."
        ),
        modelResponse = "Early embryos of related vertebrates may share developmental structures and patterns because they inherited parts of their developmental programme from common ancestors. These similarities support evolutionary relationships but do not mean that an embryo passes through the adult forms of its ancestors. Scientists compare DNA or protein sequences by aligning them and examining shared similarities and differences. Closely related species generally have more similar sequences, while mutations accumulate over generations and provide variation for comparison. Conclusions should use several genes or proteins and be considered alongside fossils, anatomy and other evidence because sequence evolution rates differ and similar features can sometimes evolve independently."
    ),
    EvolutionWaecTheoryTask(
        heading = "Question 4 — Recognising different forms of evidence",
        prompt = "State five different forms of evidence that scientists use to investigate organic evolution. Give a brief indication of what is compared or observed in each case. (5 marks)",
        marks = 5,
        markingPoints = listOf(
            "Fossil evidence: preserved remains and traces in geological context.",
            "Comparative anatomy: homologous structures and vestigial features.",
            "Comparative physiology: shared functions and biochemical processes.",
            "Embryology: similarities and differences in developmental patterns.",
            "Molecular evidence: DNA, RNA or protein sequence comparisons.",
            "Cytology: chromosome and cell-structure comparisons.",
            "Serology: controlled comparisons of antigen–antibody reactions involving serum proteins.",
            "Biogeography: geographical distribution and isolation of organisms.",
            "Comparative biochemistry: similarities in enzymes and other molecules.",
            "Adaptive radiation: diversification of a lineage into different ecological niches."
        ),
        modelResponse = "Five forms of evidence include: (1) palaeontology, which studies fossils in geological context; (2) comparative anatomy, which compares homologous and vestigial structures; (3) embryology, which compares developmental patterns; (4) molecular biology and comparative biochemistry, which compare DNA and protein sequences; and (5) biogeography, which studies geographical distribution and isolation. Other recognised forms include comparative physiology, cytology, serology and adaptive radiation."
    )
)

internal fun isEvolutionWaecTheoryAttemptReady(responses: List<String>): Boolean =
    responses.size == evolutionWaecTheoryTasks.size &&
        responses.all { it.trim().length >= 30 }

@Composable
internal fun EvolutionEvidenceWaecTheoryPractice() {
    var responses by remember { mutableStateOf(List(evolutionWaecTheoryTasks.size) { "" }) }
    var reviewed by remember { mutableStateOf(emptySet<Int>()) }
    var selfChecks by remember { mutableStateOf(evolutionWaecTheoryTasks.map { emptySet<Int>() }) }

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("WAEC-style structured theory practice", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("MeritPrep original practice, not a reproduced WAEC past question. Total: 27 marks. Attempt each response before opening its marking points. The app does not automatically award marks for written answers.")
            evolutionWaecTheoryTasks.forEachIndexed { index, task ->
                HorizontalDivider()
                Text(task.heading, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(task.prompt, style = MaterialTheme.typography.bodyMedium)
                OutlinedTextField(
                    value = responses[index],
                    onValueChange = { value ->
                        responses = responses.toMutableList().also { it[index] = value }
                        reviewed = reviewed - index
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4,
                    label = { Text("Your answer (${task.marks} marks)") }
                )
                Button(
                    onClick = { reviewed = reviewed + index },
                    enabled = responses[index].trim().length >= 30,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Review marking points") }
                if (index in reviewed) {
                    Text("Self-assessment guide — compare your answer with each point", fontWeight = FontWeight.SemiBold)
                    task.markingPoints.forEachIndexed { pointIndex, point ->
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            Checkbox(
                                checked = pointIndex in selfChecks[index],
                                onCheckedChange = { checked ->
                                    selfChecks = selfChecks.toMutableList().also { current ->
                                        current[index] = if (checked) current[index] + pointIndex else current[index] - pointIndex
                                    }
                                }
                            )
                            Text(point, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                        }
                    }
                    Text("Model response", fontWeight = FontWeight.SemiBold)
                    Text(task.modelResponse, style = MaterialTheme.typography.bodyMedium)
                }
            }
            val attempted = isEvolutionWaecTheoryAttemptReady(responses)
            Text(
                if (attempted && reviewed.size == evolutionWaecTheoryTasks.size) "All four written responses have been reviewed. Use the marking points to identify omissions and improve scientific wording."
                else "Complete all four written responses and review each marking guide. This is a practice-completion check, not an automatic mark.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
