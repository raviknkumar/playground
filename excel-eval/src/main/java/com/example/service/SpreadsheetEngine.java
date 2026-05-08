package com.example.service;

import java.util.*;

public class SpreadsheetEngine {
    private final CellStorage cellStorage;
    private final DependencyManager dependencyManager;
    private final FormulaEvaluator formulaEvaluator;
    private final CircularReferenceDetector circularReferenceDetector;

    public SpreadsheetEngine() {
        this.cellStorage = new CellStorage();
        this.dependencyManager = new DependencyManager();
        this.formulaEvaluator = new FormulaEvaluator();
        this.circularReferenceDetector = new CircularReferenceDetector();
    }

    public void setCellValue(String cellId, Object value) {
        validateCellId(cellId);
        
        // Clear old dependencies
        dependencyManager.clearCellDependencies(cellId);
        
        // Create and store new cell
        Cell cell = new Cell(cellId, value);
        cellStorage.setCell(cellId, cell);
        
        // Handle formula dependencies
        if (cell.isFormula()) {
            Set<String> dependencies = formulaEvaluator.extractCellReferences(cell.getRawValue().toString());
            dependencyManager.addDependencies(cellId, dependencies);
            
            // Check for circular references
            if (circularReferenceDetector.hasCircularReference(cellId, dependencyManager.getDependencies())) {
                // Rollback changes
                cellStorage.removeCell(cellId);
                dependencyManager.clearCellDependencies(cellId);
                throw new IllegalArgumentException("Circular reference detected for cell " + cellId);
            }
        }
        
        // Recalculate this cell and its dependents
        recalculateCell(cellId);
        recalculateDependents(cellId);
    }

    public Object getCellValue(String cellId) {
        return cellStorage.getCellValue(cellId);
    }

    private void validateCellId(String cellId) {
        if (cellId == null || cellId.trim().isEmpty()) {
            throw new IllegalArgumentException("Cell ID cannot be null or empty");
        }
    }

    private void recalculateCell(String cellId) {
        Cell cell = cellStorage.getCell(cellId);
        if (cell != null && cell.isFormula()) {
            Object result = formulaEvaluator.evaluate(cell.getRawValue().toString(), this);
            cell.setEvaluatedValue(result);
        }
    }

    private void recalculateDependents(String cellId) {
        Set<String> dependents = dependencyManager.getDependents(cellId);
        if (dependents.isEmpty()) {
            return;
        }
        
        List<String> calculationOrder = dependencyManager.getCalculationOrder(dependents);
        for (String dependent : calculationOrder) {
            recalculateCell(dependent);
        }
    }

    // Package-private for testing
    CellStorage getCellStorage() { return cellStorage; }
    DependencyManager getDependencyManager() { return dependencyManager; }
}

