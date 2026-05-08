package com.example.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Separate class for dependency management
class DependencyManager {
    private final Map<String, Set<String>> dependents = new HashMap<>(); // used for recalculation when a cell changes

    private final Map<String, Set<String>> dependencies = new HashMap<>(); // what each cell depends on

    public void addDependencies(String cellId, Set<String> cellDependencies) {
        if (cellDependencies.isEmpty()) {
            return;
        }

        // Store what this cell depends on
        dependencies.put(cellId, new HashSet<>(cellDependencies));

        // Add to dependents map
        for (String dependency : cellDependencies) {
            dependents.computeIfAbsent(dependency, k -> new HashSet<>()).add(cellId);
        }
    }

    public void clearCellDependencies(String cellId) {
        Set<String> oldDependencies = dependencies.get(cellId);
        if (oldDependencies != null) {
            for (String dependency : oldDependencies) {
                Set<String> deps = dependents.get(dependency);
                if (deps != null) {
                    deps.remove(cellId);
                    if (deps.isEmpty()) {
                        dependents.remove(dependency);
                    }
                }
            }
            dependencies.remove(cellId);
        }
    }

    public Set<String> getDependents(String cellId) {
        return dependents.getOrDefault(cellId, Collections.emptySet());
    }

    public Map<String, Set<String>> getDependencies() {
        return Collections.unmodifiableMap(dependencies);
    }

    public List<String> getCalculationOrder(Set<String> cellsToCalculate) {
        List<String> result = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        for (String cell : cellsToCalculate) {
            if (!visited.contains(cell)) {
                topologicalSort(cell, visited, result, cellsToCalculate);
            }
        }
        return result;
    }

    private void topologicalSort(String cell, Set<String> visited, List<String> result, Set<String> relevantCells) {
        visited.add(cell);

        Set<String> cellDependencies = dependencies.get(cell);
        if (cellDependencies != null) {
            for (String dependency : cellDependencies) {
                if (relevantCells.contains(dependency) && !visited.contains(dependency)) {
                    topologicalSort(dependency, visited, result, relevantCells);
                }
            }
        }
        result.add(cell);
    }
}