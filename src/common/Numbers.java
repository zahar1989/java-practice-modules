package common;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Вспомогательные методы форматирования чисел для вывода на экран. */
public final class Numbers {

    private Numbers() {
    }

    /**
     * Округляет число до {@code scale} знаков после запятой (половина — вверх)
     * и убирает незначащие нули: 3.0 -> "3", 2.33333 -> "2.3333" (при scale = 4).
     */
    public static String format(double value, int scale) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return String.valueOf(value);
        }
        BigDecimal decimal = BigDecimal.valueOf(value).setScale(scale, RoundingMode.HALF_UP).stripTrailingZeros();
        if (decimal.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        return decimal.toPlainString();
    }
}
