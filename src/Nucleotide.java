public class Nucleotide {
    public enum Type {
        A, T, C, G
    }

    private Type type;

    public Nucleotide(char c) {
        switch (Character.toUpperCase(c)) {
            case 'A':
                this.type = Type.A;
                break;
            case 'T':
                this.type = Type.T;
                break;
            case 'C':
                this.type = Type.C;
                break;
            case 'G':
                this.type = Type.G;
                break;
            default:
                break;
        }
    }

    public Type getType() {
        return type;
    }

    @Override
    public String toString() {
        return type.toString();
    }
}
