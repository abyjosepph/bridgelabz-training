package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Voting eligibility practice program.
 *
 * @since 25-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the age from the user
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Minimum age required to vote
        int votingAge = 18;

        // Check if the person can vote
        if (age >= votingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close the Scanner
        input.close();
    }
}
