package ru.mirea.lab4.practice21.task01;

// 21.1 — Преобразование массива в список
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println(toList(new String[]{"a", "b", "c"}));
        System.out.println(toList(new Integer[]{1, 2, 3}));
    }

    static <T> List<T> toList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T x : array) list.add(x);
        return list;
    }
}
