package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Fizz buzz array practice program.
 *
 * @since 28-12-2026
 */
public class FizzBuzzArray {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Save the results for 0 to the number
        String[] results = new String[number + 1];
        for (int i = 0; i < results.length; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                results[i] = "FizzBuzz";
            } else if (i % 3 == 0) {
                results[i] = "Fizz";
            } else if (i % 5 == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(i);
            }
        }

        // Display from position 1, as in the expected output
        for (int i = 1; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

        // Close the Scanner
        input.close();
    }
}
