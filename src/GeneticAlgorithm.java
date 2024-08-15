public class GeneticAlgorithm {
    private final int POPULATION_SIZE;

    public GeneticAlgorithm(int populationSize) {
        POPULATION_SIZE = populationSize;
    }

    public void geneticAlgorithm(int maxGenerations, String aminoAcidSequence) {
        int generation = 0;
        Population population = new Population(POPULATION_SIZE, aminoAcidSequence);
        population.getBestCandidateOverall().visualize("firstCandidate.png");
        population.evaluation();

        Log log = new Log();
        log.log(generation, population);
        while (generation < maxGenerations) {
            generation++;

            population.fitnessProportionateSelection();
            population.evaluation();

            log.log(generation, population);
        }

        population.getBestCandidateOverall().visualize("bestCandidateOverall.png");
    }
}
