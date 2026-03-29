package org.example.func;

import static org.example.TestMath.assertClose;
import static org.example.TestMath.bd;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.example.trig.Cos;
import org.example.trig.Csc;
import org.example.trig.Sec;
import org.example.trig.Sin;
import org.example.trig.Tan;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class NegativeBranchFunctionTest {

    private final MathFunction sin = new Sin();
    private final MathFunction cos = new Cos(sin);
    private final MathFunction tan = new Tan(sin, cos);
    private final MathFunction sec = new Sec(cos);
    private final MathFunction csc = new Csc(sin);

    private final MathFunction function = new NegativeBranchFunction(csc, sec, tan);
    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void shouldCalculateForNegativeX() {
        double x = -1.0;
        double expected = Math.pow((1.0 / Math.sin(x)) * (1.0 / Math.cos(x)) - Math.tan(x), 3);

        assertClose(expected, function.calc(bd("-1"), eps), 1e-6);
    }

    @Test
    void shouldCalculateForAnotherNegativeX() {
        double x = -0.5;
        double expected = Math.pow((1.0 / Math.sin(x)) * (1.0 / Math.cos(x)) - Math.tan(x), 3);

        assertClose(expected, function.calc(bd("-0.5"), eps), 1e-6);
    }

    @Test
    void shouldThrowAtZeroBecauseCscUndefined() {
        assertThrows(ArithmeticException.class, () -> function.calc(BigDecimal.ZERO, eps));
    }
}
