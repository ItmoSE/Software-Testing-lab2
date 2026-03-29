package org.example.trig;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class SecTest {

    private final MathFunction sin = new Sin();
    private final MathFunction cos = new Cos(sin);
    private final MathFunction sec = new Sec(cos);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnOneAtZero() {
        assertClose(1.0, sec.calc(BigDecimal.ZERO, eps), 1e-7);
    }

    @Test
    void shouldCalculatePositiveArgument() {
        assertClose(1.0 / Math.cos(0.5), sec.calc(bd("0.5"), eps), 1e-7);
    }

    @Test
    void shouldCalculateNegativeArgument() {
        assertClose(1.0 / Math.cos(-1.0), sec.calc(bd("-1.0"), eps), 1e-7);
    }

    @Test
    void shouldThrowNearPiOverTwo() {
        assertThrows(
                ArithmeticException.class,
                () -> sec.calc(bd(String.valueOf(Math.PI / 2)), eps)
        );
    }
}
