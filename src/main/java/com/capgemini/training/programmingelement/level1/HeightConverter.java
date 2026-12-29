package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Height converter practice program.
 *
 * @since 23-12-2026
 */
public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your height in cm: ");
        double height = input.nextDouble();

        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;
        double totalInches = height / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;

        System.out.printf("Your Height in cm is %.2f while in feet is %d "
                + "and inches is %.2f%n",
                height, feet, inches);

        input.close();
    }
}
