package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Square side practice program.
 *
 * @since 23-12-2026
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of the square: ");
        double perimeter = input.nextDouble();

        int totalSides = 4;
        double side = perimeter / totalSides;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}
