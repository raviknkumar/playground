package com.example.service;

import java.util.ArrayList;
import java.util.List;

// Separate class for mathematical expression evaluation
class ExpressionEvaluator {
    public double evaluate(String expression) {
        expression = expression.replaceAll("\\s+", "");

        if (isSimpleNumber(expression)) {
            return Double.parseDouble(expression);
        }

        List<String> tokens = tokenize(expression);
        return evaluateTokens(tokens);
    }

    private boolean isSimpleNumber(String expression) {
        return !expression.contains("+") && !expression.contains("-") && !expression.contains("*") && !expression.contains("/");
    }

    private List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();

        for (char c : expression.toCharArray()) {
            if (isOperator(c)) {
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
        return tokens;
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private double evaluateTokens(List<String> tokens) {
        if (tokens.size() < 3) {
            return Double.parseDouble(tokens.get(0));
        }

        // Handle multiplication and division first (basic precedence)
        tokens = handleHighPrecedenceOperations(tokens);

        // Then handle addition and subtraction
        return handleLowPrecedenceOperations(tokens);
    }

    private List<String> handleHighPrecedenceOperations(List<String> tokens) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < tokens.size(); i++) {
            if (i + 2 < tokens.size() && (tokens.get(i + 1).equals("*") || tokens.get(i + 1).equals("/"))) {
                double left = Double.parseDouble(tokens.get(i));
                String operator = tokens.get(i + 1);
                double right = Double.parseDouble(tokens.get(i + 2));

                double operationResult = operator.equals("*") ? left * right : (right == 0 ? 0 : left / right); // Handle division by zero

                result.add(String.valueOf(operationResult));
                i += 2; // Skip the operator and right operand
            } else if (!tokens.get(i).equals("*") && !tokens.get(i).equals("/")) {
                result.add(tokens.get(i));
            }
        }
        return result;
    }

    private double handleLowPrecedenceOperations(List<String> tokens) {
        double result = Double.parseDouble(tokens.get(0));

        for (int i = 1; i < tokens.size(); i += 2) {
            if (i + 1 >= tokens.size()) {
                break;
            }

            String operator = tokens.get(i);
            double operand = Double.parseDouble(tokens.get(i + 1));

            if (operator.equals("+")) {
                result += operand;
            } else if (operator.equals("-")) {
                result -= operand;
            }
        }
        return result;
    }
}
