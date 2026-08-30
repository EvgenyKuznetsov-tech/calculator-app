package ru.kuznetsov.project;

public class Validator {
    public static void validatePartsLength(String[] parts) {
        if (parts.length != 3) {
            throw new IllegalArgumentException("Некорректный ввод. Используйте формат число + число");
        }
    }

    public static void validateExpressionIsEmpty(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Некорректный ввод. Выражение не может быть пустым");
        }
    }

    public static void validateNumbers(String left, String right) {
        try {
            Double.parseDouble(left);
            Double.parseDouble(right);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Некорректный ввод. Ожидаются числа");
        }
    }

    public static void validateOperator(String operator) {
        if (operator.length() != 1) {
            throw new IllegalArgumentException("Некорректный ввод. Оператор вычисления должен быть одним из символов /,*,-,+");
        }
        char operatorChar = operator.charAt(0);
        if (operatorChar != '/' && operatorChar != '*' && operatorChar != '-' && operatorChar != '+') {
            throw new IllegalArgumentException("Неподдерживаемый оператор. Оператор должен быть /,*,-,+");
        }
    }

}
