package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.tat.module4.Calculator;
import com.epam.tat.module4.Timeout;
import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SinDoubleTest {

    private Calculator calculator;

    @BeforeAll
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @Order(1)
    @DisplayName("Sinus of 0")
    void testSinZero() {
        assertEquals(0.0, calculator.sin(0.0), 1e-9);
    }

    @Test
    @Order(2)
    @DisplayName("Sinus of PI/6")
    void testSinPiOver6() {
        assertEquals(0.5, calculator.sin(Math.PI / 6), 1e-9);
    }

    @Test
    @Order(3)
    @DisplayName("Sinus of PI/4")
    void testSinPiOver4() {
        Timeout.sleep(4);
        assertEquals(Math.sqrt(2) / 2, calculator.sin(Math.PI / 4), 1e-9);
    }

    @Test
    @Order(4)
    @DisplayName("Sinus of PI/3")
    void testSinPiOver3() {
        assertEquals(Math.sqrt(3) / 2, calculator.sin(Math.PI / 3), 1e-9);
    }

    @Test
    @Order(5)
    @DisplayName("Sinus of PI/2")
    void testSinPiOver2() {
        assertEquals(1.0, calculator.sin(Math.PI / 2), 1e-9);
    }

    @Test
    @Order(6)
    @DisplayName("Sinus of PI")
    void testSinPi() {
        assertEquals(0.0, calculator.sin(Math.PI), 1e-9);
    }

    @Test
    @Order(7)
    @DisplayName("Sinus of 2PI")
    void testSin2Pi() {
        assertEquals(0.0, calculator.sin(Math.PI * 2), 1e-9);
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("SinDoubleTest class is finished.");
    }

}
