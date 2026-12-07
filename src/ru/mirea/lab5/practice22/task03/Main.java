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
        error(() -> c.calculate("1 2 + *"));
        error(() -> c.calculate("1 0 /"));
        error(() -> c.calculate("1 2"));
        error(() -> c.calculate("abc"));
        error(() -> c.calculate(""));
        NumberStack s = new NumberStack(1);
        error(() -> s.pop());
        s.push(5);
        error(() -> s.push(6));
        check(s.pop() == 5 && s.size() == 0);
        System.out.println("Все тесты RPN пройдены");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }

    static void error(Runnable action) {
        try {
            action.run();
        } catch (RuntimeException e) {
            return;
        }
        throw new AssertionError("Ожидалось исключение");
    }
}
