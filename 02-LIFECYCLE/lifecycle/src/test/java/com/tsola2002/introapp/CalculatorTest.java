package com.tsola2002.introapp;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


 public class CalculatorTest {

   private static Calculator calculator;

   @BeforeAll
   static void setUpClass(){
       calculator = new Calculator();
       System.out.println("Starting before all test cases...");
   }

   @BeforeEach
   void setup(){
       System.out.println("Start before each individual test case");
   }

    @Test
    @Disabled
    @DisplayName("Testing Adding of two numbers")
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

    @AfterEach
    void tearDown(){
        System.out.println("close each individual test...");
    }


    @AfterAll
    static void tearDownClass(){
        System.out.println("closing all tests...");
    }



}