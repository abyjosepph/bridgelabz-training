package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Add two numbers practice program.
 *
 * @since 26-12-2026
 */
public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.println("Sum: " + (first + second));
        input.close();
    }
}
