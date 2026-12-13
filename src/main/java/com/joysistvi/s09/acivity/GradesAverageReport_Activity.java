package com.joysistvi.s09.acivity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Kukunin kung ilan students at subjects
        System.out.print("Enter number of students: ");
        int students = scan.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = scan.nextInt();
        scan.nextLine();

        // Array para sa subject names
        String[] subjectNames = new String[subjects];

        System.out.println("\nEnter subject names:");

        for (int i = 0; i < subjects; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjectNames[i] = scan.nextLine();
        }

        // Array para sa student names
        String[] studentNames = new String[students];

        // 2D array para sa grades
        int[][] grades = new int[students][subjects];

        // Pagkuha ng student names at grades
        for (int i = 0; i < students; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = scan.nextLine();

            System.out.println("Enter grades for each subject:");

            for (int j = 0; j < subjects; j++) {

                System.out.print(subjectNames[j] + ": ");
                grades[i][j] = scan.nextInt();
            }

            scan.nextLine();
        }

        // Grades Report
        System.out.println("\nGrades Report");

        System.out.print("Student\t");

        // Header ng subjects
        for (int i = 0; i < subjects; i++) {
            System.out.print(subjectNames[i] + "\t");
        }

        System.out.println("Average");

        // Pag-display ng data
        for (int i = 0; i < students; i++) {

            double total = 0;

            System.out.print(studentNames[i] + "\t");

            for (int j = 0; j < subjects; j++) {

                System.out.print(grades[i][j] + "\t");
                total += grades[i][j];
            }

            double average = total / subjects;

            // Dalawang decimal places
            System.out.printf("%.2f", average);

            System.out.println();
        }

        scan.close();
    }
}