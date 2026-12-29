package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Fahrenheit to celsius practice program.
 *
 * @since 28-12-2026
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32) * 5 / 9;
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");

        // Close the Scanner
        input.close();
    }
}
