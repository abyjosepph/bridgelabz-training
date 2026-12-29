package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Employee bonus practice program.
 *
 * @since 25-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get salary and years of service
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Fixed bonus rate and required years
        double bonusRate = 0.05;
        int requiredYears = 5;
        double bonus = 0.0;

        // Give bonus only for more than 5 years of service
        if (yearsOfService > requiredYears) {
            bonus = salary * bonusRate;
        }

        // Display the bonus
        System.out.println("Bonus amount: " + bonus);

        // Close the Scanner
        input.close();
    }
}
