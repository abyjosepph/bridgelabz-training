package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Youngest and tallest practice program.
 *
 * @since 28-12-2026
 */
public class YoungestAndTallest {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Names, ages and heights of the three friends
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        for (int i = 0; i < names.length; i++) {
            while (true) {
                System.out.print("Enter age of " + names[i] + ": ");
                if (!input.hasNextInt()) {
                    System.out.println("Enter a positive age.");
                    input.next();
                    continue;
                }
                ages[i] = input.nextInt();
                if (ages[i] <= 0) {
                    System.out.println("Enter a positive age.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("Enter height of " + names[i] + ": ");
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

        // Find the youngest and the tallest
        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        System.out.println("Youngest friend: " + names[youngest]);
        System.out.println("Tallest friend: " + names[tallest]);

        // Close the Scanner
        input.close();
    }
}
