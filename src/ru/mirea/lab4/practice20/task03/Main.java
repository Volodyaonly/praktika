package ru.mirea.lab4.practice20.task03;

// 20.3 — Ограничения типов Comparable, Animal, Serializable
import java.io.Serializable;

public class Main {
    public static void main(String[] args) {
        Box<Integer, Dog, String> box = new Box<>(5, new Dog(), "Hello");
        System.out.println(box.first);
        System.out.println(box.second.getClass().getSimpleName());
        System.out.println(box.third);
    }
}

class Animal {
}

@SuppressWarnings("serial")
class Dog extends Animal implements Serializable {
}

// K не ограничен: в методичке условие для K не дописано.
class Box<T extends Comparable<T>, V extends Animal & Serializable, K> {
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
