package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Celsius to fahrenheit practice program.
 *
 * @since 26-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();
        System.out.println("Temperature in Fahrenheit: " + (celsius * 9 / 5 + 32));
        input.close();
    }
}
