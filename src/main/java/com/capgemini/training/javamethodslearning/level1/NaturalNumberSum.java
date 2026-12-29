package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Finds the sum of n natural numbers using a loop.
 *
 * @since 28-12-2026
 */
public class NaturalNumberSum {
    public static int findSum(int number) {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Not a natural number");
        } else {
            System.out.println("Sum: " + findSum(number));
        }
        input.close();
    }
}
