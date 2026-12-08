package ru.mirea.lab5.practice22.task01;

public class Calculator {
    public double calculate(String expression) {
        if (expression == null || expression.trim().isEmpty())
            throw new IllegalArgumentException("Пустое выражение");

        expression = expression.trim();
        String[] tokens = expression.split("\\s+");
        // Запись без пробелов: только однозначные операнды.
        if (expression.matches("[0-9+*/-]+[+*/-]")) tokens = expression.split("");

        NumberStack stack = new NumberStack(tokens.length);
        for (String token : tokens) {
            switch (token) {
                case "+":
                case "-":
                case "*":
                case "/":
                    double b = stack.pop();
                    double a = stack.pop();
                    stack.push(operation(a, b, token));
                    break;
                default:
                    double number = Double.parseDouble(token);
                    if (!Double.isFinite(number))
                        throw new IllegalArgumentException("Некорректное число");
                    stack.push(number);
            }
        }

        if (stack.size() != 1) throw new IllegalArgumentException("Неверное выражение");
        return stack.pop();
    }

    private double operation(double a, double b, String op) {
        double result;
        if (op.equals("+")) result = a + b;
        else if (op.equals("-")) result = a - b;
        else if (op.equals("*")) result = a * b;
        else {
            if (b == 0) throw new ArithmeticException("Деление на ноль");
            result = a / b;
        }

        if (!Double.isFinite(result)) throw new ArithmeticException("Переполнение");
        return result;
    }
}
