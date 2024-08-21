public class GeneticAlgorithm {
    private final int POPULATION_SIZE = 1000;
    private final int MAX_GENERATIONS = 10000;

    private final boolean TOURNAMENT_SELECTION = false;
    private final boolean DYNAMIC_MUTATION_RATE = true;

    public GeneticAlgorithm() {


    }

    public void geneticAlgorithm(String aminoAcidSequence) {
        int generation = 0;
        Population population = new Population(POPULATION_SIZE, DYNAMIC_MUTATION_RATE, aminoAcidSequence);
        population.evaluation();

        Log log = new Log();
        log.log(generation, population, DYNAMIC_MUTATION_RATE);
        while (generation < MAX_GENERATIONS) {
            generation++;

            if (TOURNAMENT_SELECTION) {
                population.tournamentSelection();
            } else {
                population.fitnessProportionateSelection();
            }

            population.crossover();
            population.mutation();
            population.evaluation();

            log.log(generation, population, DYNAMIC_MUTATION_RATE);
        }

        population.visualizeBestCandidateOverall();
    }
}
