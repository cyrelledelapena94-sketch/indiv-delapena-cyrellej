package com.joysistvi.s03.discussion;

public class DataType {

    public static void main(String[] args) {
        boolean isActive = false;
        char middleIntial = 'A';
        byte num = 100;
        short num2 = 200;
        int num3 = 10_000_000;
        long num4 = 10_000_0000000L;
        float priice = 10.56789F;
        double price2 = 69.4958764957694;
        String firstName = "Cyrelle";
        String lastName = "Delapena";

        System.out.println(isActive);

        // Expected Output: Delapena, Cyrelle A.
        System.out.println(lastName + ", " + firstName + ", " + middleIntial + ", ");


        // concatenation -> is the process of joing two or more strings together

    }
}

