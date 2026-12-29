package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Finds the smallest and largest of three numbers.
 *
 * @since 28-12-2026
 */
public class SmallestAndLargest {
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));
        return new int[] {smallest, largest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int[] result = findSmallestAndLargest(input.nextInt(), input.nextInt(), input.nextInt());
        System.out.println("Smallest: " + result[0] + ", Largest: " + result[1]);
        input.close();
    }
}
