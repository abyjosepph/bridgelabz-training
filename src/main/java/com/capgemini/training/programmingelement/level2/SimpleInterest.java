package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Simple interest practice program.
 *
 * @since 28-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = input.nextDouble();
        System.out.print("Enter rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter time: ");
        double time = input.nextDouble();

        double simpleInterest = principal * rate * time / 100;
        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal
                + ", Rate of Interest " + rate + " and Time " + time);

        // Close the Scanner
        input.close();
    }
}
