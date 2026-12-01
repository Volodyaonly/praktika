package ru.mirea.lab4.practice21.task05;

// 21.5 — Методы создания коллекций
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        System.out.println(Solution.newArrayList("a", "b"));
        System.out.println(Solution.newHashSet(1, 1, 2));
        System.out.println(Solution.newHashMap(
                new String[]{"one", "two"}, new Integer[]{1, 2}));
    }
}

class Solution {
    @SafeVarargs
    static <T> ArrayList<T> newArrayList(T... values) {
        ArrayList<T> list = new ArrayList<>();
        for (T x : values) list.add(x);
        return list;
    }

    @SafeVarargs
    static <T> HashSet<T> newHashSet(T... values) {
        HashSet<T> set = new HashSet<>();
        for (T x : values) set.add(x);
        return set;
    }

    static <K, V> HashMap<K, V> newHashMap(K[] keys, V[] values) {
        if (keys.length != values.length) {
            throw new IllegalArgumentException("Разные размеры массивов");
        }
        HashMap<K, V> map = new HashMap<>();
        for (int i = 0; i < keys.length; i++) {
            map.put(keys[i], values[i]);
        }
        return map;
    }
}
