package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Finds the rounds needed to run 5 km in a triangular park.
 *
 * @since 28-12-2026
 */
public class AthleteRunRounds {
    public static double calculateRounds(double side1, double side2, double side3) {
        double distanceInMetres = 5000;
        return distanceInMetres / (side1 + side2 + side3);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the three sides in metres: ");
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Sides must be positive");
        } else {
            System.out.printf("Rounds needed to complete 5 km: %.2f%n",
                    calculateRounds(side1, side2, side3));
        }
        input.close();
    }
}
