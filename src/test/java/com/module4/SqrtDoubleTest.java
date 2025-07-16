package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SqrtDoubleTest {

    private Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting SqrtDoubleTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Sqrt of positive number")
    void testSqrtPositive() {
        assertEquals(3.0, calculator.sqrt(9.0), 1e-9);
    }

    @Test
    @DisplayName("Sqrt of negative number (abs applied)")
    void testSqrtNegative() {
        assertEquals(4.0, calculator.sqrt(-16.0), 1e-9); // √|−16| = √16 = 4
    }

    @Test
    @DisplayName("Sqrt of zero")
    void testSqrtZero() {
        assertEquals(0.0, calculator.sqrt(0.0), 1e-9);
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("SqrtDoubleTest class is finished.");
    }
}
