import java.util.Random;

public class Population {
    private Folding[] population;
    private final int POPULATION_SIZE;
    private double avgFitness;
    private Folding bestCandidate;

    public Population(int populationSize, String aminoAcidSequence) {
        int aminoAcidSequenceLength = aminoAcidSequence.length();

        population = new Folding[populationSize];
        POPULATION_SIZE = populationSize;

        Direction[] directions = new Direction[aminoAcidSequenceLength];

        Random random = new Random();

        for(int i = 0; i < populationSize; i++) {
            for (int j = 0; j < aminoAcidSequenceLength - 1; j++) {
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
        //calculate average fitness in this population

        //find the best candidate

    }

    public void selection() {

    }

    public void crossover() {

    }

    public void mutation() {

    }
}
