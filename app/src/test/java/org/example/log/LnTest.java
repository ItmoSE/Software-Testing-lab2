package org.example.log;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class LnTest {

    private final MathFunction ln = new Ln();
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtOne() {
        assertClose(0.0, ln.calc(BigDecimal.ONE, eps), 1e-8);
    }

    @Test
    void shouldCalculateForArgumentGreaterThanOne() {
        assertClose(Math.log(2.0), ln.calc(bd("2"), eps), 1e-8);
    }

    @Test
    void shouldCalculateForArgumentBetweenZeroAndOne() {
        assertClose(Math.log(0.5), ln.calc(bd("0.5"), eps), 1e-8);
    }

    @Test
    void shouldThrowAtZero() {
        assertThrows(ArithmeticException.class, () -> ln.calc(BigDecimal.ZERO, eps));
    }

    @Test
    void shouldThrowForNegativeArgument() {
        assertThrows(ArithmeticException.class, () -> ln.calc(bd("-1"), eps));
    }
}
