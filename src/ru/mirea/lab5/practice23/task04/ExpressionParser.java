package ru.mirea.lab5.practice23.task04;

// Рекурсивный спуск: сумма -> произведение -> число, переменная или скобки.
public class ExpressionParser {
    private String text;
    private int pos;

    public TripleExpression parse(String expression) {
        text = expression;
        pos = 0;
        TripleExpression result = sum();
        if (peek() != '\0') throw new IllegalArgumentException("Лишний символ: " + pos);
        return result;
    }

    private TripleExpression sum() {
        TripleExpression left = product();
        while (peek() == '+' || peek() == '-') {
            char op = text.charAt(pos++);
            left = new Node(op, left, product());
        }
        return left;
    }

    private TripleExpression product() {
        TripleExpression left = unary();
        while (peek() == '*' || peek() == '/') {
            char op = text.charAt(pos++);
            left = new Node(op, left, unary());
        }
        return left;
    }

    private TripleExpression unary() {
        char c = peek();
        if (c == '-') {
            pos++;
            if (digit(peek())) return number(true);
            return new Node('~', unary(), null);
        }
        if (c == '(') {
            pos++;
            TripleExpression result = sum();
            if (peek() != ')') throw new IllegalArgumentException("Ожидалась скобка )");
            pos++;
            return result;
        }
        if (c == 'x' || c == 'y' || c == 'z') {
            pos++;
            return new Node(c, null, null);
        }
        if (digit(c)) return number(false);
        throw new IllegalArgumentException("Ожидалось число или переменная: " + pos);
    }

    private TripleExpression number(boolean negative) {
        int start = pos;
        while (pos < text.length() && digit(text.charAt(pos))) pos++;
        String value = text.substring(start, pos);
        if (negative) value = "-" + value;
        return new Node(Integer.parseInt(value));
    }

    private boolean digit(char c) {
        return c >= '0' && c <= '9';
    }

    private char peek() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) pos++;
        if (pos == text.length()) return '\0';
        if (text.charAt(pos) == '\0') throw new IllegalArgumentException("Недопустимый символ");
        return text.charAt(pos);
    }

    // Узел дерева: число, переменная или операция.
    private static class Node implements TripleExpression {
        private char op;
        private int value;
        private TripleExpression left;
        private TripleExpression right;

        Node(int value) {
            this.value = value;
            op = 'n';
        }

        Node(char op, TripleExpression left, TripleExpression right) {
            this.op = op;
            this.left = left;
            this.right = right;
        }

        public int evaluate(int x, int y, int z) {
            if (op == 'n') return value;
            if (op == 'x') return x;
            if (op == 'y') return y;
            if (op == 'z') return z;
            if (op == '~') return Math.negateExact(left.evaluate(x, y, z));

            int a = left.evaluate(x, y, z);
            int b = right.evaluate(x, y, z);
            if (op == '+') return Math.addExact(a, b);
            if (op == '-') return Math.subtractExact(a, b);
            if (op == '*') return Math.multiplyExact(a, b);
            if (b == 0) throw new ArithmeticException("division by zero");
            if (a == Integer.MIN_VALUE && b == -1)
                throw new ArithmeticException("overflow");
            return a / b;
        }
    }
}
