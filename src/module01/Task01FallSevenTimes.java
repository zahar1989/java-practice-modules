package module01;

import common.ConsoleInput;

/** Задание 1. Вывести надпись «Fall seven times and stand up eight» на разных строках. */
public final class Task01FallSevenTimes {

    private static final String[] LINES = {
            "Fall seven times",
            "and",
            "stand up eight"
    };

    private Task01FallSevenTimes() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        for (String line : LINES) {
            in.out().println(line);
        }
    }
}
