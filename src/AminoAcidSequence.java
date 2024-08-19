public class AminoAcidSequence {
    private final Type[] sequence;

    public AminoAcidSequence(String aminoAcidSequence) {
        this.sequence = new Type[aminoAcidSequence.length()];

        for (int i = 0; i < aminoAcidSequence.length(); i++) {
            switch (aminoAcidSequence.charAt(i)) {
                case '0':
                    this.sequence[i] = Type.P;
                    break;
                case '1':
                    this.sequence[i] = Type.H;
                    break;
            }
        }
    }

    public Type[] getSequence() {
        return sequence;
    }

    public int getSequenceLength() {
        return sequence.length;
    }
}
