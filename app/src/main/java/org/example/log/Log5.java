package org.example.log;

import java.math.BigDecimal;

import org.example.func.MathFunction;

public class Log5 implements MathFunction {

  private final Log delegate;

  public Log5(MathFunction ln) {
    this.delegate = new Log(ln, BigDecimal.valueOf(5));
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    return delegate.calc(x, eps);
  }
}
