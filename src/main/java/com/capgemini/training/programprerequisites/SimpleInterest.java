package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Simple interest practice program.
 *
 * @since 26-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = input.nextDouble();
        System.out.print("Enter rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter time: ");
        double time = input.nextDouble();
        System.out.println("Simple interest: " + (principal * rate * time / 100));
        input.close();
    }
}
