package com.itheima.pinda.algorithm;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Population {

    private final List<VRPSolution> solutions;

    public Population(int capacity) {
        this.solutions = new ArrayList<>(capacity);
    }

    public void addSolution(VRPSolution solution) {
        solutions.add(solution);
    }

    public VRPSolution getSolution(int index) {
        return solutions.get(index);
    }

    public List<VRPSolution> getSolutions() {
        return solutions;
    }

    public int size() {
        return solutions.size();
    }

    public void sortByFitness() {
        solutions.sort(Comparator.comparingDouble(VRPSolution::getFitness));
    }

    public VRPSolution getBestSolution() {
        if (solutions.isEmpty()) {
            return null;
        }
        sortByFitness();
        return solutions.get(0);
    }
}
