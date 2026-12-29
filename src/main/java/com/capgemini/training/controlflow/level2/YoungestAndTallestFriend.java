package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Youngest and tallest friend practice program.
 *
 * @since 25-12-2026
 */
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get age and height of Amar
        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();

        // Get age and height of Akbar
        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();

        // Get age and height of Anthony
        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        // Find the youngest friend
        String youngestFriend;
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            youngestFriend = "Amar";
        } else if (akbarAge <= anthonyAge) {
            youngestFriend = "Akbar";
        } else {
            youngestFriend = "Anthony";
        }

        // Find the tallest friend
        String tallestFriend;
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            tallestFriend = "Amar";
        } else if (akbarHeight >= anthonyHeight) {
            tallestFriend = "Akbar";
        } else {
            tallestFriend = "Anthony";
        }

        // Display the results
        System.out.println("Youngest friend: " + youngestFriend);
        System.out.println("Tallest friend: " + tallestFriend);

        // Close the Scanner
        input.close();
    }
}
