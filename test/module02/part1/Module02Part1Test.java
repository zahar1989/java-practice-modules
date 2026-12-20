package module02.part1;

import static testutil.Assert.assertContains;
import static testutil.Assert.assertEquals;
import static testutil.Assert.assertFalse;
import static testutil.Assert.assertNotSame;
import static testutil.Assert.assertThrows;
import static testutil.Assert.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import testutil.ConsoleTestUtil;
import testutil.MiniTest;

/** Тесты к заданиям модуля 02, часть 1 (ООП: классы «Человек», «Город», «Страна», «Дробь»). */
public final class Module02Part1Test {

    private Module02Part1Test() {
    }

    public static void run(MiniTest t) {
        t.suite("Модуль 02. ООП. Часть 1");
        testPerson(t);
        testCity(t);
        testCountry(t);
        testFraction(t);
    }

    // ==================== Задание 1. Человек ====================

    private static void testPerson(MiniTest t) {
        t.test("Человек: конструктор, геттеры и сеттеры", () -> {
            LocalDate birth = LocalDate.of(1990, 5, 15);
            Person person = new Person("Иванов Иван Иванович", birth, "+7 900 123-45-67",
                    "Москва", "Россия", "ул. Ленина, д. 1, кв. 2");
            assertEquals("Иванов Иван Иванович", person.getFullName(), "ФИО");
            assertEquals(birth, person.getBirthDate(), "дата рождения");
            assertEquals("+7 900 123-45-67", person.getPhone(), "телефон");
            assertEquals("Москва", person.getCity(), "город");
            assertEquals("Россия", person.getCountry(), "страна");
            assertEquals("ул. Ленина, д. 1, кв. 2", person.getHomeAddress(), "адрес");

            person.setCity("  Казань  ");
            person.setPhone("+7 843 000-00-00");
            person.setCountry("Россия");
            person.setHomeAddress("ул. Баумана, д. 5");
            person.setFullName("Петров Пётр Петрович");
            person.setBirthDate(LocalDate.of(1985, 12, 31));
            assertEquals("Казань", person.getCity(), "город после сеттера (пробелы обрезаны)");
            assertEquals("+7 843 000-00-00", person.getPhone(), "телефон после сеттера");
            assertEquals("Петров Пётр Петрович", person.getFullName(), "ФИО после сеттера");
            assertEquals(LocalDate.of(1985, 12, 31), person.getBirthDate(), "дата после сеттера");
        });
        t.test("Человек: валидация полей", () -> {
            LocalDate birth = LocalDate.of(1990, 5, 15);
            assertThrows(IllegalArgumentException.class,
                    () -> new Person("   ", birth, "123", "Москва", "Россия", "адрес"), "пустое ФИО");
            assertThrows(IllegalArgumentException.class,
                    () -> new Person(null, birth, "123", "Москва", "Россия", "адрес"), "null-ФИО");
            assertThrows(NullPointerException.class,
                    () -> new Person("Иванов", null, "123", "Москва", "Россия", "адрес"), "null-дата");
            assertThrows(IllegalArgumentException.class,
                    () -> new Person("Иванов", LocalDate.now().plusDays(1), "123", "Москва", "Россия", "адрес"),
                    "дата рождения в будущем");
            Person person = new Person();
            assertThrows(IllegalArgumentException.class, () -> person.setCity(""), "пустой город");
            assertThrows(IllegalArgumentException.class, () -> person.setPhone(null), "null-телефон");
            assertThrows(IllegalArgumentException.class, () -> person.setCountry("  "), "пустая страна");
            assertThrows(IllegalArgumentException.class, () -> person.setHomeAddress(null), "null-адрес");
        });
        t.test("Человек: equals, hashCode, toString", () -> {
            LocalDate birth = LocalDate.of(1990, 5, 15);
            Person first = new Person("Иванов Иван", birth, "123", "Москва", "Россия", "адрес");
            Person second = new Person("Иванов Иван", birth, "123", "Москва", "Россия", "адрес");
            Person third = new Person("Иванов Иван", birth, "123", "Казань", "Россия", "адрес");
            assertEquals(first, second, "равные объекты");
            assertEquals(first.hashCode(), second.hashCode(), "hashCode равных объектов");
            assertFalse(first.equals(third), "разные города — не равны");
            assertFalse(first.equals(null), "не равен null");
            assertFalse(first.equals("строка"), "не равен объекту другого класса");
            assertContains("Иванов Иван", first.toString(), "toString содержит ФИО");
        });
        t.test("Человек: ввод с клавиатуры и вывод", () -> {
            String input = "Иванов Иван Иванович\n15.05.1990\n+7 900 123-45-67\nМосква\nРоссия\nул. Ленина, д. 1\n";
            String out = ConsoleTestUtil.run(input, Task1PersonDemo::run);
            assertContains("Введённые данные:", out, "заголовок вывода");
            assertContains("Иванов Иван Иванович", out, "ФИО в выводе");
            assertContains("15.05.1990", out, "дата в выводе");
            assertContains("+7 900 123-45-67", out, "телефон в выводе");
            assertContains("Москва", out, "город в выводе");
            assertContains("getCity()     = Москва", out, "обращение через геттер");
        });
        t.test("Человек: повторный ввод при ошибках даты", () -> {
            String input = "Иванов Иван\n"
                    + "не дата\n"          // ошибка формата
                    + "31.02.1990\n"       // такой даты не существует
                    + "01.01.2999\n"       // дата в будущем
                    + "\n"                 // пустая строка — снова ошибка формата даты
                    + "15.05.1990\n"
                    + "\n"                 // пустой телефон — ошибка непустой строки
                    + "123\nМосква\nРоссия\nадрес\n";
            String out = ConsoleTestUtil.run(input, Task1PersonDemo::run);
            assertContains("введите корректную дату", out, "ошибка формата даты");
            assertContains("не может быть в будущем", out, "ошибка даты в будущем");
            assertContains("строка не может быть пустой", out, "ошибка пустой строки");
            assertContains("Дата рождения:  15.05.1990", out, "итоговая дата");
        });
    }

