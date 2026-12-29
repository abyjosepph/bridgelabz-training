package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Checks whether a year is a leap year.
 *
 * @since 28-12-2026
 */
public class LeapYearCheck {
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year (1582 or later): ");
        int year = input.nextInt();
        if (year < 1582) {
            System.out.println("Year must be 1582 or later");
        } else if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
        input.close();
    }
}
