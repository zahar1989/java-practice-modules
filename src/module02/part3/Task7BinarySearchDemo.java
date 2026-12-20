package module02.part3;

import common.ConsoleInput;
import java.util.Arrays;

/** Демонстрация задания 7: шаблонный метод двоичного поиска в массиве. */
public final class Task7BinarySearchDemo {

    private Task7BinarySearchDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 7. Двоичный поиск в массиве ===");
        Integer[] numbers = GenericAlgorithms.sort(new Integer[] {7, 1, 9, 3, 5, 11});
        in.out().println("Отсортированный массив: " + Arrays.toString(numbers));
        int[] keys = {7, 1, 11, 4, 12};
        for (int key : keys) {
            int index = GenericAlgorithms.binarySearch(numbers, key);
            if (index >= 0) {
                in.out().println("binarySearch(массив, " + key + ") = " + index + " (элемент найден)");
            } else {
                in.out().println("binarySearch(массив, " + key + ") = -1 (элемент не найден)");
            }
        }

        String[] words = GenericAlgorithms.sort(new String[] {"banana", "apple", "cherry", "date"});
        in.out().println("Отсортированный массив: " + Arrays.toString(words));
        in.out().println("binarySearch(массив, \"cherry\") = " + GenericAlgorithms.binarySearch(words, "cherry"));
        in.out().println("binarySearch(массив, \"fig\")    = " + GenericAlgorithms.binarySearch(words, "fig"));
    }
}
