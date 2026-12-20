package module02.part3;

import common.ConsoleInput;
import java.util.Arrays;

/** Демонстрация задания 4: шаблонный метод поиска максимума в массиве. */
public final class Task4MaxInArrayDemo {

    private Task4MaxInArrayDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 4. Максимум в массиве ===");
        Integer[] integers = {3, 9, 1, 7, 5};
        String[] strings = {"apple", "orange", "banana"};
        Double[] doubles = {-2.5, -0.5, -7.25};
        in.out().println("maxInArray(" + Arrays.toString(integers) + ") = " + GenericAlgorithms.maxInArray(integers));
        in.out().println("maxInArray(" + Arrays.toString(strings) + ") = \"" + GenericAlgorithms.maxInArray(strings) + "\"");
        in.out().println("maxInArray(" + Arrays.toString(doubles) + ") = " + GenericAlgorithms.maxInArray(doubles));
    }
}
