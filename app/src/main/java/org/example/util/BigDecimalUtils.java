package org.example.util;

import java.math.BigDecimal;

public final class BigDecimalUtils {

  private BigDecimalUtils() {
  }

  public static BigDecimal pow(BigDecimal value, int exponent) {
    return value.pow(exponent, MathConfig.MC);
  }

  public static boolean isZero(BigDecimal value, BigDecimal eps) {
    return value.abs().compareTo(eps) < 0;
  }

  public static BigDecimal bd(String value) {
    return new BigDecimal(value, MathConfig.MC);
  }
}
