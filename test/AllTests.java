import static testutil.Assert.assertContains;
import static testutil.Assert.assertEquals;

import module01.Module01Test;
import module02.part1.Module02Part1Test;
import module02.part3.Module02Part3Test;
import testutil.ConsoleTestUtil;
import testutil.MiniTest;

/**
 * Запуск всех модульных тестов: {@code java AllTests}.
 * Код возврата 0 — все тесты прошли, 1 — есть проваленные тесты.
 */
public final class AllTests {

    private AllTests() {
    }

    public static void main(String[] args) {
        MiniTest t = new MiniTest();

        Module01Test.run(t);
        Module02Part1Test.run(t);
        Module02Part3Test.run(t);
        runMenuTests(t);

        System.out.println();
        System.out.println("============================================================");
        System.out.println("ИТОГО: пройдено " + t.getPassed() + ", провалено " + t.getFailed());
        if (t.getFailed() > 0) {
            System.out.println("Проваленные тесты:");
            for (String failure : t.getFailures()) {
                System.out.println("  - " + failure);
            }
            System.exit(1);
        }
        System.out.println("Все тесты успешно пройдены.");
    }

    private static void runMenuTests(MiniTest t) {
        t.suite("Главное меню (Main)");

        t.test("Меню: вывод списка заданий и выход по 0", () -> {
            String out = ConsoleTestUtil.run("0\n", Main::run);
            assertContains("Модуль 01. Переменные, условия, циклы, массивы, методы", out, "заголовок модуля 01");
            assertContains("Модуль 02. ООП. Часть 1", out, "заголовок модуля 02 (часть 1)");
            assertContains("Модуль 02. ООП. Часть 3. Шаблонные методы", out, "заголовок модуля 02 (часть 3)");
            assertContains(" 23. Двоичный поиск в массиве", out, "пункт 23");
            assertContains("До свидания!", out, "прощание");
        });
        t.test("Меню: запуск задания 1", () -> {
            String out = ConsoleTestUtil.run("1\n0\n", Main::run);
            assertContains("Fall seven times\nand\nstand up eight", out, "вывод задания 1");
            assertContains("До свидания!", out, "возврат в меню и выход");
        });
        t.test("Меню: запуск задания 23 (без ввода данных)", () -> {
            String out = ConsoleTestUtil.run("23\n0\n", Main::run);
            assertContains("Двоичный поиск в массиве", out, "заголовок задания 23");
            assertContains("binarySearch(массив, 7) = 3 (элемент найден)", out, "результат поиска");
        });
        t.test("Меню: неверный номер задания", () -> {
            String out = ConsoleTestUtil.run("99\nabc\n0\n", Main::run);
            assertContains("нет задания с номером 99", out, "сообщение о неверном номере");
            assertContains("не является целым числом", out, "сообщение о нецелом вводе");
            assertContains("До свидания!", out, "выход после исправления");
        });
        t.test("Меню: завершение ввода без выбора 0", () -> {
            String out = ConsoleTestUtil.run("", Main::run);
            assertContains("Ввод завершён. До свидания!", out, "корректное завершение при EOF");
        });
        t.test("Меню: в списке ровно 23 задания", () -> {
            // Проверяем, что все номера от 1 до 23 присутствуют в меню.
            String out = ConsoleTestUtil.run("0\n", Main::run);
            for (int i = 1; i <= 23; i++) {
                String marker = (i < 10 ? "  " : " ") + i + ". ";
                assertContains(marker, out, "пункт меню " + i);
            }
        });
        t.test("Числовой формат: округление и удаление незначащих нулей", () -> {
            assertEquals("3", common.Numbers.format(3.0, 4), "3.0");
            assertEquals("2.3333", common.Numbers.format(7.0 / 3.0, 4), "7/3");
            assertEquals("0.3", common.Numbers.format(0.1 + 0.2, 6), "0.1 + 0.2");
            assertEquals("0", common.Numbers.format(-0.0, 4), "-0.0");
            assertEquals("0", common.Numbers.format(0.00001, 4), "очень малое число");
            assertEquals("-1.5", common.Numbers.format(-1.5, 4), "-1.5");
            assertEquals("10", common.Numbers.format(10.0000001, 4), "10.0000001");
            assertEquals("100000000000000000000", common.Numbers.format(1e20, 4), "1e20");
        });
    }
}
