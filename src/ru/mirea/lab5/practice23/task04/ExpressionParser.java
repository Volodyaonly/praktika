package ru.mirea.lab5.practice23.task04;

// Рекурсивный спуск: сумма -> произведение -> унарная операция.
public class ExpressionParser {
    private String text;
    private int pos;

    public TripleExpression parse(String expression) {
        text = expression;
        pos = 0;
        TripleExpression result = sum();
        skipSpaces();
        if (pos != text.length()) throw new IllegalArgumentException("Лишний символ: " + pos);
        return result;
    }

    private TripleExpression sum() {
        TripleExpression left = product();
        while (true) {
            if (take('+')) left = new Binary(left, product(), '+');
            else if (take('-')) left = new Binary(left, product(), '-');
            else return left;
        }
    }

    private TripleExpression product() {
        TripleExpression left = unary();
        while (true) {
            if (take('*')) left = new Binary(left, unary(), '*');
            else if (take('/')) left = new Binary(left, unary(), '/');
            else return left;
        }
    }

    private TripleExpression unary() {
        skipSpaces();
        if (take('-')) {
            // Отрицательная константа, в том числе -2147483648.
            if (pos < text.length() && digit(text.charAt(pos))) return number(true);
            TripleExpression value = unary();
            return (x, y, z) -> Math.negateExact(value.evaluate(x, y, z));
        }
        if (take('(')) {
            TripleExpression value = sum();
            if (!take(')')) throw new IllegalArgumentException("Ожидалась скобка )");
            return value;
        }
        if (take('x')) return (x, y, z) -> x;
        if (take('y')) return (x, y, z) -> y;
        if (take('z')) return (x, y, z) -> z;
        if (pos < text.length() && digit(text.charAt(pos))) return number(false);
        throw new IllegalArgumentException("Ожидалось число или переменная: " + pos);
    }

    private TripleExpression number(boolean negative) {
        int start = pos;
        while (pos < text.length() && digit(text.charAt(pos))) pos++;
        int value = Integer.parseInt((negative ? "-" : "") + text.substring(start, pos));
        return (x, y, z) -> value;
    }

    private boolean digit(char c) {
        return c >= '0' && c <= '9';
    }

    private boolean take(char c) {
        skipSpaces();
        if (pos < text.length() && text.charAt(pos) == c) {
            pos++;
            return true;
        }
        return false;
    }

    private void skipSpaces() {
        while (pos < text.length() && Character.isWhitespace(text.charAt(pos))) pos++;
    }

    private static class Binary implements TripleExpression {
        private TripleExpression left;
        private TripleExpression right;
        private char op;

        Binary(TripleExpression left, TripleExpression right, char op) {
            this.left = left;
            this.right = right;
            this.op = op;
        }

        public int evaluate(int x, int y, int z) {
            int a = left.evaluate(x, y, z);
            int b = right.evaluate(x, y, z);
            switch (op) {
                case '+': return Math.addExact(a, b);
                case '-': return Math.subtractExact(a, b);
                case '*': return Math.multiplyExact(a, b);
                default:
                    if (b == 0) throw new ArithmeticException("division by zero");
                    if (a == Integer.MIN_VALUE && b == -1) throw new ArithmeticException("overflow");
                    return a / b;
            }
        }
    }
}
