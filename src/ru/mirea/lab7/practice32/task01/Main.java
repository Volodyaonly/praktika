package ru.mirea.lab7.practice32.task01;

import java.util.Scanner;

// Алгоритм Джонсона — Троттера.
public class Main {
    static void print(int[] a) {
        for (int x : a) System.out.print(x + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] direction = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
            direction[i] = -1;
        }
        print(a);
        while (true) {
            int mobile = -1;
            // Ищем наибольший подвижный элемент.
            for (int i = 0; i < n; i++) {
                int j = i + direction[i];
                if (j >= 0 && j < n && a[i] > a[j]) {
                    if (mobile == -1 || a[i] > a[mobile]) mobile = i;
                }
            }
            if (mobile == -1) break;
            int value = a[mobile];
            int j = mobile + direction[mobile];
            a[mobile] = a[j];
            a[j] = value;

            int temp = direction[mobile];
            direction[mobile] = direction[j];
            direction[j] = temp;

            for (int i = 0; i < n; i++) {
                if (a[i] > value) direction[i] = -direction[i];
            }
            print(a);
        }
        sc.close();
    }
}
