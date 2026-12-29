package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Chocolate division practice program.
 *
 * @since 28-12-2026
 */
public class ChocolateDivision {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();
        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        if (numberOfChildren <= 0) {
            System.out.println("Number of children must be positive");
        } else {
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;
            int remainingChocolates = numberOfChocolates % numberOfChildren;
            System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
                    + " and the number of remaining chocolates are " + remainingChocolates);
        }

        // Close the Scanner
        input.close();
    }
}
