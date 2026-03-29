package org.example.func;

import java.math.BigDecimal;

public interface MathFunction {
  BigDecimal calc(BigDecimal x, BigDecimal eps);
}
