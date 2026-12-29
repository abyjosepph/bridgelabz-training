package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Odd even arrays practice program.
 *
 * @since 28-12-2026
 */
public class OddEvenArrays {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        if (!input.hasNextInt()) {
            System.err.println("Not a natural number.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Not a natural number.");
            System.exit(0);
        }

        // Arrays for odd and even numbers with their index variables
        int[] odd = new int[number / 2 + 1];
        int[] even = new int[number / 2 + 1];
        int oddIndex = 0;
        int evenIndex = 0;

        // Save every number in the matching array
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                even[evenIndex] = i;
                evenIndex++;
            } else {
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        // Print both arrays up to their index
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }
        System.out.println();
        System.out.print("Even numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
