package ru.mirea.lab6.practice28.task03;

public class Main {
    public static void main(String[] args) {
        DoubleHashTable table = new DoubleHashTable();
        table.add(1.5, "Первый");
        table.add(2.75, "Второй");
        table.add(-3.2, "Третий");

        System.out.println("1.5: " + table.lookup(1.5));
        System.out.println("2.75: " + table.lookup(2.75));
        System.out.println("-3.2: " + table.lookup(-3.2));
        table.delete(2.75);
        System.out.println("После удаления 2.75: " + table.lookup(2.75));

        table.add(1.5, "Новое значение");
        check("Новое значение".equals(table.lookup(1.5)));
        check("Третий".equals(table.lookup(-3.2)));
        check(table.lookup(2.75) == null);
        check(!table.delete(2.75));

        // Подбираем второй ключ с тем же индексом.
        table.add(1.0, "A");
        table.add(1.0000095367431640625, "B");
        check(table.hash(1.0) == table.hash(1.0000095367431640625));
        check("A".equals(table.lookup(1.0)));
        check("B".equals(table.lookup(1.0000095367431640625)));
        check(table.delete(1.0));
        check("B".equals(table.lookup(1.0000095367431640625)));

        table.add(0.0, "Плюс ноль");
        table.add(-0.0, "Минус ноль");
        check("Плюс ноль".equals(table.lookup(0.0)));
        check("Минус ноль".equals(table.lookup(-0.0)));
        System.out.println("Тесты вещественных ключей пройдены");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }
}
