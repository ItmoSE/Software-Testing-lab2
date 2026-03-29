package org.example.log;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class Log5Test {

    private final MathFunction log5 = new Log5(new Ln());
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtOne() {
        assertClose(0.0, log5.calc(BigDecimal.ONE, eps), 1e-8);
    }

    @Test
    void shouldCalculatePowerOfFive() {
        assertClose(2.0, log5.calc(bd("25"), eps), 1e-7);
    }

    @Test
    void shouldCalculateRegularValue() {
        assertClose(Math.log(2.0) / Math.log(5.0), log5.calc(bd("2"), eps), 1e-7);
    }

    @Test
    void shouldThrowForZero() {
        assertThrows(ArithmeticException.class, () -> log5.calc(BigDecimal.ZERO, eps));
    }
}
