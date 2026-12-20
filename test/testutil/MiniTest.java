package testutil;

import java.util.ArrayList;
import java.util.List;

/** Мини-фреймворк для модульных тестов без внешних зависимостей. */
public final class MiniTest {

    private int passed;
    private int failed;
    private final List<String> failures = new ArrayList<String>();
    private String suite = "";

    /** Начинает новый набор тестов (выводит его название). */
    public void suite(String name) {
        this.suite = name;
        System.out.println();
        System.out.println("== " + name + " ==");
    }

    /** Выполняет один тест; исключение любого типа считается провалом теста. */
    public void test(String name, Runnable body) {
        try {
            body.run();
            passed++;
            System.out.println("  [PASS] " + name);
        } catch (Throwable error) {
            failed++;
            String message = error.getClass().getSimpleName() + ": " + error.getMessage();
            failures.add("[" + suite + "] " + name + " -> " + message);
            System.out.println("  [FAIL] " + name + " -> " + message);
        }
    }

    public int getPassed() {
        return passed;
    }

    public int getFailed() {
        return failed;
    }

    public List<String> getFailures() {
        return failures;
    }
}
