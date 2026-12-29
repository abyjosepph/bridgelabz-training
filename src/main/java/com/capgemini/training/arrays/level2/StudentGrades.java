package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Student grades practice program.
 *
 * @since 28-12-2026
 */
public class StudentGrades {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input.");
            System.exit(0);
        }
        int students = input.nextInt();
        if (students <= 0) {
            System.err.println("Invalid input.");
            System.exit(0);
        }

        // Arrays for marks, percentage and grade
        double[] physics = new double[students];
        double[] chemistry = new double[students];
        double[] maths = new double[students];
        double[] percentage = new double[students];
        char[] grade = new char[students];

        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1));
            while (true) {
                System.out.print("Physics marks: ");
                if (!input.hasNextDouble()) {
                    System.out.println("Marks must be from 0 to 100.");
                    input.next();
                    continue;
                }
                physics[i] = input.nextDouble();
                if (physics[i] < 0 || physics[i] > 100) {
                    System.out.println("Marks must be from 0 to 100.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("Chemistry marks: ");
                if (!input.hasNextDouble()) {
                    System.out.println("Marks must be from 0 to 100.");
                    input.next();
                    continue;
                }
                chemistry[i] = input.nextDouble();
                if (chemistry[i] < 0 || chemistry[i] > 100) {
                    System.out.println("Marks must be from 0 to 100.");
                    continue;
                }
                break;
            }
            while (true) {
                System.out.print("Maths marks: ");
                if (!input.hasNextDouble()) {
                    System.out.println("Marks must be from 0 to 100.");
                    input.next();
                    continue;
                }
                maths[i] = input.nextDouble();
                if (maths[i] < 0 || maths[i] > 100) {
                    System.out.println("Marks must be from 0 to 100.");
                    continue;
                }
                break;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < students; i++) {
            percentage[i] = (physics[i] + chemistry[i] + maths[i]) / 3;
            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'R';
            }
        }

        // Display the results
        for (int i = 0; i < students; i++) {
            System.out.printf("Physics: %.1f, Chemistry: %.1f, Maths: %.1f, Percentage: %.2f, Grade: %c%n",
                    physics[i], chemistry[i], maths[i], percentage[i], grade[i]);
        }

        // Close the Scanner
        input.close();
    }
}
