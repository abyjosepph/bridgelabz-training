package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Average of three numbers practice program.
 *
 * @since 26-12-2026
 */
public class AverageOfThreeNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.print("Enter third number: ");
        double third = input.nextDouble();
        System.out.println("Average: " + ((first + second + third) / 3));
        input.close();
    }
}
