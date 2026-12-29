package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Finds the BMI and status of a team of 10 members.
 *
 * @since 28-12-2026
 */
public class BodyMassIndex {
    // Columns: 0 = weight in kg, 1 = height in cm, 2 = BMI
    public static void calculateBmi(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double heightInMetres = data[i][1] / 100;
            data[i][2] = data[i][0] / (heightInMetres * heightInMetres);
        }
    }

    public static String[] findStatus(double[][] data) {
        String[] status = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi < 18.5) {
                status[i] = "Underweight";
            } else if (bmi < 25) {
                status[i] = "Normal";
            } else if (bmi < 40) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[][] data = new double[10][3];
        for (int i = 0; i < data.length; i++) {
            System.out.print("Enter weight (kg) and height (cm) of person " + (i + 1) + ": ");
            data[i][0] = input.nextDouble();
            data[i][1] = input.nextDouble();
            if (data[i][0] <= 0 || data[i][1] <= 0) {
                System.out.println("Values must be positive, enter again");
                i--;
            }
        }
        calculateBmi(data);
        String[] status = findStatus(data);
        for (int i = 0; i < data.length; i++) {
            System.out.printf("Height: %.1f, Weight: %.1f, BMI: %.2f, Status: %s%n",
                    data[i][1], data[i][0], data[i][2], status[i]);
        }
        input.close();
    }
}
