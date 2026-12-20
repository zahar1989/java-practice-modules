package module02.part3;

import static testutil.Assert.assertArrayEquals;
import static testutil.Assert.assertContains;
import static testutil.Assert.assertEquals;
import static testutil.Assert.assertThrows;
import static testutil.Assert.assertTrue;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Random;
import testutil.ConsoleTestUtil;
import testutil.MiniTest;

/** Тесты к заданиям модуля 02, часть 3 (шаблонные методы / обобщения). */
public final class Module02Part3Test {

    private Module02Part3Test() {
    }

    public static void run(MiniTest t) {
        t.suite("Модуль 02. ООП. Часть 3. Шаблонные методы");

        // ---------- Задание 1 ----------
        t.test("Задание 1: максимум из трёх параметров", () -> {
            assertEquals(7, GenericAlgorithms.maxOfThree(3, 7, 5), "максимум в середине");
            assertEquals(7, GenericAlgorithms.maxOfThree(7, 3, 5), "максимум первый");
            assertEquals(7, GenericAlgorithms.maxOfThree(3, 5, 7), "максимум последний");
            assertEquals(4, GenericAlgorithms.maxOfThree(4, 4, 4), "все равны");
            assertEquals(2, GenericAlgorithms.maxOfThree(2, 2, 1), "максимум повторяется");
            assertEquals(-1, GenericAlgorithms.maxOfThree(-5, -1, -9), "отрицательные числа");
            assertEquals("orange", GenericAlgorithms.maxOfThree("apple", "orange", "banana"), "строки");
            assertEquals(2.5, GenericAlgorithms.maxOfThree(2.5, -1.0, 2.4), 0.0, "дробные числа");
            assertEquals(LocalDate.of(2024, 1, 1),
                    GenericAlgorithms.maxOfThree(LocalDate.of(2020, 5, 5), LocalDate.of(2024, 1, 1), LocalDate.of(2021, 3, 3)),
                    "даты (любой Comparable-тип)");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.maxOfThree(null, 1, 2), "null");
        });

