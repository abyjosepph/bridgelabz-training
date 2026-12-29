package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Factors for practice program.
 *
 * @since 25-12-2026
 */
public class FactorsFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a positive integer
        if (number > 0) {
            // Print every factor below the number
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
