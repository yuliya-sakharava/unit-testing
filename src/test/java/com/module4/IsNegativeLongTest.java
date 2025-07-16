package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class IsNegativeLongTest {
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Negative number returns true")
    void testNegativeValue() {
        assertTrue(calculator.isNegative(-1L));
    }

    @Test
    @DisplayName("Zero returns false")
    void testZeroValue() {
        assertFalse(calculator.isNegative(0L));
    }

    @Test
    @DisplayName("Positive number returns false")
    void testPositiveValue() {
        assertFalse(calculator.isNegative(42L));
    }

    @Test
    @DisplayName("Long.MIN_VALUE is negative")
    void testMinValue() {
        assertTrue(calculator.isNegative(Long.MIN_VALUE));
    }

    @Test
    @DisplayName("Long.MAX_VALUE is not negative")
    void testMaxValue() {
        assertFalse(calculator.isNegative(Long.MAX_VALUE));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test \"" + testInfo.getDisplayName() + "\" is completed.");
    }
}
