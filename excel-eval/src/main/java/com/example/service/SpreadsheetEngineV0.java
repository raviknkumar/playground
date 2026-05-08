package com.example.service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SpreadsheetEngineV0 {

    // Storage for cell data
    private final Map<String, Cell> cells = new HashMap<>();

    // Dependency tracking: cell -> set of cells that depend on it
    private final Map<String, Set<String>> dependents = new HashMap<>();

    // Reverse dependencies: cell -> set of cells it depends on
    private final Map<String, Set<String>> dependencies = new HashMap<>();

    // Pattern to match cell references like A1, B2, etc.
    private static final Pattern CELL_REFERENCE_PATTERN = Pattern.compile("[A-Z]+\\d+");

    /**
     * Set a cell value - can be number, string, boolean, or formula
     */
    public void setCellValue(String cellId, Object value) {
        // Remove old dependencies if cell existed
        clearCellDependencies(cellId);

        Cell cell = new Cell(cellId, value);
        cells.put(cellId, cell);

        // If it's a formula, extract dependencies
        if (value instanceof String && ((String) value).startsWith("=")) {
            extractAndStoreDependencies(cellId, (String) value);
        }

        // Recalculate all dependent cells
        recalculateDependents(cellId);
        cell.recalculate(this);
    }

    /**
     * Get the evaluated value of a cell
     */
    public Object getCellValue(String cellId) {
        Cell cell = cells.get(cellId);
        if (cell == null) {
            return 0; // Default value for empty cells in calculations
        }

        return cell.getEvaluatedValue();
    }

    /**
     * Extract cell references from a formula and store dependency relationships
     */
    private void extractAndStoreDependencies(String cellId, String formula) {
        Set<String> cellDependencies = new HashSet<>();
        Matcher matcher = CELL_REFERENCE_PATTERN.matcher(formula);

        while (matcher.find()) {
            String referencedCell = matcher.group();
            cellDependencies.add(referencedCell);

            // Add to dependents map: referencedCell -> cellId depends on it
            dependents.computeIfAbsent(referencedCell, k -> new HashSet<>()).add(cellId);
        }

        // Store what this cell depends on
        if (!cellDependencies.isEmpty()) {
            dependencies.put(cellId, cellDependencies);
        }

        // Check for circular references
        if (hasCircularReference(cellId)) {
            throw new IllegalArgumentException("Circular reference detected for cell " + cellId);
        }
    }

    /**
     * Check if adding this cell creates a circular reference
     */
    private boolean hasCircularReference(String startCell) {
        Set<String> visited = new HashSet<>();
        Set<String> recursionStack = new HashSet<>();
        return hasCircularReferenceHelper(startCell, visited, recursionStack);
    }

    private boolean hasCircularReferenceHelper(String cell, Set<String> visited, Set<String> recursionStack) {
        if (recursionStack.contains(cell)) {
            return true; // Circular reference found
        }

        if (visited.contains(cell)) {
            return false; // Already processed this path
        }

        visited.add(cell);
        recursionStack.add(cell);

        Set<String> cellDependencies = dependencies.get(cell);
        if (cellDependencies != null) {
            for (String dependency : cellDependencies) {
                if (hasCircularReferenceHelper(dependency, visited, recursionStack)) {
                    return true;
                }
            }
        }

        recursionStack.remove(cell);
        return false;
    }

    /**
     * Clear all dependencies for a cell
     */
    private void clearCellDependencies(String cellId) {
        Set<String> oldDependencies = dependencies.get(cellId);
        if (oldDependencies != null) {
            // Remove this cell from dependents of cells it used to depend on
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

    /**
     * Recalculate all cells that depend on the given cell
     */
    private void recalculateDependents(String cellId) {
        Set<String> cellDependents = dependents.get(cellId);
        if (cellDependents != null) {
            // Use topological sort to ensure correct calculation order
            List<String> calculationOrder = getCalculationOrder(cellDependents);

            for (String dependent : calculationOrder) {
                Cell cell = cells.get(dependent);
                if (cell != null && cell.isFormula()) {
                    cell.recalculate(this);
                }
            }
        }
    }

    /**
     * Get the correct order to recalculate dependent cells
     */
    private List<String> getCalculationOrder(Set<String> cellsToCalculate) {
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

    /**
     * Inner class representing a single cell
     */
    private static class Cell {
        private final String cellId;
        private final Object rawValue;
        private Object evaluatedValue;

        public Cell(String cellId, Object rawValue) {
            this.cellId = cellId;
            this.rawValue = rawValue;
            this.evaluatedValue = rawValue;
        }

        public boolean isFormula() {
            return rawValue instanceof String && ((String) rawValue).startsWith("=");
        }

        public Object getEvaluatedValue() {
            // If not yet evaluated, return the raw value for non-formulas
            if (evaluatedValue == null && !isFormula()) {
                return rawValue;
            }
            return evaluatedValue;
        }

        public void recalculate(SpreadsheetEngineV0 engine) {
            if (isFormula()) {
                try {
                    evaluatedValue = evaluateFormula((String) rawValue, engine);
                } catch (Exception e) {
                    evaluatedValue = "#ERROR";
                }
            } else {
                evaluatedValue = rawValue;
            }
        }

        /**
         * Simple formula evaluator - handles basic arithmetic and cell references
         */
        private Object evaluateFormula(String formula, SpreadsheetEngineV0 engine) {
            // Remove the '=' prefix
            String expression = formula.substring(1);

            // Replace cell references with their values
            Matcher matcher = CELL_REFERENCE_PATTERN.matcher(expression);
            StringBuffer sb = new StringBuffer();

            while (matcher.find()) {
                String cellRef = matcher.group();
                Object cellValue = engine.getCellValue(cellRef);

                // Convert to number for calculations
                double numValue = 0;
                if (cellValue instanceof Number) {
                    numValue = ((Number) cellValue).doubleValue();
                } else if (cellValue instanceof String) {
                    try {
                        numValue = Double.parseDouble((String) cellValue);
                    } catch (NumberFormatException e) {
                        numValue = 0;
                    }
                }

                matcher.appendReplacement(sb, String.valueOf(numValue));
            }
            matcher.appendTail(sb);

            // Evaluate the mathematical expression
            return evaluateExpression(sb.toString());
        }

        /**
         * Simple expression evaluator for basic arithmetic
         */
        private double evaluateExpression(String expression) {
            // This is a simplified evaluator. In production, you'd use a proper parser
            // or library like JEP (Java Expression Parser)

            try {
                // Handle basic operations: +, -, *, /
                expression = expression.replaceAll("\\s+", "");

                // Handle simple cases first
                if (!expression.contains("+") && !expression.contains("-") &&
                        !expression.contains("*") && !expression.contains("/")) {
                    return Double.parseDouble(expression);
                }

                // Split on operators but keep the operators
                List<String> tokens = new ArrayList<>();
                StringBuilder currentToken = new StringBuilder();

                for (int i = 0; i < expression.length(); i++) {
                    char c = expression.charAt(i);
                    if (c == '+' || c == '-' || c == '*' || c == '/') {
                        if (currentToken.length() > 0) {
                            tokens.add(currentToken.toString());
                            currentToken = new StringBuilder();
                        }
                        tokens.add(String.valueOf(c));
                    } else {
                        currentToken.append(c);
                    }
                }
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                }

                // Simple left-to-right evaluation (doesn't handle operator precedence properly)
                // In a real implementation, you'd use a proper expression parser
                if (tokens.size() < 3) {
                    return Double.parseDouble(tokens.get(0));
                }

                double result = Double.parseDouble(tokens.get(0));

                for (int i = 1; i < tokens.size(); i += 2) {
                    if (i + 1 >= tokens.size()) break;

                    String operator = tokens.get(i);
                    double operand = Double.parseDouble(tokens.get(i + 1));

                    switch (operator) {
                        case "+":
                            result += operand;
                            break;
                        case "-":
                            result -= operand;
                            break;
                        case "*":
                            result *= operand;
                            break;
                        case "/":
                            if (operand == 0) {
                                throw new ArithmeticException("Division by zero");
                            }
                            result /= operand;
                            break;
                    }
                }

                return result;
            } catch (Exception e) {
                throw new RuntimeException("Invalid expression: " + expression, e);
            }
        }
    }

    // Test and validation methods
    public static void main(String[] args) {
        SpreadsheetEngineV0 engine = new SpreadsheetEngineV0();

        try {
            // Test basic functionality
            System.out.println("=== Basic Tests ===");
            engine.setCellValue("A1", 13);
            engine.setCellValue("A2", 14);
            System.out.println("A1: " + engine.getCellValue("A1")); // Should be 13

            // Test formula
            engine.setCellValue("A3", "=A1+A2");
            System.out.println("A3 (=A1+A2): " + engine.getCellValue("A3")); // Should be 27

            // Test complex formula
            engine.setCellValue("A4", "=A1+A2+A3");
            System.out.println("A4 (=A1+A2+A3): " + engine.getCellValue("A4")); // Should be 54

            // Test dependency update
            System.out.println("\n=== Dependency Update Test ===");
            engine.setCellValue("A1", 20); // This should update A3 and A4
            System.out.println("After changing A1 to 20:");
            System.out.println("A3 (=A1+A2): " + engine.getCellValue("A3")); // Should be 34
            System.out.println("A4 (=A1+A2+A3): " + engine.getCellValue("A4")); // Should be 68

            // Test circular reference detection
            System.out.println("\n=== Circular Reference Test ===");
            try {
                engine.setCellValue("B1", "=B2");
                engine.setCellValue("B2", "=B1"); // This should throw an exception
            } catch (IllegalArgumentException e) {
                System.out.println("Circular reference correctly detected: " + e.getMessage());
            }

            // Test edge cases
            System.out.println("\n=== Edge Cases ===");
            engine.setCellValue("C1", "hello");
            engine.setCellValue("C2", "=C1+5"); // String + number
            System.out.println("C2 (=C1+5 where C1='hello'): " + engine.getCellValue("C2"));

            // Test empty cell reference
            engine.setCellValue("D1", "=E1+10"); // E1 doesn't exist
            System.out.println("D1 (=E1+10 where E1 is empty): " + engine.getCellValue("D1"));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}