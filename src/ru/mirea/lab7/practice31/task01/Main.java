package ru.mirea.lab7.practice31.task01;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length > 0 && args[0].equals("--test")) {
            test();
            return;
        }
        int variant = 2;
        boolean stack = false;
        if (args.length > 0) variant = Integer.parseInt(args[0]);
        if (args.length > 1) stack = args[1].equalsIgnoreCase("C") || args[1].equalsIgnoreCase("С");
        if (variant < 1 || variant > 6) throw new IllegalArgumentException("Вариант от 1 до 6");
        Path file = Path.of(args.length > 2 ? args[2] : "PROCS.TXT");
        Tree23 tree = new Tree23();
        if (Files.exists(file)) {
            for (String line : Files.readAllLines(file)) {
                if (!line.isBlank()) tree.add(line);
            }
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("L – печать, D n – удалить, A n – добавить, S – сохранить, E – выход");
        while (sc.hasNextLine()) {
            String[] command = sc.nextLine().trim().split("\\s+");
            String op = command[0].toUpperCase();
            if (op.equals("E")) break;
            if (op.equals("L")) tree.print(variant, stack);
            else if (op.equals("S")) {
                try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(file))) {
                    tree.save(out);
                    if (out.checkError()) throw new IOException("Ошибка записи");
                }
                System.out.println("Сохранено");
            } else if (op.equals("A") || op.equals("D")) {
                try {
                    int key = Integer.parseInt(command[1]);
                    if (key <= 0) throw new IllegalArgumentException("Ключ должен быть положительным");
                    if (op.equals("D")) {
                        if (!tree.delete(key)) System.out.println("Запись не найдена");
                    } else if (tree.find(key) != null) {
                        System.out.println("Запись уже существует");
                    } else {
                        String[] names = {"Название", "Тактовая частота", "Кеш", "Частота шины", "SPECint", "SPECfp"};
                        String record = "" + key;
                        for (String name : names) {
                            System.out.println(name + ":");
                            record += ", " + sc.nextLine().trim();
                        }
                        tree.add(record);
                    }
                } catch (RuntimeException e) {
                    System.out.println("Ошибка команды: " + e.getMessage());
                }
            } else System.out.println("Неизвестная команда");
        }
        sc.close();
    }

    static void test() {
        Tree23 tree = new Tree23();
        // Вставляем 100 ключей в перемешанном порядке.
        for (int i = 0; i < 100; i++) {
            int key = (i * 37) % 100 + 1;
            if (!tree.add(key + ", CPU")) throw new AssertionError("Вставка");
            tree.check();
        }
        if (tree.add("1, CPU") || tree.delete(101)) throw new AssertionError("Дубликат или поиск");
        for (int i = 1; i <= 100; i++) {
            if (tree.find(i) == null) throw new AssertionError("Поиск");
        }
        for (int i = 0; i < 100; i++) {
            int key = (i * 53) % 100 + 1;
            if (!tree.delete(key) || tree.find(key) != null) throw new AssertionError("Удаление");
            tree.check();
        }
        if (tree.find(1) != null) throw new AssertionError("Очистка");
        System.out.println("Тесты 2-3 дерева пройдены");
    }
}
