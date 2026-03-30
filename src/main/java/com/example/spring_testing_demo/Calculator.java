package com.example.spring_testing_demo;

// This is a simple Calculator class with basic math operations.
// We will use this to demonstrate unit testing with JUnit 5.
import org.springframework.stereotype.Component;

@Component
public class Calculator {

    // Adds two numbers together
    public int add(int a, int b) {
        return a + b;
    }

    // Subtracts second number from first
    public int subtract(int a, int b) {
        return a - b;
    }

    // Multiplies two numbers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Divides first number by second
    // Throws an error if someone tries to divide by zero
    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero!");
        }
        return a / b;
    }
}