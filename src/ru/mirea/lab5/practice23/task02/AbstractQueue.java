package ru.mirea.lab5.practice23.task02;

import java.util.NoSuchElementException;

// Инвариант: size >= 0; элементы хранятся в порядке FIFO.
public abstract class AbstractQueue implements Queue {
    protected int size;

    public void enqueue(Object value) {
        if (value == null) throw new IllegalArgumentException("Пустой элемент");
        add(value);
        size++;
    }

    public Object element() {
        if (isEmpty()) throw new NoSuchElementException("Очередь пуста");
        return first();
    }

    public Object dequeue() {
        Object value = element();
        remove();
        size--;
        return value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        while (!isEmpty()) dequeue();
    }

    protected abstract void add(Object value);
    protected abstract Object first();
    protected abstract void remove();
}
