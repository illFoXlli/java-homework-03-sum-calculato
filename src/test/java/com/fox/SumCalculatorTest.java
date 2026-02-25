package com.fox;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SumCalculatorTest {

    private SumCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new SumCalculator();
    }

    @Test
    void sumOfOneShouldReturnOne() {
        assertEquals(1, calculator.sum(1));
    }

    @Test
    void sumOfThreeShouldReturnSix() {
        assertEquals(6, calculator.sum(3));
    }

    @Test
    void sumOfZeroShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sum(0));
    }
}