package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Greatest factor for practice program.
 *
 * @since 25-12-2026
 */
public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a positive integer
        if (number > 0) {
            // Variable to store the greatest factor
            int greatestFactor = 1;

            // Search from number - 1 down to 1
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            // Display the greatest factor
            System.out.println("Greatest factor: " + greatestFactor);
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
