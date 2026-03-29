package org.example.func;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.log.Ln;
import org.example.log.Log10;
import org.example.log.Log2;
import org.example.log.Log3;
import org.example.log.Log5;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class PositiveBranchFunctionTest {

    private final MathFunction ln = new Ln();
    private final MathFunction log2 = new Log2(ln);
    private final MathFunction log3 = new Log3(ln);
    private final MathFunction log5 = new Log5(ln);
    private final MathFunction log10 = new Log10(ln);

    private final MathFunction function = new PositiveBranchFunction(log2, log3, log5, log10);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldCalculateForXGreaterThanOne() {
        double x = 2.0;
        double log5x = Math.log(x) / Math.log(5.0);
        double log10x = Math.log10(x);
        double log3x = Math.log(x) / Math.log(3.0);
        double log2x = Math.log(x) / Math.log(2.0);

        double expected =
                (((log5x - log10x) / log3x) * log3x) / Math.pow(log5x - log3x, 2)
                        + Math.pow(log2x, 3);

        assertClose(expected, function.calc(bd("2"), eps), 1e-6);
    }

    @Test
    void shouldCalculateForFractionalPositiveX() {
        double x = 0.5;
        double log5x = Math.log(x) / Math.log(5.0);
        double log10x = Math.log10(x);
        double log3x = Math.log(x) / Math.log(3.0);
        double log2x = Math.log(x) / Math.log(2.0);

        double expected =
                (((log5x - log10x) / log3x) * log3x) / Math.pow(log5x - log3x, 2)
                        + Math.pow(log2x, 3);

        assertClose(expected, function.calc(bd("0.5"), eps), 1e-6);
    }

    @Test
    void shouldThrowAtOneBecauseDenominatorBecomesZero() {
        assertThrows(ArithmeticException.class, () -> function.calc(BigDecimal.ONE, eps));
    }

    @Test
    void shouldThrowForNonPositiveX() {
        assertThrows(ArithmeticException.class, () -> function.calc(BigDecimal.ZERO, eps));
    }
}
