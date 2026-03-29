package org.example.util;

import java.math.MathContext;
import java.math.RoundingMode;
import java.math.BigDecimal;

public final class MathConfig {

  public static final MathContext MC = new MathContext(34, RoundingMode.HALF_UP);
  public static final BigDecimal DEFAULT_EPS = new BigDecimal("0.0000000001");

  private MathConfig() {
  }
}
