package ru.mirea.lab6.practice27.task01;

import java.util.Hashtable;

public class hashtab {
    private Hashtable<String, String> table;

    public hashtab() {
        hashtabInit();
    }

    public int hashtabHash(String key) {
        return key.hashCode();
    }

    public void hashtabInit() {
        table = new Hashtable<>();
    }

    public void hashtabAdd(String key, String value) {
        table.put(key, value);
    }

    public String hashtabLookup(String key) {
        return table.get(key);
    }

    public boolean hashtabDelete(String key) {
        return table.remove(key) != null;
    }
}
