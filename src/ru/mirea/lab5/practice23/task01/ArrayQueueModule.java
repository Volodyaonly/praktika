package ru.mirea.lab5.practice23.task01;

// Один экземпляр: состояние хранится в статической переменной класса.
// Инвариант и контракт операций такие же, как у ArrayQueue.
public class ArrayQueueModule {
    private static ArrayQueue queue = new ArrayQueue();

    public static void enqueue(Object value) { queue.enqueue(value); }
    public static Object element() { return queue.element(); }
    public static Object dequeue() { return queue.dequeue(); }
    public static int size() { return queue.size(); }
    public static boolean isEmpty() { return queue.isEmpty(); }
    public static void clear() { queue.clear(); }
}
