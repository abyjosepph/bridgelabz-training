package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Number check practice program.
 *
 * @since 28-12-2026
 */
public class NumberCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Array to store 5 numbers
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a whole number: ");
                input.next();
            }
            numbers[i] = input.nextInt();
        }

        // Check each number for positive, negative or zero
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                String type = numbers[i] % 2 == 0 ? "even" : "odd";
                System.out.println(numbers[i] + " is positive and " + type);
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative");
            } else {
                System.out.println(numbers[i] + " is zero");
            }
        }

        // Compare the first and last elements
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("The first and last elements are equal");
        } else if (first > last) {
            System.out.println("The first element is greater than the last element");
        } else {
            System.out.println("The first element is less than the last element");
        }

        // Close the Scanner
        input.close();
    }
}
