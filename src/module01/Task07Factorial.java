package module01;

import common.ConsoleInput;
import java.math.BigInteger;

/** Задание 7. Факториал числа. */
public final class Task07Factorial {

    private Task07Factorial() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int number = in.readInt("Введите целое неотрицательное число: ");
        if (number < 0) {
            in.out().println("Ошибка: факториал определён только для неотрицательных чисел, получено: " + number);
            return;
        }
        in.out().println(number + "! = " + factorial(number));
    }

    /**
     * Вычисляет факториал числа n (n! = 1 * 2 * ... * n). По определению 0! = 1.
     * Используется BigInteger, чтобы результат не переполнялся даже для больших n.
     */
    public static BigInteger factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал определён только для неотрицательных чисел, получено: " + n);
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
