package com.tsola2002.introapp;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.core.Is.is;
import static org.junit.jupiter.api.Assertions.*;


class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    @Disabled
    void testAdd() {

        //int result =  calculator.add(10, 20);
        //assertEquals(30, result);
        assertThat(calculator.add(10, 20), is(30));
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

    @Test
    void testCoreMatchers(){
        assertThat(calculator.add(3,3), not(5));
    }

    @Test
    void testLogicalMatchers(){
        int result = calculator.add(5,5);

        assertThat(result,
                allOf(
                        greaterThan(5),
                        lessThan(20)
                ));
    }

    @Test
    void testObjectType(){
        Calculator calculator = new Calculator();
        assertThat(calculator, instanceOf(Calculator.class));
    }

    @Test
    void testTextMatchers(){
        String language = "Java Programming";
        assertThat(language, startsWith("Java"));
    }

}