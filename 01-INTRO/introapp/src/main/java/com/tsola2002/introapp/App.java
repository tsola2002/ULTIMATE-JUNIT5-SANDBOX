package com.tsola2002.introapp;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        Calculator calculator = new Calculator();

        int result = calculator.add(1, 1);

        System.out.println( "Result = " + result );
    }
}
