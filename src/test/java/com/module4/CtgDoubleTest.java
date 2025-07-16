package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CtgDoubleTest {
    private Calculator calculator;

    @BeforeAll
    void beforeAll() {
        System.out.println("Starting CtgDoubleTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @Order(2)
    @DisplayName("Cotangent of PI/4")
    void testCtgPiOver4() {
        assertEquals(1.0, calculator.ctg(Math.PI / 4), 1e-9);
    }

    @Test
    @Order(3)
    @DisplayName("Cotangent of PI/3")
    void testCtgPiOver3() {
        assertEquals(Math.sqrt(3) / 3, calculator.ctg(Math.PI / 3), 1e-9);
    }

    @Test
    @Order(4)
    @DisplayName("Cotangent of PI/2")
    void testCtgPiOver2() {
        assertEquals(0.0, calculator.ctg(Math.PI / 2), 1e-9);
    }

    @Test
    @Order(1)
    @DisplayName("Cotangent of 0 - should be Infinity")
    void testCtgZero() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.ctg(0.0));
    }

    @Test
    @Order(5)
    @DisplayName("Cotangent of PI - should be Infinity")
    void testCtgPi() {
        assertEquals(Double.NEGATIVE_INFINITY, calculator.ctg(Math.PI));
    }


    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("CtgDoubleTest class is finished.");
    }
}
