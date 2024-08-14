import java.util.Random;

public class Population {
    private Folding[] population;
    private final int POPULATION_SIZE;

    public Population(int populationSize, String aminoAcidSequence) {
        int aminoAcidSequenceLength = aminoAcidSequence.length();

        population = new Folding[populationSize];
        POPULATION_SIZE = populationSize;

        Direction[] directions = new Direction[aminoAcidSequenceLength];

        Random random = new Random();

        for(int i = 0; i < populationSize; i++) {
            for (int j = 0; j < aminoAcidSequenceLength - 2; j++) {
                int randomNumber = random.nextInt(4);

                Direction randomDirection = switch (randomNumber) {
                    case 0 -> Direction.NORTH;
                    case 1 -> Direction.EAST;
                    case 2 -> Direction.SOUTH;
                    case 3 -> Direction.WEST;
                    default -> Direction.NONE;
                };

                directions[j] = randomDirection;
            }
            directions[aminoAcidSequenceLength - 1] = Direction.NONE;

            population[i] = new Folding(aminoAcidSequence, directions);
        }
    }

    public void evaluation() {

    }

    public void selection() {

    }

    public void crossover() {

    }

    public void mutation() {

    }
}
