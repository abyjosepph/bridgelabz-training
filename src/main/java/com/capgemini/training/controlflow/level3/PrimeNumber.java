package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Prime number practice program.
 *
 * @since 25-12-2026
 */
public class PrimeNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Only numbers greater than 1 can be prime
        boolean isPrime = number > 1;

        // Check for any divisor from 2 to number - 1
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }

        // Display the result
        System.out.println("Is " + number + " a prime number? " + isPrime);

        // Close the Scanner
        input.close();
    }
}
