package ru.mirea.lab5.practice24.task01;

public class Main {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();
        Complex zero = factory.createComplex();
        Complex number = factory.createComplex(3, -2);
        System.out.println(zero);
        System.out.println(number);
        if (zero.real != 0 || zero.image != 0 || number.real != 3 || number.image != -2) {
            throw new AssertionError("Ошибка фабрики");
        }
    }
}

class Complex {
    int real;
    int image;

    Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public String toString() {
        return real + (image >= 0 ? "+" : "") + image + "i";
    }
}

interface ComplexAbstractFactory {
    Complex createComplex();
    Complex createComplex(int real, int image);
}

class ConcreteFactory implements ComplexAbstractFactory {
    public Complex createComplex() {
        return new Complex(0, 0);
    }

    public Complex createComplex(int real, int image) {
        return new Complex(real, image);
    }
}
