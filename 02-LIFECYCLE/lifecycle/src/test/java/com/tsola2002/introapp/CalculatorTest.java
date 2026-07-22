package com.tsola2002.introapp;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    @Disabled
    void testAdd() {

        int result =  calculator.add(10, 20);
        assertEquals(30, result);
    }

    @Test
    void testMethodCompletesWithinThreeSeconds(){
        assertTimeout(Duration.ofSeconds(4), () ->{
            calculator.longRunning();
        });
    }

    @Test
    void testShouldThrowArithmeticExceptionWhenDividing(){
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, -5, 10, 20})
    void testShouldBePositive(int number){
        assertTrue(number > 0);
    }


}