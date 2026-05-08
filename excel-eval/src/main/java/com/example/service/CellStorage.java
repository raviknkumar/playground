package com.example.service;

import java.util.HashMap;
import java.util.Map;

// Separate class for cell storage management
class CellStorage {
    private final Map<String, Cell> cells = new HashMap<>();

    public void setCell(String cellId, Cell cell) {
        cells.put(cellId, cell);
    }

    public Cell getCell(String cellId) {
        return cells.get(cellId);
    }

    public void removeCell(String cellId) {
        cells.remove(cellId);
    }

    public Object getCellValue(String cellId) {
        Cell cell = cells.get(cellId);
        return cell != null ? cell.getEvaluatedValue() : 0;
    }

    public boolean containsCell(String cellId) {
        return cells.containsKey(cellId);
    }
}
