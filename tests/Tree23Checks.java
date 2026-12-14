package ru.mirea.lab7.practice31.task01;

public class Tree23Checks {
    public static void main(String[] args) {
        Tree23 tree = new Tree23();
        // Вставляем 100 ключей в перемешанном порядке.
        for (int i = 0; i < 100; i++) {
            int key = (i * 37) % 100 + 1;
            if (!tree.add(key + ", CPU")) throw new AssertionError("Вставка");
            check(tree);
        }
        if (tree.add("1, CPU") || tree.delete(101)) throw new AssertionError("Дубликат или поиск");
        for (int i = 1; i <= 100; i++) {
            if (tree.find(i) == null) throw new AssertionError("Поиск");
        }
        for (int i = 0; i < 100; i++) {
            int key = (i * 53) % 100 + 1;
            if (!tree.delete(key) || tree.find(key) != null) throw new AssertionError("Удаление");
            check(tree);
        }
        if (tree.find(1) != null) throw new AssertionError("Очистка");
        System.out.println("Тесты 2-3 дерева пройдены");
    }

    // Проверяем баланс, порядок ключей и количество детей.
    private static int check(Tree23.Node p) {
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

    private static int max(Tree23.Node p) {
        while (!p.leaf()) p = p.child[p.count - 1];
        return p.min;
    }

    static void check(Tree23 tree) {
        if (tree.root != null) check(tree.root);
    }
}
