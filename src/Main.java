import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws Exception {
        
        System.out.println("Hello, World!");

        String dnaSequence= "1 atgaatacta tattttcaag aataacacca ttaggaaatg gtacgttatg tgttataaga\n" + //
                "       61 atttctggaa aaaatgtaaa atttttaata caaaaaattg taaaaaaaaa tataaaagaa\n" + //
                "      121 aaaatagcta ctttttctaa attattttta gataaagaat gtgtagatta tgcaatgatt\n" + //
                "      181 atttttttta aaaaaccaaa tacgttcact ggagaagata taatcgaatt tcatattcac\n" + //
                "      241 aataatgaaa ctattgtaaa aaaaataatt aattatttat tattaaataa agcaagattt\n" + //
                "      301 gcaaaagctg gcgaattttt agaaagacga tatttaaatg gaaaaatttc tttaatagaa\n" + //
                "      361 tgcgaattaa taaataataa aattttatat gataatgaaa atatgtttca attaacaaaa\n" + //
                "      421 aattctgaaa aaaaaatatt tttatgtata attaaaaatt taaaatttaa aataaattct\n" + //
                "      481 ttaataattt gtattgaaat cgcaaatttt aattttagtt tttttttttt taatgatttt\n" + //
                "      541 ttatttataa aatatacatt taaaaaacta ttaaaacttt taaaaatatt aattgataaa\n" + //
                "      601 ataactgtta taaattattt aaaaaagaat ttcacaataa tgatattagg tagaagaaat\n" + //
                "      661 gtaggaaagt ctactttatt taataaaata tgtgcacaat atgactcgat tgtaactaat\n" + //
                "      721 attcctggta ctacaaaaaa tattatatca aaaaaaataa aaattttatc taaaaaaata\n" + //
                "      781 aaaatgatgg atacagcagg attaaaaatt agaactaaaa atttaattga aaaaattgga\n" + //
                "      841 attattaaaa atataaataa aatttatcaa ggaaatttaa ttttgtatat gattgataaa\n" + //
                "      901 tttaatatta aaaatatatt ttttaacatt ccaatagatt ttattgataa aattaaatta\n" + //
                "      961 aatgaattaa taattttagt taacaaatca gatattttag gaaaagaaga aggagttttt\n" + //
                "     1021 aaaataaaaa atatattaat aattttaatt tcttctaaaa atggaacttt tataaaaaat\n" + //
                "     1081 ttaaaatgtt ttattaataa aatcgttgat aataaagatt tttctaaaaa taattattct\n" + //
                "     1141 gatgttaaaa ttctatttaa taaattttct tttttttata aagaattttc atgtaactat\n" + //
                "     1201 gatttagtgt tatcaaaatt aattgatttt caaaaaaata tatttaaatt aacaggaaat\n" + //
                "     1261 tttactaata aaaaaataat aaattcttgt tttagaaatt tttgtattgg taaatgaata\n" + //
                "     1321 tttttaatat aattattatt ggagcaggac attctggtat agaagcagct atatctgcat\n" + //
                "     1381 ctaaaatatg taataaaata aaaataatta cttcaaattt agaaaactta ggtataatgt\n" + //
                "     1441 cttgtaatcc ttcaatagga ggtattggaa aatcacattt agttaaagaa ttagaattat\n" + //
                "     1501 ttggtggaat aatgccagaa gcatctgatt atagtagaat acattctaaa ttattaaatt\n" + //
                "     1561 ataaaaaagg agaatctgtt cattctttaa gatatcaaat tgatagaatt ttatataaaa\n" + //
                "     1621 attacatatt gaaaatttta tttttaaaaa aaaatatttt aatagaacaa aatgaaataa\n" + //
                "     1681 ataaaattat tagatttaaa aaaaaaattt taatctttaa caaattaaaa ttttttaata\n" + //
                "     1741 tagcaaaaat tattattgtt tgtgctggta cttttattaa ttctaaaata tatataggca\n" + //
                "     1801 aaaatattaa agctttgaac aaagcagaaa aaaaatctat ttcttattct tttaaaaaaa\n" + //
                "     1861 taaatttatt tatttcaaaa ttaaaaacag gcacacctcc aagattagat ttaaattatt\n" + //
                "     1921 taaattataa aaaattaagt gttcaatata gtgattatac tatttcatat ggtaaaaatt\n" + //
                "     1981 tcaattttaa taataacgta aaatgcttta taacaaatac tgataataaa attaataact\n" + //
                "     2041 ttattaaaaa aaatattaaa aattcatctt tatttaattt aaaatttaaa tctataggac";

        Extract extract = new Extract();

        ArrayList<Character> dna = extract.extract(dnaSequence);
    
        ArrayList<Codon> codons = Codon.fromList(dna);

        MidiGenerator generator = new MidiGenerator();
        
        for (Codon codon : codons) {
            generator.addAccord(codon.toAccord());
        }
        generator.generateMidi("dna.mid");
        
        System.out.println(dna.size());

        /*for (Character c : dna) {
            System.out.print(c);
        }*/
    }
}
