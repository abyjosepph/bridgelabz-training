package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Checks whether a number is positive, negative or zero.
 *
 * @since 28-12-2026
 */
public class NumberSignCheck {
    public static int findSign(int number) {
        if (number > 0) {
            return 1;
        } else if (number < 0) {
            return -1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int sign = findSign(input.nextInt());
        if (sign == 1) {
            System.out.println("positive");
        } else if (sign == -1) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }
        input.close();
    }
}
