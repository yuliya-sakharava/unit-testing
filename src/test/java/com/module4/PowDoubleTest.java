package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PowDoubleTest {

    static Calculator calculator;

    @BeforeAll
    static void setUp() {
        calculator = new Calculator();
        System.out.println("Starting PowDoubleTest class...");
    }

    @ParameterizedTest(name = "{index} => a={0}, b={1}, expected={2}")
    @CsvSource({
            "2.0, 3.0, 8.0",
            "2.0, -2.0, 0.25",
            "2.0, 2.9, 4.0",
            "-2.0, 3.1, -8.0",
            "0.0, 5.0, 0.0",
            "0.0, 0.0, 1.0",
            "10.0, 0.0, 1.0",
            "-2.0, 2.5, 4.0"
    })
    @DisplayName("Floor b and return a^b")
    void testPowDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.pow(a, b));
    }

    @AfterAll
    static void afterAll() {
        System.out.println("PowDoubleTest class is finished.");
    }

}
