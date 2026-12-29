package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Digit count practice program.
 *
 * @since 25-12-2026
 */
public class DigitCount {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Variables for the count and a working copy of the number
        int count = 0;
        int remainingNumber = number;

        // Remove one digit at a time and count it (zero has one digit)
        do {
            remainingNumber = remainingNumber / 10;
            count++;
        } while (remainingNumber != 0);

        // Display the count
        System.out.println("Number of digits: " + count);

        // Close the Scanner
        input.close();
    }
}
