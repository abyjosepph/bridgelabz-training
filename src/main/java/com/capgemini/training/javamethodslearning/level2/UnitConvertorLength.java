package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Converts between yards, feet, metres, inches and centimetres.
 *
 * @since 28-12-2026
 */
public class UnitConvertorLength {
    public static double convertYardsToFeet(double yards) {
        double yards2feet = 3;
        return yards * yards2feet;
    }

    public static double convertFeetToYards(double feet) {
        double feet2yards = 0.333333;
        return feet * feet2yards;
    }

    public static double convertMetersToInches(double meters) {
        double meters2inches = 39.3701;
        return meters * meters2inches;
    }

    public static double convertInchesToMeters(double inches) {
        double inches2meters = 0.0254;
        return inches * inches2meters;
    }

    public static double convertInchesToCentimeters(double inches) {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a value to convert: ");
        double value = input.nextDouble();
        System.out.println("Yards to feet: " + convertYardsToFeet(value));
        System.out.println("Feet to yards: " + convertFeetToYards(value));
        System.out.println("Metres to inches: " + convertMetersToInches(value));
        System.out.println("Inches to metres: " + convertInchesToMeters(value));
        System.out.println("Inches to cm: " + convertInchesToCentimeters(value));
        input.close();
    }
}
