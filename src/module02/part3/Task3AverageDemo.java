package module02.part3;

import common.ConsoleInput;
import common.Numbers;
import java.util.Arrays;

/** Демонстрация задания 3: шаблонный метод поиска среднего арифметического в массиве. */
public final class Task3AverageDemo {

    private Task3AverageDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 3. Среднее арифметическое в массиве ===");
        Integer[] integers = {4, 7, 9, 10};
        Double[] doubles = {1.5, 2.5, 3.0};
        Long[] longs = {10L, 20L, 30L, 40L};
        in.out().println("average(" + Arrays.toString(integers) + ") = "
                + Numbers.format(GenericAlgorithms.average(integers), 4));
        in.out().println("average(" + Arrays.toString(doubles) + ") = "
                + Numbers.format(GenericAlgorithms.average(doubles), 4));
        in.out().println("average(" + Arrays.toString(longs) + ") = "
                + Numbers.format(GenericAlgorithms.average(longs), 4));
    }
}
