package ru.mirea.lab4.practice18.task03;

// 18.3 — Общий catch
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int i = Integer.parseInt(sc.nextLine());
            System.out.println(2 / i);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getClass().getSimpleName());
        }
        // После catch(Exception) более частные catch недостижимы.
        sc.close();
    }
}
