import common.ConsoleInput;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import module01.Task01FallSevenTimes;
import module01.Task02Arithmetic;
import module01.Task03ReverseNumber;
import module01.Task04Greeting;
import module01.Task05LuckyNumber;
import module01.Task06FizzBuzz;
import module01.Task07Factorial;
import module01.Task08Primes;
import module01.Task09ArrayStats;
import module01.Task10CountOccurrences;
import module01.Task11RangeSum;
import module01.Task12ArrayFactorials;
import module02.part1.Task1PersonDemo;
import module02.part1.Task2CityDemo;
import module02.part1.Task3CountryDemo;
import module02.part1.Task4FractionDemo;
import module02.part3.Task1MaxOfThreeDemo;
import module02.part3.Task2MinOfFiveDemo;
import module02.part3.Task3AverageDemo;
import module02.part3.Task4MaxInArrayDemo;
import module02.part3.Task5MinInArrayDemo;
import module02.part3.Task6SortDemo;
import module02.part3.Task7BinarySearchDemo;

/**
 * Единая точка входа: интерактивное меню со всеми 23 практическими заданиями.
 * Запуск: {@code java Main} (или скрипт {@code scripts\run.cmd Main}).
 */
public final class Main {

    private static final String[] MENU = {
            "Модуль 01. Переменные, условия, циклы, массивы, методы",
            "  1. Надпись «Fall seven times and stand up eight»",
            "  2. Сумма, разность и произведение двух чисел",
            "  3. Переворот четырёхзначного числа",
            "  4. Приветствие по количеству часов",
            "  5. Счастливое шестизначное число",
            "  6. Fizz Buzz (число от 1 до 100)",
            "  7. Факториал числа",
            "  8. Простые числа в диапазоне",
            "  9. Сумма и среднее арифметическое массива",
            " 10. Количество вхождений числа в массиве",
            " 11. Сумма чисел в диапазоне (метод)",
            " 12. Факториалы элементов массива (метод)",
            "Модуль 02. ООП. Часть 1",
            " 13. Класс «Человек»",
            " 14. Класс «Город»",
            " 15. Класс «Страна»",
            " 16. Класс «Дробь»",
            "Модуль 02. ООП. Часть 3. Шаблонные методы",
            " 17. Максимум из трёх параметров",
            " 18. Минимум из пяти параметров",
            " 19. Среднее арифметическое в массиве",
            " 20. Максимум в массиве",
            " 21. Минимум в массиве",
            " 22. Сортировка массива",
            " 23. Двоичный поиск в массиве"
    };

    private static final List<Consumer<ConsoleInput>> ACTIONS = Arrays.<Consumer<ConsoleInput>>asList(
            Task01FallSevenTimes::run,
            Task02Arithmetic::run,
            Task03ReverseNumber::run,
            Task04Greeting::run,
            Task05LuckyNumber::run,
            Task06FizzBuzz::run,
            Task07Factorial::run,
            Task08Primes::run,
            Task09ArrayStats::run,
            Task10CountOccurrences::run,
            Task11RangeSum::run,
            Task12ArrayFactorials::run,
            Task1PersonDemo::run,
            Task2CityDemo::run,
            Task3CountryDemo::run,
            Task4FractionDemo::run,
            Task1MaxOfThreeDemo::run,
            Task2MinOfFiveDemo::run,
            Task3AverageDemo::run,
            Task4MaxInArrayDemo::run,
            Task5MinInArrayDemo::run,
            Task6SortDemo::run,
            Task7BinarySearchDemo::run
    );

    private Main() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    /** Запускает меню; при завершении потока ввода корректно выходит. */
    public static void run(ConsoleInput in) {
        while (true) {
            printMenu(in);
            int choice;
            try {
                choice = in.readInt("Выберите номер задания (0 — выход): ");
            } catch (IllegalStateException e) {
                in.out().println();
                in.out().println("Ввод завершён. До свидания!");
                return;
            }
            if (choice == 0) {
                in.out().println("До свидания!");
                return;
            }
            if (choice < 1 || choice > ACTIONS.size()) {
                in.out().println("Ошибка: нет задания с номером " + choice
                        + ". Введите число от 0 до " + ACTIONS.size() + ".");
                continue;
            }
            in.out().println();
            try {
                ACTIONS.get(choice - 1).accept(in);
            } catch (IllegalStateException e) {
                in.out().println();
                in.out().println("Ввод завершён: " + e.getMessage());
                return;
            }
            in.out().println();
            in.out().println("------------------------------------------------------------");
        }
    }

    private static void printMenu(ConsoleInput in) {
        in.out().println();
        for (String line : MENU) {
            in.out().println(line);
        }
    }
}
