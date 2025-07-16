package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class IsPositiveLongTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Positive number returns true")
    void testPositiveValue() {
        assertTrue(calculator.isPositive(10L));
    }

    @Test
    @DisplayName("Negative number returns false")
    void testNegativeValue() {
        assertFalse(calculator.isPositive(-5L));
    }

    @Test
    @DisplayName("Zero returns false")
    void testZeroValue() {
        assertFalse(calculator.isPositive(0L));
    }

    @Test
    @DisplayName("Long.MAX_VALUE is positive")
    void testMaxValue() {
        assertTrue(calculator.isPositive(Long.MAX_VALUE));
    }

    @Test
    @DisplayName("Long.MIN_VALUE is negative")
    void testMinValue() {
        assertFalse(calculator.isPositive(Long.MIN_VALUE));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test \"" + testInfo.getDisplayName() + "\" is completed.");
    }
}
