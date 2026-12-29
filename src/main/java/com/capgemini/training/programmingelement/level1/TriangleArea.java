package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Triangle area practice program.
 *
 * @since 23-12-2026
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double base = input.nextDouble();
        System.out.print("Enter height in cm: ");
        double height = input.nextDouble();

        double centimetersPerInch = 2.54;
        double areaInSquareCm = 0.5 * base * height;
        double squareCmPerSquareInch = centimetersPerInch * centimetersPerInch;
        double areaInSquareInches = areaInSquareCm / squareCmPerSquareInch;

        System.out.printf("The Area of the triangle in sq in is %.2f and sq cm is %.2f%n",
                areaInSquareInches, areaInSquareCm);

        input.close();
    }
}
