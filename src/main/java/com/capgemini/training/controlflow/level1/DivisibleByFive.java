package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Divisible by five practice program.
 *
 * @since 25-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if the number is divisible by 5
        int divisor = 5;
        boolean isDivisible = number % divisor == 0;

        // Display the result
        System.out.println("Is the number " + number + " divisible by " + divisor + "? " + isDivisible);

        // Close the Scanner
        input.close();
    }
}
