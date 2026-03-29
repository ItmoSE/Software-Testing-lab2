package org.example.log;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class Log2Test {

    private final MathFunction log2 = new Log2(new Ln());
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtOne() {
        assertClose(0.0, log2.calc(BigDecimal.ONE, eps), 1e-8);
    }

    @Test
    void shouldCalculatePowerOfTwo() {
        assertClose(3.0, log2.calc(bd("8"), eps), 1e-7);
    }

    @Test
    void shouldCalculateFraction() {
        assertClose(Math.log(0.5) / Math.log(2.0), log2.calc(bd("0.5"), eps), 1e-7);
    }

    @Test
    void shouldThrowForNonPositiveArgument() {
        assertThrows(ArithmeticException.class, () -> log2.calc(BigDecimal.ZERO, eps));
    }
}
