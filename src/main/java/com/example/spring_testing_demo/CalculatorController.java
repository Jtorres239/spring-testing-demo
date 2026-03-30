package com.example.spring_testing_demo;

import org.springframework.web.bind.annotation.*;

// @RestController tells Spring this class handles HTTP requests
// and automatically returns data as JSON
@RestController
@RequestMapping("/calculator")
public class CalculatorController {

    // Spring automatically injects the service here
    // We don't create it manually — Spring handles that for us
    private final CalculatorService calculatorService;

    public CalculatorController(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    // GET /calculator/add?a=5&b=3 → returns 8
    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return calculatorService.add(a, b);
    }

    // GET /calculator/subtract?a=5&b=3 → returns 2
    @GetMapping("/subtract")
    public int subtract(@RequestParam int a, @RequestParam int b) {
        return calculatorService.subtract(a, b);
    }

    // GET /calculator/multiply?a=5&b=3 → returns 15
    @GetMapping("/multiply")
    public int multiply(@RequestParam int a, @RequestParam int b) {
        return calculatorService.multiply(a, b);
    }

    // GET /calculator/divide?a=6&b=3 → returns 2
    @GetMapping("/divide")
    public int divide(@RequestParam int a, @RequestParam int b) {
        return calculatorService.divide(a, b);
    }
}