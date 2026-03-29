package org.example.log;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class Log3Test {

    private final MathFunction log3 = new Log3(new Ln());
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtOne() {
        assertClose(0.0, log3.calc(BigDecimal.ONE, eps), 1e-8);
    }

    @Test
    void shouldCalculatePowerOfThree() {
        assertClose(2.0, log3.calc(bd("9"), eps), 1e-7);
    }

    @Test
    void shouldCalculateRegularValue() {
        assertClose(Math.log(2.0) / Math.log(3.0), log3.calc(bd("2"), eps), 1e-7);
    }

    @Test
    void shouldThrowForNegativeArgument() {
        assertThrows(ArithmeticException.class, () -> log3.calc(bd("-3"), eps));
    }
}
