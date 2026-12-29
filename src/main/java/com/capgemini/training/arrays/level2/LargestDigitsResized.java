package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Largest digits resized practice program.
 *
 * @since 28-12-2026
 */
public class LargestDigitsResized {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        if (!input.hasNextLong()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        long number = input.nextLong();
        if (number <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Start with room for 10 digits and grow by 10 when full
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = (int) (number % 10);
            number /= 10;
            index++;
        }

        // Find the largest and second largest digits (-1 means not found)
        int largest = -1;
        int secondLargest = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) {
            System.out.println("There is no second largest digit");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        // Close the Scanner
        input.close();
    }
}