    // ==================== Задание 2. Город ====================

    private static void testCity(MiniTest t) {
        t.test("Город: конструктор, геттеры и сеттеры", () -> {
            City city = new City("Казань", "Республика Татарстан", "Россия", 1_257_341L, "420000", "+7 843");
            assertEquals("Казань", city.getName(), "название");
            assertEquals("Республика Татарстан", city.getRegion(), "регион");
            assertEquals("Россия", city.getCountry(), "страна");
            assertEquals(1_257_341L, city.getPopulation(), "население");
            assertEquals("420000", city.getPostalCode(), "индекс");
            assertEquals("+7 843", city.getPhoneCode(), "телефонный код");

            city.setName("Москва");
            city.setRegion("Москва");
            city.setCountry("Россия");
            city.setPopulation(13_000_000L);
            city.setPostalCode("101000");
            city.setPhoneCode("+495");
            assertEquals("Москва", city.getName(), "новое название");
            assertEquals(13_000_000L, city.getPopulation(), "новое население");
            assertEquals("101000", city.getPostalCode(), "новый индекс (ведущий ноль сохранён)");
            assertEquals("+495", city.getPhoneCode(), "новый код");
        });
        t.test("Город: валидация полей", () -> {
            assertThrows(IllegalArgumentException.class,
                    () -> new City("Казань", "РТ", "Россия", -1, "420000", "+7 843"), "отрицательное население");
            assertThrows(IllegalArgumentException.class,
                    () -> new City("", "РТ", "Россия", 10, "420000", "+7 843"), "пустое название");
            assertThrows(IllegalArgumentException.class,
                    () -> new City("Казань", null, "Россия", 10, "420000", "+7 843"), "null-регион");
            City city = new City();
            assertThrows(IllegalArgumentException.class, () -> city.setPostalCode("  "), "пустой индекс");
            assertThrows(IllegalArgumentException.class, () -> city.setPhoneCode(null), "null-код");
            assertThrows(IllegalArgumentException.class, () -> city.setPopulation(-5), "отрицательное население");
        });
        t.test("Город: equals, hashCode, toString", () -> {
            City first = new City("Казань", "РТ", "Россия", 100, "420000", "+7 843");
            City second = new City("Казань", "РТ", "Россия", 100, "420000", "+7 843");
            City third = new City("Казань", "РТ", "Россия", 101, "420000", "+7 843");
            assertEquals(first, second, "равные города");
            assertEquals(first.hashCode(), second.hashCode(), "hashCode равных городов");
            assertFalse(first.equals(third), "разное население — не равны");
            assertContains("Казань", first.toString(), "toString содержит название");
        });
        t.test("Город: ввод с клавиатуры и вывод", () -> {
            String input = "Казань\nТатарстан\nРоссия\n-5\n1200000\n420000\n+7 843\n";
            String out = ConsoleTestUtil.run(input, Task2CityDemo::run);
            assertContains("не может быть отрицательным", out, "ошибка отрицательного населения");
            assertContains("Жителей:           1200000", out, "население в выводе");
            assertContains("Почтовый индекс:   420000", out, "индекс в выводе");
            assertContains("getPhoneCode()  = +7 843", out, "обращение через геттер");
        });
    }

