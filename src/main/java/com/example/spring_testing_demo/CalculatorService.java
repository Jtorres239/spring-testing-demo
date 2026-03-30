package com.example.spring_testing_demo;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    private final Calculator calculator;

    // Instead of creating Calculator ourselves,
    // we let Spring inject it through the constructor
    public CalculatorService(Calculator calculator) {
        this.calculator = calculator;
    }

    public int add(int a, int b) {
        return calculator.add(a, b);
    }

    public int subtract(int a, int b) {
        return calculator.subtract(a, b);
    }

    public int multiply(int a, int b) {
        return calculator.multiply(a, b);
    }

    public int divide(int a, int b) {
        return calculator.divide(a, b);
    }
}