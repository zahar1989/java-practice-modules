package module01;

import common.ConsoleInput;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/** Задание 12. Факториалы каждого элемента массива в виде нового массива. */
public final class Task12ArrayFactorials {

    private Task12ArrayFactorials() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int[] array = in.readIntArray(
                "Введите количество элементов массива: ",
                "Введите элемент %d: ",
                0);
        try {
            BigInteger[] factorials = factorials(array);
            in.out().println("Исходный массив: " + Arrays.toString(array));
            in.out().println("Факториалы элементов: " + Arrays.toString(factorials));
        } catch (IllegalArgumentException e) {
            in.out().println("Ошибка: " + e.getMessage());
        }
    }

    /**
     * Возвращает новый массив, каждый элемент которого равен факториалу соответствующего
     * элемента исходного массива. Исходный массив не изменяется.
     * Для отрицательных элементов выбрасывается IllegalArgumentException.
     */
    public static BigInteger[] factorials(int[] array) {
        Objects.requireNonNull(array, "array");
        BigInteger[] result = new BigInteger[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = Task07Factorial.factorial(array[i]);
        }
        return result;
    }
}
