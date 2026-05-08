package com.example.service;

// Improved Cell class
class Cell {
    private final String cellId;

    private final Object rawValue;

    private Object evaluatedValue;

    public Cell(String cellId, Object rawValue) {
        this.cellId = cellId;
        this.rawValue = rawValue;
        this.evaluatedValue = isFormula() ? null : rawValue;
    }

    public boolean isFormula() {
        return rawValue instanceof String && rawValue.toString().startsWith("=");
    }

    public Object getRawValue() {
        return rawValue;
    }

    public Object getEvaluatedValue() {
        return evaluatedValue != null ? evaluatedValue : rawValue;
    }

    public void setEvaluatedValue(Object value) {
        this.evaluatedValue = value;
    }

    public String getCellId() {
        return cellId;
    }

    @Override
    public String toString() {
        return String.format("Cell{id='%s', raw=%s, evaluated=%s}", cellId, rawValue, getEvaluatedValue());
    }
}
