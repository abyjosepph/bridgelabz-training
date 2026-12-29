package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Body mass index practice program.
 *
 * @since 25-12-2026
 */
public class BodyMassIndex {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get weight in kg and height in cm
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        // Convert height to metres and calculate BMI
        double centimetresPerMetre = 100.0;
        double heightInMetres = heightInCm / centimetresPerMetre;
        double bmi = weight / (heightInMetres * heightInMetres);

        // Find the weight status
        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            status = "Normal";
        } else if (bmi < 40.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display the result
        System.out.printf("BMI: %.2f, Status: %s%n", bmi, status);

        // Close the Scanner
        input.close();
    }
}
