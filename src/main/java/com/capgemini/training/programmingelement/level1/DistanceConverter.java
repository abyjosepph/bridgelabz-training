package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Distance converter practice program.
 *
 * @since 23-12-2026
 */
public class DistanceConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in km: ");
        double km = input.nextDouble();

        double kilometersPerMile = 1.6;
        double miles = km / kilometersPerMile;

        System.out.printf("The total miles is %.2f mile for the given %.2f km%n", miles, km);

        input.close();
    }
}
