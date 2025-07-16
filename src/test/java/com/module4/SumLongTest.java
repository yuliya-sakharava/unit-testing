package com.module4;

import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumLongTest {

    private Calculator calculator;

    @BeforeAll
    static void prepTest() {
        System.out.println("Starting SumLongTest class...");
    }

    @BeforeEach
    void init() {
        calculator = new Calculator();
    }

    @ParameterizedTest(name = "{0}")
    @CsvFileSource(resources = "/sumLongData.csv")
    void testSumLong(String testName, long a, long b, long expected) {
        assertEquals(expected, calculator.sum(a, b));
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("SumLongTest class is finished.");
    }
}
