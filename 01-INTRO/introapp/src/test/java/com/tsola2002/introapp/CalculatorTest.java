package com.tsola2002.introapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


class CalculatorTest {

    @Test
    void add() {
        Calculator calculator = new Calculator();
        int result =  calculator.add(10, 20);
        assertEquals(30, result);
    }
}