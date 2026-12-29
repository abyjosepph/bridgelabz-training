package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Armstrong number practice program.
 *
 * @since 25-12-2026
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Variables for the sum of cubes and a working copy of the number
        int sum = 0;
        int originalNumber = number;

        // Add the cube of each digit
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;

            // Remove the last digit
            originalNumber = originalNumber / 10;
        }

        // Compare the sum with the number
        if (number == sum) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }

        // Close the Scanner
        input.close();
    }
}
