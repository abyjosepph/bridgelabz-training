package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Converts between kilometres, miles, metres and feet.
 *
 * @since 28-12-2026
 */
public class UnitConvertorDistance {
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }

    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934;
        return miles * miles2km;
    }

    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }

    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048;
        return feet * feet2meters;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a value to convert: ");
        double value = input.nextDouble();
        System.out.println("Km to miles: " + convertKmToMiles(value));
        System.out.println("Miles to km: " + convertMilesToKm(value));
        System.out.println("Metres to feet: " + convertMetersToFeet(value));
        System.out.println("Feet to metres: " + convertFeetToMeters(value));
        input.close();
    }
}
