package org.example.integration;

import org.example.func.MathFunction;
import org.example.trig.Sec;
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

class SecIntegrationTest {

  @Test
  void shouldCallOnlyCosAndCalculateSec() {
    MathFunction cos = mock(MathFunction.class);
    Sec sec = new Sec(cos);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(cos.calc(x, eps)).thenReturn(new BigDecimal("0.5"));

    BigDecimal actual = sec.calc(x, eps);

    assertEquals(2.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(cos);
    inOrder.verify(cos).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(cos);
  }

  @Test
  void shouldCallOnlyCosAndThrowWhenCosIsZero() {
    MathFunction cos = mock(MathFunction.class);
    Sec sec = new Sec(cos);

    BigDecimal x = new BigDecimal("1.0");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(cos.calc(x, eps)).thenReturn(BigDecimal.ZERO);

    assertThrows(ArithmeticException.class, () -> sec.calc(x, eps));

    InOrder inOrder = inOrder(cos);
    inOrder.verify(cos).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(cos);
  }
}
