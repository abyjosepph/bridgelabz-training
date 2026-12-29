package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Table six to nine practice program.
 *
 * @since 28-12-2026
 */
public class TableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int number = input.nextInt();

        // Range of the table
        int start = 6;
        int end = 9;
        int[] multiplicationResult = new int[end - start + 1];

        // Store the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (start + i);
        }

        // Display the results
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (start + i) + " = " + multiplicationResult[i]);
        }

        // Close the Scanner
        input.close();
    }
}
