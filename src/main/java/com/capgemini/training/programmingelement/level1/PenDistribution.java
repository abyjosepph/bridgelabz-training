package com.capgemini.training.programmingelement.level1;

/**
 * Pen distribution practice program.
 *
 * @since 23-12-2026
 */
public class PenDistribution {
    public static void main(String[] args) {
        int totalPens = 14;
        int totalStudents = 3;
        int pensPerStudent = totalPens / totalStudents;
        int remainingPens = totalPens % totalStudents;

        System.out.println("The Pen Per Student is " + pensPerStudent
                + " and the remaining pen not distributed is " + remainingPens);
    }
}
