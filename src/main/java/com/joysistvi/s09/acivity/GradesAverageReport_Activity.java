
package com.joysistvi.s09.acivity;
import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); // purpose nito para mabasa ng user input

        System.out.print("Enter number of students: "); // dito na hinihingi ung bulang ng estudyante
        int studentCount = input.nextInt();
        System.out.print("Enter number of subjects: "); // dito naman bilang ng subject
        int subjectCount = input.nextInt();

        // Gumagawa ng array para paglagyan ng pangalan ng bawat subject
        String[] subjects = new String[subjectCount]; // array toh purpose nito para malagyan ung bawat sub ng name

        String[] studentNames = new String[studentCount];
        int[][] grades = new int[studentCount][subjectCount]; // dito nag declare ako ng 20 array

        System.out.println("\nEnter subject names:"); // naglagay rin ako para hingin name nila
        for (int i = 0; i < subjectCount; i++) {


            System.out.print("Subject " + (i + 1) + ": "); // mag p print toh tas makikta ilan na
            subjects[i] = input.next();
        }

         // uulitin lang naman ulit same process lag=ng dun sa nauna
        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            input.nextLine();
            studentNames[i] = input.nextLine();
            System.out.println("Enter grades for each subject:");
            for (int j = 0; j < subjectCount; j++) {


                System.out.print(subjects[j] + ": ");

                grades[i][j] = input.nextInt();
            }
        }

        // Nagpapakita ng pamagat ng report
        System.out.println("\nGrades Report");

        // Nagpapakita ng heading para sa pangalan ng estudyante
        System.out.printf("%-15s", "Student");

        // Ipinapakita ang pangalan ng bawat subject sa report
        for (int j = 0; j < subjectCount; j++) {
            System.out.printf("%-15s", subjects[j]);
        }

        // Ipinapakita ang heading para sa average
        System.out.printf("%-15s%n", "Average");

        // Ipinapakita ang bawat estudyante at ang kanilang grades
        for (int i = 0; i < studentCount; i++) {

            // Nagdedeklara ng variable para sa kabuuang grades ng estudyante
            int sum = 0;

            // Ipinapakita ang pangalan ng estudyante
            System.out.printf("%-15s", studentNames[i]);

            // Iniikot ang grades ng kasalukuyang estudyante
            for (int j = 0; j < subjectCount; j++) {

                // Idinadagdag ang grade sa kabuuang suma
                sum += grades[i][j];

                // Ipinapakita ang grade ng estudyante sa bawat subject
                System.out.printf("%-15d", grades[i][j]);
            }

            // Kinukuha ang average gamit ang decimal data type
            double average = (double) sum / subjectCount;

            // Ipinapakita ang average na may dalawang decimal places
            System.out.printf("%-15.2f%n", average);
        }

        // Isinasara ang Scanner pagkatapos gamitin
        input.close();
    }
}
