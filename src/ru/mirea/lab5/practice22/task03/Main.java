package ru.mirea.lab5.practice22.task03;

import ru.mirea.lab5.practice22.task01.Calculator;
import ru.mirea.lab5.practice22.task01.NumberStack;

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        check(c.calculate("2 3 +") == 5);
        check(c.calculate("23*45*+") == 26);
        check(c.calculate("10 2 -") == 8);
        check(c.calculate("10 2 /") == 5);
        check(c.calculate("-2 1.5 *") == -3);

        String[] wrong = {"1 2 + *", "1 0 /", "1 2", "abc", "", "1e308 1e308 *"};
        for (String expression : wrong) {
            try {
                c.calculate(expression);
                throw new AssertionError("Ожидалась ошибка: " + expression);
            } catch (RuntimeException e) {
                System.out.println("Ошибка обработана: " + e.getMessage());
            }
        }

        NumberStack s = new NumberStack(1);
        try {
            s.pop();
            throw new AssertionError("Стек пуст");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        s.push(5);
        try {
            s.push(6);
            throw new AssertionError("Стек полон");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        check(s.pop() == 5 && s.size() == 0);
        System.out.println("Все тесты RPN пройдены");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }
}
