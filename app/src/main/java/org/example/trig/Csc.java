package org.example.trig;

import static java.lang.String.format;

import java.math.BigDecimal;

import org.example.func.MathFunction;
import org.example.util.MathConfig;

public class Csc implements MathFunction {

  private final MathFunction sin;

  public Csc(MathFunction sin) {
    this.sin = sin;
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    BigDecimal s = sin.calc(x, eps);

    if (s.abs().compareTo(eps) < 0) {
      throw new ArithmeticException(format("У csc нет значения при x = %s", x));
    }

    return BigDecimal.ONE.divide(s, MathConfig.MC);
  }
}
