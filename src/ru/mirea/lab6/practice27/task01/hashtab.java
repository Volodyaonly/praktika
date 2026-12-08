package ru.mirea.lab6.practice27.task01;

// Хеш-таблица с цепочками для разрешения коллизий.
public class hashtab {
    private Node[] table;

    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value) {
            this.key = key;
            this.value = value;
        }
    }

    public hashtab() {
        hashtabInit();
    }

    public void hashtabInit() {
        table = new Node[10];
    }

    public int hashtabHash(String key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    public void hashtabAdd(String key, String value) {
        int index = hashtabHash(key);
        Node cur = table[index];

        while (cur != null) {
            if (cur.key.equals(key)) {
                cur.value = value;
                return;
            }
            cur = cur.next;
        }

        Node node = new Node(key, value);
        node.next = table[index];
        table[index] = node;
    }

    public String hashtabLookup(String key) {
        Node cur = table[hashtabHash(key)];

        while (cur != null) {
            if (cur.key.equals(key)) return cur.value;
            cur = cur.next;
        }
        return null;
    }

    public boolean hashtabDelete(String key) {
        int index = hashtabHash(key);
        Node cur = table[index];
        Node prev = null;

        while (cur != null) {
            if (cur.key.equals(key)) {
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
