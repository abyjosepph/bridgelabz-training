package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Mean height practice program.
 *
 * @since 28-12-2026
 */
public class MeanHeight {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Array to store the heights of 11 players
        double[] heights = new double[11];
        for (int i = 0; i < heights.length; i++) {
            while (true) {
                System.out.print("Enter height of player " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.out.println("Enter a positive height.");
                    input.next();
                    continue;
                }
                heights[i] = input.nextDouble();
                if (heights[i] <= 0) {
                    System.out.println("Enter a positive height.");
                    continue;
                }
                break;
            }
        }

        // Find the sum of all heights
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        // Find and display the mean
        double mean = sum / heights.length;
        System.out.printf("Mean height of the football team: %.2f%n", mean);

        // Close the Scanner
        input.close();
    }
}
