package com.example.service;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// Separate class for formula evaluation
class FormulaEvaluator {
    private static final Pattern CELL_REFERENCE_PATTERN = Pattern.compile("[A-Z]+\\d+");
    private final ExpressionEvaluator expressionEvaluator = new ExpressionEvaluator();

    public Object evaluate(String formula, SpreadsheetEngine engine) {
        if (!isFormula(formula)) {
            return formula;
        }

        try {
            String expression = formula.substring(1); // Remove '=' prefix
            String processedExpression = replaceCellReferences(expression, engine);
            return expressionEvaluator.evaluate(processedExpression);
        } catch (Exception e) {
            return "#ERROR: " + e.getMessage();
        }
    }

    public Set<String> extractCellReferences(String formula) {
        Set<String> references = new HashSet<>();
        if (!isFormula(formula)) {
            return references;
        }

        Matcher matcher = CELL_REFERENCE_PATTERN.matcher(formula);
        while (matcher.find()) {
            references.add(matcher.group());
        }
        return references;
    }

    private boolean isFormula(String value) {
        return value != null && value.startsWith("=");
    }

    private String replaceCellReferences(String expression, SpreadsheetEngine engine) {
        Matcher matcher = CELL_REFERENCE_PATTERN.matcher(expression);
        StringBuffer sb = new StringBuffer();

        while (matcher.find()) {
            String cellRef = matcher.group();
            Object cellValue = engine.getCellValue(cellRef);
            double numValue = convertToNumber(cellValue);
            matcher.appendReplacement(sb, String.valueOf(numValue));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    private double convertToNumber(Object value) {
        if (value instanceof Number) {
            return ((Number) value).doubleValue();
        }
        if (value instanceof String) {
            try {
                return Double.parseDouble((String) value);
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return 0;
    }
}
