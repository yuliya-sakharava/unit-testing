package com.module4;

import com.epam.tat.module4.Calculator;
import com.epam.tat.module4.Timeout;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Execution(ExecutionMode.CONCURRENT)
public class SumDoubleTest {

    private Calculator calculator = new Calculator();

    @BeforeAll
    static void prepTest() {
        System.out.println("\uD83D\uDD25\uD83D\uDD25\uD83D\uDD25 Starting SumDoubleTest class...");
    }

    @BeforeEach
    void init() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Sum of the positive doubles")
    void testSumPositiveNumbers() {
        Timeout.sleep(4);
        assertEquals(8.0, calculator.sum(5.0, 3.0));
    }

    @Test
    @DisplayName("Sum of the Positive and negative doubles")
    void testSumPositiveAndNegative() {
        Timeout.sleep(2);
        assertEquals(5.0, calculator.sum(7.0, -2.0));
    }

    @Test
    @DisplayName("Sum of the negative doubles")
    void testSumNegativeNumbers() {
        Timeout.sleep(3);
        assertEquals(-6.0, calculator.sum(-4.5, -1.5));
    }

    @Test
    @DisplayName("Sum of the Zeros")
    void testSumZeros() {
        assertEquals(0.0, calculator.sum(0.0, 0.0));
    }

    @Test
    @DisplayName("Sum of Zero and positive double")
    void testSumZeroAndPositive() {
        assertEquals(9.7, calculator.sum(0.0, 9.7));
    }

    @Test
    @DisplayName("Sum of the Large numbers doubles")
    void testSumLargeNumbers() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.sum(1e308, 1e308));
    }

    @Test
    @DisplayName("Sum of the Small numbers doubles")
    void testSumSmallNumbers() {
        assertEquals(2e-308, calculator.sum(1e-308, 1e-308));
    }

    @Test
    @DisplayName("Sum of the Small and Large doubles")
    void testSumMixedLargeOpposite() {
        assertEquals(0.0, calculator.sum(-1e308, 1e308));
    }

    @Test
    @DisplayName("Sum of the NaNs doubles")
    void testSumWithNaN() {
        assertTrue(Double.isNaN(calculator.sum(Double.NaN, 5.0)));
    }

    @Test
    @DisplayName("Sum of the positive infinity and positive double")
    void testSumWithPositiveInfinity() {
        assertEquals(Double.POSITIVE_INFINITY, calculator.sum(Double.POSITIVE_INFINITY, 10.0));
    }

    @Test
    @DisplayName("Sum of the negative infinity and negative double")
    void testSumWithNegativeInfinity() {
        assertEquals(Double.NEGATIVE_INFINITY, calculator.sum(Double.NEGATIVE_INFINITY, -10.0));
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void tearDownAll() {
        calculator = null;
        System.out.println("\uD83D\uDD25\uD83D\uDD25\uD83D\uDD25 SumDoubleTest class is finished.");
    }
}
