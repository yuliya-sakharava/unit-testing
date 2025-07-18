package com.module4;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class SumLongTest {

    private static Calculator calculator;

    @BeforeAll
    static void prepTest() {
        calculator = new Calculator();
        System.out.println("Starting SumLongTest class...");
    }

    @ParameterizedTest(name = "{0}")
    @CsvFileSource(resources = "/sumLongData.csv")
    void testSumLong(String testName, long a, long b, long expected) {
        assertEquals(expected, calculator.sum(a, b));
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("SumLongTest class is finished.");
    }

}
