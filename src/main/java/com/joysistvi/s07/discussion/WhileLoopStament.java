package com.joysistvi.s07.discussion;

import java.util.Scanner;

public class WhileLoopStament {
    public static void main(String[] args) {
        int tries = 0;

        int count = 1;
        while (true) {
            System.out.println(count + "Cyrelle");
            count++;

            if (count > 1000) {
                break; // break/stop the loop immediately
            }
        } // Closes the while loop
    } // Closes the main method
} // Closes the class (Add this!)