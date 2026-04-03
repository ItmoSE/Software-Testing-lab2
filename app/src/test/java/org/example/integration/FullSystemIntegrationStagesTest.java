package org.example.integration;

import org.example.func.MathFunction;
import org.example.func.NegativeBranchFunction;
import org.example.func.PositiveBranchFunction;
import org.example.func.SystemFunction;
import org.example.log.Ln;
import org.example.log.Log10;
import org.example.log.Log2;
import org.example.log.Log3;
import org.example.log.Log5;
import org.example.trig.Cos;
import org.example.trig.Csc;
import org.example.trig.Sec;
import org.example.trig.Sin;
import org.example.trig.Tan;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.clearInvocations;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FullSystemIntegrationStagesTest {

  private static final BigDecimal EPS = MathConfig.DEFAULT_EPS;

  @Mock
  private MathFunction negativeBranch;

  @Mock
  private MathFunction positiveBranch;

  @Mock
  private MathFunction csc;

  @Mock
  private MathFunction sec;

  @Mock
  private MathFunction tan;

  @Mock
  private MathFunction log2;

  @Mock
  private MathFunction log3;

  @Mock
  private MathFunction log5;

  @Mock
  private MathFunction log10;

  @Test
  void shouldReturnCorrectValuesWhenWholeSystemUsesOnlyMocks() {
    SystemFunction systemFunction = new SystemFunction(negativeBranch, positiveBranch);

    BigDecimal negativeX = new BigDecimal("-1");
    BigDecimal zeroX = BigDecimal.ZERO;
    BigDecimal positiveX = new BigDecimal("2");

    when(negativeBranch.calc(negativeX, EPS)).thenReturn(new BigDecimal("123.456"));
    when(negativeBranch.calc(zeroX, EPS)).thenReturn(new BigDecimal("10"));
    when(positiveBranch.calc(positiveX, EPS)).thenReturn(new BigDecimal("789.123"));

    BigDecimal negativeActual = systemFunction.calc(negativeX, EPS);
    BigDecimal zeroActual = systemFunction.calc(zeroX, EPS);
    BigDecimal positiveActual = systemFunction.calc(positiveX, EPS);

    assertAll(
        () -> assertEquals(new BigDecimal("123.456"), negativeActual),
        () -> assertEquals(new BigDecimal("10"), zeroActual),
        () -> assertEquals(new BigDecimal("789.123"), positiveActual));

    InOrder inOrder = inOrder(negativeBranch, positiveBranch);
    inOrder.verify(negativeBranch).calc(negativeX, EPS);
    inOrder.verify(negativeBranch).calc(zeroX, EPS);
    inOrder.verify(positiveBranch).calc(positiveX, EPS);
    inOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(negativeBranch, positiveBranch);
  }

  @Test
  void shouldReturnCorrectValuesWhenSystemUsesRealBranchesButMockedLeafModules() {
    MathFunction realNegativeBranch = new NegativeBranchFunction(csc, sec, tan);
    MathFunction realPositiveBranch = new PositiveBranchFunction(log2, log3, log5, log10);
    MathFunction systemFunction = new SystemFunction(realNegativeBranch, realPositiveBranch);

    // Проверка отрицательной ветки: ((csc * sec) - tan)^3
    BigDecimal negativeX = new BigDecimal("-1");
    when(csc.calc(negativeX, EPS)).thenReturn(new BigDecimal("2"));
    when(sec.calc(negativeX, EPS)).thenReturn(new BigDecimal("3"));
    when(tan.calc(negativeX, EPS)).thenReturn(new BigDecimal("1"));

    BigDecimal negativeActual = systemFunction.calc(negativeX, EPS);

    assertEquals(125.0, negativeActual.doubleValue(), 1e-10);

    InOrder negativeOrder = inOrder(csc, sec, tan, log2, log3, log5, log10);
    negativeOrder.verify(csc).calc(negativeX, EPS);
    negativeOrder.verify(sec).calc(negativeX, EPS);
    negativeOrder.verify(tan).calc(negativeX, EPS);
    negativeOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(csc, sec, tan, log2, log3, log5, log10);

    clearInvocations(csc, sec, tan, log2, log3, log5, log10);

    // Проверка положительной ветки:
    // (((log5 - log10) / log3) * log3) / ((log5 - log3)^2) + (log2^3)
    BigDecimal positiveX = new BigDecimal("2");
    when(log2.calc(positiveX, EPS)).thenReturn(new BigDecimal("2"));
    when(log3.calc(positiveX, EPS)).thenReturn(new BigDecimal("4"));
    when(log5.calc(positiveX, EPS)).thenReturn(new BigDecimal("10"));
    when(log10.calc(positiveX, EPS)).thenReturn(new BigDecimal("6"));

    BigDecimal positiveActual = systemFunction.calc(positiveX, EPS);

    assertEquals(8.1111111111, positiveActual.doubleValue(), 1e-8);

    InOrder positiveOrder = inOrder(csc, sec, tan, log2, log3, log5, log10);
    positiveOrder.verify(log2).calc(positiveX, EPS);
    positiveOrder.verify(log3).calc(positiveX, EPS);
    positiveOrder.verify(log5).calc(positiveX, EPS);
    positiveOrder.verify(log10).calc(positiveX, EPS);
    positiveOrder.verifyNoMoreInteractions();

    verifyNoMoreInteractions(csc, sec, tan, log2, log3, log5, log10);
  }

  @Test
  void shouldReturnCorrectValuesWhenSystemUsesNoMocks() {
    MathFunction sin = new Sin();
    MathFunction cos = new Cos(sin);
    MathFunction tan = new Tan(sin, cos);
    MathFunction sec = new Sec(cos);
    MathFunction csc = new Csc(sin);

    MathFunction ln = new Ln();
    MathFunction log2 = new Log2(ln);
    MathFunction log3 = new Log3(ln);
    MathFunction log5 = new Log5(ln);
    MathFunction log10 = new Log10(ln);

    MathFunction negativeBranch = new NegativeBranchFunction(csc, sec, tan);
    MathFunction positiveBranch = new PositiveBranchFunction(log2, log3, log5, log10);
    MathFunction systemFunction = new SystemFunction(negativeBranch, positiveBranch);

    BigDecimal negativeX = new BigDecimal("-1");
    BigDecimal positiveX = new BigDecimal("2");

    BigDecimal negativeActual = systemFunction.calc(negativeX, EPS);
    BigDecimal positiveActual = systemFunction.calc(positiveX, EPS);

    double negativeExpected = Math.pow(
        (1.0 / Math.sin(-1.0)) * (1.0 / Math.cos(-1.0)) - Math.tan(-1.0),
        3);

    double log5x = Math.log(2.0) / Math.log(5.0);
    double log10x = Math.log10(2.0);
    double log3x = Math.log(2.0) / Math.log(3.0);
    double log2x = Math.log(2.0) / Math.log(2.0);

    double positiveExpected = (((log5x - log10x) / log3x) * log3x) / Math.pow(log5x - log3x, 2)
        + Math.pow(log2x, 3);

    assertAll(
        () -> assertEquals(negativeExpected, negativeActual.doubleValue(), 1e-6),
        () -> assertEquals(positiveExpected, positiveActual.doubleValue(), 1e-6));
  }
}
