import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Population {
    private Folding[] population;
    private final AminoAcidSequence aminoAcidSequence;

    private final int POPULATION_SIZE;
    private final float MUTATION_RATE = 0.01f;
    private final float CROSSOVER_RATE = 0.25f;
    private double avgFitness;
    private double totalFitness;
    private Folding bestCandidateOfGen;
    private Folding bestCandidateOverall;


    public Population(int populationSize, String aminoAcidSequence) {
        this.aminoAcidSequence = new AminoAcidSequence(aminoAcidSequence);
        int aminoAcidSequenceLength = aminoAcidSequence.length();

        population = new Folding[populationSize];
        POPULATION_SIZE = populationSize;

        Direction[] directions = new Direction[aminoAcidSequenceLength];

        Random random = new Random();

        for (int i = 0; i < populationSize; i++) {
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

            population[i] = new Folding(directions, aminoAcidSequenceLength);
        }
        bestCandidateOfGen = population[0];
        bestCandidateOverall = population[0];
    }

    public void evaluation() {
        double averageFitness;
        double totalFitness = 0;
        //calculate average fitness in this population

        for (int i = 0; i < POPULATION_SIZE; i++) {
            totalFitness += population[i].fitness(aminoAcidSequence);
        }
        this.totalFitness = totalFitness;

        averageFitness = totalFitness / POPULATION_SIZE;

        this.avgFitness = averageFitness;

        //find the best candidate
        bestCandidateOfGen = population[0];

        for (int i = 0; i < POPULATION_SIZE; i++) {
            if (population[i].getFitness() > bestCandidateOfGen.getFitness()) {
                bestCandidateOfGen = population[i];
            }
            if (population[i].getFitness() > bestCandidateOverall.getFitness()) {
                bestCandidateOverall = bestCandidateOfGen;
            }
        }
    }

    public void fitnessProportionateSelection() {
        double[] cumulativeProbabilities = new double[POPULATION_SIZE];
        cumulativeProbabilities[0] = population[0].getFitness() / totalFitness;

        for (int i = 1; i < POPULATION_SIZE; i++) {
            cumulativeProbabilities[i] = cumulativeProbabilities[i - 1] + (population[i].getFitness() / totalFitness);

        }

        Random random = new Random();
        Folding[] nextGeneration = new Folding[POPULATION_SIZE];

        for (int i = 0; i < POPULATION_SIZE; i++) {
            double randomValue = random.nextDouble();

            for (int j = 0; j < POPULATION_SIZE; j++) {
                if (cumulativeProbabilities[j] >= randomValue) {
                    nextGeneration[i] = population[j].clone();
                    break;
                }
            }
        }
        population = nextGeneration;
    }

    public void mutation() {
        int sequenceLength = aminoAcidSequence.getSequenceLength();
        int genesToMutate = (int) ((POPULATION_SIZE * (sequenceLength - 1)) * MUTATION_RATE);

        Random random = new Random();

        Set<String> gamba = new java.util.HashSet<>();

        for (int i = 0; i < genesToMutate; i++) {
            int randomCandidate = random.nextInt(POPULATION_SIZE);
            int randomGene = random.nextInt(sequenceLength * 2 - 2);

            String gene = randomCandidate + "" + randomGene;

            if (gamba.contains(gene)) {
                i--;
            } else {
                gamba.add(gene);

                population[randomCandidate].mutate(randomGene);
            }
        }
    }

    public void crossover() {
        int sequenceLength = aminoAcidSequence.getSequenceLength();
        int numberCrossovers = (int) ((POPULATION_SIZE * CROSSOVER_RATE) / 2);

        Random random = new Random();

        Set<Integer> gamba = new java.util.HashSet<>();

        for (int i = 0; i < numberCrossovers; i++) {
            int randomCandidate1 = random.nextInt(POPULATION_SIZE);
            int randomCandidate2 = random.nextInt(POPULATION_SIZE);

            if (randomCandidate1 == randomCandidate2) {
                i--;
            } else if (gamba.contains(randomCandidate1) && gamba.contains(randomCandidate2)){
                i--;
            } else {
                gamba.add(randomCandidate1);
                gamba.add(randomCandidate2);

                int cutPoint = (random.nextInt(sequenceLength * 2 - 3)) + 1;

                String candidate1LeftSide = population[randomCandidate1].getCutLeftSide(cutPoint);
                String candidate2LeftSide = population[randomCandidate2].getCutLeftSide(cutPoint);

                population[randomCandidate1].crossover(candidate2LeftSide, cutPoint);
                population[randomCandidate2].crossover(candidate1LeftSide, cutPoint);
            }
        }

    }

    public double getAvgFitness() {
        return avgFitness;
    }

    public Folding getBestCandidateOfGen() {
        return bestCandidateOfGen;
    }

    public Folding getBestCandidateOverall() {
        return bestCandidateOverall;
    }

    public void visualizeBestCandidateOverall() {
        bestCandidateOverall.visualize("bestCandidateOverall.png", aminoAcidSequence);
    }

    public Folding[] getPopulation() {
        return population;
    }
}
