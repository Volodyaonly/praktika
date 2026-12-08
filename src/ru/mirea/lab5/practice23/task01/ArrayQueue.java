package ru.mirea.lab5.practice23.task01;

import ru.mirea.lab5.practice23.task02.AbstractQueue;

// Инвариант: 0 <= size <= data.length, 0 <= head < data.length.
// Элемент i расположен по индексу (head + i) % data.length.
// Пред- и постусловия описаны в интерфейсе Queue.
public class ArrayQueue extends AbstractQueue {
    private Object[] data = new Object[4];
    private int head;

    protected void add(Object value) {
        if (size == data.length) grow();
        int tail = (head + size) % data.length;
        data[tail] = value;
    }

    private void grow() {
        Object[] bigger = new Object[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[(head + i) % data.length];
        }
        data = bigger;
        head = 0;
    }

    protected Object first() {
        return data[head];
    }

    protected void remove() {
        data[head] = null;
        head = (head + 1) % data.length;
    }
}
