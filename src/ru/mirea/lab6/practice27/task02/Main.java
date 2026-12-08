package ru.mirea.lab6.practice27.task02;

import ru.mirea.lab6.practice27.task01.hashtab;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();

        for (int i = 1; i <= 10; i++) {
            table.hashtabAdd("key" + i, "value" + i);
        }

        for (int i = 1; i <= 10; i++) {
            String key = "key" + i;
            String value = table.hashtabLookup(key);
            if (!("value" + i).equals(value)) {
                throw new AssertionError("Ошибка поиска");
            }
            System.out.println(key + " = " + value);
        }
    }
}
