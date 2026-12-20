package module02.part3;

import java.util.Arrays;
import java.util.Objects;

/**
 * Шаблонные (обобщённые) методы для сравнения значений и работы с массивами.
 * Все методы работают с типами, реализующими {@link Comparable}.
 */
public final class GenericAlgorithms {

    private GenericAlgorithms() {
    }

    // ---------- Задание 1 ----------

    /** Возвращает максимум из трёх переданных параметров. */
    public static <T extends Comparable<? super T>> T maxOfThree(T a, T b, T c) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        Objects.requireNonNull(c, "c");
        T max = a.compareTo(b) >= 0 ? a : b;
        return max.compareTo(c) >= 0 ? max : c;
    }

    // ---------- Задание 2 ----------

    /** Возвращает минимум из пяти переданных параметров. */
    public static <T extends Comparable<? super T>> T minOfFive(T a, T b, T c, T d, T e) {
        Objects.requireNonNull(a, "a");
        Objects.requireNonNull(b, "b");
        Objects.requireNonNull(c, "c");
        Objects.requireNonNull(d, "d");
        Objects.requireNonNull(e, "e");
        T min = a;
        if (b.compareTo(min) < 0) {
            min = b;
        }
        if (c.compareTo(min) < 0) {
            min = c;
        }
        if (d.compareTo(min) < 0) {
            min = d;
        }
        if (e.compareTo(min) < 0) {
            min = e;
        }
        return min;
    }

    // ---------- Задание 3 ----------

    /**
     * Возвращает среднее арифметическое элементов массива.
     * Подходит для любых числовых типов-обёрток (Integer, Long, Double, BigDecimal и т.д.).
     *
     * @throws IllegalArgumentException если массив пуст
     */
    public static <T extends Number> double average(T[] array) {
        Objects.requireNonNull(array, "array");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
        double total = 0.0;
        for (T value : array) {
            Objects.requireNonNull(value, "Элемент массива");
            total += value.doubleValue();
        }
        return total / array.length;
    }

    // ---------- Задание 4 ----------

    /**
     * Возвращает максимальный элемент массива.
     *
     * @throws IllegalArgumentException если массив пуст
     */
    public static <T extends Comparable<? super T>> T maxInArray(T[] array) {
        Objects.requireNonNull(array, "array");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
        T max = Objects.requireNonNull(array[0], "Элемент массива");
        for (int i = 1; i < array.length; i++) {
            T value = Objects.requireNonNull(array[i], "Элемент массива");
            if (value.compareTo(max) > 0) {
                max = value;
            }
        }
        return max;
    }

    // ---------- Задание 5 ----------

    /**
     * Возвращает минимальный элемент массива.
     *
     * @throws IllegalArgumentException если массив пуст
     */
    public static <T extends Comparable<? super T>> T minInArray(T[] array) {
        Objects.requireNonNull(array, "array");
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }
        T min = Objects.requireNonNull(array[0], "Элемент массива");
        for (int i = 1; i < array.length; i++) {
            T value = Objects.requireNonNull(array[i], "Элемент массива");
            if (value.compareTo(min) < 0) {
                min = value;
            }
        }
        return min;
    }

    // ---------- Задание 6 ----------

    /**
     * Сортирует массив по возрастанию (сортировка слиянием, O(n log n)).
     * Возвращает новый отсортированный массив; исходный массив не изменяется.
     * Сортировка устойчивая: равные элементы сохраняют относительный порядок.
     */
    public static <T extends Comparable<? super T>> T[] sort(T[] array) {
        Objects.requireNonNull(array, "array");
        for (T element : array) {
            Objects.requireNonNull(element, "Элемент массива");
        }
        T[] result = Arrays.copyOf(array, array.length);
        if (result.length < 2) {
            return result;
        }
        T[] buffer = Arrays.copyOf(array, array.length);
        mergeSort(result, buffer, 0, result.length - 1);
        return result;
    }

    private static <T extends Comparable<? super T>> void mergeSort(T[] array, T[] buffer, int left, int right) {
        if (left >= right) {
            return;
        }
        int middle = (left + right) >>> 1;
        mergeSort(array, buffer, left, middle);
        mergeSort(array, buffer, middle + 1, right);
        // Копируем весь участок в буфер и сливаем две отсортированные половины.
        System.arraycopy(array, left, buffer, left, right - left + 1);
        int i = left;
        int j = middle + 1;
        for (int k = left; k <= right; k++) {
            if (j > right || (i <= middle && buffer[i].compareTo(buffer[j]) <= 0)) {
                array[k] = buffer[i++];
            } else {
                array[k] = buffer[j++];
            }
        }
    }

    // ---------- Задание 7 ----------

    /**
     * Двоичный (бинарный) поиск в массиве, отсортированном по возрастанию.
     * Сложность — O(log n).
     *
     * @return индекс найденного элемента или -1, если элемент отсутствует.
     *         Если в массиве несколько одинаковых элементов, возвращается индекс одного из них.
     */
    public static <T extends Comparable<? super T>> int binarySearch(T[] array, T key) {
        Objects.requireNonNull(array, "array");
        Objects.requireNonNull(key, "key");
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int middle = (left + right) >>> 1;
            T value = Objects.requireNonNull(array[middle], "Элемент массива");
            int comparison = value.compareTo(key);
            if (comparison == 0) {
                return middle;
            }
            if (comparison < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return -1;
    }
}
