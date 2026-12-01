package ru.mirea.lab4.practice18.task04;

// 18.4 — Блок finally
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int i = Integer.parseInt(sc.nextLine());
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Нужно целое число");
        } catch (ArithmeticException e) {
            System.out.println("Деление на ноль");
        } finally {
            System.out.println("Блок finally выполнен");
            sc.close();
        }
    }
}
