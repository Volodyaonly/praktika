package ru.mirea.lab4.practice18.task01;

// 18.1 — Деление на ноль
public class Main {
    public static void main(String[] args) {
        new Main().exceptionDemo();
    }

    void exceptionDemo() {
        int zero = 0;
        System.out.println(2.0 / 0.0); // Infinity
        try {
            System.out.println(2 / zero);
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        }
    }
}
