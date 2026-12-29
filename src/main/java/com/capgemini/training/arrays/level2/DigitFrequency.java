package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Digit frequency practice program.
 *
 * @since 28-12-2026
 */
public class DigitFrequency {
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

        // Save the digits in an array
        int[] digits = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (number % 10);
            number /= 10;
        }

        // Count how often each digit appears
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display the digits that appear
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }

        // Close the Scanner
        input.close();
    }
}
