package ru.mirea.lab4.practice20.task04;

// 20.4 — MinMax и обобщённый калькулятор
public class Main {
    public static void main(String[] args) {
        MinMax<Integer> mm = new MinMax<>(new Integer[]{4, 1, 9});
        System.out.println("Минимум: " + mm.min());
        System.out.println("Максимум: " + mm.max());
        System.out.println(Calculator.sum(5, 2.5));
        System.out.println(Calculator.multiply(5, 2.5));
        System.out.println(Calculator.divide(5, 2.5));
        System.out.println(Calculator.subtraction(5, 2.5));
    }
}

class MinMax<T extends Comparable<T>> {
    T[] array;

    MinMax(T[] array) {
        if (array.length == 0) throw new IllegalArgumentException("Пустой массив");
        this.array = array;
    }

    T min() {
        T result = array[0];
        for (T x : array) {
            if (x.compareTo(result) < 0) result = x;
        }
        return result;
    }

    T max() {
        T result = array[0];
        for (T x : array) {
            if (x.compareTo(result) > 0) result = x;
        }
        return result;
    }
}

class Calculator {
    static <T extends Number, V extends Number> double sum(T a, V b) {
        return a.doubleValue() + b.doubleValue();
    }

    static <T extends Number, V extends Number> double multiply(T a, V b) {
        return a.doubleValue() * b.doubleValue();
    }

    static <T extends Number, V extends Number> double divide(T a, V b) {
        if (b.doubleValue() == 0) throw new ArithmeticException("Деление на ноль");
        return a.doubleValue() / b.doubleValue();
    }

    static <T extends Number, V extends Number> double subtraction(T a, V b) {
        return a.doubleValue() - b.doubleValue();
    }
}
