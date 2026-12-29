package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Rocket countdown for practice program.
 *
 * @since 25-12-2026
 */
public class RocketCountdownFor {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the countdown start value from the user
        System.out.print("Enter countdown value: ");
        int counter = input.nextInt();

        // Count down to 1 using a for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        // Close the Scanner
        input.close();
    }
}
