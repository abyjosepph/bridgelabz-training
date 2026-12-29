package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Finds the quotient and remainder of two numbers.
 *
 * @since 28-12-2026
 */
public class QuotientRemainder {
    // Index 0 holds the remainder and index 1 holds the quotient
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[] {number % divisor, number / divisor};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number and divisor: ");
        int number = input.nextInt();
        int divisor = input.nextInt();
        if (divisor == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            int[] result = findRemainderAndQuotient(number, divisor);
            System.out.println("Quotient: " + result[1] + ", Remainder: " + result[0]);
        }
        input.close();
    }
}
