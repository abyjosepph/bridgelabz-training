package com.capgemini.training.javamethodslearning.level1;

import java.util.Scanner;

/**
 * Displays the handshakes possible among a number of students.
 *
 * @since 28-12-2026
 */
public class StudentHandshakes {
    public static int calculateHandshakes(int numberOfStudents) {
        return (numberOfStudents * (numberOfStudents - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();
        if (numberOfStudents < 0) {
            System.out.println("Number of students cannot be negative");
        } else {
            System.out.println("Maximum number of handshakes: " + calculateHandshakes(numberOfStudents));
        }
        input.close();
    }
}
