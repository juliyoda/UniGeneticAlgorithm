import java.io.*;

public class Log {
    public Log() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt"))) {
            //writer.write("Gen\tFit\t\t\tBestGen\t\tBestOverall\tBondsOverall\tOverlappingsOverall");
            //writer.newLine();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void log(int genNumber, Population population, boolean dynamicMutationRate) {
        AminoAcidSequence aminoAcidSequence = population.getAminoAcidSequence();

        double avgFitness = population.getAvgFitness();
        double fitnessBestCandidateOfGen = population.getBestCandidateOfGen().getFitness(aminoAcidSequence);
        double fitnessBestCandidateOverall = population.getBestCandidateOverall().getFitness(aminoAcidSequence);
        double bondsBestCandidateOverall = population.getBestCandidateOverall().getHydrophobicBonds();
        double overlappingsBestCandidateOverall = population.getBestCandidateOverall().getOverlappings();

        String text;

        if(dynamicMutationRate) {
            double mutationRate = population.getMutationRate();

            text = String.format("%2d\t%f\t%f\t%f\t%f\t%f\t%f", genNumber, avgFitness, fitnessBestCandidateOfGen, fitnessBestCandidateOverall, bondsBestCandidateOverall, overlappingsBestCandidateOverall, mutationRate);
        } else {
            text = String.format("%2d\t%f\t%f\t%f\t%f\t%f", genNumber, avgFitness, fitnessBestCandidateOfGen, fitnessBestCandidateOverall, bondsBestCandidateOverall, overlappingsBestCandidateOverall);
        }

        System.out.println(text);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt", true))) {
            writer.write(text);
            writer.newLine();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