    // ==================== Задание 3. Страна ====================

    private static void testCountry(MiniTest t) {
        t.test("Страна: конструктор, геттеры и сеттеры", () -> {
            Country country = new Country("Россия", "Евразия", 146_000_000L, "+7", "Москва",
                    Arrays.asList("Москва", "Санкт-Петербург", "Казань"));
            assertEquals("Россия", country.getName(), "название");
            assertEquals("Евразия", country.getContinent(), "континент");
            assertEquals(146_000_000L, country.getPopulation(), "население");
            assertEquals("+7", country.getPhoneCode(), "телефонный код");
            assertEquals("Москва", country.getCapital(), "столица");
            assertEquals(Arrays.asList("Москва", "Санкт-Петербург", "Казань"), country.getCities(), "города");
            assertEquals(3, country.getCityCount(), "количество городов");

            country.addCity("  Самара ");
            assertEquals(4, country.getCityCount(), "город добавлен");
            assertEquals("Самара", country.getCities().get(3), "название добавленного города");
            country.setCapital("Санкт-Петербург");
            country.setPopulation(150_000_000L);
            assertEquals("Санкт-Петербург", country.getCapital(), "новая столица");
            assertEquals(150_000_000L, country.getPopulation(), "новое население");
        });
        t.test("Страна: список городов защищён от внешних изменений", () -> {
            List<String> source = new ArrayList<String>(Arrays.asList("Москва", "Казань"));
            Country country = new Country("Россия", "Евразия", 146_000_000L, "+7", "Москва", source);
            source.add("Самара");
            assertEquals(2, country.getCityCount(), "изменение исходного списка не влияет на страну");
            assertNotSame(source, country.getCities(), "геттер возвращает не тот же список");
            assertThrows(UnsupportedOperationException.class, () -> country.getCities().add("Сочи"),
                    "список из геттера нельзя изменять");
            assertThrows(IllegalArgumentException.class,
                    () -> country.setCities(Arrays.asList("Москва", "  ")), "пустое название города");
            assertThrows(NullPointerException.class, () -> country.setCities(null), "null-список");
            assertThrows(IllegalArgumentException.class, () -> country.addCity(""), "пустой город");
        });
        t.test("Страна: разбор строки городов", () -> {
            assertEquals(Arrays.asList("Москва", "Санкт-Петербург", "Казань"),
                    Country.parseCities("Москва, Санкт-Петербург , Казань"), "города через запятую");
            assertEquals(Arrays.asList("Минск"), Country.parseCities(" Минск , , "), "лишние запятые");
            assertEquals(Arrays.asList(), Country.parseCities(""), "пустая строка");
            assertEquals(Arrays.asList(), Country.parseCities(null), "null");
        });
        t.test("Страна: валидация, equals, hashCode", () -> {
            assertThrows(IllegalArgumentException.class,
                    () -> new Country("Россия", "Евразия", -1, "+7", "Москва", Arrays.asList("Москва")),
                    "отрицательное население");
            assertThrows(IllegalArgumentException.class,
                    () -> new Country(" ", "Евразия", 1, "+7", "Москва", Arrays.asList("Москва")),
                    "пустое название");
            assertThrows(IllegalArgumentException.class,
                    () -> new Country("Россия", "Евразия", 1, "+7", "", Arrays.asList("Москва")),
                    "пустая столица");
            Country first = new Country("Россия", "Евразия", 100, "+7", "Москва", Arrays.asList("Москва", "Казань"));
            Country second = new Country("Россия", "Евразия", 100, "+7", "Москва", Arrays.asList("Москва", "Казань"));
            Country third = new Country("Россия", "Евразия", 100, "+7", "Москва", Arrays.asList("Москва"));
            assertEquals(first, second, "равные страны");
            assertEquals(first.hashCode(), second.hashCode(), "hashCode равных стран");
            assertFalse(first.equals(third), "разные списки городов — не равны");
            assertContains("Россия", first.toString(), "toString содержит название");
        });
        t.test("Страна: ввод с клавиатуры и вывод", () -> {
            String input = "Россия\nЕвразия\n146000000\n+7\nМосква\nМосква, Санкт-Петербург, Казань\n";
            String out = ConsoleTestUtil.run(input, Task3CountryDemo::run);
            assertContains("Города:          Москва, Санкт-Петербург, Казань", out, "города в выводе");
            assertContains("getCityCount()   = 3", out, "количество городов");
            assertContains("getCapital()     = Москва", out, "столица");
        });
        t.test("Страна: пустой список городов при вводе", () -> {
            String input = "Япония\nАзия\n125000000\n+81\nТокио\n\n";
            String out = ConsoleTestUtil.run(input, Task3CountryDemo::run);
            assertContains("Города:          нет данных", out, "сообщение об отсутствии городов");
            assertContains("getCities()      = []", out, "пустой список");
        });
    }

