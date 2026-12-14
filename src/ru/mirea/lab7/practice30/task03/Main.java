package ru.mirea.lab7.practice30.task03;

import java.util.Stack;

public class Main {
    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data) { this.data = data; }
    }

    static class Tree {
        Node root;

        void insert(int x) { root = insert(root, x); }

        Node insert(Node p, int x) {
            if (p == null) return new Node(x);
            if (x < p.data) p.left = insert(p.left, x);
            if (x > p.data) p.right = insert(p.right, x);
            return p;
        }

        boolean search(int x) {
            Node p = root;
            while (p != null) {
                if (x == p.data) return true;
                if (x < p.data) p = p.left;
                else p = p.right;
            }
            return false;
        }

        Node minimum(Node p) {
            if (p == null) return null;
            while (p.left != null) p = p.left;
            return p;
        }

        Node maximum(Node p) {
            if (p == null) return null;
            while (p.right != null) p = p.right;
            return p;
        }

        void delete(int x) { root = delete(root, x); }

        Node delete(Node p, int x) {
            if (p == null) return null;
            if (x < p.data) p.left = delete(p.left, x);
            else if (x > p.data) p.right = delete(p.right, x);
            else {
                if (p.left == null) return p.right;
                if (p.right == null) return p.left;
                p.data = minimum(p.right).data;
                p.right = delete(p.right, p.data);
            }
            return p;
        }

        void print(Node p) {
            if (p == null) return;
            print(p.left);
            System.out.print(p.data + " ");
            print(p.right);
        }

        void traverse() {
            Stack<Node> stack = new Stack<>();
            Node p = root;
            while (p != null || !stack.empty()) {
                while (p != null) {
                    stack.push(p);
                    p = p.left;
                }
                p = stack.pop();
                System.out.print(p.data + " ");
                p = p.right;
            }
            System.out.println();
        }

        boolean isBST(Node p, long min, long max) {
            if (p == null) return true;
            if (p.data <= min || p.data >= max) return false;
            return isBST(p.left, min, p.data) && isBST(p.right, p.data, max);
        }

        int height(Node p) {
            if (p == null) return 0;
            return 1 + Math.max(height(p.left), height(p.right));
        }

        void clear() { root = null; } // Сборщик мусора освобождает память.
    }

    static void insert64(Tree t) {
        for (int i = 1; i <= 64; i += 2) t.insert(i);
        for (int i = 2; i <= 64; i += 2) t.insert(i);
    }

    static void heights() {
        Tree t = new Tree();
        insert64(t);
        System.out.println("Высота 1: " + t.height(t.root));
        t.clear();
        t.insert(32);
        t.insert(16);
        t.insert(48);
        insert64(t);
        System.out.println("Высота 2: " + t.height(t.root));
    }

    public static void main(String[] args) {
        Tree t = new Tree();
        int[] a = {8, 4, 12, 2, 6, 10, 14, 1, 3, 5};
        for (int x : a) t.insert(x);
        t.print(t.root);
        System.out.println();
        System.out.println("Минимум: " + t.minimum(t.root).data);
        System.out.println("Максимум: " + t.maximum(t.root).data);
        System.out.println("Поиск 6: " + t.search(6));
        t.delete(4);
        t.traverse();
        System.out.println("BST: " + t.isBST(t.root, Long.MIN_VALUE, Long.MAX_VALUE));
        if (t.search(4)) throw new AssertionError("Удаление не выполнено");
        t.clear();
        System.out.println("Дерево пусто: " + (t.root == null));

        heights();
    }
}
