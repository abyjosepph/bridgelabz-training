package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Finds digit sums, Harshad numbers and digit frequency.
 *
 * @since 28-12-2026
 */
public class NumberCheckerHarshad {
    public static int countDigits(int number) {
        int count = 0;
        do {
            count++;
            number /= 10;
        } while (number != 0);
        return count;
    }

    public static int[] getDigits(int number) {
        int[] digits = new int[countDigits(number)];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    public static int findSum(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        return sum;
    }

    public static double findSumOfSquares(int[] digits) {
        double sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(int number, int[] digits) {
        return number % findSum(digits) == 0;
    }

    // First column is the digit, second column is its frequency
    public static int[][] findFrequency(int[] digits) {
        int[][] frequency = new int[10][2];
        for (int i = 0; i < frequency.length; i++) {
            frequency[i][0] = i;
        }
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]][1]++;
        }
        return frequency;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] digits = getDigits(number);
            System.out.println("Count of digits: " + digits.length);
            System.out.println("Sum of digits: " + findSum(digits));
            System.out.println("Sum of squares: " + findSumOfSquares(digits));
            System.out.println("Harshad number: " + isHarshadNumber(number, digits));
            int[][] frequency = findFrequency(digits);
            for (int i = 0; i < frequency.length; i++) {
                if (frequency[i][1] > 0) {
                    System.out.println("Digit " + frequency[i][0] + " appears " + frequency[i][1] + " time(s)");
                }
            }
        }
        input.close();
    }
}
