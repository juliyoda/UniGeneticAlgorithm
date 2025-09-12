# UniGeneticAlgorithm

A Java implementation of a genetic algorithm for solving the 2D HP (Hydrophobic-Polar) model protein folding problem.

## Overview

The HP model is a simplified representation of protein folding where amino acids are classified as either hydrophobic (H) or polar (P). The goal is to find a folding configuration that maximizes hydrophobic contacts while avoiding spatial overlaps, simulating the natural tendency of hydrophobic amino acids to cluster together in protein structures.

This project uses a genetic algorithm to evolve optimal protein folding solutions through:
- **Selection**: Tournament selection or fitness proportionate selection
- **Crossover**: Single-point crossover on binary genotype representations
- **Mutation**: Bit-flip mutations with dynamic mutation rates
- **Fitness**: Maximizes hydrophobic bonds while penalizing overlaps

## Features

- **Genetic Algorithm Implementation**: Complete GA with selection, crossover, and mutation operators
- **Dynamic Mutation Rate**: Adaptive mutation rate that responds to evolutionary progress
- **Multiple Selection Methods**: Tournament selection and fitness proportionate selection
- **Visualization**: Generates PNG images of the best folding solutions
- **Benchmark Sequences**: Includes standard HP model test sequences (20-64 amino acids)
- **Detailed Logging**: Tracks evolutionary progress with fitness metrics
- **Binary Encoding**: Efficient binary representation of folding directions

## Algorithm Details

### Representation
- Proteins are encoded as binary strings where directions are represented as:
  - `00` = NORTH
  - `01` = EAST  
  - `11` = SOUTH
  - `10` = WEST
  - `NN` = NONE (for the last amino acid)

### Fitness Function
```
fitness = (hydrophobic_bonds + 1) / (overlappings + 1)²
```
- Maximizes hydrophobic contacts between adjacent H amino acids
- Heavily penalizes spatial overlaps (amino acids occupying the same position)

### Parameters
- **Population Size**: 10,000 individuals
- **Generations**: 1,000
- **Tournament Size**: 1% of population (100 individuals)
- **Crossover Rate**: Configurable (implemented in Population.java)
- **Mutation Rate**: Dynamic, starting at 1% (0.01)

## Installation & Usage

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- No external dependencies required

### Compilation
```bash
javac -cp src src/*.java
```

### Running the Algorithm
```bash
java -cp src Main
```

The program will:
1. Run the genetic algorithm on the default sequence (SEQ64)
2. Output generation-by-generation progress to the console
3. Save detailed results to `results.txt`
4. Generate a visualization of the best solution as `bestCandidateOverall.png`

### Customizing the Sequence
To run with different sequences, modify the `Main.java` file:

```java
public class Main {
    public static void main(String[] args) {
        GeneticAlgorithm geneticAlgorithm = new GeneticAlgorithm();
        
        // Use one of the predefined sequences
        geneticAlgorithm.geneticAlgorithm(Examples.SEQ20);
        // Or provide your own sequence
        geneticAlgorithm.geneticAlgorithm("10100110100101100101");
    }
}
```

## Example Sequences

The project includes several benchmark sequences from the literature:

| Sequence | Length | String |
|----------|--------|--------|
| SEQ20 | 20 | `10100110100101100101` |
| SEQ24 | 24 | `110010010010010010010011` |
| SEQ25 | 25 | `0010011000011000011000011` |
| SEQ36 | 36 | `000110011000001111111001100001100100` |
| SEQ48 | 48 | `001001100110000011111111110000001100110010011111` |
| SEQ50 | 50 | `11010101011110100010001000010001000101111010101011` |
| SEQ60 | 60 | `001110111111110001111111111010001111111111110000111111011010` |
| SEQ64 | 64 | `1111111111110101001100110010011001100100110011001010111111111111` |

*Sequences from: Ron Unger, John Moult: "Genetic Algorithms for Protein Folding Simulations", Journal of Molecular Biology, Vol. 231, No. 1, May 1993*

## Output

### Console Output
The algorithm prints generation-by-generation statistics:
```
Gen  AvgFitness   BestGenFitness  BestOverallFitness  HydrophobicBonds  Overlappings  MutationRate
0    0.025026     0.166667        0.166667            23.000000         11.000000     0.010000
1    0.069949     0.408163        0.408163            19.000000         6.000000      0.010000
...
```

### Files Generated
- **`results.txt`**: Complete log of evolutionary progress
- **`bestCandidateOverall.png`**: Visual representation of the best folding solution
  - Black squares: Hydrophobic (H) amino acids
  - Gray squares: Polar (P) amino acids
  - Lines: Connections between consecutive amino acids
  - Numbers: Amino acid sequence positions

## Project Structure

```
src/
├── Main.java                 # Entry point
├── GeneticAlgorithm.java     # Core GA implementation
├── Population.java           # Population management and genetic operators
├── Folding.java             # Individual solution representation
├── AminoAcidSequence.java   # Sequence handling
├── Examples.java            # Benchmark sequences
├── Log.java                 # Results logging
├── Direction.java           # Direction enumeration
├── Position.java            # 2D position representation
└── Type.java                # Amino acid type enumeration
```

## Configuration

Key parameters can be modified in `GeneticAlgorithm.java`:

```java
private final int POPULATION_SIZE = 10000;      // Population size
private final int MAX_GENERATIONS = 1000;       // Number of generations
private final boolean TOURNAMENT_SELECTION = true;  // Selection method
private final boolean DYNAMIC_MUTATION_RATE = true; // Adaptive mutation
```

Additional parameters in `Population.java`:
- `BASE_MUTATION_RATE`: Starting mutation rate
- `CROSSOVER_RATE`: Crossover probability
- Tournament size and selection pressure

## Technical Notes

- The algorithm uses a 2D lattice model where amino acids are placed on grid positions
- Folding directions determine the path through the lattice
- Distance calculations use Manhattan distance for efficiency
- The visualization automatically handles overlapping amino acids by stacking them
- Dynamic mutation rate adapts based on evolutionary progress and stagnation

## License

This project appears to be for educational/research purposes. Please check with the original author for specific licensing terms.

## References

- Ron Unger, John Moult: "Genetic Algorithms for Protein Folding Simulations", Journal of Molecular Biology, Vol. 231, No. 1, May 1993
- HP model: Ken A. Dill: "Theory for the folding and stability of globular proteins", Biochemistry, 1985