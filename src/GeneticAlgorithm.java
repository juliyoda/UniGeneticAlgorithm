public class GeneticAlgorithm {
    private final int POPULATION_SIZE;

    public GeneticAlgorithm(int populationSize) {
        POPULATION_SIZE = populationSize;
    }

    public void geneticAlgorithm(int maxGenerations, String aminoAcidSequence) {
        Population population = new Population(POPULATION_SIZE, aminoAcidSequence);
    }
}
