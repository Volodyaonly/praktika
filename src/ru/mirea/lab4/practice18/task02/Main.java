package ru.mirea.lab4.practice18.task02;

// 18.2 — Обработка ошибок ввода
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        try {
            int i = Integer.parseInt(sc.nextLine());
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Нужно целое число");
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        }
        sc.close();
    }
}
