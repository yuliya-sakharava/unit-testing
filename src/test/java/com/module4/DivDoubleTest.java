package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class DivDoubleTest {

    private Calculator calculator;

    @BeforeAll
    void beforeAll() {
        System.out.println("Starting DivDoubleTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}")
    @CsvSource({
            "10.0, 2.0, 5.0",
            "-10.0, 2.0, -5.0",
            "10.0, -2.0, -5.0",
            "-10.0, -2.0, 5.0",
            "0.0, 5.0, 0.0"
    })
    void testDivDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.div(a, b));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("DivDoubleTest class is finished.");
    }
}
