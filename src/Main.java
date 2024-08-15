
public class Main {
    public static void main(String[] args) {
        GeneticAlgorithm geneticAlgorithm = new GeneticAlgorithm(100);

        geneticAlgorithm.geneticAlgorithm(100, "1001001010101111");

        /*
        Folding folding1 = new Folding(new AminoAcid[] {
            new AminoAcid(Direction.NORTH, Type.H),
            new AminoAcid(Direction.WEST, Type.P),
            new AminoAcid(Direction.SOUTH, Type.H),
            new AminoAcid(Direction.WEST, Type.H),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.EAST, Type.P),
            new AminoAcid(Direction.NONE, Type.H),
        });

        Folding folding2 = new Folding(new AminoAcid[] {
            new AminoAcid(Direction.NORTH, Type.H),
            new AminoAcid(Direction.WEST, Type.P),
            new AminoAcid(Direction.SOUTH, Type.H),
            new AminoAcid(Direction.WEST, Type.H),
            new AminoAcid(Direction.SOUTH, Type.P),
            new AminoAcid(Direction.EAST, Type.P),
            new AminoAcid(Direction.NORTH, Type.P),
            new AminoAcid(Direction.NONE, Type.H),
        });

        System.out.println("Fitness 1: " + folding1.fitness());
        System.out.println("Fitness 2: " + folding2.fitness());

        for (int i = 0; i < folding1.getLength(); i++) {
            folding1.getPositions(i);
        }

        folding1.visualize();

         */
    }
}
