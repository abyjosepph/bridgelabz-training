package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Odd even numbers practice program.
 *
 * @since 25-12-2026
 */
public class OddEvenNumbers {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a positive integer
        if (number > 0) {
            // Check each number from 1 to the given number
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("Please enter a positive integer");
        }

        // Close the Scanner
        input.close();
    }
}
