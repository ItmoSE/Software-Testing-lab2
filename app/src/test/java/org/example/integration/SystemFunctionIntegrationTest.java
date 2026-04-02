package org.example.integration;

import org.example.func.MathFunction;
import org.example.func.SystemFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class SystemFunctionIntegrationTest {

  @Test
  void shouldCallOnlyNegativeBranchWhenXIsNegative() {
    MathFunction negative = mock(MathFunction.class);
    MathFunction positive = mock(MathFunction.class);

    SystemFunction systemFunction = new SystemFunction(negative, positive);

    BigDecimal x = new BigDecimal("-1");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(negative.calc(x, eps)).thenReturn(new BigDecimal("123"));

    BigDecimal actual = systemFunction.calc(x, eps);

    assertEquals(123.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(negative, positive);
    inOrder.verify(negative).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(negative, positive);
  }

  @Test
  void shouldCallOnlyNegativeBranchWhenXIsZero() {
    MathFunction negative = mock(MathFunction.class);
    MathFunction positive = mock(MathFunction.class);

    SystemFunction systemFunction = new SystemFunction(negative, positive);

    BigDecimal x = BigDecimal.ZERO;
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(negative.calc(x, eps)).thenReturn(new BigDecimal("10"));

    BigDecimal actual = systemFunction.calc(x, eps);

    assertEquals(10.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(negative, positive);
    inOrder.verify(negative).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(negative, positive);
  }

  @Test
  void shouldCallOnlyPositiveBranchWhenXIsPositive() {
    MathFunction negative = mock(MathFunction.class);
    MathFunction positive = mock(MathFunction.class);

    SystemFunction systemFunction = new SystemFunction(negative, positive);

    BigDecimal x = new BigDecimal("2");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(positive.calc(x, eps)).thenReturn(new BigDecimal("456"));

    BigDecimal actual = systemFunction.calc(x, eps);

    assertEquals(456.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(negative, positive);
    inOrder.verify(positive).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(negative, positive);
  }
}
