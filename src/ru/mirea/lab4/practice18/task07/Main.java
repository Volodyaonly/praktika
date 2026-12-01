package ru.mirea.lab4.practice18.task07;

// 18.7 — Передача исключения через throws
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            getKey(sc);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    static void getKey(Scanner sc) throws Exception {
        printDetails(sc.nextLine());
    }

    static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    static String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Пустой ключ");
        }
        return "Данные: " + key;
    }
}
