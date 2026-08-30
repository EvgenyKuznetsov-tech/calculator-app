package ru.kuznetsov.project;

import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в Калькулятор!");
        System.out.println("Введите математическое выражение (например: 10 + 5) или 'exit' для выхода.");
        Scanner scanner = new Scanner(System.in);


        while (true) {
            System.out.print(">> ");
            String expression = scanner.nextLine();
            double result;

            if (expression.trim().equalsIgnoreCase("exit")) {
                System.out.println("Выход из программы. Спасибо, что воспользовались калькулятором!");
                break;
            }

            try {
                ParsedExpression parsedExpression = InputParser.parse(expression);
                result = Calculator.calculation(parsedExpression);
                System.out.println(result);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
