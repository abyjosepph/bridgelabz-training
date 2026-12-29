package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Multiplication table practice program.
 *
 * @since 28-12-2026
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int number = input.nextInt();

        // Store the table from 1 to 10
        int[] table = new int[10];
        for (int i = 0; i < table.length; i++) {
            table[i] = number * (i + 1);
        }

        // Display the table
        for (int i = 0; i < table.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + table[i]);
        }

        // Close the Scanner
        input.close();
    }
}
