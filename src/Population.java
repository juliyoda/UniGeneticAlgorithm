import java.util.Random;
import java.util.Set;

public class Population {
    private Folding[] population;
    private final AminoAcidSequence aminoAcidSequence;

    private final int POPULATION_SIZE;
    private final boolean DYNAMIC_MUTATION_RATE_BOOL;

    private final float MIN_MUTATION_RATE = 0.001f;
    private final float MAX_MUTATION_RATE = 0.1f;
    private float DYNAMIC_MUTATION_RATE = 0.025f;
    private final float BASE_MUTATION_RATE = 0.01f;

    private final float CROSSOVER_RATE = 0.25f;

    private double oldAvgFitness;
    private double currentAvgFitness;
    private double totalFitness;
    private Folding bestCandidateOfGen;
    private Folding worstCandidateOfGen;
    private Folding bestCandidateOverall;

    Random random;


    public Population(int populationSize, boolean dynamicMutationRate, String aminoAcidSequence) {
        this.aminoAcidSequence = new AminoAcidSequence(aminoAcidSequence);
        int aminoAcidSequenceLength = aminoAcidSequence.length();

        population = new Folding[populationSize];
        POPULATION_SIZE = populationSize;

        DYNAMIC_MUTATION_RATE_BOOL = dynamicMutationRate;

        Direction[] directions = new Direction[aminoAcidSequenceLength];

        random = new Random(435345345);

        //349573486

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
            totalFitness += population[i].getFitness(aminoAcidSequence);
        }
        this.totalFitness = totalFitness;

        averageFitness = totalFitness / POPULATION_SIZE;

        this.currentAvgFitness = averageFitness;

        //find the best candidate
        bestCandidateOfGen = population[0];
        worstCandidateOfGen = population[0];

        for (int i = 0; i < POPULATION_SIZE; i++) {
            if (population[i].getFitness(aminoAcidSequence) > bestCandidateOfGen.getFitness(aminoAcidSequence)) {
                bestCandidateOfGen = population[i];
            }
            if (population[i].getFitness(aminoAcidSequence) < worstCandidateOfGen.getFitness(aminoAcidSequence)) {
                worstCandidateOfGen = population[i];
            }
            if (population[i].getFitness(aminoAcidSequence) > bestCandidateOverall.getFitness(aminoAcidSequence)) {
                bestCandidateOverall = bestCandidateOfGen;
            }
        }
    }

    public void fitnessProportionateSelection() {
        double[] cumulativeProbabilities = new double[POPULATION_SIZE];
        cumulativeProbabilities[0] = population[0].getFitness(aminoAcidSequence) / totalFitness;

        for (int i = 1; i < POPULATION_SIZE; i++) {
            cumulativeProbabilities[i] = cumulativeProbabilities[i - 1] + (population[i].getFitness(aminoAcidSequence) / totalFitness);

        }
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

    public void tournamentSelection() {
        int tournamentSize = (int) (POPULATION_SIZE * 0.05);

        Folding[] nextGeneration = new Folding[POPULATION_SIZE];

        Folding bestCandidate = null;

        for (int i = 0; i < POPULATION_SIZE; i++) {
            for (int j = 0; j < tournamentSize; j++) {
                int randomCandidate = random.nextInt(POPULATION_SIZE);

                Folding currentCandidate = population[randomCandidate];

                if (j == 0) {
                    bestCandidate = currentCandidate;
                } else if (currentCandidate.getFitness(aminoAcidSequence) > bestCandidate.getFitness(aminoAcidSequence)) {
                    bestCandidate = currentCandidate;
                }
            }
            nextGeneration[i] = bestCandidate.clone();
        }
        population = nextGeneration;
    }

    public void mutation() {
        int sequenceLength = aminoAcidSequence.getSequenceLength();

        if (DYNAMIC_MUTATION_RATE_BOOL) {
            dynamicMutationRate();
        } else {
            DYNAMIC_MUTATION_RATE = BASE_MUTATION_RATE;
        }

        int genesToMutate = (int) ((POPULATION_SIZE * (sequenceLength - 1)) * DYNAMIC_MUTATION_RATE);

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

        Set<Integer> gamba = new java.util.HashSet<>();

        for (int i = 0; i < numberCrossovers; i++) {
            int randomCandidate1 = random.nextInt(POPULATION_SIZE);
            int randomCandidate2 = random.nextInt(POPULATION_SIZE);

            if (randomCandidate1 == randomCandidate2) {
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

    public void dynamicMutationRate() {

        double worstCandidateOfGenFitness = worstCandidateOfGen.getFitness(aminoAcidSequence);
        double bestCandidateOfGenFitness = bestCandidateOfGen.getFitness(aminoAcidSequence);
        double percentageOfMaxFitness = bestCandidateOfGenFitness * 0.99;
        double multipleOfAvgFitness = currentAvgFitness * 2.5;

        /*if (oldAvgFitness == 0) {
            oldAvgFitness = currentAvgFitness;
        }*/
        double differenceWorstBest = bestCandidateOfGenFitness - worstCandidateOfGenFitness;
        double percentageDifferenceWorstBest = (worstCandidateOfGenFitness)/2;
        //System.out.println(differenceWorstBest);
        //double averageFitnessDelta = Math.abs(currentAvgFitness - oldAvgFitness);

        if(bestCandidateOfGenFitness > multipleOfAvgFitness){
            DYNAMIC_MUTATION_RATE *= 0.9f;
        } else if (differenceWorstBest < multipleOfAvgFitness){
            DYNAMIC_MUTATION_RATE *= 1.1f;
        }
        /*if (averageFitnessDelta < 0.0001) {
            DYNAMIC_MUTATION_RATE *= 1.1f;
        } else if (averageFitnessDelta > 0.7) {
            DYNAMIC_MUTATION_RATE *= 0.98f;
        }*/

        /*
        else {
            if (currentAvgFitness > oldAvgFitness) {
                DYNAMIC_MUTATION_RATE -= 0.0001f;
            } else {
                DYNAMIC_MUTATION_RATE += 0.0001f;
            }
            oldAvgFitness = currentAvgFitness;
        }*/

        if (DYNAMIC_MUTATION_RATE < MIN_MUTATION_RATE) {
            DYNAMIC_MUTATION_RATE = MIN_MUTATION_RATE;
        } else if (DYNAMIC_MUTATION_RATE > MAX_MUTATION_RATE) {
            DYNAMIC_MUTATION_RATE = MAX_MUTATION_RATE;
        }



        //oldAvgFitness = currentAvgFitness;

        if (DYNAMIC_MUTATION_RATE < 0) {
            DYNAMIC_MUTATION_RATE = 0;
        }
    }

    public double getAvgFitness() {
        return currentAvgFitness;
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

    public AminoAcidSequence getAminoAcidSequence() {
        return aminoAcidSequence;
    }

    public float getMutationRate() {
        return DYNAMIC_MUTATION_RATE;
    }
}
