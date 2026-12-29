package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Power for practice program.
 *
 * @since 25-12-2026
 */
public class PowerFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Check for positive integers
        if (number > 0 && power > 0) {
            long result = 1;

            // Multiply the result by the number, power times
            for (int i = 1; i <= power; i++) {
                result *= number;
            }

            // Display the result
            System.out.println("Result: " + result);
        } else {
            System.out.println("Please enter positive integers");
        }

        // Close the Scanner
        input.close();
    }
}
