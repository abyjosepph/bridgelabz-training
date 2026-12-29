package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Employee bonus practice program.
 *
 * @since 28-12-2026
 */
public class EmployeeBonus {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Arrays for salary, years of service, bonus and new salary
        int employees = 10;
        double[] salary = new double[employees];
        double[] years = new double[employees];
        double[] bonus = new double[employees];
        double[] newSalary = new double[employees];

        // Read and validate the details of each employee
        for (int i = 0; i < employees; i++) {
            System.out.print("Enter salary and years of service of employee " + (i + 1) + ": ");
            if (!input.hasNextDouble()) {
                System.out.println("Invalid input. Enter again.");
                input.nextLine();
                i--;
                continue;
            }
            salary[i] = input.nextDouble();
            if (!input.hasNextDouble()) {
                System.out.println("Invalid input. Enter again.");
                input.nextLine();
                i--;
                continue;
            }
            years[i] = input.nextDouble();
            if (salary[i] <= 0 || years[i] < 0) {
                System.out.println("Invalid input. Enter again.");
                i--;
            }
        }

        // Calculate bonus and totals
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;
        for (int i = 0; i < employees; i++) {
            // Exactly 5 years is not covered by the question, so it gets 2%
            double rate = years[i] > 5 ? 0.05 : 0.02;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        // Display the totals
        System.out.printf("Total bonus payout: %.2f%n", totalBonus);
        System.out.printf("Total old salary: %.2f%n", totalOldSalary);
        System.out.printf("Total new salary: %.2f%n", totalNewSalary);

        // Close the Scanner
        input.close();
    }
}
