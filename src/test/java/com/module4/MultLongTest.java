//() -> "Failed for inputs: " + a + " * " + b
//lambda expression, JUnit will call () -> ... only if the test fails

package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MultLongTest {
    private Calculator calculator;

    @BeforeAll
    void beforeAll() {
        System.out.println("Starting MultLongTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}")
    @CsvSource({
            "3, 4, 12",
            "-3, 4, -12",
            "-5, -2, 10",
            "0, 100, 0",
            "9223372036854775807, 1, 9223372036854775807",
            "-9223372036854775808, 1, -9223372036854775808",
            "9223372036854775807, 0, 0",
            "1, 0, 0",
            "3037000499, 3037000499, 9223372030926249001"
    })
    @DisplayName("Parameterized test for mult(long, long)")
    void testMultLong(long a, long b, long expected) {
        assertEquals(expected, calculator.mult(a, b),
                () -> "Failed for inputs: " + a + " * " + b);
    }

    @AfterEach
    void tearDown(TestInfo testInfo) {
        System.out.println("Test method \"" + testInfo.getDisplayName() + "\" is completed.");
    }

    @AfterAll
    void afterAll() {
        System.out.println("MultLongTest class is finished.");
    }
}
