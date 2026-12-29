package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Smallest of three practice program.
 *
 * @since 25-12-2026
 */
public class SmallestOfThree {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get three numbers from the user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check if the first number is the smallest
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;

        // Display the result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        // Close the Scanner
        input.close();
    }
}
