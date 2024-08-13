
public class Folding {
    private AminoAcid[] folding;
    private Position[] positions;

    public Folding(AminoAcid[] aminoAcids) {
        folding = aminoAcids;
    }

    public void calculatePositions() {
        positions = new Position[folding.length];
        Position position = new Position(0, 0);
        positions[0] = position;

        for (int i = 1; i < folding.length; i++) {
            Direction directionPrevAminoAcid = folding[i - 1].getDirection();
            switch (directionPrevAminoAcid) {
                case NORTH:
                    position = new Position(position.getX(), position.getY() + 1);
                    break;
                case EAST:
                    position = new Position(position.getX() + 1, position.getY());
                    break;
                case SOUTH:
                    position = new Position(position.getX(), position.getY() - 1);
                    break;
                case WEST:
                    position = new Position(position.getX() - 1, position.getY());
                    break;
            }
            positions[i] = position;
        }
    }

    public double fitness() {
        double fitness = 0;
        double hydrophobicBonds = 0;
        double overlappings = 0;

        Position positionCurrent = new Position(0, 0);
        Position positionNext = new Position(0, 0);

        for (int i = 0; i < folding.length - 1; i++) {
            for (int j = i + 2; j < folding.length; j++) {
                positionCurrent = positions[i];
                positionNext = positions[j];

                if (positionCurrent.getX() == positionNext.getX() && positionCurrent.getY() == positionNext.getY()) {
                    System.out.println("Overlapping between amino acids " + i + " and " + j);
                    overlappings++;
                } else if (positionCurrent.isAdjacent(positionNext)) {
                    if (folding[i].getType() == Type.H && folding[j].getType() == Type.H) {
                        System.out.println("Hydrophobic bond between amino acids " + i + " and " + j);
                        hydrophobicBonds++;
                    }
                }
            }
        }

        fitness = hydrophobicBonds / (overlappings + 1);
        return fitness;
    }

    public int getLength() {
        return folding.length;
    }

    public AminoAcid getFolding(int i) {
        return folding[i];
    }

    public Position getPositions(int i) {
        return positions[i];
    }
}
