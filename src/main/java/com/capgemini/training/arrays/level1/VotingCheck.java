package com.capgemini.training.arrays.level1;

import java.util.Scanner;

/**
 * Voting check practice program.
 *
 * @since 28-12-2026
 */
public class VotingCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Array to store the ages of 10 students
        int[] ages = new int[10];
        int votingAge = 18;

        // Take the age of every student
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a whole number: ");
                input.next();
            }
            ages[i] = input.nextInt();
        }

        // Check whether each student can vote
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= votingAge) {
                System.out.println("The student with the age " + ages[i] + " can vote.");
            } else {
                System.out.println("The student with the age " + ages[i] + " cannot vote.");
            }
        }

        // Close the Scanner
        input.close();
    }
}
