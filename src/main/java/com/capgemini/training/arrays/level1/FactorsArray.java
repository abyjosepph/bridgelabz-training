package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Factors array practice program.
 *
 * @since 28-12-2026
 */
public class FactorsArray {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Array of factors that grows when it is full
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                // Double the size before adding to a full array
                if (index == maxFactor) {
                    maxFactor = maxFactor * 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index] = i;
                index++;
            }
        }

        // Display the factors
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
