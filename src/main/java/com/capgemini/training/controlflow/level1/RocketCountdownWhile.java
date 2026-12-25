package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get the countdown start value from the user
        System.out.print("Enter countdown value: ");
        int counter = input.nextInt();

        // Count down to 1 using a while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close the Scanner
        input.close();
    }
}
