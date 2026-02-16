import java.util.ArrayList;

public class Codon {
    private Nucleotide n1;
    private Nucleotide n2;
    private Nucleotide n3;

    public Codon(Nucleotide n1, Nucleotide n2, Nucleotide n3) {
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    

    public Nucleotide getN1() {
        return n1;
    }

    public Nucleotide getN2() {
        return n2;
    }

    public Nucleotide getN3() {
        return n3;
    }

    public String toString() {
        return n1.toString() + n2.toString() + n3.toString();
    }

    // extract codons from a list of nucleotides
    public static ArrayList<Codon> fromList(ArrayList<Character> dna) {
        ArrayList<Codon> codons = new ArrayList<>();
        for (int i = 0; i < dna.size() - 2; i = i+3) {
            Nucleotide n1 = new Nucleotide(dna.get(i));
            Nucleotide n2 = new Nucleotide(dna.get(i + 1));
            Nucleotide n3 = new Nucleotide(dna.get(i + 2));
            codons.add(new Codon(n1, n2, n3));
        }
        return codons;
    }

    // verify if the codon is a stop codon
    public boolean isStop(){
        String codon = this.toString();
        return codon.equals("TAA") || codon.equals("TAG") || codon.equals("TGA");
    }

    /*
        Simple harmonic mapping of codons
    */
    private int mapNucleotideToPitch(Nucleotide n) {
        switch (n.getType()) {
            case A: return 60; // C4
            case C: return 62; // D4
            case G: return 64; // E4
            case T: return 67; // G4
            default: return 60;
        }
    }

    /*
        Accord generation based on codon 
    */

    public Accord toAccord() {
        if(this.isStop()) {
            return Accord.silence(500); // 500ms of silence for stop codons
        }
        int pitch1 = mapNucleotideToPitch(n1);
        int pitch2 = mapNucleotideToPitch(n2);
        int pitch3 = mapNucleotideToPitch(n3);
        return new Accord(new int[]{pitch1, pitch2, pitch3}, 100, 500);
    }
}
