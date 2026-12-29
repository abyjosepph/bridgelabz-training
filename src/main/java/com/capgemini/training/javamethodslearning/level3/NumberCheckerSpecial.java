package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Checks prime, neon, spy, automorphic and buzz numbers.
 *
 * @since 28-12-2026
 */
public class NumberCheckerSpecial {
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= number / i; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNeon(int number) {
        long square = (long) number * number;
        long sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    public static boolean isSpy(int number) {
        int sum = 0;
        long product = 1;
        while (number > 0) {
            sum += number % 10;
            product *= number % 10;
            number /= 10;
        }
        return sum == product;
    }

    public static boolean isAutomorphic(int number) {
        long square = (long) number * number;
        return String.valueOf(square).endsWith(String.valueOf(number));
    }

    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        if (number <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.println("Prime: " + isPrime(number));
            System.out.println("Neon: " + isNeon(number));
            System.out.println("Spy: " + isSpy(number));
            System.out.println("Automorphic: " + isAutomorphic(number));
            System.out.println("Buzz: " + isBuzz(number));
        }
        input.close();
    }
}
