"""Компиляция всех заданий, их запуск и проверки граничных случаев без внешних библиотек."""
from pathlib import Path
import re
import shutil
import subprocess
import tempfile

ROOT = Path(__file__).resolve().parents[1]
EXAMPLES = {
    **{f"ru.mirea.lab1.task{number:02}.Main": "" for number in range(1, 6)},
    **{f"ru.mirea.lab2.task{number:02}.Main": "" for number in range(1, 11)},

}
EXAMPLES.update({
    "ru.mirea.lab1.task02.Main": "3\n-3\n-2\n-1\n",
    "ru.mirea.lab1.task05.Main": "0\n",
    "ru.mirea.lab2.task04.Main": "ASUS\nMSI\n",
    "ru.mirea.lab2.task08.Main": "3\none\ntwo\nthree\n",
    "ru.mirea.lab2.task09.Main": "2\n",
    "ru.mirea.lab2.task10.Main": "один    два\tтри\n",
})

def main():
    java = shutil.which("java")
    if not java:
        raise SystemExit("Нужен установленный JDK 17 или новее.")
    javac = shutil.which("javac")
    compiler = [javac] if javac else [java, "-m", "jdk.compiler/com.sun.tools.javac.Main"]
    sources = sorted((ROOT / "src").rglob("*.java"))
    with tempfile.TemporaryDirectory(prefix="praktika-tests-") as folder:
        output = Path(folder)
        result = subprocess.run(
            [*compiler, "--release", "17", "-encoding", "UTF-8", "-Xlint:all", "-d", str(output),
             *map(str, sources), str(ROOT / "tests/RegressionChecks.java"), str(ROOT / "tests/Tree23Checks.java")],
            capture_output=True, text=True, encoding="utf-8", timeout=60,
        )
        assert result.returncode == 0, result.stdout + result.stderr
        assert not result.stderr.strip(), "Предупреждения компилятора:\n" + result.stderr

        def run(class_name, input_text="", args=()):
            completed = subprocess.run(
                [java, "-Dfile.encoding=UTF-8", "-cp", str(output), class_name, *args],
                input=input_text, capture_output=True, text=True, encoding="utf-8", timeout=10,
            )
            assert completed.returncode == 0, class_name + ":\n" + completed.stderr
            assert not completed.stderr.strip(), class_name + ":\n" + completed.stderr
            return completed.stdout

        results = {name: run(name, text) for name, text in EXAMPLES.items()}
        assert len(results) == 15
        assert "Сумма: 55" in results["ru.mirea.lab1.task01.Main"]
        assert "Среднее: 5.5" in results["ru.mirea.lab1.task01.Main"]
        statistics = results["ru.mirea.lab1.task02.Main"]
        assert all(line in statistics for line in ["Сумма: -6", "Максимум: -1", "Минимум: -3"])
        assert run("ru.mirea.lab1.task03.Main", args=("first", "second")) == "first\nsecond\n"
        harmonic = results["ru.mirea.lab1.task04.Main"].splitlines()
        assert len(harmonic) == 10 and float(harmonic[0]) == 1 and float(harmonic[-1]) == 0.1
        assert "0! = 1" in results["ru.mirea.lab1.task05.Main"]
        assert "13! = 6227020800" in run("ru.mirea.lab1.task05.Main", args=("13",))
        assert "неотрицательных" in run("ru.mirea.lab1.task05.Main", args=("-1",))
        assert "целое число" in run("ru.mirea.lab1.task05.Main", args=("wrong",))

        corrected = run("ru.mirea.lab1.task02.Main", "bad\n2147483648\n2\n2147483647\n2147483647\n")
        assert "Сумма: 4294967294" in corrected
        positive_values = run("ru.mirea.lab1.task02.Main", "2\n100000\n200000\n")
        assert "Минимум: 100000" in positive_values
        zero_length = run("ru.mirea.lab1.task02.Main", "0\n1\n-5\n")
        assert "Сумма: -5" in zero_length and "Максимум: -5" in zero_length

        reversed_strings = results["ru.mirea.lab2.task08.Main"]
        assert "one two three" in reversed_strings and "three two one" in reversed_strings
        assert "Обратный массив" in run("ru.mirea.lab2.task08.Main", "0\n")
        assert "Слов: 3" in results["ru.mirea.lab2.task10.Main"]
        assert "Слов: 0" in run("ru.mirea.lab2.task10.Main", "   \n")

        for players in (2, 10):
            hands = run("ru.mirea.lab2.task09.Main", f"{players}\n")
            cards = re.findall(r"^  (.+)$", hands, re.M)
            assert len(cards) == players * 5 and len(set(cards)) == len(cards)
        rejected_players = run("ru.mirea.lab2.task09.Main", "11\n2\n")
        assert "Ошибка" in rejected_players and "Игрок 2:" in rejected_players

        interactive = [name for name, text in EXAMPLES.items() if text]
        for name in interactive:
            assert "Ввод завершён" in run(name), "Неправильно обработан конец ввода: " + name
        merged = run("ru.mirea.lab3.task03.Main").split("Объединённый отсортированный список:")[1]
        assert re.findall(r"iDNumber=(\d+)", merged) == ["1", "2", "3", "4", "5"]
        scenario = "5\n2\nX\n1\nA\n20\n1\nB\n21\n1\nC\n22\n3\n2\nB\n3\n2\nA\n3\n2\nC\n5\n1\nD\n23\n4\n5\n0\n"
        for name, prefix in (
            ("ru.mirea.lab3.task01.Main", ""),
            ("ru.mirea.lab3.task02.Main", "1\n"),
            ("ru.mirea.lab3.task02.Main", "2\n"),
        ):
            output_text = run(name, prefix + scenario)
            assert output_text.count("Список пуст? true") == 3
            assert output_text.count("Студент: A, Возраст: 20") == 2
            assert output_text.count("Студент: B, Возраст: 21") == 1
            assert output_text.count("Студент: C, Возраст: 22") == 3

        assert "Деление на ноль" in run("ru.mirea.lab4.practice18.task01.Main", "")
        assert "Нужно целое число" in run("ru.mirea.lab4.practice18.task02.Main", "Qwerty\n")
        assert "ArithmeticException" in run("ru.mirea.lab4.practice18.task03.Main", "0\n")
        assert "Блок finally выполнен" in run("ru.mirea.lab4.practice18.task04.Main", "0\n")
        assert "Ключ равен null" in run("ru.mirea.lab4.practice18.task05.Main", "")
        assert "Ключ равен null" in run("ru.mirea.lab4.practice18.task06.Main", "")
        assert "Пустой ключ" in run("ru.mirea.lab4.practice18.task07.Main", "\n")
        assert "Данные: abc" in run("ru.mirea.lab4.practice18.task08.Main", "\nabc\n")
        assert "Недействительный ИНН" in run("ru.mirea.lab4.practice19.task01.Main", "Иванов Иван Иванович\n000\n")
        assert "Студент не найден" in run("ru.mirea.lab4.practice19.task02.Main", "1\n2\nНеизвестный\n0\n")
        assert "Hello 10 2.5" in run("ru.mirea.lab4.practice20.task01.Main", "")
        assert "Double" in run("ru.mirea.lab4.practice20.task02.Main", "")
        assert "Dog" in run("ru.mirea.lab4.practice20.task03.Main", "")
        assert "Максимум: 9" in run("ru.mirea.lab4.practice20.task04.Main", "")
        assert "4.0 4.0" in run("ru.mirea.lab4.practice20.task05.Main", "")
        assert "[1, 2, 3]" in run("ru.mirea.lab4.practice21.task01.Main", "")
        assert "20" in run("ru.mirea.lab4.practice21.task02.Main", "")
        assert "b" in run("ru.mirea.lab4.practice21.task03.Main", "")
        assert "Содержимое каталога:" in run("ru.mirea.lab4.practice21.task04.Main", "")
        assert "one=1" in run("ru.mirea.lab4.practice21.task05.Main", "")

        assert "5.0" in run("ru.mirea.lab5.practice22.task01.Main", "2 3 +\n")
        assert "Невозможно выполнить POP" in run("ru.mirea.lab5.practice22.task01.Main", "1 2 + *\n")
        assert "Все тесты RPN пройдены" in run("ru.mirea.lab5.practice22.task03.Main")
        assert "Все тесты очередей на массиве пройдены" in run("ru.mirea.lab5.practice23.task01.Main")
        assert "Тесты LinkedQueue и ArrayQueue пройдены" in run("ru.mirea.lab5.practice23.task02.Main")
        assert "результат = 16" in run("ru.mirea.lab5.practice23.task03.Main", args=("5",))
        table = run("ru.mirea.lab5.practice23.task04.Main")
        assert [line.split(maxsplit=1)[1] for line in table.splitlines()[1:]] == [
            "0", "division by zero", "32000000", "121500000", "341333333",
            "overflow", "overflow", "overflow", "overflow", "overflow", "overflow"]
        assert "2     5" in run("ru.mirea.lab5.practice23.task04.Main", args=("x * (y - 2)*z + 1",))
        assert "0     -2147483648" in run("ru.mirea.lab5.practice23.task04.Main", args=("-2147483648",))
        assert "Ошибка" in run("ru.mirea.lab5.practice23.task04.Main", args=("x + (",))
        assert "0     14" in run("ru.mirea.lab5.practice23.task04.Main", args=("2 + 3 * 4",))
        assert "0     20" in run("ru.mirea.lab5.practice23.task04.Main", args=("(2 + 3) * 4",))
        assert "2     -2" in run("ru.mirea.lab5.practice23.task04.Main", args=("-(x)",))
        assert "0     -2147483648" in run("ru.mirea.lab5.practice23.task04.Main", args=("- 2147483648",))
        assert "0     overflow" in run("ru.mirea.lab5.practice23.task04.Main", args=("2147483647 + 1",))
        assert "0     overflow" in run("ru.mirea.lab5.practice23.task04.Main", args=("-2147483648 / -1",))
        assert "3-2i" in run("ru.mirea.lab5.practice24.task01.Main")
        assert "Сумма: 5" in run("ru.mirea.lab5.practice24.task02.Main")
        assert "Тесты редактора пройдены" in run("ru.mirea.lab5.practice24.task03.Main", args=("--test",))

        assert "Тесты хеш-таблицы пройдены" in run("ru.mirea.lab6.practice27.task01.Main")
        dictionary = run("ru.mirea.lab6.practice27.task02.Main").splitlines()
        assert dictionary == [f"key{i} = value{i}" for i in range(1, 11)]
        search = run("ru.mirea.lab6.practice27.task03.Main")
        assert "Поиск key5: value5" in search and "Удаление key5: true" in search
        assert "После удаления: null" in search and "Поиск key6: value6" in search
        priority = run("ru.mirea.lab6.practice27.task04.Main")
        assert [line for line in priority.splitlines() if line.startswith("Извлечён:")] == [
            "Извлечён: 1", "Извлечён: 2", "Извлечён: 3"]
        assert "Осталось: [4, 5, 6, 7, 8, 9, 10]" in priority
        assert "TreeSet: [Апельсин, Банан, Груша, Яблоко]" in run("ru.mirea.lab6.practice28.task01.Main")
        assert run("ru.mirea.lab6.practice28.task02.Main") == ""
        assert "Тесты вещественных ключей пройдены" in run("ru.mirea.lab6.practice28.task03.Main")

        assert run("ru.mirea.lab7.practice29.task01.Main", "5\n0 1 0 0 0\n1 0 1 1 0\n0 1 0 0 0\n0 1 0 0 0\n0 0 0 0 0\n").strip() == "3"
        assert run("ru.mirea.lab7.practice29.task01.Main", "0\n").strip() == "0"
        assert run("ru.mirea.lab7.practice29.task02.Main", "3\n0 2 9\n0 0 3\n0 0 0\n").strip() == "0 2 5\n0 0 3\n0 0 0"
        assert run("ru.mirea.lab7.practice29.task02.Main", "2\n0 2\n3 0\n").strip() == "5 2\n3 5"
        tree = run("ru.mirea.lab7.practice30.task01.Main")
        assert all(x in tree for x in ["Высота: 4", "Ширина: 4", "Количество узлов: 8", "Поиск 6: true", "После отражения равны: false"])
        for message in ["aaabbc", "аааа", "hello world", "a"]:
            assert "Декодировано: " + message in run("ru.mirea.lab7.practice30.task02.Main", message + "\n")
        bst = run("ru.mirea.lab7.practice30.task03.Main")
        assert all(x in bst for x in ["1 2 3 4 5 6 8 10 12 14", "1 2 3 5 6 8 10 12 14", "BST: true", "Дерево пусто: true", "Высота 1: 33", "Высота 2: 11"])
        assert "Тесты 2-3 дерева пройдены" in run("ru.mirea.lab7.practice31.task01.Tree23Checks")
        proc_file = output / "PROCS.TXT"
        shutil.copyfile(ROOT / "PROCS.TXT", proc_file)
        for variant in range(1, 7):
            args = (str(variant),)
            recursive = run("ru.mirea.lab7.practice31.task01.Main", "L\nE\n", args=args + ("R", str(proc_file)))
            iterative = run("ru.mirea.lab7.practice31.task01.Main", "L\nE\n", args=args + ("C", str(proc_file)))
            assert recursive == iterative
        assert "1, 2, 5, 6," in run("ru.mirea.lab7.practice31.task01.Main", "L\nE\n", args=("1", "R", str(proc_file)))
        cmd = "A 5\nD 99\nD 2\nA 3\nTest CPU\n3.0\n1024\n0.5\n100\n200\nS\nE\n"
        result = run("ru.mirea.lab7.practice31.task01.Main", cmd, args=("2", "C", str(proc_file)))
        assert "Запись уже существует" in result and "Запись не найдена" in result and "Сохранено" in result
        records = proc_file.read_text(encoding="utf-8").splitlines()
        assert [int(s.split(",")[0]) for s in records] == [1, 3, 5, 6]
        assert records[1] == "3, Test CPU, 3.0, 1024, 0.5, 100, 200"
        assert "1, 3, 5, 6," in run("ru.mirea.lab7.practice31.task01.Main", "L\nE\n", args=("1", "C", str(proc_file)))
        permutations = [tuple(map(int, line.split())) for line in run("ru.mirea.lab7.practice32.task01.Main", "4\n").splitlines()]
        assert len(permutations) == len(set(permutations)) == 24
        assert all(sorted(p) == [1, 2, 3, 4] for p in permutations)
        for a, b in zip(permutations, permutations[1:]):
            diff = [i for i in range(4) if a[i] != b[i]]
            assert len(diff) == 2 and diff[1] == diff[0] + 1
        assert [line.strip() for line in run("ru.mirea.lab7.practice32.task02.Main", "3\n").splitlines()] == ["1 2 3", "1 3 2", "2 1 3", "2 3 1", "3 1 2", "3 2 1"]
        assert [line.strip() for line in run("ru.mirea.lab7.practice32.task03.Main", "3 2 1 1\n").splitlines()] == ["1 1 2", "1 2 1", "2 1 1"]

        model_checks = run("RegressionChecks").strip()
        print(f"Компиляция {len(sources)} Java-файлов: без ошибок и предупреждений.")
        print("Проверены консольные сценарии, списки, исключения, дженерики, стек, очереди, выражения, фабрики, хеш-таблицы, множества, графы, деревья и перестановки. GUI скомпилирован; графические окна вручную не проверяются.")
        print(model_checks)

if __name__ == "__main__":
    main()
