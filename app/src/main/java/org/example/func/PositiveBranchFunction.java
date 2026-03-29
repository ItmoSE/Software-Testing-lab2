package org.example.func;

import java.math.BigDecimal;

import org.example.util.BigDecimalUtils;
import org.example.util.MathConfig;

public class PositiveBranchFunction implements MathFunction {

  private final MathFunction log2;
  private final MathFunction log3;
  private final MathFunction log5;
  private final MathFunction log10;

  public PositiveBranchFunction(MathFunction log2, MathFunction log3, MathFunction log5, MathFunction log10) {
    this.log2 = log2;
    this.log3 = log3;
    this.log5 = log5;
    this.log10 = log10;
  }

  @Override
  public BigDecimal calc(BigDecimal x, BigDecimal eps) {
    BigDecimal log2Value = log2.calc(x, eps);
    BigDecimal log3Value = log3.calc(x, eps);
    BigDecimal log5Value = log5.calc(x, eps);
    BigDecimal log10Value = log10.calc(x, eps);

    BigDecimal part1Numerator = log5Value.subtract(log10Value, MathConfig.MC);
    BigDecimal part1 = part1Numerator.divide(log3Value, MathConfig.MC);

    BigDecimal part2 = part1.multiply(log3Value, MathConfig.MC);

    BigDecimal part3Base = log5Value.subtract(log3Value, MathConfig.MC);
    BigDecimal part3 = BigDecimalUtils.pow(part3Base, 2);

    BigDecimal left = part2.divide(part3, MathConfig.MC);
    BigDecimal right = BigDecimalUtils.pow(log2Value, 3);

    return left.add(right, MathConfig.MC);
  }
}
