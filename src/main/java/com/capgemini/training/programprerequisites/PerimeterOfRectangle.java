package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Perimeter of rectangle practice program.
 *
 * @since 26-12-2026
 */
public class PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter length: ");
        double length = input.nextDouble();
        System.out.print("Enter width: ");
        double width = input.nextDouble();
        System.out.println("Perimeter of the rectangle: " + (2 * (length + width)));
        input.close();
    }
}
