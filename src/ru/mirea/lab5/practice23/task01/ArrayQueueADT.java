package ru.mirea.lab5.practice23.task01;

// Каждый объект хранит свою очередь. Во все методы ссылка передаётся явно.
// Инвариант и контракт операций такие же, как у ArrayQueue.
public class ArrayQueueADT {
    private ArrayQueue queue = new ArrayQueue();

    public static void enqueue(ArrayQueueADT q, Object value) { q.queue.enqueue(value); }
    public static Object element(ArrayQueueADT q) { return q.queue.element(); }
    public static Object dequeue(ArrayQueueADT q) { return q.queue.dequeue(); }
    public static int size(ArrayQueueADT q) { return q.queue.size(); }
    public static boolean isEmpty(ArrayQueueADT q) { return q.queue.isEmpty(); }
    public static void clear(ArrayQueueADT q) { q.queue.clear(); }
}
