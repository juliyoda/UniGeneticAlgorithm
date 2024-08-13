
public class Main {
    public static void main(String[] args) {
        Folding folding1 = new Folding(new AminoAcid[] {
            new AminoAcid(Direction.NORTH, Type.H),
            new AminoAcid(Direction.WEST, Type.P),
            new AminoAcid(Direction.SOUTH, Type.H),
            new AminoAcid(Direction.WEST, Type.H),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.EAST, Type.P),
            new AminoAcid(Direction.EAST, Type.H),
        });

        Folding folding2 = new Folding(new AminoAcid[] {
            new AminoAcid(Direction.NORTH, Type.H),
            new AminoAcid(Direction.WEST, Type.P),
            new AminoAcid(Direction.SOUTH, Type.H),
            new AminoAcid(Direction.WEST, Type.H),
            new AminoAcid(Direction.SOUTH, Type.P),
            new AminoAcid(Direction.EAST, Type.P),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.EAST, Type.H),
        });

        folding1.calculatePositions();
        folding2.calculatePositions();

        System.out.println("Fitness 1: " + folding1.fitness());
        System.out.println("Fitness 2: " + folding2.fitness());
    }
}
