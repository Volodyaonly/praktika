package ru.mirea.lab7.practice30.task01;

public class Main {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insert(Node p, int x) {
        if (p == null) return new Node(x);
        if (x < p.data) p.left = insert(p.left, x);
        if (x > p.data) p.right = insert(p.right, x);
        return p;
    }

    static int height(Node p) {
        if (p == null) return 0;
        return 1 + Math.max(height(p.left), height(p.right));
    }

    static int size(Node p) {
        if (p == null) return 0;
        return 1 + size(p.left) + size(p.right);
    }

    static boolean lookup(Node p, int x) {
        if (p == null) return false;
        if (p.data == x) return true;
        // Работает и после зеркального отражения.
        return lookup(p.left, x) || lookup(p.right, x);
    }

    static int width(Node p, int level) {
        if (p == null) return 0;
        if (level == 1) return 1;
        return width(p.left, level - 1) + width(p.right, level - 1);
    }

    static int maxWidth(Node p) {
        int max = 0;
        int h = height(p);
        for (int i = 1; i <= h; i++) {
            max = Math.max(max, width(p, i));
        }
        return max;
    }

    static void reverse(Node p) {
        if (p == null) return;
        Node temp = p.left;
        p.left = p.right;
        p.right = temp;
        reverse(p.left);
        reverse(p.right);
    }

    static boolean sameTree(Node a, Node b) {
        if (a == null || b == null) return a == b;
        return a.data == b.data
                && sameTree(a.left, b.left)
                && sameTree(a.right, b.right);
    }

    static void print(Node p) {
        if (p == null) return;
        print(p.left);
        System.out.print(p.data + " ");
        print(p.right);
    }

    public static void main(String[] args) {
        int[] values = {8, 4, 12, 2, 6, 10, 14, 1};
        Node root = null;
        Node copy = null;
        for (int x : values) {
            root = insert(root, x);
            copy = insert(copy, x);
        }
        System.out.println("Высота: " + height(root));
        System.out.println("Ширина: " + maxWidth(root));
        System.out.println("Количество узлов: " + size(root));
        System.out.println("Поиск 6: " + lookup(root, 6));
        System.out.println("Поиск 20: " + lookup(root, 20));
        System.out.println("Деревья равны: " + sameTree(root, copy));
        print(root);
        System.out.println();
        reverse(root);
        print(root);
        System.out.println();
        System.out.println("После отражения равны: " + sameTree(root, copy));
        reverse(root);
        if (!sameTree(root, copy) || maxWidth(new Node(1)) != 1)
            throw new AssertionError("Ошибка дерева");
    }
}
