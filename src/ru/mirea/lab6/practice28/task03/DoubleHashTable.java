package ru.mirea.lab6.practice28.task03;

import java.util.Hashtable;

public class DoubleHashTable {
    private Hashtable<Double, String> table = new Hashtable<>();

    public int hash(double key) {
        return Double.hashCode(key);
    }

    public void add(double key, String value) {
        table.put(key, value);
    }

    public String lookup(double key) {
        return table.get(key);
    }

    public boolean delete(double key) {
        return table.remove(key) != null;
    }
}
