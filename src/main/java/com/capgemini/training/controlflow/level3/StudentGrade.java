package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Student grade practice program.
 *
 * @since 25-12-2026
 */
public class StudentGrade {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Get marks of the three subjects, each out of 100
        System.out.print("Enter Physics marks: ");
        double physicsMarks = input.nextDouble();
        System.out.print("Enter Chemistry marks: ");
        double chemistryMarks = input.nextDouble();
        System.out.print("Enter Maths marks: ");
        double mathsMarks = input.nextDouble();

        // Find the average, which is also the percentage
        int subjectCount = 3;
        double averageMarks = (physicsMarks + chemistryMarks + mathsMarks) / subjectCount;

        // Find the grade and remarks
        String grade;
        String remarks;
        if (averageMarks >= 80) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (averageMarks >= 70) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (averageMarks >= 60) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (averageMarks >= 50) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (averageMarks >= 40) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display the results
        System.out.printf("Average Mark: %.2f%n", averageMarks);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close the Scanner
        input.close();
    }
}
