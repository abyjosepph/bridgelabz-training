package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Multiplication table practice program.
 *
 * @since 25-12-2026
 */
public class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Range of the table
        int start = 6;
        int end = 9;

        // Print the table from 6 to 9
        for (int i = start; i <= end; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        // Close the Scanner
        input.close();
    }
}
