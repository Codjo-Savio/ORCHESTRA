import java.util.ArrayList;

public class Extract {
    public ArrayList<Character> extract(String dnaSequence) {
        ArrayList<Character> dna = new ArrayList<>();
        for (int i = 0; i < dnaSequence.length(); i++) {
            char c = dnaSequence.charAt(i);
            if (Character.isLetter(c)) {
                dna.add(c);
            }
        }
        return dna;
    }

}
