package com.example.spring_testing_demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// This is a pure unit test — no Spring involved at all
// We are just testing the Calculator class methods directly
class CalculatorTest {

    // We create a Calculator object just like any normal Java object
    Calculator calculator = new Calculator();

    @Test
    void testAdd() {
        // Given: two numbers
        // When: we call add
        // Then: we expect the correct result
        assertEquals(8, calculator.add(5, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(2, calculator.subtract(5, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(15, calculator.multiply(5, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test
    void testDivideByZero() {
        // We expect this to throw an IllegalArgumentException
        // This is how you test that errors are handled correctly
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(5, 0);
        });
    }
}