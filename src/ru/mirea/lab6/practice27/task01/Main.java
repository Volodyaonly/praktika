package ru.mirea.lab6.practice27.task01;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        table.hashtabAdd("apple", "яблоко");
        table.hashtabAdd("banana", "банан");

        System.out.println("Хеш apple: " + table.hashtabHash("apple"));
        System.out.println("apple: " + table.hashtabLookup("apple"));
        table.hashtabDelete("apple");
        System.out.println("После удаления: " + table.hashtabLookup("apple"));
        if (table.hashtabLookup("apple") != null)
            throw new AssertionError("Ошибка удаления");
        System.out.println("Тесты хеш-таблицы пройдены");
    }
}
