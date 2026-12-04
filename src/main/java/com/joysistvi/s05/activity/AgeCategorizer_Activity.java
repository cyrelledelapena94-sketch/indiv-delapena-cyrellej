
package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {

    public static void main(String[] args) {

        // Declare and initialize age
        int age = 24;

        // Display activity title
        System.out.println("=========================================");
        System.out.println("        AGE CATEGORIZER ACTIVITY");
        System.out.println("=========================================");

        // Validate and categorize age
        if (age < 0 || age > 100) {

            System.out.println("Invalid Age");

        } else if (age >= 0 && age <= 2) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Baby");

        } else if (age >= 3 && age <= 12) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Child");

        } else if (age >= 13 && age <= 19) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Teenager");

        } else if (age >= 20 && age <= 29) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Young Adult");

        } else if (age >= 30 && age <= 59) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Adult");

        } else if (age >= 60 && age <= 100) {

            System.out.println("Age      : " + age);
            System.out.println("Category : Senior");

        }

        System.out.println("=========================================");
    }
}
