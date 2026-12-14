package ru.mirea.lab7.practice30.task02;

import java.util.Scanner;

public class Main {
    static class Node {
        char symbol;
        int weight;
        Node left;
        Node right;

        Node(char symbol, int weight) {
            this.symbol = symbol;
            this.weight = weight;
        }
    }

    // Достаём узел с наименьшим весом из массива.
    static Node takeMin(Node[] a, int size) {
        int min = 0;
        for (int i = 1; i < size; i++) {
            if (a[i].weight < a[min].weight) min = i;
        }
        Node result = a[min];
        a[min] = a[size - 1];
        return result;
    }

    static Node build(String text) {
        int[] frequency = new int[65536];
        for (int i = 0; i < text.length(); i++) frequency[text.charAt(i)]++;
        Node[] a = new Node[text.length()];
        int size = 0;
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) a[size++] = new Node((char) i, frequency[i]);
        }
        while (size > 1) {
            Node left = takeMin(a, size);
            size--;
            Node right = takeMin(a, size);
            size--;
            Node parent = new Node(' ', left.weight + right.weight);
            parent.left = left;
            parent.right = right;
            a[size++] = parent;
        }
        return a[0];
    }

    static void codes(Node p, String code, String[] table) {
        if (p.left == null && p.right == null) {
            if (code.isEmpty()) code = "0";
            table[p.symbol] = code;
            System.out.println(p.symbol + ": " + code);
            return;
        }
        codes(p.left, code + "0", table);
        codes(p.right, code + "1", table);
    }

    static String decode(Node root, String encoded) {
        StringBuilder result = new StringBuilder();
        Node p = root;
        for (int i = 0; i < encoded.length(); i++) {
            if (root.left != null) {
                if (encoded.charAt(i) == '0') p = p.left;
                else p = p.right;
            }
            if (p.left == null && p.right == null) {
                result.append(p.symbol);
                p = root;
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.hasNextLine() ? sc.nextLine() : "aaabbc";
        if (!text.isEmpty()) {
            Node root = build(text);
            String[] table = new String[65536];
            codes(root, "", table);
            StringBuilder encoded = new StringBuilder();
            for (int i = 0; i < text.length(); i++) encoded.append(table[text.charAt(i)]);
            System.out.println("Код: " + encoded);
            System.out.println("Декодировано: " + decode(root, encoded.toString()));
        }
        sc.close();
    }
}
