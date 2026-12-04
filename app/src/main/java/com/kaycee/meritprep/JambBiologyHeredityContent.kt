package com.kaycee.meritprep

internal object JambBiologyHeredityContent {
    private val objectives = listOf(
        JambDeepObjective(
            "Distinguish heritable and non-heritable characters and explain the molecular basis of inheritance.",
            listOf(
                JambDeepPoint(
                    "Heritable and non-heritable characters",
                    """A heritable character is influenced by genetic information that can be transmitted from parents to offspring through reproductive cells. Examples include ABO blood group, natural eye colour in humans, seed shape in peas and many inherited forms of disease susceptibility. A non-heritable acquired character results from an individual's environment or experience and is not normally transmitted through DNA in gametes. A scar, a tattoo, a learnt language and increased muscle size from exercise are acquired examples. Do not classify a characteristic from appearance alone: height is influenced by many genes and by nutrition, health and living conditions. A character may therefore have both inherited and environmental components. Inheritance means transmission of genetic variants, not the direct copying of a parent's complete appearance or acquired experience.""",
                    "A child may inherit alleles that influence height, but adequate nutrition and health also affect final height. A scar acquired by a parent is not encoded in the parent's gametes.",
                    "Examiners may ask for paired examples and reasons. Explain why a scar is not inherited but a genetic tendency can be transmitted."
                ),
                JambDeepPoint(
                    "DNA, genes, alleles and the double helix",
                    """DNA (deoxyribonucleic acid) stores hereditary information in almost all cellular organisms. Each DNA nucleotide contains deoxyribose sugar, a phosphate group and one nitrogenous base: adenine (A), thymine (T), guanine (G) or cytosine (C). Two polynucleotide strands form a double helix. The strands run antiparallel; A pairs with T through two hydrogen bonds, while G pairs with C through three. The sugar-phosphate backbones lie outside and the paired bases face inward. A gene is a DNA sequence that contributes to a functional product, commonly a polypeptide or functional RNA. Alleles are alternative forms of a gene at the same locus. DNA is packaged with proteins into chromosomes; not all DNA is coding sequence and not every characteristic is controlled by one gene.""",
                    "If one DNA strand reads 5′-A T G C-3′, its complementary bases are T A C G, aligned antiparallel. A change in one base can alter a gene's information, although not every mutation changes the final phenotype.",
                    "Be able to label sugar, phosphate, bases, hydrogen bonds and the two strands. Do not confuse a gene, an allele, DNA and a chromosome."
                )
            ),
            listOf("Acquired characteristics are not ordinarily inherited through gametes.", "A gene is a DNA sequence; a chromosome contains a long DNA molecule with associated proteins.", "A and T pair; G and C pair.")
            ,listOf(
                JambDeepCheck("bio-heredity-01","Which character is acquired during an individual's lifetime and is not normally transmitted through gametes?",listOf("ABO blood group","A scar formed after an injury","A naturally inherited hair-colour variant","A recessive allele inherited from a parent"),1,"A scar results from injury to body tissue. It does not change the DNA sequence in the gametes that could be passed to offspring.",mapOf(0 to "ABO blood group is inherited through alleles at the ABO gene locus.",2 to "A naturally inherited hair-colour variant is influenced by inherited genetic information.",3 to "An allele received from a parent is, by definition, inherited."),0),
                JambDeepCheck("bio-heredity-02","Which DNA base-pairing statement is correct?",listOf("A pairs with G and T pairs with C","A pairs with T and G pairs with C","A pairs with C and G pairs with T","All four bases pair equally with one another"),1,"Complementary base pairing in DNA is specific: adenine pairs with thymine, and guanine pairs with cytosine.",mapOf(0 to "Purines do not pair with each other in the standard DNA double helix.",2 to "A–C and G–T are not the standard complementary pairs.",3 to "Base pairing is specific and maintains the consistent width of the double helix."),1)
            )
        ),
        JambDeepObjective(
            "Explain how chromosomes transmit hereditary information from parents to offspring.",
            listOf(
                JambDeepPoint(
                    "Chromosome structure and homologous pairs",
                    """A chromosome is a DNA molecule associated with proteins, especially histones, that help package and organise the DNA. Before cell division, DNA replication produces two sister chromatids joined at a centromere. A chromatid is one of the two replicated DNA copies; the centromere is the region where sister chromatids remain attached and where the kinetochore forms for spindle attachment. In a diploid organism, chromosomes occur as homologous pairs: one homolog is usually inherited from the mother and the other from the father. Homologous chromosomes carry the same genes at corresponding loci, but they may carry different alleles. They are not identical sister chromatids. Human body cells usually have 46 chromosomes arranged in 23 pairs; human gametes usually have 23 chromosomes.""",
                    "At a gene locus, one homolog may carry allele A and the other allele a. The pair carries the same gene at that locus but different alleles.",
                    "A labelled chromosome diagram should distinguish chromatids, centromere, homologous chromosomes, genes and alleles."
                ),
                JambDeepPoint(
                    "Meiosis, segregation and formation of gametes",
                    """Meiosis is a specialised cell division that reduces chromosome number from diploid (2n) to haploid (n) and produces genetically varied nuclei. DNA replicates once before meiosis I. Homologous chromosomes pair during prophase I; crossing over may exchange corresponding DNA segments between non-sister chromatids. At metaphase I homologous pairs align, and their orientation is random. During anaphase I homologous chromosomes separate to opposite poles, so the two alleles at a locus on that pair segregate into different cells. Meiosis II separates sister chromatids, broadly like mitosis. In humans, meiosis in the testes produces sperm; in the ovaries it produces ova through an unequal division process that forms one large functional ovum and polar bodies. Each normal gamete receives one member of each homologous pair.""",
                    "An individual with genotype Aa produces gametes carrying A or a, not Aa, for that locus. Under a simple model with equal segregation, each type has a 1/2 probability.",
                    "Trace the sequence: replication, pairing, crossing over, homologous separation in meiosis I, sister-chromatid separation in meiosis II."
                )
            ),
            listOf("Homologous chromosomes separate in meiosis I; sister chromatids separate in meiosis II.", "A gamete receives one allele of a gene in a simple diploid model.", "Crossing over occurs between non-sister chromatids of homologous chromosomes in prophase I.")
            ,listOf(
                JambDeepCheck("bio-heredity-03","In a diploid organism with genotype Aa, which event explains why a gamete receives A or a rather than both alleles?",listOf("DNA translation","Segregation of homologous chromosomes during meiosis","Fertilisation","Mitosis of a body cell"),1,"The two alleles occupy corresponding loci on homologous chromosomes. Their separation during meiosis I places one allele in each resulting gamete.",mapOf(0 to "Translation is protein synthesis from an RNA message; it does not separate alleles.",2 to "Fertilisation combines gametes after they have formed.",3 to "Mitosis normally maintains chromosome number and is not the process that forms haploid gametes."),0),
                JambDeepCheck("bio-heredity-04","Crossing over normally takes place between",listOf("sister chromatids of the same chromosome in metaphase II","non-sister chromatids of homologous chromosomes in prophase I","two chromosomes from unrelated cells during fertilisation","the DNA molecules of sperm and egg after fertilisation"),1,"During prophase I, homologous chromosomes pair and non-sister chromatids may exchange corresponding segments, creating new allele combinations.",mapOf(0 to "The standard meiotic crossing-over event is between non-sister chromatids of homologous chromosomes.",2 to "Crossing over is a meiotic event within a cell, not an exchange between unrelated cells.",3 to "Fertilisation combines parental genomes; it is not the stage at which meiotic crossing over occurs."),1)
            )
        ),
        JambDeepObjective(
            "Explain random fertilisation, genetic recombination and the sources of inherited variation.",
            listOf(
                JambDeepPoint(
                    "Independent assortment and recombination",
                    """During metaphase I, each homologous pair can orient in either direction independently of other pairs. This independent assortment produces different combinations of maternal and paternal chromosomes in gametes. In an organism with n homologous pairs, independent assortment alone can produce 2ⁿ chromosome combinations before considering crossing over. In humans, 2²³ is more than eight million possible combinations per gamete. Crossing over adds further combinations by exchanging DNA between homologous chromosomes. Independent assortment is a good approximation for genes on different chromosomes or far apart on the same chromosome; closely linked genes tend to be inherited together more often, although crossing over can separate them. Mutation creates new alleles; meiosis reshuffles existing alleles.""",
                    "For two unlinked genes AaBb, a parent can form AB, Ab, aB and ab gametes in equal proportions under independent assortment.",
                    "Do not state that independent assortment always applies to every pair of genes. Linkage changes expected ratios."
                ),
                JambDeepPoint(
                    "Fertilisation and inherited combinations",
                    """Fertilisation is the fusion of the haploid nuclei of male and female gametes to form a diploid zygote. Which sperm fertilises an ovum is effectively random among viable gametes, and the gametes themselves carry different chromosome and allele combinations. The offspring therefore receives one allele of each autosomal gene from each biological parent in a simple Mendelian model. Fertilisation restores the diploid chromosome number and combines parental genetic information; it does not normally blend alleles into an intermediate form. The zygote develops through mitosis, while gene expression and environmental conditions contribute to the developing phenotype. Mutations arising in cells that form gametes may be inherited; most mutations restricted to ordinary somatic cells are not passed to offspring.""",
                    "An Aa parent and an Aa parent each produce A and a gametes. Random union gives AA, Aa, aA and aa combinations; Aa and aA represent the same heterozygous genotype.",
                    "Explain transmission in sequence: meiosis makes haploid gametes, fertilisation combines two gametes, and the zygote develops by mitosis."
                )
            ),
            listOf("Mutation creates new alleles; recombination creates new combinations.", "Fertilisation restores diploidy by joining haploid gametes.", "Independent assortment is limited by linkage.")
            ,listOf(
                JambDeepCheck("bio-heredity-05","For two unlinked genes AaBb, which gamete set is expected under independent assortment?",listOf("AB and ab only","Aa and Bb","AB, Ab, aB and ab","AABB, AAbb, aaBB and aabb"),2,"Each gamete receives one allele from each gene. Independent assortment produces four combinations: AB, Ab, aB and ab.",mapOf(0 to "This omits the recombinant combinations Ab and aB.",1 to "Gametes are haploid and carry one allele per gene, not paired genotypes Aa and Bb.",3 to "These are diploid offspring genotypes, not gametes."),0),
                JambDeepCheck("bio-heredity-06","What is the immediate genetic result of fertilisation in a typical human sexual reproduction cycle?",listOf("A haploid zygote is formed","Two haploid nuclei combine to restore the diploid chromosome number","All alleles from the mother are replaced by paternal alleles","Crossing over begins in the zygote"),1,"Fusion of the haploid sperm and ovum nuclei restores the diploid chromosome number in the zygote.",mapOf(0 to "The zygote is diploid, not haploid.",2 to "The zygote receives genetic information from both gametes.",3 to "Crossing over is associated with prophase I of meiosis, not the zygote."),1)
            )
        ),
        JambDeepObjective(
            "Solve genetic probability problems and interpret monohybrid and dihybrid crosses.",
            listOf(
                JambDeepPoint(
                    "Monohybrid crosses, genotype and phenotype ratios",
                    """A monohybrid cross follows inheritance at one gene locus. In a complete-dominance model, let A represent a dominant allele and a a recessive allele. A heterozygote Aa produces A and a gametes. Crossing Aa × Aa gives AA, Aa, Aa and aa, so the expected genotype ratio is 1:2:1 and the phenotype ratio is 3 dominant:1 recessive. A cross Aa × aa gives a 1:1 genotype and phenotype ratio under the same assumptions. A test cross uses a homozygous recessive individual to reveal whether an individual with a dominant phenotype is AA or Aa. Ratios are probabilities over many conceptions or offspring; a small family may not match the expected ratio exactly.""",
                    "For Aa × aa, the gametes are A or a from the first parent and a from the second. The offspring are Aa and aa in equal expected proportions.",
                    "Show parental genotypes, gametes, a correctly completed cross, genotype ratio and phenotype ratio separately."
                ),
                JambDeepPoint(
                    "Probability rules and interpreting breeding data",
                    """For equally likely independent outcomes, the probability of two events occurring together is multiplied. For mutually exclusive routes to the same outcome, their probabilities are added. In a cross Aa × Aa, the probability of aa is 1/4; the probability of a dominant phenotype is 3/4. The probability of two independent aa offspring is 1/4 × 1/4 = 1/16. Observed offspring counts may differ from expected counts because fertilisation is random and samples are finite. A larger sample generally gives a more stable estimate, but biological data can also be affected by viability, fertility, linkage, selection and experimental design. When analysing cross-breeding data, compare observed and expected numbers, state the model assumptions and avoid treating a ratio as a guaranteed family outcome. The WAEC Biology syllabus specifies that formal computation of genetic probability is not required; candidates should understand hybrid formation, ratios and cross-breeding evidence. JAMB explicitly includes probability in genetics, so practise simple fractions and percentages as well as ratio interpretation for UTME.""",
                    "If 80 offspring are recorded and 20 show a recessive phenotype, the observed proportion is 20/80 = 0.25 or 25%; compare this with the 25% expected for Aa × Aa.",
                    "Examiners may provide a table of parental phenotypes and offspring numbers. Infer genotypes only when the evidence and assumptions support them."
                )
            ),
            listOf("Genotype ratio and phenotype ratio are not interchangeable.", "A probability is not a guarantee for a small family.", "A test cross uses a homozygous recessive tester.")
            ,listOf(
                JambDeepCheck("bio-heredity-07","A cross Aa × Aa gives what expected phenotype ratio under complete dominance?",listOf("1 dominant : 1 recessive","1:2:1 dominant to recessive","3 dominant : 1 recessive","All dominant"),2,"Three of the four equally likely combinations contain at least one dominant allele, while one is aa. The phenotype ratio is 3:1.",mapOf(0 to "A 1:1 ratio is expected for Aa × aa, not Aa × Aa.",1 to "1:2:1 is the genotype ratio AA:Aa:aa, not the phenotype ratio.",3 to "The aa combination expresses the recessive phenotype."),0),
                JambDeepCheck("bio-heredity-08","A heterozygous tall plant is crossed with a short plant (Tt × tt). What proportion of offspring is expected to be short?",listOf("0%","25%","50%","75%"),2,"The Tt parent produces T and t gametes; the tt parent produces only t. Half the combinations are Tt and half tt, so 50% are expected to be short.",mapOf(0 to "The recessive parent always contributes t, so tt offspring are possible.",1 to "One of the two equally likely gamete outcomes is tt, giving 50%, not 25%.",3 to "Three quarters short is not the result of this cross."),1)
            )
        ),
        JambDeepObjective(
            "Explain sex determination and recognise sex-linked inheritance patterns.",
            listOf(
                JambDeepPoint(
                    "Chromosomal sex determination in humans",
                    """In the common human XX/XY model, most ova carry an X chromosome while sperm carry either X or Y. An X-bearing sperm fertilising an ovum usually produces an XX zygote; a Y-bearing sperm usually produces an XY zygote. The sperm therefore determines the chromosomal combination in this simplified model. The Y chromosome usually carries the SRY gene, which initiates testis development in typical XY embryonic development. Sex development is biologically more varied than a simple two-row Punnett square, so XX and XY are useful introductory models rather than a complete account of all human variation. The expected XX:XY ratio is approximately 1:1 at fertilisation, not a guarantee for every small set of births.""",
                    "A cross XX mother × XY father gives expected combinations XX, XY, XX and XY, a 1:1 ratio in the simplified model.",
                    "State the model's assumptions and avoid claiming that all people fit only two chromosomal patterns."
                ),
                JambDeepPoint(
                    "X-linked traits and sex-influenced traits",
                    """An X-linked gene is located on the X chromosome. In a simplified X-linked recessive model, a male with one X chromosome expresses a recessive allele on that chromosome because he has no corresponding second X allele at the locus. A carrier female may be heterozygous and usually does not show the recessive phenotype in the simple model. A father passes his X chromosome to daughters and his Y chromosome to sons; he does not pass an X-linked allele directly to a son. Haemophilia A and red-green colour-vision deficiency are standard X-linked recessive examples. JAMB lists baldness among sex-linked examples, but common pattern baldness is more accurately described as a sex-influenced, often polygenic trait whose expression differs with hormonal context; it is not a simple X-linked recessive condition. Always follow the inheritance evidence in a pedigree or question rather than labelling every sex-biased trait X-linked.""",
                    "A carrier mother XᴴXʰ and an unaffected father XᴴY can have sons who are XʰY and affected; in this cross, half of sons are expected to be affected, while daughters are unaffected but half are carriers.",
                    "Track the father's X to daughters and Y to sons. Distinguish X-linked inheritance from sex-influenced expression."
                )
            ),
            listOf("The father supplies X to daughters and Y to sons in the XX/XY model.", "Haemophilia and red-green colour-vision deficiency are standard X-linked recessive examples.", "Baldness is commonly sex-influenced rather than a simple X-linked recessive trait.")
            ,listOf(
                JambDeepCheck("bio-heredity-09","In the common human XX/XY model, which gamete combination usually produces an XY zygote?",listOf("X ovum + X sperm","X ovum + Y sperm","Y ovum + X sperm","Y ovum + Y sperm"),1,"The ovum normally contributes X; a Y-bearing sperm produces the XY combination.",mapOf(0 to "X plus X gives XX in the simplified model.",2 to "Human ova normally carry X, not Y.",3 to "The ovum normally contributes X, so Y plus Y is not the usual human combination."),0),
                JambDeepCheck("bio-heredity-10","An unaffected father has genotype XᴴY. Which chromosome does he pass to a son in the usual XX/XY model?",listOf("His X chromosome","His Y chromosome","Both X and Y chromosomes","Neither sex chromosome"),1,"A son receives the father's Y chromosome and an X chromosome from the mother.",mapOf(0 to "The father passes his X chromosome to daughters, not sons, in this model.",2 to "A sperm contributes either X or Y, not both.",3 to "A son receives a sex chromosome from each parent."),1)
            )
        ),
        JambDeepObjective(
            "Apply inheritance principles to agriculture and compare inbreeding with outbreeding.",
            listOf(
                JambDeepPoint(
                    "Selective breeding and cross-breeding",
                    """Selective breeding involves choosing parents with desirable heritable traits and mating them over generations. In crop plants, breeders may select for yield, maturity time, disease resistance, drought tolerance, nutritional quality or storage properties. In livestock, selection may target milk yield, growth rate, fertility, meat quality or disease resistance. Cross-breeding combines genetic material from different varieties, breeds or lines; crossing genetically distinct lines may produce hybrid vigour (heterosis), in which offspring perform better than the parental average for some traits. The outcome depends on the genes involved and the environment. Breeding plans require defined objectives, records, adequate population size and evaluation across relevant conditions. A trait acquired through feeding or training alone cannot be fixed by selecting it as though it were an inherited allele.""",
                    "A breeder may cross a locally adapted maize line with a high-yielding line, then test offspring for yield and drought response across more than one season.",
                    "Explain the selection goal, inherited trait, parent choice, offspring assessment and limitation. Do not assume every cross produces hybrid vigour."
                ),
                JambDeepPoint(
                    "Inbreeding, outbreeding and genetic diversity",
                    """Inbreeding is mating between genetically related individuals more often than would occur by chance. It increases homozygosity and can make recessive alleles more likely to occur in homozygous form, exposing harmful recessive variants. Prolonged or intense inbreeding can cause inbreeding depression: reduced fertility, survival, growth or disease resistance. It can help maintain a stable line and expose recessive alleles for selection, but it narrows genetic diversity. Outbreeding is mating between less closely related individuals, often from different lines or populations. It can increase heterozygosity, reduce the chance that the same rare harmful recessive allele is inherited from both parents and sometimes improve performance. However, it may break up useful gene combinations, introduce poorly adapted traits or produce variable offspring. Neither strategy is automatically best; the breeding objective, genetic health and environment matter.""",
                    "Repeated mating among close relatives may increase homozygosity and reveal a harmful recessive allele. Crossing unrelated lines may restore heterozygosity but can also introduce traits poorly suited to the local environment.",
                    "Compare benefits and risks for both methods. Inbreeding does not create a harmful allele; it can increase the chance that an existing recessive allele is expressed."
                )
            ),
            listOf("Inbreeding increases homozygosity; it does not create alleles by itself.", "Outbreeding can increase heterozygosity but may disrupt locally useful combinations.", "Hybrid vigour is not guaranteed in every cross.")
            ,listOf(
                JambDeepCheck("bio-heredity-11","Why can repeated inbreeding increase the expression of a harmful recessive condition?",listOf("It creates new recessive alleles in every generation","It increases homozygosity, making identical recessive alleles more likely to pair","It prevents meiosis","It changes all recessive alleles into dominant alleles"),1,"Related parents are more likely to carry the same inherited allele. Inbreeding increases homozygosity, so harmful recessive alleles may become homozygous and expressed.",mapOf(0 to "Inbreeding does not necessarily create new alleles; mutation is the source of new alleles.",2 to "Inbreeding does not prevent meiosis.",3 to "Dominance relationships are not reversed by inbreeding."),0),
                JambDeepCheck("bio-heredity-12","Which is a possible advantage of crossing two genetically distinct crop lines?",listOf("Guaranteed elimination of all harmful alleles","Possible hybrid vigour and increased heterozygosity","Prevention of all environmental effects","Guaranteed identical offspring in every generation"),1,"Crossing distinct lines can increase heterozygosity and may produce hybrid vigour for selected traits, although this is not guaranteed.",mapOf(0 to "A cross cannot guarantee elimination of all harmful alleles.",2 to "Environment continues to affect phenotype.",3 to "Genetically variable crosses do not guarantee identical offspring."),1)
            )
        ),
        JambDeepObjective(
            "Apply genetics to selected medical examples, including sickle-cell inheritance and Rhesus incompatibility.",
            listOf(
                JambDeepPoint(
                    "Sickle-cell inheritance and genetic counselling",
                    """Sickle-cell disease is commonly associated with inheritance of two HbS alleles at the beta-globin gene, although several genotypes and compound heterozygous forms exist. In the introductory HbA/HbS model, HbA produces usual adult haemoglobin A and HbS produces haemoglobin S. HbAS is commonly called sickle-cell trait; it is not the same as sickle-cell disease. A cross AS × AS gives expected genotypes AA, AS, AS and SS: 25% AA, 50% AS and 25% SS per conception under the simple model. These are probabilities, not predictions for a particular child. Genetic counselling explains inheritance, testing, uncertainty, options and consent without coercion or stigma. A person's genotype does not determine their worth, and clinical decisions require qualified health professionals and reliable laboratory testing.""",
                    "For AS × AS, each parent produces A and S gametes. One of four equally likely combinations is SS, so the model gives a 25% probability of an SS conception per pregnancy.",
                    "Differentiate HbAS trait from HbSS disease. State the cross and probability clearly; do not turn a classroom calculation into a diagnosis."
                ),
                JambDeepPoint(
                    "Rhesus factor and maternal sensitisation",
                    """The Rh(D) blood-group antigen is a protein found on red blood cells in Rh-positive people. An Rh-negative person lacks the D antigen. If an Rh-negative mother is exposed to Rh-positive fetal red cells, she may become sensitised and produce anti-D antibodies. In a later pregnancy with an Rh-positive fetus, maternal IgG anti-D can cross the placenta and destroy fetal red cells, causing haemolytic disease of the fetus and newborn. Sensitisation may be prevented with anti-D immunoglobulin given according to clinical protocols after relevant exposure and at recommended stages of pregnancy. ABO and Rh systems are distinct. Blood-group knowledge is relevant to inheritance and compatibility, but a school Punnett square cannot replace blood typing, antibody screening, cross-matching or professional antenatal care.""",
                    "An Rh-negative mother carrying an Rh-positive fetus may become sensitised if fetal red cells enter her circulation. Anti-D prophylaxis reduces the risk of sensitisation when correctly indicated and administered.",
                    "Explain the sequence: exposure, sensitisation, antibody formation, placental transfer of IgG and fetal red-cell destruction. Do not confuse Rh with ABO."
                )
            ),
            listOf("HbAS is trait, not the same as HbSS sickle-cell disease.", "A 25% probability applies to each conception under the stated cross, not a guaranteed one-in-four family outcome.", "Rh sensitisation involves anti-D antibodies and can affect a later Rh-positive pregnancy.")
            ,listOf(
                JambDeepCheck("bio-heredity-13","For an AS × AS cross using the simple HbA/HbS model, what is the expected probability of an HbSS conception?",listOf("0%","25%","50%","75%"),1,"The four combinations are AA, AS, AS and SS. One of four is SS, giving a 25% probability per conception.",mapOf(0 to "An SS outcome is possible when both parents can pass S.",2 to "Two of four outcomes are AS; only one of four is SS.",3 to "Three of four outcomes are not SS."),0),
                JambDeepCheck("bio-heredity-14","How can an Rh-negative mother become sensitised in an Rh-incompatible pregnancy?",listOf("Her body produces anti-D antibodies after exposure to Rh-positive fetal red cells","The fetus changes the mother's DNA to include the D antigen","ABO antibodies become identical to anti-D automatically","The mother produces antibodies against her own platelets only"),0,"Exposure to Rh-positive fetal red cells can stimulate an Rh-negative mother to form anti-D antibodies. These antibodies may affect a later Rh-positive fetus.",mapOf(1 to "The fetal cells do not change the mother's inherited DNA.",2 to "ABO and Rh(D) are separate blood-group systems.",3 to "The mechanism concerns antibodies directed against the D antigen on red cells."),1)
            )
        ),
        JambDeepObjective(
            "Explain the principles and selected applications of genetic engineering, GMOs, gene therapy and biosafety.",
            listOf(
                JambDeepPoint(
                    "Genetically modified organisms and recombinant DNA",
                    """A genetically modified organism (GMO) has had its genetic material altered using genetic engineering methods. Recombinant DNA technology joins DNA sequences that may originate from different sources. A gene of interest can be identified, copied or synthesised, joined to a suitable vector such as a plasmid, and introduced into a host cell. The host may replicate the DNA or express the encoded product if the gene is correctly regulated. A genetically modified crop may be developed for insect resistance, disease resistance or another defined trait. Outcomes depend on the organism, inserted sequence, expression, farming system and environment. GMO is not a single trait or a guarantee of safety or harm; each application requires evidence-based assessment.""",
                    "A bacterial plasmid carrying a suitable human insulin gene sequence can be introduced into a production strain, which is grown under controlled conditions to produce insulin for purification.",
                    "Know the roles of gene of interest, vector, host cell and expression. Distinguish recombinant DNA from conventional selective breeding."
                ),
                JambDeepPoint(
                    "Gene therapy, medical products and biosafety",
                    """Gene therapy aims to treat or prevent disease by introducing, replacing, silencing or editing genetic material in a patient's cells. Some approaches use viral vectors; others use non-viral delivery or genome-editing systems. Somatic gene therapy targets body cells and is not intended to pass the change to offspring. Germline modification would affect reproductive cells or embryos and raises major ethical and regulatory concerns. Recombinant DNA methods have enabled production of important medical products, including human insulin, interferons and some enzymes. Biosafety assessment considers unintended effects, gene flow, effects on non-target organisms, resistance development, containment, food and environmental exposure, and monitoring. Ethical issues include informed consent, access, privacy, ownership and equitable distribution of benefits.""",
                    "Recombinant human insulin can be produced by engineered microorganisms, then purified and quality-tested. The therapeutic product is the purified insulin, not the living production organism.",
                    "Explain a benefit and a risk using a specific application. Do not claim that every GMO or gene therapy has the same risk profile."
                )
            ),
            listOf("Somatic gene therapy is not the same as germline modification.", "Recombinant DNA production requires a suitable vector, host and expression system.", "Biosafety assessment is application-specific.")
            ,listOf(
                JambDeepCheck("bio-heredity-15","Which sequence best describes a simplified recombinant-DNA production process?",listOf("Insert a gene of interest into a vector, introduce it into a host, then select and express the construct","Expose an organism to sunlight until it develops the desired gene","Cross two unrelated species and assume the gene has transferred","Remove all DNA from the host before protein production"),0,"A gene of interest is joined to a vector, introduced into a suitable host, and the construct is selected and expressed under appropriate conditions.",mapOf(1 to "Sunlight does not provide a controlled method for inserting a chosen gene.",2 to "Conventional cross-breeding is not recombinant-DNA technology.",3 to "The host needs genetic and cellular machinery to express the inserted sequence."),0),
                JambDeepCheck("bio-heredity-16","Which statement correctly distinguishes somatic gene therapy from germline modification?",listOf("Somatic therapy targets body cells and is not intended to be inherited; germline changes may pass to descendants","Somatic therapy always changes every cell in the body","Germline changes affect only the treated person's skin cells","Both terms mean conventional selective breeding"),0,"Somatic gene therapy targets non-reproductive cells. A heritable germline change can be transmitted to future generations and raises additional ethical and regulatory concerns.",mapOf(1 to "Somatic therapies do not necessarily reach every cell in the body.",2 to "Germline modification concerns reproductive cells or embryos, not only skin cells.",3 to "Gene therapy and selective breeding are different approaches."),1)
            )
        ),
        JambDeepObjective(
            "Describe the significance of recombinant DNA in producing important medical products and integrate inheritance evidence.",
            listOf(
                JambDeepPoint(
                    "Insulin, interferons and therapeutic enzymes",
                    """Recombinant DNA technology allows cells to produce useful human proteins in controlled production systems. For recombinant human insulin, the DNA sequence encoding insulin or its precursor is placed in an expression system, commonly a carefully selected microorganism. The engineered cells are cultured, the product is recovered and purified, and the final medicine is tested for identity, potency, purity and safety. Interferons are signalling proteins involved in immune responses; recombinant forms have been used in selected treatments. Recombinant enzymes are used in medicine and diagnostics. The host organism does not automatically make a safe medicine: product processing, purification, quality control, sterility and regulatory review are essential.""",
                    "A production facility can culture engineered microorganisms in a bioreactor, harvest the expressed insulin precursor and process it into a purified therapeutic product.",
                    "Examiners may ask for the significance rather than a full industrial protocol: reliable production, large-scale manufacture and reduced dependence on animal-derived sources."
                ),
                JambDeepPoint(
                    "Interpreting inheritance evidence and avoiding overclaim",
                    """A family pedigree, breeding table or genetic test provides evidence about inheritance, but conclusions depend on sample size, penetrance, phenotype accuracy, biological relationships and the inheritance model. A dominant phenotype does not prove that an individual is homozygous dominant; a recessive phenotype in a simple model indicates homozygosity for the recessive allele. Blood groups can sometimes exclude a proposed biological parent under a clear inheritance model, but matching blood groups cannot establish paternity. DNA profiling compares many genetic markers and is much more informative, subject to sample quality, statistical interpretation and appropriate legal procedures. Genetic information is sensitive and should be handled with consent, privacy and non-discrimination.""",
                    "If two parents are both aa in a simple model, an Aa child is not expected without mutation, sample error or an incorrect assumption about parentage. State the model before drawing a conclusion.",
                    "Separate what the data support from what they cannot prove. Blood group compatibility alone does not prove paternity."
                )
            ),
            listOf("Recombinant medicines require purification and quality control.", "Blood groups may exclude in some cases but cannot establish paternity.", "Interpret pedigrees and crosses only within stated assumptions.")
            ,listOf(
                JambDeepCheck("bio-heredity-17","What is a major significance of recombinant DNA in medicine?",listOf("It allows selected therapeutic proteins such as human insulin to be produced in controlled host cells","It makes purification and quality control unnecessary","It ensures that every genetic disease can be cured","It replaces all conventional medicines"),0,"Recombinant DNA enables controlled production of specific proteins, including human insulin, interferons and some enzymes. The products still require purification and quality testing.",mapOf(1 to "Purification and quality control are essential for therapeutic products.",2 to "Gene technology does not cure every genetic disease.",3 to "Recombinant products are used for selected indications and do not replace all medicines."),0),
                JambDeepCheck("bio-heredity-18","Which statement about using blood groups in paternity assessment is scientifically justified?",listOf("A matching ABO group proves paternity","ABO inheritance can sometimes exclude a proposed parent, but matching groups cannot prove paternity","Blood groups are unaffected by inherited alleles","A blood group result replaces DNA profiling in all cases"),1,"ABO inheritance can show that a proposed relationship is incompatible in some cases, but many unrelated people share the same blood group. Matching is not proof of paternity.",mapOf(0 to "Many people share each ABO phenotype, so a match cannot prove biological parentage.",2 to "ABO groups are inherited through alleles.",3 to "DNA profiling is far more informative for parentage assessment when properly conducted."),1)
            )
        )

        ,
        JambDeepObjective(
            "Interpret Mendel's experiments, dihybrid inheritance, linkage and chromosome evidence in the WAEC strand.",
            listOf(
                JambDeepPoint(
                    "Mendel's pea experiments and the laws of inheritance",
                    """Gregor Mendel carried out controlled breeding experiments with pea plants that differed in contrasting, readily observed characters. He used true-breeding parental lines, transferred pollen deliberately and recorded offspring over generations. In a typical monohybrid example, crossing a true-breeding dominant plant with a true-breeding recessive plant gives a uniform F1 generation under complete dominance. Self-fertilising F1 heterozygotes can produce an F2 phenotype ratio close to 3 dominant : 1 recessive and a genotype ratio of 1:2:1. The law of segregation is explained by the separation of alleles during gamete formation. The law of independent assortment describes the inheritance of different gene pairs when they assort independently; it is limited by linkage. Mendel's results were powerful because he used large samples and quantitative records, but not all traits follow simple Mendelian ratios.""",
                    "A true-breeding purple-flowered line crossed with a true-breeding white-flowered line may produce all purple F1 plants if purple is completely dominant. Selfing F1 heterozygotes can produce an F2 ratio approaching 3 purple : 1 white.",
                    "Be able to describe the parental, F1 and F2 generations and connect observed ratios to segregation rather than memorising a ratio without its assumptions."
                ),
                JambDeepPoint(
                    "Dihybrid crosses, test crosses and back crosses",
                    """A dihybrid cross follows two gene loci. For AaBb × AaBb, if the genes assort independently, each parent forms AB, Ab, aB and ab gametes in equal expected proportions. Under complete dominance at both loci, the expected F2 phenotype ratio is 9:3:3:1. A test cross mates an individual with a dominant phenotype but unknown genotype with a homozygous recessive individual; the offspring pattern helps reveal the unknown genotype. A back cross mates an F1 hybrid with either of its parental genotypes. A test cross is therefore a particular kind of back cross when the tester is homozygous recessive. When analysing a maize cob or breeding table, classify phenotypes, count each category, calculate observed ratios and compare them with the expected model. WAEC expects interpretation of such data; its syllabus notes that formal probability computation is not required.""",
                    "If an unknown tall plant crossed with tt produces both tall and short offspring, the unknown parent is likely Tt in the simple complete-dominance model. If all offspring are tall in a sufficiently large sample, TT is supported but not proved by a small sample.",
                    "Distinguish a test cross from any back cross. For a dihybrid 9:3:3:1 ratio, state independent assortment and complete dominance assumptions."
                ),
                JambDeepPoint(
                    "Linkage, chromosome observation and DNA replication",
                    """Genes on the same chromosome are physically linked. Genes close together tend to be inherited together because crossing over is less likely to occur between them; genes farther apart have a greater chance of recombination. Linkage therefore modifies the simple independent-assortment expectation. In school practical work, chromosomes may be observed in permanently prepared slides of dividing cells or root tips of onion or lily using a light microscope. Root tips contain actively dividing meristematic cells. DNA replication occurs before cell division: the two strands separate and each acts as a template for a new complementary strand. A pairs with T and G pairs with C, so each new DNA molecule contains one original strand and one newly synthesised strand. This is called semi-conservative replication. A simple model or chart can show the original strands, complementary base pairing and the two daughter DNA molecules.""",
                    "If two genes are close together on one chromosome, parental allele combinations may appear more often than recombinant combinations in offspring. During DNA replication, each original strand guides construction of a complementary new strand.",
                    "WAEC may ask candidates to explain linkage, identify chromosomes in prepared material and use a model to show DNA replication. Do not claim that linked genes can never recombine."
                )
            ),
            listOf("Independent assortment does not apply without qualification to closely linked genes.", "A test cross uses a homozygous recessive tester; a back cross may use either parent.", "DNA replication is semi-conservative: each daughter molecule contains one old and one new strand.")
            ,listOf(
                JambDeepCheck("bio-heredity-19","In a simple Mendelian monohybrid cross, what F2 phenotype ratio is expected when F1 heterozygotes are self-crossed under complete dominance?",listOf("1:1","3:1","1:2:1","9:3:3:1"),1,"The F2 genotype ratio is 1:2:1, which gives a 3:1 phenotype ratio under complete dominance.",mapOf(0 to "A 1:1 ratio is expected in a heterozygote × homozygous recessive test cross.",2 to "1:2:1 is the genotype ratio, not the phenotype ratio.",3 to "9:3:3:1 is the standard dihybrid phenotype ratio under independent assortment."),0),
                JambDeepCheck("bio-heredity-20","Why may two genes on the same chromosome fail to show independent assortment?",listOf("They are physically linked and may be inherited together","They are always located in different nuclei","They cannot undergo mutation","They separate only during fertilisation"),0,"Genes on the same chromosome are linked. Closely spaced genes are less likely to be separated by crossing over and can be inherited together more often than independent assortment predicts.",mapOf(1 to "Genes are linked by being on the same chromosome; they are not located in separate nuclei.",2 to "Mutation can occur in genes whether they are linked or not.",3 to "Allele segregation occurs during meiosis; fertilisation combines gametes."),1),
                JambDeepCheck("bio-heredity-21","Which statement correctly describes semi-conservative DNA replication?",listOf("Each daughter DNA molecule contains two newly made strands","Each daughter DNA molecule contains one original strand and one newly made strand","DNA is copied only after fertilisation","The bases pair randomly during copying"),1,"Each original DNA strand acts as a template for a new complementary strand, so each daughter molecule contains one parental and one new strand.",mapOf(0 to "Both strands are not newly made; one original strand is retained in each daughter molecule.",2 to "DNA replication occurs before cell division, not only after fertilisation.",3 to "Complementary base pairing is specific: A with T and G with C."),2)
            )
        )
    )

    fun forTopic(topicId: String): List<JambDeepObjective> =
        if (topicId == "bio-heredity") objectives else emptyList()
}
