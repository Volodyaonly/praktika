package ru.mirea.lab4.practice18.task05;

// 18.5 — Генерация исключения
public class Main {
    public static void main(String[] args) {
        new Main().getDetails(null);
    }

    void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("Ключ равен null");
            }
            System.out.println("Данные: " + key);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
