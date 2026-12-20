package module01;

import common.ConsoleInput;

/** Задание 5. Проверка шестизначного числа на «счастливость». */
public final class Task05LuckyNumber {

    private Task05LuckyNumber() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int number = in.readInt("Введите целое шестизначное число: ");
        if (!isSixDigit(number)) {
            in.out().println("Ошибка: число " + number + " не является шестизначным (ожидается от 100000 до 999999).");
            return;
        }
        in.out().println(isLucky(number)
                ? "Число " + number + " — счастливое."
                : "Число " + number + " — несчастливое.");
    }

    public static boolean isSixDigit(int number) {
        return number >= 100_000 && number <= 999_999;
    }

    /**
     * Счастливым считается шестизначное число, у которого сумма первых трёх цифр
     * равна сумме последних трёх цифр.
     */
    public static boolean isLucky(int number) {
        if (!isSixDigit(number)) {
            throw new IllegalArgumentException("Ожидается шестизначное число от 100000 до 999999, получено: " + number);
        }
        int firstThree = number / 100_000 + (number / 10_000) % 10 + (number / 1_000) % 10;
        int lastThree = (number / 100) % 10 + (number / 10) % 10 + number % 10;
        return firstThree == lastThree;
    }
}
