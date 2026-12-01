package ru.mirea.lab4.practice21.task04;

// 21.4 — Первые пять элементов каталога
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String path = args.length == 0 ? "." : args[0];
        printDirectory(path);
    }

    static void printDirectory(String path) {
        String[] files = new File(path).list();
        if (files == null) {
            System.out.println("Каталог не найден");
            return;
        }

        List<String> list = new ArrayList<>();
        for (String file : files) list.add(file);

        System.out.println("Содержимое каталога:");
        for (int i = 0; i < list.size() && i < 5; i++) {
            System.out.println(list.get(i));
        }
    }
}
