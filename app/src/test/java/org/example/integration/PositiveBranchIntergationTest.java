package org.example.integration;

import org.example.func.MathFunction;
import org.example.func.PositiveBranchFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class PositiveBranchIntegrationTest {

  @Test
  void shouldCallLogModulesInCorrectOrder() {
    MathFunction log2 = mock(MathFunction.class);
    MathFunction log3 = mock(MathFunction.class);
    MathFunction log5 = mock(MathFunction.class);
    MathFunction log10 = mock(MathFunction.class);

    PositiveBranchFunction function = new PositiveBranchFunction(log2, log3, log5, log10);

    BigDecimal x = new BigDecimal("2");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(log2.calc(x, eps)).thenReturn(new BigDecimal("2"));
    when(log3.calc(x, eps)).thenReturn(new BigDecimal("4"));
    when(log5.calc(x, eps)).thenReturn(new BigDecimal("10"));
    when(log10.calc(x, eps)).thenReturn(new BigDecimal("6"));

    BigDecimal actual = function.calc(x, eps);

    // (((10 - 6) / 4) * 4) / ((10 - 4)^2) + 2^3 = 8.111111...
    assertEquals(8.1111111111, actual.doubleValue(), 1e-8);

    // В текущей реализации сначала читаются все значения в порядке: log2, log3,
    // log5, log10
    InOrder inOrder = inOrder(log2, log3, log5, log10);
    inOrder.verify(log2).calc(x, eps);
    inOrder.verify(log3).calc(x, eps);
    inOrder.verify(log5).calc(x, eps);
    inOrder.verify(log10).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(log2, log3, log5, log10);
  }
}
