package com.joysistvi.s07.activity;

public class MultiplicationTablesNested_Activity {

    public static void main(String[] args) {

        for (int number = 1; number <= 10; number++) {

            System.out.println("Multiplication Table of " + number);

            for (int i = 1; i <= 10; i++) {
                System.out.println(number + " x " + i + " = " + (number * i));
            }

            System.out.println();
        }
    }
}