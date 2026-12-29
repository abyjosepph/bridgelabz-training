package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Multiples while practice program.
 *
 * @since 25-12-2026
 */
public class MultiplesWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Upper limit for the multiples
        int limit = 100;

        // Check for a positive integer below the limit
        if (number > 0 && number < limit) {
            // Check numbers backward from below 100
            int counter = limit - 1;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                    counter--;
                    continue;
                }
                counter--;
            }
        } else {
            System.out.println("Enter a positive integer less than " + limit);
        }

        // Close the Scanner
        input.close();
    }
}
