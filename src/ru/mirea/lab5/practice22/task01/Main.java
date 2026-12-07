package ru.mirea.lab5.practice22.task01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите ОПН, например: 2 3 +");
        if (sc.hasNextLine()) {
            try {
                System.out.println(new Calculator().calculate(sc.nextLine()));
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}
