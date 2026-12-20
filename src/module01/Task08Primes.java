package module01;

import common.ConsoleInput;
import java.util.Arrays;

/** Задание 8. Все простые числа в диапазоне, указанном пользователем. */
public final class Task08Primes {

    private Task08Primes() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int from = in.readInt("Введите начало диапазона: ");
        int to = in.readInt("Введите конец диапазона: ");
        int low = Math.min(from, to);
        int high = Math.max(from, to);
        int[] primes = primesInRange(low, high);
        if (primes.length == 0) {
            in.out().println("В диапазоне от " + low + " до " + high + " нет простых чисел.");
            return;
        }
        in.out().println("Простые числа в диапазоне от " + low + " до " + high + ":");
        in.out().println(Arrays.toString(primes));
    }

    /**
     * Возвращает все простые числа в отрезке [from; to] (границы включительно).
     * Если from > to, границы автоматически меняются местами.
     */
    public static int[] primesInRange(int from, int to) {
        int low = Math.min(from, to);
        int high = Math.max(from, to);
        int[] result = new int[16];
        int count = 0;
        for (int value = Math.max(low, 2); value <= high; value++) {
            if (isPrime(value)) {
                if (count == result.length) {
                    result = Arrays.copyOf(result, result.length * 2);
                }
                result[count++] = value;
            }
            if (value == Integer.MAX_VALUE) {
                break; // защита от переполнения при value++
            }
        }
        return Arrays.copyOf(result, count);
    }

    /** Проверяет, является ли число простым (делится только на 1 и на себя). */
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        if (number % 2 == 0) {
            return number == 2;
        }
        for (int divisor = 3; (long) divisor * divisor <= number; divisor += 2) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
