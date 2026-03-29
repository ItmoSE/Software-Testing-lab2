package org.example.log;

import java.math.BigDecimal;

import org.example.func.MathFunction;

public class Log10 implements MathFunction {

  private final Log delegate;

  public Log10(MathFunction ln) {
    this.delegate = new Log(ln, BigDecimal.TEN);
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    return delegate.calc(x, eps);
  }
}
