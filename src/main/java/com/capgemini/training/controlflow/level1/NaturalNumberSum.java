package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Natural number sum practice program.
 *
 * @since 25-12-2026
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a natural number and find the sum using the formula
        if (number > 0) {
            long sum = number * (number + 1L) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner
        input.close();
    }
}
