package ru.mirea.lab5.practice23.task02;

import ru.mirea.lab5.practice23.task01.ArrayQueue;

public class Main {
    public static void main(String[] args) {
        test(new LinkedQueue());
        test(new ArrayQueue());
        System.out.println("Тесты LinkedQueue и ArrayQueue пройдены");
    }

    static void test(Queue q) {
        check(q.isEmpty());
        q.enqueue("Первый");
        q.enqueue("Второй");
        check(q.size() == 2);
        check(q.element().equals("Первый"));
        check(q.dequeue().equals("Первый"));
        check(q.dequeue().equals("Второй"));
        check(q.isEmpty());
        q.enqueue(3);
        q.clear();
        check(q.isEmpty());
        q.enqueue(4);
        check(q.dequeue().equals(4));
        try {
            q.element();
            throw new AssertionError("Ожидалась ошибка");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Пустая очередь обработана");
        }
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }
}
