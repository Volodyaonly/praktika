package ru.mirea.lab5.practice23.task04;

public class Main {
    public static void main(String[] args) {
        String input = args.length == 0 ? "1000000*x*x*x*x*x/(x-1)" : String.join(" ", args);
        try {
            TripleExpression expression = new ExpressionParser().parse(input);
            System.out.println("x     f");
            for (int x = 0; x <= 10; x++) {
                try {
                    System.out.println(x + "     " + expression.evaluate(x, 3, 2));
                } catch (ArithmeticException e) {
                    String message = "division by zero".equals(e.getMessage()) ? "division by zero" : "overflow";
                    System.out.println(x + "     " + message);
                }
            }
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
