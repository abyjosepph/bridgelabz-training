package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Finds the maximum number of handshakes using a method.
 *
 * @since 28-12-2026
 */
public class Handshakes {
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = input.nextInt();
        if (n < 0) {
            System.out.println("Number of students cannot be negative");
        } else {
            System.out.println("Maximum number of handshakes: " + calculateHandshakes(n));
        }
        input.close();
    }
}
