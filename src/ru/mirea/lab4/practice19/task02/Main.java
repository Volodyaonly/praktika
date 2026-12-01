package ru.mirea.lab4.practice19.task02;

// 19.2 — Поиск и сортировка студентов
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        new LabClassDriver().start();
    }
}

interface StudentInfo {
    String getName();
    double getGpa();
}

class Student implements StudentInfo {
    String name;
    double gpa;

    Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }
}

@SuppressWarnings("serial")
class StudentNotFoundException extends Exception {
    StudentNotFoundException(String message) {
        super(message);
    }
}

@SuppressWarnings("serial")
class EmptyStringException extends Exception {
    EmptyStringException(String message) {
        super(message);
    }
}

class LabClass {
    StudentInfo[] students = {
        new Student("Иванов Иван Иванович", 4.2),
        new Student("Петров Петр Петрович", 4.8),
        new Student("Сидоров Сидор Сидорович", 3.9)
    };

    void sort() {
        for (int i = 0; i < students.length - 1; i++) {
            for (int j = 0; j < students.length - i - 1; j++) {
                if (students[j].getGpa() < students[j + 1].getGpa()) {
                    StudentInfo temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    StudentInfo find(String name) throws StudentNotFoundException, EmptyStringException {
        if (name.trim().isEmpty()) {
            throw new EmptyStringException("ФИО не введено");
        }
        for (StudentInfo student : students) {
            if (student.getName().equalsIgnoreCase(name.trim())) {
                return student;
            }
        }
        throw new StudentNotFoundException("Студент не найден");
    }

    void print() {
        for (StudentInfo s : students) {
            System.out.println(s.getName() + ": " + s.getGpa());
        }
    }
}

class LabClassUI {
    void start() {
        LabClass group = new LabClass();
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - сортировка, 2 - поиск, 0 - выход");
        while (sc.hasNextLine()) {
            String choice = sc.nextLine();
            if (choice.equals("0")) break;
            if (choice.equals("1")) {
                group.sort();
                group.print();
            } else if (choice.equals("2")) {
                System.out.print("ФИО: ");
                if (!sc.hasNextLine()) break;
                try {
                    StudentInfo s = group.find(sc.nextLine());
                    System.out.println(s.getName() + ": " + s.getGpa());
                } catch (StudentNotFoundException | EmptyStringException e) {
                    System.out.println(e.getMessage());
                }
            }
        }
        sc.close();
    }
}

class LabClassDriver {
    void start() {
        new LabClassUI().start();
    }
}
