package ru.mirea.lab4.practice21.task03;

// 21.3 — Получение элемента по индексу
public class Main {
    public static void main(String[] args) {
        ArrayBox<String> box = new ArrayBox<>(new String[]{"a", "b", "c"});
        System.out.println(box.get(1));
    }
}

class ArrayBox<T> {
    T[] array;

    ArrayBox(T[] array) {
        this.array = array;
    }

    T get(int index) {
        return array[index];
    }
}
