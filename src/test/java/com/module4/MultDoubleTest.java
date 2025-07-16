//() -> "Failed for inputs: " + a + " * " + b
//lambda expression, JUnit will call () -> ... only if the test fails

package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class MultDoubleTest {
    private Calculator calculator;

    @BeforeAll
    void beforeAll() {
        System.out.println("Starting MultDoubleTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}")
    @CsvSource({
            "2.5, 3.0, 7.0",            // 7.5 → 7.0
            "-2.5, 3.0, -8.0",          // -7.5 → -8.0
            "2.0, 3.0, 6.0",
            "0.0, 100.0, 0.0",
            "-0.0, -100.0, 0.0",
            "1e-308, 1e308, 0.0",
            "1.9, 1.9, 3.0",            // 3.61 → 3.0
            "-1.9, 1.9, -4.0"           // -3.61 → -4.0
    })
    @DisplayName("Parameterized test for mult(double, double)")
    void testMult(double a, double b, double expected) {
        double result = calculator.mult(a, b);
        assertEquals(expected, result, 0.000001,
                () -> "Failed for inputs: " + a + " * " + b);
    }

    @Test
    @DisplayName("Multiplication with NaN")
    void testMultWithNaN() {
        assertTrue(Double.isNaN(calculator.mult(Double.NaN, 5.0)));
        assertTrue(Double.isNaN(calculator.mult(5.0, Double.NaN)));
    }

    @Test
    @DisplayName("Multiplication with infinity")
    void testMultWithInfinity() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.mult(Double.POSITIVE_INFINITY, 2.0));
        assertEquals(Double.NEGATIVE_INFINITY, calculator.mult(Double.NEGATIVE_INFINITY, 2.0));
        assertEquals(Double.NEGATIVE_INFINITY, calculator.mult(Double.POSITIVE_INFINITY, -2.0));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("MultDoubleTest class is finished.");
    }
}
