package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Total income practice program.
 *
 * @since 28-12-2026
 */
public class TotalIncome {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = input.nextDouble();

        double totalIncome = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + totalIncome);

        // Close the Scanner
        input.close();
    }
}
