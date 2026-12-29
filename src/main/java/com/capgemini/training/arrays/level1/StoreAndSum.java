package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Store and sum practice program.
 *
 * @since 28-12-2026
 */
public class StoreAndSum {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Array for at most 10 numbers, the total and the next free index
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        // Read until 0, a negative number or a full array
        while (true) {
            if (index == numbers.length) {
                break;
            }
            System.out.print("Enter a number (0 or negative to stop): ");
            if (!input.hasNextDouble()) {
                System.out.println("Invalid input.");
                input.next();
                continue;
            }
            double value = input.nextDouble();
            if (value <= 0) {
                break;
            }
            numbers[index] = value;
            index++;
        }

        // Show the stored numbers and add them
        System.out.println("Numbers entered:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }
        System.out.println("Total: " + total);

        // Close the Scanner
        input.close();
    }
}
