package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PowDoubleTest {
    Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting PowDoubleTest class...");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}")
    @CsvSource({
            "2.0, 3.0, 8.0",
            "2.0, -2.0, 0.25",
            "2.0, 2.9, 4.0",      // floor(2.9) = 2 => 2^2 = 4
            "-2.0, 3.1, -8.0",    // floor(3.1) = 3 => 2^3 = 8
            "0.0, 5.0, 0.0",
            "0.0, 0.0, 1.0",
            "10.0, 0.0, 1.0",
            "-2.0, 2.5, 4.0"      // floor(2.5) = 2 => -2^2 = 4
    })
    @DisplayName("Floor b and return a^b")
    public void testPowDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.pow(a, b));
    }

    @AfterAll
    static void afterAll() {
        System.out.println("PowDoubleTest class is finished.");
    }

}
