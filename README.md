# Практические работы по Java — №1, №2, №9 и №17

В репозитории находятся практики №1, №2, №9 и №17: 18 самостоятельных заданий. Нужен JDK 17 или новее.

## Запуск

Открой проект в IntelliJ IDEA, отметь `src` как **Sources Root**, открой нужный класс с методом `main` и запусти его.

```bash
javac --release 17 -encoding UTF-8 -d out @sources.txt
java -Dfile.encoding=UTF-8 -cp out ru.mirea.lab2.task01.Main
```

## Задания

| Практика | Пакет | Содержание |
| --- | --- | --- |
| 1 | `ru.mirea.lab1.task01` | Сумма и среднее массива |
| 1 | `ru.mirea.lab1.task02` | Ввод массива, сумма, минимум и максимум |
| 1 | `ru.mirea.lab1.task03` | Аргументы командной строки |
| 1 | `ru.mirea.lab1.task04` | Первые десять членов гармонического ряда |
| 1 | `ru.mirea.lab1.task05` | Факториал с `BigInteger` |
| 2 | `ru.mirea.lab2.task01` | Автор книги: `Author` |
| 2 | `ru.mirea.lab2.task02` | Координаты и движение мяча: `Ball` |
| 2 | `ru.mirea.lab2.task03` | Окружности: минимум, максимум и сортировка |
| 2 | `ru.mirea.lab2.task04` | Добавление, поиск и удаление компьютеров |
| 2 | `ru.mirea.lab2.task05` | Собака и перевод возраста |
| 2 | `ru.mirea.lab2.task06` | Площадь и длина окружности |
| 2 | `ru.mirea.lab2.task07` | Книжная полка и сортировка по году |
| 2 | `ru.mirea.lab2.task08` | Обратный порядок массива строк |
| 2 | `ru.mirea.lab2.task09` | Раздача пяти карт каждому игроку |
| 2 | `ru.mirea.lab2.task10` | Подсчёт слов в строке |
| 9 | `ru.mirea.lab9.task03.SortedListMerge` | Слияние списков студентов с сортировкой по ID |
| 17 | `ru.mirea.lab17.task01.SinglyLinkedListDemo` | Односвязный список студентов |
| 17 | `ru.mirea.lab17.task02.DoubleAndCircularListDemo` | Двусвязный и кольцевой списки студентов |

## Проверка

```bash
python3 tests/check_examples.py
```

Тесты компилируют исходники, запускают все 18 заданий и проверяют граничные случаи. Другие практики доступны в истории Git.
