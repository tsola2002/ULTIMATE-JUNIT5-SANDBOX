package com.tsola2002.introapp;

public class Calculator {
    public int add(int a, int b){
        return a + b;
    }

    public void longRunning() throws InterruptedException {
        Thread.sleep(3000); // sleeps for 3 second
    }

    public int divide(int a, int b){
        return  a / b;
    }

    public int max (int a, int b){
        if (a > b){
          return a;
        }

        return b;
    }
}
