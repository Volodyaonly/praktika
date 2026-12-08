package ru.mirea.lab6.practice27.task04;

import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        // TreeSet реализует Set: минимальное число имеет высший приоритет.
        TreeSet<Integer> queue = new TreeSet<>();
        int[] values = {8, 3, 10, 1, 5, 2, 9, 4, 7, 6};

        for (int x : values) {
            queue.add(x);
        }

        System.out.println("Очередь: " + queue);
        for (int i = 0; i < 3; i++) {
            System.out.println("Извлечён: " + queue.pollFirst());
        }
        System.out.println("Осталось: " + queue);
    }
}
