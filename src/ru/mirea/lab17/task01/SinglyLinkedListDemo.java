package ru.mirea.lab17.task01;

import java.util.Scanner;

public class SinglyLinkedListDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SingleLinkedList list = new SingleLinkedList();
        int choice;

        do {
            System.out.println("\n--- МЕНЮ (Односвязный список) ---");
            System.out.println("1. Добавить студента");
            System.out.println("2. Удалить студента по имени");
            System.out.println("3. Вывести всех студентов");
            System.out.println("4. Очистить список");
            System.out.println("5. Проверить на пустоту");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Имя: ");
                    String name = sc.nextLine();
                    System.out.print("Возраст: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    list.add(new Student(name, age));
                    System.out.println("Студент добавлен.");
                    break;
                case 2:
                    System.out.print("Имя для удаления: ");
                    String delName = sc.nextLine();
                    list.remove(delName);
                    break;
                case 3:
                    list.print();
                    break;
                case 4:
                    list.clear();
                    System.out.println("Список очищен.");
                    break;
                case 5:
                    System.out.println("Список пуст? " + list.isEmpty());
                    break;
                case 0:
                    System.out.println("Выход...");
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        } while (choice != 0);

        sc.close();
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void print() {
        System.out.println("Студент: " + name + ", Возраст: " + age);
    }
}

class SingleNode {
    Student data;
    SingleNode next;

    SingleNode(Student data) {
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList {
    private SingleNode head;

    SingleLinkedList() {
        head = null;
    }

    boolean isEmpty() {
        return head == null;
    }

    void add(Student s) {
        SingleNode newNode = new SingleNode(s);
        if (head == null) {
            head = newNode;
        } else {
            SingleNode current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    void remove(String name) {
        if (head == null) return;
        if (head.data.name.equals(name)) {
            head = head.next;
            return;
        }
        SingleNode current = head;
        while (current.next != null && !current.next.data.name.equals(name)) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    void print() {
        if (isEmpty()) {
            System.out.println("Список пуст.");
            return;
        }
        SingleNode current = head;
        while (current != null) {
            current.data.print();
            current = current.next;
        }
    }

    void clear() {
        head = null;
    }
}
