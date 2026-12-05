package com.kaycee.meritprep

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class WaecSpecimenPracticeQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val answer: String,
    val explanation: String,
    val distractorExplanations: Map<String, String>
)

internal object Waec2023ReproductionSpecimenPractice {
    val questions = listOf(
        WaecSpecimenPracticeQuestion(
            "fertilisation-process",
            "A practical paper provides mature catfish eggs (A), a domestic fowl egg (B), and a picture of a uterus containing a foetus (C). Which classification is correct?",
            listOf(
                "A: external fertilisation, oviparous; B: internal fertilisation, oviparous; C: internal fertilisation, viviparous",
                "A: internal fertilisation, viviparous; B: external fertilisation, oviparous; C: external fertilisation, oviparous",
                "A: external fertilisation, viviparous; B: internal fertilisation, viviparous; C: internal fertilisation, oviparous",
                "A: internal fertilisation, oviparous; B: internal fertilisation, viviparous; C: external fertilisation, viviparous"
            ),
            "A: external fertilisation, oviparous; B: internal fertilisation, oviparous; C: internal fertilisation, viviparous",
            "The catfish eggs represent an externally fertilising, egg-laying fish. Domestic fowl fertilisation is internal, but the bird is oviparous. A foetus developing in a uterus represents internal fertilisation and viviparity.",
            mapOf(
                "A: internal fertilisation, viviparous; B: external fertilisation, oviparous; C: external fertilisation, oviparous" to "This reverses the usual catfish and bird fertilisation patterns and incorrectly classifies a mammalian foetus as externally fertilised.",
                "A: external fertilisation, viviparous; B: internal fertilisation, viviparous; C: internal fertilisation, oviparous" to "Catfish and domestic fowl are egg-laying in this specimen comparison. A foetus developing in the uterus is the viviparous example.",
                "A: internal fertilisation, oviparous; B: internal fertilisation, viviparous; C: external fertilisation, viviparous" to "The fowl egg is produced after internal fertilisation but the bird is oviparous. The uterus-and-foetus specimen indicates internal fertilisation, not external."
            )
        ),
        WaecSpecimenPracticeQuestion(
            "classification-specimens",
            "Which classification correctly identifies the organisms represented by specimens A (catfish eggs), B (domestic fowl egg), C (uterus containing a foetus) and D (Pride of Barbados ovary)?",
            listOf(
                "A: Chordata/Osteichthyes; B: Chordata/Aves; C: Chordata/Mammalia; D: Magnoliophyta/Magnoliopsida",
                "A: Arthropoda/Insecta; B: Chordata/Mammalia; C: Chordata/Aves; D: Bryophyta/Musci",
                "A: Chordata/Amphibia; B: Chordata/Reptilia; C: Chordata/Pisces; D: Pteridophyta/Filicopsida",
                "A: Chordata/Aves; B: Chordata/Osteichthyes; C: Chordata/Mammalia; D: Magnoliophyta/Liliopsida"
            ),
            "A: Chordata/Osteichthyes; B: Chordata/Aves; C: Chordata/Mammalia; D: Magnoliophyta/Magnoliopsida",
            "Catfish is a chordate bony fish (Osteichthyes/Pisces); domestic fowl is a chordate bird (Aves); the foetus is a chordate mammal (Mammalia); Pride of Barbados is a flowering dicot (Magnoliophyta/Magnoliopsida).",
            mapOf(
                "A: Arthropoda/Insecta; B: Chordata/Mammalia; C: Chordata/Aves; D: Bryophyta/Musci" to "Catfish, birds and mammals are chordates, not arthropods. Pride of Barbados is a flowering plant, not a moss.",
                "A: Chordata/Amphibia; B: Chordata/Reptilia; C: Chordata/Pisces; D: Pteridophyta/Filicopsida" to "The specimens represent a bony fish, a bird, a mammal and a flowering dicot respectively; the listed classes do not match those organisms.",
                "A: Chordata/Aves; B: Chordata/Osteichthyes; C: Chordata/Mammalia; D: Magnoliophyta/Liliopsida" to "The first two classes are reversed: catfish is a bony fish and domestic fowl is a bird. Pride of Barbados is a dicot, not a monocot (Liliopsida)."
            )
        ),
        WaecSpecimenPracticeQuestion(
            "egg-observations",
            "Which set of observations best distinguishes mature catfish eggs from a domestic fowl egg?",
            listOf(
                "Catfish eggs: numerous, clustered, small, rounded and soft; fowl egg: usually single, larger, oval and hard-shelled",
                "Catfish eggs: single, large, oval and hard-shelled; fowl egg: numerous, clustered, small and soft",
                "Both are normally single, hard-shelled eggs of similar size",
                "Catfish eggs are embryos inside a uterus, while fowl eggs develop externally after fertilisation"
            ),
            "Catfish eggs: numerous, clustered, small, rounded and soft; fowl egg: usually single, larger, oval and hard-shelled",
            "The WAEC practical comparison focuses on observable features: number, size, colour, shape, clustering, shell covering and texture. Record what is actually visible in the supplied specimens.",
            mapOf(
                "Catfish eggs: single, large, oval and hard-shelled; fowl egg: numerous, clustered, small and soft" to "The characteristics are reversed. The domestic fowl egg is normally a single, relatively large, oval, hard-shelled egg.",
                "Both are normally single, hard-shelled eggs of similar size" to "Catfish eggs are usually numerous, clustered, smaller and lack the hard calcareous shell of a bird egg.",
                "Catfish eggs are embryos inside a uterus, while fowl eggs develop externally after fertilisation" to "This confuses egg-laying with live-bearing. Catfish eggs and fowl eggs are both laid; the practical comparison is about their observable egg features."
            )
        ),
        WaecSpecimenPracticeQuestion(
            "egg-function",
            "What is the principal biological function of a domestic fowl egg (specimen B) to the organism that produces it?",
            listOf("Reproduction and production of offspring", "Digestion of food", "Removal of nitrogenous waste", "Locomotion"),
            "Reproduction and production of offspring",
            "The egg is the reproductive structure produced by the hen. Its contents and coverings support and protect development of the embryo.",
            mapOf(
                "Digestion of food" to "The egg is not a digestive organ. Its biological role is reproduction and development of offspring.",
                "Removal of nitrogenous waste" to "Excretion removes metabolic wastes. The egg is produced as part of reproduction.",
                "Locomotion" to "Locomotion is movement from place to place. An egg is involved in reproduction."
            )
        ),
        WaecSpecimenPracticeQuestion(
            "egg-structures",
            "Which structure-function pairing is correct for a domestic fowl egg?",
            listOf(
                "Chalaza — helps keep the yolk and germinal disc positioned centrally",
                "Yolk — forms the hard protective shell",
                "Albumen — prevents all gaseous exchange",
                "Shell — produces sperm cells"
            ),
            "Chalaza — helps keep the yolk and germinal disc positioned centrally",
            "The chalaza consists of twisted albumen cords that help maintain the position of the yolk and germinal disc. The shell protects the egg, albumen supplies water and proteins and cushions the embryo, and yolk is a major food reserve.",
            mapOf(
                "Yolk — forms the hard protective shell" to "The shell is formed around the egg and provides protection. The yolk is the major stored food reserve for the embryo.",
                "Albumen — prevents all gaseous exchange" to "Albumen supplies water and proteins and cushions the embryo. The porous shell permits gaseous exchange; it does not block all gas movement.",
                "Shell — produces sperm cells" to "Sperm are produced in the male reproductive system. The shell protects the egg and its contents."
            )
        ),
        WaecSpecimenPracticeQuestion(
            "specimen-habitats",
            "Which set of habitats is suitable for the organisms represented by specimens A (catfish eggs), B (domestic fowl egg) and D (Pride of Barbados ovary), respectively?",
            listOf(
                "Pond or river; poultry house or farm; garden or farmland",
                "Desert sand; deep ocean; permanent ice sheet",
                "Poultry house; garden; freshwater pond",
                "Tree canopy; human intestine; open sea"
            ),
            "Pond or river; poultry house or farm; garden or farmland",
            "The expected habitat answers are specific: catfish may occur in ponds, rivers, lakes or other suitable aquatic habitats; domestic fowl are kept in poultry houses or farms; Pride of Barbados is commonly grown in gardens and cultivated land.",
            mapOf(
                "Desert sand; deep ocean; permanent ice sheet" to "These are not suitable general habitats for the three organisms represented by the specimens.",
                "Poultry house; garden; freshwater pond" to "The order is mismatched: catfish is aquatic, domestic fowl is kept in poultry settings, and Pride of Barbados is a terrestrial flowering plant.",
                "Tree canopy; human intestine; open sea" to "These do not match the expected habitats of catfish, domestic fowl and Pride of Barbados."
            )
        )
    )
}

