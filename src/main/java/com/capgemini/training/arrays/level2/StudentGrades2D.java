package com.capgemini.training.arrays.level2;

import java.util.Scanner;

/**
 * Student grades 2d practice program.
 *
 * @since 28-12-2026
 */
public class StudentGrades2D {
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

        // Columns: 0 = physics, 1 = chemistry, 2 = maths
        String[] subjects = {"Physics", "Chemistry", "Maths"};
        double[][] marks = new double[students][subjects.length];
        double[] percentage = new double[students];
        char[] grade = new char[students];

        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1));
            for (int j = 0; j < marks[i].length; j++) {
                while (true) {
                    System.out.print(subjects[j] + " marks: ");
                    if (!input.hasNextDouble()) {
                        System.out.println("Marks must be from 0 to 100.");
                        input.next();
                        continue;
                    }
                    marks[i][j] = input.nextDouble();
                    if (marks[i][j] < 0 || marks[i][j] > 100) {
                        System.out.println("Marks must be from 0 to 100.");
                        continue;
                    }
                    break;
                }
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < marks.length; i++) {
            percentage[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / subjects.length;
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
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Physics: %.1f, Chemistry: %.1f, Maths: %.1f, Percentage: %.2f, Grade: %c%n",
                    marks[i][0], marks[i][1], marks[i][2], percentage[i], grade[i]);
        }

        // Close the Scanner
        input.close();
    }
}
