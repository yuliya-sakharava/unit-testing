package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class SubLongTest {

    private static Calculator calculator;

    @BeforeAll
    static void prepTest() {
        calculator = new Calculator();
        System.out.println("Starting SubLongTest class...");
    }

    @ParameterizedTest(name = "{0}")
    @CsvFileSource(resources = "/subLongData.csv")
    void testSubLong(String testName, long a, long b, long expected) {
        assertEquals(expected, calculator.sub(a, b));
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("SubLongTest class is finished.");
    }

}
