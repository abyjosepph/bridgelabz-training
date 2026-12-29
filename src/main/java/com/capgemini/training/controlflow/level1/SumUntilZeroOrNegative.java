package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sum until zero or negative practice program.
 *
 * @since 25-12-2026
 */
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Variable to store the total
        double total = 0.0;

        // Run an infinite loop
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double value = input.nextDouble();

            // Stop on zero or a negative number
            if (value <= 0) {
                break;
            }
            total += value;
        }

        // Display the total
        System.out.println("Total: " + total);

        // Close the Scanner
        input.close();
    }
}
