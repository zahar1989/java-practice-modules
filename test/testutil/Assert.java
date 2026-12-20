package testutil;

import java.util.Arrays;
import java.util.Objects;

/** Набор assert-методов для тестов (аналог JUnit-проверок без внешних зависимостей). */
public final class Assert {

    private Assert() {
    }

    /** Функциональный интерфейс для проверки исключений. */
    public interface ThrowingRunnable {
        void run() throws Exception;
    }

    public static void fail(String message) {
        throw new AssertionError(message);
    }

    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            fail(message);
        }
    }

    public static void assertFalse(boolean condition, String message) {
        if (condition) {
            fail(message);
        }
    }

    public static void assertEquals(double expected, double actual, double delta, String message) {
        boolean equal = Double.compare(expected, actual) == 0 || Math.abs(expected - actual) <= delta;
        if (!equal) {
            fail(message + ": ожидалось <" + expected + "> ± " + delta + ", получено <" + actual + ">");
        }
    }

    public static void assertEquals(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            fail(message + ": ожидалось <" + expected + ">, получено <" + actual + ">");
        }
    }

    public static void assertArrayEquals(int[] expected, int[] actual, String message) {
        if (!Arrays.equals(expected, actual)) {
            fail(message + ": ожидалось " + Arrays.toString(expected) + ", получено " + Arrays.toString(actual));
        }
    }

    public static void assertArrayEquals(Object[] expected, Object[] actual, String message) {
        if (!Arrays.equals(expected, actual)) {
            fail(message + ": ожидалось " + Arrays.toString(expected) + ", получено " + Arrays.toString(actual));
        }
    }

    /** Проверяет, что действие выбрасывает исключение указанного типа (или его наследника). */
    public static <T extends Throwable> T assertThrows(Class<T> expectedType, ThrowingRunnable action, String message) {
        try {
            action.run();
        } catch (Throwable error) {
            if (expectedType.isInstance(error)) {
                return expectedType.cast(error);
            }
            fail(message + ": ожидалось исключение " + expectedType.getSimpleName()
                    + ", получено " + error.getClass().getSimpleName() + ": " + error.getMessage());
        }
        fail(message + ": ожидалось исключение " + expectedType.getSimpleName() + ", но оно не было выброшено");
        return null; // недостижимо
    }

    /** Проверяет, что ссылки unexpected и actual указывают на разные объекты. */
    public static void assertNotSame(Object unexpected, Object actual, String message) {
        if (unexpected == actual) {
            fail(message + ": ожидались разные объекты, но получена одна и та же ссылка");
        }
    }

    /** Проверяет, что строка actual содержит подстроку expectedPart. */
    public static void assertContains(String expectedPart, String actual, String message) {
        if (actual == null || !actual.contains(expectedPart)) {
            fail(message + ": ожидалось вхождение <" + expectedPart + "> в <" + actual + ">");
        }
    }
}
