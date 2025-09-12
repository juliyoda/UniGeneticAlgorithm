# UniGeneticAlgorithm

A Java implementation of a genetic algorithm for simulating protein folding using the 2D Hydrophobic-Polar (HP) model. The project demonstrates evolutionary computation techniques applied to the protein structure prediction problem.

## Overview

This project uses a genetic algorithm to find optimal or near-optimal foldings of protein sequences modeled as binary strings (hydrophilic "0" and hydrophobic "1" amino acids). The folding is simulated on a 2D lattice, and fitness is evaluated based on hydrophobic bonds and overlaps.

## How It Works

1. **Initialization**:  
   The population of random foldings is generated for a given HP sequence.

2. **Evaluation**:  
   Each folding is evaluated for fitness based on the number of hydrophobic bonds and overlaps.

3. **Selection**:  
   Either tournament or fitness-proportionate selection is used to choose parents for the next generation.

4. **Crossover and Mutation**:  
   Foldings are recombined and mutated to explore the solution space, with optional dynamic mutation rate.

5. **Visualization**:  
   The best folding found is visualized and saved as an image.

6. **Logging**:  
   Fitness and statistics are logged each generation for analysis.