@Composable
internal fun Waec2023ReproductionSpecimenPracticeActivity() {
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var answers by remember { mutableStateOf<Map<String, String>>(emptyMap()) }
    var completed by remember { mutableStateOf(false) }

    val questions = Waec2023ReproductionSpecimenPractice.questions
    val question = questions[questionIndex]
    val answer = selectedAnswer
    val score = questions.count { answers[it.id] == it.answer }
    val answeredCount = answers.size

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("WAEC practical-style specimen interpretation", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Original MeritPrep questions based on the specimen types and skills examined in WAEC Biology Paper 3 (2023). These are practice questions, not copied official past questions or an official marking scheme.")
            Text("Six checkpoints · $answeredCount of ${questions.size} answered", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
            HorizontalDivider()
            if (!completed) {
                Text("Question ${questionIndex + 1} of ${questions.size}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(question.prompt)
                question.options.forEach { option ->
                    FilterChip(
                        selected = answer == option,
                        onClick = {
                            if (selectedAnswer == null) selectedAnswer = option
                        },
                        enabled = selectedAnswer == null,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(option) }
                    )
                }
                if (answer != null) {
                    val isCorrect = answer == question.answer
                    Text(
                        if (isCorrect) "Correct. ${question.explanation}"
                        else "Not correct. ${question.distractorExplanations[answer] ?: question.explanation}",
                        color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                    )
                    Button(
                        onClick = {
                            answers = answers + (question.id to answer)
                            if (questionIndex < questions.lastIndex) {
                                questionIndex += 1
                                selectedAnswer = null
                            } else {
                                completed = true
                            }
                        }
                    ) { Text(if (questionIndex == questions.lastIndex) "Finish and review" else "Next checkpoint") }
                }
            } else {
                Text("Checkpoint set complete", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Score: $score / ${questions.size}. Review the explanations, then retry the full set.")
                Button(onClick = {
                    questionIndex = 0
                    selectedAnswer = null
                    answers = emptyMap()
                    completed = false
                }) { Text("Retry all checkpoints") }
            }
            Text("Score so far: $score / ${questions.size}", style = MaterialTheme.typography.bodySmall)
            Text("Source alignment: WAEC Biology Paper 3 (2023), Question 1 and specimens A–D.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
