package ru.mirea.lab6.practice27.task03;

import ru.mirea.lab6.practice27.task01.hashtab;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        for (int i = 1; i <= 10; i++) {
            table.hashtabAdd("key" + i, "value" + i);
        }

        System.out.println("Поиск key5: " + table.hashtabLookup("key5"));
        System.out.println("Удаление key5: " + table.hashtabDelete("key5"));
        System.out.println("После удаления: " + table.hashtabLookup("key5"));
        System.out.println("Поиск key6: " + table.hashtabLookup("key6"));
    }
}
