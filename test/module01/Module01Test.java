package module01;

import static testutil.Assert.assertArrayEquals;
import static testutil.Assert.assertContains;
import static testutil.Assert.assertEquals;
import static testutil.Assert.assertFalse;
import static testutil.Assert.assertThrows;
import static testutil.Assert.assertTrue;

import java.math.BigInteger;
import testutil.ConsoleTestUtil;
import testutil.MiniTest;

/** Тесты к заданиям модуля 01 (переменные, условия, циклы, массивы, методы). */
public final class Module01Test {

    private Module01Test() {
    }

    public static void run(MiniTest t) {
        t.suite("Модуль 01. Переменные, условия, циклы, массивы, методы");

        // ---------- Задание 1 ----------
        t.test("Задание 1: надпись выводится на трёх строках", () -> {
            String out = ConsoleTestUtil.run("", Task01FallSevenTimes::run);
            assertEquals("Fall seven times\nand\nstand up eight\n", out, "вывод задания 1");
        });

        // ---------- Задание 2 ----------
        t.test("Задание 2: сумма, разность и произведение (методы)", () -> {
            assertEquals(5.0, Task02Arithmetic.sum(2, 3), 0.0, "2 + 3");
            assertEquals(-1.0, Task02Arithmetic.difference(2, 3), 0.0, "2 - 3");
            assertEquals(6.0, Task02Arithmetic.product(2, 3), 0.0, "2 * 3");
            assertEquals(0.3, Task02Arithmetic.sum(0.1, 0.2), 1e-9, "0.1 + 0.2");
        });
        t.test("Задание 2: диалог с пользователем (запятая как разделитель)", () -> {
            String out = ConsoleTestUtil.run("2,5\n4\n", Task02Arithmetic::run);
            assertContains("Сумма: 6.5", out, "сумма");
            assertContains("Разность: -1.5", out, "разность");
            assertContains("Произведение: 10", out, "произведение");
        });
        t.test("Задание 2: неверный ввод приводит к повторному запросу", () -> {
            String out = ConsoleTestUtil.run("abc\n2\n3\n", Task02Arithmetic::run);
            assertContains("не является числом", out, "сообщение об ошибке");
            assertContains("Сумма: 5", out, "сумма после исправления ввода");
        });

        // ---------- Задание 3 ----------
        t.test("Задание 3: переворот четырёхзначного числа", () -> {
            assertEquals(2154, Task03ReverseNumber.reverse(4512), "4512 -> 2154");
            assertEquals(4321, Task03ReverseNumber.reverse(1234), "1234 -> 4321");
            assertEquals(1, Task03ReverseNumber.reverse(1000), "1000 -> 1");
            assertEquals(54, Task03ReverseNumber.reverse(4500), "4500 -> 54");
            assertEquals(9999, Task03ReverseNumber.reverse(9999), "9999 -> 9999");
        });
        t.test("Задание 3: не четырёхзначное число отвергается", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task03ReverseNumber.reverse(999), "999");
            assertThrows(IllegalArgumentException.class, () -> Task03ReverseNumber.reverse(10000), "10000");
            assertThrows(IllegalArgumentException.class, () -> Task03ReverseNumber.reverse(-1234), "-1234");
            String out = ConsoleTestUtil.run("123\n", Task03ReverseNumber::run);
            assertContains("Ошибка", out, "сообщение об ошибке для 123");
            String ok = ConsoleTestUtil.run("4512\n", Task03ReverseNumber::run);
            assertContains("Результат: 2154", ok, "результат для 4512");
        });

        // ---------- Задание 4 ----------
        t.test("Задание 4: границы диапазонов приветствий", () -> {
            assertEquals("Good Night", Task04Greeting.greetingFor(0), "0 часов");
            assertEquals("Good Night", Task04Greeting.greetingFor(5), "5 часов");
            assertEquals("Good Morning", Task04Greeting.greetingFor(6), "6 часов — уже утро");
            assertEquals("Good Morning", Task04Greeting.greetingFor(12), "12 часов");
            assertEquals("Good Day", Task04Greeting.greetingFor(13), "13 часов — уже день");
            assertEquals("Good Day", Task04Greeting.greetingFor(16), "16 часов");
            assertEquals("Good Evening", Task04Greeting.greetingFor(17), "17 часов — уже вечер");
            assertEquals("Good Evening", Task04Greeting.greetingFor(23), "23 часа");
        });
        t.test("Задание 4: некорректное количество часов", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task04Greeting.greetingFor(-1), "-1");
            assertThrows(IllegalArgumentException.class, () -> Task04Greeting.greetingFor(24), "24");
            String out = ConsoleTestUtil.run("24\n", Task04Greeting::run);
            assertContains("Ошибка", out, "сообщение об ошибке для 24");
            String ok = ConsoleTestUtil.run("6\n", Task04Greeting::run);
            assertContains("Good Morning", ok, "приветствие для 6 часов");
        });

        // ---------- Задание 5 ----------
        t.test("Задание 5: счастливые и несчастливые числа", () -> {
            assertTrue(Task05LuckyNumber.isLucky(123321), "123321 — счастливое");
            assertFalse(Task05LuckyNumber.isLucky(378423), "378423 — несчастливое");
            assertTrue(Task05LuckyNumber.isLucky(100001), "100001 — счастливое");
            assertTrue(Task05LuckyNumber.isLucky(999999), "999999 — счастливое");
            assertFalse(Task05LuckyNumber.isLucky(100000), "100000 — несчастливое");
            assertFalse(Task05LuckyNumber.isLucky(123456), "123456 — несчастливое");
        });
        t.test("Задание 5: проверка шестизначности и сообщение об ошибке", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task05LuckyNumber.isLucky(12345), "12345");
            assertThrows(IllegalArgumentException.class, () -> Task05LuckyNumber.isLucky(1234567), "1234567");
            assertThrows(IllegalArgumentException.class, () -> Task05LuckyNumber.isLucky(0), "0");
            assertThrows(IllegalArgumentException.class, () -> Task05LuckyNumber.isLucky(-123456), "-123456");
            String out = ConsoleTestUtil.run("12345\n", Task05LuckyNumber::run);
            assertContains("Ошибка", out, "сообщение об ошибке для 12345");
            assertContains("счастливое", ConsoleTestUtil.run("123321\n", Task05LuckyNumber::run), "123321");
            String unhappy = ConsoleTestUtil.run("378423\n", Task05LuckyNumber::run);
            assertContains("несчастливое", unhappy, "378423");
        });

        // ---------- Задание 6 ----------
        t.test("Задание 6: правила Fizz Buzz", () -> {
            assertEquals("Fizz", Task06FizzBuzz.fizzBuzz(3), "3");
            assertEquals("Buzz", Task06FizzBuzz.fizzBuzz(5), "5");
            assertEquals("Fizz Buzz", Task06FizzBuzz.fizzBuzz(15), "15");
            assertEquals("Fizz Buzz", Task06FizzBuzz.fizzBuzz(30), "30");
            assertEquals("Buzz", Task06FizzBuzz.fizzBuzz(100), "100 (кратно 5, но не кратно 3)");
            assertEquals("7", Task06FizzBuzz.fizzBuzz(7), "7");
            assertEquals("1", Task06FizzBuzz.fizzBuzz(1), "1");
            assertEquals("Fizz", Task06FizzBuzz.fizzBuzz(99), "99");
        });
        t.test("Задание 6: число вне диапазона 1–100", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task06FizzBuzz.fizzBuzz(0), "0");
            assertThrows(IllegalArgumentException.class, () -> Task06FizzBuzz.fizzBuzz(101), "101");
            assertThrows(IllegalArgumentException.class, () -> Task06FizzBuzz.fizzBuzz(-3), "-3");
            String out = ConsoleTestUtil.run("101\n", Task06FizzBuzz::run);
            assertContains("Ошибка", out, "сообщение об ошибке для 101");
            assertContains("Fizz Buzz", ConsoleTestUtil.run("15\n", Task06FizzBuzz::run), "15");
        });

        // ---------- Задание 7 ----------
        t.test("Задание 7: факториал числа", () -> {
            assertEquals(BigInteger.ONE, Task07Factorial.factorial(0), "0!");
            assertEquals(BigInteger.ONE, Task07Factorial.factorial(1), "1!");
            assertEquals(BigInteger.valueOf(6), Task07Factorial.factorial(3), "3!");
            assertEquals(BigInteger.valueOf(120), Task07Factorial.factorial(5), "5!");
            assertEquals(BigInteger.valueOf(3628800), Task07Factorial.factorial(10), "10!");
            assertEquals(new BigInteger("2432902008176640000"), Task07Factorial.factorial(20), "20!");
            assertEquals(new BigInteger("15511210043330985984000000"), Task07Factorial.factorial(25), "25!");
        });
        t.test("Задание 7: отрицательное число и диалог", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task07Factorial.factorial(-1), "-1");
            String out = ConsoleTestUtil.run("3\n", Task07Factorial::run);
            assertContains("3! = 6", out, "3!");
            String bad = ConsoleTestUtil.run("-1\n", Task07Factorial::run);
            assertContains("Ошибка", bad, "отрицательное число");
        });

        // ---------- Задание 8 ----------
        t.test("Задание 8: проверка простоты числа", () -> {
            assertFalse(Task08Primes.isPrime(-7), "-7");
            assertFalse(Task08Primes.isPrime(0), "0");
            assertFalse(Task08Primes.isPrime(1), "1");
            assertTrue(Task08Primes.isPrime(2), "2");
            assertTrue(Task08Primes.isPrime(3), "3");
            assertFalse(Task08Primes.isPrime(4), "4");
            assertTrue(Task08Primes.isPrime(5), "5");
            assertFalse(Task08Primes.isPrime(9), "9");
            assertFalse(Task08Primes.isPrime(25), "25");
            assertTrue(Task08Primes.isPrime(97), "97");
            assertTrue(Task08Primes.isPrime(7919), "7919");
            assertFalse(Task08Primes.isPrime(7917), "7917 = 3 * 2639");
            assertTrue(Task08Primes.isPrime(1_000_000_007), "1 000 000 007");
            assertTrue(Task08Primes.isPrime(Integer.MAX_VALUE), "2 147 483 647 — простое число Мерсенна");
            assertFalse(Task08Primes.isPrime(Integer.MAX_VALUE - 2), "2 147 483 645 делится на 5");
        });
        t.test("Задание 8: простые числа в диапазоне", () -> {
            assertArrayEquals(new int[] {2, 3, 5, 7}, Task08Primes.primesInRange(1, 10), "[1; 10]");
            assertArrayEquals(new int[] {11, 13, 17, 19}, Task08Primes.primesInRange(10, 20), "[10; 20]");
            assertArrayEquals(new int[] {2, 3, 5, 7}, Task08Primes.primesInRange(-10, 10), "[-10; 10]");
            assertArrayEquals(new int[] {}, Task08Primes.primesInRange(14, 16), "[14; 16]");
            assertArrayEquals(new int[] {}, Task08Primes.primesInRange(0, 1), "[0; 1]");
            assertArrayEquals(new int[] {2}, Task08Primes.primesInRange(2, 2), "[2; 2]");
            assertArrayEquals(new int[] {11, 13, 17, 19}, Task08Primes.primesInRange(20, 10), "границы переставлены");
            assertArrayEquals(new int[] {2, 3, 5, 7, 11, 13, 17, 19, 23, 29},
                    Task08Primes.primesInRange(1, 30), "[1; 30]");
        });
        t.test("Задание 8: диалог с пользователем", () -> {
            String out = ConsoleTestUtil.run("10\n20\n", Task08Primes::run);
            assertContains("[11, 13, 17, 19]", out, "диапазон 10–20");
            String empty = ConsoleTestUtil.run("14\n16\n", Task08Primes::run);
            assertContains("нет простых чисел", empty, "диапазон 14–16");
            String reversed = ConsoleTestUtil.run("20\n10\n", Task08Primes::run);
            assertContains("[11, 13, 17, 19]", reversed, "диапазон 20–10");
        });

        // ---------- Задание 9 ----------
        t.test("Задание 9: сумма и среднее арифметическое", () -> {
            assertEquals(15L, Task09ArrayStats.sum(new int[] {1, 2, 3, 4, 5}), "сумма 1..5");
            assertEquals(3.0, Task09ArrayStats.average(new int[] {1, 2, 3, 4, 5}), 1e-9, "среднее 1..5");
            assertEquals(0L, Task09ArrayStats.sum(new int[] {-5, 5}), "сумма -5 и 5");
            assertEquals(0.0, Task09ArrayStats.average(new int[] {-5, 5}), 1e-9, "среднее -5 и 5");
            assertEquals(4294967294L, Task09ArrayStats.sum(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}),
                    "сумма без переполнения int");
            assertEquals(2147483647.0, Task09ArrayStats.average(new int[] {Integer.MAX_VALUE, Integer.MAX_VALUE}),
                    1e-9, "среднее двух MAX_VALUE");
            assertEquals(-2.0, Task09ArrayStats.average(new int[] {-3, -2, -1}), 1e-9, "среднее отрицательных");
        });
        t.test("Задание 9: пустой массив и null", () -> {
            assertThrows(IllegalArgumentException.class, () -> Task09ArrayStats.sum(new int[0]), "sum([])");
            assertThrows(IllegalArgumentException.class, () -> Task09ArrayStats.average(new int[0]), "average([])");
            assertThrows(NullPointerException.class, () -> Task09ArrayStats.sum(null), "sum(null)");
            assertThrows(NullPointerException.class, () -> Task09ArrayStats.average(null), "average(null)");
        });
        t.test("Задание 9: диалог с пользователем", () -> {
            String out = ConsoleTestUtil.run("5\n1\n2\n3\n4\n5\n", Task09ArrayStats::run);
            assertContains("Элементы массива: [1, 2, 3, 4, 5]", out, "вывод элементов");
            assertContains("Сумма элементов: 15", out, "сумма");
            assertContains("Среднее арифметическое: 3\n", out, "среднее");
            String repeating = ConsoleTestUtil.run("3\n1\n2\n4\n", Task09ArrayStats::run);
            assertContains("Среднее арифметическое: 2.3333", repeating, "округление среднего");
            String withErrors = ConsoleTestUtil.run("0\nabc\n3\n1\n2\n3\n", Task09ArrayStats::run);
            assertContains("не меньше 1", withErrors, "проверка количества элементов");
            assertContains("не является целым числом", withErrors, "проверка типа элемента");
            assertContains("Сумма элементов: 6", withErrors, "итоговая сумма");
        });

        // ---------- Задание 10 ----------
        t.test("Задание 10: подсчёт вхождений", () -> {
            assertEquals(3, Task10CountOccurrences.countOccurrences(new int[] {1, 2, 3, 2, 4, 2}, 2), "число 2");
            assertEquals(0, Task10CountOccurrences.countOccurrences(new int[] {1, 2, 3}, 9), "числа 9 нет");
            assertEquals(0, Task10CountOccurrences.countOccurrences(new int[0], 1), "пустой массив");
            assertEquals(4, Task10CountOccurrences.countOccurrences(new int[] {-1, -1, 0, -1, -1}, -1), "-1");
            assertThrows(NullPointerException.class, () -> Task10CountOccurrences.countOccurrences(null, 1), "null");
        });
        t.test("Задание 10: диалог с пользователем", () -> {
            String out = ConsoleTestUtil.run("6\n1\n2\n3\n2\n4\n2\n2\n", Task10CountOccurrences::run);
            assertContains("Массив: [1, 2, 3, 2, 4, 2]", out, "массив");
            assertContains("Число 2 встречается в массиве 3 раз(а).", out, "результат");
        });

        // ---------- Задание 11 ----------
        t.test("Задание 11: сумма чисел в диапазоне", () -> {
            assertEquals(55L, Task11RangeSum.rangeSum(1, 10), "[1; 10]");
            assertEquals(5L, Task11RangeSum.rangeSum(5, 5), "[5; 5]");
            assertEquals(55L, Task11RangeSum.rangeSum(10, 1), "[10; 1] — границы меняются местами");
            assertEquals(0L, Task11RangeSum.rangeSum(-3, 3), "[-3; 3]");
            assertEquals(-15L, Task11RangeSum.rangeSum(-5, -1), "[-5; -1]");
            assertEquals(0L, Task11RangeSum.rangeSum(0, 0), "[0; 0]");
            assertEquals(5050L, Task11RangeSum.rangeSum(1, 100), "[1; 100]");
            // Все числа от MIN_VALUE до MAX_VALUE взаимно уничтожаются попарно (-k и +k),
            // остаются только MIN_VALUE и 0, поэтому сумма равна MIN_VALUE.
            assertEquals(-2147483648L, Task11RangeSum.rangeSum(Integer.MIN_VALUE, Integer.MAX_VALUE), "весь диапазон int");
            assertEquals(-2147483648L, Task11RangeSum.rangeSum(Integer.MIN_VALUE, Integer.MIN_VALUE), "MIN_VALUE");
            assertEquals(2147483647L, Task11RangeSum.rangeSum(Integer.MAX_VALUE, Integer.MAX_VALUE), "MAX_VALUE");
            assertEquals(2305843008139952128L, Task11RangeSum.rangeSum(1, Integer.MAX_VALUE), "[1; MAX_VALUE]");
        });
        t.test("Задание 11: диалог с пользователем", () -> {
            String out = ConsoleTestUtil.run("1\n100\n", Task11RangeSum::run);
            assertContains("(включительно): 5050", out, "сумма 1..100");
        });

        // ---------- Задание 12 ----------
        t.test("Задание 12: факториалы элементов массива", () -> {
            int[] source = {0, 1, 3, 5};
            BigInteger[] expected = {
                    BigInteger.ONE, BigInteger.ONE, BigInteger.valueOf(6), BigInteger.valueOf(120)
            };
            assertArrayEquals(expected, Task12ArrayFactorials.factorials(source), "факториалы [0, 1, 3, 5]");
            assertArrayEquals(new int[] {0, 1, 3, 5}, source, "исходный массив не изменился");
            assertArrayEquals(new BigInteger[] {}, Task12ArrayFactorials.factorials(new int[0]), "пустой массив");
            assertArrayEquals(new BigInteger[] {new BigInteger("2432902008176640000")},
                    Task12ArrayFactorials.factorials(new int[] {20}), "20!");
        });
        t.test("Задание 12: отрицательный элемент и null", () -> {
            assertThrows(IllegalArgumentException.class,
                    () -> Task12ArrayFactorials.factorials(new int[] {1, -2, 3}), "отрицательный элемент");
            assertThrows(IllegalArgumentException.class,
                    () -> Task12ArrayFactorials.factorials(new int[] {-1}), "единственный отрицательный элемент");
            assertThrows(NullPointerException.class, () -> Task12ArrayFactorials.factorials(null), "null");
        });
        t.test("Задание 12: диалог с пользователем", () -> {
            String out = ConsoleTestUtil.run("4\n0\n1\n3\n5\n", Task12ArrayFactorials::run);
            assertContains("Исходный массив: [0, 1, 3, 5]", out, "исходный массив");
            assertContains("Факториалы элементов: [1, 1, 6, 120]", out, "результат");
            String bad = ConsoleTestUtil.run("2\n-1\n5\n", Task12ArrayFactorials::run);
            assertContains("Ошибка:", bad, "сообщение об ошибке для отрицательного элемента");
        });
    }
}
