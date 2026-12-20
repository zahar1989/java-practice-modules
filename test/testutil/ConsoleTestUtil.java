package testutil;

import common.ConsoleInput;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.function.Consumer;

/** Утилита для запуска интерактивных заданий с заранее заданным вводом. */
public final class ConsoleTestUtil {

    private ConsoleTestUtil() {
    }

    /**
     * Выполняет задание, подавая ему на вход строки {@code input} (каждая строка — ответ
     * на очередной запрос), и возвращает весь вывод. Переводы строк в результате
     * нормализованы к "\n".
     */
    public static String run(String input, Consumer<ConsoleInput> task) {
        try {
            ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(out, true, "UTF-8");
            ConsoleInput console = new ConsoleInput(new Scanner(in, "UTF-8"), printStream);
            task.accept(console);
            printStream.flush();
            return out.toString("UTF-8").replace("\r\n", "\n");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }
    }
}
