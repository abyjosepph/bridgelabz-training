package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Checks duck and Armstrong numbers and finds extreme digits.
 *
 * @since 28-12-2026
 */
public class NumberCheckerDigits {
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

    // A duck number contains a zero digit (the handout wording says non-zero)
    public static boolean isDuckNumber(int[] digits) {
        for (int i = 1; i < digits.length; i++) {
            if (digits[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isArmstrongNumber(int number, int[] digits) {
        long sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += (long) Math.pow(digits[i], digits.length);
        }
        return sum == number;
    }

    public static int[] findTwoLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second && digits[i] != largest) {
                second = digits[i];
            }
        }
        return new int[] {largest, second};
    }

    public static int[] findTwoSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] < smallest) {
                second = smallest;
                smallest = digits[i];
            } else if (digits[i] < second && digits[i] != smallest) {
                second = digits[i];
            }
        }
        return new int[] {smallest, second};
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
            System.out.println("Duck number: " + isDuckNumber(digits));
            System.out.println("Armstrong number: " + isArmstrongNumber(number, digits));
            int[] large = findTwoLargest(digits);
            int[] small = findTwoSmallest(digits);
            System.out.println("Largest: " + large[0]);
            System.out.println("Second largest: " + (large[1] == Integer.MIN_VALUE ? "none" : large[1]));
            System.out.println("Smallest: " + small[0]);
            System.out.println("Second smallest: " + (small[1] == Integer.MAX_VALUE ? "none" : small[1]));
        }
        input.close();
    }
}
