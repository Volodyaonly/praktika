package ru.mirea.lab6.practice27.task01;

public class Main {
    public static void main(String[] args) {
        hashtab table = new hashtab();
        table.hashtabAdd("apple", "яблоко");
        table.hashtabAdd("banana", "банан");
        System.out.println("Индекс apple: " + table.hashtabHash("apple"));
        System.out.println("apple: " + table.hashtabLookup("apple"));
        table.hashtabDelete("apple");
        System.out.println("После удаления: " + table.hashtabLookup("apple"));

        // Aa и BB имеют одинаковый hashCode, но являются разными ключами.
        table.hashtabAdd("Aa", "первый");
        table.hashtabAdd("BB", "второй");
        check(table.hashtabHash("Aa") == table.hashtabHash("BB"));
        check("первый".equals(table.hashtabLookup("Aa")));
        check("второй".equals(table.hashtabLookup("BB")));
        table.hashtabAdd("Aa", "новый");
        check("новый".equals(table.hashtabLookup("Aa")));
        check(table.hashtabDelete("Aa"));
        check(table.hashtabLookup("Aa") == null);
        check("второй".equals(table.hashtabLookup("BB")));
        check(!table.hashtabDelete("Aa"));
        table.hashtabAdd("Aa", "первый");
        check(table.hashtabDelete("Aa"));
        check("второй".equals(table.hashtabLookup("BB")));
        table.hashtabInit();
        check(table.hashtabLookup("BB") == null);
        System.out.println("Тесты хеш-таблицы пройдены");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }
}
