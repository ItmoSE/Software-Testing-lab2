package org.example.integration;

import org.example.func.MathFunction;
import org.example.trig.Cos;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class CosIntegrationTest {

  @Test
  void shouldCalculateCosUsingOnlySinInCorrectOrder() {
    MathFunction sin = mock(MathFunction.class);
    Cos cos = new Cos(sin);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;
    BigDecimal expected = new BigDecimal("0.5403023059");

    // cos(x) = sin(pi/2 - x)
    when(sin.calc(org.mockito.ArgumentMatchers.any(BigDecimal.class), eq(eps))).thenReturn(expected);

    BigDecimal actual = cos.calc(x, eps);

    assertEquals(expected.doubleValue(), actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(sin);
    inOrder.verify(sin).calc(org.mockito.ArgumentMatchers.any(BigDecimal.class), eq(eps));
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(sin);
  }
}
