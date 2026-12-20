package module02.part3;

import common.ConsoleInput;

/** Демонстрация задания 2: шаблонный метод поиска минимума из пяти параметров. */
public final class Task2MinOfFiveDemo {

    private Task2MinOfFiveDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 2. Минимум из пяти параметров ===");
        in.out().println("minOfFive(9, 4, 7, 1, 6)                             = "
                + GenericAlgorithms.minOfFive(9, 4, 7, 1, 6));
        in.out().println("minOfFive(2.5, 0.7, -3.0, 8.1, 4.4)                  = "
                + GenericAlgorithms.minOfFive(2.5, 0.7, -3.0, 8.1, 4.4));
        in.out().println("minOfFive(\"pear\", \"apple\", \"kiwi\", \"plum\", \"fig\")    = \""
                + GenericAlgorithms.minOfFive("pear", "apple", "kiwi", "plum", "fig") + "\"");
    }
}
