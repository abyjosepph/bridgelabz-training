package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Handshake count practice program.
 *
 * @since 28-12-2026
 */
public class HandshakeCount {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Each pair of students shakes hands once
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        System.out.println("The maximum number of handshakes is " + handshakes);

        // Close the Scanner
        input.close();
    }
}
