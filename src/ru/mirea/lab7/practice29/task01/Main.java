package ru.mirea.lab7.practice29.task01;

import java.util.Scanner;

// Города и дороги: каждую дорогу считаем один раз.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int roads = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int value = sc.nextInt();
                if (j > i && value == 1) roads++;
            }
        }
        System.out.println(roads);
        sc.close();
    }
}
