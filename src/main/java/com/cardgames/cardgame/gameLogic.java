package com.cardgames.cardgame;

public class gameLogic {
    private String expression;
    private int position;

    public double evaluate(String expression) {
        this.expression = expression.replaceAll("\\s+", "");
        this.position = 0;
        double result = parseExpression();
        if (position != this.expression.length()) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return result;
    }

    private double parseExpression() {
        double value = parseTerm();
        while (position < expression.length()) {
            char op = expression.charAt(position);
            if (op == '+' || op == '-') {
                position++;
                double right = parseTerm();
                if (op == '+') value += right;
                else           value -= right;
            } else break;
        }
        return value;
    }

    private double parseTerm() {
        double value = parseFactor();
        while (position < expression.length()) {
            char op = expression.charAt(position);
            if (op == '*' || op == '/') {
                position++;
                double right = parseFactor();
                if (op == '*') value *= right;
                else {
                    if (right == 0) throw new IllegalArgumentException("Division by zero");
                    value /= right;
                }
            } else break;
        }
        return value;
    }

    private double parseFactor() {
        char ch = expression.charAt(position);
        if (ch == '(') {
            position++;
            double value = parseExpression();
            position++;
            return value;
        }
        return parseNumber();
    }

    private double parseNumber() {
        int start = position;
        while (position < expression.length() && Character.isDigit(expression.charAt(position))) position++;
        return Double.parseDouble(expression.substring(start, position));
    }

    public static double eval(String expression) {
        return new gameLogic().evaluate(expression);
    }
}