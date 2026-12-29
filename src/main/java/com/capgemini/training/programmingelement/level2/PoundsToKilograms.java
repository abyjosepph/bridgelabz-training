package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Pounds to kilograms practice program.
 *
 * @since 28-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        // 1 kg = 2.2 pounds (the question states this the other way round)
        double poundsPerKilogram = 2.2;
        double weightInKg = weight / poundsPerKilogram;
        System.out.printf("The weight of the person in pound is %.2f and in kg is %.2f%n", weight, weightInKg);

        // Close the Scanner
        input.close();
    }
}
