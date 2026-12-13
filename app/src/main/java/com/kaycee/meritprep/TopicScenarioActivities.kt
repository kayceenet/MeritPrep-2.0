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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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

internal data class TopicScenario(
    val setting: String,
    val question: String,
    val options: List<String>,
    val answer: Int,
    val explanation: String,
    val title: String = "Applied science scenario",
    val syllabusObjectiveIds: List<String> = emptyList(),
    val distractorExplanations: Map<Int, String> = emptyMap()
)

internal object TopicScenarioLibrary {
    fun find(id: String): TopicScenario? = when (id) {
        "bio-cell" -> TopicScenario(
            "During a microscope practical, a learner counts 36 similar cells across the field under a 10× objective. Without changing the specimen or eyepiece, the learner switches to a 40× objective. Assume field diameter is inversely proportional to objective magnification.",
            "Approximately how many of the same-sized cells should fit across the new field?",
            listOf("9 cells", "36 cells", "144 cells"),
            0,
            "The objective magnification increases fourfold (40 ÷ 10). For the same eyepiece, field diameter decreases to one-quarter, so about 36 ÷ 4 = 9 cells fit across the diameter. The actual cells do not shrink; their images appear larger. This is an estimate and assumes similar cell orientation and a representative field."
        )
        "bio-transport" -> TopicScenario(
            "A farmer waters a young plant with highly concentrated saline water. After some time, its leaves begin to wilt.",
            "Which process most directly explains the loss of water from many plant cells?",
            listOf("Osmosis: water moves out across selectively permeable membranes", "Active transport of water molecules using ATP", "Photosynthesis stops and converts water into salt"),
            0,
            "The external solution has a lower water potential than the cell sap. Net water movement out of cells by osmosis reduces turgor; severe water loss can cause plasmolysis."
        )
        "bio-nutrition" -> TopicScenario(
            "Two identical aquatic plants receive equal carbon dioxide and water. One is placed under dim light and the other under brighter light, while temperature is controlled.",
            "What should be measured to compare their photosynthetic rates most directly in this setup?",
            listOf("Oxygen produced per unit time", "Leaf colour at the end of the day", "The total mass of the container"),
            0,
            "A rate requires a change per unit time. Oxygen volume per unit time can be used as an indicator, although bubble counts alone are imprecise because bubble sizes vary."
        )
        "bio-respiration" -> TopicScenario(
            "A small bakery in Owerri prepares two bread-dough mixtures with the same flour, sugar, water and temperature. One contains active baker’s yeast; the other contains boiled yeast. The active-yeast dough rises and releases gas, while the control shows little change.",
            "Which explanation best accounts for the difference?",
            listOf(
                "Living yeast ferments sugar, releasing carbon dioxide that expands the dough; ethanol is also formed.",
                "Yeast releases oxygen by photosynthesis, and the oxygen inflates the dough.",
                "Boiled yeast produces starch that traps air between flour particles."
            ),
            0,
            "Active yeast cells metabolise fermentable sugar. Under fermentation conditions, pyruvate is converted to ethanol and carbon dioxide, regenerating NAD so glycolysis can continue. Carbon dioxide bubbles expand the dough; ethanol is also produced and much of it evaporates during baking. Boiling inactivates the yeast, so the control shows little biological fermentation. The same principle is used in bakeries and in brewing, where yeast fermentation produces ethanol and carbon dioxide.",
            title = "Yeast fermentation in a Nigerian bakery",
            syllabusObjectiveIds = listOf("jamb-bio-b4-o9", "jamb-bio-b4-o10"),
            distractorExplanations = mapOf(
                1 to "Yeast is a fungus and does not photosynthesise. The gas that expands dough is carbon dioxide released during fermentation, not oxygen produced by photosynthesis.",
                2 to "Boiling inactivates yeast cells, and starch is not produced as the gas that raises dough. Living yeast ferments sugar to ethanol and carbon dioxide."
            )
        )
        "bio-excretion" -> TopicScenario(
            "After a protein-rich meal, a learner compares urea in urine with undigested fibre in faeces.",
            "Which observation is evidence of excretion rather than egestion or secretion?",
            listOf(
                "Urea formed from amino-acid metabolism is removed in urine.",
                "Undigested fibre leaves the alimentary canal in faeces.",
                "A gland releases a digestive enzyme into the small intestine."
            ),
            0,
            "Urea is a nitrogenous metabolic waste. In mammals, the liver converts ammonia produced during amino-acid deamination into urea; the kidneys remove urea from blood in urine. Undigested fibre is eliminated by egestion, while a digestive enzyme is a useful product released by secretion.",
            title = "Separating excretion from egestion",
            syllabusObjectiveIds = listOf("jamb-bio-b5-o1"),
            distractorExplanations = mapOf(
                1 to "Undigested fibre is material that was not digested or absorbed. Its removal from the alimentary canal is egestion, not the removal of a metabolic waste.",
                2 to "A digestive enzyme is made and released for a useful function in digestion. Its release is secretion, not the removal of metabolic waste."
            )
        )
        "bio-populations" -> TopicScenario(
            "A class estimates the abundance of a grass species in a large field using quadrats.",
            "Which sampling approach best reduces deliberate placement bias?",
            listOf("Place every quadrat where the grass looks densest", "Use random coordinates within the defined sampling area", "Choose only sites beside the footpath"),
            1,
            "Random placement reduces selection bias. A suitable number of quadrats and a representative sampling frame are still needed, especially when organisms are clustered."
        )
        "bio-coordination" -> TopicScenario(
            "After a long football practice on a hot afternoon, a student loses water through sweating. Blood osmolarity rises and the student becomes thirsty.",
            "Which hormonal response most directly helps reduce further water loss?",
            listOf(
                "ADH release increases water permeability in kidney collecting ducts, so more water is reabsorbed.",
                "Insulin release increases glucose uptake and makes the kidneys excrete more water.",
                "Thyroxine lowers metabolic rate and stops sweating completely."
            ),
            0,
            "Hypothalamic osmoreceptors detect the rise in blood osmolarity. The posterior pituitary releases more ADH, which increases the water permeability of kidney collecting ducts. More water is reabsorbed, urine volume falls and urine becomes more concentrated. Thirst also encourages water intake. As water balance is restored, the stimulus for ADH release decreases through negative feedback."
        )
        "bio-support" -> TopicScenario(
            "A bean seedling is placed horizontally in a dark, ventilated box. After several days, its root curves downwards while its shoot curves upwards.",
            "Which explanation best accounts for the opposite growth directions?",
            listOf(
                "The root shows positive gravitropism and the shoot shows negative gravitropism; both responses involve directional growth.",
                "Both organs show positive phototropism because gravity is a form of light.",
                "The whole seedling moves by positive taxis, as a motile animal would."
            ),
            0,
            "Gravity is the stimulus. Auxin becomes redistributed towards the lower side of each horizontal organ. In shoots, auxin generally promotes cell elongation, so the lower side grows faster and the shoot bends upwards (negative gravitropism). Roots are more sensitive to auxin: the higher concentration on the lower side inhibits elongation there, so the upper side grows faster and the root bends downwards (positive gravitropism). The apical meristems supply dividing cells; the elongation zones lengthen the organs. These are directional growth responses, not taxis. The dark box removes directional light as the explanation. The model is a simplified account; species, organ age and auxin concentration affect the response.",
            title = "Root and shoot gravitropism",
            syllabusObjectiveIds = listOf("jamb-bio-b6-o4", "jamb-bio-b6-o5"),
            distractorExplanations = mapOf(
                1 to "Gravity is not a form of light. Phototropism is a directional growth response to light, whereas the seedling in this dark box is responding to gravity.",
                2 to "Taxis is directional locomotion of a whole motile cell or organism. A rooted seedling does not swim or move bodily from place to place; its organs bend through differential growth."
            )
        )
        "bio-growth" -> TopicScenario(
            "At a school nursery, two groups of 40 viable bean seeds are kept at the same suitable temperature. Group A is in moist, aerated soil; Group B is in waterlogged soil. After five days, 34 of Group A and 6 of Group B show radicle emergence. In a separate matched-seedling comparison, watering raises fresh mass, but dry mass measured after matched samples are dried to constant mass is unchanged. In another tray, bean cotyledons are lifted above the soil by hypocotyl elongation, while maize cotyledons remain below the soil as the epicotyl elongates.",
            "Which interpretation is most scientifically defensible?",
            listOf(
                "Group A had 85% germination and Group B 15%; waterlogging restricts oxygen diffusion; bean is epigeal and maize is hypogeal; water uptake alone does not establish biological growth when dry mass is unchanged.",
                "Group A had 15% germination and Group B 85%; waterlogging supplies extra oxygen; bean is hypogeal and maize is epigeal; increased fresh mass alone proves growth.",
                "Both groups germinated equally; radicle emergence is fertilisation; cotyledon position is unrelated to the elongating embryonic axis."
            ),
            0,
            "Group A germinated 34/40 = 85%; Group B germinated 6/40 = 15%. Water fills soil air spaces and slows oxygen diffusion to the seed, limiting aerobic respiration. Bean is epigeal because hypocotyl elongation carries its cotyledons above the soil; maize is hypogeal because epicotyl elongation leaves its cotyledons below the soil. Water uptake can raise fresh mass without increasing dry mass or accumulated cell material, so a temporary hydration change alone is not evidence of biological growth.",
            title = "Seed germination and early growth investigation",
            syllabusObjectiveIds = listOf("jamb-bio-b8-o1", "jamb-bio-b8-o2", "jamb-bio-b8-o3", "jamb-bio-b8-o4"),
            distractorExplanations = mapOf(
                1 to "The counts are reversed: 34/40 is 85% and 6/40 is 15%. Waterlogging restricts rather than supplies oxygen; bean is epigeal and maize is hypogeal. Fresh mass can rise through water uptake without a corresponding increase in dry matter.",
                2 to "The germination counts are different. Radicle emergence marks the beginning of germination, not fertilisation, which is fusion of gametes. Cotyledon position and the elongating hypocotyl or epicotyl distinguish epigeal from hypogeal germination."
            )
        )
        "bio-reproduction" -> TopicScenario(
            "A horticulture student is crossing two hibiscus plants to combine a desirable flower colour from one parent with disease tolerance from another. The selected recipient flower is bisexual and has not yet shed its pollen.",
            "Which sequence best prevents unwanted self-pollination and helps ensure that pollen from the chosen donor is used?",
            listOf(
                "Remove the anthers before they shed pollen, cover the flower, apply donor pollen to the receptive stigma, then cover and label it again.",
                "Remove the stigma, leave the anthers in place, and pour water over the flower after it opens.",
                "Transfer pollen to the ovary before the flower opens and leave the stigma uncovered."
            ),
            0,
            "The correct sequence is emasculation, bagging, controlled pollination, rebagging and tagging. Emasculation removes the recipient flower's anthers before dehiscence; bagging prevents foreign pollen from reaching the stigma. When the receptive stigma is ready to receive pollen, pollen from the selected donor is applied, then the flower is rebagged, tagged and labelled. Pollination is pollen transfer, not fertilisation: compatible pollen must still germinate, form a pollen tube and deliver male gametes to the ovule. Cross-pollination between plants of the same species can increase genetic variation and may reduce inbreeding, although it does not guarantee that every offspring is superior. A suitable control flower can be left unpollinated or allowed to self-pollinate, depending on the investigation.",
            title = "Controlled cross-pollination",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o4", "jamb-bio-b7-o5"),
            distractorExplanations = mapOf(
                1 to "Removing the stigma prevents pollen reception, while leaving the anthers in place allows self-pollination. Water cannot replace controlled transfer of viable pollen to a receptive stigma.",
                2 to "Pollen is deposited on the stigma, not directly into the ovary. Pollination occurs before pollen germination and pollen-tube growth; fertilisation takes place later inside the ovule."
            )
        )
        "bio-heredity" -> TopicScenario(
            "Two heterozygous tall pea plants (Tt) are crossed. Tallness is dominant over shortness in this simplified single-gene model.",
            "What phenotypic ratio is expected among a large number of offspring?",
            listOf("1 tall : 1 short", "3 tall : 1 short", "All short"),
            1,
            "Tt × Tt produces TT, Tt, Tt and tt in the expected 1:2:1 genotype ratio. Three genotypes express the dominant tall phenotype for every one short."
        )
        "bio-ecology-factors" -> TopicScenario(
            "A biology class surveys mangrove seedlings at three stations along an estuary. Mean salinity readings are 5, 18 and 30 parts per thousand; the corresponding seedling densities are 16, 9 and 2 plants per square metre. The class sampled each station once, and substrate and tidal exposure also differed.",
            "Which conclusion is most scientifically defensible from these observations?",
            listOf(
                "The data prove salinity alone determines mangrove seedling distribution.",
                "The seedlings deliberately move towards water with lower salt concentration.",
                "Seedling density is lower at the more saline stations in this sample, but other habitat differences and limited sampling prevent a causal conclusion."
            ),
            2,
            "The observations show an association: stations with higher measured salinity had lower seedling density in this small survey. They do not prove that salinity alone caused the pattern because substrate and tidal exposure also differed and each station was sampled only once. A stronger investigation would use replicated quadrats and transects, record salinity at a consistent tidal stage, measure substrate and light, and compare several locations or dates. Salinity can affect water potential and ion balance, but the tolerance of the particular mangrove species and other interacting factors must be considered."
        )
        "bio-biomes" -> TopicScenario(
            "A field team follows an inland transect from wetter central Nigeria towards the far north. Site A has a relatively long wet season, taller grasses and more developed woody cover. Site B has a shorter wet season, shorter grasses and widely spaced drought-tolerant trees. Site C has low, unreliable rainfall and sparse vegetation near the Lake Chad region.",
            "Which site is most consistent with the Sudan savanna?",
            listOf(
                "Site A, because the longest wet season and taller grasses identify the drier northern savanna.",
                "Site B, because its shorter wet season and more open drought-tolerant vegetation fit Sudan savanna.",
                "Site C, because sparse vegetation and low unreliable rainfall identify the humid tropical rainforest."
            ),
            1,
            "Site B is most consistent with Sudan savanna: it is generally drier than Guinea savanna, has a shorter rainy season and commonly supports shorter grasses with more widely spaced woody plants. Site A is more consistent with a wetter Guinea savanna belt. Site C is closer to the semi-arid Sahel transition, not tropical rainforest. This is a broad regional interpretation; confirm it with mapped location and field evidence, because rainfall, soil, fire, grazing and land use create gradual transitions."
        )
        "bio-habitats" -> TopicScenario(
            "A class compares grass cover in a school field. Five randomly placed 0.25 m² quadrats contain 12, 9, 15, 8 and 11 grass tussocks. A second zone is sampled using the same method.",
            "Which approach gives the most defensible comparison of plant density between the two zones?",
            listOf(
                "Compare the mean count per quadrat after using the same quadrat area and random placement in both zones.",
                "Choose the five densest-looking points in each zone and compare the largest counts.",
                "Use a different quadrat size in each zone and compare the raw totals without adjustment."
            ),
            0,
            "The mean count is (12 + 9 + 15 + 8 + 11) ÷ 5 = 11 plants per 0.25 m². Estimated density is 11 ÷ 0.25 = 44 plants m⁻². A fair comparison uses the same quadrat area, consistent counting rules, adequate replication and random or systematic placement. Selecting only dense-looking points creates placement bias; unequal quadrat areas make raw totals incomparable."
        )
        "bio-interactions" -> TopicScenario(
            "After heavy rain, a farm beside a stream has recently lost much of its vegetation cover. The stream's nitrate concentration rises, and a nearby field contains leguminous crops with root nodules.",
            "Which explanation best connects the observations to ecosystem processes?",
            listOf(
                "Runoff can carry soil nutrients into the stream; Rhizobium in legume root nodules can fix atmospheric nitrogen into biologically available compounds.",
                "Condensation converts soil nitrate into oxygen, while legumes absorb nitrogen gas directly through their leaves.",
                "Rainfall stops nitrogen cycling, and root nodules prevent bacteria from interacting with plants."
            ),
            0,
            "Heavy rainfall can increase surface runoff from exposed soil and transport dissolved nitrate into nearby water. Symbiotic Rhizobium bacteria in legume root nodules fix atmospheric nitrogen into ammonia or related compounds. The plant supplies carbohydrates and a protected environment. This observation does not prove the legumes caused the stream's nitrate rise; runoff, fertiliser use, soil condition and sampling time require investigation."
        )
        "bio-evolution-theory" -> TopicScenario(
            "A bacterial population contains inherited variation. Before treatment, a small proportion of cells carry a heritable variant that makes them less susceptible to an antibiotic. The antibiotic is then used against the population.",
            "Which explanation best describes why the resistant variant becomes more common over successive generations?",
            listOf(
                "The antibiotic teaches every bacterium to develop the mutation it needs.",
                "More susceptible bacteria are removed, while resistant variants survive and reproduce, changing variant frequency in the population.",
                "Every surviving bacterium becomes genetically identical as soon as treatment begins."
            ),
            1,
            "The population already contains heritable variation, or new variants may arise by mutation without being directed by need. The antibiotic creates a selection pressure: susceptible bacteria are less likely to survive and reproduce, while resistant variants contribute more offspring. Their inherited variant therefore becomes more common over generations. The antibiotic does not cause each bacterium to deliberately adapt, and an individual cell does not evolve genetically during its lifetime."
        )
        "bio-evolution-evidence" -> TopicScenario(
            "A conservation team compares an island lizard with a mainland population. Their body colours differ, but detailed forelimb examinations show the same underlying bone arrangement and several DNA sequences are closely similar.",
            "Which conclusion is best supported by the combined observations?",
            listOf(
                "The colour difference proves that the populations have no common ancestry.",
                "Living on nearby islands proves that the lizards are the same species.",
                "Homologous limb structure and DNA similarity support common ancestry; colour differences may reflect later adaptation, but do not identify a direct ancestor."
            ),
            2,
            "A shared underlying limb-bone pattern is evidence of homology, while similar DNA sequences provide an independent molecular line of evidence. Together they support a close evolutionary relationship or common ancestry. Colour differences may have evolved under different environmental pressures. These observations do not, by themselves, prove that one present-day population is the direct ancestor of the other or settle every species-boundary question."
        )
        "chem-separation" -> TopicScenario(
            "A dry mixture contains sand and sodium chloride. A student must recover both substances.",
            "Which sequence is appropriate?",
            listOf("Add water, filter, then crystallise the filtrate", "Use a magnet, then distil both solids", "Heat the dry mixture until both solids vaporise"),
            0,
            "Sodium chloride dissolves in water while sand remains insoluble. Filtration separates sand; evaporation or crystallisation recovers the salt from the filtrate."
        )
        "chem-rates" -> TopicScenario(
            "Equal masses of the same carbonate react with equal acid concentrations. One carbonate sample is powdered and the other is made of large chips.",
            "Why is the powdered sample expected to react faster?",
            listOf("It has a greater exposed surface area for effective collisions", "It has a greater total mass", "It changes the identity of the acid"),
            0,
            "Powdering increases the exposed surface area. More acid particles can collide with the solid surface per unit time, increasing the reaction rate."
        )
        "chem-equilibrium" -> TopicScenario(
            "The Haber equilibrium is N₂(g) + 3H₂(g) ⇌ 2NH₃(g). The system is at equilibrium and temperature is held constant.",
            "What is the expected effect of increasing pressure?",
            listOf("Equilibrium shifts towards ammonia, the side with fewer gas molecules", "Equilibrium shifts towards nitrogen and hydrogen", "The equilibrium constant increases automatically"),
            0,
            "There are four moles of gaseous reactants and two moles of gaseous product in the balanced equation. Higher pressure favours the side with fewer gas molecules. At constant temperature, K does not change."
        )
        "chem-acids-bases" -> TopicScenario(
            "A student adds a measured volume of dilute sodium hydroxide to a known volume of dilute hydrochloric acid.",
            "Which evidence best indicates that the equivalence point has been reached in a suitable indicator titration?",
            listOf("A persistent indicator colour change near the endpoint", "The solution becomes cloudy in every acid-base reaction", "The burette reading reaches exactly 50 cm³"),
            0,
            "The endpoint is detected by a suitable indicator colour change. It should be close to the equivalence point; the titre volume depends on concentrations and stoichiometry."
        )
        "phy-motion" -> TopicScenario(
            "A car travels on a straight, level road. The driver brakes and the car slows with approximately constant deceleration.",
            "If the initial speed is doubled while the deceleration magnitude stays the same, what happens to the stopping distance in the ideal model?",
            listOf("It doubles", "It becomes four times as large", "It remains unchanged"),
            1,
            "From v² = u² + 2as with final speed zero, stopping distance is proportional to u² for fixed deceleration. Doubling u gives four times the distance."
        )
        "phy-refraction" -> TopicScenario(
            "A narrow ray of light passes from air into a transparent glass block at an angle other than 0° to the normal.",
            "Which direction does the refracted ray bend?",
            listOf("Towards the normal because glass has a higher refractive index", "Away from the normal because glass is denser", "It always continues undeviated"),
            0,
            "Light entering a medium with higher refractive index slows and bends towards the normal. At normal incidence its direction is unchanged, although its speed and wavelength change."
        )
        "phy-current-electricity" -> TopicScenario(
            "Two identical resistors are connected in parallel to an ideal battery. The student adds a third identical resistor in parallel.",
            "What happens to the equivalent resistance of the network?",
            listOf("It decreases", "It increases", "It remains equal to one resistor"),
            0,
            "Adding another parallel branch increases total conductance, so equivalent resistance decreases. The ideal battery voltage across each branch remains the same."
        )
        "phy-pressure" -> TopicScenario(
            "A sharp knife and a blunt knife are pushed with the same perpendicular force against similar material.",
            "Why does the sharp edge usually cut more easily?",
            listOf("Its smaller contact area produces greater pressure", "Its larger mass produces less pressure", "Pressure is independent of contact area"),
            0,
            "Pressure is force per unit area, p = F/A. With the same force, a smaller contact area produces a greater pressure."
        )
        else -> null
    }

