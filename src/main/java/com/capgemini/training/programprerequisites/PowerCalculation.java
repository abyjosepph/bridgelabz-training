package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Power calculation practice program.
 *
 * @since 26-12-2026
 */
public class PowerCalculation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter base: ");
        double base = input.nextDouble();
        System.out.print("Enter exponent: ");
        double exponent = input.nextDouble();
        System.out.println("Result: " + (Math.pow(base, exponent)));
        input.close();
    }
}
