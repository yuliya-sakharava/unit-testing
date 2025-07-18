package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.tat.module4.Calculator;
import com.epam.tat.module4.Timeout;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CosDoubleTest {

    private Calculator calculator;

    @BeforeAll
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @Order(1)
    @DisplayName("Cosine of 0")
    void testCosZero() {
        assertEquals(1.0, calculator.cos(0.0));
    }

    @Test
    @Order(2)
    @DisplayName("Cosine of PI/3")
    void testCosPiOver3() {
        Timeout.sleep(5);
        assertEquals(0.5, calculator.cos(Math.PI / 3));
    }

    @Test
    @Order(3)
    @DisplayName("Cosine PI/2")
    void testCosPiOver2() {
        assertEquals(0.0, calculator.cos(Math.PI / 2));
    }

    @Test
    @Order(4)
    @DisplayName("Cosine PI")
    void testCosPi() {
        assertEquals(-1.0, calculator.cos(Math.PI));
    }

    @Test
    @Order(5)
    @DisplayName("Cosine 3PI/2")
    void testCos3PiOver2() {
        assertEquals(0.0, calculator.cos(Math.PI * 3 / 2));
    }

    @Test
    @Order(6)
    @DisplayName("Cosine 2PI")
    void testCos2Pi() {
        assertEquals(1.0, calculator.cos(Math.PI * 2));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("CosDoubleTest class is finished.");
    }

}
