package ru.mirea.lab7.practice31.task01;

import java.io.PrintWriter;
import java.util.Stack;

// Записи хранятся в листьях. Внутренний узел имеет 2 или 3 сына.
public class Tree23 {
    static class Node {
        String record;
        int min, second, third;
        Node[] child = new Node[4]; // 4-й нужен только при расщеплении.
        int count;

        Node(String record) {
            this.record = record;
            min = Integer.parseInt(record.split(",", 2)[0].trim());
        }

        Node(Node a, Node b) {
            child[0] = a;
            child[1] = b;
            count = 2;
            update();
        }

        boolean leaf() { return record != null; }

        void update() {
            min = child[0].min;
            if (count > 1) second = child[1].min;
            if (count > 2) third = child[2].min;
        }

        int index(int key) {
            if (count == 3 && key >= third) return 2;
            if (count >= 2 && key >= second) return 1;
            return 0;
        }

        void add(int i, Node node) {
            for (int j = count; j > i; j--) child[j] = child[j - 1];
            child[i] = node;
            count++;
            update();
        }

        Node remove(int i) {
            Node result = child[i];
            for (int j = i; j < count - 1; j++) child[j] = child[j + 1];
            count--;
            child[count] = null;
            if (count > 0) update();
            return result;
        }

        String label() {
            if (leaf()) return "" + min;
            if (count == 2) return second + " –";
            return second + " " + third;
        }
    }

    private Node root;

    public String find(int key) {
        Node p = root;
        while (p != null && !p.leaf()) p = p.child[p.index(key)];
        if (p != null && p.min == key) return p.record;
        return null;
    }

    public boolean add(String record) {
        Node leaf = new Node(record);
        if (find(leaf.min) != null) return false;
        if (root == null) root = leaf;
        else if (root.leaf()) {
            if (leaf.min < root.min) root = new Node(leaf, root);
            else root = new Node(root, leaf);
        } else {
            Node extra = insert(root, leaf);
            if (extra != null) root = new Node(root, extra);
        }
        return true;
    }

    // Если узел переполнен, возвращаем вторую половину.
    private Node insert(Node p, Node leaf) {
        int i = p.index(leaf.min);
        if (p.child[0].leaf()) {
            if (leaf.min > p.child[i].min) i++;
            p.add(i, leaf);
        } else {
            Node extra = insert(p.child[i], leaf);
            if (extra != null) p.add(i + 1, extra);
        }
        if (p.count == 4) {
            Node extra = new Node(p.child[2], p.child[3]);
            p.child[2] = null;
            p.child[3] = null;
            p.count = 2;
            p.update();
            return extra;
        }
        p.update();
        return null;
    }

    public boolean delete(int key) {
        if (find(key) == null) return false;
        if (root.leaf()) root = null;
        else {
            delete(root, key);
            if (root.count == 1) root = root.child[0];
        }
        return true;
    }

    private void delete(Node p, int key) {
        int i = p.index(key);
        Node node = p.child[i];
        if (node.leaf()) p.remove(i);
        else {
            delete(node, key);
            if (node.count == 1) repair(p, i);
        }
        p.update();
    }

    // Сначала пробуем взять сына у брата, иначе сливаем узлы.
    private void repair(Node p, int i) {
        Node node = p.child[i];
        if (i > 0 && p.child[i - 1].count == 3) {
            Node left = p.child[i - 1];
            node.add(0, left.remove(2));
        } else if (i + 1 < p.count && p.child[i + 1].count == 3) {
            Node right = p.child[i + 1];
            node.add(node.count, right.remove(0));
        } else if (i > 0) {
            Node left = p.child[i - 1];
            left.add(left.count, node.child[0]);
            p.remove(i);
        } else {
            Node right = p.child[1];
            right.add(0, node.child[0]);
            p.remove(0);
        }
    }

    public void save(PrintWriter out) {
        save(root, out);
    }

    private void save(Node p, PrintWriter out) {
        if (p == null) return;
        if (p.leaf()) out.println(p.record);
        else for (int i = 0; i < p.count; i++) save(p.child[i], out);
    }

    private int height() {
        int h = 0;
        Node p = root;
        while (p != null) {
            h++;
            p = p.child[0];
        }
        return h;
    }

    public void print(int variant, boolean useStack) {
        if (root == null) {
            System.out.println("Дерево пусто");
            return;
        }
        if (variant == 1 || variant == 2) {
            int h = height();
            for (int i = 1; i <= h; i++) {
                int level = variant == 1 ? h - i + 1 : i;
                if (useStack) printStack(variant, level);
                else printLevel(root, level);
                System.out.println();
            }
        } else {
            if (useStack) printStack(variant, 0);
            else printRecursive(root, variant, 1);
            System.out.println();
        }
    }

    private void printLevel(Node p, int level) {
        if (level == 1) {
            System.out.print(p.label() + ", ");
            return;
        }
        for (int i = 0; i < p.count; i++) printLevel(p.child[i], level - 1);
    }

    private void printNode(Node p, int variant, int level) {
        System.out.print(p.label());
        if (variant == 5 || variant == 6) System.out.print(" (уровень " + level + ")");
        System.out.print(", ");
    }

    private void printRecursive(Node p, int variant, int level) {
        if (variant == 4 || variant == 6) printNode(p, variant, level);
        for (int i = 0; i < p.count; i++) printRecursive(p.child[i], variant, level + 1);
        if (variant == 3 || variant == 5) printNode(p, variant, level);
    }

    static class Frame {
        Node node;
        int level;
        boolean visited;
        Frame(Node node, int level, boolean visited) {
            this.node = node;
            this.level = level;
            this.visited = visited;
        }
    }

    private void printStack(int variant, int target) {
        Stack<Frame> stack = new Stack<>();
        stack.push(new Frame(root, 1, false));
        while (!stack.empty()) {
            Frame f = stack.pop();
            Node p = f.node;
            if (target > 0 && f.level == target) {
                printNode(p, variant, f.level);
                continue;
            }
            if (f.visited || variant == 4 || variant == 6) printNode(p, variant, f.level);
            if (f.visited) continue;
            if (variant == 3 || variant == 5) stack.push(new Frame(p, f.level, true));
            for (int i = p.count - 1; i >= 0; i--) {
                stack.push(new Frame(p.child[i], f.level + 1, false));
            }
        }
    }

    // Проверяем баланс, порядок ключей и количество детей.
    private int check(Node p) {
        if (p.leaf()) return 1;
        if (p.count < 2 || p.count > 3) throw new AssertionError("Число детей");
        int h = check(p.child[0]);
        if (p.min != p.child[0].min || p.second != p.child[1].min)
            throw new AssertionError("Ключи узла");
        if (p.count == 3 && p.third != p.child[2].min)
            throw new AssertionError("Третий ключ");
        for (int i = 1; i < p.count; i++) {
            if (check(p.child[i]) != h || max(p.child[i - 1]) >= p.child[i].min)
                throw new AssertionError("Баланс или порядок ключей");
        }
        return h + 1;
    }

    private int max(Node p) {
        while (!p.leaf()) p = p.child[p.count - 1];
        return p.min;
    }

    public void check() {
        if (root != null) check(root);
    }
}
