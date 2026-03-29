package org.example.trig;

import static java.lang.String.format;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;

public class Sec implements MathFunction {

  private final MathFunction cos;

  public Sec(MathFunction cos) {
    this.cos = cos;
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    var c = cos.calc(x, eps);

    if (c.abs().compareTo(eps) < 0) {
      throw new ArithmeticException(format("У sec нет значения при x = %s", x));
    }

    return BigDecimal.ONE.divide(c, MathConfig.MC);
  }
}
