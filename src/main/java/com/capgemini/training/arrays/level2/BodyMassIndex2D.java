package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Body mass index 2d practice program.
 *
 * @since 28-12-2026
 */
public class BodyMassIndex2D {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int number = input.nextInt();
        if (number <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Columns: 0 = weight, 1 = height, 2 = BMI
        double[][] personData = new double[number][3];
        String[] status = new String[number];

        for (int i = 0; i < personData.length; i++) {
            while (true) {
                System.out.print("Enter weight in kg of person " + (i + 1) + ": ");
                if (!input.hasNextDouble()) {
                    System.out.println("Enter a positive value.");
                    input.next();
                    continue;
                }
                personData[i][0] = input.nextDouble();
                if (personData[i][0] <= 0) {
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
                personData[i][1] = input.nextDouble();
                if (personData[i][1] <= 0) {
                    System.out.println("Enter a positive value.");
                    continue;
                }
                break;
            }
        }

        // Calculate BMI and weight status
        for (int i = 0; i < personData.length; i++) {
            double heightInMetres = personData[i][1] / 100;
            personData[i][2] = personData[i][0] / (heightInMetres * heightInMetres);
            if (personData[i][2] < 18.5) {
                status[i] = "Underweight";
            } else if (personData[i][2] < 25.0) {
                status[i] = "Normal";
            } else if (personData[i][2] < 40.0) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display the details of each person
        for (int i = 0; i < personData.length; i++) {
            System.out.printf("Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    personData[i][1], personData[i][0], personData[i][2], status[i]);
        }

        // Close the Scanner
        input.close();
    }
}
