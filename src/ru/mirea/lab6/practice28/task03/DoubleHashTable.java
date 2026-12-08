package ru.mirea.lab6.practice28.task03;

public class DoubleHashTable {
    private Node[] table = new Node[10];

    private static class Node {
        double key;
        String value;
        Node next;

        Node(double key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    // Хешируем биты double; floorMod возвращает допустимый индекс.
    public int hash(double key) {
        return Math.floorMod(Double.hashCode(key), table.length);
    }

    public void add(double key, String value) {
        int index = hash(key);
        Node cur = table[index];

        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) {
                cur.value = value;
                return;
            }
            cur = cur.next;
        }

        Node node = new Node(key, value);
        node.next = table[index];
        table[index] = node;
    }

    public String lookup(double key) {
        Node cur = table[hash(key)];

        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) return cur.value;
            cur = cur.next;
        }
        return null;
    }

    public boolean delete(double key) {
        int index = hash(key);
        Node cur = table[index];
        Node prev = null;

        while (cur != null) {
            if (Double.compare(cur.key, key) == 0) {
                if (prev == null) table[index] = cur.next;
                else prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }
}
