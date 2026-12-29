package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Celsius to fahrenheit practice program.
 *
 * @since 28-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9 / 5) + 32;
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        // Close the Scanner
        input.close();
    }
}
