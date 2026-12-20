package module01;

import common.ConsoleInput;

/** Задание 6. Fizz Buzz для числа от 1 до 100. */
public final class Task06FizzBuzz {

    private Task06FizzBuzz() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int number = in.readInt("Введите число от 1 до 100: ");
        if (number < 1 || number > 100) {
            in.out().println("Ошибка: число " + number + " не входит в диапазон от 1 до 100.");
            return;
        }
        in.out().println(fizzBuzz(number));
    }

    /**
     * Кратно 3 и 5 -> "Fizz Buzz", кратно 3 -> "Fizz", кратно 5 -> "Buzz",
     * иначе — само число в виде строки.
     */
    public static String fizzBuzz(int number) {
        if (number < 1 || number > 100) {
            throw new IllegalArgumentException("Число должно быть в диапазоне от 1 до 100, получено: " + number);
        }
        boolean multipleOf3 = number % 3 == 0;
        boolean multipleOf5 = number % 5 == 0;
        if (multipleOf3 && multipleOf5) {
            return "Fizz Buzz";
        }
        if (multipleOf3) {
            return "Fizz";
        }
        if (multipleOf5) {
            return "Buzz";
        }
        return String.valueOf(number);
    }
}
