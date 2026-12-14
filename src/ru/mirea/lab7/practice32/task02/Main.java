package ru.mirea.lab7.practice32.task02;

import java.util.Scanner;

// Перестановки без повторений в лексикографическом порядке.
public class Main {
    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static boolean next(int[] a) {
        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) i--;
        if (i < 0) return false;
        int j = a.length - 1;
        while (a[j] <= a[i]) j--;
        swap(a, i, j);
        int l = i + 1;
        int r = a.length - 1;
        while (l < r) {
            swap(a, l, r);
            l++;
            r--;
        }
        return true;
    }

    public static void printAll(int[] a) {
        do {
            for (int x : a) System.out.print(x + " ");
            System.out.println();
        } while (next(a));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;
        printAll(a);
        sc.close();
    }
}
