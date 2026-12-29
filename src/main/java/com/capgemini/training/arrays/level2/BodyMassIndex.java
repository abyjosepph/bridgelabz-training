package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Body mass index practice program.
 *
 * @since 28-12-2026
 */
public class BodyMassIndex {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int persons = input.nextInt();
        if (persons <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Arrays for weight, height, BMI and status
        double[] weight = new double[persons];
        double[] height = new double[persons];
        double[] bmi = new double[persons];
        String[] status = new String[persons];

        for (int i = 0; i < persons; i++) {
            while (true) {
                System.out.print("Enter weight in kg of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.out.println("Enter a positive value.");
                    input.next();
                    continue;
                }
                weight[i] = input.nextDouble();
                if (weight[i] <= 0) {
                    System.out.println("Enter a positive value.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("Enter height in cm of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.out.println("Enter a positive value.");
                    input.next();
                    continue;
                }
                height[i] = input.nextDouble();
                if (height[i] <= 0) {
                    System.out.println("Enter a positive value.");
                    continue;
                }
                break;
            }
        }

        // Calculate BMI and weight status
        for (int i = 0; i < persons; i++) {
            double heightInMetres = height[i] / 100;
            bmi[i] = weight[i] / (heightInMetres * heightInMetres);
            if (bmi[i] < 18.5) {
                status[i] = "Underweight";
            } else if (bmi[i] < 25.0) {
                status[i] = "Normal";
            } else if (bmi[i] < 40.0) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display the details of each person
        for (int i = 0; i < persons; i++) {
            System.out.printf("Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    height[i], weight[i], bmi[i], status[i]);
        }

        // Close the Scanner
        input.close();
    }
}
