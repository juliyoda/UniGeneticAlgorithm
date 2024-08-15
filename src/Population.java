import java.util.Random;

public class Population {
    private Folding[] population;
    private final int POPULATION_SIZE;
    private double avgFitness;
    private Folding bestCandidateOfGen;
    private Folding bestCandidateOverall;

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
        double averageFitness;
        double totalFitness = 0;
        //calculate average fitness in this population
        for (int i = 0; i < POPULATION_SIZE; i++) {
            totalFitness += population[i].fitness();
        }

        averageFitness = totalFitness / POPULATION_SIZE;
        this.avgFitness = averageFitness;
        //return averageFitness;

        //find the best candidate
        for (int i = 0; i < POPULATION_SIZE; i++) {
            if (population[i].fitness() > bestCandidateOfGen.fitness()) {
                bestCandidateOfGen = population[i];

                if (bestCandidateOfGen.fitness() > bestCandidateOverall.fitness()) {
                    bestCandidateOverall = bestCandidateOfGen;
                }
            }
        }
    }

    public void fitnessProportionateSelection() {

    }

    public void crossover() {

    }

    public void mutation() {

    }

    public double getAvgFitness() {
        return avgFitness;
    }
}
