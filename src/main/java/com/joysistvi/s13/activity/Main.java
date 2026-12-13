package com.joysistvi.s13.activity;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("*** User Registration ***");
        System.out.println("Please enter the details below:\n");

        System.out.print("Enter first name: ");
        String firstName = scan.nextLine();

        System.out.print("Enter middle name: ");
        String middleName = scan.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scan.nextLine();

        System.out.print("Enter address: ");
        String address = scan.nextLine();

        System.out.print("Enter email: ");
        String email = scan.nextLine();

        System.out.print("Enter password: ");
        String password = scan.nextLine();

        UserAccount account = new UserAccount(
                firstName,
                middleName,
                lastName,
                address,
                email,
                password
        );

        System.out.println(account);

        scan.close();
    }
}