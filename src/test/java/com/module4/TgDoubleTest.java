package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TgDoubleTest {
    private Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting SqrtTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @Order(1)
    @DisplayName("Tangent of 0")
    void testTgZero() {
        assertEquals(0.0, calculator.tg(0.0), 1e-9);
    }

    @Test
    @Order(2)
    @DisplayName("Tangent of PI/6")
    void testTgPIOver6() {
        assertEquals(Math.sqrt(3) / 3, calculator.tg(Math.PI / 6), 1e-9);
    }

    @Test
    @Order(3)
    @DisplayName("Tangent of PI/4")
    void testTgPiOver4() {
        assertEquals(1.0, calculator.tg(Math.PI / 4));
    }

    @Test
    @Order(4)
    @DisplayName("Tangent of PI/2 should be Infinite or Undefined")
    void testTgPiOver2() {
        double expected = calculator.tg(Math.PI / 2);
        assertTrue(Double.isInfinite(expected) || Double.isNaN(expected),
                "Expected infinity or NaN, got: " + expected);
    }

    @Test
    @Order(5)
    @DisplayName("Tangent of PI")
    void testTgPi() {
        assertEquals(0.0, calculator.tg(Math.PI));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("SqrtTest class is finished.");
    }
}