    fun findAll(id: String): List<TopicScenario> {
        val first = find(id) ?: return emptyList()
        if (id == "bio-excretion") return listOf(
            first,
            TopicScenario(
                "A biology class compares a freshwater Paramecium, an earthworm and a grasshopper. The grasshopper's excretory tubules collect nitrogenous wastes from the haemolymph and empty them into the gut.",
                "Which structure performs this function in the grasshopper?",
                listOf("Flame cells", "Malpighian tubules", "Contractile vacuoles"),
                1,
                "Malpighian tubules remove nitrogenous wastes and ions from insect haemolymph. Water and useful salts can be reabsorbed in the hindgut, and nitrogen is commonly eliminated as uric acid. Flame cells occur in flatworms, while contractile vacuoles in many freshwater protists mainly expel excess water.",
                title = "Excretory structures across organisms",
                syllabusObjectiveIds = listOf("jamb-bio-b5-o2"),
                distractorExplanations = mapOf(
                    0 to "Flame cells are components of protonephridia in flatworms. They are not the excretory tubules of insects.",
                    2 to "Contractile vacuoles expel excess water from many freshwater protists. The grasshopper uses Malpighian tubules to remove wastes from haemolymph."
                )
            ),
            TopicScenario(
                "A laboratory tests fluid entering and leaving a healthy nephron. Glucose is present in the initial filtrate but is normally absent from final urine when blood glucose is within the normal range.",
                "Which process best explains the disappearance of filtered glucose from the tubule fluid?",
                listOf("Selective reabsorption, mainly in the proximal convoluted tubule", "Ultrafiltration of glucose back into glomerular capillaries", "Storage of glucose in the urinary bladder"),
                0,
                "Small glucose molecules pass into glomerular filtrate during ultrafiltration. In a healthy kidney, nearly all filtered glucose is normally reabsorbed in the proximal convoluted tubule by carrier-mediated transport, including sodium-glucose cotransport. Reabsorption returns glucose to the blood; it is not filtration in the reverse direction or storage in the bladder.",
                title = "Selective reabsorption in the nephron",
                syllabusObjectiveIds = listOf("jamb-bio-b5-o3"),
                distractorExplanations = mapOf(
                    1 to "Ultrafiltration moves water and small solutes from glomerular blood into Bowman's capsule. The return of useful glucose from the tubule to the blood is selective reabsorption.",
                    2 to "The urinary bladder stores urine after it leaves the kidneys. It does not recover glucose from the nephron; reabsorption occurs along renal tubules, especially the proximal convoluted tubule."
                )
            ),
            TopicScenario(
                "During a practical, a learner compares the gases and water vapour leaving a person's lungs with the fluid released by sweat glands during exercise.",
                "Which statement correctly identifies excretory products removed by the lungs and skin?",
                listOf("The lungs remove carbon dioxide and water vapour; the skin removes water, salts and small amounts of urea in sweat.", "The lungs remove urea while the skin removes carbon dioxide from blood.", "Both organs remove only undigested food residues."),
                0,
                "Carbon dioxide is produced by cellular respiration and transported to the lungs for excretion; water vapour also leaves in exhaled air. Sweat contains mainly water and salts, with small quantities of urea. The kidneys remain the main route for removing urea in mammals.",
                title = "Lungs and skin as excretory organs",
                syllabusObjectiveIds = listOf("jamb-bio-b5-o4"),
                distractorExplanations = mapOf(
                    1 to "The lungs excrete carbon dioxide and water vapour, not urea as their principal nitrogenous waste. Sweat contains water and salts and may contain a small amount of urea.",
                    2 to "Undigested food is removed by egestion through the alimentary canal. The lungs and skin remove metabolic products or excess substances."
                )
            ),
            TopicScenario(
                "A local materials study records latex from rubber trees, tannins from some bark and resins from certain plants. The students compare their uses in manufacturing and processing.",
                "Which conclusion best explains the economic importance of these plant products?",
                listOf("Some plant waste or stored products are useful raw materials, such as latex for rubber and tannins for leather processing.", "All plant excretory products are poisonous and have no commercial use.", "Plant products become economically useful only after conversion into animal wastes."),
                0,
                "Plants may store or release metabolic products such as latex, tannins, resins and gums. People use some of these materials in rubber manufacture, leather tanning, varnishes, adhesives, foods and other industries. Their usefulness does not mean that every plant excretory product is harmless; some compounds, including certain alkaloids, are biologically active or toxic.",
                title = "Economic uses of plant products",
                syllabusObjectiveIds = listOf("jamb-bio-b5-o5"),
                distractorExplanations = mapOf(
                    1 to "Some plant products are toxic, but others have established commercial uses. Latex, tannins, resins and gums are examples of useful plant-derived materials.",
                    2 to "Plant products are obtained from plant tissues or secretions; they do not need to pass through animals to become useful."
                )
            )
        )
        if (id == "bio-reproduction") return listOf(
            first,
            TopicScenario(
                "A horticulture laboratory produces new banana plants from small pieces of tissue taken from one selected parent plant. The plantlets show very similar inherited characteristics, and no pollen or ovules are involved.",
                "Why is this process classified as asexual reproduction?",
                listOf(
                    "New plants arise without fusion of male and female gametes.",
                    "Two gametes fuse inside each tissue-culture vessel.",
                    "The number of new plants determines whether reproduction is sexual."
                ),
                0,
                "Asexual reproduction is defined by the absence of gamete fusion. In tissue culture, cells or small tissue pieces from a parent plant are grown under sterile, nutrient-controlled conditions to regenerate plantlets. The plantlets are usually genetically very similar to the source plant, although mutations or culture-related variation can occur. The defining criterion is the developmental origin without fertilisation, not the number of offspring or the use of laboratory equipment.",
                title = "Clonal propagation and the definition of asexual reproduction",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o1"),
                distractorExplanations = mapOf(
                    1 to "Gamete fusion is the defining event of sexual reproduction. Tissue culture regenerates plants from somatic or meristematic cells without fertilisation.",
                    2 to "The size of an offspring group does not define sexual or asexual reproduction. The decisive distinction is whether male and female gametes fuse."
                )
            ),
            TopicScenario(
                "A student compares two laboratory cultures. In culture P, one Paramecium cell divides across its transverse axis into two similar-sized cells. In culture Q, a small outgrowth develops on a yeast cell and later separates.",
                "Which interpretation correctly identifies the two reproductive processes?",
                listOf(
                    "P is transverse binary fission; Q is budding, and neither requires gamete fusion.",
                    "P is budding; Q is binary fission, and both require fertilisation.",
                    "Both are forms of sexual reproduction because each produces two cells."
                ),
                0,
                "Paramecium commonly reproduces asexually by transverse binary fission: its cell divides into two broadly similar daughter individuals. Yeast commonly reproduces asexually by budding: a smaller outgrowth receives a daughter nucleus and grows before it detaches. The key distinction is the pattern of division, not merely the number of resulting cells. Neither process involves fusion of male and female gametes.",
                title = "Fission and budding under the microscope",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o1"),
                distractorExplanations = mapOf(
                    1 to "The processes have been reversed. Paramecium divides transversely by binary fission, while yeast forms a smaller bud. Neither process requires fertilisation.",
                    2 to "The appearance of two cells does not make a process sexual. Sexual reproduction is defined by gamete fusion; these examples are asexual cell-division processes."
                )
            ),
            TopicScenario(
                "A farmer wants to multiply a selected potato variety. The planting material is cut into pieces, and each piece is checked for a visible eye before planting.",
                "Why must each planted piece contain a healthy eye?",
                listOf(
                    "The eye is a bud on a modified stem and can grow into a new shoot.",
                    "The eye is a root hair that absorbs extra mineral salts.",
                    "The eye is a seed containing a fertilised embryo."
                ),
                0,
                "A potato tuber is a modified underground stem. Its eyes are buds, usually associated with nodes, and a viable bud can produce a new shoot. A tuber piece without a viable eye may fail to establish a shoot. This is natural vegetative propagation, so offspring are usually genetically similar to the parent variety and can also inherit pathogens carried in the planting material.",
                title = "Selecting potato tuber planting pieces",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o2"),
                distractorExplanations = mapOf(
                    1 to "Root hairs are microscopic extensions of root epidermal cells. Potato eyes are visible buds on the tuber, which is a modified stem.",
                    2 to "A potato tuber is not a seed. It is a storage stem bearing buds; a seed develops from a fertilised ovule after sexual reproduction."
                )
            ),
            TopicScenario(
                "A citrus grower joins a shoot from a high-quality fruiting tree to a rooted citrus plant selected for tolerance of local soil conditions. The grower makes matching cuts and ties the parts firmly.",
                "Which condition is most important for the graft union to establish successfully?",
                listOf(
                    "Close alignment and contact between the cambial regions of compatible scion and rootstock.",
                    "Fusion of pollen from the scion with an ovule in the rootstock.",
                    "Removal of all vascular tissue from both parts before tying them together."
                ),
                0,
                "The scion is the shoot piece from the desired variety; the rootstock is the rooted plant that may contribute vigour, soil tolerance or disease resistance. The cambial regions must be brought into close contact so that new vascular tissues can bridge the graft union. Grafting is artificial vegetative propagation, not sexual reproduction: no gametes fuse and no hybrid embryo forms.",
                title = "Grafting a citrus scion onto a selected rootstock",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o3"),
                distractorExplanations = mapOf(
                    1 to "Pollen and ovule fusion is fertilisation in sexual reproduction. Grafting joins vegetative tissues and depends on tissue compatibility and cambial contact.",
                    2 to "Xylem and phloem continuity must eventually be re-established across the union. Removing all vascular tissue would prevent the joined parts from functioning as one plant."
                )
            ),
            TopicScenario(
                "A learner observes a flower with a sticky stigma, a style leading to the ovary, and ovules enclosed inside the ovary. A compatible pollen grain lands on the stigma.",
                "Which sequence correctly describes the events leading to fertilisation?",
                listOf(
                    "The pollen grain germinates on the stigma; a pollen tube grows through the style towards an ovule, where male gametes are delivered.",
                    "The pollen grain enters the ovary first, then grows a tube outwards to the stigma.",
                    "The pollen grain itself becomes the embryo and the ovule becomes the fruit."
                ),
                0,
                "Pollination is the transfer of pollen to a receptive stigma. A compatible pollen grain hydrates and germinates, forming a pollen tube that grows through the style towards the ovary and an ovule. The tube delivers two male gametes into the embryo sac. In angiosperms, one male gamete fuses with the egg to form a diploid zygote, while the other fuses with the polar nuclei or secondary nucleus to form the usually triploid primary endosperm nucleus. The ovule later develops into a seed and the ovary commonly develops into a fruit.",
                title = "From pollination to double fertilisation",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o4", "jamb-bio-b7-o9"),
                distractorExplanations = mapOf(
                    1 to "The normal route is from stigma through the style towards the ovary and ovule. Pollen does not enter the ovary before germinating on the stigma.",
                    2 to "The embryo develops from the zygote formed by fusion of a male gamete and the egg. The ovule develops into a seed; the ovary commonly develops into the fruit."
                )
            ),
            TopicScenario(
                "A biology class cuts across a tomato ovary and observes several ovules attached to a central column within a compound ovary. After fertilisation, the ovules develop while the ovary enlarges.",
                "Which statement correctly links the placentation observed with the later structures?",
                listOf(
                    "Axile placentation is present; fertilised ovules develop into seeds and the ovary develops into the fruit.",
                    "Basal placentation is present; the ovules develop into petals and the ovary becomes a root.",
                    "Parietal placentation is present; the ovary develops into pollen grains."
                ),
                0,
                "In axile placentation, ovules are attached to a central axis in a multilocular ovary, as in tomato. After fertilisation, each ovule generally develops into a seed, while the ovary wall contributes to the fruit wall (pericarp). Fruit classification also depends on floral origin and tissue participation: a simple fruit develops from one ovary of one flower, an aggregate fruit from several free carpels of one flower, and a multiple fruit from the ovaries of an inflorescence. Pineapple is a familiar multiple fruit.",
                title = "Placentation and the fate of the ovary",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o6"),
                distractorExplanations = mapOf(
                    1 to "Basal placentation has ovules attached near the base of the ovary, not to a central axis. Ovules do not become petals; fertilised ovules develop into seeds.",
                    2 to "Parietal placentation has ovules attached to the inner ovary wall. Pollen grains form in anthers; the ovary does not produce pollen."
                )
            ),
            TopicScenario(
                "A mammalian reproductive-system model labels the testes, seminiferous tubules, ovaries, oviducts and uterus. A learner is asked to match each organ with its main reproductive function.",
                "Which set of organ-function matches is correct?",
                listOf(
                    "Testes produce sperm and testosterone; ovaries produce ova and ovarian hormones; the oviduct is the usual site of fertilisation; the uterus supports implantation and development.",
                    "Testes produce ova; ovaries store urine; fertilisation normally occurs in the vagina; the uterus produces sperm.",
                    "Testes produce sperm; ovaries produce sperm; the uterus is the usual site of fertilisation; the oviduct supports implantation."
                ),
                0,
                "The testes contain seminiferous tubules where sperm are produced by spermatogenesis, while Leydig cells secrete testosterone. Ovarian follicles support oocyte development and secrete oestrogens; the corpus luteum secretes progesterone after ovulation. Fertilisation normally occurs in the oviduct, commonly its ampullary region. The blastocyst later implants in the endometrium of the uterus, where embryonic and fetal development proceeds. The scrotum helps maintain the testes below core body temperature, supporting normal spermatogenesis.",
                title = "Testes: sperm production and testosterone",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o7", "jamb-bio-b7-o8"),
                distractorExplanations = mapOf(
                    1 to "The testes do not produce ova, and the ovaries do not store urine. Fertilisation normally occurs in the oviduct, not the vagina; sperm are produced in the testes.",
                    2 to "The uterus is the usual site of implantation and development, not fertilisation. Ovaries do not produce sperm; the oviduct is the usual site where sperm and oocyte meet."
                )
            ),
            TopicScenario(
                "A couple discusses pregnancy planning with a clinician. They ask about folic acid and antenatal care, avoiding alcohol and unsafe drug exposure, IVF after infertility, and contraception after completing their family.",
                "Which statement correctly combines the purposes and limits of these reproductive-health measures?",
                listOf(
                    "Folate reduces the risk of neural-tube defects; antenatal care monitors maternal and fetal health; IVF involves laboratory fertilisation followed by embryo transfer; condoms can reduce STI transmission while contraception helps prevent pregnancy.",
                    "Folate prevents every congenital condition; IVF means the fetus develops entirely in a laboratory; and antenatal care is unnecessary after a positive pregnancy test.",
                    "Alcohol is harmless before pregnancy is visible; IVF is the same as placing sperm in the uterus; and contraception has no role after childbirth."
                ),
                0,
                "Folate is needed for DNA synthesis and normal cell division; adequate folic-acid intake before conception and in early pregnancy reduces the risk of neural-tube defects, although it does not prevent every congenital condition. Antenatal care monitors maternal and fetal health, supports appropriate screening and identifies conditions needing treatment. Avoiding alcohol reduces the risk of fetal alcohol spectrum disorders, and infections or harmful drugs may affect embryonic and fetal development. In IVF, eggs are collected and fertilised with sperm in a laboratory; an embryo is cultured briefly and transferred to the uterus, where development continues. Contraceptive methods work in different ways: condoms form a barrier and also reduce transmission of many STIs, while hormonal methods may suppress ovulation or alter cervical mucus. No method except abstinence is completely effective, and IVF does not guarantee pregnancy or a healthy birth.",
                title = "Maternal health and assisted reproduction",
                syllabusObjectiveIds = listOf("jamb-bio-b7-o10", "jamb-bio-b7-o11"),
                distractorExplanations = mapOf(
                    1 to "Folate reduces a specific risk but cannot prevent all congenital conditions. IVF embryos are transferred to the uterus; gestation does not normally take place entirely in a laboratory, and antenatal care remains useful throughout pregnancy.",
                    2 to "Alcohol can affect development before pregnancy is recognised. IVF involves fertilisation outside the body, whereas artificial insemination places sperm into the reproductive tract. Contraception can still be relevant after childbirth when pregnancy is not desired."
                )
            )
        )
        if (id == "bio-respiration") return listOf(
            first,
            TopicScenario(
                "A student places germinating seeds in a respirometer chamber. Soda lime is kept separate from the seeds but inside the chamber. A capillary marker moves towards the seed chamber, while an equal-volume glass-bead control remains nearly stationary at constant temperature.",
                "What does the marker movement most directly indicate in this arrangement?",
                listOf(
                    "Oxygen uptake by the seeds, because the carbon dioxide produced is absorbed by soda lime.",
                    "Carbon dioxide release alone, because soda lime increases the gas volume.",
                    "Heat production, because the marker is a thermometer."
                ),
                0,
                "Germinating seeds use oxygen during aerobic respiration. Soda lime absorbs the carbon dioxide they produce, so the gas volume and pressure in the chamber fall and the marker moves towards the chamber. The inert-bead control helps identify movement caused by temperature or atmospheric-pressure changes. The inference is valid only if the apparatus is airtight and temperature is controlled.",
                title = "Interpreting a seed respirometer",
                syllabusObjectiveIds = listOf("jamb-bio-b4-o3", "jamb-bio-b4-o6"),
                distractorExplanations = mapOf(
                    1 to "Soda lime absorbs carbon dioxide rather than increasing gas volume. With carbon dioxide removed, the decrease in gas volume is mainly due to oxygen uptake.",
                    2 to "A capillary marker in a respirometer indicates gas-volume or pressure change; it is not a thermometer and cannot directly measure heat production."
                )
            ),
            TopicScenario(
                "During a dry period, a crop leaf loses water. Abscisic-acid signalling increases, potassium ions leave the guard cells and water follows by osmosis. The guard cells become less turgid and the stomatal pore narrows.",
                "Which mechanism explains the closure of the stomatal pore?",
                listOf(
                    "Solute loss raises guard-cell water potential, water leaves by osmosis and guard-cell turgor falls.",
                    "Potassium uptake lowers guard-cell water potential, drawing in water and opening the pore.",
                    "The stomatal pore closes because the epidermal cell walls become lignified within minutes."
                ),
                0,
                "Guard cells regulate stomatal aperture by changing their solute content and turgor. During water stress, abscisic acid promotes ion efflux; water leaves by osmosis, the guard cells become flaccid and the pore closes. This reduces water loss but also restricts carbon-dioxide entry for photosynthesis. The mechanism is a reversible change in cell turgor, not rapid lignification.",
                title = "Stomatal control during crop water stress",
                syllabusObjectiveIds = listOf("jamb-bio-b4-o4", "jamb-bio-b4-o5", "jamb-bio-b4-o6"),
                distractorExplanations = mapOf(
                    1 to "Potassium uptake lowers guard-cell water potential and draws water in, making the cells turgid and tending to open the pore; it is the reverse of the drought response described.",
                    2 to "Stomatal closure is controlled by ion movement and osmosis in guard cells. Rapid lignification of epidermal walls is not the normal mechanism."
                )
            ),
            TopicScenario(
                "A runner completes a short, intense sprint. The oxygen delivery to some working muscle fibres cannot meet their immediate ATP demand. Pyruvate is reduced to lactate, allowing NAD to be regenerated so glycolysis can continue.",
                "Which statement best describes the pathway and its energy consequence?",
                listOf(
                    "Lactate formation allows glycolysis to continue, but the net ATP yield per glucose remains low.",
                    "The muscle produces ethanol and carbon dioxide and gains the same ATP yield as aerobic respiration.",
                    "Oxygen is produced as the final product and replaces ATP as the cell’s energy carrier."
                ),
                0,
                "When oxygen delivery is insufficient for demand, skeletal muscle can reduce pyruvate to lactate. This regenerates NAD for glycolysis, which yields a net two ATP per glucose. It allows short-term ATP production but is much less efficient than aerobic respiration. Lactate can be transported and metabolised during recovery; it is not the same product as yeast alcoholic fermentation.",
                title = "Oxygen limitation during a sprint",
                syllabusObjectiveIds = listOf("jamb-bio-b4-o1", "jamb-bio-b4-o7", "jamb-bio-b4-o8"),
                distractorExplanations = mapOf(
                    1 to "Ethanol and carbon dioxide are products of alcoholic fermentation in yeast, not the usual anaerobic pathway in human skeletal muscle. Anaerobic glycolysis also yields far less ATP than aerobic respiration.",
                    2 to "Oxygen is consumed as the final electron acceptor in aerobic respiration; it is not produced by muscle fermentation. ATP remains the immediate energy carrier."
                )
            ),
            TopicScenario(
                "A learner traces aerobic glucose breakdown in a muscle cell. The teacher asks the learner to locate glycolysis, the Krebs cycle and the stage where oxygen is used in ATP production.",
                "Which summary is scientifically correct?",
                listOf(
                    "Glycolysis occurs in the cytosol; the Krebs cycle occurs in the mitochondrial matrix; oxygen accepts electrons at the end of the electron-transport chain.",
                    "Glycolysis and the Krebs cycle both occur in the nucleus, where oxygen is converted directly into glucose.",
                    "The Krebs cycle occurs in the cytosol and oxygen is used directly to split glucose during glycolysis."
                ),
                0,
                "Glycolysis occurs in the cytosol and converts glucose to pyruvate, yielding a net two ATP. In eukaryotic cells, pyruvate is converted to acetyl-CoA and enters the Krebs cycle in the mitochondrial matrix, where carbon dioxide and reduced coenzymes are produced. Electrons pass through the electron-transport chain on the inner mitochondrial membrane; oxygen is the final electron acceptor and water is formed. The stages are linked but occur in different locations.",
                title = "Tracing ATP production in aerobic respiration",
                syllabusObjectiveIds = listOf("jamb-bio-b4-o1", "jamb-bio-b4-o2", "jamb-bio-b4-o7"),
                distractorExplanations = mapOf(
                    1 to "Glycolysis is cytosolic and the Krebs cycle is mitochondrial in eukaryotic cells. The nucleus is not the site of these pathways, and oxygen is not converted into glucose.",
                    2 to "The Krebs cycle occurs in the mitochondrial matrix, not the cytosol. Glycolysis does not directly use oxygen; oxygen accepts electrons at the end of the electron-transport chain."
                )
            ),
            TopicScenario(
                "Two insulated flasks are prepared with equal masses of germinating seeds and boiled, cooled seeds. Both begin at the same temperature and contain thermometers. After a period, the living-seed flask shows a greater temperature rise.",
                "Which conclusion is best supported by the comparison?",
                listOf(
                    "Living germinating seeds release heat during respiration.",
                    "Boiled seeds respire faster because their cells are dead.",
                    "The temperature rise proves that photosynthesis is occurring in darkness."
                ),
                0,
                "Respiration transfers chemical energy from substrates to ATP and releases some energy as heat. A greater temperature rise in the insulated flask containing living germinating seeds, compared with a suitable non-living control, supports heat release during respiration. Insulation reduces heat loss, while equal starting temperatures and comparable flask arrangements improve the comparison. Heat loss, unequal seed masses and differences in water content remain possible limitations.",
                title = "Detecting heat released by germinating seeds",
                syllabusObjectiveIds = listOf("jamb-bio-b4-o1", "jamb-bio-b4-o3"),
                distractorExplanations = mapOf(
                    1 to "Boiling inactivates the seeds; living, actively respiring seeds are expected to release metabolic heat. The control is included to compare against non-respiring material.",
                    2 to "Photosynthesis requires light and is not the explanation for a temperature rise in this germination experiment. The result supports heat release during cellular respiration."
                )
            )
        )
        if (id != "bio-support") return listOf(first)
        return listOf(
            first,
            TopicScenario(
                "A learner observes an earthworm lengthening and shortening successive body segments as it moves through moist soil. The animal has no rigid internal skeleton.",
                "Which structure provides the resistance against which the earthworm's body-wall muscles work?",
                listOf(
                    "Fluid-filled coelom acting as a hydrostatic skeleton",
                    "Chitinous exoskeleton surrounding the body",
                    "Mineralised bony endoskeleton"
                ),
                0,
                "The coelomic fluid is nearly incompressible and acts as a hydrostatic skeleton. It provides internal support and resistance against which circular and longitudinal body-wall muscles act. Alternating contractions change segment length and diameter, while setae anchor parts of the body to the soil during movement.",
                title = "Hydrostatic support in an earthworm",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o1"),
                distractorExplanations = mapOf(
                    1 to "A chitin-containing exoskeleton is characteristic of arthropods such as insects and crabs. An earthworm is an annelid and uses a fluid-filled coelom with its body-wall muscles for hydrostatic support.",
                    2 to "A bony endoskeleton is characteristic of vertebrates. Earthworms do not have bones; their coelomic fluid provides the internal resistance needed for muscular movement."
                )
            ),
            TopicScenario(
                "A farmer compares a young green okra petiole that bends without snapping with a mature woody stem that resists bending. Microscopy shows different supporting tissues in the two samples.",
                "Which tissue is most closely associated with flexible support in the young, still-growing petiole?",
                listOf("Collenchyma with unevenly thickened primary walls", "Sclerenchyma with heavily lignified secondary walls", "Phloem sieve tubes specialised for translocation"),
                0,
                "Collenchyma is made of living cells with unevenly thickened primary walls, commonly rich in cellulose and pectin. It supports young stems and petioles while allowing continued growth. Sclerenchyma provides more rigid support through thick lignified secondary walls; sieve tubes transport assimilates.",
                title = "Flexible support in young plants",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o2"),
                distractorExplanations = mapOf(
                    1 to "Sclerenchyma is usually rigid because its cells develop thick, lignified secondary walls. It is important in strengthening mature parts, but it is not the best answer for flexible support in a growing petiole.",
                    2 to "Phloem sieve tubes are conducting cells that transport organic assimilates. Phloem fibres can provide support, but sieve tubes themselves are not the flexible supporting tissue described."
                )
            ),
            TopicScenario(
                "A learner compares transverse sections of a young dicot stem, a typical dicot root and a dorsiventral leaf before labelling the vascular and supporting tissues.",
                "Which combination best matches the usual distribution of these tissues?",
                listOf(
                    "Collenchyma may lie beneath the stem epidermis; dicot-root xylem is central; leaf xylem is generally towards the upper surface.",
                    "Root xylem is in the epidermis; leaf xylem is towards the lower surface; stem collenchyma forms the root cap.",
                    "Dicot-root vascular bundles are scattered; leaf phloem is always above xylem; collenchyma occurs only in the pith."
                ),
                0,
                "In many young dicot stems, subepidermal collenchyma resists bending. A typical dicot root has a central stele with central, often star-shaped xylem and phloem between its arms. In a typical dorsiventral leaf, xylem is on the adaxial (upper) side of the vascular bundle and phloem is generally towards the abaxial (lower) side. These are typical patterns; plant group and organ anatomy must be considered.",
                title = "Where supporting tissues occur",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o3"),
                distractorExplanations = mapOf(
                    1 to "The root epidermis does not contain the central xylem, and the root cap is a protective structure at the root tip. In a typical leaf, xylem is usually on the upper, not lower, side of the vascular bundle.",
                    2 to "Scattered vascular bundles are characteristic of many monocot stems, not a typical dicot root. In a dorsiventral leaf, xylem is usually above phloem; collenchyma is not restricted to the pith."
                )
            ),
            TopicScenario(
                "A climbing plant's tendril touches a thin support and coils around it. Nearby, a Mimosa leaflet folds after being touched by a hand.",
                "Which statement best distinguishes the two plant responses?",
                listOf(
                    "Tendril coiling is directional growth (thigmotropism); Mimosa folding is a nastic response (thigmonasty).",
                    "Both are taxis because the whole plant moves from one place to another.",
                    "Both are phototropism because touch changes the direction of incoming light."
                ),
                0,
                "A tendril's growth response is influenced by the direction of contact: differential growth causes it to curve around the support, so it is thigmotropism. Mimosa leaflet folding is a rapid nastic movement whose direction is not determined by the direction of touch; it is commonly described as thigmonasty. Neither response is taxis, which is locomotion of a whole motile organism or cell.",
                title = "Plant responses to touch",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o4"),
                distractorExplanations = mapOf(
                    1 to "Taxis describes directional locomotion by a motile cell or organism. The rooted plant does not move bodily from place to place; its tendril grows around the support and its leaflets change position.",
                    2 to "Phototropism is a growth response to light. The stimulus in this observation is contact, so the responses are thigmotropism and thigmonasty, not phototropism."
                )
            ),
            TopicScenario(
                "A student compares a crab's outer covering, the smooth tissue covering the ends of bones in a knee, and a human femur in a labelled specimen set.",
                "Which sequence correctly matches each structure with its main supporting material?",
                listOf(
                    "Crab cuticle — chitin; knee joint surface — cartilage; femur — mineralised bone matrix.",
                    "Crab cuticle — cellulose; knee joint surface — chitin; femur — keratin.",
                    "Crab cuticle — bone; knee joint surface — sclerenchyma; femur — cartilage."
                ),
                0,
                "Arthropod cuticle contains chitin, a tough structural polysaccharide. Articular cartilage contains chondrocytes in an extracellular matrix and provides a smooth, compressible surface at the ends of bones. Bone is a living connective tissue whose collagen-rich matrix is mineralised mainly with calcium-phosphate salts, giving it rigidity.",
                title = "Chitin, cartilage and bone",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o6"),
                distractorExplanations = mapOf(
                    1 to "Cellulose is the principal structural polysaccharide in plant cell walls, not crab cuticle. Articular cartilage is not chitin, and keratin is a protein found in structures such as hair and nails rather than the main matrix of a femur.",
                    2 to "A crab has a chitin-containing exoskeleton, not a bony skeleton. Cartilage is animal connective tissue, not plant sclerenchyma, and a femur is bone rather than cartilage."
                )
            ),
            TopicScenario(
                "During a school practical, a learner labels a mammalian skeleton: skull, vertebral column, ribs, sternum, pectoral girdle, pelvic girdle, humerus and femur.",
                "Which description correctly explains the organisation of the axial and appendicular skeletons?",
                listOf(
                    "The skull, vertebral column and thoracic cage are axial; the girdles and limb bones are appendicular.",
                    "The pectoral and pelvic girdles are axial, while the ribs and vertebral column are appendicular.",
                    "The femur and humerus are axial bones because they attach to the trunk."
                ),
                0,
                "The axial skeleton forms the central axis and includes the skull, vertebral column and thoracic cage. The appendicular skeleton consists of the pectoral and pelvic girdles and the bones of the limbs. The girdles attach the limbs to the axial skeleton; the pelvic girdle also transfers much of the trunk's weight to the lower limbs.",
                title = "Mammalian skeleton layout",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o7"),
                distractorExplanations = mapOf(
                    1 to "The ribs and vertebral column belong to the axial skeleton because they form the body's central supporting axis and protect vital structures. The pectoral and pelvic girdles belong to the appendicular skeleton.",
                    2 to "The humerus and femur are limb bones and therefore part of the appendicular skeleton. Their attachment to the trunk does not make them axial bones."
                )
            ),
            TopicScenario(
                "A learner compares bending the elbow, turning the head from side to side, and moving the arm in a wide circle while examining a skeleton model.",
                "Which classification correctly matches each movement with its joint?",
                listOf(
                    "Elbow — hinge; atlas-axis — pivot; shoulder — ball-and-socket.",
                    "Elbow — pivot; atlas-axis — ball-and-socket; shoulder — hinge.",
                    "Elbow — fibrous; atlas-axis — cartilaginous; shoulder — gliding."
                ),
                0,
                "The elbow is a synovial hinge joint that mainly permits flexion and extension. The atlanto-axial joint between the atlas and axis is a pivot joint that permits rotation of the head. The shoulder is a ball-and-socket joint, allowing movement in several planes and a wide range of directions.",
                title = "Joint types and movement",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o8"),
                distractorExplanations = mapOf(
                    1 to "The elbow mainly flexes and extends, which is characteristic of a hinge joint. The atlas-axis joint permits rotation, not the multi-directional movement of a ball-and-socket joint; the shoulder is not a hinge joint.",
                    2 to "The elbow and shoulder are freely movable synovial joints, not fibrous or cartilaginous joints. The atlas-axis joint is synovial pivot, not cartilaginous."
                )
            ),
            TopicScenario(
                "During a breathing practical, a learner observes the ribs moving upwards and outwards as the thorax expands. The teacher explains that the thoracic cage also protects the heart and lungs.",
                "Which explanation links skeletal movement to the increase in thoracic volume during inspiration?",
                listOf(
                    "External intercostal action elevates the ribs, increasing thoracic volume and helping air enter the lungs.",
                    "The rib cage contracts the lungs directly and forces air into the alveoli.",
                    "The skull and vertebral column move downwards to enlarge the thoracic cavity."
                ),
                0,
                "During quiet inspiration, the diaphragm contracts and external intercostal muscles help elevate the ribs and sternum. The thoracic cavity expands, intrapulmonary pressure falls below atmospheric pressure, and air flows into the lungs. The rib cage therefore contributes to respiration while also protecting the heart and lungs. The lungs themselves do not actively contract to draw air in.",
                title = "Skeleton and breathing",
                syllabusObjectiveIds = listOf("jamb-bio-b6-o9"),
                distractorExplanations = mapOf(
                    1 to "The lungs do not actively contract to pull air in. Thoracic expansion changes pressure, and air enters because intrapulmonary pressure becomes lower than atmospheric pressure.",
                    2 to "The skull and most of the vertebral column do not move downwards to expand the thorax. Rib and sternum movement, together with diaphragm contraction, changes thoracic volume during inspiration."
                )
            )
        )
    }
}


