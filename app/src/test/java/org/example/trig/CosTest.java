package org.example.trig;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class CosTest {

    private final MathFunction sin = new Sin();
    private final MathFunction cos = new Cos(sin);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnOneAtZero() {
        assertClose(1.0, cos.calc(BigDecimal.ZERO, eps), 1e-7);
    }

    @Test
    void shouldCalculatePositiveArgument() {
        assertClose(Math.cos(0.5), cos.calc(bd("0.5"), eps), 1e-7);
    }

    @Test
    void shouldCalculateNegativeArgument() {
        assertClose(Math.cos(-1.0), cos.calc(bd("-1.0"), eps), 1e-7);
    }

    @Test
    void shouldCalculateAtPi() {
        assertClose(Math.cos(Math.PI), cos.calc(bd(String.valueOf(Math.PI)), eps), 1e-7);
    }
}
