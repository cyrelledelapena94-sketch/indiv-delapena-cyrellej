
package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {

        // 1. Logical AND Operator (&&)
        int age = 20;
        boolean hasValidID = true;

        boolean allowedToEnter = age >= 18 && hasValidID;

        // 2. Logical OR Operator (||)
        boolean isWeekend = false;
        boolean isHoliday = true;

        boolean noClasses = isWeekend || isHoliday;

        // 3. Ternary Operator - Pass or Fail
        int score = 82;

        String examResult = (score >= 75) ? "Passed" : "Failed";

        // 4. Ternary Operator - Larger Number
        int num = 45;
        int num2 = 78;

        int largerNumber = (num > num2) ? num : num2;

        // Display Output
        System.out.println("=========================================");
        System.out.println("    LOGICAL & TERNARY OPERATORS ACTIVITY");
        System.out.println("=========================================");

        System.out.println("Allowed to enter event : " + allowedToEnter);
        System.out.println("No classes today       : " + noClasses);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);

        System.out.println("=========================================");
    }
}
