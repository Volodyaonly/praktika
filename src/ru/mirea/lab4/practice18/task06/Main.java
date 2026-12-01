package ru.mirea.lab4.practice18.task06;

// 18.6 — Обработка исключения вызывающим методом
public class Main {
    public static void main(String[] args) {
        Main demo = new Main();
        demo.printMessage("abc");
        demo.printMessage(null);
    }

    void printMessage(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }

    String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("Ключ равен null");
        }
        return "Данные: " + key;
    }
}
