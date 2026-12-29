package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Kilometers to miles practice program.
 *
 * @since 26-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();
        System.out.println("Distance in miles: " + (kilometers * 0.621371));
        input.close();
    }
}
