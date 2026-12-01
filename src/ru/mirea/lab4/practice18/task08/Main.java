package ru.mirea.lab4.practice18.task08;

// 18.8 — Повторный ввод ключа
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        getKey(sc);
        sc.close();
    }

    static void getKey(Scanner sc) {
        while (sc.hasNextLine()) {
            try {
                printDetails(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage() + ". Повторите ввод");
            }
        }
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
