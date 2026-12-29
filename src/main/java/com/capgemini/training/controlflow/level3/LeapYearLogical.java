package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Leap year logical practice program.
 *
 * @since 25-12-2026
 */
public class LeapYearLogical {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the year from the user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // First year of the Gregorian calendar
        int gregorianStartYear = 1582;

        // Single if condition using && and ||
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year or is before " + gregorianStartYear);
        }

        // Close the Scanner
        input.close();
    }
}
