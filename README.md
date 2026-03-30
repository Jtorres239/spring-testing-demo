# Spring Testing Demo

A hands-on demo project for learning how to test Spring Boot applications
using JUnit 5, Mockito, and MockMvc.

## What You Will Learn
- How to write unit tests with JUnit 5
- How to mock dependencies with Mockito
- How to write integration tests with MockMvc

## Prerequisites
- Java 17
- Maven 3.x

## How to Run
1. Clone this repo:
   git clone https://github.com/Jtorres239/spring-testing-demo.git
2. Navigate into the project:
   cd spring-testing-demo
3. Run the tests:
   mvn test
4. Run the app:
   mvn spring-boot:run

## Project Structure
src/main/java/com/example/spring_testing_demo/
Calculator.java          → Simple math class
CalculatorService.java   → Business logic layer
CalculatorController.java → REST API endpoints

src/test/java/com/example/spring_testing_demo/
CalculatorTest.java           → Unit tests
CalculatorServiceTest.java    → Mockito mock tests
CalculatorControllerTest.java → Integration tests

## Mini Lab Activity
Your task after watching the presentation:
1. Clone this repo
2. Run the existing tests with: mvn test
3. Open CalculatorTest.java
4. Add one new test method that tests the subtract method
   with different numbers than what is already there
5. Run mvn test again and make sure it passes

## API Endpoints
Once the app is running you can test these in your browser:
- GET /calculator/add?a=5&b=3
- GET /calculator/subtract?a=5&b=3
- GET /calculator/multiply?a=5&b=3
- GET /calculator/divide?a=6&b=3

## Quiz Question
What annotation is used to create a fake object in Mockito?
a) @Fake
b) @Mock
c) @Spy
d) @Stub
Answer: b) @Mock