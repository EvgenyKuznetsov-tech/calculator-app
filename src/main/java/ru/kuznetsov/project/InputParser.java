package ru.kuznetsov.project;

public class InputParser {

    public static ParsedExpression parse(String expression) {
        Validator.validateExpressionIsEmpty(expression);

        expression = expression.trim();

        String[] parts = expression.split(" ");

        Validator.validatePartsLength(parts);

        Validator.validateNumbers(parts[0], parts[2]);

        Validator.validateOperator(parts[1]);

        double number1 = Double.parseDouble(parts[0]);
        char operator = parts[1].charAt(0);
        double number2 = Double.parseDouble(parts[2]);

        return new ParsedExpression(number1, operator, number2);
    }
}
