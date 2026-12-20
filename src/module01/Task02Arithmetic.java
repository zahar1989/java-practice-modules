package module01;

import common.ConsoleInput;
import common.Numbers;

/** Задание 2. Сумма, разность и произведение двух чисел, введённых с клавиатуры. */
public final class Task02Arithmetic {

    private Task02Arithmetic() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        double a = in.readDouble("Введите первое число: ");
        double b = in.readDouble("Введите второе число: ");
        in.out().println("Сумма: " + Numbers.format(sum(a, b), 6));
        in.out().println("Разность: " + Numbers.format(difference(a, b), 6));
        in.out().println("Произведение: " + Numbers.format(product(a, b), 6));
    }

    public static double sum(double a, double b) {
        return a + b;
    }

    public static double difference(double a, double b) {
        return a - b;
    }

    public static double product(double a, double b) {
        return a * b;
    }
}
