package ru.mirea.lab6.practice28.task02;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Иван");
        map.put("Сидоров", "Алексей");
        map.put("Смирнова", "Анна");
        map.put("Кузнецова", "Анна");
        map.put("Попова", "Анна");
        map.put("Васильев", "Дмитрий");
        map.put("Орлов", "Дмитрий");
        map.put("Морозова", "Мария");
        map.put("Волков", "Сергей");
        return map;
    }

    public static int getSameFirstNameCount(Map<String, String> map, String name) {
        int count = 0;
        for (String value : map.values()) {
            if (name.equals(value)) count++;
        }
        return count;
    }

    public static int getSameLastNameCount(Map<String, String> map, String lastName) {
        // Ключи Map уникальны, одинаковая фамилия заменяет предыдущую запись.
        return map.containsKey(lastName) ? 1 : 0;
    }

    public static void main(String[] args) {
        // По условию ни ввода, ни вывода на экран.
        Map<String, String> map = createMap();
        if (map.size() != 10
                || getSameFirstNameCount(map, "Анна") != 3
                || getSameFirstNameCount(map, "Иван") != 2
                || getSameFirstNameCount(map, "Дмитрий") != 2
                || getSameFirstNameCount(map, "Неизвестный") != 0
                || getSameLastNameCount(map, "Иванов") != 1
                || getSameLastNameCount(map, "Неизвестный") != 0) {
            throw new AssertionError("Тест не пройден");
        }

        map.put("Иванов", "Павел");
        if (map.size() != 10 || getSameLastNameCount(map, "Иванов") != 1
                || getSameFirstNameCount(map, "Иван") != 1) {
            throw new AssertionError("Ошибка при замене значения");
        }
    }
}
