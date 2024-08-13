public class AminoAcid {
    private final Direction DIRECTION;
    private final Type TYPE;

    public AminoAcid(Direction direction, Type type) {
        DIRECTION = direction;
        TYPE = type;
    }

    public Direction getDirection() {
        return DIRECTION;
    }

    public Type getType() {
        return TYPE;
    }
}
