package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Checks palindrome and duck numbers using digit arrays.
 *
 * @since 28-12-2026
 */
public class NumberCheckerPalindrome {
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

    public static int[] reverse(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    public static boolean areEqual(int[] first, int[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(int[] digits) {
        return areEqual(digits, reverse(digits));
    }

    // A duck number contains a zero digit (the handout wording says non-zero)
    public static boolean isDuckNumber(int[] digits) {
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        if (number < 0) {
            System.out.println("Invalid input");
        } else {
            int[] digits = getDigits(number);
            System.out.println("Count of digits: " + digits.length);
            System.out.println("Palindrome: " + isPalindrome(digits));
            System.out.println("Duck number: " + isDuckNumber(digits));
        }
        input.close();
    }
}
