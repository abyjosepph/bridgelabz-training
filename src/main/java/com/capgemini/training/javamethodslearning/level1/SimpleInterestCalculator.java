package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Calculates simple interest using a method.
 *
 * @since 28-12-2026
 */
public class SimpleInterestCalculator {
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return principal * rate * time / 100;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal, rate and time: ");
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        double interest = calculateSimpleInterest(principal, rate, time);
        System.out.println("The Simple Interest is " + interest + " for Principal " + principal
                + ", Rate of Interest " + rate + " and Time " + time);
        input.close();
    }
}
