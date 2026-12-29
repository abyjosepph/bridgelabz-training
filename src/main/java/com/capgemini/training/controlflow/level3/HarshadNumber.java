package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Harshad number practice program.
 *
 * @since 25-12-2026
 */
public class HarshadNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a positive integer
        if (number > 0) {
            // Find the sum of the digits
            int sum = 0;
            int remainingNumber = number;
            while (remainingNumber != 0) {
                sum += remainingNumber % 10;
                remainingNumber = remainingNumber / 10;
            }

            // Check if the number is divisible by the sum
            if (number % sum == 0) {
                System.out.println("Harshad Number");
            } else {
                System.out.println("Not a Harshad Number");
            }
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
