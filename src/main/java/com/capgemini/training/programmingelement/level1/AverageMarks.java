package com.capgemini.training.programmingelement.level1;

/**
 * Average marks practice program.
 *
 * @since 23-12-2026
 */
public class AverageMarks {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / totalSubjects;

        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}
