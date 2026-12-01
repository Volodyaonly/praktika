package ru.mirea.lab4.practice20.task05;

// 20.5 — Обобщённая матрица
public class Main {
    public static void main(String[] args) {
        Matrix<Integer> a = new Matrix<>(new Integer[][]{{1, 2}, {3, 4}});
        Matrix<Double> b = new Matrix<>(new Double[][]{{2.0, 0.0}, {1.0, 2.0}});
        System.out.println("Сумма:");
        a.add(b).print();
        System.out.println("Разность:");
        a.subtract(b).print();
        System.out.println("Произведение:");
        a.multiply(b).print();
        System.out.println("Транспонирование:");
        a.transpose().print();
    }
}

class Matrix<T extends Number> {
    T[][] data;
    int rows;
    int cols;

    Matrix(T[][] data) {
        if (data.length == 0 || data[0].length == 0) {
            throw new IllegalArgumentException("Пустая матрица");
        }
        this.data = data;
        rows = data.length;
        cols = data[0].length;
        for (T[] row : data) {
            if (row.length != cols) throw new IllegalArgumentException("Разная длина строк");
        }
    }

    Matrix<Double> add(Matrix<?> b) {
        checkSize(b);
        Double[][] result = new Double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = data[i][j].doubleValue() + b.data[i][j].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    Matrix<Double> subtract(Matrix<?> b) {
        checkSize(b);
        Double[][] result = new Double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = data[i][j].doubleValue() - b.data[i][j].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    Matrix<Double> multiply(Matrix<?> b) {
        if (cols != b.rows) throw new IllegalArgumentException("Несовместимые размеры");
        Double[][] result = new Double[rows][b.cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < b.cols; j++) {
                double sum = 0;
                for (int k = 0; k < cols; k++) {
                    sum += data[i][k].doubleValue() * b.data[k][j].doubleValue();
                }
                result[i][j] = sum;
            }
        }
        return new Matrix<>(result);
    }

    Matrix<Double> transpose() {
        Double[][] result = new Double[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = data[i][j].doubleValue();
            }
        }
        return new Matrix<>(result);
    }

    void checkSize(Matrix<?> b) {
        if (rows != b.rows || cols != b.cols) {
            throw new IllegalArgumentException("Разные размеры матриц");
        }
    }

    void print() {
        for (T[] row : data) {
            for (T x : row) System.out.print(x + " ");
            System.out.println();
        }
    }
}