    // ==================== Задание 4. Дробь ====================

    private static void testFraction(MiniTest t) {
        t.test("Дробь: конструктор и приведение к несократимому виду", () -> {
            Fraction half = new Fraction(1, 2);
            assertEquals(1L, half.getNumerator(), "числитель 1/2");
            assertEquals(2L, half.getDenominator(), "знаменатель 1/2");
            assertEquals("1/2", half.toString(), "toString 1/2");

            Fraction reduced = new Fraction(2, 4);
            assertEquals(1L, reduced.getNumerator(), "2/4 -> числитель 1");
            assertEquals(2L, reduced.getDenominator(), "2/4 -> знаменатель 2");

            assertEquals("-1/2", new Fraction(-2, 4).toString(), "-2/4 -> -1/2");
            assertEquals("-1/2", new Fraction(2, -4).toString(), "2/-4 -> -1/2");
            assertEquals("1/2", new Fraction(-2, -4).toString(), "-2/-4 -> 1/2");
            assertEquals("0", new Fraction(0, 5).toString(), "0/5 -> 0");
            assertEquals(1L, new Fraction(0, 5).getDenominator(), "0/5 -> знаменатель 1");
            assertEquals("2", new Fraction(6, 3).toString(), "6/3 -> 2");
            assertEquals("0", new Fraction().toString(), "конструктор по умолчанию -> 0");
            assertEquals("-5/2", new Fraction(5, -2).toString(), "5/-2 -> -5/2");
        });
        t.test("Дробь: нулевой знаменатель запрещён", () -> {
            assertThrows(IllegalArgumentException.class, () -> new Fraction(1, 0), "1/0");
            assertThrows(IllegalArgumentException.class, () -> new Fraction(0, 0), "0/0");
            Fraction fraction = new Fraction(1, 2);
            assertThrows(IllegalArgumentException.class, () -> fraction.setDenominator(0), "setDenominator(0)");
        });
        t.test("Дробь: сеттеры числителя и знаменателя", () -> {
            Fraction fraction = new Fraction(1, 2);
            fraction.setNumerator(3);
            assertEquals("3/2", fraction.toString(), "после setNumerator(3)");
            fraction.setNumerator(2);
            assertEquals("1", fraction.toString(), "2/2 сокращается до 1");
            fraction.setNumerator(3);
            fraction.setDenominator(4);
            assertEquals("3/4", fraction.toString(), "после setDenominator(4)");
            fraction.setDenominator(-2);
            assertEquals("-3/2", fraction.toString(), "отрицательный знаменатель");
            fraction.setNumerator(0);
            assertEquals("0", fraction.toString(), "числитель 0");
            assertEquals(1L, fraction.getDenominator(), "после обнуления знаменатель равен 1");
        });
        t.test("Дробь: сложение", () -> {
            assertEquals("5/6", new Fraction(1, 2).add(new Fraction(1, 3)).toString(), "1/2 + 1/3");
            assertEquals("1", new Fraction(1, 2).add(new Fraction(1, 2)).toString(), "1/2 + 1/2");
            assertEquals("1/2", new Fraction(1, 6).add(new Fraction(1, 3)).toString(), "1/6 + 1/3");
            assertEquals("-1/6", new Fraction(-1, 2).add(new Fraction(1, 3)).toString(), "-1/2 + 1/3");
            assertEquals("1/4", new Fraction(3, 4).add(new Fraction(-1, 2)).toString(), "3/4 + (-1/2)");
            assertEquals("1", new Fraction(1, 2).add(new Fraction(2, 4)).toString(), "1/2 + 2/4");
            assertEquals("7/6", new Fraction(1, 2).add(new Fraction(2, 3)).toString(), "1/2 + 2/3");
        });
        t.test("Дробь: вычитание", () -> {
            assertEquals("1/2", new Fraction(3, 4).subtract(new Fraction(1, 4)).toString(), "3/4 - 1/4");
            assertEquals("-1/4", new Fraction(1, 2).subtract(new Fraction(3, 4)).toString(), "1/2 - 3/4");
            assertEquals("0", new Fraction(1, 3).subtract(new Fraction(1, 3)).toString(), "1/3 - 1/3");
            assertEquals("5/6", new Fraction(1, 2).subtract(new Fraction(-1, 3)).toString(), "1/2 - (-1/3)");
            assertEquals("0", new Fraction(1, 2).subtract(new Fraction(2, 4)).toString(), "1/2 - 2/4");
        });
        t.test("Дробь: умножение", () -> {
            assertEquals("1/2", new Fraction(2, 3).multiply(new Fraction(3, 4)).toString(), "2/3 * 3/4");
            assertEquals("-1", new Fraction(-2, 3).multiply(new Fraction(3, 2)).toString(), "-2/3 * 3/2");
            assertEquals("0", new Fraction(0, 5).multiply(new Fraction(5, 7)).toString(), "0 * 5/7");
            assertEquals("-3/10", new Fraction(3, 5).multiply(new Fraction(-1, 2)).toString(), "3/5 * (-1/2)");
            assertEquals("35/6", new Fraction(5, 3).multiply(new Fraction(7, 2)).toString(), "5/3 * 7/2");
        });
        t.test("Дробь: деление", () -> {
            assertEquals("2/3", new Fraction(1, 2).divide(new Fraction(3, 4)).toString(), "1/2 / 3/4");
            assertEquals("3/2", new Fraction(2, 3).divide(new Fraction(4, 9)).toString(), "2/3 / 4/9");
            assertEquals("0", new Fraction(0, 5).divide(new Fraction(1, 2)).toString(), "0 / 1/2");
            assertEquals("-5/4", new Fraction(5, 2).divide(new Fraction(-2, 1)).toString(), "5/2 / (-2)");
            assertThrows(ArithmeticException.class,
                    () -> new Fraction(1, 2).divide(new Fraction(0, 3)), "деление на ноль");
            assertThrows(ArithmeticException.class,
                    () -> new Fraction(1, 2).divide(new Fraction(0, 1)), "деление на 0/1");
        });
        t.test("Дробь: смена знака, модуль, ноль, десятичное значение", () -> {
            assertEquals("-1/2", new Fraction(1, 2).negate().toString(), "-(1/2)");
            assertEquals("1/2", new Fraction(-1, 2).negate().toString(), "-(-1/2)");
            assertEquals("0", new Fraction(0, 1).negate().toString(), "-0");
            assertEquals("3/4", new Fraction(-3, 4).abs().toString(), "|-3/4|");
            assertEquals("3/4", new Fraction(3, 4).abs().toString(), "|3/4|");
            assertTrue(new Fraction(0, 7).isZero(), "0/7 — ноль");
            assertFalse(new Fraction(1, 100).isZero(), "1/100 — не ноль");
            assertEquals(0.25, new Fraction(1, 4).toDouble(), 1e-12, "1/4 = 0.25");
            assertEquals(-0.5, new Fraction(-2, 4).toDouble(), 1e-12, "-2/4 = -0.5");
        });
        t.test("Дробь: сравнение, равенство, hashCode", () -> {
            Fraction half = new Fraction(1, 2);
            assertTrue(half.compareTo(new Fraction(2, 3)) < 0, "1/2 < 2/3");
            assertTrue(new Fraction(3, 4).compareTo(half) > 0, "3/4 > 1/2");
            assertEquals(0, new Fraction(2, 4).compareTo(new Fraction(1, 2)), "2/4 = 1/2");
            assertTrue(new Fraction(-1, 2).compareTo(new Fraction(1, 3)) < 0, "-1/2 < 1/3");
            assertTrue(new Fraction(-3, 4).compareTo(new Fraction(-2, 3)) < 0, "-3/4 < -2/3");
            assertEquals(new Fraction(1, 2), new Fraction(2, 4), "равенство 1/2 и 2/4");
            assertEquals(new Fraction(1, 2).hashCode(), new Fraction(2, 4).hashCode(), "hashCode равных дробей");
            assertFalse(new Fraction(1, 2).equals(new Fraction(1, 3)), "1/2 не равно 1/3");
            assertFalse(new Fraction(1, 2).equals(null), "не равно null");
            assertFalse(new Fraction(1, 2).equals("1/2"), "не равно строке");
            assertEquals("1/2", new Fraction(1, 2).toString(), "toString");
        });
        t.test("Дробь: разбор строки", () -> {
            assertEquals(new Fraction(3, 4), Fraction.parse("3/4"), "3/4");
            assertEquals(new Fraction(-1, 2), Fraction.parse(" -2 / 4 "), "-2 / 4");
            assertEquals(new Fraction(5, 1), Fraction.parse("5"), "5");
            assertEquals(new Fraction(0, 1), Fraction.parse("0/7"), "0/7");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("1/0"), "1/0");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("abc"), "abc");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("1/2/3"), "1/2/3");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse(""), "пустая строка");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse(null), "null");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("1.5"), "1.5");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("1/x"), "1/x");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("/2"), "/2");
            assertThrows(IllegalArgumentException.class, () -> Fraction.parse("3/"), "3/");
        });
        t.test("Дробь: демонстрация операций с клавиатуры", () -> {
            String out = ConsoleTestUtil.run("1/2\n3/4\n", Task4FractionDemo::run);
            assertContains("Сложение:            1/2 + 3/4 = 5/4", out, "сложение");
            assertContains("Вычитание:           1/2 - 3/4 = -1/4", out, "вычитание");
            assertContains("Умножение:           1/2 * 3/4 = 3/8", out, "умножение");
            assertContains("Деление:             1/2 / 3/4 = 2/3", out, "деление");
            assertContains("Противоположная:     -(1/2) = -1/2", out, "противоположная дробь");
            assertContains("Модуль:              |1/2| = 1/2", out, "модуль");
            assertContains("Сравнение:           1/2 < 3/4", out, "сравнение");
            assertContains("Десятичное значение: 1/2 = 0.5", out, "десятичное значение");
        });
        t.test("Дробь: демонстрация — ошибки ввода и деление на ноль", () -> {
            String out = ConsoleTestUtil.run("1/0\nabc\n2/4\n0\n", Task4FractionDemo::run);
            assertContains("Знаменатель не может быть равен нулю.", out, "ошибка нулевого знаменателя");
            assertContains("Не удалось разобрать", out, "ошибка разбора");
            assertContains("Первая дробь:        1/2", out, "2/4 сократилась до 1/2");
            assertContains("на нулевую дробь делить нельзя", out, "деление на ноль");
            assertContains("Умножение:           1/2 * 0 = 0", out, "умножение на ноль");
        });
    }
}
