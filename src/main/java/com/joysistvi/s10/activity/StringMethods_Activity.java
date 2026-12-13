package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {


        String sentence = "I love Java programming";
        System.out.println("contains(): " + sentence.contains("Java"));
        String fileName = "Activity.java";
        System.out.println("endsWith(): " + fileName.endsWith(".java"));
        String website = "www.google.com";
        System.out.println("startsWith(): " + website.startsWith("www"));
        String word = "Programming";
        System.out.println("indexOf(): " + word.indexOf("g"));
        String name = "   Cyrelle   ";
        System.out.println("trim(): '" + name.trim() + "'");
        String greeting = "Hello World";
        System.out.println("replace(): " + greeting.replace("World", "Java"));
        String language = "Java";
        char[] letters = language.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        // String.valueOf() - kino-convert na ung value into string
        int number = 100;
        String result = String.valueOf(number);
        System.out.println("valueOf(): " + result);
    }
}