package module02.part1;

import common.ConsoleInput;
import java.io.PrintStream;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Класс «Дробь» (задание 4).
 * Хранит числитель и знаменатель и поддерживает арифметические операции:
 * сложение, вычитание, умножение, деление, смену знака, сравнение и др.
 * <p>
 * Инвариант: знаменатель всегда положителен, дробь хранится в несократимом виде.
 * Например, new Fraction(2, 4) представляет дробь 1/2, а new Fraction(0, 5) — число 0.
 */
public final class Fraction implements Comparable<Fraction> {

    private long numerator;
    private long denominator;

    /** Создаёт дробь 0/1. */
    public Fraction() {
        this(0, 1);
    }

    /**
     * Создаёт дробь numerator / denominator и приводит её к несократимому виду.
     *
     * @throws IllegalArgumentException если знаменатель равен нулю
     */
    public Fraction(long numerator, long denominator) {
        set(numerator, denominator);
    }

    // ---------- Ввод и вывод данных ----------

    /**
     * Читает дробь с клавиатуры в формате «a/b» или «a» (целое число).
     * При ошибке выводит сообщение и повторяет запрос.
     */
    public static Fraction read(ConsoleInput in) {
        while (true) {
            String line = in.readNonEmptyLine("Введите дробь (например, 3/4 или 5): ");
            try {
                return parse(line);
            } catch (IllegalArgumentException e) {
                in.out().println("Ошибка: " + e.getMessage() + " Повторите ввод.");
            }
        }
    }

    /** Разбирает строку вида «3/4», «-3/4», « 1 / 2 » или «5» (целое число). */
    public static Fraction parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Строка с дробью не может быть null.");
        }
        String trimmed = text.trim();
        int slash = trimmed.indexOf('/');
        if (slash < 0) {
            return new Fraction(parseLong(trimmed, "числитель"), 1);
        }
        if (trimmed.indexOf('/', slash + 1) >= 0) {
            throw new IllegalArgumentException("Ожидается формат «числитель/знаменатель», например 3/4.");
        }
        long num = parseLong(trimmed.substring(0, slash).trim(), "числитель");
        long den = parseLong(trimmed.substring(slash + 1).trim(), "знаменатель");
        return new Fraction(num, den);
    }

    private static long parseLong(String token, String partName) {
        try {
            return Long.parseLong(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Не удалось разобрать " + partName + ": \"" + token + "\".");
        }
    }

    /** Выводит дробь в указанный поток (например, «3/4» или «-1/2»). */
    public void print(PrintStream out) {
        Objects.requireNonNull(out, "out");
        out.println(this);
    }

    // ---------- Доступ к полям через методы класса ----------

    public long getNumerator() {
        return numerator;
    }

    /** Изменяет числитель; знаменатель сохраняется, дробь снова сокращается. */
    public void setNumerator(long numerator) {
        set(numerator, this.denominator);
    }

    public long getDenominator() {
        return denominator;
    }

    /** Изменяет знаменатель; дробь снова сокращается. */
    public void setDenominator(long denominator) {
        set(this.numerator, denominator);
    }

    private void set(long numerator, long denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Знаменатель не может быть равен нулю.");
        }
        if (denominator < 0) {
            numerator = Math.negateExact(numerator);
            denominator = Math.negateExact(denominator);
        }
        long divisor = gcd(numerator, denominator);
        this.numerator = numerator / divisor;
        this.denominator = denominator / divisor;
    }

    // ---------- Арифметические операции ----------

    /** Сложение: this + other. */
    public Fraction add(Fraction other) {
        Objects.requireNonNull(other, "other");
        long commonDivisor = gcd(this.denominator, other.denominator);
        long leftMultiplier = other.denominator / commonDivisor;
        long rightMultiplier = this.denominator / commonDivisor;
        try {
            long num = Math.addExact(
                    Math.multiplyExact(this.numerator, leftMultiplier),
                    Math.multiplyExact(other.numerator, rightMultiplier));
            long den = Math.multiplyExact(this.denominator, leftMultiplier);
            return new Fraction(num, den);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Переполнение при сложении дробей: " + this + " + " + other);
        }
    }

    /** Вычитание: this - other. */
    public Fraction subtract(Fraction other) {
        Objects.requireNonNull(other, "other");
        return add(other.negate());
    }

    /** Умножение: this * other. */
    public Fraction multiply(Fraction other) {
        Objects.requireNonNull(other, "other");
        long gcd1 = gcd(this.numerator, other.denominator);
        long gcd2 = gcd(other.numerator, this.denominator);
        try {
            long num = Math.multiplyExact(this.numerator / gcd1, other.numerator / gcd2);
            long den = Math.multiplyExact(this.denominator / gcd2, other.denominator / gcd1);
            return new Fraction(num, den);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Переполнение при умножении дробей: " + this + " * " + other);
        }
    }

    /**
     * Деление: this / other.
     *
     * @throws ArithmeticException если other — нулевая дробь
     */
    public Fraction divide(Fraction other) {
        Objects.requireNonNull(other, "other");
        if (other.numerator == 0) {
            throw new ArithmeticException("Деление на нулевую дробь невозможно.");
        }
        return multiply(new Fraction(other.denominator, other.numerator));
    }

    /** Противоположная дробь: -this. */
    public Fraction negate() {
        try {
            return new Fraction(Math.negateExact(numerator), denominator);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Переполнение при смене знака дроби: " + this);
        }
    }

    /** Модуль дроби: |this|. */
    public Fraction abs() {
        return numerator < 0 ? negate() : this;
    }

    /** Равна ли дробь нулю. */
    public boolean isZero() {
        return numerator == 0;
    }

    /** Приближённое десятичное значение дроби. */
    public double toDouble() {
        return (double) numerator / denominator;
    }

    // ---------- Сравнение, равенство, вывод ----------

    /** Сравнивает дроби по значению (точное сравнение через BigInteger). */
    @Override
    public int compareTo(Fraction other) {
        Objects.requireNonNull(other, "other");
        BigInteger left = BigInteger.valueOf(numerator).multiply(BigInteger.valueOf(other.denominator));
        BigInteger right = BigInteger.valueOf(other.numerator).multiply(BigInteger.valueOf(denominator));
        return left.compareTo(right);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fraction)) {
            return false;
        }
        Fraction that = (Fraction) other;
        return numerator == that.numerator && denominator == that.denominator;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerator, denominator);
    }

    /** Строковое представление: «3/4», «-1/2», а для целых значений — «5». */
    @Override
    public String toString() {
        return denominator == 1 ? String.valueOf(numerator) : numerator + "/" + denominator;
    }

    /** Наибольший общий делитель (всегда неотрицательный). */
    private static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a == 0 ? 1 : a;
    }
}
