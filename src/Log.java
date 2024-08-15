import java.io.*;

public class Log {

    public void log(int genNumber, Population population) {
        double avgFitness = population.getAvgFitness();
        double fitnessBestCandidateOfGen = population.getFitnessBestCandidateOfGen().getFitness();
        double fitnessBestCandidateOverall = population.getFitnessBestCandidateOverall().getFitness();
        double bondsBestCandidateOverall = population.getFitnessBestCandidateOverall().getHydrophobicBonds();
        double overlappingsBestCandidateOverall = population.getFitnessBestCandidateOverall().getOverlappings();

        //population.getFitnessBestCandidateOverall().visualize();

        String text = String.format("%2d\t%f\t%f\t%f\t%f\t%f", genNumber, avgFitness, fitnessBestCandidateOfGen, fitnessBestCandidateOverall, bondsBestCandidateOverall, overlappingsBestCandidateOverall);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("results.text", true))){
            writer.write(text);
            writer.newLine();
        }
        catch(IOException ex){
            ex.printStackTrace();
        }
    }
}
