package module02.part3;

import common.ConsoleInput;

/** Демонстрация задания 1: шаблонный метод поиска максимума из трёх параметров. */
public final class Task1MaxOfThreeDemo {

    private Task1MaxOfThreeDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 1. Максимум из трёх параметров ===");
        in.out().println("maxOfThree(3, 7, 5)                     = " + GenericAlgorithms.maxOfThree(3, 7, 5));
        in.out().println("maxOfThree(2.5, -1.0, 4.2)              = " + GenericAlgorithms.maxOfThree(2.5, -1.0, 4.2));
        in.out().println("maxOfThree(\"apple\", \"orange\", \"banana\") = \""
                + GenericAlgorithms.maxOfThree("apple", "orange", "banana") + "\"");
    }
}
