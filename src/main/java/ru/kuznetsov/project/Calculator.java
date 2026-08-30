package ru.kuznetsov.project;

public class Calculator {
    public static double calculation(ParsedExpression expression) {
        double number1 = expression.getNumber1();
        double number2 = expression.getNumber2();
        char operator = expression.getOperator();
        double result = 0.0;

        switch (operator) {
            case '*':
                result = number1 * number2;
                break;
            case '-':
                result = number1 - number2;
                break;
            case '+':
                result = number1 + number2;
                break;
            case '/':
                if (number2 == 0.0) {
                    throw new IllegalArgumentException("Ошибка. Делить на ноль нельзя");
                }
                result = number1 / number2;
                break;
            default:
                throw new IllegalArgumentException("Неизвестный оператор: " + operator);
        }
        return result;
    }
}
