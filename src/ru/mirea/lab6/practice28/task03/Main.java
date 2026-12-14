package ru.mirea.lab6.practice28.task03;

public class Main {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable();
        table.add(1.5, "Первый");
        table.add(2.75, "Второй");
        table.add(-3.2, "Третий");

        System.out.println("Хеш 1.5: " + table.hash(1.5));
        System.out.println("1.5: " + table.lookup(1.5));
        System.out.println("2.75: " + table.lookup(2.75));
        System.out.println("-3.2: " + table.lookup(-3.2));
        table.delete(2.75);
        System.out.println("После удаления 2.75: " + table.lookup(2.75));
        if (table.lookup(2.75) != null)
            throw new AssertionError("Ошибка удаления");
        System.out.println("Тесты вещественных ключей пройдены");
    }
}
