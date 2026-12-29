package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Leap year practice program.
 *
 * @since 25-12-2026
 */
public class LeapYear {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the year from the user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // First year of the Gregorian calendar
        int gregorianStartYear = 1582;

        if (year < gregorianStartYear) {
            System.out.println("Year must be " + gregorianStartYear + " or later");
        } else {
            // Part 1: using multiple if else statements
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }

            // Part 2: using one if statement with logical operators
            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        }

        // Close the Scanner
        input.close();
    }
}
