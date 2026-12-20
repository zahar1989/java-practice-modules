package module02.part1;

import common.ConsoleInput;
import common.Numbers;

/** Демонстрация задания 4: класс «Дробь» и арифметические операции над дробями. */
public final class Task4FractionDemo {

    private Task4FractionDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 4. Класс «Дробь» ===");
        in.out().println("Введите первую дробь:");
        Fraction a = Fraction.read(in);
        in.out().println("Введите вторую дробь:");
        Fraction b = Fraction.read(in);

        in.out().println();
        in.out().println("Первая дробь:        " + a + "  (числитель " + a.getNumerator()
                + ", знаменатель " + a.getDenominator() + ")");
        in.out().println("Вторая дробь:        " + b + "  (числитель " + b.getNumerator()
                + ", знаменатель " + b.getDenominator() + ")");
        in.out().println("Сложение:            " + a + " + " + b + " = " + a.add(b));
        in.out().println("Вычитание:           " + a + " - " + b + " = " + a.subtract(b));
        in.out().println("Умножение:           " + a + " * " + b + " = " + a.multiply(b));
        if (b.isZero()) {
            in.out().println("Деление:             на нулевую дробь делить нельзя");
        } else {
            in.out().println("Деление:             " + a + " / " + b + " = " + a.divide(b));
        }
        in.out().println("Противоположная:     -(" + a + ") = " + a.negate());
        in.out().println("Модуль:              |" + a + "| = " + a.abs());
        int comparison = a.compareTo(b);
        String sign = comparison < 0 ? "<" : (comparison > 0 ? ">" : "=");
        in.out().println("Сравнение:           " + a + " " + sign + " " + b);
        in.out().println("Десятичное значение: " + a + " = " + Numbers.format(a.toDouble(), 6));
    }
}
