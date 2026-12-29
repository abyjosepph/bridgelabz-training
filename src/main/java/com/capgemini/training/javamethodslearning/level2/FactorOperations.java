package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Finds factors of a number with their sum, product and sum of squares.
 *
 * @since 28-12-2026
 */
public class FactorOperations {
    public static int[] findFactors(int number) {
        // First loop counts the factors, second loop stores them
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    public static long findSum(int[] factors) {
        long sum = 0;
        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }
        return sum;
    }

    public static double findProduct(int[] factors) {
        double product = 1;
        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }
        return product;
    }

    public static double findSumOfSquares(int[] factors) {
        double sum = 0;
        for (int i = 0; i < factors.length; i++) {
            sum += Math.pow(factors[i], 2);
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] factors = findFactors(number);
            System.out.print("Factors: ");
            for (int i = 0; i < factors.length; i++) {
                System.out.print(factors[i] + " ");
            }
            System.out.println();
            System.out.println("Sum: " + findSum(factors));
            System.out.println("Sum of squares: " + findSumOfSquares(factors));
            System.out.println("Product: " + findProduct(factors));
        }
        input.close();
    }
}
