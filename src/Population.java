import java.util.Random;

public class Population {
    private Folding[] population;
    private final int POPULATION_SIZE;
    private double avgFitness;
    private double totalFitness;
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
        bestCandidateOfGen = population[0];
        bestCandidateOverall = population[0];
    }

    public void evaluation() {
        double averageFitness;
        double totalFitness = 0;
        //calculate average fitness in this population
        System.out.println(population.length);
        System.out.println(POPULATION_SIZE);

        for (int i = 0; i < POPULATION_SIZE; i++) {
            System.out.println(population[i]);
            totalFitness += population[i].fitness();
        }
        this.totalFitness = totalFitness;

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
        System.out.println("Fitness Proportionate");
        double[] probabilities = new double[POPULATION_SIZE];
        for (int i = 0; i < POPULATION_SIZE; i++) {
            if(i == 0){
                probabilities[i] = population[i].getFitness()/totalFitness;

                System.out.println("Probabilities: " + population[i].getFitness()/totalFitness);

            }
            else{
                probabilities[i] += probabilities[i-1]+(population[i].getFitness()/totalFitness);
            }
        }



        Random random = new Random();
        Folding[] nextGeneration = new Folding[POPULATION_SIZE];
        for (int i = 0; i < POPULATION_SIZE; i++) {
            double randomValue = random.nextDouble();

            for (int j = 0; j < probabilities.length; j++) {

                if(probabilities[j] >= randomValue){
                    nextGeneration[i] = population[j].clone();
                    System.out.println(nextGeneration[i]);
                }
            }
        }
        population = nextGeneration;

    }

    public void crossover() {

    }

    public void mutation() {

    }

    public double getAvgFitness() {
        return avgFitness;
    }

    public Folding getFitnessBestCandidateOfGen() {
        return bestCandidateOfGen;
    }

    public Folding getFitnessBestCandidateOverall() {
        return bestCandidateOverall;
    }
}
