package ru.mirea.lab5.practice23.task02;

// Контракт: элементы не null; порядок FIFO.
public interface Queue {
    // Пред: value != null. Пост: элемент добавлен в конец, размер увеличен на 1.
    void enqueue(Object value);
    // Пред: очередь не пуста. Пост: возвращён первый элемент, очередь не изменена.
    Object element();
    // Пред: очередь не пуста. Пост: первый элемент удалён и возвращён.
    Object dequeue();
    // Пост: возвращён текущий размер, очередь не изменена.
    int size();
    // Пост: true тогда и только тогда, когда size() == 0.
    boolean isEmpty();
    // Пост: очередь пуста.
    void clear();
}
