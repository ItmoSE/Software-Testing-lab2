package org.example.trig;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class SinTest {

    private final MathFunction sin = new Sin();
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtZero() {
        assertClose(0.0, sin.calc(BigDecimal.ZERO, eps), 1e-8);
    }

    @Test
    void shouldCalculatePositiveArgument() {
        assertClose(Math.sin(0.5), sin.calc(bd("0.5"), eps), 1e-8);
    }

    @Test
    void shouldCalculateNegativeArgument() {
        assertClose(Math.sin(-1.0), sin.calc(bd("-1.0"), eps), 1e-8);
    }

    @Test
    void shouldCalculateAtPiOverTwo() {
        assertClose(Math.sin(Math.PI / 2), sin.calc(bd(String.valueOf(Math.PI / 2)), eps), 1e-7);
    }

    @Test
    void shouldCalculateAtMinusPi() {
        assertClose(Math.sin(-Math.PI), sin.calc(bd(String.valueOf(-Math.PI)), eps), 1e-7);
    }
}
