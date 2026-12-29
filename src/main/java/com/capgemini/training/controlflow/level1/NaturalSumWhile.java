package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Natural sum while practice program.
 *
 * @since 25-12-2026
 */
public class NaturalSumWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check for a natural number
        if (number > 0) {
            // Sum using the formula
            long formulaSum = number * (number + 1L) / 2;

            // Sum using a loop
            long loopSum = 0;
            int counter = 1;
            while (counter <= number) {
                loopSum += counter;
                counter++;
            }

            // Compare and display both results
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using loop: " + loopSum);
            System.out.println("Are both results correct? " + (formulaSum == loopSum));
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close the Scanner
        input.close();
    }
}
