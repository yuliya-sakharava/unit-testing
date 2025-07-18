package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.epam.tat.module4.Calculator;
import com.epam.tat.module4.Timeout;
import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SubDoubleTest {

    private static Calculator calculator;

    @BeforeAll
    static void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Subtraction of two positive doubles")
    @Order(1)
    void testSubPositive() {
        assertEquals(2.0, calculator.sub(5.0, 3.0));
    }

    @Test
    @DisplayName("Subtraction of positive and negative doubles")
    @Order(2)
    void testSubPositiveNegative() {
        Timeout.sleep(4);
        assertEquals(9.0, calculator.sub(5.0, -4.0));
    }

    @Test
    @DisplayName("Subtraction of two negative doubles")
    @Order(3)
    void testSubNegative() {
        Timeout.sleep(5);
        assertEquals(-1.5, calculator.sub(-3.0, -1.5));
    }

    @Test
    @DisplayName("Subtraction resulting in zero")
    @Order(4)
    void testSubToZero() {
        assertEquals(0.0, calculator.sub(4.0, 4.0));
    }

    @Test
    @DisplayName("Subtraction of zero and double")
    @Order(5)
    void testSubZeroAndPositive() {
        Timeout.sleep(3);
        assertEquals(-3.5, calculator.sub(0.0, 3.5));
    }

    @Test
    @DisplayName("Subtraction of very small doubles")
    @Order(6)
    void testSubSmallDoubles() {
        assertEquals(0.0, calculator.sub(1e-308, 1e-308));
    }

    @Test
    @DisplayName("Subtraction of large doubles")
    @Order(7)
    void testSubLargeDoubles() {
        assertEquals(0.0, calculator.sub(1e308, 1e308));
    }

    @Test
    @DisplayName("Subtraction with NaN")
    @Order(8)
    void testSubWithNaN() {
        assertTrue(Double.isNaN(calculator.sub(Double.NaN, 5.0)));
    }

    @Test
    @DisplayName("Subtraction with positive infinity")
    @Order(9)
    void testSubWithPositiveInfinity() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.sub(Double.POSITIVE_INFINITY, 10.0));
    }

    @Test
    @DisplayName("Subtraction with negative infinity")
    @Order(10)
    void testSubWithNegativeInfinity() {
        assertEquals(Double.NEGATIVE_INFINITY, calculator.sub(Double.NEGATIVE_INFINITY, 10.0));
    }

    @AfterAll
    static void afterAll() {
        System.out.println("SubDoubleTest class is finished.");
    }

}
