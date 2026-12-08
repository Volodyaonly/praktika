package ru.mirea.lab6.practice28.task01;

import java.util.HashSet;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Банан");
        set.add("Яблоко");
        set.add("Апельсин");
        set.add("Груша");
        set.add("Яблоко");

        TreeSet<String> sorted = new TreeSet<>(set);
        System.out.println("HashSet: " + set);
        System.out.println("TreeSet: " + sorted);
    }
}
