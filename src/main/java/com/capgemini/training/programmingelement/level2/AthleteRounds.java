package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Athlete rounds practice program.
 *
 * @since 28-12-2026
 */
public class AthleteRounds {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side 1 in metres: ");
        double side1 = input.nextDouble();
        System.out.print("Enter side 2 in metres: ");
        double side2 = input.nextDouble();
        System.out.print("Enter side 3 in metres: ");
        double side3 = input.nextDouble();

        // Rounds needed to cover 5 km
        double totalDistance = 5000;
        double perimeter = side1 + side2 + side3;
        double rounds = totalDistance / perimeter;
        System.out.printf("The total number of rounds the athlete will run is %.2f to complete 5 km%n", rounds);

        // Close the Scanner
        input.close();
    }
}
