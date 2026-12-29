package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Compares a recursive sum of natural numbers with the formula.
 *
 * @since 28-12-2026
 */
public class RecursiveSum {
    public static long findSumByRecursion(int number) {
        if (number == 1) {
            return 1;
        }
        return number + findSumByRecursion(number - 1);
    }

    public static long findSumByFormula(int number) {
        return number * (number + 1L) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // A limit keeps the recursion from running out of stack
        int limit = 5000;
        System.out.print("Enter a natural number up to " + limit + ": ");
        int number = input.nextInt();
        if (number <= 0 || number > limit) {
            System.out.println("Invalid input");
            System.exit(0);
        }
        long recursive = findSumByRecursion(number);
        long formula = findSumByFormula(number);
        System.out.println("By recursion: " + recursive);
        System.out.println("By formula: " + formula);
        System.out.println("Both results match: " + (recursive == formula));
        input.close();
    }
}
