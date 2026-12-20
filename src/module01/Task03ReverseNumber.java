package module01;

import common.ConsoleInput;

/** Задание 3. Перевернуть четырёхзначное число (например, 4512 -> 2154). */
public final class Task03ReverseNumber {

    private Task03ReverseNumber() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int number = in.readInt("Введите четырёхзначное число: ");
        if (!isFourDigit(number)) {
            in.out().println("Ошибка: число " + number + " не является четырёхзначным (ожидается от 1000 до 9999).");
            return;
        }
        in.out().println("Результат: " + reverse(number));
    }

    public static boolean isFourDigit(int number) {
        return number >= 1000 && number <= 9999;
    }

    /**
     * Возвращает число, записанное теми же цифрами в обратном порядке.
     * Например, 4512 -> 2154, 4500 -> 54.
     */
    public static int reverse(int number) {
        if (!isFourDigit(number)) {
            throw new IllegalArgumentException("Ожидается четырёхзначное число от 1000 до 9999, получено: " + number);
        }
        int thousands = number / 1000;
        int hundreds = (number / 100) % 10;
        int tens = (number / 10) % 10;
        int units = number % 10;
        return units * 1000 + tens * 100 + hundreds * 10 + thousands;
    }
}
