package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Checks five numbers and compares the first and last.
 *
 * @since 28-12-2026
 */
public class NumberComparison {
    public static boolean isPositive(int number) {
        return number >= 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        // Zero is treated as positive because the question has only two groups
        for (int i = 0; i < numbers.length; i++) {
            if (isPositive(numbers[i])) {
                System.out.println(numbers[i] + " is positive and " + (isEven(numbers[i]) ? "even" : "odd"));
            } else {
                System.out.println(numbers[i] + " is negative");
            }
        }
        int result = compare(numbers[0], numbers[numbers.length - 1]);
        String relation = result == 0 ? "equal to" : result > 0 ? "greater than" : "less than";
        System.out.println("First element is " + relation + " the last element");
        input.close();
    }
}
