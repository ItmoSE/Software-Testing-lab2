package org.example.trig;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;

public class Cos implements MathFunction {

    private final MathFunction sin;

    private static final BigDecimal HALF_PI = new BigDecimal(Math.PI / 2, MathConfig.MC);

    public Cos(MathFunction sin) {
        this.sin = sin;
    }

    @Override
    public BigDecimal calc(BigDecimal x, BigDecimal eps) {
        return sin.calc(HALF_PI.subtract(x), eps);
    }
}
