package org.example.trig;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class TanTest {

    private final MathFunction sin = new Sin();
    private final MathFunction cos = new Cos(sin);
    private final MathFunction tan = new Tan(sin, cos);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldReturnZeroAtZero() {
        assertClose(0.0, tan.calc(BigDecimal.ZERO, eps), 1e-8);
    }

    @Test
    void shouldCalculatePositiveArgument() {
        assertClose(Math.tan(0.5), tan.calc(bd("0.5"), eps), 1e-7);
    }

    @Test
    void shouldCalculateNegativeArgument() {
        assertClose(Math.tan(-1.0), tan.calc(bd("-1.0"), eps), 1e-7);
    }

    @Test
    void shouldThrowNearPiOverTwo() {
        assertThrows(
                ArithmeticException.class,
                () -> tan.calc(bd(String.valueOf(Math.PI / 2)), eps)
        );
    }
}
