package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Calculates the wind chill temperature.
 *
 * @since 28-12-2026
 */
public class WindChill {
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature (F) and wind speed (mph): ");
        double temperature = input.nextDouble();
        double windSpeed = input.nextDouble();
        WindChill calculator = new WindChill();
        System.out.printf("Wind chill: %.2f%n", calculator.calculateWindChill(temperature, windSpeed));
        input.close();
    }
}
