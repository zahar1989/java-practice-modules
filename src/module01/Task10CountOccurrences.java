package module01;

import common.ConsoleInput;
import java.util.Arrays;
import java.util.Objects;

/** Задание 10. Сколько раз заданное число встречается в массиве. */
public final class Task10CountOccurrences {

    private Task10CountOccurrences() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int[] array = in.readIntArray(
                "Введите количество элементов массива: ",
                "Введите элемент %d: ",
                0);
        int target = in.readInt("Введите число для поиска: ");
        int count = countOccurrences(array, target);
        in.out().println("Массив: " + Arrays.toString(array));
        in.out().println("Число " + target + " встречается в массиве " + count + " раз(а).");
    }

    /** Возвращает количество элементов массива, равных value. */
    public static int countOccurrences(int[] array, int value) {
        Objects.requireNonNull(array, "array");
        int count = 0;
        for (int element : array) {
            if (element == value) {
                count++;
            }
        }
        return count;
    }
}
