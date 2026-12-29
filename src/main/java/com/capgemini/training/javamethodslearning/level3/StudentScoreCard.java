package com.capgemini.training.javamethodslearning.level3;

import java.util.Scanner;

/**
 * Builds a score card for physics, chemistry and maths.
 *
 * @since 28-12-2026
 */
public class StudentScoreCard {
    // Random 2-digit marks in three subjects
    public static int[][] generateScores(int students) {
        int[][] scores = new int[students][3];
        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }
        return scores;
    }

    // Columns: 0 = total, 1 = average, 2 = percentage
    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            double total = scores[i][0] + scores[i][1] + scores[i][2];
            results[i][0] = total;
            results[i][1] = Math.round(total / 3 * 100) / 100.0;
            results[i][2] = Math.round(total / 300 * 100 * 100) / 100.0;
        }
        return results;
    }

    public static void displayScoreCard(int[][] scores, double[][] results) {
        System.out.println("No\tPhy\tChem\tMath\tTotal\tAvg\tPercent");
        for (int i = 0; i < scores.length; i++) {
            System.out.println((i + 1) + "\t" + scores[i][0] + "\t" + scores[i][1] + "\t" + scores[i][2]
                    + "\t" + (int) results[i][0] + "\t" + results[i][1] + "\t" + results[i][2]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int students = input.nextInt();
        if (students <= 0) {
            System.out.println("Invalid input");
        } else {
            int[][] scores = generateScores(students);
            displayScoreCard(scores, calculateResults(scores));
        }
        input.close();
    }
}
