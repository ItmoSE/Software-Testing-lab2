package org.example.func;

import java.math.BigDecimal;

public class SystemFunction implements MathFunction {

  private final MathFunction negativeBranchFunction;
  private final MathFunction positiveBranchFunction;

  public SystemFunction(MathFunction negativeBranchFunction, MathFunction positiveBranchFunction) {
    this.negativeBranchFunction = negativeBranchFunction;
    this.positiveBranchFunction = positiveBranchFunction;
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    if (x.compareTo(BigDecimal.ZERO) <= 0) {
      return negativeBranchFunction.calc(x, eps);
    }
    return positiveBranchFunction.calc(x, eps);
  }
}