        // ---------- Задание 2 ----------
        t.test("Задание 2: минимум из пяти параметров", () -> {
            assertEquals(1, GenericAlgorithms.minOfFive(9, 4, 7, 1, 6), "минимум в середине");
            assertEquals(1, GenericAlgorithms.minOfFive(1, 4, 7, 9, 6), "минимум первый");
            assertEquals(1, GenericAlgorithms.minOfFive(9, 4, 7, 6, 1), "минимум последний");
            assertEquals(5, GenericAlgorithms.minOfFive(5, 5, 5, 5, 5), "все равны");
            assertEquals(-9, GenericAlgorithms.minOfFive(-1, -4, -7, -9, -2), "отрицательные числа");
            assertEquals("apple",
                    GenericAlgorithms.minOfFive("pear", "apple", "kiwi", "plum", "fig"), "строки");
            assertEquals(-3.0, GenericAlgorithms.minOfFive(2.5, 0.7, -3.0, 8.1, 4.4), 0.0, "дробные числа");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.minOfFive(1, 2, 3, 4, null), "null");
        });

        // ---------- Задание 3 ----------
        t.test("Задание 3: среднее арифметическое в массиве", () -> {
            assertEquals(7.5, GenericAlgorithms.average(new Integer[] {4, 7, 9, 10}), 1e-9, "Integer");
            assertEquals(2.5, GenericAlgorithms.average(new Double[] {1.0, 2.0, 3.0, 4.0}), 1e-9, "Double");
            assertEquals(5.0, GenericAlgorithms.average(new Integer[] {5}), 1e-9, "один элемент");
            assertEquals(0.0, GenericAlgorithms.average(new Integer[] {-1, 1}), 1e-9, "отрицательные и положительные");
            assertEquals(25.0, GenericAlgorithms.average(new Long[] {10L, 20L, 30L, 40L}), 1e-9, "Long");
            assertEquals(2.0, GenericAlgorithms.average(new BigDecimal[] {
                    new BigDecimal("1.5"), new BigDecimal("2.5")}), 1e-9, "BigDecimal");
            assertEquals(1.0 / 3.0, GenericAlgorithms.average(new Integer[] {0, 0, 1}), 1e-9, "периодическая дробь");
        });
        t.test("Задание 3: среднее арифметическое — некорректные аргументы", () -> {
            assertThrows(IllegalArgumentException.class, () -> GenericAlgorithms.average(new Integer[0]), "пустой массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.average(null), "null-массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.average(new Integer[] {1, null, 3}), "null-элемент");
        });

        // ---------- Задание 4 ----------
        t.test("Задание 4: максимум в массиве", () -> {
            assertEquals(9, GenericAlgorithms.maxInArray(new Integer[] {3, 9, 1, 7, 5}), "максимум в середине");
            assertEquals(9, GenericAlgorithms.maxInArray(new Integer[] {9, 3, 1}), "максимум первый");
            assertEquals(9, GenericAlgorithms.maxInArray(new Integer[] {1, 3, 9}), "максимум последний");
            assertEquals(-2, GenericAlgorithms.maxInArray(new Integer[] {-5, -2, -9}), "отрицательные числа");
            assertEquals(42, GenericAlgorithms.maxInArray(new Integer[] {42}), "один элемент");
            assertEquals("orange", GenericAlgorithms.maxInArray(new String[] {"apple", "orange", "banana"}), "строки");
            assertEquals(2.5, GenericAlgorithms.maxInArray(new Double[] {-2.5, 2.5, 0.0}), 0.0, "дробные числа");
        });
        t.test("Задание 4: максимум в массиве — некорректные аргументы", () -> {
            assertThrows(IllegalArgumentException.class, () -> GenericAlgorithms.maxInArray(new Integer[0]), "пустой массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.maxInArray(null), "null-массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.maxInArray(new Integer[] {1, null}), "null-элемент");
        });

        // ---------- Задание 5 ----------
        t.test("Задание 5: минимум в массиве", () -> {
            assertEquals(1, GenericAlgorithms.minInArray(new Integer[] {3, 9, 1, 7, 5}), "минимум в середине");
            assertEquals(1, GenericAlgorithms.minInArray(new Integer[] {1, 3, 9}), "минимум первый");
            assertEquals(1, GenericAlgorithms.minInArray(new Integer[] {3, 9, 1}), "минимум последний");
            assertEquals(-9, GenericAlgorithms.minInArray(new Integer[] {-5, -2, -9}), "отрицательные числа");
            assertEquals(42, GenericAlgorithms.minInArray(new Integer[] {42}), "один элемент");
            assertEquals("apple", GenericAlgorithms.minInArray(new String[] {"orange", "apple", "banana"}), "строки");
            assertEquals(-2.5, GenericAlgorithms.minInArray(new Double[] {-2.5, 2.5, 0.0}), 0.0, "дробные числа");
        });
        t.test("Задание 5: минимум в массиве — некорректные аргументы", () -> {
            assertThrows(IllegalArgumentException.class, () -> GenericAlgorithms.minInArray(new Integer[0]), "пустой массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.minInArray(null), "null-массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.minInArray(new Integer[] {1, null}), "null-элемент");
        });

        // ---------- Задание 6 ----------
        t.test("Задание 6: сортировка массива (исходный массив не меняется)", () -> {
            Integer[] source = {5, 1, 4, 2, 3};
            Integer[] sorted = GenericAlgorithms.sort(source);
            assertArrayEquals(new Integer[] {1, 2, 3, 4, 5}, sorted, "сортировка Integer");
            assertArrayEquals(new Integer[] {5, 1, 4, 2, 3}, source, "исходный массив не изменился");
            assertTrue(source != sorted, "возвращён новый массив");
        });
        t.test("Задание 6: сортировка разных типов и граничных случаев", () -> {
            assertArrayEquals(new String[] {"apple", "banana", "cherry", "date"},
                    GenericAlgorithms.sort(new String[] {"banana", "apple", "cherry", "date"}), "строки");
            assertArrayEquals(new Double[] {-1.0, 0.0, 2.5, 3.75},
                    GenericAlgorithms.sort(new Double[] {2.5, -1.0, 0.0, 3.75}), "дробные числа");
            assertArrayEquals(new Integer[] {}, GenericAlgorithms.sort(new Integer[] {}), "пустой массив");
            assertArrayEquals(new Integer[] {42}, GenericAlgorithms.sort(new Integer[] {42}), "один элемент");
            assertArrayEquals(new Integer[] {1, 2, 3}, GenericAlgorithms.sort(new Integer[] {1, 2, 3}), "уже отсортирован");
            assertArrayEquals(new Integer[] {1, 2, 3}, GenericAlgorithms.sort(new Integer[] {3, 2, 1}), "обратный порядок");
            assertArrayEquals(new Integer[] {1, 1, 2, 2, 2, 3},
                    GenericAlgorithms.sort(new Integer[] {2, 1, 2, 3, 2, 1}), "повторяющиеся элементы");
            assertArrayEquals(new Integer[] {-9, -5, -2}, GenericAlgorithms.sort(new Integer[] {-2, -9, -5}), "отрицательные");
            LocalDate[] dates = {LocalDate.of(2024, 1, 1), LocalDate.of(2020, 5, 5), LocalDate.of(2022, 3, 3)};
            assertArrayEquals(new LocalDate[] {LocalDate.of(2020, 5, 5), LocalDate.of(2022, 3, 3), LocalDate.of(2024, 1, 1)},
                    GenericAlgorithms.sort(dates), "даты");
        });
        t.test("Задание 6: сортировка большого случайного массива совпадает с Arrays.sort", () -> {
            Random random = new Random(42);
            Integer[] source = new Integer[1000];
            for (int i = 0; i < source.length; i++) {
                source[i] = random.nextInt(201) - 100;
            }
            Integer[] copy = Arrays.copyOf(source, source.length);
            Integer[] expected = Arrays.copyOf(source, source.length);
            Arrays.sort(expected);
            Integer[] actual = GenericAlgorithms.sort(source);
            assertArrayEquals(expected, actual, "результат сортировки");
            assertArrayEquals(copy, source, "исходный массив не изменился");
        });
        t.test("Задание 6: сортировка — некорректные аргументы", () -> {
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.sort(null), "null-массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.sort(new Integer[] {1, null, 2}), "null-элемент");
        });

        // ---------- Задание 7 ----------
        t.test("Задание 7: двоичный поиск — найденные элементы", () -> {
            Integer[] array = {1, 3, 5, 7, 9, 11};
            assertEquals(3, GenericAlgorithms.binarySearch(array, 7), "7 -> индекс 3");
            assertEquals(0, GenericAlgorithms.binarySearch(array, 1), "1 -> индекс 0");
            assertEquals(5, GenericAlgorithms.binarySearch(array, 11), "11 -> индекс 5");
            assertEquals(2, GenericAlgorithms.binarySearch(array, 5), "5 -> индекс 2");
            assertEquals(1, GenericAlgorithms.binarySearch(array, 3), "3 -> индекс 1");
            assertEquals(4, GenericAlgorithms.binarySearch(array, 9), "9 -> индекс 4");
        });
        t.test("Задание 7: двоичный поиск — отсутствующие элементы и границы", () -> {
            Integer[] array = {1, 3, 5, 7, 9, 11};
            assertEquals(-1, GenericAlgorithms.binarySearch(array, 4), "4 отсутствует");
            assertEquals(-1, GenericAlgorithms.binarySearch(array, 0), "меньше минимального");
            assertEquals(-1, GenericAlgorithms.binarySearch(array, 12), "больше максимального");
            assertEquals(-1, GenericAlgorithms.binarySearch(array, -100), "отрицательное число");
            assertEquals(-1, GenericAlgorithms.binarySearch(new Integer[] {}, 1), "пустой массив");
            assertEquals(0, GenericAlgorithms.binarySearch(new Integer[] {42}, 42), "единственный элемент найден");
            assertEquals(-1, GenericAlgorithms.binarySearch(new Integer[] {42}, 41), "единственный элемент не найден");
            assertEquals(0, GenericAlgorithms.binarySearch(new Integer[] {42}, 43) + 1, "43 больше 42 -> -1");
        });
        t.test("Задание 7: двоичный поиск — строки и дубликаты", () -> {
            String[] words = {"apple", "banana", "cherry", "date"};
            assertEquals(2, GenericAlgorithms.binarySearch(words, "cherry"), "cherry -> индекс 2");
            assertEquals(0, GenericAlgorithms.binarySearch(words, "apple"), "apple -> индекс 0");
            assertEquals(3, GenericAlgorithms.binarySearch(words, "date"), "date -> индекс 3");
            assertEquals(-1, GenericAlgorithms.binarySearch(words, "fig"), "fig отсутствует");
            assertEquals(-1, GenericAlgorithms.binarySearch(words, "aardvark"), "меньше минимального");

            Integer[] duplicates = {1, 2, 2, 2, 3};
            int index = GenericAlgorithms.binarySearch(duplicates, 2);
            assertTrue(index >= 1 && index <= 3, "индекс одного из дубликатов 2 попадает в [1; 3], получено: " + index);
            assertEquals(2, duplicates[index].intValue(), "по найденному индексу действительно лежит 2");
            assertEquals(-1, GenericAlgorithms.binarySearch(duplicates, 4), "4 отсутствует");
        });
        t.test("Задание 7: двоичный поиск — большой массив и связка с сортировкой", () -> {
            Integer[] ascending = new Integer[999];
            for (int i = 0; i < ascending.length; i++) {
                ascending[i] = i * 2; // 0, 2, 4, ..., 1996
            }
            for (int i = 0; i < ascending.length; i++) {
                assertEquals(i, GenericAlgorithms.binarySearch(ascending, i * 2), "поиск чётного " + (i * 2));
                assertEquals(-1, GenericAlgorithms.binarySearch(ascending, i * 2 + 1), "поиск нечётного " + (i * 2 + 1));
            }
            Integer[] shuffled = {7, 1, 9, 3, 5, 11};
            Integer[] sorted = GenericAlgorithms.sort(shuffled);
            assertArrayEquals(new Integer[] {1, 3, 5, 7, 9, 11}, sorted, "сортировка перед поиском");
            int[] keys = {7, 1, 11, 4, 12};
            int[] expectedIndexes = {3, 0, 5, -1, -1};
            for (int i = 0; i < keys.length; i++) {
                assertEquals(expectedIndexes[i], GenericAlgorithms.binarySearch(sorted, keys[i]), "ключ " + keys[i]);
            }
        });
        t.test("Задание 7: двоичный поиск — некорректные аргументы", () -> {
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.binarySearch(null, 1), "null-массив");
            assertThrows(NullPointerException.class, () -> GenericAlgorithms.binarySearch(new Integer[] {1, 2}, null), "null-ключ");
        });

        // ---------- Демонстрации (дымовой тест) ----------
        t.test("Демонстрации заданий 1–7 выполняются без ошибок", () -> {
            assertContains("maxOfThree(3, 7, 5)                     = 7",
                    ConsoleTestUtil.run("", Task1MaxOfThreeDemo::run), "демо задания 1");
            assertContains("minOfFive(9, 4, 7, 1, 6)                             = 1",
                    ConsoleTestUtil.run("", Task2MinOfFiveDemo::run), "демо задания 2");
            assertContains("average([4, 7, 9, 10]) = 7.5",
                    ConsoleTestUtil.run("", Task3AverageDemo::run), "демо задания 3");
            assertContains("maxInArray([3, 9, 1, 7, 5]) = 9",
                    ConsoleTestUtil.run("", Task4MaxInArrayDemo::run), "демо задания 4");
            assertContains("minInArray([3, 9, 1, 7, 5]) = 1",
                    ConsoleTestUtil.run("", Task5MinInArrayDemo::run), "демо задания 5");
            assertContains("Отсортированный:  [1, 2, 3, 4, 5]",
                    ConsoleTestUtil.run("", Task6SortDemo::run), "демо задания 6");
            assertContains("binarySearch(массив, 7) = 3 (элемент найден)",
                    ConsoleTestUtil.run("", Task7BinarySearchDemo::run), "демо задания 7");
        });
    }
}
