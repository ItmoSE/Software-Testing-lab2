package org.example.trig;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class CscTest {

    private final MathFunction sin = new Sin();
    private final MathFunction csc = new Csc(sin);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldCalculatePositiveArgument() {
        assertClose(1.0 / Math.sin(0.5), csc.calc(bd("0.5"), eps), 1e-7);
    }

    @Test
    void shouldCalculateNegativeArgument() {
        assertClose(1.0 / Math.sin(-1.0), csc.calc(bd("-1.0"), eps), 1e-7);
    }

    @Test
    void shouldThrowAtZero() {
        assertThrows(
                ArithmeticException.class,
                () -> csc.calc(BigDecimal.ZERO, eps)
        );
    }

    @Test
    void shouldThrowAtPi() {
        assertThrows(
                ArithmeticException.class,
                () -> csc.calc(bd(String.valueOf(Math.PI)), eps)
        );
    }
}
