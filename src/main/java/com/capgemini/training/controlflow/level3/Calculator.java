package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculator practice program.
 *
 * @since 25-12-2026
 */
public class Calculator {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the two numbers and the operator
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform the operation based on the operator
        switch (op) {
            case "+":
                System.out.println("Result: " + (first + second));
                break;
            case "-":
                System.out.println("Result: " + (first - second));
                break;
            case "*":
                System.out.println("Result: " + (first * second));
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Result: " + (first / second));
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }

        // Close the Scanner
        input.close();
    }
}
