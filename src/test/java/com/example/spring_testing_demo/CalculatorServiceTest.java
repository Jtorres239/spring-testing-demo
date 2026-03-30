package com.example.spring_testing_demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

// @ExtendWith tells JUnit to use Mockito for this test class
@ExtendWith(MockitoExtension.class)
class CalculatorServiceTest {

    // @Mock creates a fake version of Calculator
    // It doesn't do real math — we control what it returns
    @Mock
    Calculator calculator;

    // @InjectMocks creates a real CalculatorService
    // but automatically plugs in our fake Calculator above
    @InjectMocks
    CalculatorService calculatorService;

    @Test
    void testAdd() {
        // We tell the fake calculator: "when add(5,3) is called, return 8"
        // We're not testing Calculator here — we're testing Service behavior
        when(calculator.add(5, 3)).thenReturn(8);

        int result = calculatorService.add(5, 3);

        // Check the result is correct
        assertEquals(8, result);

        // Verify that the service actually called calculator.add once
        verify(calculator, times(1)).add(5, 3);
    }

    @Test
    void testSubtract() {
        when(calculator.subtract(5, 3)).thenReturn(2);
        assertEquals(2, calculatorService.subtract(5, 3));
        verify(calculator, times(1)).subtract(5, 3);
    }

    @Test
    void testMultiply() {
        when(calculator.multiply(5, 3)).thenReturn(15);
        assertEquals(15, calculatorService.multiply(5, 3));
        verify(calculator, times(1)).multiply(5, 3);
    }

    @Test
    void testDivide() {
        when(calculator.divide(6, 3)).thenReturn(2);
        assertEquals(2, calculatorService.divide(6, 3));
        verify(calculator, times(1)).divide(6, 3);
    }
}