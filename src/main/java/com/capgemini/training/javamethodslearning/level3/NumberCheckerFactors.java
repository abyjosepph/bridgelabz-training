package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Works with factors to classify a number.
 *
 * @since 28-12-2026
 */
public class NumberCheckerFactors {
    public static int[] findFactors(int number) {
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

    // Greatest proper factor, leaving out the number itself
    public static int findGreatestFactor(int[] factors) {
        return factors.length > 1 ? factors[factors.length - 2] : factors[0];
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

    public static double findProductOfCubes(int[] factors) {
        double product = 1;
        for (int i = 0; i < factors.length; i++) {
            product *= Math.pow(factors[i], 3);
        }
        return product;
    }

    public static boolean isPerfect(int number) {
        return findSum(findFactors(number)) - number == number;
    }

    public static boolean isAbundant(int number) {
        return findSum(findFactors(number)) - number > number;
    }

    public static boolean isDeficient(int number) {
        return findSum(findFactors(number)) - number < number;
    }

    public static boolean isStrong(int number) {
        int remaining = number;
        long sum = 0;
        while (remaining > 0) {
            long factorial = 1;
            for (int i = 2; i <= remaining % 10; i++) {
                factorial *= i;
            }
            sum += factorial;
            remaining /= 10;
        }
        return sum == number;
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
            System.out.println("Greatest proper factor: " + findGreatestFactor(factors));
            System.out.println("Sum: " + findSum(factors));
            System.out.println("Product: " + findProduct(factors));
            System.out.println("Product of cubes: " + findProductOfCubes(factors));
            System.out.println("Perfect: " + isPerfect(number));
            System.out.println("Abundant: " + isAbundant(number));
            System.out.println("Deficient: " + isDeficient(number));
            System.out.println("Strong: " + isStrong(number));
        }
        input.close();
    }
}
