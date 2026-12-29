package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Reverse number practice program.
 *
 * @since 28-12-2026
 */
public class ReverseNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        if (!input.hasNextLong()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        long number = input.nextLong();
        if (number <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Count the digits
        int count = 0;
        for (long temp = number; temp > 0; temp /= 10) {
            count++;
        }

        // Save the digits in their original order
        int[] digits = new int[count];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = (int) (number % 10);
            number /= 10;
        }

        // Copy them in reverse order
        int[] reversed = new int[count];
        for (int i = 0; i < reversed.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        // Display the reversed array
        System.out.print("Reversed number: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i]);
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
