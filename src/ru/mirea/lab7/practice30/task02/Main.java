package ru.mirea.lab7.practice30.task02;

import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {
    static class Node implements Comparable<Node> {
        char symbol;
        int weight;
        Node left;
        Node right;

        Node(char symbol, int weight) {
            this.symbol = symbol;
            this.weight = weight;
        }

        public int compareTo(Node other) {
            return Integer.compare(weight, other.weight);
        }
    }

    static Node build(String text) {
        int[] frequency = new int[65536];
        for (char c : text.toCharArray()) frequency[c]++;

        PriorityQueue<Node> queue = new PriorityQueue<>();
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) queue.add(new Node((char) i, frequency[i]));
        }

        while (queue.size() > 1) {
            Node left = queue.remove();
            Node right = queue.remove();
            Node parent = new Node(' ', left.weight + right.weight);
            parent.left = left;
            parent.right = right;
            queue.add(parent);
        }
        return queue.remove();
    }

    static void codes(Node p, String code, String[] table) {
        if (p.left == null) {
            if (code.isEmpty()) code = "0";
            table[p.symbol] = code;
            System.out.println(p.symbol + ": " + code);
        } else {
            codes(p.left, code + "0", table);
            codes(p.right, code + "1", table);
        }
    }

    static String decode(Node root, String encoded) {
        StringBuilder result = new StringBuilder();
        Node p = root;
        for (char bit : encoded.toCharArray()) {
            if (p.left != null) {
                if (bit == '0') p = p.left;
                else p = p.right;
            }
            if (p.left == null) {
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
            for (char c : text.toCharArray()) encoded.append(table[c]);
            System.out.println("Код: " + encoded);
            System.out.println("Декодировано: " + decode(root, encoded.toString()));
        }
        sc.close();
    }
}
