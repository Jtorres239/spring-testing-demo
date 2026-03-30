package com.example.spring_testing_demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @SpringBootTest boots up the full Spring application for testing
// This is an integration test — everything runs together
@SpringBootTest
@AutoConfigureMockMvc
class CalculatorControllerTest {

    // MockMvc lets us simulate HTTP requests without a real browser
    // Think of it as a fake Postman built into your test
    @Autowired
    MockMvc mockMvc;

    @Test
    void testAddEndpoint() throws Exception {
        // Simulate GET /calculator/add?a=5&b=3
        // and check that the response is 200 OK and the result is 8
        mockMvc.perform(get("/calculator/add")
                        .param("a", "5")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("8"));
    }

    @Test
    void testSubtractEndpoint() throws Exception {
        mockMvc.perform(get("/calculator/subtract")
                        .param("a", "5")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("2"));
    }

    @Test
    void testMultiplyEndpoint() throws Exception {
        mockMvc.perform(get("/calculator/multiply")
                        .param("a", "5")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("15"));
    }

    @Test
    void testDivideEndpoint() throws Exception {
        mockMvc.perform(get("/calculator/divide")
                        .param("a", "6")
                        .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("2"));
    }
}