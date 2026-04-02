package org.example.integration;

import org.example.func.MathFunction;
import org.example.func.NegativeBranchFunction;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class NegativeBranchIntegrationTest {

  @Test
  void shouldCallCscThenSecThenTanInCorrectOrder() {
    MathFunction csc = mock(MathFunction.class);
    MathFunction sec = mock(MathFunction.class);
    MathFunction tan = mock(MathFunction.class);

    NegativeBranchFunction function = new NegativeBranchFunction(csc, sec, tan);

    BigDecimal x = new BigDecimal("-1");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(csc.calc(x, eps)).thenReturn(new BigDecimal("2"));
    when(sec.calc(x, eps)).thenReturn(new BigDecimal("3"));
    when(tan.calc(x, eps)).thenReturn(new BigDecimal("1"));

    BigDecimal actual = function.calc(x, eps);

    assertEquals(125.0, actual.doubleValue(), 1e-10); // (2 * 3 - 1)^3

    // Порядок должен соответствовать структуре вычисления в методе calc()
    InOrder inOrder = inOrder(csc, sec, tan);
    inOrder.verify(csc).calc(x, eps);
    inOrder.verify(sec).calc(x, eps);
    inOrder.verify(tan).calc(x, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(csc, sec, tan);
  }
}
