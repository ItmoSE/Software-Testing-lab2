package org.example.integration;

import org.example.func.MathFunction;
import org.example.log.Log10;
import org.example.log.Log2;
import org.example.log.Log3;
import org.example.log.Log5;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.mockito.InOrder;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

class LogModulesIntegrationTest {

  @Test
  void log2ShouldCallLnForArgumentThenForBaseInCorrectOrder() {
    MathFunction ln = mock(MathFunction.class);
    Log2 log2 = new Log2(ln);

    BigDecimal x = new BigDecimal("8");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(ln.calc(x, eps)).thenReturn(new BigDecimal("2.0794415416798357"));
    when(ln.calc(BigDecimal.valueOf(2), eps)).thenReturn(new BigDecimal("0.6931471805599453"));

    BigDecimal actual = log2.calc(x, eps);

    assertEquals(3.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(ln);
    inOrder.verify(ln).calc(x, eps);
    inOrder.verify(ln).calc(BigDecimal.valueOf(2), eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(ln);
  }

  @Test
  void log3ShouldCallLnForArgumentThenForBaseInCorrectOrder() {
    MathFunction ln = mock(MathFunction.class);
    Log3 log3 = new Log3(ln);

    BigDecimal x = new BigDecimal("9");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(ln.calc(x, eps)).thenReturn(new BigDecimal("2.1972245773362196"));
    when(ln.calc(BigDecimal.valueOf(3), eps)).thenReturn(new BigDecimal("1.0986122886681098"));

    BigDecimal actual = log3.calc(x, eps);

    assertEquals(2.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(ln);
    inOrder.verify(ln).calc(x, eps);
    inOrder.verify(ln).calc(BigDecimal.valueOf(3), eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(ln);
  }

  @Test
  void log5ShouldCallLnForArgumentThenForBaseInCorrectOrder() {
    MathFunction ln = mock(MathFunction.class);
    Log5 log5 = new Log5(ln);

    BigDecimal x = new BigDecimal("25");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(ln.calc(x, eps)).thenReturn(new BigDecimal("3.2188758248682006"));
    when(ln.calc(BigDecimal.valueOf(5), eps)).thenReturn(new BigDecimal("1.6094379124341003"));

    BigDecimal actual = log5.calc(x, eps);

    assertEquals(2.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(ln);
    inOrder.verify(ln).calc(x, eps);
    inOrder.verify(ln).calc(BigDecimal.valueOf(5), eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(ln);
  }

  @Test
  void log10ShouldCallLnForArgumentThenForBaseInCorrectOrder() {
    MathFunction ln = mock(MathFunction.class);
    Log10 log10 = new Log10(ln);

    BigDecimal x = new BigDecimal("100");
    BigDecimal eps = MathConfig.DEFAULT_EPS;

    when(ln.calc(x, eps)).thenReturn(new BigDecimal("4.605170185988092"));
    when(ln.calc(BigDecimal.TEN, eps)).thenReturn(new BigDecimal("2.302585092994046"));

    BigDecimal actual = log10.calc(x, eps);

    assertEquals(2.0, actual.doubleValue(), 1e-10);

    InOrder inOrder = inOrder(ln);
    inOrder.verify(ln).calc(x, eps);
    inOrder.verify(ln).calc(BigDecimal.TEN, eps);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(ln);
  }
}
