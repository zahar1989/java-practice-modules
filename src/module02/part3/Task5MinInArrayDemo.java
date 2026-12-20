package module02.part3;

import common.ConsoleInput;
import java.util.Arrays;

/** Демонстрация задания 5: шаблонный метод поиска минимума в массиве. */
public final class Task5MinInArrayDemo {

    private Task5MinInArrayDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 5. Минимум в массиве ===");
        Integer[] integers = {3, 9, 1, 7, 5};
        String[] strings = {"apple", "orange", "banana"};
        Double[] doubles = {-2.5, -0.5, -7.25};
        in.out().println("minInArray(" + Arrays.toString(integers) + ") = " + GenericAlgorithms.minInArray(integers));
        in.out().println("minInArray(" + Arrays.toString(strings) + ") = \"" + GenericAlgorithms.minInArray(strings) + "\"");
        in.out().println("minInArray(" + Arrays.toString(doubles) + ") = " + GenericAlgorithms.minInArray(doubles));
    }
}
