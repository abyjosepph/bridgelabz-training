package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Copy matrix to array practice program.
 *
 * @since 28-12-2026
 */
public class CopyMatrixToArray {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int rows = input.nextInt();
        if (rows <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        System.out.print("Enter number of columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int columns = input.nextInt();
        if (columns <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Read the matrix
        int[][] matrix = new int[rows][columns];
        System.out.println("Enter the elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                while (!input.hasNextInt()) {
                    System.out.println("Invalid input. Enter a whole number.");
                    input.next();
                }
                matrix[i][j] = input.nextInt();
            }
        }

        // Copy the 2D array into a 1D array
        int[] array = new int[rows * columns];
        int index = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                array[index] = matrix[i][j];
                index++;
            }
        }

        // Display the 1D array
        System.out.print("1D array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        // Close the Scanner
        input.close();
    }
}
