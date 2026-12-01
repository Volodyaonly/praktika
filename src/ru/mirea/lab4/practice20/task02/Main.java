package ru.mirea.lab4.practice20.task02;

// 20.2 — Конструктор, геттеры и имена типов
public class Main {
    public static void main(String[] args) {
        Box<String, Integer, Double> box = new Box<>("Hello", 10, 2.5);
        System.out.println(box.getFirst());
        System.out.println(box.getSecond());
        System.out.println(box.getThird());
        box.printTypes();
    }
}

class Box<T, V, K> {
    T first;
    V second;
    K third;

    Box(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    T getFirst() { return first; }
    V getSecond() { return second; }
    K getThird() { return third; }

    void printTypes() {
        System.out.println(first.getClass().getSimpleName());
        System.out.println(second.getClass().getSimpleName());
        System.out.println(third.getClass().getSimpleName());
    }
}
