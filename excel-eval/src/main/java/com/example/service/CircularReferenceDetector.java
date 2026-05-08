package com.example.service;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// Separate class for circular reference detection
class CircularReferenceDetector {
    public boolean hasCircularReference(String startCell, Map<String, Set<String>> dependencies) {
        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();
        return hasCircularReferenceHelper(startCell, visited, recursionStack, dependencies);
    }

    private boolean hasCircularReferenceHelper(String cell, Set<String> visited, Set<String> recursionStack, Map<String, Set<String>> dependencies) {
        if (recursionStack.contains(cell)) {
            return true;
        }
        if (visited.contains(cell)) {
            return false;
        }

        visited.add(cell);
        recursionStack.add(cell);

        Set<String> cellDependencies = dependencies.get(cell);
        if (cellDependencies != null) {
            for (String dependency : cellDependencies) {
                if (hasCircularReferenceHelper(dependency, visited, recursionStack, dependencies)) {
                    return true;
                }
            }
        }

        recursionStack.remove(cell);
        return false;
    }
}
