package module02.part3;

import common.ConsoleInput;
import java.util.Arrays;

/** Демонстрация задания 6: шаблонный метод сортировки массива. */
public final class Task6SortDemo {

    private Task6SortDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 6. Сортировка массива ===");
        Integer[] integers = {5, 1, 4, 2, 3};
        String[] strings = {"banana", "apple", "cherry", "date"};
        Double[] doubles = {2.5, -1.0, 0.0, 3.75};

        Integer[] sortedIntegers = GenericAlgorithms.sort(integers);
        in.out().println("Исходный массив:  " + Arrays.toString(integers));
        in.out().println("Отсортированный:  " + Arrays.toString(sortedIntegers));

        String[] sortedStrings = GenericAlgorithms.sort(strings);
        in.out().println("Исходный массив:  " + Arrays.toString(strings));
        in.out().println("Отсортированный:  " + Arrays.toString(sortedStrings));

        Double[] sortedDoubles = GenericAlgorithms.sort(doubles);
        in.out().println("Исходный массив:  " + Arrays.toString(doubles));
        in.out().println("Отсортированный:  " + Arrays.toString(sortedDoubles));
    }
}
