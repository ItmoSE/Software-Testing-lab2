package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

public final class TestMath {

    private TestMath() {
    }

    public static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }

    public static void assertClose(double expected, BigDecimal actual, double delta) {
        assertEquals(expected, actual.doubleValue(), delta);
    }

    public static void assertClose(double expected, double actual, double delta) {
        assertEquals(expected, actual, delta);
    }
}
