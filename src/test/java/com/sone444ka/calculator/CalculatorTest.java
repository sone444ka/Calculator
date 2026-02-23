package com.sone444ka.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add_shouldReturnSum() {
        assertEquals(5.0, calculator.add(2.0, 3.0), 1e-9);
    }

    @Test
    void subtract_shouldReturnDifference() {
        assertEquals(-1.0, calculator.subtract(2.0, 3.0), 1e-9);
    }

    @Test
    void multiply_shouldReturnProduct() {
        assertEquals(6.0, calculator.multiply(2.0, 3.0), 1e-9);
    }

    @Test
    void divide_shouldReturnQuotient() {
        assertEquals(2.0, calculator.divide(6.0, 3.0), 1e-9);
    }

    @Test
    void divide_byZero_shouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0));
    }
}