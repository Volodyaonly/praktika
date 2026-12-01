package ru.mirea.lab4.practice20.task01;

// 20.1 — Класс с тремя параметрами типов
public class Main {
    public static void main(String[] args) {
        Box<String, Integer, Double> box = new Box<>();
        box.first = "Hello";
        box.second = 10;
        box.third = 2.5;
        System.out.println(box.first + " " + box.second + " " + box.third);
    }
}

class Box<T, V, K> {
    T first;
    V second;
    K third;
}
