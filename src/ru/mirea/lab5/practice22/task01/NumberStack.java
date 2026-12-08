package ru.mirea.lab5.practice22.task01;

public class NumberStack {
    private double[] data;
    private int size;

    public NumberStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Неверная ёмкость");
        data = new double[capacity];
    }

    public void push(double value) {
        if (size == data.length) throw new IllegalStateException("Стек переполнен");
        data[size] = value;
        size++;
    }

    public double pop() {
        if (size == 0) throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        size--;
        return data[size];
    }

    public int size() {
        return size;
    }
}
