package com.joysistvi.s09.activity;

import java.util.Scanner;
import java.util.Locale;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.print("Enter number of students: ");
        int studentCount = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        if (studentCount <= 0 || subjectCount <= 0) {
            System.out.println("Number of students and subjects must be greater than zero.");
            return;
        }

        String[] studentNames = new String[studentCount];
        String[] subjectNames = new String[subjectCount];
        double[][] grades = new double[studentCount][subjectCount];
        double[] averages = new double[studentCount];

        System.out.println("\nEnter subject names:");

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            subjectNames[i] = scanner.nextLine();
        }

        for (int i = 0; i < studentCount; i++) {

            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");

            double sum = 0;

            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjectNames[j] + ": ");
                grades[i][j] = scanner.nextDouble();
                sum += grades[i][j];
            }

            scanner.nextLine();
            averages[i] = sum / subjectCount;
        }

        System.out.println("\nGrades Report");

        System.out.print("Student");

        for (int i = 0; i < subjectCount; i++) {
            System.out.print("\t" + subjectNames[i]);
        }

        System.out.println("\tAverage");

        for (int i = 0; i < studentCount; i++) {

            System.out.print(studentNames[i]);

            for (int j = 0; j < subjectCount; j++) {
                System.out.print("\t" + grades[i][j]);
            }

            System.out.printf(Locale.US, "\t%.2f%n", averages[i]);
        }

        scanner.close();
    }
}