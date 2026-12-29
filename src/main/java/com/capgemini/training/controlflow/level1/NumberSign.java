package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Number sign practice program.
 *
 * @since 25-12-2026
 */
public class NumberSign {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if the number is positive, negative or zero
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        // Close the Scanner
        input.close();
    }
}
