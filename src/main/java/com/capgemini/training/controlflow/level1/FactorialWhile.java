package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Factorial while practice program.
 *
 * @since 25-12-2026
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Largest number whose factorial fits in a long
        int maximumNumber = 20;

        // Check for a positive integer within the limit
        if (number > 0 && number <= maximumNumber) {
            long factorial = 1;

            // Multiply all numbers from 1 to the number
            int counter = 1;
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            // Display the factorial
            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Enter a positive integer from 1 to " + maximumNumber);
        }

        // Close the Scanner
        input.close();
    }
}
