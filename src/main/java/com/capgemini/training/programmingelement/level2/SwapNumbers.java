package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Swap numbers practice program.
 *
 * @since 28-12-2026
 */
public class SwapNumbers {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        // Swap using a temporary variable
        int temp = number1;
        number1 = number2;
        number2 = temp;
        System.out.println("The swapped numbers are " + number1 + " and " + number2);

        // Close the Scanner
        input.close();
    }
}
