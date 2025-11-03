package com.sessiona;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void testSum() {
        int result = calculator.sum(5, 3);
        assertEquals(8, result, "5 + 3 = 8");
    }

    @Test
    void testSubstract() {
        int result = calculator.substract(10, 4);
        assertEquals(6, result, "10 - 4 = 6");
    }

    @Test
    void testMultiply() {
        int result = calculator.multiply(7, 6);
        assertEquals(42, result, "7 * 6 = 42");
    }

    @Test
    void testDivideNormal() {
        int result = calculator.divide(20, 4);
        assertEquals(5, result, "20 / 4 = 5");
    }

    @Test
    void testDivideByZero() {
        int result = calculator.divide(10, 0);
        assertEquals(-1, result, "Divide by 0 = -1");
    }
}
