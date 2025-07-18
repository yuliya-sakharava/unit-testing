package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.epam.tat.module4.Calculator;
import com.epam.tat.module4.Timeout;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class DivLongTest {

    private Calculator calculator;

    @BeforeAll
    void setUp() {
        calculator = new Calculator();
        System.out.println("Starting DivLongTest class...");
    }

    @Test
    @DisplayName("Division with positive numbers")
    void testDivPositive() {
        Timeout.sleep(5);
        assertEquals(2L, calculator.div(10L, 5L));
    }

    @Test
    @DisplayName("Division with negative numerator")
    void testDivNegativeNumerator() {
        assertEquals(-2L, calculator.div(-10L, 5L));
    }

    @Test
    @DisplayName("Division with negative denominator")
    void testDivNegativeDenominator() {
        assertEquals(-2L, calculator.div(10L, -5L));
    }

    @Test
    @DisplayName("Division with both negative")
    void testDivBothNegative() {
        assertEquals(2L, calculator.div(-10L, -5L));
    }

    @Test
    @DisplayName("Division resulting in zero")
    void testDivResultZero() {
        assertEquals(0L, calculator.div(3L, 5L));
    }

    @Test
    @DisplayName("Division by one")
    void testDivByOne() {
        assertEquals(10L, calculator.div(10L, 1L));
    }

    @Test
    @DisplayName("Division by zero throws ArithmeticException")
    void testDivByZero() {
        ArithmeticException thrown = assertThrows(ArithmeticException.class, () -> {
            calculator.div(10L, 0L);
        });
        assertEquals("Attempt to divide by zero", thrown.getMessage());
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("DivLongTest class is finished.");
    }

}
