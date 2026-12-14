package ru.mirea.lab7.practice29.task02;

import java.util.Scanner;

// Алгоритм Флойда — Уоршелла из теоретической части.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int inf = 1000000000;
        int[][] d = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                d[i][j] = sc.nextInt();
                if (d[i][j] == 0) d[i][j] = inf;
            }
        }
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    d[i][j] = Math.min(d[i][j], d[i][k] + d[k][j]);
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > 0) System.out.print(" ");
                if (d[i][j] == inf) System.out.print(0);
                else System.out.print(d[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
