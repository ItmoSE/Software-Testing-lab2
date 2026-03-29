package org.example.log;

import java.math.BigDecimal;

import org.example.func.MathFunction;

public class Log2 implements MathFunction {

  private final Log delegate;

  public Log2(MathFunction ln) {
    this.delegate = new Log(ln, BigDecimal.valueOf(2));
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    return delegate.calc(x, eps);
  }
}
