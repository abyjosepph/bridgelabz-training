package com.capgemini.training.programprerequisites;

import java.util.Scanner;

/**
 * Volume of cylinder practice program.
 *
 * @since 26-12-2026
 */
public class VolumeOfCylinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = input.nextDouble();
        System.out.print("Enter height: ");
        double height = input.nextDouble();
        System.out.println("Volume of the cylinder: " + (Math.PI * radius * radius * height));
        input.close();
    }
}
