package org.example.func;

import java.math.BigDecimal;

import org.example.util.BigDecimalUtils;
import org.example.util.MathConfig;

public class NegativeBranchFunction implements MathFunction {

  private final MathFunction csc;
  private final MathFunction sec;
  private final MathFunction tan;

  public NegativeBranchFunction(MathFunction csc, MathFunction sec, MathFunction tan) {
    this.csc = csc;
    this.sec = sec;
    this.tan = tan;
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    BigDecimal cscValue = csc.calc(x, eps);
    BigDecimal secValue = sec.calc(x, eps);
    BigDecimal tanValue = tan.calc(x, eps);

    BigDecimal inner = cscValue
        .multiply(secValue, MathConfig.MC)
        .subtract(tanValue, MathConfig.MC);

    return BigDecimalUtils.pow(inner, 3);
  }
}
