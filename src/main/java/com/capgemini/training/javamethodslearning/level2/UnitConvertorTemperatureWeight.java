package com.capgemini.training.javamethodslearning.level2;

import java.util.Scanner;

/**
 * Converts temperature, weight and volume units.
 *
 * @since 28-12-2026
 */
public class UnitConvertorTemperatureWeight {
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertPoundsToKilograms(double pounds) {
        return pounds * 0.453592;
    }

    public static double convertKilogramsToPounds(double kilograms) {
        return kilograms * 2.20462;
    }

    public static double convertGallonsToLiters(double gallons) {
        return gallons * 3.78541;
    }

    public static double convertLitersToGallons(double liters) {
        return liters * 0.264172;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a value to convert: ");
        double value = input.nextDouble();
        System.out.println("Fahrenheit to Celsius: " + convertFahrenheitToCelsius(value));
        System.out.println("Celsius to Fahrenheit: " + convertCelsiusToFahrenheit(value));
        System.out.println("Pounds to kg: " + convertPoundsToKilograms(value));
        System.out.println("Kg to pounds: " + convertKilogramsToPounds(value));
        System.out.println("Gallons to litres: " + convertGallonsToLiters(value));
        System.out.println("Litres to gallons: " + convertLitersToGallons(value));
        input.close();
    }
}
