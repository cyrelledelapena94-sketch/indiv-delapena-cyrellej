package com.joysistvi.s08.activity;

import java.util.Scanner;

public class SingleDimensionalArray_Activity {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5]; // array storage nya toh
        int sum = 0; // dito na sya dini declare basta ganon
        for (int i = 0; i < numbers.length; i++) { // inuulit lang here ung process nya

            System.out.print("Enter number " + (i + 1) + ": "); // ito ung formla ung guide kung ano ung i pr print nya

            numbers[i] = input.nextInt(); // tinatawag lang natin ung formula dun kanina para ma declare natin sya
            sum += numbers[i];
        }

        System.out.println();
        System.out.print("Numbers entered: "); // naglagay ako nito para makita ung number na nilagay ng user
        for (int i = 0; i < numbers.length; i++) {

            System.out.print(numbers[i] + " ");// dito naman ung pagkakasunod sunod nya
        }

        double average = (double) sum / numbers.length;

        // valie toh ng array
        int highest = numbers[0];
        int lowest = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > highest) {
                highest = numbers[i];
            }

            if (numbers[i] < lowest) {
                lowest = numbers[i];
            }
        }

        // ito na ung prcess kung papano nya i pr print
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);


        input.close(); // closing toh
    }
}

