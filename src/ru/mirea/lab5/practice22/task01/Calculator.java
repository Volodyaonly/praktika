package ru.mirea.lab5.practice22.task01;

public class Calculator {
    public double calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }
        expression = expression.trim();
        // Без пробелов поддерживаются примеры с однозначными числами: 23+.
        String[] tokens = expression.split("\\s+");
        if (expression.matches("[0-9+*/-]+[+*/-]")) {
            tokens = expression.split("");
        }
        NumberStack stack = new NumberStack(tokens.length);
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                double b = stack.pop();
                double a = stack.pop();
                double result;
                switch (token) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    default:
                        if (b == 0) throw new ArithmeticException("Деление на ноль");
                        result = a / b;
                }
                stack.push(result);
            } else {
                double number;
                try {
                    number = Double.parseDouble(token);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Неизвестный элемент: " + token);
                }
                if (!Double.isFinite(number)) throw new IllegalArgumentException("Некорректное число");
                stack.push(number);
            }
        }
        if (stack.size() != 1) throw new IllegalArgumentException("Неверное выражение");
        double answer = stack.pop();
        if (!Double.isFinite(answer)) throw new ArithmeticException("Переполнение");
        return answer;
    }
}
