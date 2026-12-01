package ru.mirea.lab4.practice19.task01;

// 19.1 — Проверка ИНН и собственное исключение
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Учебный пример: Иванов Иван Иванович, 123456789047");
        System.out.print("ФИО: ");
        String name = sc.nextLine();
        System.out.print("ИНН: ");
        String inn = sc.nextLine();

        try {
            checkInn(name, inn);
            System.out.println("Заказ оформлен");
        } catch (InvalidInnException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    static void checkInn(String name, String inn) throws InvalidInnException {
        // Учебная база: одна вымышленная запись.
        if (!name.equalsIgnoreCase("Иванов Иван Иванович")
                || !inn.equals("123456789047")) {
            throw new InvalidInnException("Недействительный ИНН для клиента");
        }
    }
}

@SuppressWarnings("serial")
class InvalidInnException extends Exception {
    InvalidInnException(String message) {
        super(message);
    }
}
