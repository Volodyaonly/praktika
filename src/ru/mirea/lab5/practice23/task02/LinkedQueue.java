package ru.mirea.lab5.practice23.task02;

// Инвариант: при пустой очереди head и tail равны null.
// Иначе head — первый узел, tail — последний, tail.next == null.
public class LinkedQueue extends AbstractQueue {
    private Node head;
    private Node tail;

    private static class Node {
        Object value;
        Node next;

        Node(Object value) {
            this.value = value;
        }
    }

    protected void add(Object value) {
        Node node = new Node(value);
        if (tail == null) head = node;
        else tail.next = node;
        tail = node;
    }

    protected Object first() {
        return head.value;
    }

    protected void remove() {
        head = head.next;
        if (head == null) tail = null;
    }
}