@Composable
fun TopicScenarioActivity(topicId: String): Boolean {
    val scenarios = remember(topicId) { TopicScenarioLibrary.findAll(topicId) }
    if (scenarios.isEmpty()) return false
    var scenarioIndex by remember(topicId) { mutableIntStateOf(0) }
    val scenario = scenarios[scenarioIndex]
    var selected by remember(topicId, scenarioIndex) { mutableIntStateOf(-1) }
    var revealed by remember(topicId, scenarioIndex) { mutableStateOf(false) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Applied science scenario", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            if (scenarios.size > 1) {
                Text("Choose a case linked to a syllabus objective", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    scenarios.forEachIndexed { index, item ->
                        FilterChip(
                            selected = scenarioIndex == index,
                            onClick = { scenarioIndex = index },
                            label = { Text(item.title) }
                        )
                    }
                }
                Text("Case ${scenarioIndex + 1} of ${scenarios.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(scenario.setting, style = MaterialTheme.typography.bodyLarge)
            Text(scenario.question, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            scenario.options.forEachIndexed { index, option ->
                OutlinedButton(
                    onClick = { if (!revealed) selected = index },
                    enabled = !revealed,
                    modifier = Modifier.fillMaxWidth()
                ) { ScientificText(('A' + index) + ".  " + option, modifier = Modifier.fillMaxWidth(), style = MaterialTheme.typography.bodyMedium) }
            }
            if (revealed) {
                Text(
                    if (selected == scenario.answer) "Sound scientific decision" else "Revisit the principle",
                    color = if (selected == scenario.answer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
                if (selected != scenario.answer) {
                    scenario.distractorExplanations[selected]?.let { feedback ->
                        Text("Why your selected option is incorrect", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                        ScientificText(feedback, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Text("Best answer: ${scenario.options[scenario.answer]}", fontWeight = FontWeight.SemiBold)
                ScientificText(scenario.explanation, style = MaterialTheme.typography.bodyMedium)
                Button(onClick = { selected = -1; revealed = false }, modifier = Modifier.fillMaxWidth()) { Text("Try the scenario again") }
            } else {
                Button(onClick = { revealed = true }, enabled = selected >= 0, modifier = Modifier.fillMaxWidth()) { Text("Check reasoning") }
            }
        }
    }
    return true
}

@Composable
fun TopicScenarioReflectionCard(topicId: String, topicTitle: String) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val database = remember(context) { com.kaycee.meritprep.data.MeritDatabase(context) }
    val noteId = "scenario-reflection-" + topicId
    var response by remember(topicId) { mutableStateOf(database.getNoteBody(noteId).orEmpty()) }
    var saved by remember(topicId) { mutableStateOf(true) }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Application challenge", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Choose a real system in which " + topicTitle + " matters. Explain the scientific principle involved, predict what would happen if one relevant variable changed, and identify the evidence you would collect to test your prediction.")
            OutlinedTextField(
                value = response,
                onValueChange = { response = it; saved = false },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
                label = { Text("Your applied explanation") }
            )
            Button(
                onClick = {
                    database.saveNote(noteId, topicId, topicTitle + " application challenge", response)
                    saved = true
                },
                enabled = !saved && response.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Save application response") }
            Text(if (saved) "Response saved on this device." else "Unsaved response.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
