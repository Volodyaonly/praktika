package ru.mirea.lab4.practice21.task02;

// 21.2 — Хранение массива произвольного типа
public class Main {
    public static void main(String[] args) {
        ArrayBox<Integer> ints = new ArrayBox<>(new Integer[]{1, 2});
        ArrayBox<Long> longs = new ArrayBox<>(new Long[]{10L, 20L});
        ArrayBox<String> strings = new ArrayBox<>(new String[]{"a", "b"});
        ints.print();
        longs.print();
        strings.print();
    }
}

class ArrayBox<T> {
    T[] array;

    ArrayBox(T[] array) {
        this.array = array;
    }

    void print() {
        for (T x : array) System.out.println(x);
    }
}
