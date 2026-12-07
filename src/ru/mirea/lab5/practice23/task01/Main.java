package ru.mirea.lab5.practice23.task01;

public class Main {
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue();
        for (int i = 0; i < 4; i++) q.enqueue(i);
        check(q.dequeue().equals(0));
        check(q.dequeue().equals(1));
        for (int i = 4; i < 12; i++) q.enqueue(i);
        check(q.size() == 10 && q.element().equals(2));
        for (int i = 2; i < 12; i++) check(q.dequeue().equals(i));
        check(q.isEmpty());
        q.enqueue(99);
        q.clear();
        check(q.isEmpty());
        try {
            q.dequeue();
            throw new AssertionError("Ожидалась ошибка");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Пустая очередь обработана");
        }

        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("A");
        ArrayQueueModule.enqueue("B");
        check(ArrayQueueModule.size() == 2 && ArrayQueueModule.element().equals("A"));
        check(ArrayQueueModule.dequeue().equals("A"));
        ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty());

        ArrayQueueADT a = new ArrayQueueADT();
        ArrayQueueADT b = new ArrayQueueADT();
        ArrayQueueADT.enqueue(a, 10);
        ArrayQueueADT.enqueue(b, 20);
        check(ArrayQueueADT.size(a) == 1 && ArrayQueueADT.element(a).equals(10));
        check(ArrayQueueADT.dequeue(a).equals(10));
        check(ArrayQueueADT.isEmpty(a) && ArrayQueueADT.element(b).equals(20));
        ArrayQueueADT.clear(b);
        check(ArrayQueueADT.isEmpty(b));
        System.out.println("Все тесты очередей на массиве пройдены");
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Тест не пройден");
    }
}
