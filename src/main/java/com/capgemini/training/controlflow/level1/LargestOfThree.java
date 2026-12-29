package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Largest of three practice program.
 *
 * @since 25-12-2026
 */
public class LargestOfThree {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get three numbers from the user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check which number is the largest
        boolean isFirstLargest = number1 >= number2 && number1 >= number3;
        boolean isSecondLargest = number2 >= number1 && number2 >= number3;
        boolean isThirdLargest = number3 >= number1 && number3 >= number2;

        // Display the results
        System.out.println("Is the first number the largest? " + isFirstLargest);
        System.out.println("Is the second number the largest? " + isSecondLargest);
        System.out.println("Is the third number the largest? " + isThirdLargest);

        // Close the Scanner
        input.close();
    }
}
