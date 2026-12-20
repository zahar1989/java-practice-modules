package module01;

import common.ConsoleInput;
import common.Numbers;
import java.util.Arrays;
import java.util.Objects;

/** Задание 9. Сумма и среднее арифметическое элементов одномерного массива. */
public final class Task09ArrayStats {

    private Task09ArrayStats() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int[] array = in.readIntArray(
                "Введите количество элементов массива: ",
                "Введите элемент %d: ",
                1);
        in.out().println("Элементы массива: " + Arrays.toString(array));
        in.out().println("Сумма элементов: " + sum(array));
        in.out().println("Среднее арифметическое: " + Numbers.format(average(array), 4));
    }

    /** Сумма элементов массива (тип long, чтобы избежать переполнения int). */
    public static long sum(int[] array) {
        requireNonEmpty(array);
        long total = 0;
        for (int value : array) {
            total += value;
        }
        return total;
    }

    /** Среднее арифметическое элементов массива. */
    public static double average(int[] array) {
        requireNonEmpty(array);
        return (double) sum(array) / array.length;
    }

    private static void requireNonEmpty(int[] array) {
        Objects.requireNonNull(array, "array");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
    }
}
