package ru.mirea.lab5.practice23.task03;

public class Main {
    public static void main(String[] args) {
        try {
            int x = 5;
            if (args.length > 0) x = Integer.parseInt(args[0]);

            Expression variable = new Variable("x");
            Expression square = new Multiply(variable, variable);
            Expression twice = new Multiply(new Const(2), variable);
            Expression expression = new Add(new Subtract(square, twice), new Const(1));
            System.out.println("x = " + x + ", результат = " + expression.evaluate(x));

            Expression example = new Subtract(twice, new Const(3));
            System.out.println("2x - 3 при x = 5: " + example.evaluate(5));
        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

interface Expression {
    int evaluate(int x);
}

class Const implements Expression {
    private int value;
    Const(int value) { this.value = value; }
    public int evaluate(int x) { return value; }
}

class Variable implements Expression {
    Variable(String name) { }
    public int evaluate(int x) { return x; }
}

abstract class BinaryOperation implements Expression {
    private Expression left;
    private Expression right;

    BinaryOperation(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    public int evaluate(int x) {
        return operation(left.evaluate(x), right.evaluate(x));
    }

    abstract int operation(int a, int b);
}

class Add extends BinaryOperation {
    Add(Expression a, Expression b) { super(a, b); }
    int operation(int a, int b) { return a + b; }
}

class Subtract extends BinaryOperation {
    Subtract(Expression a, Expression b) { super(a, b); }
    int operation(int a, int b) { return a - b; }
}

class Multiply extends BinaryOperation {
    Multiply(Expression a, Expression b) { super(a, b); }
    int operation(int a, int b) { return a * b; }
}

class Divide extends BinaryOperation {
    Divide(Expression a, Expression b) { super(a, b); }
    int operation(int a, int b) { return a / b; }
}
