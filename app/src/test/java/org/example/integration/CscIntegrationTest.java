package org.example.integration;

import org.example.func.MathFunction;
import org.example.trig.Csc;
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

class CscIntegrationTest {

  @Test
  void shouldCallOnlySinAndCalculateCsc() {
    MathFunction sin = mock(MathFunction.class);
    Csc csc = new Csc(sin);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(sin.calc(x, eps)).thenReturn(new BigDecimal("0.25"));

    BigDecimal actual = csc.calc(x, eps);

    assertEquals(4.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(sin);
    inOrder.verify(sin).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(sin);
  }

  @Test
  void shouldCallOnlySinAndThrowWhenSinIsZero() {
    MathFunction sin = mock(MathFunction.class);
    Csc csc = new Csc(sin);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(sin.calc(x, eps)).thenReturn(BigDecimal.ZERO);

    assertThrows(ArithmeticException.class, () -> csc.calc(x, eps));

    InOrder inOrder = inOrder(sin);
    inOrder.verify(sin).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(sin);
  }
}
