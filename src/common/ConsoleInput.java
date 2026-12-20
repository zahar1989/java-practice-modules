package common;

import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Scanner;

/**
 * Обёртка над {@link Scanner} для безопасного чтения данных с клавиатуры.
 * При ошибке ввода выводит сообщение и повторяет запрос, не завершая программу.
 */
public final class ConsoleInput {

    /** Формат даты, используемый при вводе: дд.мм.гггг. */
    public static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.uuuu").withResolverStyle(ResolverStyle.STRICT);

    private static final String NUMBER_PATTERN = "[-+]?(?:\\d+(?:[.,]\\d*)?|[.,]\\d+)";

    private final Scanner scanner;
    private final PrintStream out;

    public ConsoleInput(Scanner scanner, PrintStream out) {
        if (scanner == null) {
            throw new IllegalArgumentException("scanner не может быть null");
        }
        if (out == null) {
            throw new IllegalArgumentException("out не может быть null");
        }
        this.scanner = scanner;
        this.out = out;
    }

    /** Создаёт объект для чтения из стандартного потока ввода System.in. */
    public static ConsoleInput forSystem() {
        return new ConsoleInput(new Scanner(System.in), System.out);
    }

    /** Поток вывода, связанный с этим объектом. */
    public PrintStream out() {
        return out;
    }

    private String nextLine() {
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Поток ввода завершён: недостаточно данных");
        }
        return scanner.nextLine();
    }

    /** Читает строку и удаляет пробелы по краям. */
    public String readLine(String prompt) {
        out.print(prompt);
        out.flush();
        return nextLine().trim();
    }

    /** Читает непустую строку (повторяет запрос при пустом вводе). */
    public String readNonEmptyLine(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            out.println("Ошибка: строка не может быть пустой. Повторите ввод.");
        }
    }

    /** Читает целое число типа int (повторяет запрос при ошибке). */
    public int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                out.println("Ошибка: \"" + line + "\" не является целым числом. Повторите ввод.");
            }
        }
    }

    /** Читает целое число типа long (повторяет запрос при ошибке). */
    public long readLong(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return Long.parseLong(line);
            } catch (NumberFormatException e) {
                out.println("Ошибка: \"" + line + "\" не является целым числом. Повторите ввод.");
            }
        }
    }

    /** Читает вещественное число (принимает и точку, и запятую в качестве разделителя). */
    public double readDouble(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line.matches(NUMBER_PATTERN)) {
                double value = Double.parseDouble(line.replace(',', '.'));
                if (!Double.isInfinite(value) && !Double.isNaN(value)) {
                    return value;
                }
            }
            out.println("Ошибка: \"" + line + "\" не является числом. Повторите ввод.");
        }
    }

    /** Читает дату в формате дд.мм.гггг (повторяет запрос при ошибке). */
    public LocalDate readDate(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return LocalDate.parse(line, DATE_FORMAT);
            } catch (DateTimeParseException e) {
                out.println("Ошибка: введите корректную дату в формате дд.мм.гггг (например, 15.05.1990).");
            }
        }
    }

    /**
     * Читает массив целых чисел: сначала количество элементов, затем сами элементы.
     *
     * @param countPrompt   приглашение для количества элементов
     * @param elementPrompt приглашение для элемента; %d заменяется на номер элемента (с 1)
     * @param minSize       минимально допустимое количество элементов
     */
    public int[] readIntArray(String countPrompt, String elementPrompt, int minSize) {
        while (true) {
            int size = readInt(countPrompt);
            if (size < minSize) {
                out.println("Ошибка: количество элементов должно быть не меньше " + minSize + ". Повторите ввод.");
                continue;
            }
            int[] array = new int[size];
            for (int i = 0; i < size; i++) {
                array[i] = readInt(String.format(elementPrompt, i + 1));
            }
            return array;
        }
    }
}
