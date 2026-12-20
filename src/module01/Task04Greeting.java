package module01;

import common.ConsoleInput;

/** Задание 4. Приветствие в зависимости от количества часов. */
public final class Task04Greeting {

    private Task04Greeting() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        int hour = in.readInt("Введите количество часов (0–23): ");
        if (!isValidHour(hour)) {
            in.out().println("Ошибка: количество часов должно быть в диапазоне от 0 до 23.");
            return;
        }
        in.out().println(greetingFor(hour));
    }

    public static boolean isValidHour(int hour) {
        return hour >= 0 && hour < 24;
    }

    /**
     * Возвращает приветствие для указанного часа. Верхняя граница диапазона не включается:
     * [0; 6) — Good Night, [6; 13) — Good Morning, [13; 17) — Good Day, [17; 24) — Good Evening.
     */
    public static String greetingFor(int hour) {
        if (!isValidHour(hour)) {
            throw new IllegalArgumentException("Час должен быть в диапазоне 0..23, получено: " + hour);
        }
        if (hour < 6) {
            return "Good Night";
        }
        if (hour < 13) {
            return "Good Morning";
        }
        if (hour < 17) {
            return "Good Day";
        }
        return "Good Evening";
    }
}
