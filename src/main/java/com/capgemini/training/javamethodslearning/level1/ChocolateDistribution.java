package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Divides chocolates among children using a method.
 *
 * @since 28-12-2026
 */
public class ChocolateDistribution {
    // Index 0 holds the remainder and index 1 holds the quotient
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        return new int[] {number % divisor, number / divisor};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of chocolates and children: ");
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();
        if (numberOfChocolates < 0 || numberOfChildren <= 0) {
            System.out.println("Invalid input");
        } else {
            int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
            System.out.println("Each child gets " + result[1] + " and " + result[0] + " remain");
        }
        input.close();
    }
}
