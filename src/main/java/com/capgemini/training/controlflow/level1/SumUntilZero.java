package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sum until zero practice program.
 *
 * @since 25-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Variable to store the total
        double total = 0.0;

        // Get the first value from the user
        System.out.print("Enter a number (0 to stop): ");
        double value = input.nextDouble();

        // Keep adding until the user enters 0
        while (value != 0) {
            total += value;
            System.out.print("Enter a number (0 to stop): ");
            value = input.nextDouble();
        }

        // Display the total
        System.out.println("Total: " + total);

        // Close the Scanner
        input.close();
    }
}
