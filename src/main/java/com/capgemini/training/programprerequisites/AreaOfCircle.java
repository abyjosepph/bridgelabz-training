package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Area of circle practice program.
 *
 * @since 26-12-2026
 */
public class AreaOfCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = input.nextDouble();
        System.out.println("Area of the circle: " + (Math.PI * radius * radius));
        input.close();
    }
}
