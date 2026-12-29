package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Calculates sine, cosine and tangent of an angle in degrees.
 *
 * @since 28-12-2026
 */
public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        return new double[] {Math.sin(radians), Math.cos(radians), Math.tan(radians)};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter angle in degrees: ");
        TrigonometricFunctions calculator = new TrigonometricFunctions();
        double[] result = calculator.calculateTrigonometricFunctions(input.nextDouble());
        System.out.printf("Sine: %.4f, Cosine: %.4f, Tangent: %.4f%n", result[0], result[1], result[2]);
        input.close();
    }
}
