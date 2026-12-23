package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class FeetConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        int feetPerYard = 3;
        int yardsPerMile = 1760;
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.printf("The distance in yards is %.2f "
                + "while the distance in miles is %.2f%n",
                distanceInYards, distanceInMiles);

        input.close();
    }
}
