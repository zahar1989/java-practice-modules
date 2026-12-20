package module01;

import common.ConsoleInput;

/** Задание 11. Сумма чисел в указанном диапазоне (границы передаются параметрами). */
public final class Task11RangeSum {

    private Task11RangeSum() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int from = in.readInt("Введите начало диапазона: ");
        int to = in.readInt("Введите конец диапазона: ");
        in.out().println("Сумма чисел в диапазоне от " + from + " до " + to + " (включительно): " + rangeSum(from, to));
    }

    /**
     * Возвращает сумму всех целых чисел в отрезке [from; to] включительно.
     * Если from > to, границы автоматически меняются местами.
     * Используется формула суммы арифметической прогрессии: (a + b) * n / 2.
     */
    public static long rangeSum(int from, int to) {
        int low = Math.min(from, to);
        int high = Math.max(from, to);
        long count = (long) high - low + 1;
        return ((long) low + high) * count / 2;
    }
}
