package ru.mirea.lab7.practice32.task03;

import java.util.Scanner;
import java.util.Arrays;

// Перестановки с повторениями: ввод N и N чисел.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        ru.mirea.lab7.practice32.task02.Main.printAll(a);
        sc.close();
    }
}
