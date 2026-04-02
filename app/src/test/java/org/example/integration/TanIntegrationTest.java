package org.example.integration;

import org.example.func.MathFunction;
import org.example.trig.Tan;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class TanIntegrationTest {

  @Test
  void shouldCallCosThenSinAndCalculateTan() {
    MathFunction sin = mock(MathFunction.class);
    MathFunction cos = mock(MathFunction.class);
    Tan tan = new Tan(sin, cos);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(cos.calc(x, eps)).thenReturn(new BigDecimal("0.54"));
    when(sin.calc(x, eps)).thenReturn(new BigDecimal("0.84"));

    BigDecimal actual = tan.calc(x, eps);

    assertEquals(0.84 / 0.54, actual.doubleValue(), 1e-10);

    // В текущей реализации сначала проверяется cos, затем вычисляется sin
    InOrder inOrder = inOrder(cos, sin);
    inOrder.verify(cos).calc(x, eps);
    inOrder.verify(sin).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(cos, sin);
  }

  @Test
  void shouldCallOnlyCosAndThrowWhenCosIsZero() {
    MathFunction sin = mock(MathFunction.class);
    MathFunction cos = mock(MathFunction.class);
    Tan tan = new Tan(sin, cos);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(cos.calc(x, eps)).thenReturn(BigDecimal.ZERO);

    assertThrows(ArithmeticException.class, () -> tan.calc(x, eps));

    InOrder inOrder = inOrder(cos, sin);
    inOrder.verify(cos).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(cos, sin);
  }
}
